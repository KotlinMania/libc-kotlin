@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.dragonfly

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Rusage
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.bsd.FsidT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IpcPerm
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.ModeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.Rtprio
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.SigsetT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.SockaddrStorage
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke(uc: MutPtr, arg: MutPtr)
}

public open class Kevent internal constructor(
    public var ident: UintptrT,
    public var filter: CShort,
    public var flags: CUshort,
    public var fflags: CUint,
    public var data: IntptrT,
    udataCtorArg: MutPtr,
) {
    public var udata: MutPtr = udataCtorArg
        internal set

    public open fun clone(): Kevent = Kevent(ident, filter, flags, fflags, data, udata)

    override fun toString(): String = "Kevent(ident=$ident, filter=$filter, flags=$flags, fflags=$fflags, data=$data, udata=$udata)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent",
                    fields =
                        listOf(
                            FieldSpec("ident", 8L, 8L),
                            FieldSpec("filter", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("fflags", 4L, 4L),
                            FieldSpec("data", 8L, 8L),
                            FieldSpec("udata", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Kevent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ident)
                    (PrimitiveLayouts.I16).writeNative(addr + 8L, value.filter)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.fflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.data)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.udata)
                },
            )

        public fun typeLayout(): StructTypeLayout<Kevent> = TYPE_LAYOUT

        public operator fun invoke(
            ident: UintptrT,
            filter: CShort,
            flags: CUshort,
            fflags: CUint,
            data: IntptrT,
            udata: MutPtr,
        ): Kevent =
            Kevent(
                ident = ident,
                filter = filter,
                flags = flags,
                fflags = fflags,
                data = data,
                udataCtorArg = udata,
            )
    }
}

public open class ExitStatus(
    public var eTermination: UShort,
    public var eExit: UShort,
) {
    public open fun clone(): ExitStatus = ExitStatus(eTermination, eExit)

    override fun toString(): String = "ExitStatus(eTermination=$eTermination, eExit=$eExit)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ExitStatus> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ExitStatus",
                    fields =
                        listOf(
                            FieldSpec("eTermination", 2L, 2L),
                            FieldSpec("eExit", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ExitStatus(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.eTermination)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.eExit)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExitStatus> = TYPE_LAYOUT
    }
}

public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    public var aioOffset: OffT,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioSigevent: Sigevent,
    public var aioLioOpcode: CInt,
    public var aioReqprio: CInt,
    public var aioVal: CInt,
    public var aioErr: CInt,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioOffset, aioBuf, aioNbytes, aioSigevent, aioLioOpcode, aioReqprio, aioVal, aioErr)

    override fun toString(): String = "Aiocb(aioFildes=$aioFildes, aioOffset=$aioOffset, aioBuf=$aioBuf, aioNbytes=$aioNbytes, aioSigevent=$aioSigevent, aioLioOpcode=$aioLioOpcode, aioReqprio=$aioReqprio, aioVal=$aioVal, aioErr=$aioErr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aiocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aiocb",
                    fields =
                        listOf(
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioOffset", 8L, 8L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", 8L, 8L),
                            FieldSpec("aioSigevent", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("aioLioOpcode", 4L, 4L),
                            FieldSpec("aioReqprio", 4L, 4L),
                            FieldSpec("aioVal", 4L, 4L),
                            FieldSpec("aioErr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aiocb(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioVal")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioErr")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.aioOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.aioBuf)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.aioNbytes)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode"), value.aioLioOpcode)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio"), value.aioReqprio)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioVal"), value.aioVal)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioErr"), value.aioErr)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aiocb> = TYPE_LAYOUT

        public operator fun invoke(
            aioFildes: CInt,
            aioOffset: OffT,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioSigevent: Sigevent,
            aioLioOpcode: CInt,
            aioReqprio: CInt,
            aioVal: CInt,
            aioErr: CInt,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioOffset = aioOffset,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioSigevent = aioSigevent,
                aioLioOpcode = aioLioOpcode,
                aioReqprio = aioReqprio,
                aioVal = aioVal,
                aioErr = aioErr,
            )
    }
}

public open class Uuid(
    public var timeLow: UInt,
    public var timeMid: UShort,
    public var timeHiAndVersion: UShort,
    public var clockSeqHiAndReserved: UByte,
    public var clockSeqLow: UByte,
    public var node: UByteArray,
) {
    public open fun clone(): Uuid = Uuid(timeLow, timeMid, timeHiAndVersion, clockSeqHiAndReserved, clockSeqLow, node)

    override fun toString(): String = "Uuid(timeLow=$timeLow, timeMid=$timeMid, timeHiAndVersion=$timeHiAndVersion, clockSeqHiAndReserved=$clockSeqHiAndReserved, clockSeqLow=$clockSeqLow, node=$node)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Uuid> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Uuid",
                    fields =
                        listOf(
                            FieldSpec("timeLow", 4L, 4L),
                            FieldSpec("timeMid", 2L, 2L),
                            FieldSpec("timeHiAndVersion", 2L, 2L),
                            FieldSpec("clockSeqHiAndReserved", 1L, 1L),
                            FieldSpec("clockSeqLow", 1L, 1L),
                            FieldSpec("node", 6L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Uuid(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + 9L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.timeLow)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.timeMid)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.timeHiAndVersion)
                    (PrimitiveLayouts.U8).writeNative(addr + 8L, value.clockSeqHiAndReserved)
                    (PrimitiveLayouts.U8).writeNative(addr + 9L, value.clockSeqLow)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 10L, value.node)
                },
            )

        public fun typeLayout(): StructTypeLayout<Uuid> = TYPE_LAYOUT
    }
}

