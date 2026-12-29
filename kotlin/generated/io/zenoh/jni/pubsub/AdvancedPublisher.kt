@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.pubsub

public class AdvancedPublisher internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_AdvancedPublisher_c3bbb9534a07f01e(it) }) {
    override val handleType: Long get() = 3918181157288794756L
    public fun take(): AdvancedPublisher = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = AdvancedPublisher(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_AdvancedPublisher_c3bbb9534a07f01e(raw) }

    public fun put(payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_advanced_publisher_put_fc6924c5f68adbd8_default_8(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_advanced_publisher_put_fc6924c5f68adbd8(this, payload, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, attachment, onBindingError, onError)

    public fun delete(attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_advanced_publisher_delete_5900822efe4f824f_default_2(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_advanced_publisher_delete_5900822efe4f824f(this, attachment, onBindingError, onError)

    public fun matchingStatus(onBindingError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_advanced_publisher_matching_status_245dddd1d18cb265_default_1(), onError: io.zenoh.jni.ErrorHandler<Boolean>): Boolean = __pb_call_advanced_publisher_matching_status_245dddd1d18cb265(this, onBindingError, onError)

    public fun declareMatchingListener(callback: io.zenoh.jni.boolCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.MatchingListener> = __pb_call_advanced_publisher_declare_matching_listener_4c6fd641ca5ca5d0_default_3(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.MatchingListener>): io.zenoh.jni.pubsub.MatchingListener = __pb_call_advanced_publisher_declare_matching_listener_4c6fd641ca5ca5d0(this, callback, onClose, onBindingError, onError)

    public fun declareBackgroundMatchingListener(callback: io.zenoh.jni.boolCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_advanced_publisher_declare_background_matching_listener_be50391103526644_default_3(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_advanced_publisher_declare_background_matching_listener_be50391103526644(this, callback, onClose, onBindingError, onError)
}

private fun __pb_call_advanced_publisher_put_fc6924c5f68adbd8_default_8(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_publisher_put_fc6924c5f68adbd8(publisher: io.zenoh.jni.pubsub.AdvancedPublisher, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { publisher } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { payload } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_publisher_put_fc6924c5f68adbd8(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_advanced_publisher_delete_5900822efe4f824f_default_2(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_publisher_delete_5900822efe4f824f(publisher: io.zenoh.jni.pubsub.AdvancedPublisher, attachment: ByteArray?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { publisher } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_publisher_delete_5900822efe4f824f(nativeArgument0, nativeArgument1, nativeArgument2) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_advanced_publisher_matching_status_245dddd1d18cb265_default_1(): io.zenoh.jni.JniErrorHandler<Boolean> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_publisher_matching_status_245dddd1d18cb265(publisher: io.zenoh.jni.pubsub.AdvancedPublisher, onBindingError: io.zenoh.jni.JniErrorHandler<Boolean>, onError: io.zenoh.jni.ErrorHandler<Boolean>): Boolean = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { publisher } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_publisher_matching_status_245dddd1d18cb265(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    nativeResult
    } finally { returnCapture.release() }
}

private fun __pb_call_advanced_publisher_declare_matching_listener_4c6fd641ca5ca5d0_default_3(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.MatchingListener> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_publisher_declare_matching_listener_4c6fd641ca5ca5d0(publisher: io.zenoh.jni.pubsub.AdvancedPublisher, callback: io.zenoh.jni.boolCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.MatchingListener>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.MatchingListener>): io.zenoh.jni.pubsub.MatchingListener = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { publisher } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: Boolean) {
        var callbackCleanupFailure: Throwable? = null
        var callbackArgument0_0: Boolean = false
        try {
            callbackArgument0_0 = raw0 as Boolean
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_publisher_declare_matching_listener_4c6fd641ca5ca5d0(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.MatchingListener? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_MatchingListener_2d0406b41596ff33(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.MatchingListener? = null
        try {
            output0 = io.zenoh.jni.pubsub.MatchingListener(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_MatchingListener_2d0406b41596ff33(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_advanced_publisher_declare_background_matching_listener_be50391103526644_default_3(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_publisher_declare_background_matching_listener_be50391103526644(publisher: io.zenoh.jni.pubsub.AdvancedPublisher, callback: io.zenoh.jni.boolCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { publisher } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: Boolean) {
        var callbackCleanupFailure: Throwable? = null
        var callbackArgument0_0: Boolean = false
        try {
            callbackArgument0_0 = raw0 as Boolean
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_publisher_declare_background_matching_listener_be50391103526644(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}
