package io.zenoh.jni

internal object JNINative {
    init { io.zenoh.jni.NativeLibrary.ensureLoaded() }
    @JvmStatic external fun drop_AdvancedPublisher_c3bbb9534a07f01e(id: Long)
    @JvmStatic external fun drop_AdvancedSubscriber_f9e086bd5e9c2354(id: Long)
    @JvmStatic external fun drop_Config_d7d05db8faaf2a74(id: Long)
    @JvmStatic external fun drop_Encoding_ad321d4f431010ef(id: Long)
    @JvmStatic external fun drop_Hello_1eb1450ecbd32732(id: Long)
    @JvmStatic external fun drop_KeyExpr_e70587c32b0ad53e(id: Long)
    @JvmStatic external fun drop_LivelinessToken_0a6996f31a5ffa43(id: Long)
    @JvmStatic external fun drop_MatchingListener_2d0406b41596ff33(id: Long)
    @JvmStatic external fun drop_Publisher_a65a328981a5ac82(id: Long)
    @JvmStatic external fun drop_Querier_41423cda763da995(id: Long)
    @JvmStatic external fun drop_Query_6617157b3e534386(id: Long)
    @JvmStatic external fun drop_Queryable_e5325675072d6472(id: Long)
    @JvmStatic external fun drop_Reply_4c4caba8f9fce5a6(id: Long)
    @JvmStatic external fun drop_ReplyError_c5233d27fa5db772(id: Long)
    @JvmStatic external fun drop_Sample_79cbac34c906b490(id: Long)
    @JvmStatic external fun drop_SampleMissListener_a6db8a6246927dd6(id: Long)
    @JvmStatic external fun drop_Scout_c839f665570fea5c(id: Long)
    @JvmStatic external fun drop_Session_2f04eec94c8ba1e2(id: Long)
    @JvmStatic external fun drop_Subscriber_81e59bc1300040ee(id: Long)
    @JvmStatic external fun drop_TimestampStack_ffb174d181feb198(id: Long)
    @JvmStatic external fun drop_ZBytes_a5104518053d59cb(id: Long)
    @JvmStatic external fun payloadEnumSchema(): Long
    init { require(payloadEnumSchema() == 7468254837543453460L) { "incompatible payload enum tag mapping" } }
    @JvmStatic external fun bulkLayouts(): LongArray
    @JvmStatic external fun call_keyexpr_as_str_a7d96f1ca33cf84b(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_keyexpr_new_clone_e0ed3bda959e9bcc(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_keyexpr_to_string_d4430e9ab99571ba(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_keyexpr_new_try_from_8fa1d1f17811ad0e(p0_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_keyexpr_new_autocanonize_58bb2a2de04ed236(p0_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_keyexpr_new_join_58b319d36ac5582d(p0_w1: Int, p0_w5: String?, p0_w8: Long, p1_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_keyexpr_new_concat_0b1e7372cb00b5cf(p0_w1: Int, p0_w5: String?, p0_w8: Long, p1_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_keyexpr_intersects_b2fd13ee11ca346f(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Boolean
    @JvmStatic external fun call_keyexpr_includes_a7135a5042aabcf5(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Boolean
    @JvmStatic external fun call_keyexpr_relation_to_9f3e4906aa23c53a(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_config_get_json_91e8a26183ef5f04(p0_w1: Long, p1_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): String?
    @JvmStatic external fun call_config_new_clone_942991f87d0aae69(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_config_insert_json5_4dd7c70eaba2e008(p0_w1: Long, p1_w1: String?, p2_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_config_new_default_0e743b064af201d3(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_config_new_from_file_eaf6242aa549f786(p0_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_config_new_from_json5_1fcd6ca4968d4975(p0_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_config_new_from_yaml_dc394086c3763426(p0_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_zenoh_id_to_string_9e812f6079bc7373(p0_w2_f0: ByteArray?, returns: Return_Empty_ErrorString1_6b62d91b16305083): String?
    @JvmStatic external fun call_hello_get_whatami_513df198d665e13c(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_hello_get_zid_774f29e551bcdf20(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_hello_get_locators_0bb548bf2d591cb3(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_scout_4f6872f442660622(p0_w1: Int, p1_w3: Long, p2_callback: Any?, p3_callback: Any?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_init_android_logs_351eb4511e5c1cce(p0_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Unit
    @JvmStatic external fun call_try_init_zenoh_logs_from_env_76352b4f817d9232(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Unit
    @JvmStatic external fun call_init_zenoh_logs_from_env_or_612f7614c09de08b(p0_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Unit
    @JvmStatic external fun call_zbytes_to_bytes_a137c674dbc97556(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_zbytes_new_clone_ba1907188f999281(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_zbytes_new_from_vec_bcbd045978c549e8(p0_w1: ByteArray?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_encoding_get_id_1d66a59f2521759c(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_encoding_get_schema_7396b3545db8e60c(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_encoding_to_string_d881c4aa643f8c13(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_encoding_new_clone_931fef95d70c52ef(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_encoding_new_with_schema_f9714585f5ee3062(p0_w1: Int, p0_w5: Int, p0_w9: ByteArray?, p0_w12: Long, p1_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_encoding_new_from_id_4046f8613d2c21be(p0_w1: Int, p1_w3: ByteArray?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_encoding_new_from_string_ba3155a07a8505de(p0_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call___pb_constant_encoding_zenoh_bytes_8a5d3259273dc3af_1484d12be3113ff4(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_zenoh_bytes_id_20192374c544df00_e96aa95a4a2a6e55(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_zenoh_string_795f32f099c41512_97a1f9f78e8725ef(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_zenoh_string_id_6008f09c686f37ef_961306b69b7c24d2(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_zenoh_serialized_aae36f3a20a3c489_8e0c1cfc54ce8de3(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_zenoh_serialized_id_3e88d0ce7d0fdb22_c1b3e964af591320(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_octet_stream_d4d7d2de57522a93_4c30306f24793af4(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_octet_stream_id_8dd0a8fecfe0d868_3dda54420edfbe29(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_plain_a9ea9beef6746e7a_fd8c76121e4272f9(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_plain_id_b2a0664d27ac910b_865ead6d5e1c332a(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_json_0e74cac3c5a02b95_2a5031ec4b6cff87(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_json_id_e4410cfe9bf952b6_37688fd19482bf8c(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_json_f31ba2eb71c41c2d_f4658f764ce2c719(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_json_id_96cb39918c3ff9aa_16580f1c6e99f987(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_cdr_dddd36de0b89ee87_1b4b4f14f80e1ee8(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_cdr_id_12874d6af54badac_c8cd7635ada78b01(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_cbor_ce28dd76af5ef5f7_cbc1ec533ba707eb(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_cbor_id_3db4ce5d93a5cba4_35890e4280a06f9e(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_yaml_052b514f6c1a75f8_aaddc79d6635a683(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_yaml_id_e61ef39abe3f2e39_a5f86ad1cc6b10fa(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_yaml_3e22c9798be12090_2ee818f0466cdb47(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_yaml_id_367736512441d15d_d8677e8e4947389f(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_json5_5a8a9f32a5992797_ebf99b4f2f3c25c9(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_json5_id_2448653f833fed44_17819d5caa0e328a(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_python_serialized_object_e2fe773dc9574c2a_5a2dfd1d36620f69(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_python_serialized_object_id_a5f1d60760a6d213_f70bf11e0037b5cc(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_protobuf_1477dd7f83365010_5fe4281426b29678(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_protobuf_id_b873fc10f397ee85_527108d53665f7c3(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_java_serialized_object_b655232affcba196_bb17dba9c9620f33(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_java_serialized_object_id_a831610df2fe904f_e5bb27119422d2e0(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_openmetrics_text_e9cf779f7ca3be0e_09920144c086ae54(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_openmetrics_text_id_b4d65037b6b4b05b_e4d4358a9ff88992(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_image_png_16b17cb9038c0786_476f09dd7b66c2c9(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_image_png_id_f9458450274d1d27_e58076cf33d75327(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_image_jpeg_7d2715fe79d9d11a_ee81f32151e5fa29(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_image_jpeg_id_874404bc14173f03_e15c917120e5a4dc(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_image_gif_94b246b8b9e5a69b_d0321e2821294cab(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_image_gif_id_40c96ed744f24b08_446fd70f3c223513(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_image_bmp_793f77b8a9ef247e_938e2592641e9111(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_image_bmp_id_355d46d6ce5e7807_67cc4f15310cfa53(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_image_webp_eaeb5cab7416eeae_6303519f479a363d(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_image_webp_id_d5aebef574ee6a03_189bf139de3afeee(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_xml_094b29de242bd351_b1848c67bcdb04e0(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_xml_id_1419aeabdf1e6592_b46fea93c207d049(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_x_www_form_urlencoded_43fccc9d952d9dab_60c2b423f1bee90a(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_x_www_form_urlencoded_id_c0e94ca23ed4d7c0_c0e8785b151c2429(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_html_3fa465fcb652da12_6db21e095a31242f(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_html_id_0027923f35f7d043_dce5270b1bee633f(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_xml_c8f6d35228e8c325_21f6be1d403c761e(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_xml_id_e9b71ebccff7e89a_82b438ac10c96aa4(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_css_27fa97525ea605b3_3223a1cdecf19cfa(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_css_id_dc38d40d1ee62a2c_69b8c91bb19daae8(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_javascript_2f86891314881dca_14b97636907d5298(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_javascript_id_91e421abf2beea4b_a7755659179396d1(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_markdown_def9157d6dbd68e6_ba5d84b954cf7d38(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_markdown_id_562aa51bdbb1fc63_72cf6cd55da8d2f3(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_text_csv_27fa9a525ea60acc_04eec5a9da64b35e(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_text_csv_id_84f4b9f3d93b6069_a23e0145bd28c12a(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_sql_6a4cc6de5b9a5394_77fecc4b0a1d5842(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_sql_id_0c84d39a4e0561e1_758a2a350cfa26f9(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_coap_payload_67eafd11ab6a648d_b6a466c2fc5d7c94(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_coap_payload_id_552ebdddcaa77b7e_7eea098c71aa79b5(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_json_patch_json_2679865e6c0de0aa_eb35507805c071ed(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_json_patch_json_id_f2d7382164fbb8b3_7e22f2ab743cf613(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_json_seq_1dfadd0aba5ea881_38aaaecb7bbb1ce4(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_json_seq_id_71e6b9f99c1f9a7e_012dd8150e4d607d(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_jsonpath_8aa8dd9ea9aea7fa_24b3af7418d70b7c(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_jsonpath_id_ff537059c537a797_6a33e758c0bd028d(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_jwt_91b2b3dde0e7cf55_8acd937d8a7c38d6(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_jwt_id_28d1079649d5c94a_e53f52fbb7fef5e9(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_mp4_ab531addef515bab_a3d506e5df805ab4(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_mp4_id_c961eb6cf6e873b0_a622cddd5c336939(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_soap_xml_ade83148d5edfd32_f8e5ef6a1b394970(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_soap_xml_id_50230e97d7e7944b_4d1fd4f11a0a08a1(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_application_yang_05357c4f6c23138e_69f987d47dcc47d7(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_application_yang_id_7773927896becd7f_942cba244824329c(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_audio_aac_374d3c60932b91dd_e6d9b85d4358dc03(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_audio_aac_id_96dfe11040f0a26e_c76d082341b3878b(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_audio_flac_1e70551861c8ba33_f4cc491f5e7a754d(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_audio_flac_id_a226d7dc6cf6a190_08bd6a822936f39a(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_audio_mp4_580d7f60a52f3245_5094825f9b767c73(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_audio_mp4_id_40929d4c11208782_999b980a939ce443(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_audio_ogg_48a77a609d022839_5898146bb8d778ad(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_audio_ogg_id_1c3b4c53b3d9baee_67817c60dba2f42f(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_audio_vorbis_59121d20cf827e58_b6a2efe057716e4f(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_audio_vorbis_id_b0f120eab2c595d5_2f122f7a89846948(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_h261_07d339d590b24ae9_63a971afd2a58ed9(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_h261_id_615150347560ef7a_1df733533e31eda8(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_h263_07d337d590b24783_4c9494fa748773c9(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_h263_id_df87dc2679181dcc_7fb9f76a35e94d90(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_h264_07d33cd590b25002_c9b441c22fb23169(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_h264_id_09d6de1b2f8800bf_d58e9b32f75451fc(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_h265_07d33dd590b251b5_9895cdcbae25ac49(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_h265_id_07844016078c8716_2c14a0144c48f92c(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_h266_07d33ad590b24c9c_b4ec18620440c869(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_h266_id_3020420abc8ad589_8a8c64336516b792(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_mp4_61b189a492244844_9ac150e1dcad1a23(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_mp4_id_2c6eca99590f3865_310d5326d94a2b27(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_ogg_74dd0ea49d85e954_8c251533b83ba85d(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_ogg_id_120b40450a7a0e75_a6c0af079bc51727(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_raw_e3d253a4dbe6d811_2144e5250dbfc037(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_raw_id_b99b3f906ebcc78a_6b22b43d6e2f8f83(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_vp8_c31946a4c9e9b219_94f59815c28316e5(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_vp8_id_4b7be86bc3dfce16_39c3625f249d0c1b(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call___pb_constant_encoding_video_vp9_c31945a4c9e9b066_778db6383eb9a339(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call___pb_constant_encoding_video_vp9_id_4dce8670ebdb47bf_a15c44bc15daaa4f(returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_timestamp_stack_get_instrumentation_f18c6a1544045d78(p0_w1: Long, returns: Return_Boolean_Boolean_Boolean3_ErrorEmpty_7649d7c0073d6164): Unit
    @JvmStatic external fun call_timestamp_stack_get_records_2ba4cf79064e500d(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_sample_get_key_expr_91f8964345d0e5f6(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_sample_get_payload_ef5564b7ce881ae3(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_sample_get_encoding_568e78b1e0bffdb6(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_sample_get_kind_ad1f1adac7a9d278(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_sample_get_timestamp_f3ce71393f1b6e72(p0_w1: Long, returns: Return_Int_Long_ByteArray3_ErrorEmpty_2786df6adfff0cf3): Unit
    @JvmStatic external fun call_sample_get_express_6f248b849bc0e6a7(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Boolean
    @JvmStatic external fun call_sample_get_priority_d15ea935c2a94650(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_sample_get_congestion_control_c676d6b47fdce96f(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_sample_get_attachment_1f404ac304ef74bb(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_sample_get_reliability_aa8466a78d445d20(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_sample_get_source_info_0460a30c22ffeb60(p0_w1: Long, returns: Return_Int_ByteArray_Long4_ErrorEmpty_2200ff083c9695a6): Unit
    @JvmStatic external fun call_sample_get_timestamp_stack_e3dea0c15d324bf4(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_sample_new_put_d3f2609cacbe1e7b(p0_w1: Int, p0_w4: String?, p0_w6: Long, p1_w2: ByteArray?, p2_w3: Int, p2_w7: Int, p2_w11: ByteArray?, p2_w14: Long, p3_w1: Int, p3_w3_f0: Long, p3_w3_f1: ByteArray?, p4_w4: ByteArray?, p5_w3: Int, p6_w3: Int, p7_w1: Int, p7_w3: Boolean, p8_w3: Int, ownership: LongArray, returns: Return_String_Long_Int17_ErrorString1_ecf06a8e7548921a): Unit
    @JvmStatic external fun call_sample_new_delete_6f10a54a033aba6c(p0_w1: Int, p0_w4: String?, p0_w6: Long, p1_w1: Int, p1_w3_f0: Long, p1_w3_f1: ByteArray?, p2_w4: ByteArray?, p3_w3: Int, p4_w3: Int, p5_w1: Int, p5_w3: Boolean, p6_w3: Int, ownership: LongArray, returns: Return_String_Long_Int17_ErrorString1_ecf06a8e7548921a): Unit
    @JvmStatic external fun call_publisher_put_01ba76c4eebd1026(p0_w1: Long, p1_w2: ByteArray?, p2_w3: Int, p2_w7: Int, p2_w11: ByteArray?, p2_w14: Long, p3_w4: ByteArray?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_publisher_delete_3257b570b76c8e61(p0_w1: Long, p1_w4: ByteArray?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_advanced_publisher_put_fc6924c5f68adbd8(p0_w1: Long, p1_w2: ByteArray?, p2_w3: Int, p2_w7: Int, p2_w11: ByteArray?, p2_w14: Long, p3_w4: ByteArray?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_advanced_publisher_delete_5900822efe4f824f(p0_w1: Long, p1_w4: ByteArray?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_advanced_publisher_matching_status_245dddd1d18cb265(p0_w1: Long, returns: Return_Empty_ErrorString1_6b62d91b16305083): Boolean
    @JvmStatic external fun call_advanced_publisher_declare_matching_listener_4c6fd641ca5ca5d0(p0_w1: Long, p1_callback: Any?, p2_callback: Any?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_advanced_publisher_declare_background_matching_listener_be50391103526644(p0_w1: Long, p1_callback: Any?, p2_callback: Any?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_advanced_subscriber_declare_sample_miss_listener_575442dcb501ff44(p0_w1: Long, p1_callback: Any?, p2_callback: Any?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_advanced_subscriber_declare_background_sample_miss_listener_31f7654499fd6990(p0_w1: Long, p1_callback: Any?, p2_callback: Any?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_advanced_subscriber_declare_detect_publishers_subscriber_5d8a6260a4af7fb5(p0_w1: Long, p1_callback: Any?, p2_callback: Any?, p3_w1: Int, p3_w3: Boolean, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_advanced_subscriber_declare_background_detect_publishers_subscriber_92946c8fde43a1bf(p0_w1: Long, p1_callback: Any?, p2_callback: Any?, p3_w1: Int, p3_w3: Boolean, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_parameters_get_cba1dd6cc3252c87(p0_w1: String?, p1_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_parameters_values_4e79fe8e0f99733c(p0_w1: String?, p1_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_parameters_contains_key_c53f0978105a2783(p0_w1: String?, p1_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Boolean
    @JvmStatic external fun call_parameters_insert_87bc392cdccad806(p0_w1: String?, p1_w1: String?, p2_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_parameters_remove_f02bc98ae9b03b08(p0_w1: String?, p1_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_parameters_extend_1aff4a6921d9fcc8(p0_w1: String?, p1_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_parameters_is_well_formed_c40dc4ef800d8e61(p0_w1: String?, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Boolean
    @JvmStatic external fun call_querier_get_d2461061375aac78(p0_w1: Long, p1_w3: String?, p2_w4: ByteArray?, p3_w3: Int, p3_w7: Int, p3_w11: ByteArray?, p3_w14: Long, p4_w4: ByteArray?, p5_callback: Any?, p6_callback: Any?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_query_get_key_expr_95e0b04b208bf2d3(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_query_get_parameters_7a93a15287e9a122(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): String?
    @JvmStatic external fun call_query_get_payload_91eed70343c58f8a(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_query_get_encoding_e31ab508f8a6c807(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_query_get_attachment_5490031caf12ca06(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_query_get_accepts_replies_97bd6dc261207b8d(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Int
    @JvmStatic external fun call_query_reply_success_a023e4151d27634e(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, p2_w2: ByteArray?, p3_w3: Int, p3_w7: Int, p3_w11: ByteArray?, p3_w14: Long, p4_w1: Int, p4_w3_f0: Long, p4_w3_f1: ByteArray?, p5_w4: ByteArray?, p6_w1: Int, p6_w3: Boolean, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_query_reply_error_51a8846390ee31de(p0_w1: Long, p1_w2: ByteArray?, p2_w3: Int, p2_w7: Int, p2_w11: ByteArray?, p2_w14: Long, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_query_reply_delete_22a063419b0e4eff(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, p2_w1: Int, p2_w3_f0: Long, p2_w3_f1: ByteArray?, p3_w4: ByteArray?, p4_w1: Int, p4_w3: Boolean, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_query_reply_sample_ea6d906adeb15aff(p0_w1: Long, p1_w1: Long, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_reply_error_get_payload_fd8a04ffb13b9399(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_reply_error_get_encoding_de16fa6bcae48c2a(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_reply_error_get_timestamp_stack_269aaa0ca5e08092(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_reply_get_replier_id_ce0184413f317b42(p0_w1: Long, returns: Return_Int_ByteArray_Long3_ErrorEmpty_a2ae96e9265d19f5): Unit
    @JvmStatic external fun call_reply_is_ok_12905a0b06b13fc4(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Boolean
    @JvmStatic external fun call_reply_get_sample_1b25f9371fb8dffd(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_reply_get_err_8cd4e3056b37d720(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): Long
    @JvmStatic external fun call_open_bb48f4e21b959a65(p0_w1: Long, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_get_zid_5e8e7ffc24df3362(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_session_declare_publisher_cc7d56fe78cd17b1(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, p2_w3: Int, p2_w7: Int, p2_w11: ByteArray?, p2_w14: Long, p3_w3: Int, p4_w3: Int, p5_w1: Int, p5_w3: Boolean, p6_w3: Int, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_declare_advanced_publisher_7cf5fc484543b331(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, p2_w3: Int, p2_w7: Int, p2_w11: ByteArray?, p2_w14: Long, p3_w3: Int, p4_w3: Int, p5_w1: Int, p5_w3: Boolean, p6_w3: Int, p7_w1: Int, p7_w3_f0_some: Long, p7_w3_f1: Boolean, p8_w1: Int, p8_w3: Boolean, p9_w1: Int, p9_w3_f0: Long, p9_w3_f1_f0: Int, p9_w3_f1_f1: Int, p9_w3_f1_f2: Boolean, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_put_054d6a6eed1a0074(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, p2_w2: ByteArray?, p3_w3: Int, p3_w7: Int, p3_w11: ByteArray?, p3_w14: Long, p4_w3: Int, p5_w3: Int, p6_w1: Int, p6_w3: Boolean, p7_w4: ByteArray?, p8_w3: Int, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_session_delete_bca30eb876431dd3(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, p2_w3: Int, p3_w3: Int, p4_w1: Int, p4_w3: Boolean, p5_w4: ByteArray?, p6_w3: Int, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_session_declare_subscriber_a8ac8870ceaf4234(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, p2_callback: Any?, p3_callback: Any?, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_declare_advanced_subscriber_a6bb99a477ae19ac(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, p2_callback: Any?, p3_callback: Any?, p4_w1: Int, p4_w3_f0: Boolean, p4_w3_f1_present: Int, p4_w3_f1_some: Long, p4_w3_f2_present: Int, p4_w3_f2_some: Double, p5_w1: Int, p5_w3_f0_some_tag: Int, p5_w3_f0_some_a0_f0: Long, p5_w3_f1_some: Long, p6_w5: Long, p7_w1: Int, p7_w3: Boolean, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_declare_querier_00c2a27d63e433b1(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, p2_w3: Int, p3_w3: Int, p4_w3: Int, p5_w3: Int, p6_w1: Int, p6_w3: Boolean, p7_w1: Int, p7_w3: Long, p8_w3: Int, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_declare_queryable_4a55c396e06f95b9(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, p2_w1: Int, p2_w3: Boolean, p3_callback: Any?, p4_callback: Any?, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_declare_keyexpr_ce6d14e382b5a4eb(p0_w1: Long, p1_w1: String?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_session_undeclare_keyexpr_9d80cab544cc09bf(p0_w1: Long, p1_w1: Long, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_session_get_ac81bb2c4c031a4e(p0_w1: Long, p1_w1_f0: Long, p1_w1_f1: String?, p2_w1: Int, p2_w3: Long, p3_w3: Int, p4_w3: Int, p5_w3: Int, p6_w3: Int, p7_w3: Int, p8_w1: Int, p8_w3: Boolean, p9_w4: ByteArray?, p10_w3: Int, p10_w7: Int, p10_w11: ByteArray?, p10_w14: Long, p11_w4: ByteArray?, p12_callback: Any?, p13_callback: Any?, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_session_get_peers_zid_39dc3244e560a4c3(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_session_get_routers_zid_5c45bb27ff0ef207(p0_w1: Long, returns: Return_Empty_ErrorEmpty_a7ee757e32992e01): ByteArray?
    @JvmStatic external fun call_liveliness_declare_token_2dfdb2598c5b41aa(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
    @JvmStatic external fun call_liveliness_get_1dc02f7deca9ee8b(p0_w1: Long, p1_w1: Int, p1_w5: String?, p1_w8: Long, p2_w1: Long, p3_callback: Any?, p4_callback: Any?, returns: Return_Empty_ErrorString1_6b62d91b16305083): Unit
    @JvmStatic external fun call_liveliness_declare_subscriber_8876d865ece1bf09(p0_w1: Long, p1_w1: Int, p1_w4: String?, p1_w6: Long, p2_w1: Boolean, p3_callback: Any?, p4_callback: Any?, ownership: LongArray, returns: Return_Empty_ErrorString1_6b62d91b16305083): Long
}