public open class MqAttr(
    public var mqFlags: CLong,
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqCurmsgs: CLong,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs)

    override fun toString(): String = "MqAttr(mqFlags=$mqFlags, mqMaxmsg=$mqMaxmsg, mqMsgsize=$mqMsgsize, mqCurmsgs=$mqCurmsgs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqFlags", 8L, 8L),
                            FieldSpec("mqMaxmsg", 8L, 8L),
                            FieldSpec("mqMsgsize", 8L, 8L),
                            FieldSpec("mqCurmsgs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mqFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mqMaxmsg)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mqMsgsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mqCurmsgs)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class Statvfs(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFavail: FsfilcntT,
    public var fFsid: CUlong,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fOwner: UidT,
    public var fType: CUint,
    public var fSyncreads: ULong,
    public var fSyncwrites: ULong,
    public var fAsyncreads: ULong,
    public var fAsyncwrites: ULong,
    public var fFsidUuid: UuidT,
    public var fUidUuid: UuidT,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fOwner, fType, fSyncreads, fSyncwrites, fAsyncreads, fAsyncwrites, fFsidUuid, fUidUuid)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax, fOwner=$fOwner, fType=$fType, fSyncreads=$fSyncreads, fSyncwrites=$fSyncwrites, fAsyncreads=$fAsyncreads, fAsyncwrites=$fAsyncwrites, fFsidUuid=$fFsidUuid, fUidUuid=$fUidUuid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", 8L, 8L),
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fOwner", 4L, 4L),
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fSyncreads", 8L, 8L),
                            FieldSpec("fSyncwrites", 8L, 8L),
                            FieldSpec("fAsyncreads", 8L, 8L),
                            FieldSpec("fAsyncwrites", 8L, 8L),
                            FieldSpec("fFsidUuid", 16L, 4L),
                            FieldSpec("fUidUuid", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (Uuid.typeLayout()).readNative(addr + 128L),
                        (Uuid.typeLayout()).readNative(addr + 144L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fFavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fNamemax)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.fOwner)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.fSyncreads)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.fSyncwrites)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.fAsyncreads)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.fAsyncwrites)
                    (Uuid.typeLayout()).writeNative(addr + 128L, value.fFsidUuid)
                    (Uuid.typeLayout()).writeNative(addr + 144L, value.fUidUuid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stIno: InoT,
    public var stNlink: NlinkT,
    public var stDev: DevT,
    public var stMode: ModeT,
    public var stPadding1: UShort,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stSize: OffT,
    public var stBlocks: Long,
    public var oldStBlksize: UInt,
    public var stFlags: UInt,
    public var stGen: UInt,
    public var stLspare: Int,
    public var stBlksize: Long,
    public var stQspare2: Long,
) {
    public open fun clone(): Stat = Stat(stIno, stNlink, stDev, stMode, stPadding1, stUid, stGid, stRdev, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stSize, stBlocks, oldStBlksize, stFlags, stGen, stLspare, stBlksize, stQspare2)

    override fun toString(): String = "Stat(stIno=$stIno, stNlink=$stNlink, stDev=$stDev, stMode=$stMode, stPadding1=$stPadding1, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, stSize=$stSize, stBlocks=$stBlocks, oldStBlksize=$oldStBlksize, stFlags=$stFlags, stGen=$stGen, stLspare=$stLspare, stBlksize=$stBlksize, stQspare2=$stQspare2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stMode", 2L, 2L),
                            FieldSpec("stPadding1", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("oldStBlksize", 4L, 4L),
                            FieldSpec("stFlags", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stLspare", 4L, 4L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stQspare2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 108L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.stDev)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.stMode)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.stPadding1)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stCtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stBlocks)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.oldStBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.stFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.stGen)
                    (PrimitiveLayouts.I32).writeNative(addr + 108L, value.stLspare)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.stQspare2)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class IfData(
    public var ifiType: CUchar,
    public var ifiPhysical: CUchar,
    public var ifiAddrlen: CUchar,
    public var ifiHdrlen: CUchar,
    public var ifiRecvquota: CUchar,
    public var ifiXmitquota: CUchar,
    public var ifiMtu: CUlong,
    public var ifiMetric: CUlong,
    public var ifiLinkState: CUlong,
    public var ifiBaudrate: ULong,
    public var ifiIpackets: CUlong,
    public var ifiIerrors: CUlong,
    public var ifiOpackets: CUlong,
    public var ifiOerrors: CUlong,
    public var ifiCollisions: CUlong,
    public var ifiIbytes: CUlong,
    public var ifiObytes: CUlong,
    public var ifiImcasts: CUlong,
    public var ifiOmcasts: CUlong,
    public var ifiIqdrops: CUlong,
    public var ifiNoproto: CUlong,
    public var ifiHwassist: CUlong,
    public var ifiOqdrops: CUlong,
    public var ifiLastchange: Timeval,
) {
    public open fun clone(): IfData = IfData(ifiType, ifiPhysical, ifiAddrlen, ifiHdrlen, ifiRecvquota, ifiXmitquota, ifiMtu, ifiMetric, ifiLinkState, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiNoproto, ifiHwassist, ifiOqdrops, ifiLastchange)

    override fun toString(): String = "IfData(ifiType=$ifiType, ifiPhysical=$ifiPhysical, ifiAddrlen=$ifiAddrlen, ifiHdrlen=$ifiHdrlen, ifiRecvquota=$ifiRecvquota, ifiXmitquota=$ifiXmitquota, ifiMtu=$ifiMtu, ifiMetric=$ifiMetric, ifiLinkState=$ifiLinkState, ifiBaudrate=$ifiBaudrate, ifiIpackets=$ifiIpackets, ifiIerrors=$ifiIerrors, ifiOpackets=$ifiOpackets, ifiOerrors=$ifiOerrors, ifiCollisions=$ifiCollisions, ifiIbytes=$ifiIbytes, ifiObytes=$ifiObytes, ifiImcasts=$ifiImcasts, ifiOmcasts=$ifiOmcasts, ifiIqdrops=$ifiIqdrops, ifiNoproto=$ifiNoproto, ifiHwassist=$ifiHwassist, ifiOqdrops=$ifiOqdrops, ifiLastchange=$ifiLastchange)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfData",
                    fields =
                        listOf(
                            FieldSpec("ifiType", 1L, 1L),
                            FieldSpec("ifiPhysical", 1L, 1L),
                            FieldSpec("ifiAddrlen", 1L, 1L),
                            FieldSpec("ifiHdrlen", 1L, 1L),
                            FieldSpec("ifiRecvquota", 1L, 1L),
                            FieldSpec("ifiXmitquota", 1L, 1L),
                            FieldSpec("ifiMtu", 8L, 8L),
                            FieldSpec("ifiMetric", 8L, 8L),
                            FieldSpec("ifiLinkState", 8L, 8L),
                            FieldSpec("ifiBaudrate", 8L, 8L),
                            FieldSpec("ifiIpackets", 8L, 8L),
                            FieldSpec("ifiIerrors", 8L, 8L),
                            FieldSpec("ifiOpackets", 8L, 8L),
                            FieldSpec("ifiOerrors", 8L, 8L),
                            FieldSpec("ifiCollisions", 8L, 8L),
                            FieldSpec("ifiIbytes", 8L, 8L),
                            FieldSpec("ifiObytes", 8L, 8L),
                            FieldSpec("ifiImcasts", 8L, 8L),
                            FieldSpec("ifiOmcasts", 8L, 8L),
                            FieldSpec("ifiIqdrops", 8L, 8L),
                            FieldSpec("ifiNoproto", 8L, 8L),
                            FieldSpec("ifiHwassist", 8L, 8L),
                            FieldSpec("ifiOqdrops", 8L, 8L),
                            FieldSpec("ifiLastchange", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfData(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ifiType)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ifiPhysical)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.ifiAddrlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.ifiHdrlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.ifiRecvquota)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.ifiXmitquota)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ifiMtu)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ifiMetric)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ifiLinkState)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ifiBaudrate)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ifiIpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ifiIerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ifiOpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ifiOerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ifiCollisions)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.ifiIbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ifiObytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.ifiImcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.ifiOmcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.ifiIqdrops)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.ifiNoproto)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.ifiHwassist)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.ifiOqdrops)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange"), value.ifiLastchange)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfData> = TYPE_LAYOUT
    }
}

public open class IfMsghdr(
    public var ifmMsglen: CUshort,
    public var ifmVersion: CUchar,
    public var ifmType: CUchar,
    public var ifmAddrs: CInt,
    public var ifmFlags: CInt,
    public var ifmIndex: CUshort,
    public var ifmData: IfData,
) {
    public open fun clone(): IfMsghdr = IfMsghdr(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmData)

    override fun toString(): String = "IfMsghdr(ifmMsglen=$ifmMsglen, ifmVersion=$ifmVersion, ifmType=$ifmType, ifmAddrs=$ifmAddrs, ifmFlags=$ifmFlags, ifmIndex=$ifmIndex, ifmData=$ifmData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfMsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifmMsglen", 2L, 2L),
                            FieldSpec("ifmVersion", 1L, 1L),
                            FieldSpec("ifmType", 1L, 1L),
                            FieldSpec("ifmAddrs", 4L, 4L),
                            FieldSpec("ifmFlags", 4L, 4L),
                            FieldSpec("ifmIndex", 2L, 2L),
                            FieldSpec("ifmData", IfData.typeLayout().sizeBytes, IfData.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfMsghdr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (IfData.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ifmMsglen)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.ifmVersion)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.ifmType)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ifmAddrs)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ifmFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.ifmIndex)
                    (IfData.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData"), value.ifmData)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfMsghdr> = TYPE_LAYOUT
    }
}

