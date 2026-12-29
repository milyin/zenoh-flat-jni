package io.zenoh.jni.pubsub

public class Subscriber internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(it) }) {
    override val handleType: Long get() = 4273154927123422779L
    public fun take(): Subscriber = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Subscriber(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(raw) }
}
