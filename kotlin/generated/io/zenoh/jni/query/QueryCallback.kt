package io.zenoh.jni.query

/** Invoked by Rust, possibly from a native worker thread. */
public fun interface QueryCallback {
    public fun run(arg0_0: String, arg0_1: String, arg0_2: io.zenoh.jni.bytes.ZBytes?, arg0_3: Boolean, arg0_4: Int?, arg0_5: ByteArray?, arg0_6: io.zenoh.jni.bytes.ZBytes?, arg0_7: io.zenoh.jni.query.ReplyKeyExpr, arg0_8: io.zenoh.jni.query.Query)
}
