package io.zenoh.jni.query

public enum class QueryTarget(public val wireValue: kotlin.Int) {
    BestMatching(0),
    All(1),
    AllComplete(2);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): QueryTarget = when (`value`) {
            0 -> BestMatching
            1 -> All
            2 -> AllComplete
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
