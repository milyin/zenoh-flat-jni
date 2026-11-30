package io.zenoh.jni.scouting

public class Scout internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Scout_c839f665570fea5c(it) }) {
    override val handleType: Long get() = 2103858301318043747L
    public fun take(): Scout = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Scout(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Scout_c839f665570fea5c(raw) }
}
