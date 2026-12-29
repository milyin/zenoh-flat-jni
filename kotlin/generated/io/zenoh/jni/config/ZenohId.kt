@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.config

public data class ZenohId(
    public val bytes: kotlin.ByteArray
) {
    override fun equals(other: kotlin.Any?): kotlin.Boolean =
        this === other || (other is ZenohId &&
            this.bytes.contentEquals(other.bytes))
    override fun hashCode(): kotlin.Int = this.bytes.contentHashCode()
    override fun toString(): kotlin.String = "ZenohId(bytes=${this.bytes.contentToString()})"

    public fun toStr(onBindingError: io.zenoh.jni.JniErrorHandler<String> = __pb_call_zenoh_id_to_string_9e812f6079bc7373_default_1(), onError: io.zenoh.jni.ErrorHandler<String>): String = __pb_call_zenoh_id_to_string_9e812f6079bc7373(this, onBindingError, onError)
}

private fun __pb_call_zenoh_id_to_string_9e812f6079bc7373_default_1(): io.zenoh.jni.JniErrorHandler<String> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_zenoh_id_to_string_9e812f6079bc7373(z: io.zenoh.jni.config.ZenohId, onBindingError: io.zenoh.jni.JniErrorHandler<String>, onError: io.zenoh.jni.ErrorHandler<String>): String = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { z.bytes } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_zenoh_id_to_string_9e812f6079bc7373(nativeArgument0, nativeArgument1) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    nativeResult as String
    } finally { returnCapture.release() }
}
