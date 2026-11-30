package io.zenoh.jni.time

public data class TimestampStackRecord(
    public val point: io.zenoh.jni.time.InterceptionPoint,
    public val timestamp: io.zenoh.jni.time.InstrumentationTimestamp
)
