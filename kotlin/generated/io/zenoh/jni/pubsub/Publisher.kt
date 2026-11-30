@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.pubsub

public class Publisher internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Publisher_a65a328981a5ac82(it) }) {
    override val handleType: Long get() = 2938238187625612689L
    public fun take(): Publisher = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Publisher(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Publisher_a65a328981a5ac82(raw) }

    public fun put(payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_publisher_put_01ba76c4eebd1026_default_8(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_publisher_put_01ba76c4eebd1026(this, payload, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, attachment, onBindingError, onError)

    public fun delete(attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_publisher_delete_3257b570b76c8e61_default_2(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_publisher_delete_3257b570b76c8e61(this, attachment, onBindingError, onError)
}

private fun __pb_call_publisher_put_01ba76c4eebd1026_default_8(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_publisher_put_01ba76c4eebd1026(publisher: io.zenoh.jni.pubsub.Publisher, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { publisher } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { payload } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_publisher_put_01ba76c4eebd1026(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_publisher_delete_3257b570b76c8e61_default_2(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_publisher_delete_3257b570b76c8e61(publisher: io.zenoh.jni.pubsub.Publisher, attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { publisher } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_publisher_delete_3257b570b76c8e61(nativeArgument0, nativeArgument1, nativeArgument2) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}
