@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.query

public class Reply internal constructor(raw: Long) : io.zenoh.jni.NativeHandle(raw) {
    override val handleType: Long get() = -8265821316400284475L
    public fun take(): Reply = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Reply(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Reply_4c4caba8f9fce5a6(raw) }

    public fun getReplierId(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.EntityGlobalId?> = __pb_call_reply_get_replier_id_ce0184413f317b42_default_1()): io.zenoh.jni.pubsub.EntityGlobalId? = __pb_call_reply_get_replier_id_ce0184413f317b42(this, onError)

    public fun isOk(onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_reply_is_ok_12905a0b06b13fc4_default_1()): Boolean = __pb_call_reply_is_ok_12905a0b06b13fc4(this, onError)

    public fun getSample(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.Sample?> = __pb_call_reply_get_sample_1b25f9371fb8dffd_default_1()): io.zenoh.jni.sample.Sample? = __pb_call_reply_get_sample_1b25f9371fb8dffd(this, onError)

    public fun getErr(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.ReplyError?> = __pb_call_reply_get_err_8cd4e3056b37d720_default_1()): io.zenoh.jni.query.ReplyError? = __pb_call_reply_get_err_8cd4e3056b37d720(this, onError)
}

private fun __pb_call_reply_get_replier_id_ce0184413f317b42_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.EntityGlobalId?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_reply_get_replier_id_ce0184413f317b42(r: io.zenoh.jni.query.Reply, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.EntityGlobalId?>): io.zenoh.jni.pubsub.EntityGlobalId? = run {
    val returnCapture = io.zenoh.jni.Return_Int_ByteArray_Long3_ErrorEmpty_a2ae96e9265d19f5.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { r } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_reply_get_replier_id_ce0184413f317b42(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

                if (returnCapture.s0 == 1) {
            }

if (returnCapture.s0 == 1) io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(returnCapture.s1 as ByteArray), returnCapture.s2) else null
    } finally { returnCapture.release() }
}

private fun __pb_call_reply_is_ok_12905a0b06b13fc4_default_1(): io.zenoh.jni.JniErrorHandler<Boolean> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_reply_is_ok_12905a0b06b13fc4(r: io.zenoh.jni.query.Reply, onError: io.zenoh.jni.JniErrorHandler<Boolean>): Boolean = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { r } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_reply_is_ok_12905a0b06b13fc4(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
}

private fun __pb_call_reply_get_sample_1b25f9371fb8dffd_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.Sample?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_reply_get_sample_1b25f9371fb8dffd(r: io.zenoh.jni.query.Reply, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.Sample?>): io.zenoh.jni.sample.Sample? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { r } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_reply_get_sample_1b25f9371fb8dffd(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.sample.Sample? = null
             if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Sample_79cbac34c906b490(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.sample.Sample? = null
        try {
            if (nativeResult != 0L) {
            output0 = io.zenoh.jni.sample.Sample(nativeResult)
            }
            if (nativeResult != 0L) requireNotNull(output0) else null
        } catch (failure: Throwable) {
            if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Sample_79cbac34c906b490(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_reply_get_err_8cd4e3056b37d720_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.ReplyError?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_reply_get_err_8cd4e3056b37d720(r: io.zenoh.jni.query.Reply, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.ReplyError?>): io.zenoh.jni.query.ReplyError? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { r } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_reply_get_err_8cd4e3056b37d720(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.query.ReplyError? = null
             if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ReplyError_c5233d27fa5db772(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.query.ReplyError? = null
        try {
            if (nativeResult != 0L) {
            output0 = io.zenoh.jni.query.ReplyError(nativeResult)
            }
            if (nativeResult != 0L) requireNotNull(output0) else null
        } catch (failure: Throwable) {
            if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ReplyError_c5233d27fa5db772(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
            throw failure
        }
    } finally { returnCapture.release() }
}
