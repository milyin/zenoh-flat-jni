@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.bytes

public val ENCODING_ZENOH_BYTES: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_zenoh_bytes_8a5d3259273dc3af_1484d12be3113ff4(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_ZENOH_BYTES_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_zenoh_bytes_id_20192374c544df00_e96aa95a4a2a6e55(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_ZENOH_STRING: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_zenoh_string_795f32f099c41512_97a1f9f78e8725ef(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_ZENOH_STRING_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_zenoh_string_id_6008f09c686f37ef_961306b69b7c24d2(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_ZENOH_SERIALIZED: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_zenoh_serialized_aae36f3a20a3c489_8e0c1cfc54ce8de3(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_ZENOH_SERIALIZED_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_zenoh_serialized_id_3e88d0ce7d0fdb22_c1b3e964af591320(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_OCTET_STREAM: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_octet_stream_d4d7d2de57522a93_4c30306f24793af4(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_OCTET_STREAM_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_octet_stream_id_8dd0a8fecfe0d868_3dda54420edfbe29(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_PLAIN: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_plain_a9ea9beef6746e7a_fd8c76121e4272f9(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_PLAIN_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_plain_id_b2a0664d27ac910b_865ead6d5e1c332a(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSON: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_json_0e74cac3c5a02b95_2a5031ec4b6cff87(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSON_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_json_id_e4410cfe9bf952b6_37688fd19482bf8c(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_JSON: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_json_f31ba2eb71c41c2d_f4658f764ce2c719(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_JSON_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_json_id_96cb39918c3ff9aa_16580f1c6e99f987(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_CDR: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_cdr_dddd36de0b89ee87_1b4b4f14f80e1ee8(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_CDR_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_cdr_id_12874d6af54badac_c8cd7635ada78b01(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_CBOR: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_cbor_ce28dd76af5ef5f7_cbc1ec533ba707eb(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_CBOR_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_cbor_id_3db4ce5d93a5cba4_35890e4280a06f9e(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_YAML: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_yaml_052b514f6c1a75f8_aaddc79d6635a683(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_YAML_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_yaml_id_e61ef39abe3f2e39_a5f86ad1cc6b10fa(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_YAML: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_yaml_3e22c9798be12090_2ee818f0466cdb47(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_YAML_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_yaml_id_367736512441d15d_d8677e8e4947389f(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_JSON5: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_json5_5a8a9f32a5992797_ebf99b4f2f3c25c9(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_JSON5_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_json5_id_2448653f833fed44_17819d5caa0e328a(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_PYTHON_SERIALIZED_OBJECT: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_python_serialized_object_e2fe773dc9574c2a_5a2dfd1d36620f69(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_PYTHON_SERIALIZED_OBJECT_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_python_serialized_object_id_a5f1d60760a6d213_f70bf11e0037b5cc(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_PROTOBUF: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_protobuf_1477dd7f83365010_5fe4281426b29678(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_PROTOBUF_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_protobuf_id_b873fc10f397ee85_527108d53665f7c3(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JAVA_SERIALIZED_OBJECT: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_java_serialized_object_b655232affcba196_bb17dba9c9620f33(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JAVA_SERIALIZED_OBJECT_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_java_serialized_object_id_a831610df2fe904f_e5bb27119422d2e0(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_OPENMETRICS_TEXT: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_openmetrics_text_e9cf779f7ca3be0e_09920144c086ae54(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_OPENMETRICS_TEXT_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_openmetrics_text_id_b4d65037b6b4b05b_e4d4358a9ff88992(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_PNG: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_png_16b17cb9038c0786_476f09dd7b66c2c9(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_PNG_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_png_id_f9458450274d1d27_e58076cf33d75327(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_JPEG: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_jpeg_7d2715fe79d9d11a_ee81f32151e5fa29(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_JPEG_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_jpeg_id_874404bc14173f03_e15c917120e5a4dc(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_GIF: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_gif_94b246b8b9e5a69b_d0321e2821294cab(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_GIF_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_gif_id_40c96ed744f24b08_446fd70f3c223513(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_BMP: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_bmp_793f77b8a9ef247e_938e2592641e9111(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_BMP_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_bmp_id_355d46d6ce5e7807_67cc4f15310cfa53(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_WEBP: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_webp_eaeb5cab7416eeae_6303519f479a363d(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_IMAGE_WEBP_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_image_webp_id_d5aebef574ee6a03_189bf139de3afeee(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_XML: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_xml_094b29de242bd351_b1848c67bcdb04e0(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_XML_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_xml_id_1419aeabdf1e6592_b46fea93c207d049(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_X_WWW_FORM_URLENCODED: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_x_www_form_urlencoded_43fccc9d952d9dab_60c2b423f1bee90a(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_X_WWW_FORM_URLENCODED_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_x_www_form_urlencoded_id_c0e94ca23ed4d7c0_c0e8785b151c2429(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_HTML: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_html_3fa465fcb652da12_6db21e095a31242f(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_HTML_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_html_id_0027923f35f7d043_dce5270b1bee633f(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_XML: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_xml_c8f6d35228e8c325_21f6be1d403c761e(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_XML_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_xml_id_e9b71ebccff7e89a_82b438ac10c96aa4(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_CSS: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_css_27fa97525ea605b3_3223a1cdecf19cfa(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_CSS_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_css_id_dc38d40d1ee62a2c_69b8c91bb19daae8(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_JAVASCRIPT: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_javascript_2f86891314881dca_14b97636907d5298(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_JAVASCRIPT_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_javascript_id_91e421abf2beea4b_a7755659179396d1(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_MARKDOWN: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_markdown_def9157d6dbd68e6_ba5d84b954cf7d38(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_MARKDOWN_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_markdown_id_562aa51bdbb1fc63_72cf6cd55da8d2f3(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_CSV: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_csv_27fa9a525ea60acc_04eec5a9da64b35e(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_TEXT_CSV_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_text_csv_id_84f4b9f3d93b6069_a23e0145bd28c12a(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_SQL: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_sql_6a4cc6de5b9a5394_77fecc4b0a1d5842(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_SQL_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_sql_id_0c84d39a4e0561e1_758a2a350cfa26f9(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_COAP_PAYLOAD: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_coap_payload_67eafd11ab6a648d_b6a466c2fc5d7c94(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_COAP_PAYLOAD_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_coap_payload_id_552ebdddcaa77b7e_7eea098c71aa79b5(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSON_PATCH_JSON: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_json_patch_json_2679865e6c0de0aa_eb35507805c071ed(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSON_PATCH_JSON_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_json_patch_json_id_f2d7382164fbb8b3_7e22f2ab743cf613(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSON_SEQ: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_json_seq_1dfadd0aba5ea881_38aaaecb7bbb1ce4(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSON_SEQ_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_json_seq_id_71e6b9f99c1f9a7e_012dd8150e4d607d(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSONPATH: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_jsonpath_8aa8dd9ea9aea7fa_24b3af7418d70b7c(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JSONPATH_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_jsonpath_id_ff537059c537a797_6a33e758c0bd028d(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JWT: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_jwt_91b2b3dde0e7cf55_8acd937d8a7c38d6(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_JWT_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_jwt_id_28d1079649d5c94a_e53f52fbb7fef5e9(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_MP4: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_mp4_ab531addef515bab_a3d506e5df805ab4(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_MP4_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_mp4_id_c961eb6cf6e873b0_a622cddd5c336939(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_SOAP_XML: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_soap_xml_ade83148d5edfd32_f8e5ef6a1b394970(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_SOAP_XML_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_soap_xml_id_50230e97d7e7944b_4d1fd4f11a0a08a1(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_YANG: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_yang_05357c4f6c23138e_69f987d47dcc47d7(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_APPLICATION_YANG_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_application_yang_id_7773927896becd7f_942cba244824329c(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_AAC: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_aac_374d3c60932b91dd_e6d9b85d4358dc03(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_AAC_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_aac_id_96dfe11040f0a26e_c76d082341b3878b(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_FLAC: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_flac_1e70551861c8ba33_f4cc491f5e7a754d(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_FLAC_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_flac_id_a226d7dc6cf6a190_08bd6a822936f39a(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_MP4: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_mp4_580d7f60a52f3245_5094825f9b767c73(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_MP4_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_mp4_id_40929d4c11208782_999b980a939ce443(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_OGG: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_ogg_48a77a609d022839_5898146bb8d778ad(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_OGG_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_ogg_id_1c3b4c53b3d9baee_67817c60dba2f42f(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_VORBIS: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_vorbis_59121d20cf827e58_b6a2efe057716e4f(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_AUDIO_VORBIS_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_audio_vorbis_id_b0f120eab2c595d5_2f122f7a89846948(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H261: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h261_07d339d590b24ae9_63a971afd2a58ed9(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H261_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h261_id_615150347560ef7a_1df733533e31eda8(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H263: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h263_07d337d590b24783_4c9494fa748773c9(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H263_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h263_id_df87dc2679181dcc_7fb9f76a35e94d90(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H264: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h264_07d33cd590b25002_c9b441c22fb23169(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H264_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h264_id_09d6de1b2f8800bf_d58e9b32f75451fc(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H265: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h265_07d33dd590b251b5_9895cdcbae25ac49(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H265_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h265_id_07844016078c8716_2c14a0144c48f92c(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H266: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h266_07d33ad590b24c9c_b4ec18620440c869(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_H266_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_h266_id_3020420abc8ad589_8a8c64336516b792(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_MP4: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_mp4_61b189a492244844_9ac150e1dcad1a23(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_MP4_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_mp4_id_2c6eca99590f3865_310d5326d94a2b27(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_OGG: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_ogg_74dd0ea49d85e954_8c251533b83ba85d(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_OGG_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_ogg_id_120b40450a7a0e75_a6c0af079bc51727(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_RAW: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_raw_e3d253a4dbe6d811_2144e5250dbfc037(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_RAW_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_raw_id_b99b3f906ebcc78a_6b22b43d6e2f8f83(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_VP8: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_vp8_c31946a4c9e9b219_94f59815c28316e5(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_VP8_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_vp8_id_4b7be86bc3dfce16_39c3625f249d0c1b(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_VP9: String by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<String> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_vp9_c31945a4c9e9b066_778db6383eb9a339(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult as String
    } finally { returnCapture.release() }
    }
}

public val ENCODING_VIDEO_VP9_ID: Int by kotlin.lazy {
    val onError = io.zenoh.jni.JniErrorHandler<Int> { message -> kotlin.error(message ?: "constant binding failed") }
    run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { run { val nativeArgument0 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call___pb_constant_encoding_video_vp9_id_4dce8670ebdb47bf_a15c44bc15daaa4f(nativeArgument0) } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    nativeResult
    } finally { returnCapture.release() }
    }
}
