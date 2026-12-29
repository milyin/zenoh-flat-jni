package io.zenoh.jni.sample

public enum class SampleKind(public val wireValue: kotlin.Int) {
    Put(0),
    Delete(1);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): SampleKind = when (`value`) {
            0 -> Put
            1 -> Delete
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
