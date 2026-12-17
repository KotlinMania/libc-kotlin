@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.dragonfly

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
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
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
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

    override fun toString(): String = "kevent { ident: $ident, filter: $filter, flags: $flags, fflags: $fflags, data: $data, udata: $udata }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent",
                    fields =
                        listOf(
                            FieldSpec("ident", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("filter", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("fflags", 4L, 4L),
                            FieldSpec("data", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("udata", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Kevent(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident"), value.ident)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter"), value.filter)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags"), value.flags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags"), value.fflags)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data"), value.data)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata"), value.udata)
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

    override fun toString(): String = "exit_status { e_termination: $eTermination, e_exit: $eExit }"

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

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioOffset, aioBuf, aioNbytes, aioSigevent.clone(), aioLioOpcode, aioReqprio, aioVal, aioErr)

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_offset: $aioOffset, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, aio_sigevent: $aioSigevent, aio_lio_opcode: $aioLioOpcode, aio_reqprio: $aioReqprio, _aio_val: $aioVal, _aio_err: $aioErr }"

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
                            FieldSpec("aioNbytes", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes")),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioVal")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioErr")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.aioOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.aioBuf)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes"), value.aioNbytes)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode"), value.aioLioOpcode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio"), value.aioReqprio)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioVal"), value.aioVal)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioErr"), value.aioErr)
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
    public open fun clone(): Uuid = Uuid(timeLow, timeMid, timeHiAndVersion, clockSeqHiAndReserved, clockSeqLow, node.copyOf())

    override fun toString(): String = "uuid { time_low: $timeLow, time_mid: $timeMid, time_hi_and_version: $timeHiAndVersion, clock_seq_hi_and_reserved: $clockSeqHiAndReserved, clock_seq_low: $clockSeqLow, node: ${node.asList()} }"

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

    override fun toString(): String = "mq_attr { mq_flags: $mqFlags, mq_maxmsg: $mqMaxmsg, mq_msgsize: $mqMsgsize, mq_curmsgs: $mqCurmsgs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqFlags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqMaxmsg", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqMsgsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqCurmsgs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags"), value.mqFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg"), value.mqMaxmsg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize"), value.mqMsgsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs"), value.mqCurmsgs)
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

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, f_owner: $fOwner, f_type: $fType, f_syncreads: $fSyncreads, f_syncwrites: $fSyncwrites, f_asyncreads: $fAsyncreads, f_asyncwrites: $fAsyncwrites, f_fsid_uuid: $fFsidUuid, f_uid_uuid: $fUidUuid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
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
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncreads")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncwrites")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncreads")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncwrites")),
                        (Uuid.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsidUuid")),
                        (Uuid.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fUidUuid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner"), value.fOwner)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncreads"), value.fSyncreads)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncwrites"), value.fSyncwrites)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncreads"), value.fAsyncreads)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncwrites"), value.fAsyncwrites)
                    (Uuid.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsidUuid"), value.fFsidUuid)
                    (Uuid.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fUidUuid"), value.fUidUuid)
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

    override fun toString(): String = "stat { st_ino: $stIno, st_nlink: $stNlink, st_dev: $stDev, st_mode: $stMode, st_padding1: $stPadding1, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_size: $stSize, st_blocks: $stBlocks, __old_st_blksize: $oldStBlksize, st_flags: $stFlags, st_gen: $stGen, st_lspare: $stLspare, st_blksize: $stBlksize, st_qspare2: $stQspare2 }"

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
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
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
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("oldStBlksize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stLspare")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stQspare2")),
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
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("oldStBlksize"), value.oldStBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags"), value.stFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen"), value.stGen)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stLspare"), value.stLspare)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stQspare2"), value.stQspare2)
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
    public open fun clone(): IfData = IfData(ifiType, ifiPhysical, ifiAddrlen, ifiHdrlen, ifiRecvquota, ifiXmitquota, ifiMtu, ifiMetric, ifiLinkState, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiNoproto, ifiHwassist, ifiOqdrops, ifiLastchange.clone())

    override fun toString(): String = "if_data { ifi_type: $ifiType, ifi_physical: $ifiPhysical, ifi_addrlen: $ifiAddrlen, ifi_hdrlen: $ifiHdrlen, ifi_recvquota: $ifiRecvquota, ifi_xmitquota: $ifiXmitquota, ifi_mtu: $ifiMtu, ifi_metric: $ifiMetric, ifi_link_state: $ifiLinkState, ifi_baudrate: $ifiBaudrate, ifi_ipackets: $ifiIpackets, ifi_ierrors: $ifiIerrors, ifi_opackets: $ifiOpackets, ifi_oerrors: $ifiOerrors, ifi_collisions: $ifiCollisions, ifi_ibytes: $ifiIbytes, ifi_obytes: $ifiObytes, ifi_imcasts: $ifiImcasts, ifi_omcasts: $ifiOmcasts, ifi_iqdrops: $ifiIqdrops, ifi_noproto: $ifiNoproto, ifi_hwassist: $ifiHwassist, ifi_oqdrops: $ifiOqdrops, ifi_lastchange: $ifiLastchange }"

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
                            FieldSpec("ifiMtu", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiMetric", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiLinkState", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiBaudrate", 8L, 8L),
                            FieldSpec("ifiIpackets", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiIerrors", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiOpackets", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiOerrors", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiCollisions", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiIbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiObytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiImcasts", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiOmcasts", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiIqdrops", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiNoproto", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiHwassist", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiOqdrops", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifiLastchange", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfData(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiMtu")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiMetric")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLinkState")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiBaudrate")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIpackets")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIerrors")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOpackets")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOerrors")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiCollisions")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIbytes")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiObytes")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiImcasts")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOmcasts")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIqdrops")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiNoproto")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiHwassist")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOqdrops")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.ifiType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.ifiPhysical)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifiAddrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifiHdrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.ifiRecvquota)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.ifiXmitquota)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiMtu"), value.ifiMtu)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiMetric"), value.ifiMetric)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLinkState"), value.ifiLinkState)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiBaudrate"), value.ifiBaudrate)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIpackets"), value.ifiIpackets)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIerrors"), value.ifiIerrors)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOpackets"), value.ifiOpackets)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOerrors"), value.ifiOerrors)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiCollisions"), value.ifiCollisions)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIbytes"), value.ifiIbytes)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiObytes"), value.ifiObytes)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiImcasts"), value.ifiImcasts)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOmcasts"), value.ifiOmcasts)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiIqdrops"), value.ifiIqdrops)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiNoproto"), value.ifiNoproto)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiHwassist"), value.ifiHwassist)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiOqdrops"), value.ifiOqdrops)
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
    public open fun clone(): IfMsghdr = IfMsghdr(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmData.clone())

    override fun toString(): String = "if_msghdr { ifm_msglen: $ifmMsglen, ifm_version: $ifmVersion, ifm_type: $ifmType, ifm_addrs: $ifmAddrs, ifm_flags: $ifmFlags, ifm_index: $ifmIndex, ifm_data: $ifmData }"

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
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (IfData.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifmAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifmFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifmIndex)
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
    public var sdlData: MutableList<CChar>,
    public var sdlRcf: CUshort,
    public var sdlRoute: MutableList<CUshort>,
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlLen, sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData.toMutableList(), sdlRcf, sdlRoute.toMutableList())

    override fun toString(): String = "sockaddr_dl { sdl_len: $sdlLen, sdl_family: $sdlFamily, sdl_index: $sdlIndex, sdl_type: $sdlType, sdl_nlen: $sdlNlen, sdl_alen: $sdlAlen, sdl_slen: $sdlSlen, sdl_data: $sdlData, sdl_rcf: $sdlRcf, sdl_route: $sdlRoute }"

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
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 6L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 7L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 20L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_USHORT, 16)).readNative(addr + 22L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.sdlLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.sdlFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.sdlIndex)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.sdlType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.sdlNlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 6L, value.sdlAlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 7L, value.sdlSlen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).writeNative(addr + 8L, value.sdlData)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 20L, value.sdlRcf)
                    (fixedListTypeLayout(PrimitiveLayouts.C_USHORT, 16)).writeNative(addr + 22L, value.sdlRoute)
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

    public open fun clone(): Xucred = Xucred(crVersion, crUid, crNgroups, crGroups.copyOf(), crUnused1)

    override fun toString(): String = "xucred { cr_version: $crVersion, cr_uid: $crUid, cr_ngroups: $crNgroups, cr_groups: ${crGroups.asList()}, __cr_unused1: $crUnused1 }"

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
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uIntArray(16)).readNative(addr + 12L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 80L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.crVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.crUid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 8L, value.crNgroups)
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

    override fun toString(): String = "stack_t { ss_sp: $ssSp, ss_size: $ssSize, ss_flags: $ssFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize"), value.ssSize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags"), value.ssFlags)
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
    public open fun clone(): CpumaskT = CpumaskT(ary.copyOf())

    override fun toString(): String = "cpumask_t { ary: ${ary.asList()} }"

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

    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmLpid, shmCpid, shmNattch, shmAtime, shmDtime, shmCtime, shmInternal)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_lpid: $shmLpid, shm_cpid: $shmCpid, shm_nattch: $shmNattch, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime, shm_internal: $shmInternal }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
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
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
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

    override fun toString(): String = "kinfo_file { f_size: $fSize, f_pid: $fPid, f_uid: $fUid, f_fd: $fFd, f_file: $fFile, f_type: $fType, f_count: $fCount, f_msgcount: $fMsgcount, f_offset: $fOffset, f_data: $fData, f_flag: $fFlag }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoFile> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoFile",
                    fields =
                        listOf(
                            FieldSpec("fSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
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
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fPid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fUid")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFd")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFile")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fCount")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMsgcount")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOffset")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fData")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSize"), value.fSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fPid"), value.fPid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fUid"), value.fUid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFd"), value.fFd)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFile"), value.fFile)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fCount"), value.fCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMsgcount"), value.fMsgcount)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOffset"), value.fOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fData"), value.fData)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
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
    public var cpMsg: MutableList<CChar>,
) {
    public open fun clone(): KinfoCputime = KinfoCputime(cpUser, cpNice, cpSys, cpIntr, cpIdel, cpUnused01, cpUnused02, cpSamplePc, cpSampleSp, cpMsg.toMutableList())

    override fun toString(): String = "kinfo_cputime { cp_user: $cpUser, cp_nice: $cpNice, cp_sys: $cpSys, cp_intr: $cpIntr, cp_idel: $cpIdel, cp_unused01: $cpUnused01, cp_unused02: $cpUnused02, cp_sample_pc: $cpSamplePc, cp_sample_sp: $cpSampleSp, cp_msg: $cpMsg }"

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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + 72L).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + 72L, value.cpMsg)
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
    public var klWmesg: MutableList<CChar>,
    public var klComm: MutableList<CChar>,
) {
    public open fun clone(): KinfoLwp = KinfoLwp(klPid, klTid, klFlags, klStat, klLock, klTdflags, klMpcount, klPrio, klTdprio, klRtprio, klUticks, klSticks, klIticks, klCpticks, klPctcpu, klSlptime, klOrigcpu, klEstcpu, klCpuid, klRu.clone(), klSiglist.clone(), klSigmask.clone(), klWchan, klWmesg.toMutableList(), klComm.toMutableList())

    override fun toString(): String = "kinfo_lwp { kl_pid: $klPid, kl_tid: $klTid, kl_flags: $klFlags, kl_stat: $klStat, kl_lock: $klLock, kl_tdflags: $klTdflags, kl_mpcount: $klMpcount, kl_prio: $klPrio, kl_tdprio: $klTdprio, kl_rtprio: $klRtprio, kl_uticks: $klUticks, kl_sticks: $klSticks, kl_iticks: $klIticks, kl_cpticks: $klCpticks, kl_pctcpu: $klPctcpu, kl_slptime: $klSlptime, kl_origcpu: $klOrigcpu, kl_estcpu: $klEstcpu, kl_cpuid: $klCpuid, kl_ru: $klRu, kl_siglist: $klSiglist, kl_sigmask: $klSigmask, kl_wchan: $klWchan, kl_wmesg: $klWmesg, kl_comm: $klComm }"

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
    public var kpComm: MutableList<CChar>,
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
    public var kpLogin: MutableList<CChar>,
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
    public var kpSpare: MutableList<CInt>,
) {
    public open fun clone(): KinfoProc = KinfoProc(kpPaddr, kpFlags, kpStat, kpLock, kpAcflag, kpTraceflag, kpFd, kpSiglist.clone(), kpSigignore.clone(), kpSigcatch.clone(), kpSigflag, kpStart.clone(), kpComm.toMutableList(), kpUid, kpNgroups, kpGroups.copyOf(), kpRuid, kpSvuid, kpRgid, kpSvgid, kpPid, kpPpid, kpPgid, kpJobc, kpSid, kpLogin.toMutableList(), kpTdev, kpTpgid, kpTsid, kpExitstat, kpNthreads, kpNice, kpSwtime, kpVmMapSize, kpVmRssize, kpVmSwrss, kpVmTsize, kpVmDsize, kpVmSsize, kpVmPrssize, kpJailid, kpRu.clone(), kpCru.clone(), kpAuxflags, kpLwp, kpKtaddr, kpSpare.toMutableList())

    override fun toString(): String = "kinfo_proc { kp_paddr: $kpPaddr, kp_flags: $kpFlags, kp_stat: $kpStat, kp_lock: $kpLock, kp_acflag: $kpAcflag, kp_traceflag: $kpTraceflag, kp_fd: $kpFd, kp_siglist: $kpSiglist, kp_sigignore: $kpSigignore, kp_sigcatch: $kpSigcatch, kp_sigflag: $kpSigflag, kp_start: $kpStart, kp_comm: $kpComm, kp_uid: $kpUid, kp_ngroups: $kpNgroups, kp_groups: ${kpGroups.asList()}, kp_ruid: $kpRuid, kp_svuid: $kpSvuid, kp_rgid: $kpRgid, kp_svgid: $kpSvgid, kp_pid: $kpPid, kp_ppid: $kpPpid, kp_pgid: $kpPgid, kp_jobc: $kpJobc, kp_sid: $kpSid, kp_login: $kpLogin, kp_tdev: $kpTdev, kp_tpgid: $kpTpgid, kp_tsid: $kpTsid, kp_exitstat: $kpExitstat, kp_nthreads: $kpNthreads, kp_nice: $kpNice, kp_swtime: $kpSwtime, kp_vm_map_size: $kpVmMapSize, kp_vm_rssize: $kpVmRssize, kp_vm_swrss: $kpVmSwrss, kp_vm_tsize: $kpVmTsize, kp_vm_dsize: $kpVmDsize, kp_vm_ssize: $kpVmSsize, kp_vm_prssize: $kpVmPrssize, kp_jailid: $kpJailid, kp_ru: $kpRu, kp_cru: $kpCru, kp_auxflags: $kpAuxflags, kp_lwp: $kpLwp, kp_ktaddr: $kpKtaddr, kp_spare: $kpSpare }"

    public companion object
}

