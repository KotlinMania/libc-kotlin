package io.github.kotlinmania.libc.unix.linuxlike.linux.musl

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.Elf32Word
import io.github.kotlinmania.libc.unix.linuxlike.Elf64Word
import io.github.kotlinmania.libc.unix.linuxlike.Elf64Xword
import io.github.kotlinmania.libc.unix.linuxlike.FsidT
import io.github.kotlinmania.libc.unix.linuxlike.Sigevent
import io.github.kotlinmania.libc.unix.linuxlike.Sockaddr
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.SigsetT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.rustDerefPtr
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.toUsize

public fun interface FnCallback {
    public operator fun invoke()
}

public open class SifieldsSigchld(
    public var siPid: PidT,
    public var siUid: UidT,
    public var siStatus: CInt,
    public var siUtime: CLong,
    public var siStime: CLong,
) {
    public open fun clone(): SifieldsSigchld = SifieldsSigchld(siPid, siUid, siStatus, siUtime, siStime)

    override fun toString(): String = "sifields_sigchld { si_pid: $siPid, si_uid: $siUid, si_status: $siStatus, si_utime: $siUtime, si_stime: $siStime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SifieldsSigchld> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SifieldsSigchld",
                    fields =
                        listOf(
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siStatus", 4L, 4L),
                            FieldSpec("siUtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("siStime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SifieldsSigchld(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siUtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siStime")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.siUid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siStatus)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siUtime"), value.siUtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siStime"), value.siStime)
                },
            )

        public fun typeLayout(): StructTypeLayout<SifieldsSigchld> = TYPE_LAYOUT
    }
}

public class Sifields internal constructor(
    alignPointerCtorArg: MutPtr?,
    public var sigchld: SifieldsSigchld?,
) {
    public var alignPointer: MutPtr? = alignPointerCtorArg
        internal set

    public constructor() : this(
        alignPointerCtorArg = null,
        sigchld = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "sifields").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    public companion object {
        public operator fun invoke(
            alignPointer: MutPtr? = null,
            sigchld: SifieldsSigchld? = null,
        ): Sifields =
            Sifields(
                alignPointerCtorArg = alignPointer,
                sigchld = sigchld,
            )

        public fun typeLayout(): TypeLayout<Sifields> =
            object : TypeLayout<Sifields> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (SifieldsSigchld.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (SifieldsSigchld.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Sifields =
                    Sifields((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (SifieldsSigchld.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: Sifields) {
                    value.alignPointer?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.sigchld?.let { (SifieldsSigchld.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class SiginfoF(
    public var siginfoBase: MutableList<CInt>,
    public var sifields: Sifields,
) {
    public open fun clone(): SiginfoF = SiginfoF(siginfoBase.toMutableList(), sifields)

    override fun toString(): String = "siginfo_f { _siginfo_base: $siginfoBase, sifields: $sifields }"

    public companion object
}

public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    public var aioLioOpcode: CInt,
    public var aioReqprio: CInt,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioSigevent: Sigevent,
    tdCtorArg: MutPtr,
    public var lock: MutableList<CInt>,
    public var err: CInt,
    public var ret: SsizeT,
    public var aioOffset: OffT,
    nextCtorArg: MutPtr,
    prevCtorArg: MutPtr,
    public var dummy4: MutableList<CChar>,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var td: MutPtr = tdCtorArg
        internal set

    public var next: MutPtr = nextCtorArg
        internal set

    public var prev: MutPtr = prevCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioLioOpcode, aioReqprio, aioBuf, aioNbytes, aioSigevent.clone(), td, lock.toMutableList(), err, ret, aioOffset, next, prev, dummy4.toMutableList())

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_lio_opcode: $aioLioOpcode, aio_reqprio: $aioReqprio, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, aio_sigevent: $aioSigevent, __td: $td, __lock: $lock, __err: $err, __ret: $ret, aio_offset: $aioOffset, __next: $next, __prev: $prev, __dummy4: $dummy4 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aiocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aiocb",
                    fields =
                        listOf(
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioLioOpcode", 4L, 4L),
                            FieldSpec("aioReqprio", 4L, 4L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("aioSigevent", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("td", 8L, 8L),
                            FieldSpec("lock", 8L, 4L),
                            FieldSpec("err", 4L, 4L),
                            FieldSpec("ret", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("aioOffset", 8L, 8L),
                            FieldSpec("next", 8L, 8L),
                            FieldSpec("prev", 8L, 8L),
                            FieldSpec("dummy4", ((32u.toUsize() - 2u.toUsize() * sizeOf<ConstPtr>(typeLayoutT = PrimitiveLayouts.CONST_PTR)).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aiocb(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes")),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("td")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lock")).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("err")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ret")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioOffset")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("next")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("prev")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (32u.toUsize() - 2u.toUsize() * sizeOf<ConstPtr>(typeLayoutT = PrimitiveLayouts.CONST_PTR)).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dummy4")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.aioLioOpcode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.aioReqprio)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.aioBuf)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes"), value.aioNbytes)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("td"), value.td)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lock"), value.lock)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("err"), value.err)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ret"), value.ret)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioOffset"), value.aioOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("next"), value.next)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("prev"), value.prev)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (32u.toUsize() - 2u.toUsize() * sizeOf<ConstPtr>(typeLayoutT = PrimitiveLayouts.CONST_PTR)).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dummy4"), value.dummy4)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aiocb> = TYPE_LAYOUT

        public operator fun invoke(
            aioFildes: CInt,
            aioLioOpcode: CInt,
            aioReqprio: CInt,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioSigevent: Sigevent,
            td: MutPtr,
            lock: MutableList<CInt>,
            err: CInt,
            ret: SsizeT,
            aioOffset: OffT,
            next: MutPtr,
            prev: MutPtr,
            dummy4: MutableList<CChar>,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioLioOpcode = aioLioOpcode,
                aioReqprio = aioReqprio,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioSigevent = aioSigevent,
                tdCtorArg = td,
                lock = lock,
                err = err,
                ret = ret,
                aioOffset = aioOffset,
                nextCtorArg = next,
                prevCtorArg = prev,
                dummy4 = dummy4,
            )
    }
}

public open class FanotifyEventMetadata(
    public var eventLen: CUint,
    public var vers: CUchar,
    public var reserved: CUchar,
    public var metadataLen: CUshort,
    public var mask: CUlonglong,
    public var fd: CInt,
    public var pid: CInt,
) {
    public open fun clone(): FanotifyEventMetadata = FanotifyEventMetadata(eventLen, vers, reserved, metadataLen, mask, fd, pid)

    override fun toString(): String = "fanotify_event_metadata { event_len: $eventLen, vers: $vers, reserved: $reserved, metadata_len: $metadataLen, mask: $mask, fd: $fd, pid: $pid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FanotifyEventMetadata> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FanotifyEventMetadata",
                    fields =
                        listOf(
                            FieldSpec("eventLen", 4L, 4L),
                            FieldSpec("vers", 1L, 1L),
                            FieldSpec("reserved", 1L, 1L),
                            FieldSpec("metadataLen", 2L, 2L),
                            FieldSpec("mask", 8L, 8L),
                            FieldSpec("fd", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    FanotifyEventMetadata(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.eventLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.vers)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.reserved)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.metadataLen)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.mask)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.fd)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.pid)
                },
            )

        public fun typeLayout(): StructTypeLayout<FanotifyEventMetadata> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saFlags: CInt,
    public var saRestorer: CFnPtr?,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask.clone(), saFlags, saRestorer)

    override fun toString(): String = "sigaction { sa_sigaction: $saSigaction, sa_mask: $saMask, sa_flags: $saFlags, sa_restorer: ${saRestorer?.let { "Some($it)" } ?: "None"} }"

    public companion object
}

