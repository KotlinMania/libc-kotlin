// port-lint: source unix/solarish/solaris.rs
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
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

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

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            LgrpRsrcCpu -> "LGRP_RSRC_CPU"
            LgrpRsrcMem -> "LGRP_RSRC_MEM"
            LgrpRsrcTypes -> "LGRP_RSRC_TYPES"
        }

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
    public var aioPad1: MutableList<CChar>,
    public var aioFlags: CInt,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioBuf, aioNbytes, aioOffset, aioReqprio, aioSigevent.clone(), aioLioOpcode, aioResultp, aioState, aioReturned, aioPad1.toMutableList(), aioFlags)

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, aio_offset: $aioOffset, aio_reqprio: $aioReqprio, aio_sigevent: $aioSigevent, aio_lio_opcode: $aioLioOpcode, aio_resultp: $aioResultp, aio_state: $aioState, aio_returned: $aioReturned, aio__pad1: $aioPad1, aio_flags: $aioFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aiocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aiocb",
                    fields =
                        listOf(
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("aioOffset", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioOffset")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio")),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode")),
                        (AioResultT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioResultp")),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState")),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReturned")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad1")).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.aioBuf)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes"), value.aioNbytes)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioOffset"), value.aioOffset)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio"), value.aioReqprio)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode"), value.aioLioOpcode)
                    (AioResultT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioResultp"), value.aioResultp)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState"), value.aioState)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReturned"), value.aioReturned)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad1"), value.aioPad1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioFlags"), value.aioFlags)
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
            aioPad1: MutableList<CChar>,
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

    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmFlags, shmLkcnt, shmLpid, shmCpid, shmNattch, shmCnattch, shmAtime, shmDtime, shmCtime, shmAmp, shmGransize, shmAllocated, shmPad4.copyOf())

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_flags: $shmFlags, shm_lkcnt: $shmLkcnt, shm_lpid: $shmLpid, shm_cpid: $shmCpid, shm_nattch: $shmNattch, shm_cnattch: $shmCnattch, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime, shm_amp: $shmAmp, shm_gransize: $shmGransize, shm_allocated: $shmAllocated, shm_pad4: ${shmPad4.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmFlags", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmLkcnt", 2L, 2L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmCnattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmDtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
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
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmFlags")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAmp")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmGransize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAllocated")),
                        (PrimitiveArrayLayouts.longArray(1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPad4")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmFlags"), value.shmFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt"), value.shmLkcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch"), value.shmCnattch)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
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

    override fun toString(): String = "xrs_t { xrs_id: $xrsId, xrs_ptr: $xrsPtr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XrsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XrsT",
                    fields =
                        listOf(
                            FieldSpec("xrsId", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("xrsPtr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XrsT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xrsId")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xrsPtr")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xrsId"), value.xrsId)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xrsPtr"), value.xrsPtr)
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
    public var utUser: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utLine: MutableList<CChar>,
    public var utPid: PidT,
    public var utType: CShort,
    public var utExit: ExitStatus,
    public var utTv: Timeval,
    public var utSession: CInt,
    public var pad: MutableList<CInt>,
    public var utSyslen: CShort,
    public var utHost: MutableList<CChar>,
) {
    public open fun clone(): Utmpx = Utmpx(utUser.toMutableList(), utId.toMutableList(), utLine.toMutableList(), utPid, utType, utExit, utTv.clone(), utSession, pad.toMutableList(), utSyslen, utHost.toMutableList())

    override fun toString(): String = "utmpx { ut_user: $utUser, ut_id: $utId, ut_line: $utLine, ut_pid: $utPid, ut_type: $utType, ut_exit: $utExit, ut_tv: $utTv, ut_session: $utSession, pad: $pad, ut_syslen: $utSyslen, ut_host: $utHost }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utUser", ((UTMP_USER_LEN).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utId", ((UTMP_ID_LEN).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utLine", ((UTMP_LINE_LEN).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTMP_USER_LEN.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTMP_ID_LEN.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTMP_LINE_LEN.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType")),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")).toMutableList(),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTMP_USER_LEN.toIndex())).writeNative(addr, value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTMP_ID_LEN.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTMP_LINE_LEN.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType"), value.utType)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen"), value.utSyslen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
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

    override fun toString(): String = "door_desc_t__d_data__d_desc { d_descriptor: $dDescriptor, d_id: $dId }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.dDescriptor)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 4L, value.dId)
                },
            )

        public fun typeLayout(): StructTypeLayout<DoorDescTDDataDDesc> = TYPE_LAYOUT
    }
}

