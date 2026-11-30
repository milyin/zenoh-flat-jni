package io.zenoh.jni.config

public enum class WhatAmI(public val wireValue: kotlin.Int) {
    Router(1),
    Peer(2),
    Client(4);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): WhatAmI = when (`value`) {
            1 -> Router
            2 -> Peer
            4 -> Client
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
