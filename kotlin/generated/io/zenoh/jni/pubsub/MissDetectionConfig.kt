package io.zenoh.jni.pubsub

public data class MissDetectionConfig(
    public val heartbeat: kotlin.ULong?,
    public val sporadic: kotlin.Boolean
)