public open class CAnonymousVmMap(
    public var priv: MutableList<UintptrT>,
) {
    public open fun clone(): CAnonymousVmMap = CAnonymousVmMap(priv.toMutableList())

    override fun toString(): String = "__c_anonymous_vm_map { _priv: $priv }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousVmMap> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousVmMap",
                    fields =
                        listOf(
                            FieldSpec("priv", ((36).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousVmMap(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 36)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 36)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv"), value.priv)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousVmMap> = TYPE_LAYOUT
    }
}

public open class VmMapEntry(
    public var priv: MutableList<UintptrT>,
    public var eflags: VmEflagsT,
    public var maptype: VmMaptypeT,
    public var protection: VmProtT,
    public var maxProtection: VmProtT,
    public var inheritance: VmInheritT,
    public var wiredCount: CInt,
    public var id: VmSubsysT,
) {
    public open fun clone(): VmMapEntry = VmMapEntry(priv.toMutableList(), eflags, maptype, protection, maxProtection, inheritance, wiredCount, id)

    override fun toString(): String = "vm_map_entry { _priv: $priv, eflags: $eflags, maptype: $maptype, protection: $protection, max_protection: $maxProtection, inheritance: $inheritance, wired_count: $wiredCount, id: $id }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VmMapEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VmMapEntry",
                    fields =
                        listOf(
                            FieldSpec("priv", ((15).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 15)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv")).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eflags")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maptype")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("protection")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxProtection")),
                        (PrimitiveLayouts.I8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("inheritance")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("wiredCount")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("id")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 15)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv"), value.priv)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eflags"), value.eflags)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maptype"), value.maptype)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("protection"), value.protection)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxProtection"), value.maxProtection)
                    (PrimitiveLayouts.I8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("inheritance"), value.inheritance)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("wiredCount"), value.wiredCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("id"), value.id)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmMapEntry> = TYPE_LAYOUT
    }
}

