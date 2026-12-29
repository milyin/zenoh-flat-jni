@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.scouting

public fun scout(whatami: Int, config: io.zenoh.jni.config.Config?, callback: io.zenoh.jni.scouting.HelloCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.scouting.Scout> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.scouting.Scout>): io.zenoh.jni.scouting.Scout = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { if (config != null) (if (true) requireNotNull(config) else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { whatami } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: Int, raw1: ByteArray?, raw2: ByteArray?) {
        var callbackCleanupFailure: Throwable? = null
var callbackOutput0_g2_g0_bulkReader: io.zenoh.jni.BulkReader? = null
var callbackOutput0_g2_g0_bulkRange: io.zenoh.jni.BulkRange? = null
var callbackOutput0_g2_g0_bulkList: kotlin.collections.MutableList<String>? = null
        lateinit var callbackArgument0_0: io.zenoh.jni.config.WhatAmI
        lateinit var callbackArgument0_1: io.zenoh.jni.config.ZenohId
        lateinit var callbackArgument0_2: kotlin.collections.List<String>
        try {
callbackOutput0_g2_g0_bulkReader = io.zenoh.jni.BulkReader(raw2 as ByteArray)
callbackOutput0_g2_g0_bulkRange = requireNotNull(callbackOutput0_g2_g0_bulkReader).rows(((requireNotNull(callbackOutput0_g2_g0_bulkReader).range((0) + io.zenoh.jni.BulkLayouts.r79427dd643a1b061.offsets[0])) as io.zenoh.jni.BulkRange?), io.zenoh.jni.BulkLayouts.r963ae3ba49e0cb2b.size)
callbackOutput0_g2_g0_bulkList = kotlin.collections.ArrayList(callbackOutput0_g2_g0_bulkRange!!.length)
for (callbackOutput0_g2_g0_bulkIndex in 0 until callbackOutput0_g2_g0_bulkRange!!.length) {
val callbackOutput0_g2_g0_bulkBase = callbackOutput0_g2_g0_bulkRange!!.offset + callbackOutput0_g2_g0_bulkIndex * io.zenoh.jni.BulkLayouts.r963ae3ba49e0cb2b.size


callbackOutput0_g2_g0_bulkList!!.add((requireNotNull(callbackOutput0_g2_g0_bulkReader).text((callbackOutput0_g2_g0_bulkBase) + io.zenoh.jni.BulkLayouts.r963ae3ba49e0cb2b.offsets[0])) as String)
}
            callbackArgument0_0 = io.zenoh.jni.config.WhatAmI.fromWire(raw0 as Int)
            callbackArgument0_1 = io.zenoh.jni.config.ZenohId(raw1 as ByteArray)
            callbackArgument0_2 = requireNotNull(callbackOutput0_g2_g0_bulkList)
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { object {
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
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_scout_4f6872f442660622(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.scouting.Scout? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Scout_c839f665570fea5c(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.scouting.Scout? = null
        try {
            output0 = io.zenoh.jni.scouting.Scout(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Scout_c839f665570fea5c(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}
