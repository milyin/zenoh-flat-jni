package io.zenoh.jni

import io.zenoh.jni.test.deserializeViaJNI
import java.lang.reflect.Type
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

class SerializationErrorContractTest {
    private val invalid = byteArrayOf(1, 0xff.toByte())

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
        val actual = assertFailsWith<IllegalStateException> {
            deserializeViaJNI(invalid, throwingType, JniErrorHandler { invoked++; "ignored" })
        }
        assertSame(original, actual)
        assertEquals(0, invoked)
    }

    @Test
    fun handlerExceptionPropagatesAndSuccessSkipsTheHandler() {
        val original = IllegalStateException("handler")
        var invoked = 0
        val handler = JniErrorHandler<Any> { invoked++; throw original }
        assertEquals("a", deserializeViaJNI(byteArrayOf(1, 97), String::class.java, handler))
        assertEquals(0, invoked)
        val actual = assertFailsWith<IllegalStateException> {
            deserializeViaJNI(invalid, String::class.java, handler)
        }
        assertSame(original, actual)
        assertEquals(1, invoked)
    }
}