// `mips *` targets swap the `sErrno` and `sCode` fields otherwise this struct is
// target-agnostic (see https://www.openwall.com/lists/musl/2016/01/27/1/2)
//
// Note(union): C implementation uses unions
public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: MutableList<CInt>,
    public var align: MutableList<Usize>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad.toMutableList(), align.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, _pad: $pad, _align: $align }"

    public open fun siAddr(): MutPtr {
        open class SiginfoSigfault(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var siAddr: MutPtr,
        )
        fun localTypeLayoutL58C15(): StructTypeLayout<SiginfoSigfault> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSigfault",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siAddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSigfault(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.siAddr)
                },
            )
        }
        return (localTypeLayoutL58C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siAddr
    }

    public open fun siValue(): Sigval {
        open class SiginfoSiValue(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var siTimerid: CInt,
            public var siOverrun: CInt,
            public var siValue: Sigval,
        )
        fun localTypeLayoutL69C15(): StructTypeLayout<SiginfoSiValue> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiValue",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siTimerid", 4L, 4L),
                            FieldSpec("siOverrun", 4L, 4L),
                            FieldSpec("siValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiValue(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("siValue")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.siTimerid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.siOverrun)
                    (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("siValue"), value.siValue)
                },
            )
        }
        return (localTypeLayoutL69C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siValue
    }

    public open fun sifields(): Sifields = rustDerefPtr<SiginfoF>(((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).sifields

    public open fun siPid(): PidT = (this.sifields().sigchld)!!.siPid

    public open fun siUid(): UidT = (this.sifields().sigchld)!!.siUid

    public open fun siStatus(): CInt = (this.sifields().sigchld)!!.siStatus

    public open fun siUtime(): CLong = (this.sifields().sigchld)!!.siUtime

    public open fun siStime(): CLong = (this.sifields().sigchld)!!.siStime

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoT",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("pad", 116L, 4L),
                            FieldSpec("align", ((0).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).readNative(addr + 12L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).writeNative(addr + 12L, value.pad)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align"), value.align)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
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
    public var fReserved: MutableList<CInt>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fReserved.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_reserved: $fReserved }"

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
                            FieldSpec("fReserved", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved"), value.fReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Statvfs64(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: Fsblkcnt64T,
    public var fBfree: Fsblkcnt64T,
    public var fBavail: Fsblkcnt64T,
    public var fFiles: Fsfilcnt64T,
    public var fFfree: Fsfilcnt64T,
    public var fFavail: Fsfilcnt64T,
    public var fFsid: CUlong,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fReserved: MutableList<CInt>,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fReserved.toMutableList())

    override fun toString(): String = "statvfs64 { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_reserved: $fReserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs64",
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
                            FieldSpec("fReserved", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved"), value.fReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: MutableList<CcT>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_line: $cLine, c_cc: $cCc, __c_ispeed: $cIspeed, __c_ospeed: $cOspeed }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Termios> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Termios",
                    fields =
                        listOf(
                            FieldSpec("cIflag", 4L, 4L),
                            FieldSpec("cOflag", 4L, 4L),
                            FieldSpec("cCflag", 4L, 4L),
                            FieldSpec("cLflag", 4L, 4L),
                            FieldSpec("cLine", 1L, 1L),
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 17L).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 16L, value.cLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lStart: OffT,
    public var lLen: OffT,
    public var lPid: PidT,
) {
    public open fun clone(): Flock = Flock(lType, lWhence, lStart, lLen, lPid)

    override fun toString(): String = "flock { l_type: $lType, l_whence: $lWhence, l_start: $lStart, l_len: $lLen, l_pid: $lPid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                            FieldSpec("lPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.lPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
    }
}

public open class Flock64(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lStart: Off64T,
    public var lLen: Off64T,
    public var lPid: PidT,
) {
    public open fun clone(): Flock64 = Flock64(lType, lWhence, lStart, lLen, lPid)

    override fun toString(): String = "flock64 { l_type: $lType, l_whence: $lWhence, l_start: $lStart, l_len: $lLen, l_pid: $lPid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock64",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                            FieldSpec("lPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock64(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.lPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock64> = TYPE_LAYOUT
    }
}

public open class RegexT internal constructor(
    public var reNsub: SizeT,
    opaqueCtorArg: MutPtr,
    paddingCtorArg: List<MutPtr>,
    public var nsub2: SizeT,
    public var padding2: CChar,
) {
    public var opaque: MutPtr = opaqueCtorArg
        internal set

    public var padding: List<MutPtr> = paddingCtorArg
        internal set

    public open fun clone(): RegexT = RegexT(reNsub, opaque, padding, nsub2, padding2)

    override fun toString(): String = "regex_t { __re_nsub: $reNsub, __opaque: $opaque, __padding: $padding, __nsub2: $nsub2, __padding2: $padding2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegexT",
                    fields =
                        listOf(
                            FieldSpec("reNsub", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("opaque", 8L, 8L),
                            FieldSpec("padding", 32L, 8L),
                            FieldSpec("nsub2", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("padding2", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegexT(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")),
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nsub2")),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub"), value.reNsub)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding"), value.padding)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nsub2"), value.nsub2)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding2"), value.padding2)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegexT> = TYPE_LAYOUT

        public operator fun invoke(
            reNsub: SizeT,
            opaque: MutPtr,
            padding: List<MutPtr>,
            nsub2: SizeT,
            padding2: CChar,
        ): RegexT =
            RegexT(
                reNsub = reNsub,
                opaqueCtorArg = opaque,
                paddingCtorArg = padding,
                nsub2 = nsub2,
                padding2 = padding2,
            )
    }
}

public open class Rtentry internal constructor(
    public var rtPad1: CUlong,
    public var rtDst: Sockaddr,
    public var rtGateway: Sockaddr,
    public var rtGenmask: Sockaddr,
    public var rtFlags: CUshort,
    public var rtPad2: CShort,
    public var rtPad3: CUlong,
    public var rtTos: CUchar,
    public var rtClass: CUchar,
    public var rtPad4: MutableList<CShort>,
    public var rtMetric: CShort,
    rtDevCtorArg: MutPtr,
    public var rtMtu: CUlong,
    public var rtWindow: CUlong,
    public var rtIrtt: CUshort,
) {
    public var rtDev: MutPtr = rtDevCtorArg
        internal set

    public open fun clone(): Rtentry = Rtentry(rtPad1, rtDst.clone(), rtGateway.clone(), rtGenmask.clone(), rtFlags, rtPad2, rtPad3, rtTos, rtClass, rtPad4.toMutableList(), rtMetric, rtDev, rtMtu, rtWindow, rtIrtt)

    override fun toString(): String = "rtentry { rt_pad1: $rtPad1, rt_dst: $rtDst, rt_gateway: $rtGateway, rt_genmask: $rtGenmask, rt_flags: $rtFlags, rt_pad2: $rtPad2, rt_pad3: $rtPad3, rt_tos: $rtTos, rt_class: $rtClass, rt_pad4: $rtPad4, rt_metric: $rtMetric, rt_dev: $rtDev, rt_mtu: $rtMtu, rt_window: $rtWindow, rt_irtt: $rtIrtt }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rtentry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rtentry",
                    fields =
                        listOf(
                            FieldSpec("rtPad1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtDst", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("rtGateway", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("rtGenmask", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("rtFlags", 2L, 2L),
                            FieldSpec("rtPad2", 2L, 2L),
                            FieldSpec("rtPad3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtTos", 1L, 1L),
                            FieldSpec("rtClass", 1L, 1L),
                            FieldSpec("rtPad4", 6L, 2L),
                            FieldSpec("rtMetric", 2L, 2L),
                            FieldSpec("rtDev", 8L, 8L),
                            FieldSpec("rtMtu", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtWindow", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtIrtt", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rtentry(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad1")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDst")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGateway")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGenmask")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtFlags")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad3")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtTos")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtClass")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad4")).toMutableList(),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMetric")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDev")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMtu")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtWindow")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtIrtt")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad1"), value.rtPad1)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDst"), value.rtDst)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGateway"), value.rtGateway)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGenmask"), value.rtGenmask)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtFlags"), value.rtFlags)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad2"), value.rtPad2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad3"), value.rtPad3)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtTos"), value.rtTos)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtClass"), value.rtClass)
                    (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad4"), value.rtPad4)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMetric"), value.rtMetric)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDev"), value.rtDev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMtu"), value.rtMtu)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtWindow"), value.rtWindow)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtIrtt"), value.rtIrtt)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rtentry> = TYPE_LAYOUT

        public operator fun invoke(
            rtPad1: CUlong,
            rtDst: Sockaddr,
            rtGateway: Sockaddr,
            rtGenmask: Sockaddr,
            rtFlags: CUshort,
            rtPad2: CShort,
            rtPad3: CUlong,
            rtTos: CUchar,
            rtClass: CUchar,
            rtPad4: MutableList<CShort>,
            rtMetric: CShort,
            rtDev: MutPtr,
            rtMtu: CUlong,
            rtWindow: CUlong,
            rtIrtt: CUshort,
        ): Rtentry =
            Rtentry(
                rtPad1 = rtPad1,
                rtDst = rtDst,
                rtGateway = rtGateway,
                rtGenmask = rtGenmask,
                rtFlags = rtFlags,
                rtPad2 = rtPad2,
                rtPad3 = rtPad3,
                rtTos = rtTos,
                rtClass = rtClass,
                rtPad4 = rtPad4,
                rtMetric = rtMetric,
                rtDevCtorArg = rtDev,
                rtMtu = rtMtu,
                rtWindow = rtWindow,
                rtIrtt = rtIrtt,
            )
    }
}

