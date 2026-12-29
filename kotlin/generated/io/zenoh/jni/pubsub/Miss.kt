package io.zenoh.jni.pubsub

public data class Miss(
    public val source: io.zenoh.jni.pubsub.EntityGlobalId,
    public val nb: kotlin.Long
)
