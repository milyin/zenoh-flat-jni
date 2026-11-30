@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.bytes

public class Encoding internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Encoding_ad321d4f431010ef(it) }) {
    override val handleType: Long get() = 4674517320471546195L
    public fun take(): Encoding = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Encoding(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Encoding_ad321d4f431010ef(raw) }

    public fun getId(onError: io.zenoh.jni.JniErrorHandler<Int> = __pb_call_encoding_get_id_1d66a59f2521759c_default_1()): Int = __pb_call_encoding_get_id_1d66a59f2521759c(this, onError)

    public fun getSchema(onError: io.zenoh.jni.JniErrorHandler<ByteArray?> = __pb_call_encoding_get_schema_7396b3545db8e60c_default_1()): ByteArray? = __pb_call_encoding_get_schema_7396b3545db8e60c(this, onError)

    public fun toStr(onError: io.zenoh.jni.JniErrorHandler<String> = __pb_call_encoding_to_string_d881c4aa643f8c13_default_1()): String = __pb_call_encoding_to_string_d881c4aa643f8c13(this, onError)

    public fun newClone(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = __pb_call_encoding_new_clone_931fef95d70c52ef_default_1()): io.zenoh.jni.bytes.Encoding = __pb_call_encoding_new_clone_931fef95d70c52ef(this, onError)

    public companion object {
        public fun newWithSchema(eVariant: Int, eVariant0Id: Int, eVariant0Schema: ByteArray?, eVariant1: io.zenoh.jni.bytes.Encoding?, schema: String, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = __pb_call_encoding_new_with_schema_f9714585f5ee3062_default_5()): io.zenoh.jni.bytes.Encoding = __pb_call_encoding_new_with_schema_f9714585f5ee3062(eVariant, eVariant0Id, eVariant0Schema, eVariant1, schema, onError)

        public fun newFromId(id: Int, schema: ByteArray?, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = __pb_call_encoding_new_from_id_4046f8613d2c21be_default_2()): io.zenoh.jni.bytes.Encoding = __pb_call_encoding_new_from_id_4046f8613d2c21be(id, schema, onError)

        public fun newFromString(s: String, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = __pb_call_encoding_new_from_string_ba3155a07a8505de_default_1()): io.zenoh.jni.bytes.Encoding = __pb_call_encoding_new_from_string_ba3155a07a8505de(s, onError)
    }
}

private fun __pb_call_encoding_get_id_1d66a59f2521759c_default_1(): io.zenoh.jni.JniErrorHandler<Int> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_encoding_get_id_1d66a59f2521759c(e: io.zenoh.jni.bytes.Encoding, onError: io.zenoh.jni.JniErrorHandler<Int>): Int = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { e } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_encoding_get_id_1d66a59f2521759c(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
}

private fun __pb_call_encoding_get_schema_7396b3545db8e60c_default_1(): io.zenoh.jni.JniErrorHandler<ByteArray?> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_encoding_get_schema_7396b3545db8e60c(e: io.zenoh.jni.bytes.Encoding, onError: io.zenoh.jni.JniErrorHandler<ByteArray?>): ByteArray? = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { e } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_encoding_get_schema_7396b3545db8e60c(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

                if (nativeResult != null) {
            }

if (nativeResult != null) nativeResult as ByteArray else null
    } finally { returnCapture.release() }
}

private fun __pb_call_encoding_to_string_d881c4aa643f8c13_default_1(): io.zenoh.jni.JniErrorHandler<String> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_encoding_to_string_d881c4aa643f8c13(e: io.zenoh.jni.bytes.Encoding, onError: io.zenoh.jni.JniErrorHandler<String>): String = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { e } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_encoding_to_string_d881c4aa643f8c13(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
}

private fun __pb_call_encoding_new_clone_931fef95d70c52ef_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_encoding_new_clone_931fef95d70c52ef(e: io.zenoh.jni.bytes.Encoding, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding>): io.zenoh.jni.bytes.Encoding = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { e } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_encoding_new_clone_931fef95d70c52ef(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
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

private fun __pb_call_encoding_new_with_schema_f9714585f5ee3062_default_5(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_encoding_new_with_schema_f9714585f5ee3062(eVariant: Int, eVariant0Id: Int, eVariant0Schema: ByteArray?, eVariant1: io.zenoh.jni.bytes.Encoding?, schema: String, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding>): io.zenoh.jni.bytes.Encoding = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { if (eVariant == 1) requireNotNull(eVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { eVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { eVariant0Id } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { if ((eVariant == 0) && (eVariant0Schema != null)) requireNotNull(requireNotNull(eVariant0Schema)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { schema } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_encoding_new_with_schema_f9714585f5ee3062(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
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

private fun __pb_call_encoding_new_from_id_4046f8613d2c21be_default_2(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_encoding_new_from_id_4046f8613d2c21be(id: Int, schema: ByteArray?, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding>): io.zenoh.jni.bytes.Encoding = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { id } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { if (schema != null) requireNotNull(requireNotNull(schema)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_encoding_new_from_id_4046f8613d2c21be(nativeArgument0, nativeArgument1, nativeArgument2) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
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

private fun __pb_call_encoding_new_from_string_ba3155a07a8505de_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_encoding_new_from_string_ba3155a07a8505de(s: String, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.bytes.Encoding>): io.zenoh.jni.bytes.Encoding = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_encoding_new_from_string_ba3155a07a8505de(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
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