public open class ExitStatus(
    public var eTermination: CShort,
    public var eExit: CShort,
) {
    public open fun clone(): ExitStatus = ExitStatus(eTermination, eExit)

    override fun toString(): String = "__exit_status { e_termination: $eTermination, e_exit: $eExit }"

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
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.eTermination)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.eExit)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExitStatus> = TYPE_LAYOUT
    }
}

public open class Elf64Chdr(
    public var chType: Elf64Word,
    public var chReserved: Elf64Word,
    public var chSize: Elf64Xword,
    public var chAddralign: Elf64Xword,
) {
    public open fun clone(): Elf64Chdr = Elf64Chdr(chType, chReserved, chSize, chAddralign)

    override fun toString(): String = "Elf64_Chdr { ch_type: $chType, ch_reserved: $chReserved, ch_size: $chSize, ch_addralign: $chAddralign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Chdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Chdr",
                    fields =
                        listOf(
                            FieldSpec("chType", 4L, 4L),
                            FieldSpec("chReserved", 4L, 4L),
                            FieldSpec("chSize", 8L, 8L),
                            FieldSpec("chAddralign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Chdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.chType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.chReserved)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.chSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.chAddralign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Chdr> = TYPE_LAYOUT
    }
}

public open class Elf32Chdr(
    public var chType: Elf32Word,
    public var chSize: Elf32Word,
    public var chAddralign: Elf32Word,
) {
    public open fun clone(): Elf32Chdr = Elf32Chdr(chType, chSize, chAddralign)

    override fun toString(): String = "Elf32_Chdr { ch_type: $chType, ch_size: $chSize, ch_addralign: $chAddralign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Chdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Chdr",
                    fields =
                        listOf(
                            FieldSpec("chType", 4L, 4L),
                            FieldSpec("chSize", 4L, 4L),
                            FieldSpec("chAddralign", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Chdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.chType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.chSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.chAddralign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Chdr> = TYPE_LAYOUT
    }
}

public open class Timex(
    public var modes: CUint,
    public var offset: CLong,
    public var freq: CLong,
    public var maxerror: CLong,
    public var esterror: CLong,
    public var status: CInt,
    public var constant: CLong,
    public var precision: CLong,
    public var tolerance: CLong,
    public var time: Timeval,
    public var tick: CLong,
    public var ppsfreq: CLong,
    public var jitter: CLong,
    public var shift: CInt,
    public var stabil: CLong,
    public var jitcnt: CLong,
    public var calcnt: CLong,
    public var errcnt: CLong,
    public var stbcnt: CLong,
    public var tai: CInt,
    public var padding: MutableList<CInt>,
) {
    public open fun clone(): Timex = Timex(modes, offset, freq, maxerror, esterror, status, constant, precision, tolerance, time.clone(), tick, ppsfreq, jitter, shift, stabil, jitcnt, calcnt, errcnt, stbcnt, tai, padding.toMutableList())

    override fun toString(): String = "timex { modes: $modes, offset: $offset, freq: $freq, maxerror: $maxerror, esterror: $esterror, status: $status, constant: $constant, precision: $precision, tolerance: $tolerance, time: $time, tick: $tick, ppsfreq: $ppsfreq, jitter: $jitter, shift: $shift, stabil: $stabil, jitcnt: $jitcnt, calcnt: $calcnt, errcnt: $errcnt, stbcnt: $stbcnt, tai: $tai, __padding: $padding }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timex",
                    fields =
                        listOf(
                            FieldSpec("modes", 4L, 4L),
                            FieldSpec("offset", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("freq", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("maxerror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("esterror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("constant", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("precision", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tolerance", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("tick", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ppsfreq", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("jitter", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shift", 4L, 4L),
                            FieldSpec("stabil", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("jitcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("calcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("errcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stbcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tai", 4L, 4L),
                            FieldSpec("padding", 44L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timex(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("offset")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("constant")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("precision")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tolerance")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 11)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.modes)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("offset"), value.offset)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq"), value.freq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror"), value.maxerror)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror"), value.esterror)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status"), value.status)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("constant"), value.constant)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("precision"), value.precision)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tolerance"), value.tolerance)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick"), value.tick)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq"), value.ppsfreq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter"), value.jitter)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift"), value.shift)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil"), value.stabil)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt"), value.jitcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt"), value.calcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt"), value.errcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt"), value.stbcnt)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai"), value.tai)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 11)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding"), value.padding)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timex> = TYPE_LAYOUT
    }
}

