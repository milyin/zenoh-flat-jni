package io.zenoh.jni.pubsub

public sealed interface RecoveryMode {
public data class PeriodicQueries(
    public val v0: kotlin.ULong
) : io.zenoh.jni.pubsub.RecoveryMode
public data object Heartbeat : io.zenoh.jni.pubsub.RecoveryMode
}
