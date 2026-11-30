package io.zenoh.jni

internal class Return_String_Long_Int17_ErrorString1_ecf06a8e7548921a private constructor(private val pool: Pool) {
    var status: Int = 0
    var message: String? = null
    var discardSuccess: Boolean = false
    var s0: String? = null
    var s1: Long = 0L
    var s2: Int = 0
    var s3: ByteArray? = null
    var s4: Int = 0
    var s5: Int = 0
    var s6: Long = 0L
    var s7: ByteArray? = null
    var s8: Boolean = false
    var s9: Int = 0
    var s10: Int = 0
    var s11: Long = 0L
    var s12: Int = 0
    var s13: Int = 0
    var s14: ByteArray? = null
    var s15: Long = 0L
    var s16: Long = 0L
    var d0: String? = null
    fun success0(v0: String?, v1: Long, v2: Int, v3: ByteArray?, v4: Int, v5: Int, v6: Long, v7: ByteArray?, v8: Boolean, v9: Int, v10: Int, v11: Long, v12: Int, v13: Int, v14: ByteArray?, v15: Long, v16: Long) { this.s0 = v0; this.s1 = v1; this.s2 = v2; this.s3 = v3; this.s4 = v4; this.s5 = v5; this.s6 = v6; this.s7 = v7; this.s8 = v8; this.s9 = v9; this.s10 = v10; this.s11 = v11; this.s12 = v12; this.s13 = v13; this.s14 = v14; this.s15 = v15; this.s16 = v16; status = 1 }
    fun domainError0(v0: String?) { this.d0 = v0; status = 3 }
    fun bindingError(message: String?, committed: Boolean) { this.message = message; discardSuccess = committed; status = 2 }
    fun release() {
        s0 = null
        s3 = null
        s7 = null
        s14 = null
        d0 = null
        status = 0; message = null; discardSuccess = false
        pool.depth--
    }
    private class Pool {
        val frames = java.util.ArrayList<Return_String_Long_Int17_ErrorString1_ecf06a8e7548921a>()
        var depth = 0
        fun acquire(): Return_String_Long_Int17_ErrorString1_ecf06a8e7548921a {
            val index = depth
            if (index == frames.size) frames.add(Return_String_Long_Int17_ErrorString1_ecf06a8e7548921a(this))
            depth = index + 1
            return frames[index]
        }
    }
    companion object {
        private val local = ThreadLocal.withInitial { Pool() }
        fun acquire(): Return_String_Long_Int17_ErrorString1_ecf06a8e7548921a = local.get().acquire()
    }
}
