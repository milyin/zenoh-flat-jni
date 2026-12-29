@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.config

public class Config internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(it) }) {
    override val handleType: Long get() = 8182234590651916186L
    public fun take(): Config = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Config(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(raw) }

    public fun getJson(key: String, onBindingError: io.zenoh.jni.JniErrorHandler<String> = __pb_call_config_get_json_91e8a26183ef5f04_default_2(), onError: io.zenoh.jni.ErrorHandler<String>): String = __pb_call_config_get_json_91e8a26183ef5f04(this, key, onBindingError, onError)

    public fun newClone(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = __pb_call_config_new_clone_942991f87d0aae69_default_1()): io.zenoh.jni.config.Config = __pb_call_config_new_clone_942991f87d0aae69(this, onError)

    public fun insertJson5(key: String, `value`: String, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_config_insert_json5_4dd7c70eaba2e008_default_3(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_config_insert_json5_4dd7c70eaba2e008(this, key, `value`, onBindingError, onError)

    public companion object {
        public fun newDefault(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = __pb_call_config_new_default_0e743b064af201d3_default_0()): io.zenoh.jni.config.Config = __pb_call_config_new_default_0e743b064af201d3(onError)

        public fun newFromFile(path: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = __pb_call_config_new_from_file_eaf6242aa549f786_default_1(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = __pb_call_config_new_from_file_eaf6242aa549f786(path, onBindingError, onError)

        public fun newFromJson5(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = __pb_call_config_new_from_json5_1fcd6ca4968d4975_default_1(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = __pb_call_config_new_from_json5_1fcd6ca4968d4975(s, onBindingError, onError)

        public fun newFromYaml(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = __pb_call_config_new_from_yaml_dc394086c3763426_default_1(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = __pb_call_config_new_from_yaml_dc394086c3763426(s, onBindingError, onError)
    }
}

private fun __pb_call_config_get_json_91e8a26183ef5f04_default_2(): io.zenoh.jni.JniErrorHandler<String> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_config_get_json_91e8a26183ef5f04(c: io.zenoh.jni.config.Config, key: String, onBindingError: io.zenoh.jni.JniErrorHandler<String>, onError: io.zenoh.jni.ErrorHandler<String>): String = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { c } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { key } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_config_get_json_91e8a26183ef5f04(nativeArgument0, nativeArgument1, nativeArgument2) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    nativeResult as String
    } finally { returnCapture.release() }
}

private fun __pb_call_config_new_clone_942991f87d0aae69_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_config_new_clone_942991f87d0aae69(c: io.zenoh.jni.config.Config, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { c } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_config_new_clone_942991f87d0aae69(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.config.Config? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.config.Config? = null
        try {
            output0 = io.zenoh.jni.config.Config(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_config_insert_json5_4dd7c70eaba2e008_default_3(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_config_insert_json5_4dd7c70eaba2e008(c: io.zenoh.jni.config.Config, key: String, `value`: String, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { c } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { key } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { `value` } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_config_insert_json5_4dd7c70eaba2e008(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_config_new_default_0e743b064af201d3_default_0(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_config_new_default_0e743b064af201d3(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_config_new_default_0e743b064af201d3(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.config.Config? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onError.run(returnCapture.message) }

            var output0: io.zenoh.jni.config.Config? = null
        try {
            output0 = io.zenoh.jni.config.Config(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_config_new_from_file_eaf6242aa549f786_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_config_new_from_file_eaf6242aa549f786(path: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { path } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_config_new_from_file_eaf6242aa549f786(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.config.Config? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.config.Config? = null
        try {
            output0 = io.zenoh.jni.config.Config(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_config_new_from_json5_1fcd6ca4968d4975_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_config_new_from_json5_1fcd6ca4968d4975(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_config_new_from_json5_1fcd6ca4968d4975(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.config.Config? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.config.Config? = null
        try {
            output0 = io.zenoh.jni.config.Config(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_config_new_from_yaml_dc394086c3763426_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_config_new_from_yaml_dc394086c3763426(s: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.Config>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.config.Config>): io.zenoh.jni.config.Config = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { s } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_config_new_from_yaml_dc394086c3763426(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.config.Config? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.config.Config? = null
        try {
            output0 = io.zenoh.jni.config.Config(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Config_d7d05db8faaf2a74(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}
