package io.zenoh.jni.sample

public data class SourceInfo(
    public val source: io.zenoh.jni.pubsub.EntityGlobalId,
    public val sn: kotlin.Long
)