public open class SockaddrDl(
    public var sdlLen: CUchar,
    public var sdlFamily: CUchar,
    public var sdlIndex: CUshort,
    public var sdlType: CUchar,
    public var sdlNlen: CUchar,
    public var sdlAlen: CUchar,
    public var sdlSlen: CUchar,
    public var sdlData: UByteArray,
    public var sdlRcf: CUshort,
    public var sdlRoute: UShortArray,
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlLen, sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData, sdlRcf, sdlRoute)

    override fun toString(): String = "SockaddrDl(sdlLen=$sdlLen, sdlFamily=$sdlFamily, sdlIndex=$sdlIndex, sdlType=$sdlType, sdlNlen=$sdlNlen, sdlAlen=$sdlAlen, sdlSlen=$sdlSlen, sdlData=$sdlData, sdlRcf=$sdlRcf, sdlRoute=$sdlRoute)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrDl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrDl",
                    fields =
                        listOf(
                            FieldSpec("sdlLen", 1L, 1L),
                            FieldSpec("sdlFamily", 1L, 1L),
                            FieldSpec("sdlIndex", 2L, 2L),
                            FieldSpec("sdlType", 1L, 1L),
                            FieldSpec("sdlNlen", 1L, 1L),
                            FieldSpec("sdlAlen", 1L, 1L),
                            FieldSpec("sdlSlen", 1L, 1L),
                            FieldSpec("sdlData", 12L, 1L),
                            FieldSpec("sdlRcf", 2L, 2L),
                            FieldSpec("sdlRoute", 32L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrDl(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveArrayLayouts.uByteArray(12)).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uShortArray(16)).readNative(addr + 22L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sdlLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sdlFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sdlIndex)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.sdlType)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.sdlNlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.sdlAlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.sdlSlen)
                    (PrimitiveArrayLayouts.uByteArray(12)).writeNative(addr + 8L, value.sdlData)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.sdlRcf)
                    (PrimitiveArrayLayouts.uShortArray(16)).writeNative(addr + 22L, value.sdlRoute)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrDl> = TYPE_LAYOUT
    }
}

public open class Xucred internal constructor(
    public var crVersion: CUint,
    public var crUid: UidT,
    public var crNgroups: CShort,
    public var crGroups: UIntArray,
    crUnused1CtorArg: MutPtr,
) {
    public var crUnused1: MutPtr = crUnused1CtorArg
        internal set

    public open fun clone(): Xucred = Xucred(crVersion, crUid, crNgroups, crGroups, crUnused1)

    override fun toString(): String = "Xucred(crVersion=$crVersion, crUid=$crUid, crNgroups=$crNgroups, crGroups=$crGroups, crUnused1=$crUnused1)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Xucred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Xucred",
                    fields =
                        listOf(
                            FieldSpec("crVersion", 4L, 4L),
                            FieldSpec("crUid", 4L, 4L),
                            FieldSpec("crNgroups", 2L, 2L),
                            FieldSpec("crGroups", 64L, 4L),
                            FieldSpec("crUnused1", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Xucred(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uIntArray(16)).readNative(addr + 12L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 80L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.crVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.crUid)
                    (PrimitiveLayouts.I16).writeNative(addr + 8L, value.crNgroups)
                    (PrimitiveArrayLayouts.uIntArray(16)).writeNative(addr + 12L, value.crGroups)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 80L, value.crUnused1)
                },
            )

        public fun typeLayout(): StructTypeLayout<Xucred> = TYPE_LAYOUT

        public operator fun invoke(
            crVersion: CUint,
            crUid: UidT,
            crNgroups: CShort,
            crGroups: UIntArray,
            crUnused1: MutPtr,
        ): Xucred =
            Xucred(
                crVersion = crVersion,
                crUid = crUid,
                crNgroups = crNgroups,
                crGroups = crGroups,
                crUnused1CtorArg = crUnused1,
            )
    }
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssSize: SizeT,
    public var ssFlags: CInt,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssSize, ssFlags)

    override fun toString(): String = "StackT(ssSp=$ssSp, ssSize=$ssSize, ssFlags=$ssFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ssSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.ssFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssSize: SizeT,
            ssFlags: CInt,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssSize = ssSize,
                ssFlags = ssFlags,
            )
    }
}

public open class CpumaskT(
    public var ary: ULongArray,
) {
    public open fun clone(): CpumaskT = CpumaskT(ary)

    override fun toString(): String = "CpumaskT(ary=$ary)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpumaskT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpumaskT",
                    fields =
                        listOf(
                            FieldSpec("ary", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpumaskT(
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr, value.ary)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpumaskT> = TYPE_LAYOUT
    }
}

public open class ShmidDs internal constructor(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: ShmattT,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    shmInternalCtorArg: MutPtr,
) {
    public var shmInternal: MutPtr = shmInternalCtorArg
        internal set

    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmLpid, shmCpid, shmNattch, shmAtime, shmDtime, shmCtime, shmInternal)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmLpid=$shmLpid, shmCpid=$shmCpid, shmNattch=$shmNattch, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmInternal=$shmInternal)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 4L, 4L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmInternal", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal"), value.shmInternal)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT

        public operator fun invoke(
            shmPerm: IpcPerm,
            shmSegsz: SizeT,
            shmLpid: PidT,
            shmCpid: PidT,
            shmNattch: ShmattT,
            shmAtime: TimeT,
            shmDtime: TimeT,
            shmCtime: TimeT,
            shmInternal: MutPtr,
        ): ShmidDs =
            ShmidDs(
                shmPerm = shmPerm,
                shmSegsz = shmSegsz,
                shmLpid = shmLpid,
                shmCpid = shmCpid,
                shmNattch = shmNattch,
                shmAtime = shmAtime,
                shmDtime = shmDtime,
                shmCtime = shmCtime,
                shmInternalCtorArg = shmInternal,
            )
    }
}

public open class KinfoFile internal constructor(
    public var fSize: SizeT,
    public var fPid: PidT,
    public var fUid: UidT,
    public var fFd: CInt,
    fFileCtorArg: MutPtr,
    public var fType: CShort,
    public var fCount: CInt,
    public var fMsgcount: CInt,
    public var fOffset: OffT,
    fDataCtorArg: MutPtr,
    public var fFlag: CUint,
) {
    public var fFile: MutPtr = fFileCtorArg
        internal set

    public var fData: MutPtr = fDataCtorArg
        internal set

    public open fun clone(): KinfoFile = KinfoFile(fSize, fPid, fUid, fFd, fFile, fType, fCount, fMsgcount, fOffset, fData, fFlag)

    override fun toString(): String = "KinfoFile(fSize=$fSize, fPid=$fPid, fUid=$fUid, fFd=$fFd, fFile=$fFile, fType=$fType, fCount=$fCount, fMsgcount=$fMsgcount, fOffset=$fOffset, fData=$fData, fFlag=$fFlag)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoFile> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoFile",
                    fields =
                        listOf(
                            FieldSpec("fSize", 8L, 8L),
                            FieldSpec("fPid", 4L, 4L),
                            FieldSpec("fUid", 4L, 4L),
                            FieldSpec("fFd", 4L, 4L),
                            FieldSpec("fFile", 8L, 8L),
                            FieldSpec("fType", 2L, 2L),
                            FieldSpec("fCount", 4L, 4L),
                            FieldSpec("fMsgcount", 4L, 4L),
                            FieldSpec("fOffset", 8L, 8L),
                            FieldSpec("fData", 8L, 8L),
                            FieldSpec("fFlag", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoFile(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.I16).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.fPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.fUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.fFd)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.fFile)
                    (PrimitiveLayouts.I16).writeNative(addr + 32L, value.fType)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.fCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.fMsgcount)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.fOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.fData)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.fFlag)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoFile> = TYPE_LAYOUT

        public operator fun invoke(
            fSize: SizeT,
            fPid: PidT,
            fUid: UidT,
            fFd: CInt,
            fFile: MutPtr,
            fType: CShort,
            fCount: CInt,
            fMsgcount: CInt,
            fOffset: OffT,
            fData: MutPtr,
            fFlag: CUint,
        ): KinfoFile =
            KinfoFile(
                fSize = fSize,
                fPid = fPid,
                fUid = fUid,
                fFd = fFd,
                fFileCtorArg = fFile,
                fType = fType,
                fCount = fCount,
                fMsgcount = fMsgcount,
                fOffset = fOffset,
                fDataCtorArg = fData,
                fFlag = fFlag,
            )
    }
}

