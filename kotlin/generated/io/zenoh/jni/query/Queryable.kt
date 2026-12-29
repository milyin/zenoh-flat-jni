package io.zenoh.jni.query

public class Queryable internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Queryable_e5325675072d6472(it) }) {
    override val handleType: Long get() = 4891466484998402645L
    public fun take(): Queryable = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Queryable(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Queryable_e5325675072d6472(raw) }
}
