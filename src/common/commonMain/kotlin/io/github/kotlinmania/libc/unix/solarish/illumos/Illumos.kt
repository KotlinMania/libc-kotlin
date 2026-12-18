// port-lint: source unix/solarish/illumos.rs
package io.github.kotlinmania.libc.unix.solarish.illumos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.solarish.AioResultT
import io.github.kotlinmania.libc.unix.solarish.CaddrT
import io.github.kotlinmania.libc.unix.solarish.ExitStatus
import io.github.kotlinmania.libc.unix.solarish.IdT
import io.github.kotlinmania.libc.unix.solarish.IpcPerm
import io.github.kotlinmania.libc.unix.solarish.NET_MAC_AWARE
import io.github.kotlinmania.libc.unix.solarish.NET_MAC_AWARE_INHERIT
import io.github.kotlinmania.libc.unix.solarish.OffT
import io.github.kotlinmania.libc.unix.solarish.PRIV_AWARE_RESET
import io.github.kotlinmania.libc.unix.solarish.PRIV_DEBUG
import io.github.kotlinmania.libc.unix.solarish.PRIV_PFEXEC
import io.github.kotlinmania.libc.unix.solarish.PRIV_XPOLICY
import io.github.kotlinmania.libc.unix.solarish.ProcessoridT
import io.github.kotlinmania.libc.unix.solarish.PsetidT
import io.github.kotlinmania.libc.unix.solarish.PthreadT
import io.github.kotlinmania.libc.unix.solarish.ShmattT
import io.github.kotlinmania.libc.unix.solarish.Sigevent
import io.github.kotlinmania.libc.unix.solarish.SpeedT
import io.github.kotlinmania.libc.unix.solarish.TimeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public typealias LgrpRsrcT = CInt

public typealias LgrpAffinityT = CInt

public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioOffset: OffT,
    public var aioReqprio: CInt,
    public var aioSigevent: Sigevent,
    public var aioLioOpcode: CInt,
    public var aioResultp: AioResultT,
    public var aioState: CInt,
    public var aioPad: MutableList<CInt>,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioBuf, aioNbytes, aioOffset, aioReqprio, aioSigevent.clone(), aioLioOpcode, aioResultp, aioState, aioPad.toMutableList())

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, aio_offset: $aioOffset, aio_reqprio: $aioReqprio, aio_sigevent: $aioSigevent, aio_lio_opcode: $aioLioOpcode, aio_resultp: $aioResultp, aio_state: $aioState, aio__pad: $aioPad }"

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
                            FieldSpec("aioState", 4L, 4L),
                            FieldSpec("aioPad", 4L, 4L),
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
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad")).toMutableList(),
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
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState"), value.aioState)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 1)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad"), value.aioPad)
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
            aioState: CInt,
            aioPad: MutableList<CInt>,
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
                aioPad = aioPad,
            )
    }
}

public open class ShmidDs internal constructor(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    shmAmpCtorArg: MutPtr,
    public var shmLkcnt: CUshort,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: ShmattT,
    public var shmCnattch: CUlong,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmPad4: LongArray,
) {
    public var shmAmp: MutPtr = shmAmpCtorArg
        internal set

    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmAmp, shmLkcnt, shmLpid, shmCpid, shmNattch, shmCnattch, shmAtime, shmDtime, shmCtime, shmPad4.copyOf())

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_amp: $shmAmp, shm_lkcnt: $shmLkcnt, shm_lpid: $shmLpid, shm_cpid: $shmCpid, shm_nattch: $shmNattch, shm_cnattch: $shmCnattch, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime, shm_pad4: ${shmPad4.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmAmp", 8L, 8L),
                            FieldSpec("shmLkcnt", 2L, 2L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmCnattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmDtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmPad4", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAmp")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveArrayLayouts.longArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPad4")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAmp"), value.shmAmp)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt"), value.shmLkcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch"), value.shmCnattch)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveArrayLayouts.longArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPad4"), value.shmPad4)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT

        public operator fun invoke(
            shmPerm: IpcPerm,
            shmSegsz: SizeT,
            shmAmp: MutPtr,
            shmLkcnt: CUshort,
            shmLpid: PidT,
            shmCpid: PidT,
            shmNattch: ShmattT,
            shmCnattch: CUlong,
            shmAtime: TimeT,
            shmDtime: TimeT,
            shmCtime: TimeT,
            shmPad4: LongArray,
        ): ShmidDs =
            ShmidDs(
                shmPerm = shmPerm,
                shmSegsz = shmSegsz,
                shmAmpCtorArg = shmAmp,
                shmLkcnt = shmLkcnt,
                shmLpid = shmLpid,
                shmCpid = shmCpid,
                shmNattch = shmNattch,
                shmCnattch = shmCnattch,
                shmAtime = shmAtime,
                shmDtime = shmDtime,
                shmCtime = shmCtime,
                shmPad4 = shmPad4,
            )
    }
}