public open class DoorDescTDData(
    public var dDesc: DoorDescTDDataDDesc? = null,
    public var dResv: MutableList<CInt>? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<DoorDescTDData> =
            object : TypeLayout<DoorDescTDData> {
                override val alignBytes: Long = listOf((DoorDescTDDataDDesc.typeLayout()).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_INT, 5)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((DoorDescTDDataDDesc.typeLayout()).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_INT, 5)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): DoorDescTDData =
                    DoorDescTDData(dDesc = (DoorDescTDDataDDesc.typeLayout()).readNative(addr), dResv = (fixedListTypeLayout(PrimitiveLayouts.C_INT, 5)).readNative(addr).toMutableList())
                override fun writeNative(addr: Long, value: DoorDescTDData) {
                    value.dDesc?.let { (DoorDescTDDataDDesc.typeLayout()).writeNative(addr, it) }
                    value.dResv?.let { (fixedListTypeLayout(PrimitiveLayouts.C_INT, 5)).writeNative(addr, it) }
                }
            }
    }
}

public open class DoorDescT(
    public var dAttributes: DoorAttrT,
    public var dData: DoorDescTDData,
) {
    public open fun clone(): DoorDescT = DoorDescT(dAttributes, dData)

    override fun toString(): String = "door_desc_t { d_attributes: $dAttributes, d_data: $dData }"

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

    override fun toString(): String = "door_arg_t { data_ptr: $dataPtr, data_size: $dataSize, desc_ptr: $descPtr, dec_num: $decNum, rbuf: $rbuf, rsize: $rsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DoorArgT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DoorArgT",
                    fields =
                        listOf(
                            FieldSpec("dataPtr", 8L, 8L),
                            FieldSpec("dataSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("descPtr", 8L, 8L),
                            FieldSpec("decNum", 4L, 4L),
                            FieldSpec("rbuf", 8L, 8L),
                            FieldSpec("rsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DoorArgT(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dataSize")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("descPtr")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("decNum")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbuf")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.dataPtr)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dataSize"), value.dataSize)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("descPtr"), value.descPtr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("decNum"), value.decNum)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbuf"), value.rbuf)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsize"), value.rsize)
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
public val O_DIRECT: CInt = 0x2000000.toCInt()

public val SIGINFO: CInt = 41.toCInt()

public val UTMP_USER_LEN: Usize = 32u.toUsize()

public val UTMP_LINE_LEN: Usize = 32u.toUsize()

public val UTMP_ID_LEN: Usize = 4u.toUsize()

public val PORT_SOURCE_POSTWAIT: CInt = 8.toCInt()

public val PORT_SOURCE_SIGNAL: CInt = 9.toCInt()

public val AF_LOCAL: CInt = 1.toCInt()

// AF_UNIX
public val AF_FILE: CInt = 1.toCInt()

// AF_UNIX
public val TCP_KEEPIDLE: CInt = 0x1d.toCInt()

public val TCP_KEEPINTVL: CInt = 0x1e.toCInt()

public val TCP_KEEPCNT: CInt = 0x1f.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 47.toCInt()

public val F_DUPFD_CLOFORK: CInt = 49.toCInt()

public val F_DUP2FD_CLOEXEC: CInt = 48.toCInt()

public val F_DUP2FD_CLOFORK: CInt = 50.toCInt()

public val PC_LAST: CInt = 102.toCInt()

public val PRIV_PROC_SENSITIVE: CUint = 0x0008u.toCUint()

public val PRIV_PFEXEC_AUTH: CUint = 0x0200u.toCUint()

public val PRIV_PROC_TPD: CUint = 0x0400u.toCUint()

public val PRIV_TPD_UNSAFE: CUint = 0x0800u.toCUint()

public val PRIV_PROC_TPD_RESET: CUint = 0x1000u.toCUint()

public val PRIV_TPD_KILLABLE: CUint = 0x2000u.toCUint()

public val POSIX_SPAWN_SETSID: CShort = 0x400.toCShort()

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
