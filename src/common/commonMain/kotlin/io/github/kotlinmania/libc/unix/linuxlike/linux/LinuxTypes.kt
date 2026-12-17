package io.github.kotlinmania.libc.unix.linuxlike.linux

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.types.CEnumRepr
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public typealias DevT = ULong

public typealias SocklenT = UInt

public typealias ModeT = UInt

public typealias Ino64T = ULong

public typealias Off64T = Long

public typealias Blkcnt64T = Long

public typealias Rlim64T = ULong

public typealias MqdT = CInt

public typealias NfdsT = CUlong

public typealias NlItem = CInt

public typealias IdtypeT = CUint

public typealias LoffT = CLonglong

public typealias PthreadKeyT = CUint

public typealias PthreadOnceT = CInt

public typealias PthreadSpinlockT = CInt

public typealias KernelFsidT = CAnonymousKernelFsidT

public typealias KernelClockidT = CInt

public typealias U8 = CUchar

public typealias U16 = CUshort

public typealias S16 = CShort

public typealias U32 = CUint

public typealias S32 = CInt

// linux/sctp.h
public typealias SctpAssocT = S32

public typealias EventfdT = ULong

// linux/cnProc.h
// These functions are not available on OpenHarmony
// LFS64 extensions
//
// * musl has 64-bit versions only so aliases the LFS64 symbols to the standard ones
public sealed class TpacketVersions(
    public val value: UInt,
) {
    public data object TpacketV1 : TpacketVersions(0u)
    public data object TpacketV2 : TpacketVersions(TpacketV1.value + 1u)
    public data object TpacketV3 : TpacketVersions(TpacketV2.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            TpacketV1 -> "TPACKET_V1"
            TpacketV2 -> "TPACKET_V2"
            TpacketV3 -> "TPACKET_V3"
        }

    public companion object {
        public fun fromValue(value: UInt): TpacketVersions =
            when (value) {
                TpacketVersions.TpacketV1.value -> TpacketVersions.TpacketV1
                TpacketVersions.TpacketV2.value -> TpacketVersions.TpacketV2
                TpacketVersions.TpacketV3.value -> TpacketVersions.TpacketV3
                else -> throw IllegalArgumentException("Invalid TpacketVersions discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TpacketVersions> =
            TransparentTypeLayout<TpacketVersions, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public typealias PidType = CEnumRepr

public typealias ProcCnMcastOp = CEnumRepr

public typealias ProcCnEvent = CEnumRepr
