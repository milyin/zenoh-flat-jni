@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.query

public class Querier internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Querier_41423cda763da995(it) }) {
    override val handleType: Long get() = 6521827545536608236L
    public fun take(): Querier = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Querier(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Querier_41423cda763da995(raw) }

    public fun `get`(parameters: String?, payload: ByteArray?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_querier_get_d2461061375aac78_default_11(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_querier_get_d2461061375aac78(this, parameters, payload, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, attachment, callback, onClose, onBindingError, onError)
}

private fun __pb_call_querier_get_d2461061375aac78_default_11(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_querier_get_d2461061375aac78(querier: io.zenoh.jni.query.Querier, parameters: String?, payload: ByteArray?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { querier } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { if (parameters != null) requireNotNull(requireNotNull(parameters)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { if (payload != null) requireNotNull(requireNotNull(payload)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: Int, raw1: ByteArray?, raw2: Long, raw3: Boolean, raw4: String?, raw5: Long, raw6: Int, raw7: ByteArray?, raw8: Int, raw9: Int, raw10: Long, raw11: ByteArray?, raw12: Boolean, raw13: Int, raw14: Int, raw15: Long, raw16: Int, raw17: Int, raw18: ByteArray?, raw19: Long, raw20: Long, raw21: Long, raw22: Int, raw23: ByteArray?) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g2_g0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g2_g0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g3_g0_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_0: io.zenoh.jni.pubsub.EntityGlobalId? = null
        var callbackArgument0_1: Boolean = false
        var callbackArgument0_2: Boolean = false
        var callbackArgument0_3: String? = null
        var callbackArgument0_4: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_5: Int? = null
        var callbackArgument0_6: ByteArray? = null
        var callbackArgument0_7: io.zenoh.jni.sample.SampleKind? = null
        var callbackArgument0_8: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_9: Boolean? = null
        var callbackArgument0_10: io.zenoh.jni.qos.Priority? = null
        var callbackArgument0_11: io.zenoh.jni.qos.CongestionControl? = null
        var callbackArgument0_12: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_13: io.zenoh.jni.qos.Reliability? = null
        var callbackArgument0_14: io.zenoh.jni.sample.SourceInfo? = null
        var callbackArgument0_15: Boolean = false
        var callbackArgument0_16: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_17: Int? = null
        var callbackArgument0_18: ByteArray? = null
        try {
            if (raw0 == 1) {
            }
            if (raw4 != null) {
            callbackOutput0_g2_g0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw5 as Long)
            if (raw7 != null) {
            }
            if (raw9 == 1) {
            }
            if (raw15 != 0L) {
            callbackOutput0_g2_g0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw15 as Long)
            }
            if (raw17 == 1) {
            }
            }
            if (raw21 != 0L) {
            callbackOutput0_g3_g0_g0_0 = io.zenoh.jni.bytes.ZBytes(raw21 as Long)
            if (raw23 != null) {
            }
            }
            callbackArgument0_0 = if (raw0 == 1) io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw1 as ByteArray), raw2 as Long) else null
            callbackArgument0_1 = raw3 as Boolean
            callbackArgument0_2 = raw4 != null
            callbackArgument0_3 = if (raw4 != null) raw4 as String else null
            callbackArgument0_4 = if (raw4 != null) requireNotNull(callbackOutput0_g2_g0_g0_g1_0) else null
            callbackArgument0_5 = if (raw4 != null) raw6 as Int else null
            callbackArgument0_6 = if (raw4 != null) if (raw7 != null) raw7 as ByteArray else null else null
            callbackArgument0_7 = if (raw4 != null) io.zenoh.jni.sample.SampleKind.fromWire(raw8 as Int) else null
            callbackArgument0_8 = if (raw4 != null) if (raw9 == 1) io.zenoh.jni.time.Timestamp((raw10 as Long).toULong(), raw11 as ByteArray) else null else null
            callbackArgument0_9 = if (raw4 != null) raw12 as Boolean else null
            callbackArgument0_10 = if (raw4 != null) io.zenoh.jni.qos.Priority.fromWire(raw13 as Int) else null
            callbackArgument0_11 = if (raw4 != null) io.zenoh.jni.qos.CongestionControl.fromWire(raw14 as Int) else null
            callbackArgument0_12 = if (raw4 != null) if (raw15 != 0L) requireNotNull(callbackOutput0_g2_g0_g0_g8_g0_0) else null else null
            callbackArgument0_13 = if (raw4 != null) io.zenoh.jni.qos.Reliability.fromWire(raw16 as Int) else null
            callbackArgument0_14 = if (raw4 != null) if (raw17 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw18 as ByteArray), raw19 as Long), raw20 as Long) else null else null
            callbackArgument0_15 = raw21 != 0L
            callbackArgument0_16 = if (raw21 != 0L) requireNotNull(callbackOutput0_g3_g0_g0_0) else null
            callbackArgument0_17 = if (raw21 != 0L) raw22 as Int else null
            callbackArgument0_18 = if (raw21 != 0L) if (raw23 != null) raw23 as ByteArray else null else null
        } catch (failure: Throwable) {
            if (raw4 != null) {
            try { val owner = callbackOutput0_g2_g0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw5 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw15 != 0L) {
            try { val owner = callbackOutput0_g2_g0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw15 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            }
            if (raw21 != 0L) {
            try { val owner = callbackOutput0_g3_g0_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw21 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11, callbackArgument0_12, callbackArgument0_13, callbackArgument0_14, callbackArgument0_15, callbackArgument0_16, callbackArgument0_17, callbackArgument0_18)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { object {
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
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_querier_get_d2461061375aac78(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}
