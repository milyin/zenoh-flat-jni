@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.time

public class TimestampStack internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_TimestampStack_ffb174d181feb198(it) }) {
    override val handleType: Long get() = -2624129555540027351L
    public fun take(): TimestampStack = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = TimestampStack(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_TimestampStack_ffb174d181feb198(raw) }

    public fun getInstrumentation(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampInstrumentation> = __pb_call_timestamp_stack_get_instrumentation_f18c6a1544045d78_default_1()): io.zenoh.jni.time.TimestampInstrumentation = __pb_call_timestamp_stack_get_instrumentation_f18c6a1544045d78(this, onError)

    public fun getRecords(onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.time.TimestampStackRecord>> = __pb_call_timestamp_stack_get_records_2ba4cf79064e500d_default_1()): kotlin.collections.List<io.zenoh.jni.time.TimestampStackRecord> = __pb_call_timestamp_stack_get_records_2ba4cf79064e500d(this, onError)
}

private fun __pb_call_timestamp_stack_get_instrumentation_f18c6a1544045d78_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampInstrumentation> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_timestamp_stack_get_instrumentation_f18c6a1544045d78(s: io.zenoh.jni.time.TimestampStack, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampInstrumentation>): io.zenoh.jni.time.TimestampInstrumentation = run {
    val returnCapture = io.zenoh.jni.Return_Boolean_Boolean_Boolean3_ErrorEmpty_7649d7c0073d6164.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_timestamp_stack_get_instrumentation_f18c6a1544045d78(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.time.TimestampInstrumentation(returnCapture.s0, returnCapture.s1, returnCapture.s2)
    } finally { returnCapture.release() }
}

private fun __pb_call_timestamp_stack_get_records_2ba4cf79064e500d_default_1(): io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.time.TimestampStackRecord>> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_timestamp_stack_get_records_2ba4cf79064e500d(s: io.zenoh.jni.time.TimestampStack, onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.time.TimestampStackRecord>>): kotlin.collections.List<io.zenoh.jni.time.TimestampStackRecord> = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_timestamp_stack_get_records_2ba4cf79064e500d(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    var outputbulkReader: io.zenoh.jni.BulkReader? = null
var outputbulkRange: io.zenoh.jni.BulkRange? = null
var outputbulkList: kotlin.collections.MutableList<io.zenoh.jni.time.TimestampStackRecord>? = null
outputbulkReader = io.zenoh.jni.BulkReader(nativeResult as ByteArray)
outputbulkRange = requireNotNull(outputbulkReader).rows(((requireNotNull(outputbulkReader).range((0) + io.zenoh.jni.BulkLayouts.r8157106ee633f371.offsets[0])) as io.zenoh.jni.BulkRange?), io.zenoh.jni.BulkLayouts.r8e75f551fb3ff1bb.size)
outputbulkList = kotlin.collections.ArrayList(outputbulkRange!!.length)
for (outputbulkIndex in 0 until outputbulkRange!!.length) {
val outputbulkBase = outputbulkRange!!.offset + outputbulkIndex * io.zenoh.jni.BulkLayouts.r8e75f551fb3ff1bb.size
var outputbulkItem_g1_g0_enumValue: io.zenoh.jni.time.InstrumentationTimestamp? = null

outputbulkItem_g1_g0_enumValue = when ((requireNotNull(outputbulkReader).int((outputbulkBase) + io.zenoh.jni.BulkLayouts.r8e75f551fb3ff1bb.offsets[1])) as Int) { 0 -> {  io.zenoh.jni.time.InstrumentationTimestamp.Uhlc(io.zenoh.jni.time.Timestamp(((requireNotNull(outputbulkReader).long((outputbulkBase) + io.zenoh.jni.BulkLayouts.r8e75f551fb3ff1bb.offsets[2])) as Long).toULong(), (requireNotNull(outputbulkReader).bytes((outputbulkBase) + io.zenoh.jni.BulkLayouts.r8e75f551fb3ff1bb.offsets[3])) as ByteArray)) }
1 -> {  io.zenoh.jni.time.InstrumentationTimestamp.Custom((requireNotNull(outputbulkReader).bytes((outputbulkBase) + io.zenoh.jni.BulkLayouts.r8e75f551fb3ff1bb.offsets[4])) as ByteArray) }
 else -> error("invalid native enum tag") }

outputbulkList!!.add(io.zenoh.jni.time.TimestampStackRecord(io.zenoh.jni.time.InterceptionPoint.fromWire((requireNotNull(outputbulkReader).int((outputbulkBase) + io.zenoh.jni.BulkLayouts.r8e75f551fb3ff1bb.offsets[0])) as Int), requireNotNull(outputbulkItem_g1_g0_enumValue)))
}

requireNotNull(outputbulkList)
    } finally { returnCapture.release() }
}
