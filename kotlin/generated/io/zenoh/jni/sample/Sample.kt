@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.sample

public class Sample internal constructor(raw: Long) : io.zenoh.jni.NativeHandle(raw) {
    override val handleType: Long get() = 8200712551598905590L
    public fun take(): Sample = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Sample(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Sample_79cbac34c906b490(raw) }

    public fun getKeyExpr(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_sample_get_key_expr_91f8964345d0e5f6_default_1()): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_sample_get_key_expr_91f8964345d0e5f6(this, onError)

    public fun getPayload(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = __pb_call_sample_get_payload_ef5564b7ce881ae3_default_1()): io.zenoh.jni.bytes.ZBytes = __pb_call_sample_get_payload_ef5564b7ce881ae3(this, onError)

    public fun getEncoding(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = __pb_call_sample_get_encoding_568e78b1e0bffdb6_default_1()): io.zenoh.jni.bytes.Encoding = __pb_call_sample_get_encoding_568e78b1e0bffdb6(this, onError)

    public fun getKind(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.SampleKind> = __pb_call_sample_get_kind_ad1f1adac7a9d278_default_1()): io.zenoh.jni.sample.SampleKind = __pb_call_sample_get_kind_ad1f1adac7a9d278(this, onError)

    public fun getTimestamp(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.Timestamp?> = __pb_call_sample_get_timestamp_f3ce71393f1b6e72_default_1()): io.zenoh.jni.time.Timestamp? = __pb_call_sample_get_timestamp_f3ce71393f1b6e72(this, onError)

    public fun getExpress(onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_sample_get_express_6f248b849bc0e6a7_default_1()): Boolean = __pb_call_sample_get_express_6f248b849bc0e6a7(this, onError)

    public fun getPriority(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.Priority> = __pb_call_sample_get_priority_d15ea935c2a94650_default_1()): io.zenoh.jni.qos.Priority = __pb_call_sample_get_priority_d15ea935c2a94650(this, onError)

    public fun getCongestionControl(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.CongestionControl> = __pb_call_sample_get_congestion_control_c676d6b47fdce96f_default_1()): io.zenoh.jni.qos.CongestionControl = __pb_call_sample_get_congestion_control_c676d6b47fdce96f(this, onError)

    public fun getAttachment(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?> = __pb_call_sample_get_attachment_1f404ac304ef74bb_default_1()): io.zenoh.jni.bytes.ZBytes? = __pb_call_sample_get_attachment_1f404ac304ef74bb(this, onError)

    public fun getReliability(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.Reliability> = __pb_call_sample_get_reliability_aa8466a78d445d20_default_1()): io.zenoh.jni.qos.Reliability = __pb_call_sample_get_reliability_aa8466a78d445d20(this, onError)

    public fun getSourceInfo(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.SourceInfo?> = __pb_call_sample_get_source_info_0460a30c22ffeb60_default_1()): io.zenoh.jni.sample.SourceInfo? = __pb_call_sample_get_source_info_0460a30c22ffeb60(this, onError)

    public fun getTimestampStack(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampStack?> = __pb_call_sample_get_timestamp_stack_e3dea0c15d324bf4_default_1()): io.zenoh.jni.time.TimestampStack? = __pb_call_sample_get_timestamp_stack_e3dea0c15d324bf4(this, onError)
}

private fun __pb_call_sample_get_key_expr_91f8964345d0e5f6_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_key_expr_91f8964345d0e5f6(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_key_expr_91f8964345d0e5f6(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
        try {
            output0 = io.zenoh.jni.keyexpr.KeyExpr(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_payload_ef5564b7ce881ae3_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_payload_ef5564b7ce881ae3(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes>): io.zenoh.jni.bytes.ZBytes = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_payload_ef5564b7ce881ae3(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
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

private fun __pb_call_sample_get_encoding_568e78b1e0bffdb6_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_encoding_568e78b1e0bffdb6(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding>): io.zenoh.jni.bytes.Encoding = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_encoding_568e78b1e0bffdb6(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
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

private fun __pb_call_sample_get_kind_ad1f1adac7a9d278_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.SampleKind> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_kind_ad1f1adac7a9d278(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.SampleKind>): io.zenoh.jni.sample.SampleKind = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_kind_ad1f1adac7a9d278(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.sample.SampleKind.fromWire(nativeResult)
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_timestamp_f3ce71393f1b6e72_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.Timestamp?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_timestamp_f3ce71393f1b6e72(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.Timestamp?>): io.zenoh.jni.time.Timestamp? = run {
    val returnCapture = io.zenoh.jni.Return_Int_Long_ByteArray3_ErrorEmpty_2786df6adfff0cf3.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_timestamp_f3ce71393f1b6e72(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

                if (returnCapture.s0 == 1) {
            }

if (returnCapture.s0 == 1) io.zenoh.jni.time.Timestamp((returnCapture.s1).toULong(), returnCapture.s2 as ByteArray) else null
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_express_6f248b849bc0e6a7_default_1(): io.zenoh.jni.JniErrorHandler<Boolean> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_express_6f248b849bc0e6a7(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<Boolean>): Boolean = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_express_6f248b849bc0e6a7(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_priority_d15ea935c2a94650_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.Priority> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_priority_d15ea935c2a94650(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.Priority>): io.zenoh.jni.qos.Priority = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_priority_d15ea935c2a94650(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.qos.Priority.fromWire(nativeResult)
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_congestion_control_c676d6b47fdce96f_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.CongestionControl> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_congestion_control_c676d6b47fdce96f(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.CongestionControl>): io.zenoh.jni.qos.CongestionControl = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_congestion_control_c676d6b47fdce96f(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.qos.CongestionControl.fromWire(nativeResult)
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_attachment_1f404ac304ef74bb_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_attachment_1f404ac304ef74bb(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?>): io.zenoh.jni.bytes.ZBytes? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_attachment_1f404ac304ef74bb(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.bytes.ZBytes? = null
             if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.bytes.ZBytes? = null
        try {
            if (nativeResult != 0L) {
            output0 = io.zenoh.jni.bytes.ZBytes(nativeResult)
            }
            if (nativeResult != 0L) requireNotNull(output0) else null
        } catch (failure: Throwable) {
            if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_reliability_aa8466a78d445d20_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.Reliability> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_reliability_aa8466a78d445d20(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.qos.Reliability>): io.zenoh.jni.qos.Reliability = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_reliability_aa8466a78d445d20(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.qos.Reliability.fromWire(nativeResult)
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_source_info_0460a30c22ffeb60_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.SourceInfo?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_source_info_0460a30c22ffeb60(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.sample.SourceInfo?>): io.zenoh.jni.sample.SourceInfo? = run {
    val returnCapture = io.zenoh.jni.Return_Int_ByteArray_Long4_ErrorEmpty_2200ff083c9695a6.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_source_info_0460a30c22ffeb60(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

                if (returnCapture.s0 == 1) {
            }

if (returnCapture.s0 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(returnCapture.s1 as ByteArray), returnCapture.s2), returnCapture.s3) else null
    } finally { returnCapture.release() }
}

private fun __pb_call_sample_get_timestamp_stack_e3dea0c15d324bf4_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampStack?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_sample_get_timestamp_stack_e3dea0c15d324bf4(s: io.zenoh.jni.sample.Sample, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.time.TimestampStack?>): io.zenoh.jni.time.TimestampStack? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_sample_get_timestamp_stack_e3dea0c15d324bf4(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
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
