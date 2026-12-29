package io.zenoh.jni.pubsub

public data class CacheConfig(
    public val max_samples: kotlin.ULong,
    public val replies_config: io.zenoh.jni.pubsub.RepliesConfig
)
