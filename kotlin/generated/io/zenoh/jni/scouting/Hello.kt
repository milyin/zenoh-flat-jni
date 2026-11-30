@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.scouting

public class Hello internal constructor(raw: Long) : io.zenoh.jni.NativeHandle(raw) {
    override val handleType: Long get() = 7516237455482846753L
    public fun take(): Hello = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Hello(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Hello_1eb1450ecbd32732(raw) }

    public fun getWhatami(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.WhatAmI> = __pb_call_hello_get_whatami_513df198d665e13c_default_1()): io.zenoh.jni.config.WhatAmI = __pb_call_hello_get_whatami_513df198d665e13c(this, onError)

    public fun getZid(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.ZenohId> = __pb_call_hello_get_zid_774f29e551bcdf20_default_1()): io.zenoh.jni.config.ZenohId = __pb_call_hello_get_zid_774f29e551bcdf20(this, onError)

    public fun getLocators(onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<String>> = __pb_call_hello_get_locators_0bb548bf2d591cb3_default_1()): kotlin.collections.List<String> = __pb_call_hello_get_locators_0bb548bf2d591cb3(this, onError)
}

private fun __pb_call_hello_get_whatami_513df198d665e13c_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.WhatAmI> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_hello_get_whatami_513df198d665e13c(h: io.zenoh.jni.scouting.Hello, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.WhatAmI>): io.zenoh.jni.config.WhatAmI = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { h } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_hello_get_whatami_513df198d665e13c(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.config.WhatAmI.fromWire(nativeResult)
    } finally { returnCapture.release() }
}

private fun __pb_call_hello_get_zid_774f29e551bcdf20_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.ZenohId> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_hello_get_zid_774f29e551bcdf20(h: io.zenoh.jni.scouting.Hello, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.ZenohId>): io.zenoh.jni.config.ZenohId = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { h } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_hello_get_zid_774f29e551bcdf20(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.config.ZenohId(nativeResult as ByteArray)
    } finally { returnCapture.release() }
}

private fun __pb_call_hello_get_locators_0bb548bf2d591cb3_default_1(): io.zenoh.jni.JniErrorHandler<kotlin.collections.List<String>> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_hello_get_locators_0bb548bf2d591cb3(h: io.zenoh.jni.scouting.Hello, onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<String>>): kotlin.collections.List<String> = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { h } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_hello_get_locators_0bb548bf2d591cb3(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    var outputbulkReader: io.zenoh.jni.BulkReader? = null
var outputbulkRange: io.zenoh.jni.BulkRange? = null
var outputbulkList: kotlin.collections.MutableList<String>? = null
outputbulkReader = io.zenoh.jni.BulkReader(nativeResult as ByteArray)
outputbulkRange = requireNotNull(outputbulkReader).rows(((requireNotNull(outputbulkReader).range((0) + io.zenoh.jni.BulkLayouts.r79427dd643a1b061.offsets[0])) as io.zenoh.jni.BulkRange?), io.zenoh.jni.BulkLayouts.r963ae3ba49e0cb2b.size)
outputbulkList = kotlin.collections.ArrayList(outputbulkRange!!.length)
for (outputbulkIndex in 0 until outputbulkRange!!.length) {
val outputbulkBase = outputbulkRange!!.offset + outputbulkIndex * io.zenoh.jni.BulkLayouts.r963ae3ba49e0cb2b.size


outputbulkList!!.add((requireNotNull(outputbulkReader).text((outputbulkBase) + io.zenoh.jni.BulkLayouts.r963ae3ba49e0cb2b.offsets[0])) as String)
}

requireNotNull(outputbulkList)
    } finally { returnCapture.release() }
}
