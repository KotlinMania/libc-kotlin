// port-lint: source unix/solarish/solaris.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish.solaris

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.solarish.AioResultT
import io.github.kotlinmania.libc.unix.solarish.ExitStatus
import io.github.kotlinmania.libc.unix.solarish.IpcPerm
import io.github.kotlinmania.libc.unix.solarish.NET_MAC_AWARE
import io.github.kotlinmania.libc.unix.solarish.NET_MAC_AWARE_INHERIT
import io.github.kotlinmania.libc.unix.solarish.OffT
import io.github.kotlinmania.libc.unix.solarish.PRIV_AWARE_RESET
import io.github.kotlinmania.libc.unix.solarish.PRIV_DEBUG
import io.github.kotlinmania.libc.unix.solarish.PRIV_PFEXEC
import io.github.kotlinmania.libc.unix.solarish.PRIV_XPOLICY
import io.github.kotlinmania.libc.unix.solarish.PthreadT
import io.github.kotlinmania.libc.unix.solarish.ShmattT
import io.github.kotlinmania.libc.unix.solarish.Sigevent
import io.github.kotlinmania.libc.unix.solarish.TimeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias DoorAttrT = CUint

public typealias DoorIdT = CUlonglong

public typealias LgrpAffinityT = CUint

public sealed class LgrpRsrcT(
    public val value: UInt,
) {
    public data object LgrpRsrcCpu : LgrpRsrcT(0u)
    public data object LgrpRsrcMem : LgrpRsrcT(1u)
    public data object LgrpRsrcTypes : LgrpRsrcT(2u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public companion object {
        public fun fromValue(value: UInt): LgrpRsrcT =
            when (value) {
                LgrpRsrcT.LgrpRsrcCpu.value -> LgrpRsrcT.LgrpRsrcCpu
                LgrpRsrcT.LgrpRsrcMem.value -> LgrpRsrcT.LgrpRsrcMem
                LgrpRsrcT.LgrpRsrcTypes.value -> LgrpRsrcT.LgrpRsrcTypes
                else -> throw IllegalArgumentException("Invalid LgrpRsrcT discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<LgrpRsrcT> =
            TransparentTypeLayout<LgrpRsrcT, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioOffset: OffT,
    public var aioReqprio: CInt,
    public var aioSigevent: Sigevent,
    public var aioLioOpcode: CInt,
    public var aioResultp: AioResultT,
    public var aioState: CChar,
    public var aioReturned: CChar,
    public var aioPad1: UByteArray,
    public var aioFlags: CInt,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioBuf, aioNbytes, aioOffset, aioReqprio, aioSigevent, aioLioOpcode, aioResultp, aioState, aioReturned, aioPad1, aioFlags)

    override fun toString(): String = "Aiocb(aioFildes=$aioFildes, aioBuf=$aioBuf, aioNbytes=$aioNbytes, aioOffset=$aioOffset, aioReqprio=$aioReqprio, aioSigevent=$aioSigevent, aioLioOpcode=$aioLioOpcode, aioResultp=$aioResultp, aioState=$aioState, aioReturned=$aioReturned, aioPad1=$aioPad1, aioFlags=$aioFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aiocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aiocb",
                    fields =
                        listOf(
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", 8L, 8L),
                            FieldSpec("aioOffset", 8L, 8L),
                            FieldSpec("aioReqprio", 4L, 4L),
                            FieldSpec("aioSigevent", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("aioLioOpcode", 4L, 4L),
                            FieldSpec("aioResultp", AioResultT.typeLayout().sizeBytes, AioResultT.typeLayout().alignBytes),
                            FieldSpec("aioState", 1L, 1L),
                            FieldSpec("aioReturned", 1L, 1L),
                            FieldSpec("aioPad1", 2L, 1L),
                            FieldSpec("aioFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aiocb(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode")),
                        (AioResultT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioResultp")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReturned")),
                        (PrimitiveArrayLayouts.uByteArray(2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad1")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.aioBuf)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.aioNbytes)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.aioOffset)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.aioReqprio)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode"), value.aioLioOpcode)
                    (AioResultT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioResultp"), value.aioResultp)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState"), value.aioState)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReturned"), value.aioReturned)
                    (PrimitiveArrayLayouts.uByteArray(2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad1"), value.aioPad1)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioFlags"), value.aioFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aiocb> = TYPE_LAYOUT

        public operator fun invoke(
            aioFildes: CInt,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioOffset: OffT,
            aioReqprio: CInt,
            aioSigevent: Sigevent,
            aioLioOpcode: CInt,
            aioResultp: AioResultT,
            aioState: CChar,
            aioReturned: CChar,
            aioPad1: UByteArray,
            aioFlags: CInt,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioOffset = aioOffset,
                aioReqprio = aioReqprio,
                aioSigevent = aioSigevent,
                aioLioOpcode = aioLioOpcode,
                aioResultp = aioResultp,
                aioState = aioState,
                aioReturned = aioReturned,
                aioPad1 = aioPad1,
                aioFlags = aioFlags,
            )
    }
}

public open class ShmidDs internal constructor(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmFlags: UintptrT,
    public var shmLkcnt: CUshort,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: ShmattT,
    public var shmCnattch: CUlong,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    shmAmpCtorArg: MutPtr,
    public var shmGransize: ULong,
    public var shmAllocated: ULong,
    public var shmPad4: LongArray,
) {
    public var shmAmp: MutPtr = shmAmpCtorArg
        internal set

    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmFlags, shmLkcnt, shmLpid, shmCpid, shmNattch, shmCnattch, shmAtime, shmDtime, shmCtime, shmAmp, shmGransize, shmAllocated, shmPad4)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmFlags=$shmFlags, shmLkcnt=$shmLkcnt, shmLpid=$shmLpid, shmCpid=$shmCpid, shmNattch=$shmNattch, shmCnattch=$shmCnattch, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmAmp=$shmAmp, shmGransize=$shmGransize, shmAllocated=$shmAllocated, shmPad4=$shmPad4)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmFlags", 8L, 8L),
                            FieldSpec("shmLkcnt", 2L, 2L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("shmCnattch", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmAmp", 8L, 8L),
                            FieldSpec("shmGransize", 8L, 8L),
                            FieldSpec("shmAllocated", 8L, 8L),
                            FieldSpec("shmPad4", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmFlags")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAmp")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmGransize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAllocated")),
                        (PrimitiveArrayLayouts.longArray(1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPad4")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmFlags"), value.shmFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt"), value.shmLkcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch"), value.shmCnattch)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAmp"), value.shmAmp)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmGransize"), value.shmGransize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAllocated"), value.shmAllocated)
                    (PrimitiveArrayLayouts.longArray(1)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPad4"), value.shmPad4)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT

        public operator fun invoke(
            shmPerm: IpcPerm,
            shmSegsz: SizeT,
            shmFlags: UintptrT,
            shmLkcnt: CUshort,
            shmLpid: PidT,
            shmCpid: PidT,
            shmNattch: ShmattT,
            shmCnattch: CUlong,
            shmAtime: TimeT,
            shmDtime: TimeT,
            shmCtime: TimeT,
            shmAmp: MutPtr,
            shmGransize: ULong,
            shmAllocated: ULong,
            shmPad4: LongArray,
        ): ShmidDs =
            ShmidDs(
                shmPerm = shmPerm,
                shmSegsz = shmSegsz,
                shmFlags = shmFlags,
                shmLkcnt = shmLkcnt,
                shmLpid = shmLpid,
                shmCpid = shmCpid,
                shmNattch = shmNattch,
                shmCnattch = shmCnattch,
                shmAtime = shmAtime,
                shmDtime = shmDtime,
                shmCtime = shmCtime,
                shmAmpCtorArg = shmAmp,
                shmGransize = shmGransize,
                shmAllocated = shmAllocated,
                shmPad4 = shmPad4,
            )
    }
}