public open class Ntptimeval(
    public var time: Timeval,
    public var maxerror: CLong,
    public var esterror: CLong,
) {
    public open fun clone(): Ntptimeval = Ntptimeval(time.clone(), maxerror, esterror)

    override fun toString(): String = "ntptimeval { time: $time, maxerror: $maxerror, esterror: $esterror }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ntptimeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ntptimeval",
                    fields =
                        listOf(
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("maxerror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("esterror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ntptimeval(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror"), value.maxerror)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror"), value.esterror)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ntptimeval> = TYPE_LAYOUT
    }
}

// netinet/tcp.h
public open class TcpInfo(
    public var tcpiState: UByte,
    public var tcpiCaState: UByte,
    public var tcpiRetransmits: UByte,
    public var tcpiProbes: UByte,
    public var tcpiBackoff: UByte,
    public var tcpiOptions: UByte,
    /**
     * This contains the bitfields `tcpiSndWscale` and `tcpiRcvWscale`.
     * Each is 4 bits.
     */
    public var tcpiSndRcvWscale: UByte,
    /**
     * This contains the bitfields `tcpiDeliveryRateAppLimited` (1 bit) and
     * `tcpiFastopenClientFail` (2 bits).
     */
    public var tcpiDeliveryFastopenBitfields: UByte,
    public var tcpiRto: UInt,
    public var tcpiAto: UInt,
    public var tcpiSndMss: UInt,
    public var tcpiRcvMss: UInt,
    public var tcpiUnacked: UInt,
    public var tcpiSacked: UInt,
    public var tcpiLost: UInt,
    public var tcpiRetrans: UInt,
    public var tcpiFackets: UInt,
    public var tcpiLastDataSent: UInt,
    public var tcpiLastAckSent: UInt,
    public var tcpiLastDataRecv: UInt,
    public var tcpiLastAckRecv: UInt,
    public var tcpiPmtu: UInt,
    public var tcpiRcvSsthresh: UInt,
    public var tcpiRtt: UInt,
    public var tcpiRttvar: UInt,
    public var tcpiSndSsthresh: UInt,
    public var tcpiSndCwnd: UInt,
    public var tcpiAdvmss: UInt,
    public var tcpiReordering: UInt,
    public var tcpiRcvRtt: UInt,
    public var tcpiRcvSpace: UInt,
    public var tcpiTotalRetrans: UInt,
    public var tcpiPacingRate: ULong,
    public var tcpiMaxPacingRate: ULong,
    public var tcpiBytesAcked: ULong,
    public var tcpiBytesReceived: ULong,
    public var tcpiSegsOut: UInt,
    public var tcpiSegsIn: UInt,
    public var tcpiNotsentBytes: UInt,
    public var tcpiMinRtt: UInt,
    public var tcpiDataSegsIn: UInt,
    public var tcpiDataSegsOut: UInt,
    public var tcpiDeliveryRate: ULong,
    public var tcpiBusyTime: ULong,
    public var tcpiRwndLimited: ULong,
    public var tcpiSndbufLimited: ULong,
    public var tcpiDelivered: UInt,
    public var tcpiDeliveredCe: UInt,
    public var tcpiBytesSent: ULong,
    public var tcpiBytesRetrans: ULong,
    public var tcpiDsackDups: UInt,
    public var tcpiReordSeen: UInt,
    public var tcpiRcvOoopack: UInt,
    public var tcpiSndWnd: UInt,
) {
    public open fun clone(): TcpInfo = TcpInfo(tcpiState, tcpiCaState, tcpiRetransmits, tcpiProbes, tcpiBackoff, tcpiOptions, tcpiSndRcvWscale, tcpiDeliveryFastopenBitfields, tcpiRto, tcpiAto, tcpiSndMss, tcpiRcvMss, tcpiUnacked, tcpiSacked, tcpiLost, tcpiRetrans, tcpiFackets, tcpiLastDataSent, tcpiLastAckSent, tcpiLastDataRecv, tcpiLastAckRecv, tcpiPmtu, tcpiRcvSsthresh, tcpiRtt, tcpiRttvar, tcpiSndSsthresh, tcpiSndCwnd, tcpiAdvmss, tcpiReordering, tcpiRcvRtt, tcpiRcvSpace, tcpiTotalRetrans, tcpiPacingRate, tcpiMaxPacingRate, tcpiBytesAcked, tcpiBytesReceived, tcpiSegsOut, tcpiSegsIn, tcpiNotsentBytes, tcpiMinRtt, tcpiDataSegsIn, tcpiDataSegsOut, tcpiDeliveryRate, tcpiBusyTime, tcpiRwndLimited, tcpiSndbufLimited, tcpiDelivered, tcpiDeliveredCe, tcpiBytesSent, tcpiBytesRetrans, tcpiDsackDups, tcpiReordSeen, tcpiRcvOoopack, tcpiSndWnd)

    override fun toString(): String = "tcp_info { tcpi_state: $tcpiState, tcpi_ca_state: $tcpiCaState, tcpi_retransmits: $tcpiRetransmits, tcpi_probes: $tcpiProbes, tcpi_backoff: $tcpiBackoff, tcpi_options: $tcpiOptions, tcpi_snd_rcv_wscale: $tcpiSndRcvWscale, tcpi_delivery_fastopen_bitfields: $tcpiDeliveryFastopenBitfields, tcpi_rto: $tcpiRto, tcpi_ato: $tcpiAto, tcpi_snd_mss: $tcpiSndMss, tcpi_rcv_mss: $tcpiRcvMss, tcpi_unacked: $tcpiUnacked, tcpi_sacked: $tcpiSacked, tcpi_lost: $tcpiLost, tcpi_retrans: $tcpiRetrans, tcpi_fackets: $tcpiFackets, tcpi_last_data_sent: $tcpiLastDataSent, tcpi_last_ack_sent: $tcpiLastAckSent, tcpi_last_data_recv: $tcpiLastDataRecv, tcpi_last_ack_recv: $tcpiLastAckRecv, tcpi_pmtu: $tcpiPmtu, tcpi_rcv_ssthresh: $tcpiRcvSsthresh, tcpi_rtt: $tcpiRtt, tcpi_rttvar: $tcpiRttvar, tcpi_snd_ssthresh: $tcpiSndSsthresh, tcpi_snd_cwnd: $tcpiSndCwnd, tcpi_advmss: $tcpiAdvmss, tcpi_reordering: $tcpiReordering, tcpi_rcv_rtt: $tcpiRcvRtt, tcpi_rcv_space: $tcpiRcvSpace, tcpi_total_retrans: $tcpiTotalRetrans, tcpi_pacing_rate: $tcpiPacingRate, tcpi_max_pacing_rate: $tcpiMaxPacingRate, tcpi_bytes_acked: $tcpiBytesAcked, tcpi_bytes_received: $tcpiBytesReceived, tcpi_segs_out: $tcpiSegsOut, tcpi_segs_in: $tcpiSegsIn, tcpi_notsent_bytes: $tcpiNotsentBytes, tcpi_min_rtt: $tcpiMinRtt, tcpi_data_segs_in: $tcpiDataSegsIn, tcpi_data_segs_out: $tcpiDataSegsOut, tcpi_delivery_rate: $tcpiDeliveryRate, tcpi_busy_time: $tcpiBusyTime, tcpi_rwnd_limited: $tcpiRwndLimited, tcpi_sndbuf_limited: $tcpiSndbufLimited, tcpi_delivered: $tcpiDelivered, tcpi_delivered_ce: $tcpiDeliveredCe, tcpi_bytes_sent: $tcpiBytesSent, tcpi_bytes_retrans: $tcpiBytesRetrans, tcpi_dsack_dups: $tcpiDsackDups, tcpi_reord_seen: $tcpiReordSeen, tcpi_rcv_ooopack: $tcpiRcvOoopack, tcpi_snd_wnd: $tcpiSndWnd }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TcpInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TcpInfo",
                    fields =
                        listOf(
                            FieldSpec("tcpiState", 1L, 1L),
                            FieldSpec("tcpiCaState", 1L, 1L),
                            FieldSpec("tcpiRetransmits", 1L, 1L),
                            FieldSpec("tcpiProbes", 1L, 1L),
                            FieldSpec("tcpiBackoff", 1L, 1L),
                            FieldSpec("tcpiOptions", 1L, 1L),
                            FieldSpec("tcpiSndRcvWscale", 1L, 1L),
                            FieldSpec("tcpiDeliveryFastopenBitfields", 1L, 1L),
                            FieldSpec("tcpiRto", 4L, 4L),
                            FieldSpec("tcpiAto", 4L, 4L),
                            FieldSpec("tcpiSndMss", 4L, 4L),
                            FieldSpec("tcpiRcvMss", 4L, 4L),
                            FieldSpec("tcpiUnacked", 4L, 4L),
                            FieldSpec("tcpiSacked", 4L, 4L),
                            FieldSpec("tcpiLost", 4L, 4L),
                            FieldSpec("tcpiRetrans", 4L, 4L),
                            FieldSpec("tcpiFackets", 4L, 4L),
                            FieldSpec("tcpiLastDataSent", 4L, 4L),
                            FieldSpec("tcpiLastAckSent", 4L, 4L),
                            FieldSpec("tcpiLastDataRecv", 4L, 4L),
                            FieldSpec("tcpiLastAckRecv", 4L, 4L),
                            FieldSpec("tcpiPmtu", 4L, 4L),
                            FieldSpec("tcpiRcvSsthresh", 4L, 4L),
                            FieldSpec("tcpiRtt", 4L, 4L),
                            FieldSpec("tcpiRttvar", 4L, 4L),
                            FieldSpec("tcpiSndSsthresh", 4L, 4L),
                            FieldSpec("tcpiSndCwnd", 4L, 4L),
                            FieldSpec("tcpiAdvmss", 4L, 4L),
                            FieldSpec("tcpiReordering", 4L, 4L),
                            FieldSpec("tcpiRcvRtt", 4L, 4L),
                            FieldSpec("tcpiRcvSpace", 4L, 4L),
                            FieldSpec("tcpiTotalRetrans", 4L, 4L),
                            FieldSpec("tcpiPacingRate", 8L, 8L),
                            FieldSpec("tcpiMaxPacingRate", 8L, 8L),
                            FieldSpec("tcpiBytesAcked", 8L, 8L),
                            FieldSpec("tcpiBytesReceived", 8L, 8L),
                            FieldSpec("tcpiSegsOut", 4L, 4L),
                            FieldSpec("tcpiSegsIn", 4L, 4L),
                            FieldSpec("tcpiNotsentBytes", 4L, 4L),
                            FieldSpec("tcpiMinRtt", 4L, 4L),
                            FieldSpec("tcpiDataSegsIn", 4L, 4L),
                            FieldSpec("tcpiDataSegsOut", 4L, 4L),
                            FieldSpec("tcpiDeliveryRate", 8L, 8L),
                            FieldSpec("tcpiBusyTime", 8L, 8L),
                            FieldSpec("tcpiRwndLimited", 8L, 8L),
                            FieldSpec("tcpiSndbufLimited", 8L, 8L),
                            FieldSpec("tcpiDelivered", 4L, 4L),
                            FieldSpec("tcpiDeliveredCe", 4L, 4L),
                            FieldSpec("tcpiBytesSent", 8L, 8L),
                            FieldSpec("tcpiBytesRetrans", 8L, 8L),
                            FieldSpec("tcpiDsackDups", 4L, 4L),
                            FieldSpec("tcpiReordSeen", 4L, 4L),
                            FieldSpec("tcpiRcvOoopack", 4L, 4L),
                            FieldSpec("tcpiSndWnd", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TcpInfo(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U32).readNative(addr + 72L),
                        (PrimitiveLayouts.U32).readNative(addr + 76L),
                        (PrimitiveLayouts.U32).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 84L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.U32).readNative(addr + 140L),
                        (PrimitiveLayouts.U32).readNative(addr + 144L),
                        (PrimitiveLayouts.U32).readNative(addr + 148L),
                        (PrimitiveLayouts.U32).readNative(addr + 152L),
                        (PrimitiveLayouts.U32).readNative(addr + 156L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                        (PrimitiveLayouts.U32).readNative(addr + 192L),
                        (PrimitiveLayouts.U32).readNative(addr + 196L),
                        (PrimitiveLayouts.U64).readNative(addr + 200L),
                        (PrimitiveLayouts.U64).readNative(addr + 208L),
                        (PrimitiveLayouts.U32).readNative(addr + 216L),
                        (PrimitiveLayouts.U32).readNative(addr + 220L),
                        (PrimitiveLayouts.U32).readNative(addr + 224L),
                        (PrimitiveLayouts.U32).readNative(addr + 228L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.tcpiState)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.tcpiCaState)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.tcpiRetransmits)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.tcpiProbes)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.tcpiBackoff)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.tcpiOptions)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.tcpiSndRcvWscale)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.tcpiDeliveryFastopenBitfields)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tcpiRto)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tcpiAto)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.tcpiSndMss)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tcpiRcvMss)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.tcpiUnacked)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.tcpiSacked)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.tcpiLost)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.tcpiRetrans)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.tcpiFackets)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.tcpiLastDataSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.tcpiLastAckSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.tcpiLastDataRecv)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.tcpiLastAckRecv)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.tcpiPmtu)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.tcpiRcvSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.tcpiRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 72L, value.tcpiRttvar)
                    (PrimitiveLayouts.U32).writeNative(addr + 76L, value.tcpiSndSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 80L, value.tcpiSndCwnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 84L, value.tcpiAdvmss)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.tcpiReordering)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.tcpiRcvRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.tcpiRcvSpace)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.tcpiTotalRetrans)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.tcpiPacingRate)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.tcpiMaxPacingRate)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.tcpiBytesAcked)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.tcpiBytesReceived)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.tcpiSegsOut)
                    (PrimitiveLayouts.U32).writeNative(addr + 140L, value.tcpiSegsIn)
                    (PrimitiveLayouts.U32).writeNative(addr + 144L, value.tcpiNotsentBytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 148L, value.tcpiMinRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 152L, value.tcpiDataSegsIn)
                    (PrimitiveLayouts.U32).writeNative(addr + 156L, value.tcpiDataSegsOut)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.tcpiDeliveryRate)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.tcpiBusyTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.tcpiRwndLimited)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.tcpiSndbufLimited)
                    (PrimitiveLayouts.U32).writeNative(addr + 192L, value.tcpiDelivered)
                    (PrimitiveLayouts.U32).writeNative(addr + 196L, value.tcpiDeliveredCe)
                    (PrimitiveLayouts.U64).writeNative(addr + 200L, value.tcpiBytesSent)
                    (PrimitiveLayouts.U64).writeNative(addr + 208L, value.tcpiBytesRetrans)
                    (PrimitiveLayouts.U32).writeNative(addr + 216L, value.tcpiDsackDups)
                    (PrimitiveLayouts.U32).writeNative(addr + 220L, value.tcpiReordSeen)
                    (PrimitiveLayouts.U32).writeNative(addr + 224L, value.tcpiRcvOoopack)
                    (PrimitiveLayouts.U32).writeNative(addr + 228L, value.tcpiSndWnd)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpInfo> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFrsize: CUlong,
    public var fFlags: CUlong,
    public var fSpare: MutableList<CUlong>,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.toMutableList())

    override fun toString(): String = "statfs { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", ((4).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Statfs64(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fBlocks: Fsblkcnt64T,
    public var fBfree: Fsblkcnt64T,
    public var fBavail: Fsblkcnt64T,
    public var fFiles: Fsfilcnt64T,
    public var fFfree: Fsfilcnt64T,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFrsize: CUlong,
    public var fFlags: CUlong,
    public var fSpare: MutableList<CUlong>,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.toMutableList())

    override fun toString(): String = "statfs64 { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", ((4).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
    }
}

