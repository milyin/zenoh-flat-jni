package io.zenoh.jni.qos

public enum class CongestionControl(public val wireValue: kotlin.Int) {
    Drop(0),
    Block(1),
    BlockFirst(2);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): CongestionControl = when (`value`) {
            0 -> Drop
            1 -> Block
            2 -> BlockFirst
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
