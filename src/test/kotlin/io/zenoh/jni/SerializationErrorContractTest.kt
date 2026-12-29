package io.zenoh.jni

import io.zenoh.jni.test.deserializeViaJNI
import io.zenoh.jni.test.deserializeViaJNIKType
import java.lang.reflect.Type
import kotlin.reflect.typeOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

class SerializationErrorContractTest {
    private val invalid = byteArrayOf(1, 0xff.toByte())

    private val valid = byteArrayOf(2, 79, 75)

    @Test
    fun freshFailureCallsTheActualReceiverOnce() {
        val messages = mutableListOf<String?>()
        val handler = JniErrorHandler<Any> { message -> messages.add(message); "unused" }
        // Reflection observes the original JNI null sentinel without a Kotlin
        // non-null check on the test oracle's return.
        val entry = Class.forName("io.zenoh.jni.test.Serialization").getMethod(
            "deserializeViaJNI", ByteArray::class.java, Type::class.java, JniErrorHandler::class.java,
        )
        assertNull(entry.invoke(null, invalid, String::class.java, handler))
        assertEquals(1, messages.size)
        assertTrue(messages.single().orEmpty().isNotEmpty())
    }

    @Test
    fun pendingUpcallExceptionSkipsTheHandlerAndKeepsItsIdentity() {
        val original = IllegalStateException("type inspection")
        val throwingType = object : Type {
            override fun getTypeName(): String = throw original
        }
        var invoked = 0
        val handler = JniErrorHandler<Any> { invoked++; "ignored" }
        val actual = assertFailsWith<IllegalStateException> {
            deserializeViaJNI(valid, throwingType, handler)
        }
        assertSame(original, actual)
        assertEquals("OK", deserializeViaJNI(valid, String::class.java, handler))
        assertEquals(0, invoked)
    }

    @Test
    fun throwingHandlerRunsOnceAndBothDecodersRecover() {
        for (useKType in listOf(false, true)) {
            val original = IllegalStateException("handler")
            val messages = mutableListOf<String?>()
            val handler = JniErrorHandler<Any> { messages.add(it); throw original }
            fun decode(bytes: ByteArray) = if (useKType) {
                deserializeViaJNIKType(bytes, typeOf<String>(), handler)
            } else {
                deserializeViaJNI(bytes, String::class.java, handler)
            }

            assertSame(original, assertFailsWith<IllegalStateException> { decode(invalid) })
            assertEquals("deserialization error", messages.single())
            assertEquals("OK", decode(valid))
            assertEquals(1, messages.size)
        }
    }
}
