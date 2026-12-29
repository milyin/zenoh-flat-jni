@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.keyexpr

public class KeyExpr internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(it) }) {
    override val handleType: Long get() = 7498033497138223983L
    public fun take(): KeyExpr = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = KeyExpr(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(raw) }

    public fun asStr(onError: io.zenoh.jni.JniErrorHandler<String> = __pb_call_keyexpr_as_str_a7d96f1ca33cf84b_default_1()): String = __pb_call_keyexpr_as_str_a7d96f1ca33cf84b(this, onError)

    public fun newClone(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_clone_e0ed3bda959e9bcc_default_1()): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_keyexpr_new_clone_e0ed3bda959e9bcc(this, onError)

    public fun toStr(onError: io.zenoh.jni.JniErrorHandler<String> = __pb_call_keyexpr_to_string_d4430e9ab99571ba_default_1()): String = __pb_call_keyexpr_to_string_d4430e9ab99571ba(this, onError)

    public fun intersects(bVariant: Int, bVariant0S: String?, bVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_keyexpr_intersects_b2fd13ee11ca346f_default_4()): Boolean = __pb_call_keyexpr_intersects_b2fd13ee11ca346f(this, bVariant, bVariant0S, bVariant1, onError)

    public fun intersects(b: String, onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_keyexpr_intersects_b2fd13ee11ca346f_default_4()): Boolean = this.intersects(bVariant = 0, bVariant0S = b, bVariant1 = null, onError = onError)

    public fun intersects(b: io.zenoh.jni.keyexpr.KeyExpr, onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_keyexpr_intersects_b2fd13ee11ca346f_default_4()): Boolean = this.intersects(bVariant = 1, bVariant0S = null, bVariant1 = b, onError = onError)

    public fun includes(bVariant: Int, bVariant0S: String?, bVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_keyexpr_includes_a7135a5042aabcf5_default_4()): Boolean = __pb_call_keyexpr_includes_a7135a5042aabcf5(this, bVariant, bVariant0S, bVariant1, onError)

    public fun includes(b: String, onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_keyexpr_includes_a7135a5042aabcf5_default_4()): Boolean = this.includes(bVariant = 0, bVariant0S = b, bVariant1 = null, onError = onError)

    public fun includes(b: io.zenoh.jni.keyexpr.KeyExpr, onError: io.zenoh.jni.JniErrorHandler<Boolean> = __pb_call_keyexpr_includes_a7135a5042aabcf5_default_4()): Boolean = this.includes(bVariant = 1, bVariant0S = null, bVariant1 = b, onError = onError)

    public fun relationTo(bVariant: Int, bVariant0S: String?, bVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.SetIntersectionLevel> = __pb_call_keyexpr_relation_to_9f3e4906aa23c53a_default_4()): io.zenoh.jni.keyexpr.SetIntersectionLevel = __pb_call_keyexpr_relation_to_9f3e4906aa23c53a(this, bVariant, bVariant0S, bVariant1, onError)

    public fun relationTo(b: String, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.SetIntersectionLevel> = __pb_call_keyexpr_relation_to_9f3e4906aa23c53a_default_4()): io.zenoh.jni.keyexpr.SetIntersectionLevel = this.relationTo(bVariant = 0, bVariant0S = b, bVariant1 = null, onError = onError)

    public fun relationTo(b: io.zenoh.jni.keyexpr.KeyExpr, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.SetIntersectionLevel> = __pb_call_keyexpr_relation_to_9f3e4906aa23c53a_default_4()): io.zenoh.jni.keyexpr.SetIntersectionLevel = this.relationTo(bVariant = 1, bVariant0S = null, bVariant1 = b, onError = onError)

