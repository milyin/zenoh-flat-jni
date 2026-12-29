package io.zenoh.jni.qos

public enum class Reliability(public val wireValue: kotlin.Int) {
    BestEffort(0),
    Reliable(1);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): Reliability = when (`value`) {
            0 -> BestEffort
            1 -> Reliable
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
