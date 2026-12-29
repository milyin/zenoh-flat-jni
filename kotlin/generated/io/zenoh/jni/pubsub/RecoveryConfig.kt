package io.zenoh.jni.pubsub

public data class RecoveryConfig(
    public val mode: io.zenoh.jni.pubsub.RecoveryMode?,
    public val retention_period: kotlin.ULong?
)
