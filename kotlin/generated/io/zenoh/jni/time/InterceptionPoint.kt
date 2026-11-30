package io.zenoh.jni.time

public enum class InterceptionPoint(public val wireValue: kotlin.Int) {
    Send(0),
    Route(1),
    Receive(2);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): InterceptionPoint = when (`value`) {
            0 -> Send
            1 -> Route
            2 -> Receive
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
