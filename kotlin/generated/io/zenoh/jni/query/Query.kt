@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.query

public class Query internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Query_6617157b3e534386(it) }) {
    override val handleType: Long get() = 9169545086330583537L
    public fun take(): Query = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Query(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Query_6617157b3e534386(raw) }

    public fun getKeyExpr(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_query_get_key_expr_95e0b04b208bf2d3_default_1()): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_query_get_key_expr_95e0b04b208bf2d3(this, onError)

    public fun getParameters(onError: io.zenoh.jni.JniErrorHandler<String> = __pb_call_query_get_parameters_7a93a15287e9a122_default_1()): String = __pb_call_query_get_parameters_7a93a15287e9a122(this, onError)

    public fun getPayload(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?> = __pb_call_query_get_payload_91eed70343c58f8a_default_1()): io.zenoh.jni.bytes.ZBytes? = __pb_call_query_get_payload_91eed70343c58f8a(this, onError)

    public fun getEncoding(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding?> = __pb_call_query_get_encoding_e31ab508f8a6c807_default_1()): io.zenoh.jni.bytes.Encoding? = __pb_call_query_get_encoding_e31ab508f8a6c807(this, onError)

    public fun getAttachment(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?> = __pb_call_query_get_attachment_5490031caf12ca06_default_1()): io.zenoh.jni.bytes.ZBytes? = __pb_call_query_get_attachment_5490031caf12ca06(this, onError)

    public fun getAcceptsReplies(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.ReplyKeyExpr> = __pb_call_query_get_accepts_replies_97bd6dc261207b8d_default_1()): io.zenoh.jni.query.ReplyKeyExpr = __pb_call_query_get_accepts_replies_97bd6dc261207b8d(this, onError)

    public fun replySuccess(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_success_a023e4151d27634e_default_13(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_query_reply_success_a023e4151d27634e(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, payload, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, timestamp, attachment, express, onBindingError, onError)

    public fun replySuccess(keyExpr: String, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_success_a023e4151d27634e_default_13(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.replySuccess(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, payload = payload, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, timestamp = timestamp, attachment = attachment, express = express, onBindingError = onBindingError, onError = onError)

    public fun replySuccess(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_success_a023e4151d27634e_default_13(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.replySuccess(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, payload = payload, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, timestamp = timestamp, attachment = attachment, express = express, onBindingError = onBindingError, onError = onError)

    public fun replyError(payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_error_51a8846390ee31de_default_7(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_query_reply_error_51a8846390ee31de(this, payload, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, onBindingError, onError)

    public fun replyDelete(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_delete_22a063419b0e4eff_default_7(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_query_reply_delete_22a063419b0e4eff(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, timestamp, attachment, express, onBindingError, onError)

    public fun replyDelete(keyExpr: String, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_delete_22a063419b0e4eff_default_7(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.replyDelete(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, timestamp = timestamp, attachment = attachment, express = express, onBindingError = onBindingError, onError = onError)

    public fun replyDelete(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_delete_22a063419b0e4eff_default_7(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.replyDelete(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, timestamp = timestamp, attachment = attachment, express = express, onBindingError = onBindingError, onError = onError)

    public fun replySample(sample: io.zenoh.jni.sample.Sample, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_query_reply_sample_ea6d906adeb15aff_default_2(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_query_reply_sample_ea6d906adeb15aff(this, sample, onBindingError, onError)
}

private fun __pb_call_query_get_key_expr_95e0b04b208bf2d3_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_get_key_expr_95e0b04b208bf2d3(q: io.zenoh.jni.query.Query, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { q } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_get_key_expr_95e0b04b208bf2d3(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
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

private fun __pb_call_query_get_parameters_7a93a15287e9a122_default_1(): io.zenoh.jni.JniErrorHandler<String> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_get_parameters_7a93a15287e9a122(q: io.zenoh.jni.query.Query, onError: io.zenoh.jni.JniErrorHandler<String>): String = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { q } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_get_parameters_7a93a15287e9a122(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
}

private fun __pb_call_query_get_payload_91eed70343c58f8a_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_get_payload_91eed70343c58f8a(q: io.zenoh.jni.query.Query, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?>): io.zenoh.jni.bytes.ZBytes? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { q } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_get_payload_91eed70343c58f8a(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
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

private fun __pb_call_query_get_encoding_e31ab508f8a6c807_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_get_encoding_e31ab508f8a6c807(q: io.zenoh.jni.query.Query, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding?>): io.zenoh.jni.bytes.Encoding? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { q } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_get_encoding_e31ab508f8a6c807(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.bytes.Encoding? = null
             if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Encoding_ad321d4f431010ef(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.bytes.Encoding? = null
        try {
            if (nativeResult != 0L) {
            output0 = io.zenoh.jni.bytes.Encoding(nativeResult)
            }
            if (nativeResult != 0L) requireNotNull(output0) else null
        } catch (failure: Throwable) {
            if (nativeResult != 0L) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Encoding_ad321d4f431010ef(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_query_get_attachment_5490031caf12ca06_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_get_attachment_5490031caf12ca06(q: io.zenoh.jni.query.Query, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.ZBytes?>): io.zenoh.jni.bytes.ZBytes? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { q } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_get_attachment_5490031caf12ca06(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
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

private fun __pb_call_query_get_accepts_replies_97bd6dc261207b8d_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.ReplyKeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_get_accepts_replies_97bd6dc261207b8d(q: io.zenoh.jni.query.Query, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.ReplyKeyExpr>): io.zenoh.jni.query.ReplyKeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { q } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_get_accepts_replies_97bd6dc261207b8d(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.query.ReplyKeyExpr.fromWire(nativeResult)
    } finally { returnCapture.release() }
}

private fun __pb_call_query_reply_success_a023e4151d27634e_default_13(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_reply_success_a023e4151d27634e(query: io.zenoh.jni.query.Query, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { query } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle2: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1, __pb_handle2) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { payload } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { __pb_handle2?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { (if (timestamp != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { if (timestamp != null) requireNotNull(timestamp).ntp64.toLong() else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument11 = try { if (timestamp != null) requireNotNull(timestamp).id else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument12 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument13 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument14 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument15 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_reply_success_a023e4151d27634e(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10, nativeArgument11, nativeArgument12, nativeArgument13, nativeArgument14, nativeArgument15) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_query_reply_error_51a8846390ee31de_default_7(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_reply_error_51a8846390ee31de(query: io.zenoh.jni.query.Query, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { query } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { payload } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_reply_error_51a8846390ee31de(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_query_reply_delete_22a063419b0e4eff_default_7(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_reply_delete_22a063419b0e4eff(query: io.zenoh.jni.query.Query, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, timestamp: io.zenoh.jni.time.Timestamp?, attachment: ByteArray?, express: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { query } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { (if (timestamp != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (timestamp != null) requireNotNull(timestamp).ntp64.toLong() else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (timestamp != null) requireNotNull(timestamp).id else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_reply_delete_22a063419b0e4eff(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_query_reply_sample_ea6d906adeb15aff_default_2(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_query_reply_sample_ea6d906adeb15aff(query: io.zenoh.jni.query.Query, sample: io.zenoh.jni.sample.Sample, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { query } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { sample } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_query_reply_sample_ea6d906adeb15aff(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}
