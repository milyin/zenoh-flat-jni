package io.zenoh.jni.sample

/** Invoked by Rust, possibly from a native worker thread. */
public fun interface SampleCallback {
    public fun run(arg0_0: String, arg0_1: io.zenoh.jni.bytes.ZBytes, arg0_2: Int, arg0_3: ByteArray?, arg0_4: io.zenoh.jni.sample.SampleKind, arg0_5: io.zenoh.jni.time.Timestamp?, arg0_6: Boolean, arg0_7: io.zenoh.jni.qos.Priority, arg0_8: io.zenoh.jni.qos.CongestionControl, arg0_9: io.zenoh.jni.bytes.ZBytes?, arg0_10: io.zenoh.jni.qos.Reliability, arg0_11: io.zenoh.jni.sample.SourceInfo?)
}
