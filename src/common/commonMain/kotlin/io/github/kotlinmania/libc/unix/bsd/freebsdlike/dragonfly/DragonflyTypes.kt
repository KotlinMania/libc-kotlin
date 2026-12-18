package io.github.kotlinmania.libc.unix.bsd.freebsdlike.dragonfly

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public typealias DevT = UInt

public typealias WcharT = Int

public typealias ClockT = ULong

public typealias InoT = ULong

public typealias LwpidT = Int

public typealias NlinkT = UInt

public typealias BlksizeT = Long

public typealias ClockidT = CUlong

public typealias TimeT = Long

public typealias SusecondsT = Long

public typealias UuidT = Uuid

public typealias FsblkcntT = ULong

public typealias FsfilcntT = ULong

public typealias IdtypeT = CUint

public typealias ShmattT = CUint

public typealias MqdT = CInt

public typealias SemT = MutPtr

public typealias CpusetT = CpumaskT

public typealias CpuSetT = CpumaskT

public typealias RegisterT = CLong

public typealias UmtxT = CInt

public typealias PthreadBarrierattrT = CInt

public typealias PthreadBarrierT = UintptrT

public typealias PthreadSpinlockT = UintptrT

public typealias SegszT = Usize

public typealias VmProtT = UByte

public typealias VmMaptypeT = UByte

public typealias VmInheritT = Byte

public typealias VmSubsysT = CInt

public typealias VmEflagsT = CUint

public typealias VmMapT = MutPtr

public typealias VmMapEntryT = MutPtr

public typealias Pmap = CAnonymousPmap

public open class Sem(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public sealed class Lwpstat(
    public val value: UInt,
) {
    public data object Lsrun : Lwpstat(1u)
    public data object Lsstop : Lwpstat(2u)
    public data object Lssleep : Lwpstat(3u)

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
            Lsrun -> "LSRUN"
            Lsstop -> "LSSTOP"
            Lssleep -> "LSSLEEP"
        }

    public companion object {
        public fun fromValue(value: UInt): Lwpstat =
            when (value) {
                Lwpstat.Lsrun.value -> Lwpstat.Lsrun
                Lwpstat.Lsstop.value -> Lwpstat.Lsstop
                Lwpstat.Lssleep.value -> Lwpstat.Lssleep
                else -> throw IllegalArgumentException("Invalid Lwpstat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<Lwpstat> =
            TransparentTypeLayout<Lwpstat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class Procstat(
    public val value: UInt,
) {
    public data object Sidl : Procstat(1u)
    public data object Sactive : Procstat(2u)
    public data object Sstop : Procstat(3u)
    public data object Szomb : Procstat(4u)
    public data object Score : Procstat(5u)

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
            Sidl -> "SIDL"
            Sactive -> "SACTIVE"
            Sstop -> "SSTOP"
            Szomb -> "SZOMB"
            Score -> "SCORE"
        }

    public companion object {
        public fun fromValue(value: UInt): Procstat =
            when (value) {
                Procstat.Sidl.value -> Procstat.Sidl
                Procstat.Sactive.value -> Procstat.Sactive
                Procstat.Sstop.value -> Procstat.Sstop
                Procstat.Szomb.value -> Procstat.Szomb
                Procstat.Score.value -> Procstat.Score
                else -> throw IllegalArgumentException("Invalid Procstat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<Procstat> =
            TransparentTypeLayout<Procstat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}
