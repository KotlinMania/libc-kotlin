package io.github.kotlinmania.libc.unix.aix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public typealias CaddrT = MutPtr

public typealias ClockidT = CLonglong

public typealias BlkcntT = CLong

public typealias ClockT = CInt

public typealias DaddrT = CLong

public typealias DevT = CUlong

public typealias Fpos64T = CLonglong

public typealias FsblkcntT = CUlong

public typealias FsfilcntT = CUlong

public typealias InoT = CUlong

public typealias KeyT = CInt

public typealias ModeT = CUint

public typealias NlinkT = CShort

public typealias RlimT = CUlong

public typealias SpeedT = CUint

public typealias TcflagT = CUint

public typealias TimeT = CLong

public typealias Time64T = Long

public typealias TimerT = CLong

public typealias WcharT = CUint

public typealias NfdsT = CUint

public typealias ProjidT = CInt

public typealias IdT = CUint

public typealias Blksize64T = CUlonglong

public typealias Blkcnt64T = CUlonglong

public typealias SusecondsT = CInt

public typealias UsecondsT = CUint

public typealias OffT = CLong

public typealias OffsetT = CLonglong

public typealias Off64T = CLonglong

public typealias IdtypeT = CUint

public typealias SocklenT = CUint

public typealias SaFamilyT = CUchar

public typealias SignalT = CInt

public typealias PthreadT = CUint

public typealias PthreadKeyT = CUint

public typealias ThreadT = PthreadT

public typealias BlksizeT = CLong

public typealias NlItem = CInt

public typealias MqdT = CInt

public typealias ShmattT = CUlong

public typealias RegoffT = CLong

public typealias Rlim64T = CUlonglong

public typealias SemT = CInt

public typealias PollsetT = CInt

public typealias SctpAssocT = CUint

public typealias PthreadRwlockattrT = MutPtr

public typealias PthreadCondattrT = MutPtr

public typealias PthreadMutexattrT = MutPtr

public typealias PthreadAttrT = MutPtr

public typealias PthreadBarrierattrT = MutPtr

public typealias PosixSpawnFileActionsT = MutPtr

public typealias IconvT = MutPtr

public sealed class UioRw(
    public val value: UInt,
) {
    public data object UioRead : UioRw(0u)
    public data object UioWrite : UioRw(UioRead.value + 1u)
    public data object UioReadNoMove : UioRw(UioWrite.value + 1u)
    public data object UioWriteNoMove : UioRw(UioReadNoMove.value + 1u)
    public data object UioPwrite : UioRw(UioWriteNoMove.value + 1u)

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
            UioRead -> "UIO_READ"
            UioWrite -> "UIO_WRITE"
            UioReadNoMove -> "UIO_READ_NO_MOVE"
            UioWriteNoMove -> "UIO_WRITE_NO_MOVE"
            UioPwrite -> "UIO_PWRITE"
        }

    public companion object {
        public fun fromValue(value: UInt): UioRw =
            when (value) {
                UioRw.UioRead.value -> UioRw.UioRead
                UioRw.UioWrite.value -> UioRw.UioWrite
                UioRw.UioReadNoMove.value -> UioRw.UioReadNoMove
                UioRw.UioWriteNoMove.value -> UioRw.UioWriteNoMove
                UioRw.UioPwrite.value -> UioRw.UioPwrite
                else -> throw IllegalArgumentException("Invalid UioRw discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UioRw> =
            TransparentTypeLayout<UioRw, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class Action(
    public val value: UInt,
) {
    public data object Find : Action(0u)
    public data object Enter : Action(Find.value + 1u)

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
            Find -> "FIND"
            Enter -> "ENTER"
        }

    public companion object {
        public fun fromValue(value: UInt): Action =
            when (value) {
                Action.Find.value -> Action.Find
                Action.Enter.value -> Action.Enter
                else -> throw IllegalArgumentException("Invalid Action discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<Action> =
            TransparentTypeLayout<Action, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}
