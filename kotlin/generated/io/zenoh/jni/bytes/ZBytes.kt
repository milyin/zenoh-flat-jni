@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.bytes

public class ZBytes internal constructor(raw: Long) : io.zenoh.jni.NativeHandle(raw) {
    override val handleType: Long get() = -4105631132072655071L
    public fun take(): ZBytes = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = ZBytes(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw) }

    public fun toBytes(onError: io.zenoh.jni.JniErrorHandler<ByteArray> = __pb_call_zbytes_to_bytes_a137c674dbc97556_default_1()): ByteArray = __pb_call_zbytes_to_bytes_a137c674dbc97556(this, onError)

    public fun newClone(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = __pb_call_zbytes_new_clone_ba1907188f999281_default_1()): io.zenoh.jni.bytes.ZBytes = __pb_call_zbytes_new_clone_ba1907188f999281(this, onError)

    public companion object {
        public fun newFromVec(bytes: ByteArray, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = __pb_call_zbytes_new_from_vec_bcbd045978c549e8_default_1()): io.zenoh.jni.bytes.ZBytes = __pb_call_zbytes_new_from_vec_bcbd045978c549e8(bytes, onError)
    }
}

private fun __pb_call_zbytes_to_bytes_a137c674dbc97556_default_1(): io.zenoh.jni.JniErrorHandler<ByteArray> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_zbytes_to_bytes_a137c674dbc97556(z: io.zenoh.jni.bytes.ZBytes, onError: io.zenoh.jni.JniErrorHandler<ByteArray>): ByteArray = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { z } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_zbytes_to_bytes_a137c674dbc97556(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as ByteArray
    } finally { returnCapture.release() }
}

private fun __pb_call_zbytes_new_clone_ba1907188f999281_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_zbytes_new_clone_ba1907188f999281(z: io.zenoh.jni.bytes.ZBytes, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes>): io.zenoh.jni.bytes.ZBytes = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { z } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_zbytes_new_clone_ba1907188f999281(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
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

private fun __pb_call_zbytes_new_from_vec_bcbd045978c549e8_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_zbytes_new_from_vec_bcbd045978c549e8(bytes: ByteArray, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes>): io.zenoh.jni.bytes.ZBytes = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { bytes } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_zbytes_new_from_vec_bcbd045978c549e8(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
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