public open class Sysinfo(
    public var uptime: CUlong,
    public var loads: MutableList<CUlong>,
    public var totalram: CUlong,
    public var freeram: CUlong,
    public var sharedram: CUlong,
    public var bufferram: CUlong,
    public var totalswap: CUlong,
    public var freeswap: CUlong,
    public var procs: CUshort,
    public var pad: CUshort,
    public var totalhigh: CUlong,
    public var freehigh: CUlong,
    public var memUnit: CUint,
    public var reserved: MutableList<CChar>,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads.toMutableList(), totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, reserved.toMutableList())

    override fun toString(): String = "sysinfo { uptime: $uptime, loads: $loads, totalram: $totalram, freeram: $freeram, sharedram: $sharedram, bufferram: $bufferram, totalswap: $totalswap, freeswap: $freeswap, procs: $procs, pad: $pad, totalhigh: $totalhigh, freehigh: $freehigh, mem_unit: $memUnit, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysinfo",
                    fields =
                        listOf(
                            FieldSpec("uptime", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("loads", ((3).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("totalram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freeram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("sharedram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("bufferram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("totalswap", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freeswap", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("procs", 2L, 2L),
                            FieldSpec("pad", 2L, 2L),
                            FieldSpec("totalhigh", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freehigh", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("memUnit", 4L, 4L),
                            FieldSpec("reserved", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("loads")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sharedram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufferram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalswap")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeswap")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("procs")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalhigh")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freehigh")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memUnit")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime"), value.uptime)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("loads"), value.loads)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalram"), value.totalram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeram"), value.freeram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sharedram"), value.sharedram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufferram"), value.bufferram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalswap"), value.totalswap)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeswap"), value.freeswap)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("procs"), value.procs)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalhigh"), value.totalhigh)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freehigh"), value.freehigh)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memUnit"), value.memUnit)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
    }
}

