@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout

public open class MallocZoneT(
    public var private: ULongArray,
) {
    public open fun clone(): MallocZoneT = MallocZoneT(private)

    public companion object {
        public fun typeLayout(): TypeLayout<MallocZoneT> =
            object : TypeLayout<MallocZoneT> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 144L
                override fun readNative(addr: Long): MallocZoneT =
                    MallocZoneT(
                        (PrimitiveArrayLayouts.uLongArray(18)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: MallocZoneT) {
                    (PrimitiveArrayLayouts.uLongArray(18)).writeNative(addr, value.private)
                }
                override fun readBytes(buf: ByteArray, offset: Int): MallocZoneT =
                    MallocZoneT(
                        (PrimitiveArrayLayouts.uLongArray(18)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: MallocZoneT) {
                    (PrimitiveArrayLayouts.uLongArray(18)).writeBytes(buf, offset, value.private)
                }
            }
    }
}

public open class MaxAlignT(
    public var priv: Double,
) {
    public open fun clone(): MaxAlignT = MaxAlignT(priv)

    public companion object {
        public fun typeLayout(): TypeLayout<MaxAlignT> =
            object : TypeLayout<MaxAlignT> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): MaxAlignT =
                    MaxAlignT(
                        (PrimitiveLayouts.F64).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: MaxAlignT) {
                    (PrimitiveLayouts.F64).writeNative(addr, value.priv)
                }
                override fun readBytes(buf: ByteArray, offset: Int): MaxAlignT =
                    MaxAlignT(
                        (PrimitiveLayouts.F64).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: MaxAlignT) {
                    (PrimitiveLayouts.F64).writeBytes(buf, offset, value.priv)
                }
            }
    }
}
