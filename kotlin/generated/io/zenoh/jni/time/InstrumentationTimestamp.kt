package io.zenoh.jni.time

public sealed interface InstrumentationTimestamp {
public data class Uhlc(
    public val v0: io.zenoh.jni.time.Timestamp
) : io.zenoh.jni.time.InstrumentationTimestamp
public data class Custom(
    public val v0: kotlin.ByteArray
) : io.zenoh.jni.time.InstrumentationTimestamp {
    override fun equals(other: kotlin.Any?): kotlin.Boolean =
        this === other || (other is Custom &&
            this.v0.contentEquals(other.v0))
    override fun hashCode(): kotlin.Int = this.v0.contentHashCode()
    override fun toString(): kotlin.String = "Custom(v0=${this.v0.contentToString()})"
}
}
