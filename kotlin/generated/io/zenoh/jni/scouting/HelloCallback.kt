package io.zenoh.jni.scouting

/** Invoked by Rust, possibly from a native worker thread. */
public fun interface HelloCallback {
    public fun run(arg0_0: io.zenoh.jni.config.WhatAmI, arg0_1: io.zenoh.jni.config.ZenohId, arg0_2: kotlin.collections.List<String>)
}