public open class FilInfo(
    public var fiFlags: CInt,
    public var fiPos: CInt,
    public var fiName: MutableList<CChar>,
) {
    public open fun clone(): FilInfo = FilInfo(fiFlags, fiPos, fiName.toMutableList())

    override fun toString(): String = "fil_info { fi_flags: $fiFlags, fi_pos: $fiPos, fi_name: $fiName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FilInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FilInfo",
                    fields =
                        listOf(
                            FieldSpec("fiFlags", 4L, 4L),
                            FieldSpec("fiPos", 4L, 4L),
                            FieldSpec("fiName", ((FILNAME_MAX.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FilInfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (FILNAME_MAX.toUsize()).toIndex())).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.fiFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.fiPos)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (FILNAME_MAX.toUsize()).toIndex())).writeNative(addr + 8L, value.fiName)
                },
            )

        public fun typeLayout(): StructTypeLayout<FilInfo> = TYPE_LAYOUT
    }
}

public open class EpollEvent(
    public var events: UInt,
    public var u64: ULong,
) {
    public open fun clone(): EpollEvent = EpollEvent(events, u64)

    override fun toString(): String = "epoll_event { events: $events, u64: $u64 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<EpollEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "EpollEvent",
                    fields =
                        listOf(
                            FieldSpec("events", 4L, 4L),
                            FieldSpec("u64", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    EpollEvent(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.events)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.u64)
                },
            )

        public fun typeLayout(): StructTypeLayout<EpollEvent> = TYPE_LAYOUT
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
    public var utPad: MutableList<CInt>,
    public var utSyslen: CShort,
    public var utHost: MutableList<CChar>,
) {
    public open fun clone(): Utmpx = Utmpx(utUser.toMutableList(), utId.toMutableList(), utLine.toMutableList(), utPid, utType, utExit.clone(), utTv.clone(), utSession, utPad.toMutableList(), utSyslen, utHost.toMutableList())

    override fun toString(): String = "utmpx { ut_user: $utUser, ut_id: $utId, ut_line: $utLine, ut_pid: $utPid, ut_type: $utType, ut_exit: $utExit, ut_tv: $utTv, ut_session: $utSession, ut_pad: $utPad, ut_syslen: $utSyslen, ut_host: $utHost }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utUser", ((UTX_USERSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utId", ((UTX_IDSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utExit", ExitStatus.typeLayout().sizeBytes, ExitStatus.typeLayout().alignBytes),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utSession", 4L, 4L),
                            FieldSpec("utPad", ((UTX_PADSIZE).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("utSyslen", 2L, 2L),
                            FieldSpec("utHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_USERSIZE.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_IDSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType")),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, UTX_PADSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad")).toMutableList(),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_USERSIZE.toIndex())).writeNative(addr, value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_IDSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType"), value.utType)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, UTX_PADSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad"), value.utPad)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen"), value.utSyslen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public val UTX_USERSIZE: Usize = 32u.toUsize()

public val UTX_LINESIZE: Usize = 32u.toUsize()