public open class KinfoCputime(
    public var cpUser: ULong,
    public var cpNice: ULong,
    public var cpSys: ULong,
    public var cpIntr: ULong,
    public var cpIdel: ULong,
    public var cpUnused01: ULong,
    public var cpUnused02: ULong,
    public var cpSamplePc: ULong,
    public var cpSampleSp: ULong,
    public var cpMsg: UByteArray,
) {
    public open fun clone(): KinfoCputime = KinfoCputime(cpUser, cpNice, cpSys, cpIntr, cpIdel, cpUnused01, cpUnused02, cpSamplePc, cpSampleSp, cpMsg)

    override fun toString(): String = "KinfoCputime(cpUser=$cpUser, cpNice=$cpNice, cpSys=$cpSys, cpIntr=$cpIntr, cpIdel=$cpIdel, cpUnused01=$cpUnused01, cpUnused02=$cpUnused02, cpSamplePc=$cpSamplePc, cpSampleSp=$cpSampleSp, cpMsg=$cpMsg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoCputime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoCputime",
                    fields =
                        listOf(
                            FieldSpec("cpUser", 8L, 8L),
                            FieldSpec("cpNice", 8L, 8L),
                            FieldSpec("cpSys", 8L, 8L),
                            FieldSpec("cpIntr", 8L, 8L),
                            FieldSpec("cpIdel", 8L, 8L),
                            FieldSpec("cpUnused01", 8L, 8L),
                            FieldSpec("cpUnused02", 8L, 8L),
                            FieldSpec("cpSamplePc", 8L, 8L),
                            FieldSpec("cpSampleSp", 8L, 8L),
                            FieldSpec("cpMsg", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoCputime(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 72L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.cpUser)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.cpNice)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.cpSys)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.cpIntr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.cpIdel)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.cpUnused01)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.cpUnused02)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.cpSamplePc)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.cpSampleSp)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 72L, value.cpMsg)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoCputime> = TYPE_LAYOUT
    }
}

public open class KinfoLwp(
    public var klPid: PidT,
    public var klTid: LwpidT,
    public var klFlags: CInt,
    public var klStat: Lwpstat,
    public var klLock: CInt,
    public var klTdflags: CInt,
    public var klMpcount: CInt,
    public var klPrio: CInt,
    public var klTdprio: CInt,
    public var klRtprio: Rtprio,
    public var klUticks: ULong,
    public var klSticks: ULong,
    public var klIticks: ULong,
    public var klCpticks: ULong,
    public var klPctcpu: CUint,
    public var klSlptime: CUint,
    public var klOrigcpu: CInt,
    public var klEstcpu: CInt,
    public var klCpuid: CInt,
    public var klRu: Rusage,
    public var klSiglist: SigsetT,
    public var klSigmask: SigsetT,
    public var klWchan: UintptrT,
    public var klWmesg: UByteArray,
    public var klComm: UByteArray,
) {
    public open fun clone(): KinfoLwp = KinfoLwp(klPid, klTid, klFlags, klStat, klLock, klTdflags, klMpcount, klPrio, klTdprio, klRtprio, klUticks, klSticks, klIticks, klCpticks, klPctcpu, klSlptime, klOrigcpu, klEstcpu, klCpuid, klRu, klSiglist, klSigmask, klWchan, klWmesg, klComm)

    override fun toString(): String = "KinfoLwp(klPid=$klPid, klTid=$klTid, klFlags=$klFlags, klStat=$klStat, klLock=$klLock, klTdflags=$klTdflags, klMpcount=$klMpcount, klPrio=$klPrio, klTdprio=$klTdprio, klRtprio=$klRtprio, klUticks=$klUticks, klSticks=$klSticks, klIticks=$klIticks, klCpticks=$klCpticks, klPctcpu=$klPctcpu, klSlptime=$klSlptime, klOrigcpu=$klOrigcpu, klEstcpu=$klEstcpu, klCpuid=$klCpuid, klRu=$klRu, klSiglist=$klSiglist, klSigmask=$klSigmask, klWchan=$klWchan, klWmesg=$klWmesg, klComm=$klComm)"

    public companion object
}

public open class KinfoProc(
    public var kpPaddr: UintptrT,
    public var kpFlags: CInt,
    public var kpStat: Procstat,
    public var kpLock: CInt,
    public var kpAcflag: CInt,
    public var kpTraceflag: CInt,
    public var kpFd: UintptrT,
    public var kpSiglist: SigsetT,
    public var kpSigignore: SigsetT,
    public var kpSigcatch: SigsetT,
    public var kpSigflag: CInt,
    public var kpStart: Timeval,
    public var kpComm: UByteArray,
    public var kpUid: UidT,
    public var kpNgroups: CShort,
    public var kpGroups: UIntArray,
    public var kpRuid: UidT,
    public var kpSvuid: UidT,
    public var kpRgid: GidT,
    public var kpSvgid: GidT,
    public var kpPid: PidT,
    public var kpPpid: PidT,
    public var kpPgid: PidT,
    public var kpJobc: CInt,
    public var kpSid: PidT,
    public var kpLogin: UByteArray,
    // MAXNAMELEN rounded up to the nearest sizeof(long)
    public var kpTdev: DevT,
    public var kpTpgid: PidT,
    public var kpTsid: PidT,
    public var kpExitstat: CUshort,
    public var kpNthreads: CInt,
    public var kpNice: CInt,
    public var kpSwtime: CUint,
    public var kpVmMapSize: SizeT,
    public var kpVmRssize: SegszT,
    public var kpVmSwrss: SegszT,
    public var kpVmTsize: SegszT,
    public var kpVmDsize: SegszT,
    public var kpVmSsize: SegszT,
    public var kpVmPrssize: CUint,
    public var kpJailid: CInt,
    public var kpRu: Rusage,
    public var kpCru: Rusage,
    public var kpAuxflags: CInt,
    public var kpLwp: KinfoLwp,
    public var kpKtaddr: UintptrT,
    public var kpSpare: IntArray,
) {
    public open fun clone(): KinfoProc = KinfoProc(kpPaddr, kpFlags, kpStat, kpLock, kpAcflag, kpTraceflag, kpFd, kpSiglist, kpSigignore, kpSigcatch, kpSigflag, kpStart, kpComm, kpUid, kpNgroups, kpGroups, kpRuid, kpSvuid, kpRgid, kpSvgid, kpPid, kpPpid, kpPgid, kpJobc, kpSid, kpLogin, kpTdev, kpTpgid, kpTsid, kpExitstat, kpNthreads, kpNice, kpSwtime, kpVmMapSize, kpVmRssize, kpVmSwrss, kpVmTsize, kpVmDsize, kpVmSsize, kpVmPrssize, kpJailid, kpRu, kpCru, kpAuxflags, kpLwp, kpKtaddr, kpSpare)

    override fun toString(): String = "KinfoProc(kpPaddr=$kpPaddr, kpFlags=$kpFlags, kpStat=$kpStat, kpLock=$kpLock, kpAcflag=$kpAcflag, kpTraceflag=$kpTraceflag, kpFd=$kpFd, kpSiglist=$kpSiglist, kpSigignore=$kpSigignore, kpSigcatch=$kpSigcatch, kpSigflag=$kpSigflag, kpStart=$kpStart, kpComm=$kpComm, kpUid=$kpUid, kpNgroups=$kpNgroups, kpGroups=$kpGroups, kpRuid=$kpRuid, kpSvuid=$kpSvuid, kpRgid=$kpRgid, kpSvgid=$kpSvgid, kpPid=$kpPid, kpPpid=$kpPpid, kpPgid=$kpPgid, kpJobc=$kpJobc, kpSid=$kpSid, kpLogin=$kpLogin, kpTdev=$kpTdev, kpTpgid=$kpTpgid, kpTsid=$kpTsid, kpExitstat=$kpExitstat, kpNthreads=$kpNthreads, kpNice=$kpNice, kpSwtime=$kpSwtime, kpVmMapSize=$kpVmMapSize, kpVmRssize=$kpVmRssize, kpVmSwrss=$kpVmSwrss, kpVmTsize=$kpVmTsize, kpVmDsize=$kpVmDsize, kpVmSsize=$kpVmSsize, kpVmPrssize=$kpVmPrssize, kpJailid=$kpJailid, kpRu=$kpRu, kpCru=$kpCru, kpAuxflags=$kpAuxflags, kpLwp=$kpLwp, kpKtaddr=$kpKtaddr, kpSpare=$kpSpare)"

    public companion object
}