public open class CAnonymousPmap(
    public var priv1: MutableList<UintptrT>,
    public var priv2: MutableList<UintptrT>,
    public var priv3: MutableList<UintptrT>,
    public var priv4: MutableList<UintptrT>,
    public var priv5: MutableList<UintptrT>,
) {
    public open fun clone(): CAnonymousPmap = CAnonymousPmap(priv1.toMutableList(), priv2.toMutableList(), priv3.toMutableList(), priv4.toMutableList(), priv5.toMutableList())

    override fun toString(): String = "__c_anonymous_pmap { _priv1: $priv1, _priv2: $priv2, _priv3: $priv3, _priv4: $priv4, _priv5: $priv5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPmap> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPmap",
                    fields =
                        listOf(
                            FieldSpec("priv1", ((32).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("priv2", ((32).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("priv3", ((32).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("priv4", ((32).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("priv5", ((8).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPmap(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv1")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv2")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv3")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv4")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv5")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv1"), value.priv1)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv2"), value.priv2)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv3"), value.priv3)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv4"), value.priv4)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv5"), value.priv5)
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

    override fun toString(): String = "vmspace { vm_map: $vmMap, vm_pmap: $vmPmap, vm_flags: $vmFlags, vm_shm: $vmShm, vm_rssize: $vmRssize, vm_swrss: $vmSwrss, vm_tsize: $vmTsize, vm_dsize: $vmDsize, vm_ssize: $vmSsize, vm_taddr: $vmTaddr, vm_daddr: $vmDaddr, vm_maxsaddr: $vmMaxsaddr, vm_minsaddr: $vmMinsaddr, _unused1: $unused1, _unused2: $unused2, vm_pagesupply: $vmPagesupply, vm_holdcnt: $vmHoldcnt, vm_refcnt: $vmRefcnt }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Vmspace> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Vmspace",
                    fields =
                        listOf(
                            FieldSpec("vmMap", CAnonymousVmMap.typeLayout().sizeBytes, CAnonymousVmMap.typeLayout().alignBytes),
                            FieldSpec("vmPmap", CAnonymousPmap.typeLayout().sizeBytes, CAnonymousPmap.typeLayout().alignBytes),
                            FieldSpec("vmFlags", 4L, 4L),
                            FieldSpec("vmShm", 8L, 8L),
                            FieldSpec("vmRssize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("vmSwrss", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("vmTsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("vmDsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("vmSsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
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
                        (CAnonymousVmMap.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmMap")),
                        (CAnonymousPmap.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmPmap")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmShm")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmRssize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmSwrss")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmTsize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmDsize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmSsize")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmTaddr")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmDaddr")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmMaxsaddr")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmMinsaddr")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmPagesupply")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmHoldcnt")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmRefcnt")),
                    )
                },
                { addr, value ->
                    (CAnonymousVmMap.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmMap"), value.vmMap)
                    (CAnonymousPmap.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmPmap"), value.vmPmap)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmFlags"), value.vmFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmShm"), value.vmShm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmRssize"), value.vmRssize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmSwrss"), value.vmSwrss)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmTsize"), value.vmTsize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmDsize"), value.vmDsize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmSsize"), value.vmSsize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmTaddr"), value.vmTaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmDaddr"), value.vmDaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmMaxsaddr"), value.vmMaxsaddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmMinsaddr"), value.vmMinsaddr)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmPagesupply"), value.vmPagesupply)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmHoldcnt"), value.vmHoldcnt)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmRefcnt"), value.vmRefcnt)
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

    override fun toString(): String = "cpuctl_msr_args_t { msr: $msr, data: $data }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.msr)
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
    public open fun clone(): CpuctlCpuidArgsT = CpuctlCpuidArgsT(level, data.copyOf())

    override fun toString(): String = "cpuctl_cpuid_args_t { level: $level, data: ${data.asList()} }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.level)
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
    public open fun clone(): CpuctlCpuidCountArgsT = CpuctlCpuidCountArgsT(level, levelType, data.copyOf())

    override fun toString(): String = "cpuctl_cpuid_count_args_t { level: $level, level_type: $levelType, data: ${data.asList()} }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.level)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.levelType)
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

    override fun toString(): String = "cpuctl_update_args_t { data: $data, size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuctlUpdateArgsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuctlUpdateArgsT",
                    fields =
                        listOf(
                            FieldSpec("data", 8L, 8L),
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuctlUpdateArgsT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.data)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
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
    public var utName: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utLine: MutableList<CChar>,
    public var utHost: MutableList<CChar>,
    public var utUnused: UByteArray,
    public var utSession: UShort,
    public var utType: UShort,
    public var utPid: PidT,
    public var utExit: ExitStatus,
    public var utSs: SockaddrStorage,
    public var utTv: Timeval,
    public var utUnused2: UByteArray,
) {
    public open fun clone(): Utmpx = Utmpx(utName.toMutableList(), utId.toMutableList(), utLine.toMutableList(), utHost.toMutableList(), utUnused.copyOf(), utSession, utType, utPid, utExit, utSs.clone(), utTv.clone(), utUnused2.copyOf())

    override fun toString(): String = "utmpx { ut_name: $utName, ut_id: $utId, ut_line: $utLine, ut_host: $utHost, ut_unused: ${utUnused.asList()}, ut_session: $utSession, ut_type: $utType, ut_pid: $utPid, ut_exit: $utExit, ut_ss: $utSs, ut_tv: $utTv, ut_unused2: ${utUnused2.asList()} }"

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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).readNative(addr + 32L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + 36L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 68L).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr, value.utName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).writeNative(addr + 32L, value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + 36L, value.utLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 68L, value.utHost)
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
    public var llLine: MutableList<CChar>,
    public var llHost: MutableList<CChar>,
    public var llSs: SockaddrStorage,
) {
    public open fun clone(): Lastlogx = Lastlogx(llTv.clone(), llLine.toMutableList(), llHost.toMutableList(), llSs.clone())

    override fun toString(): String = "lastlogx { ll_tv: $llTv, ll_line: $llLine, ll_host: $llHost, ll_ss: $llSs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlogx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlogx",
                    fields =
                        listOf(
                            FieldSpec("llTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("llLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("llHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("llSs", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlogx(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")).toMutableList(),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llSs")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTv"), value.llTv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine"), value.llLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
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
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dFileno, dNamlen, dType, unused1, unused2, dName.toMutableList())

    override fun toString(): String = "dirent { d_fileno: $dFileno, d_namlen: $dNamlen, d_type: $dType, __unused1: $unused1, __unused2: $unused2, d_name: $dName }"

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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 16L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dFileno)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.dNamlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 10L, value.dType)
                    (PrimitiveLayouts.U8).writeNative(addr + 11L, value.unused1)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.unused2)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 16L, value.dName)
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
    public var fFstypename: MutableList<CChar>,
    public var fMntonname: MutableList<CChar>,
    public var fSyncreads: CLong,
    public var fAsyncreads: CLong,
    public var spares1: CShort,
    public var fMntfromname: MutableList<CChar>,
    public var spares2: CShort,
    public var spare: MutableList<CLong>,
) {
    public open fun clone(): Statfs = Statfs(spare2, fBsize, fIosize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fOwner, fType, fFlags, fSyncwrites, fAsyncwrites, fFstypename.toMutableList(), fMntonname.toMutableList(), fSyncreads, fAsyncreads, spares1, fMntfromname.toMutableList(), spares2, spare.toMutableList())

    override fun toString(): String = "statfs { __spare2: $spare2, f_bsize: $fBsize, f_iosize: $fIosize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_owner: $fOwner, f_type: $fType, f_flags: $fFlags, f_syncwrites: $fSyncwrites, f_asyncwrites: $fAsyncwrites, f_fstypename: $fFstypename, f_mntonname: $fMntonname, f_syncreads: $fSyncreads, f_asyncreads: $fAsyncreads, __spares1: $spares1, f_mntfromname: $fMntfromname, __spares2: $spares2, __spare: $spare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("spare2", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fIosize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fOwner", 4L, 4L),
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fFlags", 4L, 4L),
                            FieldSpec("fSyncwrites", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fAsyncwrites", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFstypename", 16L, 1L),
                            FieldSpec("fMntonname", 80L, 1L),
                            FieldSpec("fSyncreads", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fAsyncreads", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spares1", 2L, 2L),
                            FieldSpec("fMntfromname", 80L, 1L),
                            FieldSpec("spares2", 2L, 2L),
                            FieldSpec("spare", ((2).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare2")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fIosize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncwrites")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncwrites")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname")).toMutableList(),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncreads")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncreads")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares1")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname")).toMutableList(),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares2")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare2"), value.spare2)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fIosize"), value.fIosize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner"), value.fOwner)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncwrites"), value.fSyncwrites)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncwrites"), value.fAsyncwrites)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename"), value.fFstypename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname"), value.fMntonname)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSyncreads"), value.fSyncreads)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fAsyncreads"), value.fAsyncreads)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares1"), value.spares1)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname"), value.fMntfromname)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spares2"), value.spares2)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare"), value.spare)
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

    public open fun clone(): Sigevent = Sigevent(sigevNotify, unused1, sigevSigno, unused2, sigevValue.clone(), unused3)

    override fun toString(): String = "sigevent { sigev_notify: $sigevNotify, __unused1: $unused1, sigev_signo: $sigevSigno, __unused2: $unused2, sigev_value: $sigevValue, __unused3: $unused3 }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.sigevNotify)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.unused1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.sigevSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.unused2)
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
    public var unused: MutableList<CUint>,
    public var mcFpregs: MutableList<CUint>,
) {
    public open fun clone(): McontextT = McontextT(mcOnstack, mcRdi, mcRsi, mcRdx, mcRcx, mcR8, mcR9, mcRax, mcRbx, mcRbp, mcR10, mcR11, mcR12, mcR13, mcR14, mcR15, mcXflags, mcTrapno, mcAddr, mcFlags, mcErr, mcRip, mcCs, mcRflags, mcRsp, mcSs, mcLen, mcFpformat, mcOwnedfp, reserved, unused.toMutableList(), mcFpregs.toMutableList())

    override fun toString(): String = "mcontext_t { mc_onstack: $mcOnstack, mc_rdi: $mcRdi, mc_rsi: $mcRsi, mc_rdx: $mcRdx, mc_rcx: $mcRcx, mc_r8: $mcR8, mc_r9: $mcR9, mc_rax: $mcRax, mc_rbx: $mcRbx, mc_rbp: $mcRbp, mc_r10: $mcR10, mc_r11: $mcR11, mc_r12: $mcR12, mc_r13: $mcR13, mc_r14: $mcR14, mc_r15: $mcR15, mc_xflags: $mcXflags, mc_trapno: $mcTrapno, mc_addr: $mcAddr, mc_flags: $mcFlags, mc_err: $mcErr, mc_rip: $mcRip, mc_cs: $mcCs, mc_rflags: $mcRflags, mc_rsp: $mcRsp, mc_ss: $mcSs, mc_len: $mcLen, mc_fpformat: $mcFpformat, mc_ownedfp: $mcOwnedfp, __reserved: $reserved, __unused: $unused, mc_fpregs: $mcFpregs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("mcOnstack", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRdi", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRsi", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRdx", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRcx", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR8", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR9", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRax", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRbx", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRbp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR10", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR11", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR12", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR13", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR14", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcR15", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcXflags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcTrapno", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcAddr", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcFlags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcErr", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRip", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcCs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRflags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcRsp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcSs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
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
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcOnstack")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRdi")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRsi")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRdx")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRcx")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR8")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR9")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRax")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRbx")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRbp")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR10")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR11")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR12")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR13")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR14")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR15")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcXflags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcTrapno")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcAddr")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcErr")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRip")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcCs")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRflags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRsp")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcSs")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcLen")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpformat")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcOwnedfp")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 256)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpregs")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcOnstack"), value.mcOnstack)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRdi"), value.mcRdi)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRsi"), value.mcRsi)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRdx"), value.mcRdx)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRcx"), value.mcRcx)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR8"), value.mcR8)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR9"), value.mcR9)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRax"), value.mcRax)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRbx"), value.mcRbx)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRbp"), value.mcRbp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR10"), value.mcR10)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR11"), value.mcR11)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR12"), value.mcR12)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR13"), value.mcR13)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR14"), value.mcR14)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcR15"), value.mcR15)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcXflags"), value.mcXflags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcTrapno"), value.mcTrapno)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcAddr"), value.mcAddr)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFlags"), value.mcFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcErr"), value.mcErr)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRip"), value.mcRip)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcCs"), value.mcCs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRflags"), value.mcRflags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcRsp"), value.mcRsp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcSs"), value.mcSs)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcLen"), value.mcLen)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpformat"), value.mcFpformat)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcOwnedfp"), value.mcOwnedfp)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 256)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpregs"), value.mcFpregs)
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
    public var pad: MutableList<CInt>,
) {
    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucArg: MutPtr = ucArgCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucSigmask.clone(), ucMcontext, ucLink, ucStack.clone(), ucCofunc, ucArg, pad.toMutableList())

    override fun toString(): String = "ucontext_t { uc_sigmask: $ucSigmask, uc_mcontext: $ucMcontext, uc_link: $ucLink, uc_stack: $ucStack, uc_cofunc: ${ucCofunc?.let { "Some($it)" } ?: "None"}, uc_arg: $ucArg, __pad: $pad }"

    public companion object {
        public operator fun invoke(
            ucSigmask: SigsetT,
            ucMcontext: McontextT,
            ucLink: MutPtr,
            ucStack: StackT,
            ucCofunc: CFnPtr?,
            ucArg: MutPtr,
            pad: MutableList<CInt>,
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
