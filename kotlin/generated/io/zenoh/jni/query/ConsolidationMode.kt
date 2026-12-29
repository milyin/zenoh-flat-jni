package io.zenoh.jni.query

public enum class ConsolidationMode(public val wireValue: kotlin.Int) {
    Auto(0),
    None(1),
    Monotonic(2),
    Latest(3);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): ConsolidationMode = when (`value`) {
            0 -> Auto
            1 -> None
            2 -> Monotonic
            3 -> Latest
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