public open class CAnonymousVmMap(
    public var priv: ULongArray,
) {
    public open fun clone(): CAnonymousVmMap = CAnonymousVmMap(priv)

    override fun toString(): String = "CAnonymousVmMap(priv=$priv)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousVmMap> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousVmMap",
                    fields =
                        listOf(
                            FieldSpec("priv", 288L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousVmMap(
                        (PrimitiveArrayLayouts.uLongArray(36)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(36)).writeNative(addr, value.priv)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousVmMap> = TYPE_LAYOUT
    }
}

public open class VmMapEntry(
    public var priv: ULongArray,
    public var eflags: VmEflagsT,
    public var maptype: VmMaptypeT,
    public var protection: VmProtT,
    public var maxProtection: VmProtT,
    public var inheritance: VmInheritT,
    public var wiredCount: CInt,
    public var id: VmSubsysT,
) {
    public open fun clone(): VmMapEntry = VmMapEntry(priv, eflags, maptype, protection, maxProtection, inheritance, wiredCount, id)

    override fun toString(): String = "VmMapEntry(priv=$priv, eflags=$eflags, maptype=$maptype, protection=$protection, maxProtection=$maxProtection, inheritance=$inheritance, wiredCount=$wiredCount, id=$id)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VmMapEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VmMapEntry",
                    fields =
                        listOf(
                            FieldSpec("priv", 120L, 8L),
                            FieldSpec("eflags", 4L, 4L),
                            FieldSpec("maptype", 1L, 1L),
                            FieldSpec("protection", 1L, 1L),
                            FieldSpec("maxProtection", 1L, 1L),
                            FieldSpec("inheritance", 1L, 1L),
                            FieldSpec("wiredCount", 4L, 4L),
                            FieldSpec("id", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VmMapEntry(
                        (PrimitiveArrayLayouts.uLongArray(15)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (PrimitiveLayouts.U8).readNative(addr + 124L),
                        (PrimitiveLayouts.U8).readNative(addr + 125L),
                        (PrimitiveLayouts.U8).readNative(addr + 126L),
                        (PrimitiveLayouts.I8).readNative(addr + 127L),
                        (PrimitiveLayouts.I32).readNative(addr + 128L),
                        (PrimitiveLayouts.I32).readNative(addr + 132L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(15)).writeNative(addr, value.priv)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.eflags)
                    (PrimitiveLayouts.U8).writeNative(addr + 124L, value.maptype)
                    (PrimitiveLayouts.U8).writeNative(addr + 125L, value.protection)
                    (PrimitiveLayouts.U8).writeNative(addr + 126L, value.maxProtection)
                    (PrimitiveLayouts.I8).writeNative(addr + 127L, value.inheritance)
                    (PrimitiveLayouts.I32).writeNative(addr + 128L, value.wiredCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 132L, value.id)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmMapEntry> = TYPE_LAYOUT
    }
}

public open class CAnonymousPmap(
    public var priv1: ULongArray,
    public var priv2: ULongArray,
    public var priv3: ULongArray,
    public var priv4: ULongArray,
    public var priv5: ULongArray,
) {
    public open fun clone(): CAnonymousPmap = CAnonymousPmap(priv1, priv2, priv3, priv4, priv5)

    override fun toString(): String = "CAnonymousPmap(priv1=$priv1, priv2=$priv2, priv3=$priv3, priv4=$priv4, priv5=$priv5)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPmap> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPmap",
                    fields =
                        listOf(
                            FieldSpec("priv1", 256L, 8L),
                            FieldSpec("priv2", 256L, 8L),
                            FieldSpec("priv3", 256L, 8L),
                            FieldSpec("priv4", 256L, 8L),
                            FieldSpec("priv5", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPmap(
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr + 256L),
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr + 512L),
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr + 768L),
                        (PrimitiveArrayLayouts.uLongArray(8)).readNative(addr + 1024L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.priv1)
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr + 256L, value.priv2)
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr + 512L, value.priv3)
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr + 768L, value.priv4)
                    (PrimitiveArrayLayouts.uLongArray(8)).writeNative(addr + 1024L, value.priv5)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPmap> = TYPE_LAYOUT
    }
}

