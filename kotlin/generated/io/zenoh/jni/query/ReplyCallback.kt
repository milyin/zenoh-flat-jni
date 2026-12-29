package io.zenoh.jni.query

/** Invoked by Rust, possibly from a native worker thread. */
public fun interface ReplyCallback {
    public fun run(arg0_0: io.zenoh.jni.pubsub.EntityGlobalId?, arg0_1: Boolean, arg0_2: Boolean, arg0_3: String?, arg0_4: io.zenoh.jni.bytes.ZBytes?, arg0_5: Int?, arg0_6: ByteArray?, arg0_7: io.zenoh.jni.sample.SampleKind?, arg0_8: io.zenoh.jni.time.Timestamp?, arg0_9: Boolean?, arg0_10: io.zenoh.jni.qos.Priority?, arg0_11: io.zenoh.jni.qos.CongestionControl?, arg0_12: io.zenoh.jni.bytes.ZBytes?, arg0_13: io.zenoh.jni.qos.Reliability?, arg0_14: io.zenoh.jni.sample.SourceInfo?, arg0_15: Boolean, arg0_16: io.zenoh.jni.bytes.ZBytes?, arg0_17: Int?, arg0_18: ByteArray?)
}
