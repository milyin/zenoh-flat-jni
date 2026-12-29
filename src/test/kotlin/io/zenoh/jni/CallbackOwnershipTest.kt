package io.zenoh.jni

import io.zenoh.jni.bytes.ZBytes
import io.zenoh.jni.config.Config
import io.zenoh.jni.keyexpr.KeyExpr
import io.zenoh.jni.pubsub.MissDetectionConfig
import io.zenoh.jni.query.ConsolidationMode
import io.zenoh.jni.query.Query
import io.zenoh.jni.query.QueryCallback
import io.zenoh.jni.query.ReplyCallback
import io.zenoh.jni.query.ReplyKeyExpr
import io.zenoh.jni.query.Selector
import io.zenoh.jni.sample.SampleCallback
import io.zenoh.jni.sample.SampleKind
import io.zenoh.jni.sample.sampleNewDelete
import io.zenoh.jni.sample.sampleNewPut
import io.zenoh.jni.session.Session
import java.util.concurrent.CountDownLatch
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CallbackOwnershipTest {
    private val fail = ErrorHandler<Nothing> { error(it) }
    private val target = "bridge/delayed"

    private fun localSession(): Session {
        val config = Config.newFromJson5(
            "{mode:'peer',listen:{endpoints:[]},scouting:{multicast:{enabled:false},gossip:{enabled:false}}}",
            onError = fail,
        )
        return Session.open(config, onError = fail)
    }

    @Test
    fun factorySamplesOwnTheirHandlesAndGettersReturnIndependentCopies() {
        sampleNewPut(
            0, target, null, byteArrayOf(42), true, 0, 0, null, null,
            null, byteArrayOf(7), null, null, null, null, onError = fail,
        ).use { sample ->
            sample.getKeyExpr().use { assertEquals(target, it.asStr()) }
            sample.getEncoding().use { assertEquals(0, it.getId()) }
            sample.getAttachment().use { assertContentEquals(byteArrayOf(7), it?.toBytes()) }
            sample.getPayload()
        }.use { payload -> assertContentEquals(byteArrayOf(42), payload.toBytes()) }

        sampleNewDelete(0, target, null, null, null, null, null, null, null, onError = fail).use {
            assertEquals(SampleKind.Delete, it.getKind())
            assertNull(it.getAttachment())
        }
    }

    @Test
    fun advancedSubscriberCanKeepTheMovedSamplePayload() {
        val samples = LinkedBlockingQueue<Result<ZBytes>>()
        val callback = SampleCallback { key, payload, id, schema, kind, _, _, _, _, attachment, _, _ ->
            samples.add(runCatching {
                payload.use {
                    attachment.use {
                        assertEquals(target, key)
                        assertEquals(0, id)
                        assertNull(schema)
                        assertEquals(SampleKind.Put, kind)
                        assertContentEquals(byteArrayOf(7), attachment?.toBytes())
                    }
                    payload.take()
                }
            })
        }
        localSession().use { session ->
            session.declareAdvancedSubscriber(
                target, callback, VoidCallback {}, null, null, 1000uL, false, onError = fail,
            ).use {
                session.declareAdvancedPublisher(
                    target, false, 0, 0, null, null, null, null, null, null,
                    MissDetectionConfig(1000uL, false), false, null, onError = fail,
                ).use { publisher ->
                    publisher.put(byteArrayOf(42), true, 0, 0, null, null, byteArrayOf(7), onError = fail)
                    assertNotNull(samples.poll(5, TimeUnit.SECONDS)).getOrThrow()
                }
            }
        }.use { retained -> assertContentEquals(byteArrayOf(42), retained.toBytes()) }
    }

    @Test
    fun queuedQueryAndBothReplyArmsKeepIndependentBuffers() {
        localSession().use { session ->
            exchange(session, false, null)
            exchange(session, true, null)
            exchange(session, true, byteArrayOf())
            exchange(session, true, byteArrayOf(0, -1))
        }
    }

    private fun exchange(session: Session, present: Boolean, schema: ByteArray?) {
        val request = if (present) byteArrayOf(42) else null
        val metadata = if (present) byteArrayOf(7) else null
        val id = if (present) 0 else null
        // Report callback failures to the test thread. Native workers can clear exceptions.
        val queries = LinkedBlockingQueue<Result<Query>>()
        val onQuery = QueryCallback { key, params, payload, hasEncoding, encodingId, bytes, attachment, mode, query ->
            queries.add(runCatching {
                query.use {
                    payload.use {
                        attachment.use {
                            assertEquals(target, key)
                            assertEquals("a=b", params)
                            assertEquals(ReplyKeyExpr.MatchingQuery, mode)
                            assertEquals(present, hasEncoding)
                            assertEquals(id, encodingId)
                            assertContentEquals(schema, bytes)
                            assertContentEquals(request, payload?.toBytes())
                            assertContentEquals(metadata, attachment?.toBytes())
                        }
                    }
                    query.take()
                }
            })
        }
        val replies = LinkedBlockingQueue<Result<ZBytes>>()
        val onReply = ReplyCallback { _, ok, hasSample, key, payload, sampleId, sampleSchema, kind, _, _, _, _,
                                     attachment, _, _, hasError, errorPayload, errorId, errorSchema ->
            replies.add(runCatching {
                payload.use {
                    attachment.use {
                        errorPayload.use {
                            assertEquals(ok, hasSample)
                            assertEquals(!ok, hasError)
                            if (ok) {
                                assertEquals(target, key)
                                assertEquals(SampleKind.Put, kind)
                                assertEquals(0, sampleId)
                                assertNull(sampleSchema)
                                assertNull(errorPayload)
                                assertNull(errorId)
                                assertNull(errorSchema)
                                assertContentEquals(byteArrayOf(11), assertNotNull(payload).toBytes())
                                assertNotNull(attachment).take()
                            } else {
                                assertNull(key)
                                assertNull(kind)
                                assertNull(sampleId)
                                assertNull(sampleSchema)
                                assertNull(payload)
                                assertNull(attachment)
                                assertEquals(0, errorId)
                                assertContentEquals(schema, errorSchema)
                                assertNotNull(errorPayload).take()
                            }
                        }
                    }
                }
            })
        }

        val done = CountDownLatch(1)
        session.declareQueryable(target, true, onQuery, VoidCallback {}, onError = fail).use {
            KeyExpr.newTryFrom(target, onError = fail).use { key ->
                session.get(
                    Selector(key, "a=b"), 10000L, null, ConsolidationMode.None, ReplyKeyExpr.MatchingQuery,
                    null, null, null, request, present, 0, 0, schema, null, metadata, onReply,
                    VoidCallback { done.countDown() }, onError = fail,
                )
            }
            val queued = assertNotNull(queries.poll(5, TimeUnit.SECONDS)).getOrThrow()
            queued.use { q ->
                assertEquals(1L, done.count)
                q.getKeyExpr().use { key -> assertEquals(target, key.asStr()) }
                q.getEncoding().use { encoding ->
                    assertEquals(id, encoding?.getId())
                    assertContentEquals(schema, encoding?.getSchema())
                }
                q.getAttachment().use { attachment -> assertContentEquals(metadata, attachment?.toBytes()) }
                q.replySuccess(target, byteArrayOf(11), true, 0, 0, null, null, null, byteArrayOf(12), null, onError = fail)
                q.replyError(byteArrayOf(13), true, 0, 0, schema, null, onError = fail)
                q.getPayload()
            }.use { copy ->
                assertTrue(queued.isClosed)
                assertContentEquals(request, copy?.toBytes())
            }
            assertTrue(done.await(5, TimeUnit.SECONDS), "closing the delayed query must finish the stream")
            // Either reply can arrive first. Both retained buffers outlive the stream.
            val values = replies.map { result -> result.mapCatching { it.use { b -> b.toBytes().single().toInt() } } }
            assertEquals(listOf(12, 13), values.map { it.getOrThrow() }.sorted())
        }
    }
}
