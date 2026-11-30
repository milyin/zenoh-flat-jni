package io.zenoh.jni.pubsub

public data class HistoryConfig(
    public val detect_late_publishers: kotlin.Boolean,
    public val max_samples: kotlin.ULong?,
    public val max_age: kotlin.Double?
)