public open class Vmspace internal constructor(
    public var vmMap: CAnonymousVmMap,
    public var vmPmap: CAnonymousPmap,
    public var vmFlags: CInt,
    vmShmCtorArg: MutPtr,
    public var vmRssize: SegszT,
    public var vmSwrss: SegszT,
    public var vmTsize: SegszT,
    public var vmDsize: SegszT,
    public var vmSsize: SegszT,
    vmTaddrCtorArg: MutPtr,
    vmDaddrCtorArg: MutPtr,
    vmMaxsaddrCtorArg: MutPtr,
    vmMinsaddrCtorArg: MutPtr,
    public var unused1: CInt,
    public var unused2: CInt,
    public var vmPagesupply: CInt,
    public var vmHoldcnt: CUint,
    public var vmRefcnt: CUint,
) {
    public var vmShm: MutPtr = vmShmCtorArg
        internal set

    public var vmTaddr: MutPtr = vmTaddrCtorArg
        internal set

    public var vmDaddr: MutPtr = vmDaddrCtorArg
        internal set

    public var vmMaxsaddr: MutPtr = vmMaxsaddrCtorArg
        internal set

    public var vmMinsaddr: MutPtr = vmMinsaddrCtorArg
        internal set

    public open fun clone(): Vmspace = Vmspace(vmMap, vmPmap, vmFlags, vmShm, vmRssize, vmSwrss, vmTsize, vmDsize, vmSsize, vmTaddr, vmDaddr, vmMaxsaddr, vmMinsaddr, unused1, unused2, vmPagesupply, vmHoldcnt, vmRefcnt)

    override fun toString(): String = "Vmspace(vmMap=$vmMap, vmPmap=$vmPmap, vmFlags=$vmFlags, vmShm=$vmShm, vmRssize=$vmRssize, vmSwrss=$vmSwrss, vmTsize=$vmTsize, vmDsize=$vmDsize, vmSsize=$vmSsize, vmTaddr=$vmTaddr, vmDaddr=$vmDaddr, vmMaxsaddr=$vmMaxsaddr, vmMinsaddr=$vmMinsaddr, unused1=$unused1, unused2=$unused2, vmPagesupply=$vmPagesupply, vmHoldcnt=$vmHoldcnt, vmRefcnt=$vmRefcnt)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Vmspace> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Vmspace",
                    fields =
                        listOf(
                            FieldSpec("vmMap", 288L, 8L),
                            FieldSpec("vmPmap", 1088L, 8L),
                            FieldSpec("vmFlags", 4L, 4L),
                            FieldSpec("vmShm", 8L, 8L),
                            FieldSpec("vmRssize", 8L, 8L),
                            FieldSpec("vmSwrss", 8L, 8L),
                            FieldSpec("vmTsize", 8L, 8L),
                            FieldSpec("vmDsize", 8L, 8L),
                            FieldSpec("vmSsize", 8L, 8L),
                            FieldSpec("vmTaddr", 8L, 8L),
                            FieldSpec("vmDaddr", 8L, 8L),
                            FieldSpec("vmMaxsaddr", 8L, 8L),
                            FieldSpec("vmMinsaddr", 8L, 8L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("vmPagesupply", 4L, 4L),
                            FieldSpec("vmHoldcnt", 4L, 4L),
                            FieldSpec("vmRefcnt", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Vmspace(
                        (CAnonymousVmMap.typeLayout()).readNative(addr),
                        (CAnonymousPmap.typeLayout()).readNative(addr + 288L),
                        (PrimitiveLayouts.I32).readNative(addr + 1376L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 1384L),
                        (PrimitiveLayouts.U64).readNative(addr + 1392L),
                        (PrimitiveLayouts.U64).readNative(addr + 1400L),
                        (PrimitiveLayouts.U64).readNative(addr + 1408L),
                        (PrimitiveLayouts.U64).readNative(addr + 1416L),
                        (PrimitiveLayouts.U64).readNative(addr + 1424L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 1432L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 1440L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 1448L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 1456L),
                        (PrimitiveLayouts.I32).readNative(addr + 1464L),
                        (PrimitiveLayouts.I32).readNative(addr + 1468L),
                        (PrimitiveLayouts.I32).readNative(addr + 1472L),
                        (PrimitiveLayouts.U32).readNative(addr + 1476L),
                        (PrimitiveLayouts.U32).readNative(addr + 1480L),
                    )
                },
                { addr, value ->
                    (CAnonymousVmMap.typeLayout()).writeNative(addr, value.vmMap)
                    (CAnonymousPmap.typeLayout()).writeNative(addr + 288L, value.vmPmap)
                    (PrimitiveLayouts.I32).writeNative(addr + 1376L, value.vmFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 1384L, value.vmShm)
                    (PrimitiveLayouts.U64).writeNative(addr + 1392L, value.vmRssize)
                    (PrimitiveLayouts.U64).writeNative(addr + 1400L, value.vmSwrss)
                    (PrimitiveLayouts.U64).writeNative(addr + 1408L, value.vmTsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 1416L, value.vmDsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 1424L, value.vmSsize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 1432L, value.vmTaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 1440L, value.vmDaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 1448L, value.vmMaxsaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 1456L, value.vmMinsaddr)
                    (PrimitiveLayouts.I32).writeNative(addr + 1464L, value.unused1)
                    (PrimitiveLayouts.I32).writeNative(addr + 1468L, value.unused2)
                    (PrimitiveLayouts.I32).writeNative(addr + 1472L, value.vmPagesupply)
                    (PrimitiveLayouts.U32).writeNative(addr + 1476L, value.vmHoldcnt)
                    (PrimitiveLayouts.U32).writeNative(addr + 1480L, value.vmRefcnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<Vmspace> = TYPE_LAYOUT

        public operator fun invoke(
            vmMap: CAnonymousVmMap,
            vmPmap: CAnonymousPmap,
            vmFlags: CInt,
            vmShm: MutPtr,
            vmRssize: SegszT,
            vmSwrss: SegszT,
            vmTsize: SegszT,
            vmDsize: SegszT,
            vmSsize: SegszT,
            vmTaddr: MutPtr,
            vmDaddr: MutPtr,
            vmMaxsaddr: MutPtr,
            vmMinsaddr: MutPtr,
            unused1: CInt,
            unused2: CInt,
            vmPagesupply: CInt,
            vmHoldcnt: CUint,
            vmRefcnt: CUint,
        ): Vmspace =
            Vmspace(
                vmMap = vmMap,
                vmPmap = vmPmap,
                vmFlags = vmFlags,
                vmShmCtorArg = vmShm,
                vmRssize = vmRssize,
                vmSwrss = vmSwrss,
                vmTsize = vmTsize,
                vmDsize = vmDsize,
                vmSsize = vmSsize,
                vmTaddrCtorArg = vmTaddr,
                vmDaddrCtorArg = vmDaddr,
                vmMaxsaddrCtorArg = vmMaxsaddr,
                vmMinsaddrCtorArg = vmMinsaddr,
                unused1 = unused1,
                unused2 = unused2,
                vmPagesupply = vmPagesupply,
                vmHoldcnt = vmHoldcnt,
                vmRefcnt = vmRefcnt,
            )
    }
}

public open class CpuctlMsrArgsT(
    public var msr: CInt,
    public var data: ULong,
) {
    public open fun clone(): CpuctlMsrArgsT = CpuctlMsrArgsT(msr, data)

    override fun toString(): String = "CpuctlMsrArgsT(msr=$msr, data=$data)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuctlMsrArgsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuctlMsrArgsT",
                    fields =
                        listOf(
                            FieldSpec("msr", 4L, 4L),
                            FieldSpec("data", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuctlMsrArgsT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.msr)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuctlMsrArgsT> = TYPE_LAYOUT
    }
}

public open class CpuctlCpuidArgsT(
    public var level: CInt,
    public var data: UIntArray,
) {
    public open fun clone(): CpuctlCpuidArgsT = CpuctlCpuidArgsT(level, data)

    override fun toString(): String = "CpuctlCpuidArgsT(level=$level, data=$data)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuctlCpuidArgsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuctlCpuidArgsT",
                    fields =
                        listOf(
                            FieldSpec("level", 4L, 4L),
                            FieldSpec("data", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuctlCpuidArgsT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.level)
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr + 4L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuctlCpuidArgsT> = TYPE_LAYOUT
    }
}

public open class CpuctlCpuidCountArgsT(
    public var level: CInt,
    public var levelType: CInt,
    public var data: UIntArray,
) {
    public open fun clone(): CpuctlCpuidCountArgsT = CpuctlCpuidCountArgsT(level, levelType, data)

    override fun toString(): String = "CpuctlCpuidCountArgsT(level=$level, levelType=$levelType, data=$data)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuctlCpuidCountArgsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuctlCpuidCountArgsT",
                    fields =
                        listOf(
                            FieldSpec("level", 4L, 4L),
                            FieldSpec("levelType", 4L, 4L),
                            FieldSpec("data", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuctlCpuidCountArgsT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.level)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.levelType)
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr + 8L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuctlCpuidCountArgsT> = TYPE_LAYOUT
    }
}

public open class CpuctlUpdateArgsT internal constructor(
    dataCtorArg: MutPtr,
    public var size: SizeT,
) {
    public var data: MutPtr = dataCtorArg
        internal set

    public open fun clone(): CpuctlUpdateArgsT = CpuctlUpdateArgsT(data, size)

    override fun toString(): String = "CpuctlUpdateArgsT(data=$data, size=$size)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuctlUpdateArgsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuctlUpdateArgsT",
                    fields =
                        listOf(
                            FieldSpec("data", 8L, 8L),
                            FieldSpec("size", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuctlUpdateArgsT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.data)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuctlUpdateArgsT> = TYPE_LAYOUT

        public operator fun invoke(
            data: MutPtr,
            size: SizeT,
        ): CpuctlUpdateArgsT =
            CpuctlUpdateArgsT(
                dataCtorArg = data,
                size = size,
            )
    }
}

public open class Utmpx(
    public var utName: UByteArray,
    public var utId: UByteArray,
    public var utLine: UByteArray,
    public var utHost: UByteArray,
    public var utUnused: UByteArray,
    public var utSession: UShort,
    public var utType: UShort,
    public var utPid: PidT,
    public var utExit: ExitStatus,
    public var utSs: SockaddrStorage,
    public var utTv: Timeval,
    public var utUnused2: UByteArray,
) {
    public open fun clone(): Utmpx = Utmpx(utName, utId, utLine, utHost, utUnused, utSession, utType, utPid, utExit, utSs, utTv, utUnused2)

    override fun toString(): String = "Utmpx(utName=$utName, utId=$utId, utLine=$utLine, utHost=$utHost, utUnused=$utUnused, utSession=$utSession, utType=$utType, utPid=$utPid, utExit=$utExit, utSs=$utSs, utTv=$utTv, utUnused2=$utUnused2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utName", 32L, 1L),
                            FieldSpec("utId", 4L, 1L),
                            FieldSpec("utLine", 32L, 1L),
                            FieldSpec("utHost", 256L, 1L),
                            FieldSpec("utUnused", 16L, 1L),
                            FieldSpec("utSession", 2L, 2L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utExit", 4L, 2L),
                            FieldSpec("utSs", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utUnused2", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 36L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 68L),
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr + 324L),
                        (PrimitiveLayouts.U16).readNative(addr + 340L),
                        (PrimitiveLayouts.U16).readNative(addr + 342L),
                        (PrimitiveLayouts.I32).readNative(addr + 344L),
                        (ExitStatus.typeLayout()).readNative(addr + 348L),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSs")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUnused2")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr, value.utName)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + 32L, value.utId)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 36L, value.utLine)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 68L, value.utHost)
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr + 324L, value.utUnused)
                    (PrimitiveLayouts.U16).writeNative(addr + 340L, value.utSession)
                    (PrimitiveLayouts.U16).writeNative(addr + 342L, value.utType)
                    (PrimitiveLayouts.I32).writeNative(addr + 344L, value.utPid)
                    (ExitStatus.typeLayout()).writeNative(addr + 348L, value.utExit)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSs"), value.utSs)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUnused2"), value.utUnused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class Lastlogx(
    public var llTv: Timeval,
    public var llLine: UByteArray,
    public var llHost: UByteArray,
    public var llSs: SockaddrStorage,
) {
    public open fun clone(): Lastlogx = Lastlogx(llTv, llLine, llHost, llSs)

    override fun toString(): String = "Lastlogx(llTv=$llTv, llLine=$llLine, llHost=$llHost, llSs=$llSs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlogx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlogx",
                    fields =
                        listOf(
                            FieldSpec("llTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("llLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("llHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("llSs", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlogx(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine")),
                        (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llSs")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv"), value.llTv)
                    (PrimitiveArrayLayouts.uByteArray(UTX_LINESIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine"), value.llLine)
                    (PrimitiveArrayLayouts.uByteArray(UTX_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llSs"), value.llSs)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lastlogx> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dFileno: InoT,
    public var dNamlen: UShort,
    public var dType: UByte,
    public var unused1: UByte,
    public var unused2: UInt,
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dFileno, dNamlen, dType, unused1, unused2, dName)

    override fun toString(): String = "Dirent(dFileno=$dFileno, dNamlen=$dNamlen, dType=$dType, unused1=$unused1, unused2=$unused2, dName=$dName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dFileno", 8L, 8L),
                            FieldSpec("dNamlen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("unused1", 1L, 1L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + 10L),
                        (PrimitiveLayouts.U8).readNative(addr + 11L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dFileno)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.dNamlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 10L, value.dType)
                    (PrimitiveLayouts.U8).writeNative(addr + 11L, value.unused1)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.unused2)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 16L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var spare2: CLong,
    public var fBsize: CLong,
    public var fIosize: CLong,
    public var fBlocks: CLong,
    public var fBfree: CLong,
    public var fBavail: CLong,
    public var fFiles: CLong,
    public var fFfree: CLong,
    public var fFsid: FsidT,
    public var fOwner: UidT,
    public var fType: CInt,
    public var fFlags: CInt,
    public var fSyncwrites: CLong,
    public var fAsyncwrites: CLong,
    public var fFstypename: UByteArray,
    public var fMntonname: UByteArray,
    public var fSyncreads: CLong,
    public var fAsyncreads: CLong,
    public var spares1: CShort,
    public var fMntfromname: UByteArray,
    public var spares2: CShort,
    public var spare: LongArray,
) {
    public open fun clone(): Statfs = Statfs(spare2, fBsize, fIosize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fOwner, fType, fFlags, fSyncwrites, fAsyncwrites, fFstypename, fMntonname, fSyncreads, fAsyncreads, spares1, fMntfromname, spares2, spare)

    override fun toString(): String = "Statfs(spare2=$spare2, fBsize=$fBsize, fIosize=$fIosize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fOwner=$fOwner, fType=$fType, fFlags=$fFlags, fSyncwrites=$fSyncwrites, fAsyncwrites=$fAsyncwrites, fFstypename=$fFstypename, fMntonname=$fMntonname, fSyncreads=$fSyncreads, fAsyncreads=$fAsyncreads, spares1=$spares1, fMntfromname=$fMntfromname, spares2=$spares2, spare=$spare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("spare2", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fIosize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fOwner", 4L, 4L),
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fFlags", 4L, 4L),
                            FieldSpec("fSyncwrites", 8L, 8L),
                            FieldSpec("fAsyncwrites", 8L, 8L),
                            FieldSpec("fFstypename", 16L, 1L),
                            FieldSpec("fMntonname", 80L, 1L),
                            FieldSpec("fSyncreads", 8L, 8L),
                            FieldSpec("fAsyncreads", 8L, 8L),
                            FieldSpec("spares1", 2L, 2L),
                            FieldSpec("fMntfromname", 80L, 1L),
                            FieldSpec("spares2", 2L, 2L),
                            FieldSpec("spare", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncwrites")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncwrites")),
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename")),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncreads")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncreads")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares1")),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares2")),
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.spare2)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.fIosize)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.fBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.fBfree)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.fBavail)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.fFiles)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner"), value.fOwner)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncwrites"), value.fSyncwrites)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncwrites"), value.fAsyncwrites)
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename"), value.fFstypename)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname"), value.fMntonname)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncreads"), value.fSyncreads)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncreads"), value.fAsyncreads)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares1"), value.spares1)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname"), value.fMntfromname)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares2"), value.spares2)
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare"), value.spare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Sigevent internal constructor(
    public var sigevNotify: CInt,
    // The union is 8-byte in size, so it is aligned at a 8-byte offset.
    public var unused1: CInt,
    public var sigevSigno: CInt,
    // actually a union
    // pad the union
    public var unused2: CInt,
    public var sigevValue: Sigval,
    unused3CtorArg: MutPtr,
) {
    public var unused3: MutPtr = unused3CtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevNotify, unused1, sigevSigno, unused2, sigevValue, unused3)

    override fun toString(): String = "Sigevent(sigevNotify=$sigevNotify, unused1=$unused1, sigevSigno=$sigevSigno, unused2=$unused2, sigevValue=$sigevValue, unused3=$unused3)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigevent",
                    fields =
                        listOf(
                            FieldSpec("sigevNotify", 4L, 4L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("sigevSigno", 4L, 4L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("sigevValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("unused3", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigevent(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.sigevNotify)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.unused1)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.sigevSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.unused2)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue"), value.sigevValue)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigevent> = TYPE_LAYOUT

        public operator fun invoke(
            sigevNotify: CInt,
            unused1: CInt,
            sigevSigno: CInt,
            unused2: CInt,
            sigevValue: Sigval,
            unused3: MutPtr,
        ): Sigevent =
            Sigevent(
                sigevNotify = sigevNotify,
                unused1 = unused1,
                sigevSigno = sigevSigno,
                unused2 = unused2,
                sigevValue = sigevValue,
                unused3CtorArg = unused3,
            )
    }
}