public val UTX_PADSIZE: Usize = 5u.toUsize()

public val UTX_IDSIZE: Usize = 4u.toUsize()

public val UTX_HOSTSIZE: Usize = 257u.toUsize()

public val AF_LOCAL: CInt = 1.toCInt()

// AF_UNIX
public val AF_FILE: CInt = 1.toCInt()

// AF_UNIX
public val EFD_SEMAPHORE: CInt = 0x1.toCInt()

public val EFD_NONBLOCK: CInt = 0x800.toCInt()

public val EFD_CLOEXEC: CInt = 0x80000.toCInt()

public val POLLRDHUP: CShort = 0x4000.toCShort()

public val TCP_KEEPIDLE: CInt = 34.toCInt()

public val TCP_KEEPCNT: CInt = 35.toCInt()

public val TCP_KEEPINTVL: CInt = 36.toCInt()

public val TCP_CONGESTION: CInt = 37.toCInt()

// These constants are correct for 64-bit programs or 32-bit programs that are
// not using large-file mode.  If Rust ever supports anything other than 64-bit
// compilation on illumos, this may require adjustment:
public val F_OFD_GETLK: CInt = 47.toCInt()

public val F_OFD_SETLK: CInt = 48.toCInt()

public val F_OFD_SETLKW: CInt = 49.toCInt()

public val F_FLOCK: CInt = 53.toCInt()

public val F_FLOCKW: CInt = 54.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 37.toCInt()

public val F_DUPFD_CLOFORK: CInt = 58.toCInt()

public val F_DUP2FD_CLOEXEC: CInt = 36.toCInt()

public val F_DUP2FD_CLOFORK: CInt = 57.toCInt()

public val F_DUP3FD: CInt = 59.toCInt()

public val FD_CLOFORK: CInt = 2.toCInt()

public val FIL_ATTACH: CInt = 0x1.toCInt()

public val FIL_DETACH: CInt = 0x2.toCInt()

public val FIL_LIST: CInt = 0x3.toCInt()

public val FILNAME_MAX: CInt = 32.toCInt()

public val FILF_PROG: CInt = 0x1.toCInt()

public val FILF_AUTO: CInt = 0x2.toCInt()

public val FILF_BYPASS: CInt = 0x4.toCInt()

public val SOL_FILTER: CInt = 0xfffc.toCInt()

public val MADV_PURGE: CInt = 9.toCInt()

public val POSIX_FADV_NORMAL: CInt = 0.toCInt()

public val POSIX_FADV_RANDOM: CInt = 1.toCInt()

public val POSIX_FADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_FADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val POSIX_SPAWN_SETSID: CShort = 0x40.toCShort()

public val SIGINFO: CInt = 41.toCInt()

public val O_DIRECT: CInt = 0x2000000.toCInt()

public val O_CLOFORK: CInt = 0x4000000.toCInt()

public val MSG_CMSG_CLOEXEC: CInt = 0x1000.toCInt()

public val MSG_CMSG_CLOFORK: CInt = 0x2000.toCInt()

public val PBIND_HARD: ProcessoridT = -3.toCInt()

public val PBIND_SOFT: ProcessoridT = -4.toCInt()

public val PS_SYSTEM: CInt = 1.toCInt()

public val MAP_FILE: CInt = 0.toCInt()

public val MAP_32BIT: CInt = 0x80.toCInt()

public val AF_NCA: CInt = 28.toCInt()

public val PF_NCA: CInt = AF_NCA

public val LOCK_SH: CInt = 1.toCInt()

public val LOCK_EX: CInt = 2.toCInt()

public val LOCK_NB: CInt = 4.toCInt()

public val LOCK_UN: CInt = 8.toCInt()

public val PC_LAST: CInt = 101.toCInt()

public val CS_PATH: CInt = 65.toCInt()

public val VSTATUS: Usize = 16u.toUsize()

public val VERASE2: Usize = 17u.toUsize()

public val EPOLLIN: CInt = 0x1.toCInt()

public val EPOLLPRI: CInt = 0x2.toCInt()

