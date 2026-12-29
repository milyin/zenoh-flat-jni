package io.zenoh.jni.qos

public enum class Priority(public val wireValue: kotlin.Int) {
    RealTime(1),
    InteractiveHigh(2),
    InteractiveLow(3),
    DataHigh(4),
    Data(5),
    DataLow(6),
    Background(7);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): Priority = when (`value`) {
            1 -> RealTime
            2 -> InteractiveHigh
            3 -> InteractiveLow
            4 -> DataHigh
            5 -> Data
            6 -> DataLow
            7 -> Background
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