    public companion object {
        public fun newTryFrom(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_try_from_8fa1d1f17811ad0e_default_1(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_keyexpr_new_try_from_8fa1d1f17811ad0e(s, onBindingError, onError)

        public fun newAutocanonize(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_autocanonize_58bb2a2de04ed236_default_1(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_keyexpr_new_autocanonize_58bb2a2de04ed236(s, onBindingError, onError)

        public fun newJoin(aVariant: Int, aVariant0S: String?, aVariant1: io.zenoh.jni.keyexpr.KeyExpr?, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_join_58b319d36ac5582d_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_keyexpr_new_join_58b319d36ac5582d(aVariant, aVariant0S, aVariant1, b, onBindingError, onError)

        public fun newJoin(a: String, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_join_58b319d36ac5582d_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = this.newJoin(aVariant = 0, aVariant0S = a, aVariant1 = null, b = b, onBindingError = onBindingError, onError = onError)

        public fun newJoin(a: io.zenoh.jni.keyexpr.KeyExpr, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_join_58b319d36ac5582d_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = this.newJoin(aVariant = 1, aVariant0S = null, aVariant1 = a, b = b, onBindingError = onBindingError, onError = onError)

        public fun newConcat(aVariant: Int, aVariant0S: String?, aVariant1: io.zenoh.jni.keyexpr.KeyExpr?, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_concat_0b1e7372cb00b5cf_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_keyexpr_new_concat_0b1e7372cb00b5cf(aVariant, aVariant0S, aVariant1, b, onBindingError, onError)

        public fun newConcat(a: String, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_concat_0b1e7372cb00b5cf_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = this.newConcat(aVariant = 0, aVariant0S = a, aVariant1 = null, b = b, onBindingError = onBindingError, onError = onError)

        public fun newConcat(a: io.zenoh.jni.keyexpr.KeyExpr, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_keyexpr_new_concat_0b1e7372cb00b5cf_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = this.newConcat(aVariant = 1, aVariant0S = null, aVariant1 = a, b = b, onBindingError = onBindingError, onError = onError)
    }
}

private fun __pb_call_keyexpr_as_str_a7d96f1ca33cf84b_default_1(): io.zenoh.jni.JniErrorHandler<String> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_as_str_a7d96f1ca33cf84b(ke: io.zenoh.jni.keyexpr.KeyExpr, onError: io.zenoh.jni.JniErrorHandler<String>): String = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { ke } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_as_str_a7d96f1ca33cf84b(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
}

private fun __pb_call_keyexpr_new_clone_e0ed3bda959e9bcc_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_new_clone_e0ed3bda959e9bcc(ke: io.zenoh.jni.keyexpr.KeyExpr, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { ke } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_new_clone_e0ed3bda959e9bcc(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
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

private fun __pb_call_keyexpr_to_string_d4430e9ab99571ba_default_1(): io.zenoh.jni.JniErrorHandler<String> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_to_string_d4430e9ab99571ba(ke: io.zenoh.jni.keyexpr.KeyExpr, onError: io.zenoh.jni.JniErrorHandler<String>): String = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { ke } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_to_string_d4430e9ab99571ba(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
}

private fun __pb_call_keyexpr_new_try_from_8fa1d1f17811ad0e_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_new_try_from_8fa1d1f17811ad0e(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_new_try_from_8fa1d1f17811ad0e(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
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

private fun __pb_call_keyexpr_new_autocanonize_58bb2a2de04ed236_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_new_autocanonize_58bb2a2de04ed236(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_new_autocanonize_58bb2a2de04ed236(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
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

private fun __pb_call_keyexpr_new_join_58b319d36ac5582d_default_4(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_new_join_58b319d36ac5582d(aVariant: Int, aVariant0S: String?, aVariant1: io.zenoh.jni.keyexpr.KeyExpr?, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { if (aVariant == 1) requireNotNull(aVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { aVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { aVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { b } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_new_join_58b319d36ac5582d(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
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

private fun __pb_call_keyexpr_new_concat_0b1e7372cb00b5cf_default_4(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_new_concat_0b1e7372cb00b5cf(aVariant: Int, aVariant0S: String?, aVariant1: io.zenoh.jni.keyexpr.KeyExpr?, b: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { if (aVariant == 1) requireNotNull(aVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { aVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { aVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { b } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_new_concat_0b1e7372cb00b5cf(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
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

private fun __pb_call_keyexpr_intersects_b2fd13ee11ca346f_default_4(): io.zenoh.jni.JniErrorHandler<Boolean> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_intersects_b2fd13ee11ca346f(a: io.zenoh.jni.keyexpr.KeyExpr, bVariant: Int, bVariant0S: String?, bVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onError: io.zenoh.jni.JniErrorHandler<Boolean>): Boolean = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { a } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (bVariant == 1) requireNotNull(bVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { bVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { bVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_intersects_b2fd13ee11ca346f(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
}

private fun __pb_call_keyexpr_includes_a7135a5042aabcf5_default_4(): io.zenoh.jni.JniErrorHandler<Boolean> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_includes_a7135a5042aabcf5(a: io.zenoh.jni.keyexpr.KeyExpr, bVariant: Int, bVariant0S: String?, bVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onError: io.zenoh.jni.JniErrorHandler<Boolean>): Boolean = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { a } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (bVariant == 1) requireNotNull(bVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { bVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { bVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_includes_a7135a5042aabcf5(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
}

private fun __pb_call_keyexpr_relation_to_9f3e4906aa23c53a_default_4(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.SetIntersectionLevel> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_keyexpr_relation_to_9f3e4906aa23c53a(a: io.zenoh.jni.keyexpr.KeyExpr, bVariant: Int, bVariant0S: String?, bVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.SetIntersectionLevel>): io.zenoh.jni.keyexpr.SetIntersectionLevel = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { a } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (bVariant == 1) requireNotNull(bVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { bVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { bVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_keyexpr_relation_to_9f3e4906aa23c53a(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.keyexpr.SetIntersectionLevel.fromWire(nativeResult)
    } finally { returnCapture.release() }
}
