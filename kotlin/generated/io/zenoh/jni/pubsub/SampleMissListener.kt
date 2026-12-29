package io.zenoh.jni.pubsub

public class SampleMissListener internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_SampleMissListener_a6db8a6246927dd6(it) }) {
    override val handleType: Long get() = -187343511140547509L
    public fun take(): SampleMissListener = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = SampleMissListener(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_SampleMissListener_a6db8a6246927dd6(raw) }
}