public open class Utmpx(
    public var utType: CShort,
    public var utPad1: CShort,
    public var utPid: PidT,
    public var utLine: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utUser: MutableList<CChar>,
    public var utHost: MutableList<CChar>,
    public var utExit: ExitStatus,
    public var utSession: CLong,
    public var utPad2: CInt,
    public var utTv: Timeval,
    public var utAddrV6: MutableList<CUint>,
    public var unused: MutableList<CChar>,
) {
    public open fun clone(): Utmpx = Utmpx(utType, utPad1, utPid, utLine.toMutableList(), utId.toMutableList(), utUser.toMutableList(), utHost.toMutableList(), utExit.clone(), utSession, utPad2, utTv.clone(), utAddrV6.toMutableList(), unused.toMutableList())

    override fun toString(): String = "utmpx { ut_type: $utType, __ut_pad1: $utPad1, ut_pid: $utPid, ut_line: $utLine, ut_id: $utId, ut_user: $utUser, ut_host: $utHost, ut_exit: $utExit, ut_session: $utSession, __ut_pad2: $utPad2, ut_tv: $utTv, ut_addr_v6: $utAddrV6, __unused: $unused }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utPad1", 2L, 2L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utLine", 32L, 1L),
                            FieldSpec("utId", 4L, 1L),
                            FieldSpec("utUser", 32L, 1L),
                            FieldSpec("utHost", 256L, 1L),
                            FieldSpec("utExit", 4L, 2L),
                            FieldSpec("utSession", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("utPad2", 4L, 4L),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utAddrV6", 16L, 4L),
                            FieldSpec("unused", 20L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + 8L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).readNative(addr + 40L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + 44L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 76L).toMutableList(),
                        (ExitStatus.typeLayout()).readNative(addr + 332L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad2")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddrV6")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 20)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.utType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.utPad1)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.utPid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + 8L, value.utLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).writeNative(addr + 40L, value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + 44L, value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 76L, value.utHost)
                    (ExitStatus.typeLayout()).writeNative(addr + 332L, value.utExit)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad2"), value.utPad2)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddrV6"), value.utAddrV6)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 20)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}
