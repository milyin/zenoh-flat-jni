@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.query

public class ReplyError internal constructor(raw: Long) : io.zenoh.jni.NativeHandle(raw) {
    override val handleType: Long get() = -3582515027578436049L
    public fun take(): ReplyError = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = ReplyError(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_ReplyError_c5233d27fa5db772(raw) }

    public fun getPayload(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = __pb_call_reply_error_get_payload_fd8a04ffb13b9399_default_1()): io.zenoh.jni.bytes.ZBytes = __pb_call_reply_error_get_payload_fd8a04ffb13b9399(this, onError)

    public fun getEncoding(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = __pb_call_reply_error_get_encoding_de16fa6bcae48c2a_default_1()): io.zenoh.jni.bytes.Encoding = __pb_call_reply_error_get_encoding_de16fa6bcae48c2a(this, onError)

    public fun getTimestampStack(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampStack?> = __pb_call_reply_error_get_timestamp_stack_269aaa0ca5e08092_default_1()): io.zenoh.jni.time.TimestampStack? = __pb_call_reply_error_get_timestamp_stack_269aaa0ca5e08092(this, onError)
}

private fun __pb_call_reply_error_get_payload_fd8a04ffb13b9399_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_reply_error_get_payload_fd8a04ffb13b9399(e: io.zenoh.jni.query.ReplyError, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes>): io.zenoh.jni.bytes.ZBytes = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { e } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_reply_error_get_payload_fd8a04ffb13b9399(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.bytes.ZBytes? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.bytes.ZBytes? = null
        try {
            output0 = io.zenoh.jni.bytes.ZBytes(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_reply_error_get_encoding_de16fa6bcae48c2a_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_reply_error_get_encoding_de16fa6bcae48c2a(e: io.zenoh.jni.query.ReplyError, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding>): io.zenoh.jni.bytes.Encoding = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { e } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_reply_error_get_encoding_de16fa6bcae48c2a(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.bytes.Encoding? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Encoding_ad321d4f431010ef(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.bytes.Encoding? = null
        try {
            output0 = io.zenoh.jni.bytes.Encoding(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Encoding_ad321d4f431010ef(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_reply_error_get_timestamp_stack_269aaa0ca5e08092_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampStack?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_reply_error_get_timestamp_stack_269aaa0ca5e08092(e: io.zenoh.jni.query.ReplyError, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampStack?>): io.zenoh.jni.time.TimestampStack? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { e } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_reply_error_get_timestamp_stack_269aaa0ca5e08092(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.time.TimestampStack? = null
             if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_TimestampStack_ffb174d181feb198(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.time.TimestampStack? = null
        try {
            if (nativeResult != 0L) {
            output0 = io.zenoh.jni.time.TimestampStack(nativeResult)
            }
            if (nativeResult != 0L) requireNotNull(output0) else null
        } catch (failure: Throwable) {
            if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_TimestampStack_ffb174d181feb198(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
            throw failure
        }
    } finally { returnCapture.release() }
}