public val EPOLLOUT: CInt = 0x4.toCInt()

public val EPOLLRDNORM: CInt = 0x40.toCInt()

public val EPOLLRDBAND: CInt = 0x80.toCInt()

public val EPOLLWRNORM: CInt = 0x100.toCInt()

public val EPOLLWRBAND: CInt = 0x200.toCInt()

public val EPOLLMSG: CInt = 0x400.toCInt()

public val EPOLLERR: CInt = 0x8.toCInt()

public val EPOLLHUP: CInt = 0x10.toCInt()

public val EPOLLET: CInt = 0x80000000L.toCInt()

public val EPOLLRDHUP: CInt = 0x2000.toCInt()

public val EPOLLONESHOT: CInt = 0x40000000.toCInt()

public val EPOLLWAKEUP: CInt = 0x20000000.toCInt()

public val EPOLLEXCLUSIVE: CInt = 0x10000000.toCInt()

public val EPOLL_CLOEXEC: CInt = 0x80000.toCInt()

public val EPOLL_CTL_ADD: CInt = 1.toCInt()

public val EPOLL_CTL_MOD: CInt = 3.toCInt()

public val EPOLL_CTL_DEL: CInt = 2.toCInt()

public val PRIV_USER: CUint = PRIV_DEBUG or NET_MAC_AWARE or NET_MAC_AWARE_INHERIT or PRIV_XPOLICY or PRIV_AWARE_RESET or PRIV_PFEXEC

public val LGRP_RSRC_COUNT: LgrpRsrcT = 2.toCInt()

public val LGRP_RSRC_CPU: LgrpRsrcT = 0.toCInt()

public val LGRP_RSRC_MEM: LgrpRsrcT = 1.toCInt()

public val P_DISABLED: CInt = 0x008.toCInt()

public val AT_SUN_HWCAP2: CUint = 2023u.toCUint()

public val AT_SUN_FPTYPE: CUint = 2027u.toCUint()

public val B1000000: SpeedT = 24u.toCUint()

public val B1152000: SpeedT = 25u.toCUint()

public val B1500000: SpeedT = 26u.toCUint()

public val B2000000: SpeedT = 27u.toCUint()

public val B2500000: SpeedT = 28u.toCUint()

public val B3000000: SpeedT = 29u.toCUint()

public val B3500000: SpeedT = 30u.toCUint()

public val B4000000: SpeedT = 31u.toCUint()

// sys/systeminfo.h
public val SI_ADDRESS_WIDTH: CInt = 520.toCInt()

// sys/timerfd.h
public val TFD_CLOEXEC: Int = 524288

public val TFD_NONBLOCK: Int = 2048

public val TFD_TIMER_ABSTIME: Int = (1u.toUsize() shl 0).toIndex()

public val TFD_TIMER_CANCEL_ON_SET: Int = (1u.toUsize() shl 1).toIndex()

public expect fun eventfd(initval: CUint, flags: CInt): CInt

public expect fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt

public expect fun epollCreate(size: CInt): CInt

public expect fun epollCreate1(flags: CInt): CInt

public expect fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt

public expect fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt

public expect fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt

public expect fun psetBindLwp(pset: PsetidT, id: IdT, pid: PidT, opset: MutPtr): CInt

public expect fun psetGetloadavg(pset: PsetidT, load: MutPtr, num: CInt): CInt

public expect fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt

public expect fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt

public expect fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt

public expect fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt

public expect fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt

public expect fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT

public expect fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT

public expect fun getpagesizes2(pagesize: MutPtr, nelem: CInt): CInt

public expect fun posixSpawnFileActionsAddfchdirNp(fileActions: MutPtr, fd: CInt): CInt

public expect fun ptsnameR(fildes: CInt, name: MutPtr, namelen: SizeT): CInt

public expect fun syncfs(fd: CInt): CInt

public expect fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt

public expect fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt

public expect fun timerfdCreate(clockid: CInt, flags: CInt): CInt

public expect fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt

public expect fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt
