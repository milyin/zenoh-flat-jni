package io.zenoh.jni.pubsub

/** Invoked by Rust, possibly from a native worker thread. */
public fun interface MissCallback {
    public fun run(arg0_0: io.zenoh.jni.pubsub.Miss)
}
