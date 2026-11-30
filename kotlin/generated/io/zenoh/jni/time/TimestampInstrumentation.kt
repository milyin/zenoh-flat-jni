package io.zenoh.jni.time

public data class TimestampInstrumentation(
    public val send: kotlin.Boolean,
    public val route: kotlin.Boolean,
    public val receive: kotlin.Boolean
)
