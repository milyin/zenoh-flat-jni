@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.pubsub

public class AdvancedSubscriber internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_AdvancedSubscriber_f9e086bd5e9c2354(it) }) {
    override val handleType: Long get() = 2408613450693339525L
    public fun take(): AdvancedSubscriber = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = AdvancedSubscriber(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_AdvancedSubscriber_f9e086bd5e9c2354(raw) }

    public fun declareSampleMissListener(callback: io.zenoh.jni.pubsub.MissCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.SampleMissListener> = __pb_call_advanced_subscriber_declare_sample_miss_listener_575442dcb501ff44_default_3(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.SampleMissListener>): io.zenoh.jni.pubsub.SampleMissListener = __pb_call_advanced_subscriber_declare_sample_miss_listener_575442dcb501ff44(this, callback, onClose, onBindingError, onError)

    public fun declareBackgroundSampleMissListener(callback: io.zenoh.jni.pubsub.MissCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_advanced_subscriber_declare_background_sample_miss_listener_31f7654499fd6990_default_3(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_advanced_subscriber_declare_background_sample_miss_listener_31f7654499fd6990(this, callback, onClose, onBindingError, onError)

    public fun declareDetectPublishersSubscriber(callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = __pb_call_advanced_subscriber_declare_detect_publishers_subscriber_5d8a6260a4af7fb5_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = __pb_call_advanced_subscriber_declare_detect_publishers_subscriber_5d8a6260a4af7fb5(this, callback, onClose, history, onBindingError, onError)

    public fun declareBackgroundDetectPublishersSubscriber(callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_advanced_subscriber_declare_background_detect_publishers_subscriber_92946c8fde43a1bf_default_4(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_advanced_subscriber_declare_background_detect_publishers_subscriber_92946c8fde43a1bf(this, callback, onClose, history, onBindingError, onError)
}

private fun __pb_call_advanced_subscriber_declare_sample_miss_listener_575442dcb501ff44_default_3(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.SampleMissListener> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_subscriber_declare_sample_miss_listener_575442dcb501ff44(subscriber: io.zenoh.jni.pubsub.AdvancedSubscriber, callback: io.zenoh.jni.pubsub.MissCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.SampleMissListener>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.SampleMissListener>): io.zenoh.jni.pubsub.SampleMissListener = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { subscriber } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: ByteArray?, raw1: Long, raw2: Long) {
        var callbackCleanupFailure: Throwable? = null
        lateinit var callbackArgument0_0: io.zenoh.jni.pubsub.Miss
        try {
            callbackArgument0_0 = io.zenoh.jni.pubsub.Miss(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw0 as ByteArray), raw1 as Long), raw2 as Long)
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
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_subscriber_declare_sample_miss_listener_575442dcb501ff44(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.SampleMissListener? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_SampleMissListener_a6db8a6246927dd6(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.SampleMissListener? = null
        try {
            output0 = io.zenoh.jni.pubsub.SampleMissListener(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_SampleMissListener_a6db8a6246927dd6(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_advanced_subscriber_declare_background_sample_miss_listener_31f7654499fd6990_default_3(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_subscriber_declare_background_sample_miss_listener_31f7654499fd6990(subscriber: io.zenoh.jni.pubsub.AdvancedSubscriber, callback: io.zenoh.jni.pubsub.MissCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { subscriber } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: ByteArray?, raw1: Long, raw2: Long) {
        var callbackCleanupFailure: Throwable? = null
        lateinit var callbackArgument0_0: io.zenoh.jni.pubsub.Miss
        try {
            callbackArgument0_0 = io.zenoh.jni.pubsub.Miss(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw0 as ByteArray), raw1 as Long), raw2 as Long)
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
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_subscriber_declare_background_sample_miss_listener_31f7654499fd6990(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_advanced_subscriber_declare_detect_publishers_subscriber_5d8a6260a4af7fb5_default_4(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_subscriber_declare_detect_publishers_subscriber_5d8a6260a4af7fb5(subscriber: io.zenoh.jni.pubsub.AdvancedSubscriber, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { subscriber } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: String?, raw1: Long, raw2: Int, raw3: ByteArray?, raw4: Int, raw5: Int, raw6: Long, raw7: ByteArray?, raw8: Boolean, raw9: Int, raw10: Int, raw11: Long, raw12: Int, raw13: Int, raw14: ByteArray?, raw15: Long, raw16: Long) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_0: String
        lateinit var callbackArgument0_1: io.zenoh.jni.bytes.ZBytes
        var callbackArgument0_2: Int = 0
        var callbackArgument0_3: ByteArray? = null
        lateinit var callbackArgument0_4: io.zenoh.jni.sample.SampleKind
        var callbackArgument0_5: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_6: Boolean = false
        lateinit var callbackArgument0_7: io.zenoh.jni.qos.Priority
        lateinit var callbackArgument0_8: io.zenoh.jni.qos.CongestionControl
        var callbackArgument0_9: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_10: io.zenoh.jni.qos.Reliability
        var callbackArgument0_11: io.zenoh.jni.sample.SourceInfo? = null
        try {
            callbackOutput0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw1 as Long)
            if (raw3 != null) {
            }
            if (raw5 == 1) {
            }
            if (raw11 != 0L) {
            callbackOutput0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw11 as Long)
            }
            if (raw13 == 1) {
            }
            callbackArgument0_0 = raw0 as String
            callbackArgument0_1 = requireNotNull(callbackOutput0_g0_g1_0)
            callbackArgument0_2 = raw2 as Int
            callbackArgument0_3 = if (raw3 != null) raw3 as ByteArray else null
            callbackArgument0_4 = io.zenoh.jni.sample.SampleKind.fromWire(raw4 as Int)
            callbackArgument0_5 = if (raw5 == 1) io.zenoh.jni.time.Timestamp((raw6 as Long).toULong(), raw7 as ByteArray) else null
            callbackArgument0_6 = raw8 as Boolean
            callbackArgument0_7 = io.zenoh.jni.qos.Priority.fromWire(raw9 as Int)
            callbackArgument0_8 = io.zenoh.jni.qos.CongestionControl.fromWire(raw10 as Int)
            callbackArgument0_9 = if (raw11 != 0L) requireNotNull(callbackOutput0_g0_g8_g0_0) else null
            callbackArgument0_10 = io.zenoh.jni.qos.Reliability.fromWire(raw12 as Int)
            callbackArgument0_11 = if (raw13 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw14 as ByteArray), raw15 as Long), raw16 as Long) else null
        } catch (failure: Throwable) {
            try { val owner = callbackOutput0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw1 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw11 != 0L) {
            try { val owner = callbackOutput0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw11 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11)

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
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { (if (history != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (history != null) requireNotNull(history) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_subscriber_declare_detect_publishers_subscriber_5d8a6260a4af7fb5(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.Subscriber? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.Subscriber? = null
        try {
            output0 = io.zenoh.jni.pubsub.Subscriber(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_advanced_subscriber_declare_background_detect_publishers_subscriber_92946c8fde43a1bf_default_4(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_advanced_subscriber_declare_background_detect_publishers_subscriber_92946c8fde43a1bf(subscriber: io.zenoh.jni.pubsub.AdvancedSubscriber, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { subscriber } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: String?, raw1: Long, raw2: Int, raw3: ByteArray?, raw4: Int, raw5: Int, raw6: Long, raw7: ByteArray?, raw8: Boolean, raw9: Int, raw10: Int, raw11: Long, raw12: Int, raw13: Int, raw14: ByteArray?, raw15: Long, raw16: Long) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_0: String
        lateinit var callbackArgument0_1: io.zenoh.jni.bytes.ZBytes
        var callbackArgument0_2: Int = 0
        var callbackArgument0_3: ByteArray? = null
        lateinit var callbackArgument0_4: io.zenoh.jni.sample.SampleKind
        var callbackArgument0_5: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_6: Boolean = false
        lateinit var callbackArgument0_7: io.zenoh.jni.qos.Priority
        lateinit var callbackArgument0_8: io.zenoh.jni.qos.CongestionControl
        var callbackArgument0_9: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_10: io.zenoh.jni.qos.Reliability
        var callbackArgument0_11: io.zenoh.jni.sample.SourceInfo? = null
        try {
            callbackOutput0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw1 as Long)
            if (raw3 != null) {
            }
            if (raw5 == 1) {
            }
            if (raw11 != 0L) {
            callbackOutput0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw11 as Long)
            }
            if (raw13 == 1) {
            }
            callbackArgument0_0 = raw0 as String
            callbackArgument0_1 = requireNotNull(callbackOutput0_g0_g1_0)
            callbackArgument0_2 = raw2 as Int
            callbackArgument0_3 = if (raw3 != null) raw3 as ByteArray else null
            callbackArgument0_4 = io.zenoh.jni.sample.SampleKind.fromWire(raw4 as Int)
            callbackArgument0_5 = if (raw5 == 1) io.zenoh.jni.time.Timestamp((raw6 as Long).toULong(), raw7 as ByteArray) else null
            callbackArgument0_6 = raw8 as Boolean
            callbackArgument0_7 = io.zenoh.jni.qos.Priority.fromWire(raw9 as Int)
            callbackArgument0_8 = io.zenoh.jni.qos.CongestionControl.fromWire(raw10 as Int)
            callbackArgument0_9 = if (raw11 != 0L) requireNotNull(callbackOutput0_g0_g8_g0_0) else null
            callbackArgument0_10 = io.zenoh.jni.qos.Reliability.fromWire(raw12 as Int)
            callbackArgument0_11 = if (raw13 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw14 as ByteArray), raw15 as Long), raw16 as Long) else null
        } catch (failure: Throwable) {
            try { val owner = callbackOutput0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw1 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw11 != 0L) {
            try { val owner = callbackOutput0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw11 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11)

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
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { (if (history != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (history != null) requireNotNull(history) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_advanced_subscriber_declare_background_detect_publishers_subscriber_92946c8fde43a1bf(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}
