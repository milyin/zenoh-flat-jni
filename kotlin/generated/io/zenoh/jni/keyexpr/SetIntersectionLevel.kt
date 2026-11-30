package io.zenoh.jni.keyexpr

public enum class SetIntersectionLevel(public val wireValue: kotlin.Int) {
    Disjoint(0),
    Intersects(1),
    Includes(2),
    Equals(3);

    public companion object Companion {
        public fun fromWire(`value`: kotlin.Int): SetIntersectionLevel = when (`value`) {
            0 -> Disjoint
            1 -> Intersects
            2 -> Includes
            3 -> Equals
            else -> throw kotlin.IllegalArgumentException("invalid enum discriminant: ${`value`}")
        }
    }
}
