package io.zenoh.jni.liveliness

public class LivelinessToken internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_LivelinessToken_0a6996f31a5ffa43(it) }) {
    override val handleType: Long get() = 4510934569571728743L
    public fun take(): LivelinessToken = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = LivelinessToken(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_LivelinessToken_0a6996f31a5ffa43(raw) }
}
