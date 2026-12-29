package io.zenoh.jni

/** Invoked by Rust, possibly from a native worker thread. */
public fun interface VoidCallback {
    public fun run()
}