public open class McontextT(
    public var mcOnstack: RegisterT,
    public var mcRdi: RegisterT,
    public var mcRsi: RegisterT,
    public var mcRdx: RegisterT,
    public var mcRcx: RegisterT,
    public var mcR8: RegisterT,
    public var mcR9: RegisterT,
    public var mcRax: RegisterT,
    public var mcRbx: RegisterT,
    public var mcRbp: RegisterT,
    public var mcR10: RegisterT,
    public var mcR11: RegisterT,
    public var mcR12: RegisterT,
    public var mcR13: RegisterT,
    public var mcR14: RegisterT,
    public var mcR15: RegisterT,
    public var mcXflags: RegisterT,
    public var mcTrapno: RegisterT,
    public var mcAddr: RegisterT,
    public var mcFlags: RegisterT,
    public var mcErr: RegisterT,
    public var mcRip: RegisterT,
    public var mcCs: RegisterT,
    public var mcRflags: RegisterT,
    public var mcRsp: RegisterT,
    public var mcSs: RegisterT,
    public var mcLen: CUint,
    public var mcFpformat: CUint,
    public var mcOwnedfp: CUint,
    public var reserved: CUint,
    public var unused: UIntArray,
    public var mcFpregs: UIntArray,
) {
    public open fun clone(): McontextT = McontextT(mcOnstack, mcRdi, mcRsi, mcRdx, mcRcx, mcR8, mcR9, mcRax, mcRbx, mcRbp, mcR10, mcR11, mcR12, mcR13, mcR14, mcR15, mcXflags, mcTrapno, mcAddr, mcFlags, mcErr, mcRip, mcCs, mcRflags, mcRsp, mcSs, mcLen, mcFpformat, mcOwnedfp, reserved, unused, mcFpregs)

    override fun toString(): String = "McontextT(mcOnstack=$mcOnstack, mcRdi=$mcRdi, mcRsi=$mcRsi, mcRdx=$mcRdx, mcRcx=$mcRcx, mcR8=$mcR8, mcR9=$mcR9, mcRax=$mcRax, mcRbx=$mcRbx, mcRbp=$mcRbp, mcR10=$mcR10, mcR11=$mcR11, mcR12=$mcR12, mcR13=$mcR13, mcR14=$mcR14, mcR15=$mcR15, mcXflags=$mcXflags, mcTrapno=$mcTrapno, mcAddr=$mcAddr, mcFlags=$mcFlags, mcErr=$mcErr, mcRip=$mcRip, mcCs=$mcCs, mcRflags=$mcRflags, mcRsp=$mcRsp, mcSs=$mcSs, mcLen=$mcLen, mcFpformat=$mcFpformat, mcOwnedfp=$mcOwnedfp, reserved=$reserved, unused=$unused, mcFpregs=$mcFpregs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("mcOnstack", 8L, 8L),
                            FieldSpec("mcRdi", 8L, 8L),
                            FieldSpec("mcRsi", 8L, 8L),
                            FieldSpec("mcRdx", 8L, 8L),
                            FieldSpec("mcRcx", 8L, 8L),
                            FieldSpec("mcR8", 8L, 8L),
                            FieldSpec("mcR9", 8L, 8L),
                            FieldSpec("mcRax", 8L, 8L),
                            FieldSpec("mcRbx", 8L, 8L),
                            FieldSpec("mcRbp", 8L, 8L),
                            FieldSpec("mcR10", 8L, 8L),
                            FieldSpec("mcR11", 8L, 8L),
                            FieldSpec("mcR12", 8L, 8L),
                            FieldSpec("mcR13", 8L, 8L),
                            FieldSpec("mcR14", 8L, 8L),
                            FieldSpec("mcR15", 8L, 8L),
                            FieldSpec("mcXflags", 8L, 8L),
                            FieldSpec("mcTrapno", 8L, 8L),
                            FieldSpec("mcAddr", 8L, 8L),
                            FieldSpec("mcFlags", 8L, 8L),
                            FieldSpec("mcErr", 8L, 8L),
                            FieldSpec("mcRip", 8L, 8L),
                            FieldSpec("mcCs", 8L, 8L),
                            FieldSpec("mcRflags", 8L, 8L),
                            FieldSpec("mcRsp", 8L, 8L),
                            FieldSpec("mcSs", 8L, 8L),
                            FieldSpec("mcLen", 4L, 4L),
                            FieldSpec("mcFpformat", 4L, 4L),
                            FieldSpec("mcOwnedfp", 4L, 4L),
                            FieldSpec("reserved", 4L, 4L),
                            FieldSpec("unused", 32L, 4L),
                            FieldSpec("mcFpregs", 1024L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.I64).readNative(addr + 144L),
                        (PrimitiveLayouts.I64).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
                        (PrimitiveLayouts.I64).readNative(addr + 168L),
                        (PrimitiveLayouts.I64).readNative(addr + 176L),
                        (PrimitiveLayouts.I64).readNative(addr + 184L),
                        (PrimitiveLayouts.I64).readNative(addr + 192L),
                        (PrimitiveLayouts.I64).readNative(addr + 200L),
                        (PrimitiveLayouts.U32).readNative(addr + 208L),
                        (PrimitiveLayouts.U32).readNative(addr + 212L),
                        (PrimitiveLayouts.U32).readNative(addr + 216L),
                        (PrimitiveLayouts.U32).readNative(addr + 220L),
                        (PrimitiveArrayLayouts.uIntArray(8)).readNative(addr + 224L),
                        (PrimitiveArrayLayouts.uIntArray(256)).readNative(addr + 256L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mcOnstack)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mcRdi)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mcRsi)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mcRdx)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.mcRcx)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.mcR8)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.mcR9)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.mcRax)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.mcRbx)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.mcRbp)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.mcR10)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.mcR11)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.mcR12)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.mcR13)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.mcR14)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.mcR15)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.mcXflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.mcTrapno)
                    (PrimitiveLayouts.I64).writeNative(addr + 144L, value.mcAddr)
                    (PrimitiveLayouts.I64).writeNative(addr + 152L, value.mcFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.mcErr)
                    (PrimitiveLayouts.I64).writeNative(addr + 168L, value.mcRip)
                    (PrimitiveLayouts.I64).writeNative(addr + 176L, value.mcCs)
                    (PrimitiveLayouts.I64).writeNative(addr + 184L, value.mcRflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 192L, value.mcRsp)
                    (PrimitiveLayouts.I64).writeNative(addr + 200L, value.mcSs)
                    (PrimitiveLayouts.U32).writeNative(addr + 208L, value.mcLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 212L, value.mcFpformat)
                    (PrimitiveLayouts.U32).writeNative(addr + 216L, value.mcOwnedfp)
                    (PrimitiveLayouts.U32).writeNative(addr + 220L, value.reserved)
                    (PrimitiveArrayLayouts.uIntArray(8)).writeNative(addr + 224L, value.unused)
                    (PrimitiveArrayLayouts.uIntArray(256)).writeNative(addr + 256L, value.mcFpregs)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucSigmask: SigsetT,
    ucMcontextCtorArg: McontextT,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    public var ucCofunc: CFnPtr?,
    ucArgCtorArg: MutPtr,
    public var pad: IntArray,
) {
    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucArg: MutPtr = ucArgCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucSigmask, ucMcontext, ucLink, ucStack, ucCofunc, ucArg, pad)

    override fun toString(): String = "UcontextT(ucSigmask=$ucSigmask, ucMcontext=$ucMcontext, ucLink=$ucLink, ucStack=$ucStack, ucCofunc=$ucCofunc, ucArg=$ucArg, pad=$pad)"

    public companion object {
        public operator fun invoke(
            ucSigmask: SigsetT,
            ucMcontext: McontextT,
            ucLink: MutPtr,
            ucStack: StackT,
            ucCofunc: CFnPtr?,
            ucArg: MutPtr,
            pad: IntArray,
        ): UcontextT =
            UcontextT(
                ucSigmask = ucSigmask,
                ucMcontextCtorArg = ucMcontext,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucCofunc = ucCofunc,
                ucArgCtorArg = ucArg,
                pad = pad,
            )
    }
}
