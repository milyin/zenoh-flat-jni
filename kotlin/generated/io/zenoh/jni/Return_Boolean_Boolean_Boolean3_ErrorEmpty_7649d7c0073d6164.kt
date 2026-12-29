package io.zenoh.jni

internal class Return_Boolean_Boolean_Boolean3_ErrorEmpty_7649d7c0073d6164 private constructor(private val pool: Pool) {
    var status: Int = 0
    var message: String? = null
    var discardSuccess: Boolean = false
    var s0: Boolean = false
    var s1: Boolean = false
    var s2: Boolean = false
    fun success0(v0: Boolean, v1: Boolean, v2: Boolean) { this.s0 = v0; this.s1 = v1; this.s2 = v2; status = 1 }
    fun domainError0() { status = 3 }
    fun bindingError(message: String?, committed: Boolean) { this.message = message; discardSuccess = committed; status = 2 }
    fun release() {
        status = 0; message = null; discardSuccess = false
        pool.depth--
    }
    private class Pool {
        val frames = java.util.ArrayList<Return_Boolean_Boolean_Boolean3_ErrorEmpty_7649d7c0073d6164>()
        var depth = 0
        fun acquire(): Return_Boolean_Boolean_Boolean3_ErrorEmpty_7649d7c0073d6164 {
            val index = depth
            if (index == frames.size) frames.add(Return_Boolean_Boolean_Boolean3_ErrorEmpty_7649d7c0073d6164(this))
            depth = index + 1
            return frames[index]
        }
    }
    companion object {
        private val local = ThreadLocal.withInitial { Pool() }
        fun acquire(): Return_Boolean_Boolean_Boolean3_ErrorEmpty_7649d7c0073d6164 = local.get().acquire()
    }
}
