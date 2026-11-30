package io.zenoh.jni.pubsub

public class MatchingListener internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_MatchingListener_2d0406b41596ff33(it) }) {
    override val handleType: Long get() = -1721546183704450612L
    public fun take(): MatchingListener = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = MatchingListener(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_MatchingListener_2d0406b41596ff33(raw) }
}
