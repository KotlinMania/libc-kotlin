// port-lint: source unix/solarish/illumos.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish.illumos

import io.github.kotlinmania.libc.*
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
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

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
    public var aioPad: IntArray,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioBuf, aioNbytes, aioOffset, aioReqprio, aioSigevent, aioLioOpcode, aioResultp, aioState, aioPad)

    override fun toString(): String = "Aiocb(aioFildes=$aioFildes, aioBuf=$aioBuf, aioNbytes=$aioNbytes, aioOffset=$aioOffset, aioReqprio=$aioReqprio, aioSigevent=$aioSigevent, aioLioOpcode=$aioLioOpcode, aioResultp=$aioResultp, aioState=$aioState, aioPad=$aioPad)"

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
                            FieldSpec("aioState", 4L, 4L),
                            FieldSpec("aioPad", 4L, 4L),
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
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState")),
                        (PrimitiveArrayLayouts.intArray(1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad")),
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
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioState"), value.aioState)
                    (PrimitiveArrayLayouts.intArray(1)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioPad"), value.aioPad)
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
            aioPad: IntArray,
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

    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmAmp, shmLkcnt, shmLpid, shmCpid, shmNattch, shmCnattch, shmAtime, shmDtime, shmCtime, shmPad4)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmAmp=$shmAmp, shmLkcnt=$shmLkcnt, shmLpid=$shmLpid, shmCpid=$shmCpid, shmNattch=$shmNattch, shmCnattch=$shmCnattch, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmPad4=$shmPad4)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmAmp", 8L, 8L),
                            FieldSpec("shmLkcnt", 2L, 2L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("shmCnattch", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmPad4", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAmp")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveArrayLayouts.longArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPad4")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAmp"), value.shmAmp)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLkcnt"), value.shmLkcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCnattch"), value.shmCnattch)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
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
    public var fiName: UByteArray,
) {
    public open fun clone(): FilInfo = FilInfo(fiFlags, fiPos, fiName)

    override fun toString(): String = "FilInfo(fiFlags=$fiFlags, fiPos=$fiPos, fiName=$fiName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FilInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FilInfo",
                    fields =
                        listOf(
                            FieldSpec("fiFlags", 4L, 4L),
                            FieldSpec("fiPos", 4L, 4L),
                            FieldSpec("fiName", ((FILNAME_MAX).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FilInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(FILNAME_MAX)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.fiFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.fiPos)
                    (PrimitiveArrayLayouts.uByteArray(FILNAME_MAX)).writeNative(addr + 8L, value.fiName)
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

    override fun toString(): String = "EpollEvent(events=$events, u64=$u64)"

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
    public var utUser: UByteArray,
    public var utId: UByteArray,
    public var utLine: UByteArray,
    public var utPid: PidT,
    public var utType: CShort,
    public var utExit: ExitStatus,
    public var utTv: Timeval,
    public var utSession: CInt,
    public var utPad: IntArray,
    public var utSyslen: CShort,
    public var utHost: UByteArray,
) {
    public open fun clone(): Utmpx = Utmpx(utUser, utId, utLine, utPid, utType, utExit, utTv, utSession, utPad, utSyslen, utHost)

    override fun toString(): String = "Utmpx(utUser=$utUser, utId=$utId, utLine=$utLine, utPid=$utPid, utType=$utType, utExit=$utExit, utTv=$utTv, utSession=$utSession, utPad=$utPad, utSyslen=$utSyslen, utHost=$utHost)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utUser", ((UTX_USERSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utId", ((UTX_IDSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utExit", ExitStatus.typeLayout().sizeBytes, ExitStatus.typeLayout().alignBytes),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utSession", 4L, 4L),
                            FieldSpec("utPad", ((UTX_PADSIZE).toLong() * (PrimitiveLayouts.I32).strideBytes), 4L),
                            FieldSpec("utSyslen", 2L, 2L),
                            FieldSpec("utHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (PrimitiveArrayLayouts.uByteArray(UTX_USERSIZE)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(UTX_IDSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType")),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (PrimitiveArrayLayouts.intArray(UTX_PADSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(UTX_USERSIZE)).writeNative(addr, value.utUser)
                    (PrimitiveArrayLayouts.uByteArray(UTX_IDSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType"), value.utType)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (PrimitiveArrayLayouts.intArray(UTX_PADSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad"), value.utPad)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSyslen"), value.utSyslen)
                    (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public val UTX_USERSIZE: Int = 32

public val UTX_LINESIZE: Int = 32

public val UTX_PADSIZE: Int = 5

public val UTX_IDSIZE: Int = 4

public val UTX_HOSTSIZE: Int = 257

public val AF_LOCAL: CInt = 1

// AF_UNIX
public val AF_FILE: CInt = 1

// AF_UNIX
public val EFD_SEMAPHORE: CInt = 0x1

public val EFD_NONBLOCK: CInt = 0x800

public val EFD_CLOEXEC: CInt = 0x80000

public val POLLRDHUP: CShort = 0x4000

public val TCP_KEEPIDLE: CInt = 34

public val TCP_KEEPCNT: CInt = 35

public val TCP_KEEPINTVL: CInt = 36

public val TCP_CONGESTION: CInt = 37

// These constants are correct for 64-bit programs or 32-bit programs that are
// not using large-file mode.  If Rust ever supports anything other than 64-bit
// compilation on illumos, this may require adjustment:
public val F_OFD_GETLK: CInt = 47

public val F_OFD_SETLK: CInt = 48

public val F_OFD_SETLKW: CInt = 49

public val F_FLOCK: CInt = 53

public val F_FLOCKW: CInt = 54

public val F_DUPFD_CLOEXEC: CInt = 37

public val F_DUPFD_CLOFORK: CInt = 58

public val F_DUP2FD_CLOEXEC: CInt = 36

public val F_DUP2FD_CLOFORK: CInt = 57

public val F_DUP3FD: CInt = 59

public val FD_CLOFORK: CInt = 2

public val FIL_ATTACH: CInt = 0x1

public val FIL_DETACH: CInt = 0x2

public val FIL_LIST: CInt = 0x3

public val FILNAME_MAX: CInt = 32

public val FILF_PROG: CInt = 0x1

public val FILF_AUTO: CInt = 0x2

public val FILF_BYPASS: CInt = 0x4

public val SOL_FILTER: CInt = 0xfffc

public val MADV_PURGE: CInt = 9

public val POSIX_FADV_NORMAL: CInt = 0

public val POSIX_FADV_RANDOM: CInt = 1

public val POSIX_FADV_SEQUENTIAL: CInt = 2

public val POSIX_FADV_WILLNEED: CInt = 3

public val POSIX_FADV_DONTNEED: CInt = 4

public val POSIX_FADV_NOREUSE: CInt = 5

public val POSIX_SPAWN_SETSID: CShort = 0x40

public val SIGINFO: CInt = 41

public val O_DIRECT: CInt = 0x2000000

public val O_CLOFORK: CInt = 0x4000000

public val MSG_CMSG_CLOEXEC: CInt = 0x1000

public val MSG_CMSG_CLOFORK: CInt = 0x2000

public val PBIND_HARD: ProcessoridT = -3

public val PBIND_SOFT: ProcessoridT = -4

public val PS_SYSTEM: CInt = 1

public val MAP_FILE: CInt = 0

public val MAP_32BIT: CInt = 0x80

public val AF_NCA: CInt = 28

public val PF_NCA: CInt = AF_NCA

public val LOCK_SH: CInt = 1

public val LOCK_EX: CInt = 2

public val LOCK_NB: CInt = 4

public val LOCK_UN: CInt = 8

public val PC_LAST: CInt = 101

public val CS_PATH: CInt = 65

public val VSTATUS: Int = 16

public val VERASE2: Int = 17

public val EPOLLIN: CInt = 0x1

public val EPOLLPRI: CInt = 0x2

public val EPOLLOUT: CInt = 0x4

public val EPOLLRDNORM: CInt = 0x40

public val EPOLLRDBAND: CInt = 0x80

public val EPOLLWRNORM: CInt = 0x100

public val EPOLLWRBAND: CInt = 0x200

public val EPOLLMSG: CInt = 0x400

public val EPOLLERR: CInt = 0x8

public val EPOLLHUP: CInt = 0x10

public val EPOLLET: CInt = 0x80000000.toInt()

public val EPOLLRDHUP: CInt = 0x2000

public val EPOLLONESHOT: CInt = 0x40000000

public val EPOLLWAKEUP: CInt = 0x20000000

public val EPOLLEXCLUSIVE: CInt = 0x10000000

public val EPOLL_CLOEXEC: CInt = 0x80000

public val EPOLL_CTL_ADD: CInt = 1

public val EPOLL_CTL_MOD: CInt = 3

public val EPOLL_CTL_DEL: CInt = 2

public val PRIV_USER: CUint = PRIV_DEBUG or NET_MAC_AWARE or NET_MAC_AWARE_INHERIT or PRIV_XPOLICY or PRIV_AWARE_RESET or PRIV_PFEXEC

public val LGRP_RSRC_COUNT: LgrpRsrcT = 2

public val LGRP_RSRC_CPU: LgrpRsrcT = 0

public val LGRP_RSRC_MEM: LgrpRsrcT = 1

public val P_DISABLED: CInt = 0x008

public val AT_SUN_HWCAP2: CUint = 2023u

public val AT_SUN_FPTYPE: CUint = 2027u

public val B1000000: SpeedT = 24u

public val B1152000: SpeedT = 25u

public val B1500000: SpeedT = 26u

public val B2000000: SpeedT = 27u

public val B2500000: SpeedT = 28u

public val B3000000: SpeedT = 29u

public val B3500000: SpeedT = 30u

public val B4000000: SpeedT = 31u

// sys/systeminfo.h
public val SI_ADDRESS_WIDTH: CInt = 520

// sys/timerfd.h
public val TFD_CLOEXEC: Int = 524288

public val TFD_NONBLOCK: Int = 2048

public val TFD_TIMER_ABSTIME: Int = 1 shl 0

public val TFD_TIMER_CANCEL_ON_SET: Int = 1 shl 1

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
