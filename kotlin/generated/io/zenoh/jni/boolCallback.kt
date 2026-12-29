package io.zenoh.jni

/** Invoked by Rust, possibly from a native worker thread. */
public fun interface boolCallback {
    public fun run(arg0_0: Boolean)
}