public open class XrsT internal constructor(
    public var xrsId: CUlong,
    xrsPtrCtorArg: MutPtr,
) {
    public var xrsPtr: MutPtr = xrsPtrCtorArg
        internal set

    public open fun clone(): XrsT = XrsT(xrsId, xrsPtr)

    override fun toString(): String = "XrsT(xrsId=$xrsId, xrsPtr=$xrsPtr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XrsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XrsT",
                    fields =
                        listOf(
                            FieldSpec("xrsId", 8L, 8L),
                            FieldSpec("xrsPtr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XrsT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.xrsId)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.xrsPtr)
                },
            )

        public fun typeLayout(): StructTypeLayout<XrsT> = TYPE_LAYOUT

        public operator fun invoke(
            xrsId: CUlong,
            xrsPtr: MutPtr,
        ): XrsT =
            XrsT(
                xrsId = xrsId,
                xrsPtrCtorArg = xrsPtr,
            )
    }
}

public open class Utmpx(
    public var utUser: UByteArray,
    public var utId: UByteArray,
    public var utLine: UByteArray,
    public var utPid: PidT,
    public var utType: CShort,
    public var utExit: ExitStatus,
    public var utTv: Timeval,
    public var utSession: CInt,
    public var pad: IntArray,
    public var utSyslen: CShort,
    public var utHost: UByteArray,
) {
    public open fun clone(): Utmpx = Utmpx(utUser, utId, utLine, utPid, utType, utExit, utTv, utSession, pad, utSyslen, utHost)

    override fun toString(): String = "Utmpx(utUser=$utUser, utId=$utId, utLine=$utLine, utPid=$utPid, utType=$utType, utExit=$utExit, utTv=$utTv, utSession=$utSession, pad=$pad, utSyslen=$utSyslen, utHost=$utHost)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utUser", ((UTMP_USER_LEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utId", ((UTMP_ID_LEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utLine", ((UTMP_LINE_LEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utExit", ExitStatus.typeLayout().sizeBytes, ExitStatus.typeLayout().alignBytes),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utSession", 4L, 4L),
                            FieldSpec("pad", 20L, 4L),
                            FieldSpec("utSyslen", 2L, 2L),
                            FieldSpec("utHost", 257L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (PrimitiveArrayLayouts.uByteArray(UTMP_USER_LEN)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(UTMP_ID_LEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")),
                        (PrimitiveArrayLayouts.uByteArray(UTMP_LINE_LEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType")),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (PrimitiveArrayLayouts.intArray(5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen")),
                        (PrimitiveArrayLayouts.uByteArray(257)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(UTMP_USER_LEN)).writeNative(addr, value.utUser)
                    (PrimitiveArrayLayouts.uByteArray(UTMP_ID_LEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (PrimitiveArrayLayouts.uByteArray(UTMP_LINE_LEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType"), value.utType)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (PrimitiveArrayLayouts.intArray(5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen"), value.utSyslen)
                    (PrimitiveArrayLayouts.uByteArray(257)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class DoorDescTDDataDDesc(
    public var dDescriptor: CInt,
    public var dId: DoorIdT,
) {
    public open fun clone(): DoorDescTDDataDDesc = DoorDescTDDataDDesc(dDescriptor, dId)

    override fun toString(): String = "DoorDescTDDataDDesc(dDescriptor=$dDescriptor, dId=$dId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DoorDescTDDataDDesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DoorDescTDDataDDesc",
                    fields =
                        listOf(
                            FieldSpec("dDescriptor", 4L, 4L),
                            FieldSpec("dId", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    DoorDescTDDataDDesc(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.dDescriptor)
                    (PrimitiveLayouts.U64).writeNative(addr + 4L, value.dId)
                },
            )

        public fun typeLayout(): StructTypeLayout<DoorDescTDDataDDesc> = TYPE_LAYOUT
    }
}

public open class DoorDescTDData(
    public var dDesc: DoorDescTDDataDDesc? = null,
    public var dResv: IntArray? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<DoorDescTDData> =
            object : TypeLayout<DoorDescTDData> {
                override val alignBytes: Long = listOf((DoorDescTDDataDDesc.typeLayout()).alignBytes, (PrimitiveArrayLayouts.intArray(5)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((DoorDescTDDataDDesc.typeLayout()).sizeBytes, (PrimitiveArrayLayouts.intArray(5)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): DoorDescTDData =
                    DoorDescTDData(dDesc = (DoorDescTDDataDDesc.typeLayout()).readNative(addr), dResv = (PrimitiveArrayLayouts.intArray(5)).readNative(addr))
                override fun writeNative(addr: Long, value: DoorDescTDData) {
                    value.dDesc?.let { (DoorDescTDDataDDesc.typeLayout()).writeNative(addr, it) }
                    value.dResv?.let { (PrimitiveArrayLayouts.intArray(5)).writeNative(addr, it) }
                }
            }
    }
}

public open class DoorDescT(
    public var dAttributes: DoorAttrT,
    public var dData: DoorDescTDData,
) {
    public open fun clone(): DoorDescT = DoorDescT(dAttributes, dData)

    override fun toString(): String = "DoorDescT(dAttributes=$dAttributes, dData=$dData)"

    public companion object
}

public open class DoorArgT internal constructor(
    dataPtrCtorArg: ConstPtr,
    public var dataSize: SizeT,
    descPtrCtorArg: ConstPtr,
    public var decNum: CUint,
    rbufCtorArg: ConstPtr,
    public var rsize: SizeT,
) {
    public var dataPtr: ConstPtr = dataPtrCtorArg
        internal set

    public var descPtr: ConstPtr = descPtrCtorArg
        internal set

    public var rbuf: ConstPtr = rbufCtorArg
        internal set

    public open fun clone(): DoorArgT = DoorArgT(dataPtr, dataSize, descPtr, decNum, rbuf, rsize)

    override fun toString(): String = "DoorArgT(dataPtr=$dataPtr, dataSize=$dataSize, descPtr=$descPtr, decNum=$decNum, rbuf=$rbuf, rsize=$rsize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DoorArgT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DoorArgT",
                    fields =
                        listOf(
                            FieldSpec("dataPtr", 8L, 8L),
                            FieldSpec("dataSize", 8L, 8L),
                            FieldSpec("descPtr", 8L, 8L),
                            FieldSpec("decNum", 4L, 4L),
                            FieldSpec("rbuf", 8L, 8L),
                            FieldSpec("rsize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DoorArgT(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.dataPtr)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dataSize)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.descPtr)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.decNum)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 32L, value.rbuf)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.rsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<DoorArgT> = TYPE_LAYOUT

        public operator fun invoke(
            dataPtr: ConstPtr,
            dataSize: SizeT,
            descPtr: ConstPtr,
            decNum: CUint,
            rbuf: ConstPtr,
            rsize: SizeT,
        ): DoorArgT =
            DoorArgT(
                dataPtrCtorArg = dataPtr,
                dataSize = dataSize,
                descPtrCtorArg = descPtr,
                decNum = decNum,
                rbufCtorArg = rbuf,
                rsize = rsize,
            )
    }
}

// Note(solaris): O_DIRECT and SIGINFO are NOT available on Solaris.
// But in past they were defined here and thus other crates expected them.
// Latest version v0.29.0 of Nix crate still expects this. Since last
// version of Nix crate is almost one year ago let's define these two
// temporarily before new Nix version is released.
public val O_DIRECT: CInt = 0x2000000

public val SIGINFO: CInt = 41

public val UTMP_USER_LEN: Int = 32

public val UTMP_LINE_LEN: Int = 32

public val UTMP_ID_LEN: Int = 4

public val PORT_SOURCE_POSTWAIT: CInt = 8

public val PORT_SOURCE_SIGNAL: CInt = 9

public val AF_LOCAL: CInt = 1

// AF_UNIX
public val AF_FILE: CInt = 1

// AF_UNIX
public val TCP_KEEPIDLE: CInt = 0x1d

public val TCP_KEEPINTVL: CInt = 0x1e

public val TCP_KEEPCNT: CInt = 0x1f

public val F_DUPFD_CLOEXEC: CInt = 47

public val F_DUPFD_CLOFORK: CInt = 49

public val F_DUP2FD_CLOEXEC: CInt = 48

public val F_DUP2FD_CLOFORK: CInt = 50

public val PC_LAST: CInt = 102

public val PRIV_PROC_SENSITIVE: CUint = 0x0008u

public val PRIV_PFEXEC_AUTH: CUint = 0x0200u

public val PRIV_PROC_TPD: CUint = 0x0400u

public val PRIV_TPD_UNSAFE: CUint = 0x0800u

public val PRIV_PROC_TPD_RESET: CUint = 0x1000u

public val PRIV_TPD_KILLABLE: CUint = 0x2000u

public val POSIX_SPAWN_SETSID: CShort = 0x400

public val PRIV_USER: CUint = PRIV_DEBUG or PRIV_PROC_SENSITIVE or NET_MAC_AWARE or NET_MAC_AWARE_INHERIT or PRIV_XPOLICY or PRIV_AWARE_RESET or PRIV_PFEXEC or PRIV_PFEXEC_AUTH or PRIV_PROC_TPD or PRIV_TPD_UNSAFE or PRIV_TPD_KILLABLE or PRIV_PROC_TPD_RESET

// DIFF(main): changed to `* const *` in e77f551de9
public expect fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt

public expect fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt

public expect fun doorCall(d: CInt, params: MutPtr): CInt

public expect fun doorReturn(dataPtr: MutPtr, dataSize: SizeT, descPtr: MutPtr, numDesc: CUint): CInt

public expect fun doorCreate(serverProcedure: CFnPtr, cookie: MutPtr, attributes: DoorAttrT): CInt

public expect fun fattach(fildes: CInt, path: ConstPtr): CInt

public expect fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt

public expect fun euidaccess(path: ConstPtr, amode: CInt): CInt

public expect fun openpty(amain: MutPtr, asubord: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt

public expect fun forkpty(amain: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT
