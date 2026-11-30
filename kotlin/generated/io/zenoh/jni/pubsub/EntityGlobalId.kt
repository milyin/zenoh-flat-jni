package io.zenoh.jni.pubsub

public data class EntityGlobalId(
    public val zid: io.zenoh.jni.config.ZenohId,
    public val eid: kotlin.Long
)
