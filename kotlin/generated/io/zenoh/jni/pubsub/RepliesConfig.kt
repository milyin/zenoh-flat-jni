package io.zenoh.jni.pubsub

public data class RepliesConfig(
    public val priority: io.zenoh.jni.qos.Priority,
    public val congestion_control: io.zenoh.jni.qos.CongestionControl,
    public val is_express: kotlin.Boolean
)
