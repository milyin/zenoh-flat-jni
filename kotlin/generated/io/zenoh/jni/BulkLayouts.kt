package io.zenoh.jni

internal object BulkLayouts {
private val data = JNINative.bulkLayouts()
init { require(data.size == 26 && data[0] == 1L && data[1] == -7478762609378792367L && data[2] in 0L..1L && (data[3] == 4L || data[3] == 8L)) { "incompatible bulk layout catalogue" } }
val byteOrder = if(data[2] == 0L) java.nio.ByteOrder.LITTLE_ENDIAN else java.nio.ByteOrder.BIG_ENDIAN
val r371786142f0e11cb = read(4, intArrayOf(16))
val r79427dd643a1b061 = read(7, intArrayOf(16))
val r8157106ee633f371 = read(10, intArrayOf(16))
val r8e75f551fb3ff1bb = read(13, intArrayOf(4, 4, 8, 16, 16))
val r963ae3ba49e0cb2b = read(20, intArrayOf(16))
val r9897f2523e012501 = read(23, intArrayOf(16))
private fun read(at: Int, widths: IntArray): BulkLayout {
val size = data[at]; val alignment = data[at + 1]
require(size > 0 && size <= Int.MAX_VALUE && alignment > 0 && alignment <= Int.MAX_VALUE && (alignment and (alignment - 1)) == 0L && size % alignment == 0L) { "invalid bulk record layout" }
val offsets = IntArray(widths.size) { i -> val value = data[at + 2 + i]; require(value >= 0 && value <= size - widths[i]) { "invalid bulk field offset" }; value.toInt() }
return BulkLayout(size.toInt(), alignment.toInt(), offsets)
}
}
