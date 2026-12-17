@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd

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
import io.github.kotlinmania.libc.unix.IFNAMSIZ
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.bsd.FsidT
import io.github.kotlinmania.libc.unix.bsd.Msghdr
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PATH_MAX
import io.github.kotlinmania.libc.unix.bsd.Sockaddr
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.InAddr
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IpcPerm
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.SiginfoT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.SigsetT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.SockaddrStorage
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.aarch64.McontextT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.aarch64.TimeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.SPECNAMELEN
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

// sys/cpuset.h
public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    public var aioOffset: OffT,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var unused1: MutableList<CInt>,
    unused2CtorArg: MutPtr,
    public var aioLioOpcode: CInt,
    public var aioReqprio: CInt,
    // unused 3 through 5 are the __aiocb_private structure
    public var unused3: CLong,
    public var unused4: CLong,
    unused5CtorArg: MutPtr,
    public var aioSigevent: Sigevent,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var unused2: MutPtr = unused2CtorArg
        internal set

    public var unused5: MutPtr = unused5CtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioOffset, aioBuf, aioNbytes, unused1.toMutableList(), unused2, aioLioOpcode, aioReqprio, unused3, unused4, unused5, aioSigevent.clone())

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_offset: $aioOffset, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, __unused1: $unused1, __unused2: $unused2, aio_lio_opcode: $aioLioOpcode, aio_reqprio: $aioReqprio, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5, aio_sigevent: $aioSigevent }"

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
                            FieldSpec("unused1", 8L, 4L),
                            FieldSpec("unused2", 8L, 8L),
                            FieldSpec("aioLioOpcode", 4L, 4L),
                            FieldSpec("aioReqprio", 4L, 4L),
                            FieldSpec("unused3", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused4", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused5", 8L, 8L),
                            FieldSpec("aioSigevent", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aiocb(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")).toMutableList(),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.aioOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.aioBuf)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes"), value.aioNbytes)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode"), value.aioLioOpcode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio"), value.aioReqprio)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aiocb> = TYPE_LAYOUT

        public operator fun invoke(
            aioFildes: CInt,
            aioOffset: OffT,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            unused1: MutableList<CInt>,
            unused2: MutPtr,
            aioLioOpcode: CInt,
            aioReqprio: CInt,
            unused3: CLong,
            unused4: CLong,
            unused5: MutPtr,
            aioSigevent: Sigevent,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioOffset = aioOffset,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                unused1 = unused1,
                unused2CtorArg = unused2,
                aioLioOpcode = aioLioOpcode,
                aioReqprio = aioReqprio,
                unused3 = unused3,
                unused4 = unused4,
                unused5CtorArg = unused5,
                aioSigevent = aioSigevent,
            )
    }
}

public open class Jail internal constructor(
    public var version: kotlin.UInt,
    pathCtorArg: MutPtr,
    hostnameCtorArg: MutPtr,
    jailnameCtorArg: MutPtr,
    public var ip4s: CUint,
    public var ip6s: CUint,
    ip4CtorArg: MutPtr,
    ip6CtorArg: MutPtr,
) {
    public var path: MutPtr = pathCtorArg
        internal set

    public var hostname: MutPtr = hostnameCtorArg
        internal set

    public var jailname: MutPtr = jailnameCtorArg
        internal set

    public var ip4: MutPtr = ip4CtorArg
        internal set

    public var ip6: MutPtr = ip6CtorArg
        internal set

    public open fun clone(): Jail = Jail(version, path, hostname, jailname, ip4s, ip6s, ip4, ip6)

    override fun toString(): String = "jail { version: $version, path: $path, hostname: $hostname, jailname: $jailname, ip4s: $ip4s, ip6s: $ip6s, ip4: $ip4, ip6: $ip6 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Jail> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Jail",
                    fields =
                        listOf(
                            FieldSpec("version", 4L, 4L),
                            FieldSpec("path", 8L, 8L),
                            FieldSpec("hostname", 8L, 8L),
                            FieldSpec("jailname", 8L, 8L),
                            FieldSpec("ip4s", 4L, 4L),
                            FieldSpec("ip6s", 4L, 4L),
                            FieldSpec("ip4", 8L, 8L),
                            FieldSpec("ip6", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Jail(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 36L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.version)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.path)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.hostname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.jailname)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 32L, value.ip4s)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 36L, value.ip6s)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.ip4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.ip6)
                },
            )

        public fun typeLayout(): StructTypeLayout<Jail> = TYPE_LAYOUT

        public operator fun invoke(
            version: kotlin.UInt,
            path: MutPtr,
            hostname: MutPtr,
            jailname: MutPtr,
            ip4s: CUint,
            ip6s: CUint,
            ip4: MutPtr,
            ip6: MutPtr,
        ): Jail =
            Jail(
                version = version,
                pathCtorArg = path,
                hostnameCtorArg = hostname,
                jailnameCtorArg = jailname,
                ip4s = ip4s,
                ip6s = ip6s,
                ip4CtorArg = ip4,
                ip6CtorArg = ip6,
            )
    }
}

public open class Statvfs(
    public var fBavail: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBlocks: FsblkcntT,
    public var fFavail: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFiles: FsfilcntT,
    public var fBsize: CUlong,
    public var fFlag: CUlong,
    public var fFrsize: CUlong,
    public var fFsid: CUlong,
    public var fNamemax: CUlong,
) {
    public open fun clone(): Statvfs = Statvfs(fBavail, fBfree, fBlocks, fFavail, fFfree, fFiles, fBsize, fFlag, fFrsize, fFsid, fNamemax)

    override fun toString(): String = "statvfs { f_bavail: $fBavail, f_bfree: $fBfree, f_blocks: $fBlocks, f_favail: $fFavail, f_ffree: $fFfree, f_files: $fFiles, f_bsize: $fBsize, f_flag: $fFlag, f_frsize: $fFrsize, f_fsid: $fFsid, f_namemax: $fNamemax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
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
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fFavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

// internal structure has changed over time
public open class Sem(
    public var data: UIntArray,
) {
    public open fun clone(): Sem = Sem(data.copyOf())

    override fun toString(): String = "_sem { data: ${data.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sem> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sem",
                    fields =
                        listOf(
                            FieldSpec("data", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sem(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sem> = TYPE_LAYOUT
    }
}

public open class Sembuf(
    public var semNum: CUshort,
    public var semOp: CShort,
    public var semFlg: CShort,
) {
    public open fun clone(): Sembuf = Sembuf(semNum, semOp, semFlg)

    override fun toString(): String = "sembuf { sem_num: $semNum, sem_op: $semOp, sem_flg: $semFlg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sembuf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sembuf",
                    fields =
                        listOf(
                            FieldSpec("semNum", 2L, 2L),
                            FieldSpec("semOp", 2L, 2L),
                            FieldSpec("semFlg", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sembuf(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.semNum)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.semOp)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.semFlg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sembuf> = TYPE_LAYOUT
    }
}

public open class InputEvent(
    public var time: Timeval,
    public var type: UShort,
    public var code: UShort,
    public var value: Int,
) {
    public open fun clone(): InputEvent = InputEvent(time.clone(), type, code, value)

    override fun toString(): String = "input_event { time: $time, type_: $type, code: $code, value: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputEvent",
                    fields =
                        listOf(
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputEvent(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type"), value.type)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code"), value.code)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputEvent> = TYPE_LAYOUT
    }
}

public open class InputAbsinfo(
    public var value: Int,
    public var minimum: Int,
    public var maximum: Int,
    public var fuzz: Int,
    public var flat: Int,
    public var resolution: Int,
) {
    public open fun clone(): InputAbsinfo = InputAbsinfo(value, minimum, maximum, fuzz, flat, resolution)

    override fun toString(): String = "input_absinfo { value: $value, minimum: $minimum, maximum: $maximum, fuzz: $fuzz, flat: $flat, resolution: $resolution }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputAbsinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputAbsinfo",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                            FieldSpec("minimum", 4L, 4L),
                            FieldSpec("maximum", 4L, 4L),
                            FieldSpec("fuzz", 4L, 4L),
                            FieldSpec("flat", 4L, 4L),
                            FieldSpec("resolution", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputAbsinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.value)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.minimum)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.maximum)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.fuzz)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.flat)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.resolution)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputAbsinfo> = TYPE_LAYOUT
    }
}

public open class MsqidDs internal constructor(
    public var msgPerm: IpcPerm,
    unused1CtorArg: MutPtr,
    unused2CtorArg: MutPtr,
    public var msgCbytes: MsglenT,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var msgStime: TimeT,
    public var msgRtime: TimeT,
    public var msgCtime: TimeT,
) {
    public var unused1: MutPtr = unused1CtorArg
        internal set

    public var unused2: MutPtr = unused2CtorArg
        internal set

    public open fun clone(): MsqidDs = MsqidDs(msgPerm.clone(), unused1, unused2, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, msgStime, msgRtime, msgCtime)

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, __unused1: $unused1, __unused2: $unused2, msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, msg_stime: $msgStime, msg_rtime: $msgRtime, msg_ctime: $msgCtime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                            FieldSpec("msgCbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQnum", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("msgCtime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT

        public operator fun invoke(
            msgPerm: IpcPerm,
            unused1: MutPtr,
            unused2: MutPtr,
            msgCbytes: MsglenT,
            msgQnum: MsgqnumT,
            msgQbytes: MsglenT,
            msgLspid: PidT,
            msgLrpid: PidT,
            msgStime: TimeT,
            msgRtime: TimeT,
            msgCtime: TimeT,
        ): MsqidDs =
            MsqidDs(
                msgPerm = msgPerm,
                unused1CtorArg = unused1,
                unused2CtorArg = unused2,
                msgCbytes = msgCbytes,
                msgQnum = msgQnum,
                msgQbytes = msgQbytes,
                msgLspid = msgLspid,
                msgLrpid = msgLrpid,
                msgStime = msgStime,
                msgRtime = msgRtime,
                msgCtime = msgCtime,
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

public open class Mmsghdr(
    public var msgHdr: Msghdr,
    public var msgLen: SsizeT,
) {
    public open fun clone(): Mmsghdr = Mmsghdr(msgHdr.clone(), msgLen)

    override fun toString(): String = "mmsghdr { msg_hdr: $msgHdr, msg_len: $msgLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mmsghdr",
                    fields =
                        listOf(
                            FieldSpec("msgHdr", Msghdr.typeLayout().sizeBytes, Msghdr.typeLayout().alignBytes),
                            FieldSpec("msgLen", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mmsghdr(
                        (Msghdr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgHdr")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLen")),
                    )
                },
                { addr, value ->
                    (Msghdr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgHdr"), value.msgHdr)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLen"), value.msgLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mmsghdr> = TYPE_LAYOUT
    }
}

public open class Sockcred(
    public var scUid: UidT,
    public var scEuid: UidT,
    public var scGid: GidT,
    public var scEgid: GidT,
    public var scNgroups: CInt,
    public var scGroups: UIntArray,
) {
    public open fun clone(): Sockcred = Sockcred(scUid, scEuid, scGid, scEgid, scNgroups, scGroups.copyOf())

    override fun toString(): String = "sockcred { sc_uid: $scUid, sc_euid: $scEuid, sc_gid: $scGid, sc_egid: $scEgid, sc_ngroups: $scNgroups, sc_groups: ${scGroups.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockcred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockcred",
                    fields =
                        listOf(
                            FieldSpec("scUid", 4L, 4L),
                            FieldSpec("scEuid", 4L, 4L),
                            FieldSpec("scGid", 4L, 4L),
                            FieldSpec("scEgid", 4L, 4L),
                            FieldSpec("scNgroups", 4L, 4L),
                            FieldSpec("scGroups", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockcred(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uIntArray(1)).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.scUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.scEuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.scGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.scEgid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.scNgroups)
                    (PrimitiveArrayLayouts.uIntArray(1)).writeNative(addr + 20L, value.scGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockcred> = TYPE_LAYOUT
    }
}

public open class PtraceVmEntry internal constructor(
    public var pveEntry: CInt,
    public var pveTimestamp: CInt,
    public var pveStart: CUlong,
    public var pveEnd: CUlong,
    public var pveOffset: CUlong,
    public var pveProt: CUint,
    public var pvePathlen: CUint,
    public var pveFileid: CLong,
    public var pveFsid: kotlin.UInt,
    pvePathCtorArg: MutPtr,
) {
    public var pvePath: MutPtr = pvePathCtorArg
        internal set

    public open fun clone(): PtraceVmEntry = PtraceVmEntry(pveEntry, pveTimestamp, pveStart, pveEnd, pveOffset, pveProt, pvePathlen, pveFileid, pveFsid, pvePath)

    override fun toString(): String = "ptrace_vm_entry { pve_entry: $pveEntry, pve_timestamp: $pveTimestamp, pve_start: $pveStart, pve_end: $pveEnd, pve_offset: $pveOffset, pve_prot: $pveProt, pve_pathlen: $pvePathlen, pve_fileid: $pveFileid, pve_fsid: $pveFsid, pve_path: $pvePath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceVmEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceVmEntry",
                    fields =
                        listOf(
                            FieldSpec("pveEntry", 4L, 4L),
                            FieldSpec("pveTimestamp", 4L, 4L),
                            FieldSpec("pveStart", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pveEnd", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pveOffset", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pveProt", 4L, 4L),
                            FieldSpec("pvePathlen", 4L, 4L),
                            FieldSpec("pveFileid", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pveFsid", 4L, 4L),
                            FieldSpec("pvePath", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceVmEntry(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveStart")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveEnd")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveOffset")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveProt")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pvePathlen")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveFileid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveFsid")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pvePath")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.pveEntry)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.pveTimestamp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveStart"), value.pveStart)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveEnd"), value.pveEnd)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveOffset"), value.pveOffset)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveProt"), value.pveProt)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pvePathlen"), value.pvePathlen)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveFileid"), value.pveFileid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pveFsid"), value.pveFsid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pvePath"), value.pvePath)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceVmEntry> = TYPE_LAYOUT

        public operator fun invoke(
            pveEntry: CInt,
            pveTimestamp: CInt,
            pveStart: CUlong,
            pveEnd: CUlong,
            pveOffset: CUlong,
            pveProt: CUint,
            pvePathlen: CUint,
            pveFileid: CLong,
            pveFsid: kotlin.UInt,
            pvePath: MutPtr,
        ): PtraceVmEntry =
            PtraceVmEntry(
                pveEntry = pveEntry,
                pveTimestamp = pveTimestamp,
                pveStart = pveStart,
                pveEnd = pveEnd,
                pveOffset = pveOffset,
                pveProt = pveProt,
                pvePathlen = pvePathlen,
                pveFileid = pveFileid,
                pveFsid = pveFsid,
                pvePathCtorArg = pvePath,
            )
    }
}

public open class PtraceLwpinfo(
    public var plLwpid: LwpidT,
    public var plEvent: CInt,
    public var plFlags: CInt,
    public var plSigmask: SigsetT,
    public var plSiglist: SigsetT,
    public var plSiginfo: SiginfoT,
    public var plTdname: MutableList<CChar>,
    public var plChildPid: PidT,
    public var plSyscallCode: CUint,
    public var plSyscallNarg: CUint,
) {
    public open fun clone(): PtraceLwpinfo = PtraceLwpinfo(plLwpid, plEvent, plFlags, plSigmask.clone(), plSiglist.clone(), plSiginfo.clone(), plTdname.toMutableList(), plChildPid, plSyscallCode, plSyscallNarg)

    override fun toString(): String = "ptrace_lwpinfo { pl_lwpid: $plLwpid, pl_event: $plEvent, pl_flags: $plFlags, pl_sigmask: $plSigmask, pl_siglist: $plSiglist, pl_siginfo: $plSiginfo, pl_tdname: $plTdname, pl_child_pid: $plChildPid, pl_syscall_code: $plSyscallCode, pl_syscall_narg: $plSyscallNarg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceLwpinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceLwpinfo",
                    fields =
                        listOf(
                            FieldSpec("plLwpid", 4L, 4L),
                            FieldSpec("plEvent", 4L, 4L),
                            FieldSpec("plFlags", 4L, 4L),
                            FieldSpec("plSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("plSiglist", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("plSiginfo", SiginfoT.typeLayout().sizeBytes, SiginfoT.typeLayout().alignBytes),
                            FieldSpec("plTdname", ((MAXCOMLEN + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("plChildPid", 4L, 4L),
                            FieldSpec("plSyscallCode", 4L, 4L),
                            FieldSpec("plSyscallNarg", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceLwpinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSigmask")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSiglist")),
                        (SiginfoT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSiginfo")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (MAXCOMLEN + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plTdname")).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plChildPid")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSyscallCode")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSyscallNarg")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.plLwpid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.plEvent)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.plFlags)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSigmask"), value.plSigmask)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSiglist"), value.plSiglist)
                    (SiginfoT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSiginfo"), value.plSiginfo)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (MAXCOMLEN + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plTdname"), value.plTdname)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plChildPid"), value.plChildPid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSyscallCode"), value.plSyscallCode)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("plSyscallNarg"), value.plSyscallNarg)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceLwpinfo> = TYPE_LAYOUT
    }
}

public open class PtraceScRet(
    public var srRetval: LongArray,
    public var srError: CInt,
) {
    public open fun clone(): PtraceScRet = PtraceScRet(srRetval.copyOf(), srError)

    override fun toString(): String = "ptrace_sc_ret { sr_retval: ${srRetval.asList()}, sr_error: $srError }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceScRet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceScRet",
                    fields =
                        listOf(
                            FieldSpec("srRetval", 16L, 8L),
                            FieldSpec("srError", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceScRet(
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr, value.srRetval)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.srError)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceScRet> = TYPE_LAYOUT
    }
}

public open class PtraceCoredump(
    public var pcFd: CInt,
    public var pcFlags: kotlin.UInt,
    public var pcLimit: OffT,
) {
    public open fun clone(): PtraceCoredump = PtraceCoredump(pcFd, pcFlags, pcLimit)

    override fun toString(): String = "ptrace_coredump { pc_fd: $pcFd, pc_flags: $pcFlags, pc_limit: $pcLimit }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceCoredump> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceCoredump",
                    fields =
                        listOf(
                            FieldSpec("pcFd", 4L, 4L),
                            FieldSpec("pcFlags", 4L, 4L),
                            FieldSpec("pcLimit", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceCoredump(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.pcFd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pcFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.pcLimit)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceCoredump> = TYPE_LAYOUT
    }
}

public open class PtraceScRemote internal constructor(
    public var pscrRet: PtraceScRet,
    public var pscrSyscall: CUint,
    public var pscrNargs: CUint,
    pscrArgsCtorArg: MutPtr,
) {
    public var pscrArgs: MutPtr = pscrArgsCtorArg
        internal set

    public open fun clone(): PtraceScRemote = PtraceScRemote(pscrRet, pscrSyscall, pscrNargs, pscrArgs)

    override fun toString(): String = "ptrace_sc_remote { pscr_ret: $pscrRet, pscr_syscall: $pscrSyscall, pscr_nargs: $pscrNargs, pscr_args: $pscrArgs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceScRemote> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceScRemote",
                    fields =
                        listOf(
                            FieldSpec("pscrRet", 24L, 8L),
                            FieldSpec("pscrSyscall", 4L, 4L),
                            FieldSpec("pscrNargs", 4L, 4L),
                            FieldSpec("pscrArgs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceScRemote(
                        (PtraceScRet.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 28L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PtraceScRet.typeLayout()).writeNative(addr, value.pscrRet)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 24L, value.pscrSyscall)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 28L, value.pscrNargs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.pscrArgs)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceScRemote> = TYPE_LAYOUT

        public operator fun invoke(
            pscrRet: PtraceScRet,
            pscrSyscall: CUint,
            pscrNargs: CUint,
            pscrArgs: MutPtr,
        ): PtraceScRemote =
            PtraceScRemote(
                pscrRet = pscrRet,
                pscrSyscall = pscrSyscall,
                pscrNargs = pscrNargs,
                pscrArgsCtorArg = pscrArgs,
            )
    }
}

public open class CpusetT(
    public var bits: MutableList<CLong>,
) {
    public open fun clone(): CpusetT = CpusetT(bits.toMutableList())

    override fun toString(): String = "cpuset_t { __bits: $bits }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpusetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpusetT",
                    fields =
                        listOf(
                            FieldSpec("bits", ((16).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpusetT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bits")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bits"), value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpusetT> = TYPE_LAYOUT
    }
}

public open class CapRightsT(
    public var crRights: ULongArray,
) {
    public open fun clone(): CapRightsT = CapRightsT(crRights.copyOf())

    override fun toString(): String = "cap_rights_t { cr_rights: ${crRights.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CapRightsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CapRightsT",
                    fields =
                        listOf(
                            FieldSpec("crRights", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CapRightsT(
                        (PrimitiveArrayLayouts.uLongArray(2)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(2)).writeNative(addr, value.crRights)
                },
            )

        public fun typeLayout(): StructTypeLayout<CapRightsT> = TYPE_LAYOUT
    }
}

public open class Umutex(
    public var mOwner: LwpidT,
    public var mFlags: kotlin.UInt,
    public var mCeilings: UIntArray,
    public var mRbLink: UintptrT,
    public var mSpare: UIntArray,
) {
    public open fun clone(): Umutex = Umutex(mOwner, mFlags, mCeilings.copyOf(), mRbLink, mSpare.copyOf())

    override fun toString(): String = "umutex { m_owner: $mOwner, m_flags: $mFlags, m_ceilings: ${mCeilings.asList()}, m_rb_link: $mRbLink, m_spare: ${mSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Umutex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Umutex",
                    fields =
                        listOf(
                            FieldSpec("mOwner", 4L, 4L),
                            FieldSpec("mFlags", 4L, 4L),
                            FieldSpec("mCeilings", 8L, 4L),
                            FieldSpec("mRbLink", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("mSpare", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Umutex(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mRbLink")),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.mOwner)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.mFlags)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 8L, value.mCeilings)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mRbLink"), value.mRbLink)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mSpare"), value.mSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Umutex> = TYPE_LAYOUT
    }
}

public open class Ucond(
    public var cHasWaiters: kotlin.UInt,
    public var cFlags: kotlin.UInt,
    public var cClockid: kotlin.UInt,
    public var cSpare: UIntArray,
) {
    public open fun clone(): Ucond = Ucond(cHasWaiters, cFlags, cClockid, cSpare.copyOf())

    override fun toString(): String = "ucond { c_has_waiters: $cHasWaiters, c_flags: $cFlags, c_clockid: $cClockid, c_spare: ${cSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ucond> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ucond",
                    fields =
                        listOf(
                            FieldSpec("cHasWaiters", 4L, 4L),
                            FieldSpec("cFlags", 4L, 4L),
                            FieldSpec("cClockid", 4L, 4L),
                            FieldSpec("cSpare", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ucond(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uIntArray(1)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cHasWaiters)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cClockid)
                    (PrimitiveArrayLayouts.uIntArray(1)).writeNative(addr + 12L, value.cSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ucond> = TYPE_LAYOUT
    }
}

public open class Uuid(
    public var timeLow: kotlin.UInt,
    public var timeMid: kotlin.UShort,
    public var timeHiAndVersion: kotlin.UShort,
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
                            FieldSpec("node", ((UUID_NODE_LEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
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
                        (PrimitiveArrayLayouts.uByteArray(UUID_NODE_LEN.toIndex())).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.timeLow)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.timeMid)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.timeHiAndVersion)
                    (PrimitiveLayouts.U8).writeNative(addr + 8L, value.clockSeqHiAndReserved)
                    (PrimitiveLayouts.U8).writeNative(addr + 9L, value.clockSeqLow)
                    (PrimitiveArrayLayouts.uByteArray(UUID_NODE_LEN.toIndex())).writeNative(addr + 10L, value.node)
                },
            )

        public fun typeLayout(): StructTypeLayout<Uuid> = TYPE_LAYOUT
    }
}

public open class CAnonymousPthreadSpinlock(
    public var sClock: Umutex,
) {
    public open fun clone(): CAnonymousPthreadSpinlock = CAnonymousPthreadSpinlock(sClock)

    override fun toString(): String = "__c_anonymous_pthread_spinlock { s_clock: $sClock }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPthreadSpinlock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPthreadSpinlock",
                    fields =
                        listOf(
                            FieldSpec("sClock", Umutex.typeLayout().sizeBytes, Umutex.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPthreadSpinlock(
                        (Umutex.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sClock")),
                    )
                },
                { addr, value ->
                    (Umutex.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sClock"), value.sClock)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPthreadSpinlock> = TYPE_LAYOUT
    }
}

public open class CAnonymousPthreadBarrierattr(
    public var pshared: CInt,
) {
    public open fun clone(): CAnonymousPthreadBarrierattr = CAnonymousPthreadBarrierattr(pshared)

    override fun toString(): String = "__c_anonymous_pthread_barrierattr { pshared: $pshared }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPthreadBarrierattr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPthreadBarrierattr",
                    fields =
                        listOf(
                            FieldSpec("pshared", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPthreadBarrierattr(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.pshared)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPthreadBarrierattr> = TYPE_LAYOUT
    }
}

public open class CAnonymousPthreadBarrier(
    public var bLock: Umutex,
    public var bCv: Ucond,
    public var bCycle: Long,
    public var bCount: CInt,
    public var bWaiters: CInt,
    public var bRefcount: CInt,
    public var bDestroying: CInt,
) {
    public open fun clone(): CAnonymousPthreadBarrier = CAnonymousPthreadBarrier(bLock, bCv, bCycle, bCount, bWaiters, bRefcount, bDestroying)

    override fun toString(): String = "__c_anonymous_pthread_barrier { b_lock: $bLock, b_cv: $bCv, b_cycle: $bCycle, b_count: $bCount, b_waiters: $bWaiters, b_refcount: $bRefcount, b_destroying: $bDestroying }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPthreadBarrier> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPthreadBarrier",
                    fields =
                        listOf(
                            FieldSpec("bLock", Umutex.typeLayout().sizeBytes, Umutex.typeLayout().alignBytes),
                            FieldSpec("bCv", 16L, 4L),
                            FieldSpec("bCycle", 8L, 8L),
                            FieldSpec("bCount", 4L, 4L),
                            FieldSpec("bWaiters", 4L, 4L),
                            FieldSpec("bRefcount", 4L, 4L),
                            FieldSpec("bDestroying", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPthreadBarrier(
                        (Umutex.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bLock")),
                        (Ucond.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bCv")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bCycle")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bCount")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bWaiters")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bRefcount")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bDestroying")),
                    )
                },
                { addr, value ->
                    (Umutex.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bLock"), value.bLock)
                    (Ucond.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bCv"), value.bCv)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bCycle"), value.bCycle)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bCount"), value.bCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bWaiters"), value.bWaiters)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bRefcount"), value.bRefcount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bDestroying"), value.bDestroying)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPthreadBarrier> = TYPE_LAYOUT
    }
}

public open class KinfoVmentry(
    public var kveStructsize: CInt,
    public var kveType: CInt,
    public var kveStart: kotlin.ULong,
    public var kveEnd: kotlin.ULong,
    public var kveOffset: kotlin.ULong,
    public var kveVnFileid: kotlin.ULong,
    public var kveVnFsidFreebsd11: kotlin.UInt,
    public var kveVnFsid: kotlin.UInt,
    public var kveFlags: CInt,
    public var kveResident: CInt,
    public var kvePrivateResident: CInt,
    public var kveProtection: CInt,
    public var kveRefCount: CInt,
    public var kveShadowCount: CInt,
    public var kveVnType: CInt,
    public var kveVnSize: kotlin.ULong,
    public var kveVnRdevFreebsd11: kotlin.UInt,
    public var kveVnRdev: kotlin.UInt,
    public var kveVnMode: kotlin.UShort,
    public var kveStatus: kotlin.UShort,
    public var kveIsSpare: MutableList<CInt>,
    public var kvePath: List<MutableList<CChar>>,
) {
    public open fun clone(): KinfoVmentry = KinfoVmentry(kveStructsize, kveType, kveStart, kveEnd, kveOffset, kveVnFileid, kveVnFsidFreebsd11, kveVnFsid, kveFlags, kveResident, kvePrivateResident, kveProtection, kveRefCount, kveShadowCount, kveVnType, kveVnSize, kveVnRdevFreebsd11, kveVnRdev, kveVnMode, kveStatus, kveIsSpare.toMutableList(), kvePath)

    override fun toString(): String = "kinfo_vmentry { kve_structsize: $kveStructsize, kve_type: $kveType, kve_start: $kveStart, kve_end: $kveEnd, kve_offset: $kveOffset, kve_vn_fileid: $kveVnFileid, kve_vn_fsid_freebsd11: $kveVnFsidFreebsd11, kve_vn_fsid: $kveVnFsid, kve_flags: $kveFlags, kve_resident: $kveResident, kve_private_resident: $kvePrivateResident, kve_protection: $kveProtection, kve_ref_count: $kveRefCount, kve_shadow_count: $kveShadowCount, kve_vn_type: $kveVnType, kve_vn_size: $kveVnSize, kve_vn_rdev_freebsd11: $kveVnRdevFreebsd11, kve_vn_rdev: $kveVnRdev, kve_vn_mode: $kveVnMode, kve_status: $kveStatus, _kve_is_spare: $kveIsSpare, kve_path: $kvePath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoVmentry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoVmentry",
                    fields =
                        listOf(
                            FieldSpec("kveStructsize", 4L, 4L),
                            FieldSpec("kveType", 4L, 4L),
                            FieldSpec("kveStart", 8L, 8L),
                            FieldSpec("kveEnd", 8L, 8L),
                            FieldSpec("kveOffset", 8L, 8L),
                            FieldSpec("kveVnFileid", 8L, 8L),
                            FieldSpec("kveVnFsidFreebsd11", 4L, 4L),
                            FieldSpec("kveVnFsid", 4L, 4L),
                            FieldSpec("kveFlags", 4L, 4L),
                            FieldSpec("kveResident", 4L, 4L),
                            FieldSpec("kvePrivateResident", 4L, 4L),
                            FieldSpec("kveProtection", 4L, 4L),
                            FieldSpec("kveRefCount", 4L, 4L),
                            FieldSpec("kveShadowCount", 4L, 4L),
                            FieldSpec("kveVnType", 4L, 4L),
                            FieldSpec("kveVnSize", 8L, 8L),
                            FieldSpec("kveVnRdevFreebsd11", 4L, 4L),
                            FieldSpec("kveVnRdev", 4L, 4L),
                            FieldSpec("kveVnMode", 2L, 2L),
                            FieldSpec("kveStatus", 2L, 2L),
                            FieldSpec("kveIsSpare", 32L, 4L),
                            FieldSpec("kvePath", 1024L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoVmentry(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 48L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 52L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 56L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 60L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 64L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 68L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U16).readNative(addr + 96L),
                        (PrimitiveLayouts.U16).readNative(addr + 98L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 8)).readNative(addr + 100L).toMutableList(),
                        (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32), 32)).readNative(addr + 132L).map { it.toMutableList() },
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.kveStructsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.kveType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.kveStart)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.kveEnd)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.kveOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.kveVnFileid)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.kveVnFsidFreebsd11)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.kveVnFsid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 48L, value.kveFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 52L, value.kveResident)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 56L, value.kvePrivateResident)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 60L, value.kveProtection)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 64L, value.kveRefCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 68L, value.kveShadowCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 72L, value.kveVnType)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.kveVnSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.kveVnRdevFreebsd11)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.kveVnRdev)
                    (PrimitiveLayouts.U16).writeNative(addr + 96L, value.kveVnMode)
                    (PrimitiveLayouts.U16).writeNative(addr + 98L, value.kveStatus)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 8)).writeNative(addr + 100L, value.kveIsSpare)
                    (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32), 32)).writeNative(addr + 132L, value.kvePath)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoVmentry> = TYPE_LAYOUT
    }
}

public open class CAnonymousFilestat internal constructor(
    stqeNextCtorArg: MutPtr,
) {
    public var stqeNext: MutPtr = stqeNextCtorArg
        internal set

    public open fun clone(): CAnonymousFilestat = CAnonymousFilestat(stqeNext)

    override fun toString(): String = "__c_anonymous_filestat { stqe_next: $stqeNext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousFilestat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousFilestat",
                    fields =
                        listOf(
                            FieldSpec("stqeNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousFilestat(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.stqeNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousFilestat> = TYPE_LAYOUT

        public operator fun invoke(
            stqeNext: MutPtr,
        ): CAnonymousFilestat =
            CAnonymousFilestat(
                stqeNextCtorArg = stqeNext,
            )
    }
}

public open class Filestat internal constructor(
    public var fsType: CInt,
    public var fsFlags: CInt,
    public var fsFflags: CInt,
    public var fsUflags: CInt,
    public var fsFd: CInt,
    public var fsRefCount: CInt,
    public var fsOffset: OffT,
    fsTypedepCtorArg: MutPtr,
    fsPathCtorArg: MutPtr,
    public var next: CAnonymousFilestat,
    public var fsCapRights: CapRightsT,
) {
    public var fsTypedep: MutPtr = fsTypedepCtorArg
        internal set

    public var fsPath: MutPtr = fsPathCtorArg
        internal set

    public open fun clone(): Filestat = Filestat(fsType, fsFlags, fsFflags, fsUflags, fsFd, fsRefCount, fsOffset, fsTypedep, fsPath, next, fsCapRights)

    override fun toString(): String = "filestat { fs_type: $fsType, fs_flags: $fsFlags, fs_fflags: $fsFflags, fs_uflags: $fsUflags, fs_fd: $fsFd, fs_ref_count: $fsRefCount, fs_offset: $fsOffset, fs_typedep: $fsTypedep, fs_path: $fsPath, next: $next, fs_cap_rights: $fsCapRights }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Filestat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Filestat",
                    fields =
                        listOf(
                            FieldSpec("fsType", 4L, 4L),
                            FieldSpec("fsFlags", 4L, 4L),
                            FieldSpec("fsFflags", 4L, 4L),
                            FieldSpec("fsUflags", 4L, 4L),
                            FieldSpec("fsFd", 4L, 4L),
                            FieldSpec("fsRefCount", 4L, 4L),
                            FieldSpec("fsOffset", 8L, 8L),
                            FieldSpec("fsTypedep", 8L, 8L),
                            FieldSpec("fsPath", 8L, 8L),
                            FieldSpec("next", 8L, 8L),
                            FieldSpec("fsCapRights", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Filestat(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (CAnonymousFilestat.typeLayout()).readNative(addr + 48L),
                        (CapRightsT.typeLayout()).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.fsType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.fsFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.fsFflags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.fsUflags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.fsFd)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.fsRefCount)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.fsOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.fsTypedep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.fsPath)
                    (CAnonymousFilestat.typeLayout()).writeNative(addr + 48L, value.next)
                    (CapRightsT.typeLayout()).writeNative(addr + 56L, value.fsCapRights)
                },
            )

        public fun typeLayout(): StructTypeLayout<Filestat> = TYPE_LAYOUT

        public operator fun invoke(
            fsType: CInt,
            fsFlags: CInt,
            fsFflags: CInt,
            fsUflags: CInt,
            fsFd: CInt,
            fsRefCount: CInt,
            fsOffset: OffT,
            fsTypedep: MutPtr,
            fsPath: MutPtr,
            next: CAnonymousFilestat,
            fsCapRights: CapRightsT,
        ): Filestat =
            Filestat(
                fsType = fsType,
                fsFlags = fsFlags,
                fsFflags = fsFflags,
                fsUflags = fsUflags,
                fsFd = fsFd,
                fsRefCount = fsRefCount,
                fsOffset = fsOffset,
                fsTypedepCtorArg = fsTypedep,
                fsPathCtorArg = fsPath,
                next = next,
                fsCapRights = fsCapRights,
            )
    }
}

public open class FilestatList internal constructor(
    stqhFirstCtorArg: MutPtr,
    stqhLastCtorArg: MutPtr,
) {
    public var stqhFirst: MutPtr = stqhFirstCtorArg
        internal set

    public var stqhLast: MutPtr = stqhLastCtorArg
        internal set

    public open fun clone(): FilestatList = FilestatList(stqhFirst, stqhLast)

    override fun toString(): String = "filestat_list { stqh_first: $stqhFirst, stqh_last: $stqhLast }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FilestatList> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FilestatList",
                    fields =
                        listOf(
                            FieldSpec("stqhFirst", 8L, 8L),
                            FieldSpec("stqhLast", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FilestatList(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.stqhFirst)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.stqhLast)
                },
            )

        public fun typeLayout(): StructTypeLayout<FilestatList> = TYPE_LAYOUT

        public operator fun invoke(
            stqhFirst: MutPtr,
            stqhLast: MutPtr,
        ): FilestatList =
            FilestatList(
                stqhFirstCtorArg = stqhFirst,
                stqhLastCtorArg = stqhLast,
            )
    }
}

public open class Procstat internal constructor(
    public var tpe: CInt,
    public var kd: UintptrT,
    vmentriesCtorArg: MutPtr,
    filesCtorArg: MutPtr,
    argvCtorArg: MutPtr,
    envvCtorArg: MutPtr,
    public var core: UintptrT,
) {
    public var vmentries: MutPtr = vmentriesCtorArg
        internal set

    public var files: MutPtr = filesCtorArg
        internal set

    public var argv: MutPtr = argvCtorArg
        internal set

    public var envv: MutPtr = envvCtorArg
        internal set

    public open fun clone(): Procstat = Procstat(tpe, kd, vmentries, files, argv, envv, core)

    override fun toString(): String = "procstat { tpe: $tpe, kd: $kd, vmentries: $vmentries, files: $files, argv: $argv, envv: $envv, core: $core }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Procstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Procstat",
                    fields =
                        listOf(
                            FieldSpec("tpe", 4L, 4L),
                            FieldSpec("kd", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("vmentries", 8L, 8L),
                            FieldSpec("files", 8L, 8L),
                            FieldSpec("argv", 8L, 8L),
                            FieldSpec("envv", 8L, 8L),
                            FieldSpec("core", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Procstat(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kd")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmentries")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("files")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("argv")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("envv")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("core")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.tpe)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kd"), value.kd)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vmentries"), value.vmentries)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("files"), value.files)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("argv"), value.argv)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("envv"), value.envv)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("core"), value.core)
                },
            )

        public fun typeLayout(): StructTypeLayout<Procstat> = TYPE_LAYOUT

        public operator fun invoke(
            tpe: CInt,
            kd: UintptrT,
            vmentries: MutPtr,
            files: MutPtr,
            argv: MutPtr,
            envv: MutPtr,
            core: UintptrT,
        ): Procstat =
            Procstat(
                tpe = tpe,
                kd = kd,
                vmentriesCtorArg = vmentries,
                filesCtorArg = files,
                argvCtorArg = argv,
                envvCtorArg = envv,
                core = core,
            )
    }
}

public open class Itimerspec(
    public var itInterval: Timespec,
    public var itValue: Timespec,
) {
    public open fun clone(): Itimerspec = Itimerspec(itInterval.clone(), itValue.clone())

    override fun toString(): String = "itimerspec { it_interval: $itInterval, it_value: $itValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerspec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerspec",
                    fields =
                        listOf(
                            FieldSpec("itInterval", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("itValue", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerspec(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval"), value.itInterval)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue"), value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerspec> = TYPE_LAYOUT
    }
}

public open class CAnonymousTimer(
    public var priv: MutableList<CInt>,
) {
    public open fun clone(): CAnonymousTimer = CAnonymousTimer(priv.toMutableList())

    override fun toString(): String = "__c_anonymous__timer { _priv: $priv }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousTimer> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousTimer",
                    fields =
                        listOf(
                            FieldSpec("priv", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousTimer(
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).writeNative(addr, value.priv)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousTimer> = TYPE_LAYOUT
    }
}

/**
 * Used to hold a copy of the command line, if it had a sane length.
 */
public open class Pargs(
    /**
     * Reference count.
     */
    public var arRef: UInt,
    /**
     * Length.
     */
    public var arLength: UInt,
    /**
     * Arguments.
     */
    public var arArgs: MutableList<CUchar>,
) {
    public open fun clone(): Pargs = Pargs(arRef, arLength, arArgs.toMutableList())

    override fun toString(): String = "pargs { ar_ref: $arRef, ar_length: $arLength, ar_args: $arArgs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Pargs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Pargs",
                    fields =
                        listOf(
                            FieldSpec("arRef", 4L, 4L),
                            FieldSpec("arLength", 4L, 4L),
                            FieldSpec("arArgs", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Pargs(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 1)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.arRef)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.arLength)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 1)).writeNative(addr + 8L, value.arArgs)
                },
            )

        public fun typeLayout(): StructTypeLayout<Pargs> = TYPE_LAYOUT
    }
}

public open class Priority(
    /**
     * Scheduling class.
     */
    public var priClass: UChar,
    /**
     * Normal priority level.
     */
    public var priLevel: UChar,
    /**
     * Priority before propagation.
     */
    public var priNative: UChar,
    /**
     * User priority based on pCpu and pNice.
     */
    public var priUser: UChar,
) {
    public open fun clone(): Priority = Priority(priClass, priLevel, priNative, priUser)

    override fun toString(): String = "priority { pri_class: $priClass, pri_level: $priLevel, pri_native: $priNative, pri_user: $priUser }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Priority> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Priority",
                    fields =
                        listOf(
                            FieldSpec("priClass", 1L, 1L),
                            FieldSpec("priLevel", 1L, 1L),
                            FieldSpec("priNative", 1L, 1L),
                            FieldSpec("priUser", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Priority(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.priClass)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.priLevel)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.priNative)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.priUser)
                },
            )

        public fun typeLayout(): StructTypeLayout<Priority> = TYPE_LAYOUT
    }
}

public open class KvmSwap(
    public var kswDevname: MutableList<CChar>,
    public var kswUsed: UInt,
    public var kswTotal: UInt,
    public var kswFlags: CInt,
    public var kswReserved1: UInt,
    public var kswReserved2: UInt,
) {
    public open fun clone(): KvmSwap = KvmSwap(kswDevname.toMutableList(), kswUsed, kswTotal, kswFlags, kswReserved1, kswReserved2)

    override fun toString(): String = "kvm_swap { ksw_devname: $kswDevname, ksw_used: $kswUsed, ksw_total: $kswTotal, ksw_flags: $kswFlags, ksw_reserved1: $kswReserved1, ksw_reserved2: $kswReserved2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KvmSwap> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KvmSwap",
                    fields =
                        listOf(
                            FieldSpec("kswDevname", 32L, 1L),
                            FieldSpec("kswUsed", 4L, 4L),
                            FieldSpec("kswTotal", 4L, 4L),
                            FieldSpec("kswFlags", 4L, 4L),
                            FieldSpec("kswReserved1", 4L, 4L),
                            FieldSpec("kswReserved2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KvmSwap(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 36L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 44L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr, value.kswDevname)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 32L, value.kswUsed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 36L, value.kswTotal)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 40L, value.kswFlags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 44L, value.kswReserved1)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 48L, value.kswReserved2)
                },
            )

        public fun typeLayout(): StructTypeLayout<KvmSwap> = TYPE_LAYOUT
    }
}

public open class Nlist internal constructor(
    nNameCtorArg: ConstPtr,
    /**
     * type defines
     */
    public var nType: CUchar,
    /**
     * "type" and binding information
     */
    public var nOther: CChar,
    /**
     * used by stab entries
     */
    public var nDesc: CShort,
    public var nValue: CUlong,
) {
    /**
     * symbol name (in memory)
     */
    public var nName: ConstPtr = nNameCtorArg
        internal set

    public open fun clone(): Nlist = Nlist(nName, nType, nOther, nDesc, nValue)

    override fun toString(): String = "nlist { n_name: $nName, n_type: $nType, n_other: $nOther, n_desc: $nDesc, n_value: $nValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Nlist> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Nlist",
                    fields =
                        listOf(
                            FieldSpec("nName", 8L, 8L),
                            FieldSpec("nType", 1L, 1L),
                            FieldSpec("nOther", 1L, 1L),
                            FieldSpec("nDesc", 2L, 2L),
                            FieldSpec("nValue", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Nlist(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 8L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 9L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 10L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nValue")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.nName)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 8L, value.nType)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 9L, value.nOther)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 10L, value.nDesc)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nValue"), value.nValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Nlist> = TYPE_LAYOUT

        public operator fun invoke(
            nName: ConstPtr,
            nType: CUchar,
            nOther: CChar,
            nDesc: CShort,
            nValue: CUlong,
        ): Nlist =
            Nlist(
                nNameCtorArg = nName,
                nType = nType,
                nOther = nOther,
                nDesc = nDesc,
                nValue = nValue,
            )
    }
}

public open class KvmNlist internal constructor(
    nNameCtorArg: ConstPtr,
    public var nType: CUchar,
    public var nValue: KvaddrT,
) {
    public var nName: ConstPtr = nNameCtorArg
        internal set

    public open fun clone(): KvmNlist = KvmNlist(nName, nType, nValue)

    override fun toString(): String = "kvm_nlist { n_name: $nName, n_type: $nType, n_value: $nValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KvmNlist> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KvmNlist",
                    fields =
                        listOf(
                            FieldSpec("nName", 8L, 8L),
                            FieldSpec("nType", 1L, 1L),
                            FieldSpec("nValue", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KvmNlist(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.nName)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 8L, value.nType)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.nValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<KvmNlist> = TYPE_LAYOUT

        public operator fun invoke(
            nName: ConstPtr,
            nType: CUchar,
            nValue: KvaddrT,
        ): KvmNlist =
            KvmNlist(
                nNameCtorArg = nName,
                nType = nType,
                nValue = nValue,
            )
    }
}

public open class CAnonymousSem(
    public var priv: UintptrT,
) {
    public open fun clone(): CAnonymousSem = CAnonymousSem(priv)

    override fun toString(): String = "__c_anonymous_sem { _priv: $priv }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousSem> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousSem",
                    fields =
                        listOf(
                            FieldSpec("priv", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousSem(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv"), value.priv)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousSem> = TYPE_LAYOUT
    }
}

public open class SemidDs internal constructor(
    public var semPerm: IpcPerm,
    semBaseCtorArg: MutPtr,
    public var semNsems: CUshort,
    public var semOtime: TimeT,
    public var semCtime: TimeT,
) {
    public var semBase: MutPtr = semBaseCtorArg
        internal set

    public open fun clone(): SemidDs = SemidDs(semPerm.clone(), semBase, semNsems, semOtime, semCtime)

    override fun toString(): String = "semid_ds { sem_perm: $semPerm, __sem_base: $semBase, sem_nsems: $semNsems, sem_otime: $semOtime, sem_ctime: $semCtime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemidDs",
                    fields =
                        listOf(
                            FieldSpec("semPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("semBase", 8L, 8L),
                            FieldSpec("semNsems", 2L, 2L),
                            FieldSpec("semOtime", 8L, 8L),
                            FieldSpec("semCtime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semBase")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm"), value.semPerm)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semBase"), value.semBase)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems"), value.semNsems)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime"), value.semOtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime"), value.semCtime)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemidDs> = TYPE_LAYOUT

        public operator fun invoke(
            semPerm: IpcPerm,
            semBase: MutPtr,
            semNsems: CUshort,
            semOtime: TimeT,
            semCtime: TimeT,
        ): SemidDs =
            SemidDs(
                semPerm = semPerm,
                semBaseCtorArg = semBase,
                semNsems = semNsems,
                semOtime = semOtime,
                semCtime = semCtime,
            )
    }
}

public open class Vmtotal(
    public var tVm: kotlin.ULong,
    public var tAvm: kotlin.ULong,
    public var tRm: kotlin.ULong,
    public var tArm: kotlin.ULong,
    public var tVmshr: kotlin.ULong,
    public var tAvmshr: kotlin.ULong,
    public var tRmshr: kotlin.ULong,
    public var tArmshr: kotlin.ULong,
    public var tFree: kotlin.ULong,
    public var tRq: Short,
    public var tDw: Short,
    public var tPw: Short,
    public var tSl: Short,
    public var tSw: Short,
    public var tPad: UShortArray,
) {
    public open fun clone(): Vmtotal = Vmtotal(tVm, tAvm, tRm, tArm, tVmshr, tAvmshr, tRmshr, tArmshr, tFree, tRq, tDw, tPw, tSl, tSw, tPad.copyOf())

    override fun toString(): String = "vmtotal { t_vm: $tVm, t_avm: $tAvm, t_rm: $tRm, t_arm: $tArm, t_vmshr: $tVmshr, t_avmshr: $tAvmshr, t_rmshr: $tRmshr, t_armshr: $tArmshr, t_free: $tFree, t_rq: $tRq, t_dw: $tDw, t_pw: $tPw, t_sl: $tSl, t_sw: $tSw, t_pad: ${tPad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Vmtotal> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Vmtotal",
                    fields =
                        listOf(
                            FieldSpec("tVm", 8L, 8L),
                            FieldSpec("tAvm", 8L, 8L),
                            FieldSpec("tRm", 8L, 8L),
                            FieldSpec("tArm", 8L, 8L),
                            FieldSpec("tVmshr", 8L, 8L),
                            FieldSpec("tAvmshr", 8L, 8L),
                            FieldSpec("tRmshr", 8L, 8L),
                            FieldSpec("tArmshr", 8L, 8L),
                            FieldSpec("tFree", 8L, 8L),
                            FieldSpec("tRq", 2L, 2L),
                            FieldSpec("tDw", 2L, 2L),
                            FieldSpec("tPw", 2L, 2L),
                            FieldSpec("tSl", 2L, 2L),
                            FieldSpec("tSw", 2L, 2L),
                            FieldSpec("tPad", 6L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Vmtotal(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.I16).readNative(addr + 72L),
                        (PrimitiveLayouts.I16).readNative(addr + 74L),
                        (PrimitiveLayouts.I16).readNative(addr + 76L),
                        (PrimitiveLayouts.I16).readNative(addr + 78L),
                        (PrimitiveLayouts.I16).readNative(addr + 80L),
                        (PrimitiveArrayLayouts.uShortArray(3)).readNative(addr + 82L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.tVm)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.tAvm)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.tRm)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.tArm)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.tVmshr)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.tAvmshr)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.tRmshr)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.tArmshr)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.tFree)
                    (PrimitiveLayouts.I16).writeNative(addr + 72L, value.tRq)
                    (PrimitiveLayouts.I16).writeNative(addr + 74L, value.tDw)
                    (PrimitiveLayouts.I16).writeNative(addr + 76L, value.tPw)
                    (PrimitiveLayouts.I16).writeNative(addr + 78L, value.tSl)
                    (PrimitiveLayouts.I16).writeNative(addr + 80L, value.tSw)
                    (PrimitiveArrayLayouts.uShortArray(3)).writeNative(addr + 82L, value.tPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Vmtotal> = TYPE_LAYOUT
    }
}

public open class Sockstat(
    public var inpPpcb: kotlin.ULong,
    public var soAddr: kotlin.ULong,
    public var soPcb: kotlin.ULong,
    public var unpConn: kotlin.ULong,
    public var domFamily: CInt,
    public var proto: CInt,
    public var soRcvSbState: CInt,
    public var soSndSbState: CInt,
    /**
     * Socket address.
     */
    public var saLocal: SockaddrStorage,
    /**
     * Peer address.
     */
    public var saPeer: SockaddrStorage,
    public var type: CInt,
    public var dname: MutableList<CChar>,
    public var sendq: CUint,
    public var recvq: CUint,
) {
    public open fun clone(): Sockstat = Sockstat(inpPpcb, soAddr, soPcb, unpConn, domFamily, proto, soRcvSbState, soSndSbState, saLocal.clone(), saPeer.clone(), type, dname.toMutableList(), sendq, recvq)

    override fun toString(): String = "sockstat { inp_ppcb: $inpPpcb, so_addr: $soAddr, so_pcb: $soPcb, unp_conn: $unpConn, dom_family: $domFamily, proto: $proto, so_rcv_sb_state: $soRcvSbState, so_snd_sb_state: $soSndSbState, sa_local: $saLocal, sa_peer: $saPeer, type_: $type, dname: $dname, sendq: $sendq, recvq: $recvq }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockstat",
                    fields =
                        listOf(
                            FieldSpec("inpPpcb", 8L, 8L),
                            FieldSpec("soAddr", 8L, 8L),
                            FieldSpec("soPcb", 8L, 8L),
                            FieldSpec("unpConn", 8L, 8L),
                            FieldSpec("domFamily", 4L, 4L),
                            FieldSpec("proto", 4L, 4L),
                            FieldSpec("soRcvSbState", 4L, 4L),
                            FieldSpec("soSndSbState", 4L, 4L),
                            FieldSpec("saLocal", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                            FieldSpec("saPeer", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                            FieldSpec("type", 4L, 4L),
                            FieldSpec("dname", 32L, 1L),
                            FieldSpec("sendq", 4L, 4L),
                            FieldSpec("recvq", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockstat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 36L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saLocal")),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saPeer")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dname")).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sendq")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recvq")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.inpPpcb)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.soAddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.soPcb)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.unpConn)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.domFamily)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 36L, value.proto)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 40L, value.soRcvSbState)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.soSndSbState)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saLocal"), value.saLocal)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saPeer"), value.saPeer)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type"), value.type)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dname"), value.dname)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sendq"), value.sendq)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("recvq"), value.recvq)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockstat> = TYPE_LAYOUT
    }
}

public open class Shmstat(
    public var size: kotlin.ULong,
    public var mode: kotlin.UShort,
) {
    public open fun clone(): Shmstat = Shmstat(size, mode)

    override fun toString(): String = "shmstat { size: $size, mode: $mode }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Shmstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Shmstat",
                    fields =
                        listOf(
                            FieldSpec("size", 8L, 8L),
                            FieldSpec("mode", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Shmstat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.size)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.mode)
                },
            )

        public fun typeLayout(): StructTypeLayout<Shmstat> = TYPE_LAYOUT
    }
}

public open class SpacectlRange(
    public var rOffset: OffT,
    public var rLen: OffT,
) {
    public open fun clone(): SpacectlRange = SpacectlRange(rOffset, rLen)

    override fun toString(): String = "spacectl_range { r_offset: $rOffset, r_len: $rLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SpacectlRange> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SpacectlRange",
                    fields =
                        listOf(
                            FieldSpec("rOffset", 8L, 8L),
                            FieldSpec("rLen", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SpacectlRange(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.rOffset)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.rLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<SpacectlRange> = TYPE_LAYOUT
    }
}

public open class RusageExt(
    public var ruxRuntime: kotlin.ULong,
    public var ruxUticks: kotlin.ULong,
    public var ruxSticks: kotlin.ULong,
    public var ruxIticks: kotlin.ULong,
    public var ruxUu: kotlin.ULong,
    public var ruxSu: kotlin.ULong,
    public var ruxTu: kotlin.ULong,
) {
    public open fun clone(): RusageExt = RusageExt(ruxRuntime, ruxUticks, ruxSticks, ruxIticks, ruxUu, ruxSu, ruxTu)

    override fun toString(): String = "rusage_ext { rux_runtime: $ruxRuntime, rux_uticks: $ruxUticks, rux_sticks: $ruxSticks, rux_iticks: $ruxIticks, rux_uu: $ruxUu, rux_su: $ruxSu, rux_tu: $ruxTu }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RusageExt> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RusageExt",
                    fields =
                        listOf(
                            FieldSpec("ruxRuntime", 8L, 8L),
                            FieldSpec("ruxUticks", 8L, 8L),
                            FieldSpec("ruxSticks", 8L, 8L),
                            FieldSpec("ruxIticks", 8L, 8L),
                            FieldSpec("ruxUu", 8L, 8L),
                            FieldSpec("ruxSu", 8L, 8L),
                            FieldSpec("ruxTu", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RusageExt(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ruxRuntime)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ruxUticks)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ruxSticks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ruxIticks)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ruxUu)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ruxSu)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ruxTu)
                },
            )

        public fun typeLayout(): StructTypeLayout<RusageExt> = TYPE_LAYOUT
    }
}

public open class IfClonereq internal constructor(
    public var ifcrTotal: CInt,
    public var ifcrCount: CInt,
    ifcrBufferCtorArg: MutPtr,
) {
    public var ifcrBuffer: MutPtr = ifcrBufferCtorArg
        internal set

    public open fun clone(): IfClonereq = IfClonereq(ifcrTotal, ifcrCount, ifcrBuffer)

    override fun toString(): String = "if_clonereq { ifcr_total: $ifcrTotal, ifcr_count: $ifcrCount, ifcr_buffer: $ifcrBuffer }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfClonereq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfClonereq",
                    fields =
                        listOf(
                            FieldSpec("ifcrTotal", 4L, 4L),
                            FieldSpec("ifcrCount", 4L, 4L),
                            FieldSpec("ifcrBuffer", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfClonereq(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.ifcrTotal)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifcrCount)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ifcrBuffer)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfClonereq> = TYPE_LAYOUT

        public operator fun invoke(
            ifcrTotal: CInt,
            ifcrCount: CInt,
            ifcrBuffer: MutPtr,
        ): IfClonereq =
            IfClonereq(
                ifcrTotal = ifcrTotal,
                ifcrCount = ifcrCount,
                ifcrBufferCtorArg = ifcrBuffer,
            )
    }
}

public open class IfMsghdr(
    /**
     * to skip over non-understood messages
     */
    public var ifmMsglen: CUshort,
    /**
     * future binary compatibility
     */
    public var ifmVersion: CUchar,
    /**
     * message type
     */
    public var ifmType: CUchar,
    /**
     * like rtmAddrs
     */
    public var ifmAddrs: CInt,
    /**
     * value of ifFlags
     */
    public var ifmFlags: CInt,
    /**
     * index for associated ifp
     */
    public var ifmIndex: CUshort,
    public var ifmSpare1: CUshort,
    /**
     * statistics and other data about if
     */
    public var ifmData: IfData,
) {
    public open fun clone(): IfMsghdr = IfMsghdr(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmSpare1, ifmData.clone())

    override fun toString(): String = "if_msghdr { ifm_msglen: $ifmMsglen, ifm_version: $ifmVersion, ifm_type: $ifmType, ifm_addrs: $ifmAddrs, ifm_flags: $ifmFlags, ifm_index: $ifmIndex, _ifm_spare1: $ifmSpare1, ifm_data: $ifmData }"

    public companion object
}

public open class IfMsghdrl(
    /**
     * to skip over non-understood messages
     */
    public var ifmMsglen: CUshort,
    /**
     * future binary compatibility
     */
    public var ifmVersion: CUchar,
    /**
     * message type
     */
    public var ifmType: CUchar,
    /**
     * like rtmAddrs
     */
    public var ifmAddrs: CInt,
    /**
     * value of ifFlags
     */
    public var ifmFlags: CInt,
    /**
     * index for associated ifp
     */
    public var ifmIndex: CUshort,
    /**
     * spare space to grow ifIndex, see ifVar.h
     */
    public var ifmSpare1: CUshort,
    /**
     * length of ifMsghdrl incl. ifData
     */
    public var ifmLen: CUshort,
    /**
     * offset of ifData from beginning
     */
    public var ifmDataOff: CUshort,
    public var ifmSpare2: CInt,
    /**
     * statistics and other data about if
     */
    public var ifmData: IfData,
) {
    public open fun clone(): IfMsghdrl = IfMsghdrl(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmSpare1, ifmLen, ifmDataOff, ifmSpare2, ifmData.clone())

    override fun toString(): String = "if_msghdrl { ifm_msglen: $ifmMsglen, ifm_version: $ifmVersion, ifm_type: $ifmType, ifm_addrs: $ifmAddrs, ifm_flags: $ifmFlags, ifm_index: $ifmIndex, _ifm_spare1: $ifmSpare1, ifm_len: $ifmLen, ifm_data_off: $ifmDataOff, _ifm_spare2: $ifmSpare2, ifm_data: $ifmData }"

    public companion object
}

public open class IfaMsghdr(
    /**
     * to skip over non-understood messages
     */
    public var ifamMsglen: CUshort,
    /**
     * future binary compatibility
     */
    public var ifamVersion: CUchar,
    /**
     * message type
     */
    public var ifamType: CUchar,
    /**
     * like rtmAddrs
     */
    public var ifamAddrs: CInt,
    /**
     * value of ifaFlags
     */
    public var ifamFlags: CInt,
    /**
     * index for associated ifp
     */
    public var ifamIndex: CUshort,
    public var ifamSpare1: CUshort,
    /**
     * value of ifaIfp->ifMetric
     */
    public var ifamMetric: CInt,
) {
    public open fun clone(): IfaMsghdr = IfaMsghdr(ifamMsglen, ifamVersion, ifamType, ifamAddrs, ifamFlags, ifamIndex, ifamSpare1, ifamMetric)

    override fun toString(): String = "ifa_msghdr { ifam_msglen: $ifamMsglen, ifam_version: $ifamVersion, ifam_type: $ifamType, ifam_addrs: $ifamAddrs, ifam_flags: $ifamFlags, ifam_index: $ifamIndex, _ifam_spare1: $ifamSpare1, ifam_metric: $ifamMetric }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfaMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfaMsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifamMsglen", 2L, 2L),
                            FieldSpec("ifamVersion", 1L, 1L),
                            FieldSpec("ifamType", 1L, 1L),
                            FieldSpec("ifamAddrs", 4L, 4L),
                            FieldSpec("ifamFlags", 4L, 4L),
                            FieldSpec("ifamIndex", 2L, 2L),
                            FieldSpec("ifamSpare1", 2L, 2L),
                            FieldSpec("ifamMetric", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfaMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 14L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifamMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifamVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifamType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifamAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifamFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifamIndex)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 14L, value.ifamSpare1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.ifamMetric)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfaMsghdr> = TYPE_LAYOUT
    }
}

public open class IfaMsghdrl(
    /**
     * to skip over non-understood messages
     */
    public var ifamMsglen: CUshort,
    /**
     * future binary compatibility
     */
    public var ifamVersion: CUchar,
    /**
     * message type
     */
    public var ifamType: CUchar,
    /**
     * like rtmAddrs
     */
    public var ifamAddrs: CInt,
    /**
     * value of ifaFlags
     */
    public var ifamFlags: CInt,
    /**
     * index for associated ifp
     */
    public var ifamIndex: CUshort,
    /**
     * spare space to grow ifIndex, see ifVar.h
     */
    public var ifamSpare1: CUshort,
    /**
     * length of ifaMsghdrl incl. ifData
     */
    public var ifamLen: CUshort,
    /**
     * offset of ifData from beginning
     */
    public var ifamDataOff: CUshort,
    /**
     * value of ifaIfp->ifMetric
     */
    public var ifamMetric: CInt,
    /**
     * statistics and other data about if or address
     */
    public var ifamData: IfData,
) {
    public open fun clone(): IfaMsghdrl = IfaMsghdrl(ifamMsglen, ifamVersion, ifamType, ifamAddrs, ifamFlags, ifamIndex, ifamSpare1, ifamLen, ifamDataOff, ifamMetric, ifamData.clone())

    override fun toString(): String = "ifa_msghdrl { ifam_msglen: $ifamMsglen, ifam_version: $ifamVersion, ifam_type: $ifamType, ifam_addrs: $ifamAddrs, ifam_flags: $ifamFlags, ifam_index: $ifamIndex, _ifam_spare1: $ifamSpare1, ifam_len: $ifamLen, ifam_data_off: $ifamDataOff, ifam_metric: $ifamMetric, ifam_data: $ifamData }"

    public companion object
}

public open class IfmaMsghdr(
    /**
     * to skip over non-understood messages
     */
    public var ifmamMsglen: CUshort,
    /**
     * future binary compatibility
     */
    public var ifmamVersion: CUchar,
    /**
     * message type
     */
    public var ifmamType: CUchar,
    /**
     * like rtmAddrs
     */
    public var ifmamAddrs: CInt,
    /**
     * value of ifaFlags
     */
    public var ifmamFlags: CInt,
    /**
     * index for associated ifp
     */
    public var ifmamIndex: CUshort,
    public var ifmamSpare1: CUshort,
) {
    public open fun clone(): IfmaMsghdr = IfmaMsghdr(ifmamMsglen, ifmamVersion, ifmamType, ifmamAddrs, ifmamFlags, ifmamIndex, ifmamSpare1)

    override fun toString(): String = "ifma_msghdr { ifmam_msglen: $ifmamMsglen, ifmam_version: $ifmamVersion, ifmam_type: $ifmamType, ifmam_addrs: $ifmamAddrs, ifmam_flags: $ifmamFlags, ifmam_index: $ifmamIndex, _ifmam_spare1: $ifmamSpare1 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfmaMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfmaMsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifmamMsglen", 2L, 2L),
                            FieldSpec("ifmamVersion", 1L, 1L),
                            FieldSpec("ifmamType", 1L, 1L),
                            FieldSpec("ifmamAddrs", 4L, 4L),
                            FieldSpec("ifmamFlags", 4L, 4L),
                            FieldSpec("ifmamIndex", 2L, 2L),
                            FieldSpec("ifmamSpare1", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfmaMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 14L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmamMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmamVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmamType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifmamAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifmamFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifmamIndex)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 14L, value.ifmamSpare1)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfmaMsghdr> = TYPE_LAYOUT
    }
}

public open class IfAnnouncemsghdr(
    /**
     * to skip over non-understood messages
     */
    public var ifanMsglen: CUshort,
    /**
     * future binary compatibility
     */
    public var ifanVersion: CUchar,
    /**
     * message type
     */
    public var ifanType: CUchar,
    /**
     * index for associated ifp
     */
    public var ifanIndex: CUshort,
    /**
     * if name, e.g. "en0"
     */
    public var ifanName: MutableList<CChar>,
    /**
     * what type of announcement
     */
    public var ifanWhat: CUshort,
) {
    public open fun clone(): IfAnnouncemsghdr = IfAnnouncemsghdr(ifanMsglen, ifanVersion, ifanType, ifanIndex, ifanName.toMutableList(), ifanWhat)

    override fun toString(): String = "if_announcemsghdr { ifan_msglen: $ifanMsglen, ifan_version: $ifanVersion, ifan_type: $ifanType, ifan_index: $ifanIndex, ifan_name: $ifanName, ifan_what: $ifanWhat }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfAnnouncemsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfAnnouncemsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifanMsglen", 2L, 2L),
                            FieldSpec("ifanVersion", 1L, 1L),
                            FieldSpec("ifanType", 1L, 1L),
                            FieldSpec("ifanIndex", 2L, 2L),
                            FieldSpec("ifanName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifanWhat", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfAnnouncemsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr + 6L).toMutableList(),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifanWhat")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifanMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifanVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifanType)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.ifanIndex)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr + 6L, value.ifanName)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifanWhat"), value.ifanWhat)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfAnnouncemsghdr> = TYPE_LAYOUT
    }
}

public open class IfreqBuffer internal constructor(
    public var length: SizeT,
    bufferCtorArg: MutPtr,
) {
    public var buffer: MutPtr = bufferCtorArg
        internal set

    public open fun clone(): IfreqBuffer = IfreqBuffer(length, buffer)

    override fun toString(): String = "ifreq_buffer { length: $length, buffer: $buffer }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfreqBuffer> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfreqBuffer",
                    fields =
                        listOf(
                            FieldSpec("length", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("buffer", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfreqBuffer(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("length")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("buffer")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("length"), value.length)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("buffer"), value.buffer)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfreqBuffer> = TYPE_LAYOUT

        public operator fun invoke(
            length: SizeT,
            buffer: MutPtr,
        ): IfreqBuffer =
            IfreqBuffer(
                length = length,
                bufferCtorArg = buffer,
            )
    }
}

public open class Ifaliasreq(
    /**
     * if name, e.g. "en0"
     */
    public var ifraName: MutableList<CChar>,
    public var ifraAddr: Sockaddr,
    public var ifraBroadaddr: Sockaddr,
    public var ifraMask: Sockaddr,
    public var ifraVhid: CInt,
) {
    public open fun clone(): Ifaliasreq = Ifaliasreq(ifraName.toMutableList(), ifraAddr.clone(), ifraBroadaddr.clone(), ifraMask.clone(), ifraVhid)

    override fun toString(): String = "ifaliasreq { ifra_name: $ifraName, ifra_addr: $ifraAddr, ifra_broadaddr: $ifraBroadaddr, ifra_mask: $ifraMask, ifra_vhid: $ifraVhid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifaliasreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifaliasreq",
                    fields =
                        listOf(
                            FieldSpec("ifraName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifraAddr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("ifraBroadaddr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("ifraMask", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("ifraVhid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifaliasreq(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraAddr")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraBroadaddr")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraMask")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraVhid")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifraName)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraAddr"), value.ifraAddr)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraBroadaddr"), value.ifraBroadaddr)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraMask"), value.ifraMask)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraVhid"), value.ifraVhid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifaliasreq> = TYPE_LAYOUT
    }
}

/**
 * 9.x compat
 */
public open class Oifaliasreq(
    /**
     * if name, e.g. "en0"
     */
    public var ifraName: MutableList<CChar>,
    public var ifraAddr: Sockaddr,
    public var ifraBroadaddr: Sockaddr,
    public var ifraMask: Sockaddr,
) {
    public open fun clone(): Oifaliasreq = Oifaliasreq(ifraName.toMutableList(), ifraAddr.clone(), ifraBroadaddr.clone(), ifraMask.clone())

    override fun toString(): String = "oifaliasreq { ifra_name: $ifraName, ifra_addr: $ifraAddr, ifra_broadaddr: $ifraBroadaddr, ifra_mask: $ifraMask }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Oifaliasreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Oifaliasreq",
                    fields =
                        listOf(
                            FieldSpec("ifraName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifraAddr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("ifraBroadaddr", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("ifraMask", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Oifaliasreq(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraAddr")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraBroadaddr")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraMask")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifraName)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraAddr"), value.ifraAddr)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraBroadaddr"), value.ifraBroadaddr)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifraMask"), value.ifraMask)
                },
            )

        public fun typeLayout(): StructTypeLayout<Oifaliasreq> = TYPE_LAYOUT
    }
}

public open class Ifmediareq internal constructor(
    /**
     * if name, e.g. "en0"
     */
    public var ifmName: MutableList<CChar>,
    /**
     * current media options
     */
    public var ifmCurrent: CInt,
    /**
     * don't care mask
     */
    public var ifmMask: CInt,
    /**
     * media status
     */
    public var ifmStatus: CInt,
    /**
     * active options
     */
    public var ifmActive: CInt,
    /**
     * # entries in ifmUlist array
     */
    public var ifmCount: CInt,
    ifmUlistCtorArg: MutPtr,
) {
    /**
     * media words
     */
    public var ifmUlist: MutPtr = ifmUlistCtorArg
        internal set

    public open fun clone(): Ifmediareq = Ifmediareq(ifmName.toMutableList(), ifmCurrent, ifmMask, ifmStatus, ifmActive, ifmCount, ifmUlist)

    override fun toString(): String = "ifmediareq { ifm_name: $ifmName, ifm_current: $ifmCurrent, ifm_mask: $ifmMask, ifm_status: $ifmStatus, ifm_active: $ifmActive, ifm_count: $ifmCount, ifm_ulist: $ifmUlist }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifmediareq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifmediareq",
                    fields =
                        listOf(
                            FieldSpec("ifmName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifmCurrent", 4L, 4L),
                            FieldSpec("ifmMask", 4L, 4L),
                            FieldSpec("ifmStatus", 4L, 4L),
                            FieldSpec("ifmActive", 4L, 4L),
                            FieldSpec("ifmCount", 4L, 4L),
                            FieldSpec("ifmUlist", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifmediareq(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmCurrent")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmMask")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmStatus")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmActive")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmCount")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmUlist")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifmName)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmCurrent"), value.ifmCurrent)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmMask"), value.ifmMask)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmStatus"), value.ifmStatus)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmActive"), value.ifmActive)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmCount"), value.ifmCount)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmUlist"), value.ifmUlist)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifmediareq> = TYPE_LAYOUT

        public operator fun invoke(
            ifmName: MutableList<CChar>,
            ifmCurrent: CInt,
            ifmMask: CInt,
            ifmStatus: CInt,
            ifmActive: CInt,
            ifmCount: CInt,
            ifmUlist: MutPtr,
        ): Ifmediareq =
            Ifmediareq(
                ifmName = ifmName,
                ifmCurrent = ifmCurrent,
                ifmMask = ifmMask,
                ifmStatus = ifmStatus,
                ifmActive = ifmActive,
                ifmCount = ifmCount,
                ifmUlistCtorArg = ifmUlist,
            )
    }
}

public open class Ifdrv internal constructor(
    /**
     * if name, e.g. "en0"
     */
    public var ifdName: MutableList<CChar>,
    public var ifdCmd: CUlong,
    public var ifdLen: SizeT,
    ifdDataCtorArg: MutPtr,
) {
    public var ifdData: MutPtr = ifdDataCtorArg
        internal set

    public open fun clone(): Ifdrv = Ifdrv(ifdName.toMutableList(), ifdCmd, ifdLen, ifdData)

    override fun toString(): String = "ifdrv { ifd_name: $ifdName, ifd_cmd: $ifdCmd, ifd_len: $ifdLen, ifd_data: $ifdData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifdrv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifdrv",
                    fields =
                        listOf(
                            FieldSpec("ifdName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifdCmd", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ifdLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("ifdData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifdrv(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdCmd")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdLen")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdData")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifdName)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdCmd"), value.ifdCmd)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdLen"), value.ifdLen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdData"), value.ifdData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifdrv> = TYPE_LAYOUT

        public operator fun invoke(
            ifdName: MutableList<CChar>,
            ifdCmd: CUlong,
            ifdLen: SizeT,
            ifdData: MutPtr,
        ): Ifdrv =
            Ifdrv(
                ifdName = ifdName,
                ifdCmd = ifdCmd,
                ifdLen = ifdLen,
                ifdDataCtorArg = ifdData,
            )
    }
}

public open class Ifi2creq(
    /**
     * i2c address (0xA0, 0xA2)
     */
    public var devAddr: UByte,
    /**
     * read offset
     */
    public var offset: UByte,
    /**
     * read length
     */
    public var len: UByte,
    public var spare0: UByte,
    public var spare1: kotlin.UInt,
    /**
     * read buffer
     */
    public var data: UByteArray,
) {
    public open fun clone(): Ifi2creq = Ifi2creq(devAddr, offset, len, spare0, spare1, data.copyOf())

    override fun toString(): String = "ifi2creq { dev_addr: $devAddr, offset: $offset, len: $len, spare0: $spare0, spare1: $spare1, data: ${data.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifi2creq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifi2creq",
                    fields =
                        listOf(
                            FieldSpec("devAddr", 1L, 1L),
                            FieldSpec("offset", 1L, 1L),
                            FieldSpec("len", 1L, 1L),
                            FieldSpec("spare0", 1L, 1L),
                            FieldSpec("spare1", 4L, 4L),
                            FieldSpec("data", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifi2creq(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.devAddr)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.offset)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.len)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.spare0)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.spare1)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 8L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifi2creq> = TYPE_LAYOUT
    }
}

public open class Ifrsshash(
    /**
     * if name, e.g. "en0"
     */
    public var ifrhName: MutableList<CChar>,
    /**
     * RSS_FUNC_
     */
    public var ifrhFunc: UByte,
    public var ifrhSpare0: UByte,
    public var ifrhSpare1: kotlin.UShort,
    /**
     * RSS_TYPE_
     */
    public var ifrhTypes: kotlin.UInt,
) {
    public open fun clone(): Ifrsshash = Ifrsshash(ifrhName.toMutableList(), ifrhFunc, ifrhSpare0, ifrhSpare1, ifrhTypes)

    override fun toString(): String = "ifrsshash { ifrh_name: $ifrhName, ifrh_func: $ifrhFunc, ifrh_spare0: $ifrhSpare0, ifrh_spare1: $ifrhSpare1, ifrh_types: $ifrhTypes }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifrsshash> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifrsshash",
                    fields =
                        listOf(
                            FieldSpec("ifrhName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifrhFunc", 1L, 1L),
                            FieldSpec("ifrhSpare0", 1L, 1L),
                            FieldSpec("ifrhSpare1", 2L, 2L),
                            FieldSpec("ifrhTypes", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifrsshash(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhFunc")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhSpare0")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhSpare1")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhTypes")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifrhName)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhFunc"), value.ifrhFunc)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhSpare0"), value.ifrhSpare0)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhSpare1"), value.ifrhSpare1)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrhTypes"), value.ifrhTypes)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifrsshash> = TYPE_LAYOUT
    }
}

public open class Ifmibdata(
    /**
     * name of interface
     */
    public var ifmdName: MutableList<CChar>,
    /**
     * number of promiscuous listeners
     */
    public var ifmdPcount: CInt,
    /**
     * interface flags
     */
    public var ifmdFlags: CInt,
    /**
     * instantaneous length of send queue
     */
    public var ifmdSndLen: CInt,
    /**
     * maximum length of send queue
     */
    public var ifmdSndMaxlen: CInt,
    /**
     * number of drops in send queue
     */
    public var ifmdSndDrops: CInt,
    /**
     * for future expansion
     */
    public var ifmdFiller: MutableList<CInt>,
    /**
     * generic information and statistics
     */
    public var ifmdData: IfData,
) {
    public open fun clone(): Ifmibdata = Ifmibdata(ifmdName.toMutableList(), ifmdPcount, ifmdFlags, ifmdSndLen, ifmdSndMaxlen, ifmdSndDrops, ifmdFiller.toMutableList(), ifmdData.clone())

    override fun toString(): String = "ifmibdata { ifmd_name: $ifmdName, ifmd_pcount: $ifmdPcount, ifmd_flags: $ifmdFlags, ifmd_snd_len: $ifmdSndLen, ifmd_snd_maxlen: $ifmdSndMaxlen, ifmd_snd_drops: $ifmdSndDrops, ifmd_filler: $ifmdFiller, ifmd_data: $ifmdData }"

    public companion object
}

public open class IfmibIso88023(
    public var dot3StatsAlignmentErrors: kotlin.UInt,
    public var dot3StatsFCSErrors: kotlin.UInt,
    public var dot3StatsSingleCollisionFrames: kotlin.UInt,
    public var dot3StatsMultipleCollisionFrames: kotlin.UInt,
    public var dot3StatsSQETestErrors: kotlin.UInt,
    public var dot3StatsDeferredTransmissions: kotlin.UInt,
    public var dot3StatsLateCollisions: kotlin.UInt,
    public var dot3StatsExcessiveCollisions: kotlin.UInt,
    public var dot3StatsInternalMacTransmitErrors: kotlin.UInt,
    public var dot3StatsCarrierSenseErrors: kotlin.UInt,
    public var dot3StatsFrameTooLongs: kotlin.UInt,
    public var dot3StatsInternalMacReceiveErrors: kotlin.UInt,
    public var dot3StatsEtherChipSet: kotlin.UInt,
    public var dot3StatsMissedFrames: kotlin.UInt,
    public var dot3StatsCollFrequencies: UIntArray,
    public var dot3Compliance: kotlin.UInt,
) {
    public open fun clone(): IfmibIso88023 = IfmibIso88023(dot3StatsAlignmentErrors, dot3StatsFCSErrors, dot3StatsSingleCollisionFrames, dot3StatsMultipleCollisionFrames, dot3StatsSQETestErrors, dot3StatsDeferredTransmissions, dot3StatsLateCollisions, dot3StatsExcessiveCollisions, dot3StatsInternalMacTransmitErrors, dot3StatsCarrierSenseErrors, dot3StatsFrameTooLongs, dot3StatsInternalMacReceiveErrors, dot3StatsEtherChipSet, dot3StatsMissedFrames, dot3StatsCollFrequencies.copyOf(), dot3Compliance)

    override fun toString(): String = "ifmib_iso_8802_3 { dot3StatsAlignmentErrors: $dot3StatsAlignmentErrors, dot3StatsFCSErrors: $dot3StatsFCSErrors, dot3StatsSingleCollisionFrames: $dot3StatsSingleCollisionFrames, dot3StatsMultipleCollisionFrames: $dot3StatsMultipleCollisionFrames, dot3StatsSQETestErrors: $dot3StatsSQETestErrors, dot3StatsDeferredTransmissions: $dot3StatsDeferredTransmissions, dot3StatsLateCollisions: $dot3StatsLateCollisions, dot3StatsExcessiveCollisions: $dot3StatsExcessiveCollisions, dot3StatsInternalMacTransmitErrors: $dot3StatsInternalMacTransmitErrors, dot3StatsCarrierSenseErrors: $dot3StatsCarrierSenseErrors, dot3StatsFrameTooLongs: $dot3StatsFrameTooLongs, dot3StatsInternalMacReceiveErrors: $dot3StatsInternalMacReceiveErrors, dot3StatsEtherChipSet: $dot3StatsEtherChipSet, dot3StatsMissedFrames: $dot3StatsMissedFrames, dot3StatsCollFrequencies: ${dot3StatsCollFrequencies.asList()}, dot3Compliance: $dot3Compliance }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfmibIso88023> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfmibIso88023",
                    fields =
                        listOf(
                            FieldSpec("dot3StatsAlignmentErrors", 4L, 4L),
                            FieldSpec("dot3StatsFCSErrors", 4L, 4L),
                            FieldSpec("dot3StatsSingleCollisionFrames", 4L, 4L),
                            FieldSpec("dot3StatsMultipleCollisionFrames", 4L, 4L),
                            FieldSpec("dot3StatsSQETestErrors", 4L, 4L),
                            FieldSpec("dot3StatsDeferredTransmissions", 4L, 4L),
                            FieldSpec("dot3StatsLateCollisions", 4L, 4L),
                            FieldSpec("dot3StatsExcessiveCollisions", 4L, 4L),
                            FieldSpec("dot3StatsInternalMacTransmitErrors", 4L, 4L),
                            FieldSpec("dot3StatsCarrierSenseErrors", 4L, 4L),
                            FieldSpec("dot3StatsFrameTooLongs", 4L, 4L),
                            FieldSpec("dot3StatsInternalMacReceiveErrors", 4L, 4L),
                            FieldSpec("dot3StatsEtherChipSet", 4L, 4L),
                            FieldSpec("dot3StatsMissedFrames", 4L, 4L),
                            FieldSpec("dot3StatsCollFrequencies", 64L, 4L),
                            FieldSpec("dot3Compliance", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfmibIso88023(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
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
                        (PrimitiveArrayLayouts.uIntArray(16)).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.dot3StatsAlignmentErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.dot3StatsFCSErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.dot3StatsSingleCollisionFrames)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.dot3StatsMultipleCollisionFrames)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.dot3StatsSQETestErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.dot3StatsDeferredTransmissions)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.dot3StatsLateCollisions)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.dot3StatsExcessiveCollisions)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.dot3StatsInternalMacTransmitErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.dot3StatsCarrierSenseErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.dot3StatsFrameTooLongs)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.dot3StatsInternalMacReceiveErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.dot3StatsEtherChipSet)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.dot3StatsMissedFrames)
                    (PrimitiveArrayLayouts.uIntArray(16)).writeNative(addr + 56L, value.dot3StatsCollFrequencies)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.dot3Compliance)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfmibIso88023> = TYPE_LAYOUT
    }
}

public open class CAnonymousPh(
    public var ph1: kotlin.ULong,
    public var ph2: kotlin.ULong,
) {
    public open fun clone(): CAnonymousPh = CAnonymousPh(ph1, ph2)

    override fun toString(): String = "__c_anonymous_ph { ph1: $ph1, ph2: $ph2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousPh> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousPh",
                    fields =
                        listOf(
                            FieldSpec("ph1", 8L, 8L),
                            FieldSpec("ph2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousPh(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ph1)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ph2)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousPh> = TYPE_LAYOUT
    }
}

public open class Fid(
    public var fidLen: CUshort,
    public var fidData0: CUshort,
    public var fidData: MutableList<CChar>,
) {
    public open fun clone(): Fid = Fid(fidLen, fidData0, fidData.toMutableList())

    override fun toString(): String = "fid { fid_len: $fidLen, fid_data0: $fidData0, fid_data: $fidData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fid> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fid",
                    fields =
                        listOf(
                            FieldSpec("fidLen", 2L, 2L),
                            FieldSpec("fidData0", 2L, 2L),
                            FieldSpec("fidData", ((MAXFIDSZ.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fid(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (MAXFIDSZ.toUsize()).toIndex())).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.fidLen)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.fidData0)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (MAXFIDSZ.toUsize()).toIndex())).writeNative(addr + 4L, value.fidData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fid> = TYPE_LAYOUT
    }
}

public open class Fhandle(
    public var fhFsid: FsidT,
    public var fhFid: Fid,
) {
    public open fun clone(): Fhandle = Fhandle(fhFsid.clone(), fhFid)

    override fun toString(): String = "fhandle { fh_fsid: $fhFsid, fh_fid: $fhFid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fhandle> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fhandle",
                    fields =
                        listOf(
                            FieldSpec("fhFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fhFid", Fid.typeLayout().sizeBytes, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fhandle(
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fhFsid")),
                        (Fid.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fhFid")),
                    )
                },
                { addr, value ->
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fhFsid"), value.fhFsid)
                    (Fid.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fhFid"), value.fhFid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fhandle> = TYPE_LAYOUT
    }
}

public open class Bintime(
    public var sec: TimeT,
    public var frac: kotlin.ULong,
) {
    public open fun clone(): Bintime = Bintime(sec, frac)

    override fun toString(): String = "bintime { sec: $sec, frac: $frac }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Bintime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Bintime",
                    fields =
                        listOf(
                            FieldSpec("sec", 8L, 8L),
                            FieldSpec("frac", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Bintime(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sec)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.frac)
                },
            )

        public fun typeLayout(): StructTypeLayout<Bintime> = TYPE_LAYOUT
    }
}

public open class Clockinfo(
    /**
     * clock frequency
     */
    public var hz: CInt,
    /**
     * micro-seconds per hz tick
     */
    public var tick: CInt,
    public var spare: CInt,
    /**
     * statistics clock frequency
     */
    public var stathz: CInt,
    /**
     * profiling clock frequency
     */
    public var profhz: CInt,
) {
    public open fun clone(): Clockinfo = Clockinfo(hz, tick, spare, stathz, profhz)

    override fun toString(): String = "clockinfo { hz: $hz, tick: $tick, spare: $spare, stathz: $stathz, profhz: $profhz }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Clockinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Clockinfo",
                    fields =
                        listOf(
                            FieldSpec("hz", 4L, 4L),
                            FieldSpec("tick", 4L, 4L),
                            FieldSpec("spare", 4L, 4L),
                            FieldSpec("stathz", 4L, 4L),
                            FieldSpec("profhz", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Clockinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.hz)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.tick)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.spare)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.stathz)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.profhz)
                },
            )

        public fun typeLayout(): StructTypeLayout<Clockinfo> = TYPE_LAYOUT
    }
}

public open class CAnonymousStailqEntryDevstat internal constructor(
    stqeNextCtorArg: MutPtr,
) {
    public var stqeNext: MutPtr = stqeNextCtorArg
        internal set

    public open fun clone(): CAnonymousStailqEntryDevstat = CAnonymousStailqEntryDevstat(stqeNext)

    override fun toString(): String = "__c_anonymous_stailq_entry_devstat { stqe_next: $stqeNext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousStailqEntryDevstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousStailqEntryDevstat",
                    fields =
                        listOf(
                            FieldSpec("stqeNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousStailqEntryDevstat(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.stqeNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousStailqEntryDevstat> = TYPE_LAYOUT

        public operator fun invoke(
            stqeNext: MutPtr,
        ): CAnonymousStailqEntryDevstat =
            CAnonymousStailqEntryDevstat(
                stqeNextCtorArg = stqeNext,
            )
    }
}

public open class Devstat internal constructor(
    /**
     * Update sequence
     */
    public var sequence0: UInt,
    /**
     * Allocated entry
     */
    public var allocated: CInt,
    /**
     * started ops
     */
    public var startCount: UInt,
    /**
     * completed ops
     */
    public var endCount: UInt,
    /**
     * busy time unaccounted for since this time
     */
    public var busyFrom: Bintime,
    public var devLinks: CAnonymousStailqEntryDevstat,
    /**
     * Devstat device number.
     */
    public var deviceNumber: kotlin.UInt,
    public var deviceName: MutableList<CChar>,
    public var unitNumber: CInt,
    public var bytes: ULongArray,
    public var operations: ULongArray,
    public var duration: List<Bintime>,
    public var busyTime: Bintime,
    /**
     * Time the device was created.
     */
    public var creationTime: Bintime,
    /**
     * Block size, bytes
     */
    public var blockSize: kotlin.UInt,
    /**
     * The number of simple, ordered, and head of queue tags sent.
     */
    public var tagTypes: ULongArray,
    /**
     * Which statistics are supported by a given device.
     */
    public var flags: DevstatSupportFlags,
    /**
     * Device type
     */
    public var deviceType: DevstatTypeFlags,
    /**
     * Controls list pos.
     */
    public var priority: DevstatPriority,
    idCtorArg: ConstPtr,
    /**
     * Update sequence
     */
    public var sequence1: UInt,
) {
    /**
     * Identification for GEOM nodes
     */
    public var id: ConstPtr = idCtorArg
        internal set

    public open fun clone(): Devstat = Devstat(sequence0, allocated, startCount, endCount, busyFrom, devLinks, deviceNumber, deviceName.toMutableList(), unitNumber, bytes.copyOf(), operations.copyOf(), duration, busyTime, creationTime, blockSize, tagTypes.copyOf(), flags, deviceType, priority, id, sequence1)

    override fun toString(): String = "devstat { sequence0: $sequence0, allocated: $allocated, start_count: $startCount, end_count: $endCount, busy_from: $busyFrom, dev_links: $devLinks, device_number: $deviceNumber, device_name: $deviceName, unit_number: $unitNumber, bytes: ${bytes.asList()}, operations: ${operations.asList()}, duration: $duration, busy_time: $busyTime, creation_time: $creationTime, block_size: $blockSize, tag_types: ${tagTypes.asList()}, flags: $flags, device_type: $deviceType, priority: $priority, id: $id, sequence1: $sequence1 }"

    public companion object {
        public operator fun invoke(
            sequence0: UInt,
            allocated: CInt,
            startCount: UInt,
            endCount: UInt,
            busyFrom: Bintime,
            devLinks: CAnonymousStailqEntryDevstat,
            deviceNumber: kotlin.UInt,
            deviceName: MutableList<CChar>,
            unitNumber: CInt,
            bytes: ULongArray,
            operations: ULongArray,
            duration: List<Bintime>,
            busyTime: Bintime,
            creationTime: Bintime,
            blockSize: kotlin.UInt,
            tagTypes: ULongArray,
            flags: DevstatSupportFlags,
            deviceType: DevstatTypeFlags,
            priority: DevstatPriority,
            id: ConstPtr,
            sequence1: UInt,
        ): Devstat =
            Devstat(
                sequence0 = sequence0,
                allocated = allocated,
                startCount = startCount,
                endCount = endCount,
                busyFrom = busyFrom,
                devLinks = devLinks,
                deviceNumber = deviceNumber,
                deviceName = deviceName,
                unitNumber = unitNumber,
                bytes = bytes,
                operations = operations,
                duration = duration,
                busyTime = busyTime,
                creationTime = creationTime,
                blockSize = blockSize,
                tagTypes = tagTypes,
                flags = flags,
                deviceType = deviceType,
                priority = priority,
                idCtorArg = id,
                sequence1 = sequence1,
            )
    }
}

public open class DevstatMatch(
    public var matchFields: DevstatMatchFlags,
    public var deviceType: DevstatTypeFlags,
    public var numMatchCategories: CInt,
) {
    public open fun clone(): DevstatMatch = DevstatMatch(matchFields, deviceType, numMatchCategories)

    override fun toString(): String = "devstat_match { match_fields: $matchFields, device_type: $deviceType, num_match_categories: $numMatchCategories }"

    public companion object
}

public open class DevstatMatchTable internal constructor(
    matchStrCtorArg: ConstPtr,
    public var type: DevstatTypeFlags,
    public var matchField: DevstatMatchFlags,
) {
    public var matchStr: ConstPtr = matchStrCtorArg
        internal set

    public open fun clone(): DevstatMatchTable = DevstatMatchTable(matchStr, type, matchField)

    override fun toString(): String = "devstat_match_table { match_str: $matchStr, type_: $type, match_field: $matchField }"

    public companion object {
        public operator fun invoke(
            matchStr: ConstPtr,
            type: DevstatTypeFlags,
            matchField: DevstatMatchFlags,
        ): DevstatMatchTable =
            DevstatMatchTable(
                matchStrCtorArg = matchStr,
                type = type,
                matchField = matchField,
            )
    }
}

public open class DeviceSelection(
    public var deviceNumber: kotlin.UInt,
    public var deviceName: MutableList<CChar>,
    public var unitNumber: CInt,
    public var selected: CInt,
    public var bytes: kotlin.ULong,
    public var position: CInt,
) {
    public open fun clone(): DeviceSelection = DeviceSelection(deviceNumber, deviceName.toMutableList(), unitNumber, selected, bytes, position)

    override fun toString(): String = "device_selection { device_number: $deviceNumber, device_name: $deviceName, unit_number: $unitNumber, selected: $selected, bytes: $bytes, position: $position }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DeviceSelection> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DeviceSelection",
                    fields =
                        listOf(
                            FieldSpec("deviceNumber", 4L, 4L),
                            FieldSpec("deviceName", ((DEVSTAT_NAME_LEN.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("unitNumber", 4L, 4L),
                            FieldSpec("selected", 4L, 4L),
                            FieldSpec("bytes", 8L, 8L),
                            FieldSpec("position", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DeviceSelection(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (DEVSTAT_NAME_LEN.toUsize()).toIndex())).readNative(addr + 4L).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unitNumber")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("selected")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytes")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("position")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.deviceNumber)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (DEVSTAT_NAME_LEN.toUsize()).toIndex())).writeNative(addr + 4L, value.deviceName)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unitNumber"), value.unitNumber)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("selected"), value.selected)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytes"), value.bytes)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("position"), value.position)
                },
            )

        public fun typeLayout(): StructTypeLayout<DeviceSelection> = TYPE_LAYOUT
    }
}

public open class Devinfo internal constructor(
    devicesCtorArg: MutPtr,
    memPtrCtorArg: MutPtr,
    public var generation: CLong,
    public var numdevs: CInt,
) {
    public var devices: MutPtr = devicesCtorArg
        internal set

    public var memPtr: MutPtr = memPtrCtorArg
        internal set

    public open fun clone(): Devinfo = Devinfo(devices, memPtr, generation, numdevs)

    override fun toString(): String = "devinfo { devices: $devices, mem_ptr: $memPtr, generation: $generation, numdevs: $numdevs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Devinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Devinfo",
                    fields =
                        listOf(
                            FieldSpec("devices", 8L, 8L),
                            FieldSpec("memPtr", 8L, 8L),
                            FieldSpec("generation", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("numdevs", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Devinfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("generation")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numdevs")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.devices)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.memPtr)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("generation"), value.generation)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numdevs"), value.numdevs)
                },
            )

        public fun typeLayout(): StructTypeLayout<Devinfo> = TYPE_LAYOUT

        public operator fun invoke(
            devices: MutPtr,
            memPtr: MutPtr,
            generation: CLong,
            numdevs: CInt,
        ): Devinfo =
            Devinfo(
                devicesCtorArg = devices,
                memPtrCtorArg = memPtr,
                generation = generation,
                numdevs = numdevs,
            )
    }
}

public open class Sockcred2(
    public var scVersion: CInt,
    public var scPid: PidT,
    public var scUid: UidT,
    public var scEuid: UidT,
    public var scGid: GidT,
    public var scEgid: GidT,
    public var scNgroups: CInt,
    public var scGroups: UIntArray,
) {
    public open fun clone(): Sockcred2 = Sockcred2(scVersion, scPid, scUid, scEuid, scGid, scEgid, scNgroups, scGroups.copyOf())

    override fun toString(): String = "sockcred2 { sc_version: $scVersion, sc_pid: $scPid, sc_uid: $scUid, sc_euid: $scEuid, sc_gid: $scGid, sc_egid: $scEgid, sc_ngroups: $scNgroups, sc_groups: ${scGroups.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockcred2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockcred2",
                    fields =
                        listOf(
                            FieldSpec("scVersion", 4L, 4L),
                            FieldSpec("scPid", 4L, 4L),
                            FieldSpec("scUid", 4L, 4L),
                            FieldSpec("scEuid", 4L, 4L),
                            FieldSpec("scGid", 4L, 4L),
                            FieldSpec("scEgid", 4L, 4L),
                            FieldSpec("scNgroups", 4L, 4L),
                            FieldSpec("scGroups", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockcred2(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uIntArray(1)).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.scVersion)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.scPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.scUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.scEuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.scGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.scEgid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.scNgroups)
                    (PrimitiveArrayLayouts.uIntArray(1)).writeNative(addr + 28L, value.scGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockcred2> = TYPE_LAYOUT
    }
}

public open class Ifconf(
    public var ifcLen: CInt,
    public var ifcIfcu: CAnonymousIfcIfcu,
) {
    public open fun clone(): Ifconf = Ifconf(ifcLen, ifcIfcu)

    override fun toString(): String = "ifconf { ifc_len: $ifcLen, ifc_ifcu: $ifcIfcu }"

    public companion object
}

public open class AuMaskT(
    public var amSuccess: CUint,
    public var amFailure: CUint,
) {
    public open fun clone(): AuMaskT = AuMaskT(amSuccess, amFailure)

    override fun toString(): String = "au_mask_t { am_success: $amSuccess, am_failure: $amFailure }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AuMaskT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AuMaskT",
                    fields =
                        listOf(
                            FieldSpec("amSuccess", 4L, 4L),
                            FieldSpec("amFailure", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AuMaskT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.amSuccess)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.amFailure)
                },
            )

        public fun typeLayout(): StructTypeLayout<AuMaskT> = TYPE_LAYOUT
    }
}

public open class AuTidT(
    public var port: kotlin.UInt,
    public var machine: kotlin.UInt,
) {
    public open fun clone(): AuTidT = AuTidT(port, machine)

    override fun toString(): String = "au_tid_t { port: $port, machine: $machine }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AuTidT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AuTidT",
                    fields =
                        listOf(
                            FieldSpec("port", 4L, 4L),
                            FieldSpec("machine", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AuTidT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.port)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.machine)
                },
            )

        public fun typeLayout(): StructTypeLayout<AuTidT> = TYPE_LAYOUT
    }
}

public open class AuditinfoT(
    public var aiAuid: AuIdT,
    public var aiMask: AuMaskT,
    public var aiTermid: AuTidT,
    public var aiAsid: AuAsidT,
) {
    public open fun clone(): AuditinfoT = AuditinfoT(aiAuid, aiMask, aiTermid, aiAsid)

    override fun toString(): String = "auditinfo_t { ai_auid: $aiAuid, ai_mask: $aiMask, ai_termid: $aiTermid, ai_asid: $aiAsid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AuditinfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AuditinfoT",
                    fields =
                        listOf(
                            FieldSpec("aiAuid", 4L, 4L),
                            FieldSpec("aiMask", 8L, 4L),
                            FieldSpec("aiTermid", 8L, 4L),
                            FieldSpec("aiAsid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AuditinfoT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (AuMaskT.typeLayout()).readNative(addr + 4L),
                        (AuTidT.typeLayout()).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.aiAuid)
                    (AuMaskT.typeLayout()).writeNative(addr + 4L, value.aiMask)
                    (AuTidT.typeLayout()).writeNative(addr + 12L, value.aiTermid)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.aiAsid)
                },
            )

        public fun typeLayout(): StructTypeLayout<AuditinfoT> = TYPE_LAYOUT
    }
}

public open class TcpFastopen(
    public var enable: CInt,
    public var psk: UByteArray,
) {
    public open fun clone(): TcpFastopen = TcpFastopen(enable, psk.copyOf())

    override fun toString(): String = "tcp_fastopen { enable: $enable, psk: ${psk.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TcpFastopen> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TcpFastopen",
                    fields =
                        listOf(
                            FieldSpec("enable", 4L, 4L),
                            FieldSpec("psk", ((TCP_FASTOPEN_PSK_LEN.toUsize()).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TcpFastopen(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray((TCP_FASTOPEN_PSK_LEN.toUsize()).toIndex())).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.enable)
                    (PrimitiveArrayLayouts.uByteArray((TCP_FASTOPEN_PSK_LEN.toUsize()).toIndex())).writeNative(addr + 4L, value.psk)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpFastopen> = TYPE_LAYOUT
    }
}

public open class TcpFunctionSet(
    public var functionSetName: MutableList<CChar>,
    public var pcbcnt: kotlin.UInt,
) {
    public open fun clone(): TcpFunctionSet = TcpFunctionSet(functionSetName.toMutableList(), pcbcnt)

    override fun toString(): String = "tcp_function_set { function_set_name: $functionSetName, pcbcnt: $pcbcnt }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TcpFunctionSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TcpFunctionSet",
                    fields =
                        listOf(
                            FieldSpec("functionSetName", ((TCP_FUNCTION_NAME_LEN_MAX.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("pcbcnt", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TcpFunctionSet(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (TCP_FUNCTION_NAME_LEN_MAX.toUsize()).toIndex())).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pcbcnt")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (TCP_FUNCTION_NAME_LEN_MAX.toUsize()).toIndex())).writeNative(addr, value.functionSetName)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pcbcnt"), value.pcbcnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpFunctionSet> = TYPE_LAYOUT
    }
}

// Note: this structure will change in a backwards-incompatible way in
// FreeBSD 15.
public open class TcpInfo(
    public var tcpiState: UByte,
    public var tcpiCaState: UByte,
    public var tcpiRetransmits: UByte,
    public var tcpiProbes: UByte,
    public var tcpiBackoff: UByte,
    public var tcpiOptions: UByte,
    public var tcpSndWscale: UByte,
    public var tcpRcvWscale: UByte,
    public var tcpiRto: kotlin.UInt,
    public var tcpiAto: kotlin.UInt,
    public var tcpiSndMss: kotlin.UInt,
    public var tcpiRcvMss: kotlin.UInt,
    public var tcpiUnacked: kotlin.UInt,
    public var tcpiSacked: kotlin.UInt,
    public var tcpiLost: kotlin.UInt,
    public var tcpiRetrans: kotlin.UInt,
    public var tcpiFackets: kotlin.UInt,
    public var tcpiLastDataSent: kotlin.UInt,
    public var tcpiLastAckSent: kotlin.UInt,
    public var tcpiLastDataRecv: kotlin.UInt,
    public var tcpiLastAckRecv: kotlin.UInt,
    public var tcpiPmtu: kotlin.UInt,
    public var tcpiRcvSsthresh: kotlin.UInt,
    public var tcpiRtt: kotlin.UInt,
    public var tcpiRttvar: kotlin.UInt,
    public var tcpiSndSsthresh: kotlin.UInt,
    public var tcpiSndCwnd: kotlin.UInt,
    public var tcpiAdvmss: kotlin.UInt,
    public var tcpiReordering: kotlin.UInt,
    public var tcpiRcvRtt: kotlin.UInt,
    public var tcpiRcvSpace: kotlin.UInt,
    public var tcpiSndWnd: kotlin.UInt,
    public var tcpiSndBwnd: kotlin.UInt,
    public var tcpiSndNxt: kotlin.UInt,
    public var tcpiRcvNxt: kotlin.UInt,
    public var tcpiToeTid: kotlin.UInt,
    public var tcpiSndRexmitpack: kotlin.UInt,
    public var tcpiRcvOoopack: kotlin.UInt,
    public var tcpiSndZerowin: kotlin.UInt,
    public var tcpiDeliveredCe: kotlin.UInt,
    public var tcpiReceivedCe: kotlin.UInt,
    public var tcpiDeliveredE1Bytes: kotlin.UInt,
    public var tcpiDeliveredE0Bytes: kotlin.UInt,
    public var tcpiDeliveredCeBytes: kotlin.UInt,
    public var tcpiReceivedE1Bytes: kotlin.UInt,
    public var tcpiReceivedE0Bytes: kotlin.UInt,
    public var tcpiReceivedCeBytes: kotlin.UInt,
    public var tcpiTotalTlp: kotlin.UInt,
    public var tcpiTotalTlpBytes: kotlin.ULong,
    public var tcpiSndUna: kotlin.UInt,
    public var tcpiSndMax: kotlin.UInt,
    public var tcpiRcvNumsacks: kotlin.UInt,
    public var tcpiRcvAdv: kotlin.UInt,
    public var tcpiDupacks: kotlin.UInt,
    public var tcpiPad: UIntArray,
) {
    public open fun clone(): TcpInfo = TcpInfo(tcpiState, tcpiCaState, tcpiRetransmits, tcpiProbes, tcpiBackoff, tcpiOptions, tcpSndWscale, tcpRcvWscale, tcpiRto, tcpiAto, tcpiSndMss, tcpiRcvMss, tcpiUnacked, tcpiSacked, tcpiLost, tcpiRetrans, tcpiFackets, tcpiLastDataSent, tcpiLastAckSent, tcpiLastDataRecv, tcpiLastAckRecv, tcpiPmtu, tcpiRcvSsthresh, tcpiRtt, tcpiRttvar, tcpiSndSsthresh, tcpiSndCwnd, tcpiAdvmss, tcpiReordering, tcpiRcvRtt, tcpiRcvSpace, tcpiSndWnd, tcpiSndBwnd, tcpiSndNxt, tcpiRcvNxt, tcpiToeTid, tcpiSndRexmitpack, tcpiRcvOoopack, tcpiSndZerowin, tcpiDeliveredCe, tcpiReceivedCe, tcpiDeliveredE1Bytes, tcpiDeliveredE0Bytes, tcpiDeliveredCeBytes, tcpiReceivedE1Bytes, tcpiReceivedE0Bytes, tcpiReceivedCeBytes, tcpiTotalTlp, tcpiTotalTlpBytes, tcpiSndUna, tcpiSndMax, tcpiRcvNumsacks, tcpiRcvAdv, tcpiDupacks, tcpiPad.copyOf())

    override fun toString(): String = "tcp_info { tcpi_state: $tcpiState, __tcpi_ca_state: $tcpiCaState, __tcpi_retransmits: $tcpiRetransmits, __tcpi_probes: $tcpiProbes, __tcpi_backoff: $tcpiBackoff, tcpi_options: $tcpiOptions, tcp_snd_wscale: $tcpSndWscale, tcp_rcv_wscale: $tcpRcvWscale, tcpi_rto: $tcpiRto, __tcpi_ato: $tcpiAto, tcpi_snd_mss: $tcpiSndMss, tcpi_rcv_mss: $tcpiRcvMss, __tcpi_unacked: $tcpiUnacked, __tcpi_sacked: $tcpiSacked, __tcpi_lost: $tcpiLost, __tcpi_retrans: $tcpiRetrans, __tcpi_fackets: $tcpiFackets, __tcpi_last_data_sent: $tcpiLastDataSent, __tcpi_last_ack_sent: $tcpiLastAckSent, tcpi_last_data_recv: $tcpiLastDataRecv, __tcpi_last_ack_recv: $tcpiLastAckRecv, __tcpi_pmtu: $tcpiPmtu, __tcpi_rcv_ssthresh: $tcpiRcvSsthresh, tcpi_rtt: $tcpiRtt, tcpi_rttvar: $tcpiRttvar, tcpi_snd_ssthresh: $tcpiSndSsthresh, tcpi_snd_cwnd: $tcpiSndCwnd, __tcpi_advmss: $tcpiAdvmss, __tcpi_reordering: $tcpiReordering, __tcpi_rcv_rtt: $tcpiRcvRtt, tcpi_rcv_space: $tcpiRcvSpace, tcpi_snd_wnd: $tcpiSndWnd, tcpi_snd_bwnd: $tcpiSndBwnd, tcpi_snd_nxt: $tcpiSndNxt, tcpi_rcv_nxt: $tcpiRcvNxt, tcpi_toe_tid: $tcpiToeTid, tcpi_snd_rexmitpack: $tcpiSndRexmitpack, tcpi_rcv_ooopack: $tcpiRcvOoopack, tcpi_snd_zerowin: $tcpiSndZerowin, tcpi_delivered_ce: $tcpiDeliveredCe, tcpi_received_ce: $tcpiReceivedCe, __tcpi_delivered_e1_bytes: $tcpiDeliveredE1Bytes, __tcpi_delivered_e0_bytes: $tcpiDeliveredE0Bytes, __tcpi_delivered_ce_bytes: $tcpiDeliveredCeBytes, __tcpi_received_e1_bytes: $tcpiReceivedE1Bytes, __tcpi_received_e0_bytes: $tcpiReceivedE0Bytes, __tcpi_received_ce_bytes: $tcpiReceivedCeBytes, tcpi_total_tlp: $tcpiTotalTlp, tcpi_total_tlp_bytes: $tcpiTotalTlpBytes, tcpi_snd_una: $tcpiSndUna, tcpi_snd_max: $tcpiSndMax, tcpi_rcv_numsacks: $tcpiRcvNumsacks, tcpi_rcv_adv: $tcpiRcvAdv, tcpi_dupacks: $tcpiDupacks, __tcpi_pad: ${tcpiPad.asList()} }"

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
                            FieldSpec("tcpSndWscale", 1L, 1L),
                            FieldSpec("tcpRcvWscale", 1L, 1L),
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
                            FieldSpec("tcpiSndWnd", 4L, 4L),
                            FieldSpec("tcpiSndBwnd", 4L, 4L),
                            FieldSpec("tcpiSndNxt", 4L, 4L),
                            FieldSpec("tcpiRcvNxt", 4L, 4L),
                            FieldSpec("tcpiToeTid", 4L, 4L),
                            FieldSpec("tcpiSndRexmitpack", 4L, 4L),
                            FieldSpec("tcpiRcvOoopack", 4L, 4L),
                            FieldSpec("tcpiSndZerowin", 4L, 4L),
                            FieldSpec("tcpiDeliveredCe", 4L, 4L),
                            FieldSpec("tcpiReceivedCe", 4L, 4L),
                            FieldSpec("tcpiDeliveredE1Bytes", 4L, 4L),
                            FieldSpec("tcpiDeliveredE0Bytes", 4L, 4L),
                            FieldSpec("tcpiDeliveredCeBytes", 4L, 4L),
                            FieldSpec("tcpiReceivedE1Bytes", 4L, 4L),
                            FieldSpec("tcpiReceivedE0Bytes", 4L, 4L),
                            FieldSpec("tcpiReceivedCeBytes", 4L, 4L),
                            FieldSpec("tcpiTotalTlp", 4L, 4L),
                            FieldSpec("tcpiTotalTlpBytes", 8L, 8L),
                            FieldSpec("tcpiSndUna", 4L, 4L),
                            FieldSpec("tcpiSndMax", 4L, 4L),
                            FieldSpec("tcpiRcvNumsacks", 4L, 4L),
                            FieldSpec("tcpiRcvAdv", 4L, 4L),
                            FieldSpec("tcpiDupacks", 4L, 4L),
                            FieldSpec("tcpiPad", 40L, 4L),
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
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveLayouts.U32).readNative(addr + 108L),
                        (PrimitiveLayouts.U32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (PrimitiveLayouts.U32).readNative(addr + 124L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 132L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.U32).readNative(addr + 140L),
                        (PrimitiveLayouts.U32).readNative(addr + 144L),
                        (PrimitiveLayouts.U32).readNative(addr + 148L),
                        (PrimitiveLayouts.U32).readNative(addr + 152L),
                        (PrimitiveLayouts.U32).readNative(addr + 156L),
                        (PrimitiveLayouts.U32).readNative(addr + 160L),
                        (PrimitiveLayouts.U32).readNative(addr + 164L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U32).readNative(addr + 176L),
                        (PrimitiveLayouts.U32).readNative(addr + 180L),
                        (PrimitiveLayouts.U32).readNative(addr + 184L),
                        (PrimitiveLayouts.U32).readNative(addr + 188L),
                        (PrimitiveLayouts.U32).readNative(addr + 192L),
                        (PrimitiveArrayLayouts.uIntArray(10)).readNative(addr + 196L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.tcpiState)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.tcpiCaState)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.tcpiRetransmits)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.tcpiProbes)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.tcpiBackoff)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.tcpiOptions)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.tcpSndWscale)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.tcpRcvWscale)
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
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.tcpiSndWnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.tcpiSndBwnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 108L, value.tcpiSndNxt)
                    (PrimitiveLayouts.U32).writeNative(addr + 112L, value.tcpiRcvNxt)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.tcpiToeTid)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.tcpiSndRexmitpack)
                    (PrimitiveLayouts.U32).writeNative(addr + 124L, value.tcpiRcvOoopack)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.tcpiSndZerowin)
                    (PrimitiveLayouts.U32).writeNative(addr + 132L, value.tcpiDeliveredCe)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.tcpiReceivedCe)
                    (PrimitiveLayouts.U32).writeNative(addr + 140L, value.tcpiDeliveredE1Bytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 144L, value.tcpiDeliveredE0Bytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 148L, value.tcpiDeliveredCeBytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 152L, value.tcpiReceivedE1Bytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 156L, value.tcpiReceivedE0Bytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 160L, value.tcpiReceivedCeBytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 164L, value.tcpiTotalTlp)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.tcpiTotalTlpBytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 176L, value.tcpiSndUna)
                    (PrimitiveLayouts.U32).writeNative(addr + 180L, value.tcpiSndMax)
                    (PrimitiveLayouts.U32).writeNative(addr + 184L, value.tcpiRcvNumsacks)
                    (PrimitiveLayouts.U32).writeNative(addr + 188L, value.tcpiRcvAdv)
                    (PrimitiveLayouts.U32).writeNative(addr + 192L, value.tcpiDupacks)
                    (PrimitiveArrayLayouts.uIntArray(10)).writeNative(addr + 196L, value.tcpiPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpInfo> = TYPE_LAYOUT
    }
}

public open class UmtxTime(
    public var timeout: Timespec,
    public var flags: kotlin.UInt,
    public var clockid: kotlin.UInt,
) {
    public open fun clone(): UmtxTime = UmtxTime(timeout.clone(), flags, clockid)

    override fun toString(): String = "_umtx_time { _timeout: $timeout, _flags: $flags, _clockid: $clockid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UmtxTime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UmtxTime",
                    fields =
                        listOf(
                            FieldSpec("timeout", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("clockid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UmtxTime(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("timeout")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("clockid")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("timeout"), value.timeout)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags"), value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("clockid"), value.clockid)
                },
            )

        public fun typeLayout(): StructTypeLayout<UmtxTime> = TYPE_LAYOUT
    }
}

public open class ShmLargepageConf(
    public var psind: CInt,
    public var allocPolicy: CInt,
    public var pad: MutableList<CInt>,
) {
    public open fun clone(): ShmLargepageConf = ShmLargepageConf(psind, allocPolicy, pad.toMutableList())

    override fun toString(): String = "shm_largepage_conf { psind: $psind, alloc_policy: $allocPolicy, __pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmLargepageConf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmLargepageConf",
                    fields =
                        listOf(
                            FieldSpec("psind", 4L, 4L),
                            FieldSpec("allocPolicy", 4L, 4L),
                            FieldSpec("pad", 40L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmLargepageConf(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 10)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.psind)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.allocPolicy)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 10)).writeNative(addr + 8L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmLargepageConf> = TYPE_LAYOUT
    }
}

public open class MemoryType(
    public var priva: MutableList<UintptrT>,
    public var privb: MutableList<UintptrT>,
) {
    public open fun clone(): MemoryType = MemoryType(priva.toMutableList(), privb.toMutableList())

    override fun toString(): String = "memory_type { __priva: $priva, __privb: $privb }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MemoryType> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MemoryType",
                    fields =
                        listOf(
                            FieldSpec("priva", ((32).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("privb", ((26).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MemoryType(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priva")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 26)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("privb")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priva"), value.priva)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 26)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("privb"), value.privb)
                },
            )

        public fun typeLayout(): StructTypeLayout<MemoryType> = TYPE_LAYOUT
    }
}

public open class MemoryTypeList(
    public var priv: MutableList<UintptrT>,
) {
    public open fun clone(): MemoryTypeList = MemoryTypeList(priv.toMutableList())

    override fun toString(): String = "memory_type_list { __priv: $priv }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MemoryTypeList> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MemoryTypeList",
                    fields =
                        listOf(
                            FieldSpec("priv", ((2).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MemoryTypeList(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priv"), value.priv)
                },
            )

        public fun typeLayout(): StructTypeLayout<MemoryTypeList> = TYPE_LAYOUT
    }
}

public open class Pidfh(
    public var priva: List<MutableList<UintptrT>>,
    public var privb: MutableList<UintptrT>,
) {
    public open fun clone(): Pidfh = Pidfh(priva, privb.toMutableList())

    override fun toString(): String = "pidfh { __priva: $priva, __privb: $privb }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Pidfh> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Pidfh",
                    fields =
                        listOf(
                            FieldSpec("priva", ((8).toLong() * (fixedListTypeLayout(PrimitiveLayouts.USIZE, 32)).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("privb", ((2).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Pidfh(
                        (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.USIZE, 32), 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priva")).map { it.toMutableList() },
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("privb")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.USIZE, 32), 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priva"), value.priva)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("privb"), value.privb)
                },
            )

        public fun typeLayout(): StructTypeLayout<Pidfh> = TYPE_LAYOUT
    }
}

public open class SctpEvent(
    public var seAssocId: SctpAssocT,
    public var seType: kotlin.UShort,
    public var seOn: UByte,
) {
    public open fun clone(): SctpEvent = SctpEvent(seAssocId, seType, seOn)

    override fun toString(): String = "sctp_event { se_assoc_id: $seAssocId, se_type: $seType, se_on: $seOn }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpEvent",
                    fields =
                        listOf(
                            FieldSpec("seAssocId", 4L, 4L),
                            FieldSpec("seType", 2L, 2L),
                            FieldSpec("seOn", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpEvent(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.seAssocId)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.seType)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.seOn)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpEvent> = TYPE_LAYOUT
    }
}

public open class SctpEventSubscribe(
    public var sctpDataIoEvent: UByte,
    public var sctpAssociationEvent: UByte,
    public var sctpAddressEvent: UByte,
    public var sctpSendFailureEvent: UByte,
    public var sctpPeerErrorEvent: UByte,
    public var sctpShutdownEvent: UByte,
    public var sctpPartialDeliveryEvent: UByte,
    public var sctpAdaptationLayerEvent: UByte,
    public var sctpAuthenticationEvent: UByte,
    public var sctpSenderDryEvent: UByte,
    public var sctpStreamResetEvent: UByte,
) {
    public open fun clone(): SctpEventSubscribe = SctpEventSubscribe(sctpDataIoEvent, sctpAssociationEvent, sctpAddressEvent, sctpSendFailureEvent, sctpPeerErrorEvent, sctpShutdownEvent, sctpPartialDeliveryEvent, sctpAdaptationLayerEvent, sctpAuthenticationEvent, sctpSenderDryEvent, sctpStreamResetEvent)

    override fun toString(): String = "sctp_event_subscribe { sctp_data_io_event: $sctpDataIoEvent, sctp_association_event: $sctpAssociationEvent, sctp_address_event: $sctpAddressEvent, sctp_send_failure_event: $sctpSendFailureEvent, sctp_peer_error_event: $sctpPeerErrorEvent, sctp_shutdown_event: $sctpShutdownEvent, sctp_partial_delivery_event: $sctpPartialDeliveryEvent, sctp_adaptation_layer_event: $sctpAdaptationLayerEvent, sctp_authentication_event: $sctpAuthenticationEvent, sctp_sender_dry_event: $sctpSenderDryEvent, sctp_stream_reset_event: $sctpStreamResetEvent }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpEventSubscribe> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpEventSubscribe",
                    fields =
                        listOf(
                            FieldSpec("sctpDataIoEvent", 1L, 1L),
                            FieldSpec("sctpAssociationEvent", 1L, 1L),
                            FieldSpec("sctpAddressEvent", 1L, 1L),
                            FieldSpec("sctpSendFailureEvent", 1L, 1L),
                            FieldSpec("sctpPeerErrorEvent", 1L, 1L),
                            FieldSpec("sctpShutdownEvent", 1L, 1L),
                            FieldSpec("sctpPartialDeliveryEvent", 1L, 1L),
                            FieldSpec("sctpAdaptationLayerEvent", 1L, 1L),
                            FieldSpec("sctpAuthenticationEvent", 1L, 1L),
                            FieldSpec("sctpSenderDryEvent", 1L, 1L),
                            FieldSpec("sctpStreamResetEvent", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpEventSubscribe(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveLayouts.U8).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + 9L),
                        (PrimitiveLayouts.U8).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sctpDataIoEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sctpAssociationEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.sctpAddressEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.sctpSendFailureEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.sctpPeerErrorEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.sctpShutdownEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.sctpPartialDeliveryEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.sctpAdaptationLayerEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 8L, value.sctpAuthenticationEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 9L, value.sctpSenderDryEvent)
                    (PrimitiveLayouts.U8).writeNative(addr + 10L, value.sctpStreamResetEvent)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpEventSubscribe> = TYPE_LAYOUT
    }
}

public open class SctpInitmsg(
    public var sinitNumOstreams: kotlin.UShort,
    public var sinitMaxInstreams: kotlin.UShort,
    public var sinitMaxAttempts: kotlin.UShort,
    public var sinitMaxInitTimeo: kotlin.UShort,
) {
    public open fun clone(): SctpInitmsg = SctpInitmsg(sinitNumOstreams, sinitMaxInstreams, sinitMaxAttempts, sinitMaxInitTimeo)

    override fun toString(): String = "sctp_initmsg { sinit_num_ostreams: $sinitNumOstreams, sinit_max_instreams: $sinitMaxInstreams, sinit_max_attempts: $sinitMaxAttempts, sinit_max_init_timeo: $sinitMaxInitTimeo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpInitmsg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpInitmsg",
                    fields =
                        listOf(
                            FieldSpec("sinitNumOstreams", 2L, 2L),
                            FieldSpec("sinitMaxInstreams", 2L, 2L),
                            FieldSpec("sinitMaxAttempts", 2L, 2L),
                            FieldSpec("sinitMaxInitTimeo", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpInitmsg(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinitNumOstreams)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinitMaxInstreams)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.sinitMaxAttempts)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.sinitMaxInitTimeo)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpInitmsg> = TYPE_LAYOUT
    }
}

public open class SctpSndrcvinfo(
    public var sinfoStream: kotlin.UShort,
    public var sinfoSsn: kotlin.UShort,
    public var sinfoFlags: kotlin.UShort,
    public var sinfoPpid: kotlin.UInt,
    public var sinfoContext: kotlin.UInt,
    public var sinfoTimetolive: kotlin.UInt,
    public var sinfoTsn: kotlin.UInt,
    public var sinfoCumtsn: kotlin.UInt,
    public var sinfoAssocId: SctpAssocT,
    public var sinfoKeynumber: kotlin.UShort,
    public var sinfoKeynumberValid: kotlin.UShort,
    public var reservePad: List<UByteArray>,
) {
    public open fun clone(): SctpSndrcvinfo = SctpSndrcvinfo(sinfoStream, sinfoSsn, sinfoFlags, sinfoPpid, sinfoContext, sinfoTimetolive, sinfoTsn, sinfoCumtsn, sinfoAssocId, sinfoKeynumber, sinfoKeynumberValid, reservePad)

    override fun toString(): String = "sctp_sndrcvinfo { sinfo_stream: $sinfoStream, sinfo_ssn: $sinfoSsn, sinfo_flags: $sinfoFlags, sinfo_ppid: $sinfoPpid, sinfo_context: $sinfoContext, sinfo_timetolive: $sinfoTimetolive, sinfo_tsn: $sinfoTsn, sinfo_cumtsn: $sinfoCumtsn, sinfo_assoc_id: $sinfoAssocId, sinfo_keynumber: $sinfoKeynumber, sinfo_keynumber_valid: $sinfoKeynumberValid, __reserve_pad: $reservePad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSndrcvinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSndrcvinfo",
                    fields =
                        listOf(
                            FieldSpec("sinfoStream", 2L, 2L),
                            FieldSpec("sinfoSsn", 2L, 2L),
                            FieldSpec("sinfoFlags", 2L, 2L),
                            FieldSpec("sinfoPpid", 4L, 4L),
                            FieldSpec("sinfoContext", 4L, 4L),
                            FieldSpec("sinfoTimetolive", 4L, 4L),
                            FieldSpec("sinfoTsn", 4L, 4L),
                            FieldSpec("sinfoCumtsn", 4L, 4L),
                            FieldSpec("sinfoAssocId", 4L, 4L),
                            FieldSpec("sinfoKeynumber", 2L, 2L),
                            FieldSpec("sinfoKeynumberValid", 2L, 2L),
                            FieldSpec("reservePad", 92L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSndrcvinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U16).readNative(addr + 32L),
                        (PrimitiveLayouts.U16).readNative(addr + 34L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(23), 4)).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinfoStream)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinfoSsn)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.sinfoFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sinfoPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.sinfoContext)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.sinfoTimetolive)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.sinfoTsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.sinfoCumtsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.sinfoAssocId)
                    (PrimitiveLayouts.U16).writeNative(addr + 32L, value.sinfoKeynumber)
                    (PrimitiveLayouts.U16).writeNative(addr + 34L, value.sinfoKeynumberValid)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(23), 4)).writeNative(addr + 36L, value.reservePad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSndrcvinfo> = TYPE_LAYOUT
    }
}

public open class SctpExtrcvinfo(
    public var sinfoStream: kotlin.UShort,
    public var sinfoSsn: kotlin.UShort,
    public var sinfoFlags: kotlin.UShort,
    public var sinfoPpid: kotlin.UInt,
    public var sinfoContext: kotlin.UInt,
    public var sinfoTimetolive: kotlin.UInt,
    public var sinfoTsn: kotlin.UInt,
    public var sinfoCumtsn: kotlin.UInt,
    public var sinfoAssocId: SctpAssocT,
    public var serinfoNextFlags: kotlin.UShort,
    public var serinfoNextStream: kotlin.UShort,
    public var serinfoNextAid: kotlin.UInt,
    public var serinfoNextLength: kotlin.UInt,
    public var serinfoNextPpid: kotlin.UInt,
    public var sinfoKeynumber: kotlin.UShort,
    public var sinfoKeynumberValid: kotlin.UShort,
    public var reservePad: List<UByteArray>,
) {
    public open fun clone(): SctpExtrcvinfo = SctpExtrcvinfo(sinfoStream, sinfoSsn, sinfoFlags, sinfoPpid, sinfoContext, sinfoTimetolive, sinfoTsn, sinfoCumtsn, sinfoAssocId, serinfoNextFlags, serinfoNextStream, serinfoNextAid, serinfoNextLength, serinfoNextPpid, sinfoKeynumber, sinfoKeynumberValid, reservePad)

    override fun toString(): String = "sctp_extrcvinfo { sinfo_stream: $sinfoStream, sinfo_ssn: $sinfoSsn, sinfo_flags: $sinfoFlags, sinfo_ppid: $sinfoPpid, sinfo_context: $sinfoContext, sinfo_timetolive: $sinfoTimetolive, sinfo_tsn: $sinfoTsn, sinfo_cumtsn: $sinfoCumtsn, sinfo_assoc_id: $sinfoAssocId, serinfo_next_flags: $serinfoNextFlags, serinfo_next_stream: $serinfoNextStream, serinfo_next_aid: $serinfoNextAid, serinfo_next_length: $serinfoNextLength, serinfo_next_ppid: $serinfoNextPpid, sinfo_keynumber: $sinfoKeynumber, sinfo_keynumber_valid: $sinfoKeynumberValid, __reserve_pad: $reservePad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpExtrcvinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpExtrcvinfo",
                    fields =
                        listOf(
                            FieldSpec("sinfoStream", 2L, 2L),
                            FieldSpec("sinfoSsn", 2L, 2L),
                            FieldSpec("sinfoFlags", 2L, 2L),
                            FieldSpec("sinfoPpid", 4L, 4L),
                            FieldSpec("sinfoContext", 4L, 4L),
                            FieldSpec("sinfoTimetolive", 4L, 4L),
                            FieldSpec("sinfoTsn", 4L, 4L),
                            FieldSpec("sinfoCumtsn", 4L, 4L),
                            FieldSpec("sinfoAssocId", 4L, 4L),
                            FieldSpec("serinfoNextFlags", 2L, 2L),
                            FieldSpec("serinfoNextStream", 2L, 2L),
                            FieldSpec("serinfoNextAid", 4L, 4L),
                            FieldSpec("serinfoNextLength", 4L, 4L),
                            FieldSpec("serinfoNextPpid", 4L, 4L),
                            FieldSpec("sinfoKeynumber", 2L, 2L),
                            FieldSpec("sinfoKeynumberValid", 2L, 2L),
                            FieldSpec("reservePad", 76L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpExtrcvinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U16).readNative(addr + 32L),
                        (PrimitiveLayouts.U16).readNative(addr + 34L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U16).readNative(addr + 48L),
                        (PrimitiveLayouts.U16).readNative(addr + 50L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(19), 4)).readNative(addr + 52L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinfoStream)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinfoSsn)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.sinfoFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sinfoPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.sinfoContext)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.sinfoTimetolive)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.sinfoTsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.sinfoCumtsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.sinfoAssocId)
                    (PrimitiveLayouts.U16).writeNative(addr + 32L, value.serinfoNextFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 34L, value.serinfoNextStream)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.serinfoNextAid)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.serinfoNextLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.serinfoNextPpid)
                    (PrimitiveLayouts.U16).writeNative(addr + 48L, value.sinfoKeynumber)
                    (PrimitiveLayouts.U16).writeNative(addr + 50L, value.sinfoKeynumberValid)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(19), 4)).writeNative(addr + 52L, value.reservePad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpExtrcvinfo> = TYPE_LAYOUT
    }
}

public open class SctpSndinfo(
    public var sndSid: kotlin.UShort,
    public var sndFlags: kotlin.UShort,
    public var sndPpid: kotlin.UInt,
    public var sndContext: kotlin.UInt,
    public var sndAssocId: SctpAssocT,
) {
    public open fun clone(): SctpSndinfo = SctpSndinfo(sndSid, sndFlags, sndPpid, sndContext, sndAssocId)

    override fun toString(): String = "sctp_sndinfo { snd_sid: $sndSid, snd_flags: $sndFlags, snd_ppid: $sndPpid, snd_context: $sndContext, snd_assoc_id: $sndAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSndinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSndinfo",
                    fields =
                        listOf(
                            FieldSpec("sndSid", 2L, 2L),
                            FieldSpec("sndFlags", 2L, 2L),
                            FieldSpec("sndPpid", 4L, 4L),
                            FieldSpec("sndContext", 4L, 4L),
                            FieldSpec("sndAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSndinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sndSid)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sndFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sndPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sndContext)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.sndAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSndinfo> = TYPE_LAYOUT
    }
}

public open class SctpPrinfo(
    public var prPolicy: kotlin.UShort,
    public var prValue: kotlin.UInt,
) {
    public open fun clone(): SctpPrinfo = SctpPrinfo(prPolicy, prValue)

    override fun toString(): String = "sctp_prinfo { pr_policy: $prPolicy, pr_value: $prValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpPrinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpPrinfo",
                    fields =
                        listOf(
                            FieldSpec("prPolicy", 2L, 2L),
                            FieldSpec("prValue", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpPrinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.prPolicy)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.prValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpPrinfo> = TYPE_LAYOUT
    }
}

public open class SctpDefaultPrinfo(
    public var prPolicy: kotlin.UShort,
    public var prValue: kotlin.UInt,
    public var prAssocId: SctpAssocT,
) {
    public open fun clone(): SctpDefaultPrinfo = SctpDefaultPrinfo(prPolicy, prValue, prAssocId)

    override fun toString(): String = "sctp_default_prinfo { pr_policy: $prPolicy, pr_value: $prValue, pr_assoc_id: $prAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpDefaultPrinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpDefaultPrinfo",
                    fields =
                        listOf(
                            FieldSpec("prPolicy", 2L, 2L),
                            FieldSpec("prValue", 4L, 4L),
                            FieldSpec("prAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpDefaultPrinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.prPolicy)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.prValue)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.prAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpDefaultPrinfo> = TYPE_LAYOUT
    }
}

public open class SctpAuthinfo(
    public var authKeynumber: kotlin.UShort,
) {
    public open fun clone(): SctpAuthinfo = SctpAuthinfo(authKeynumber)

    override fun toString(): String = "sctp_authinfo { auth_keynumber: $authKeynumber }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpAuthinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpAuthinfo",
                    fields =
                        listOf(
                            FieldSpec("authKeynumber", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpAuthinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.authKeynumber)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpAuthinfo> = TYPE_LAYOUT
    }
}

public open class SctpRcvinfo(
    public var rcvSid: kotlin.UShort,
    public var rcvSsn: kotlin.UShort,
    public var rcvFlags: kotlin.UShort,
    public var rcvPpid: kotlin.UInt,
    public var rcvTsn: kotlin.UInt,
    public var rcvCumtsn: kotlin.UInt,
    public var rcvContext: kotlin.UInt,
    public var rcvAssocId: SctpAssocT,
) {
    public open fun clone(): SctpRcvinfo = SctpRcvinfo(rcvSid, rcvSsn, rcvFlags, rcvPpid, rcvTsn, rcvCumtsn, rcvContext, rcvAssocId)

    override fun toString(): String = "sctp_rcvinfo { rcv_sid: $rcvSid, rcv_ssn: $rcvSsn, rcv_flags: $rcvFlags, rcv_ppid: $rcvPpid, rcv_tsn: $rcvTsn, rcv_cumtsn: $rcvCumtsn, rcv_context: $rcvContext, rcv_assoc_id: $rcvAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpRcvinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpRcvinfo",
                    fields =
                        listOf(
                            FieldSpec("rcvSid", 2L, 2L),
                            FieldSpec("rcvSsn", 2L, 2L),
                            FieldSpec("rcvFlags", 2L, 2L),
                            FieldSpec("rcvPpid", 4L, 4L),
                            FieldSpec("rcvTsn", 4L, 4L),
                            FieldSpec("rcvCumtsn", 4L, 4L),
                            FieldSpec("rcvContext", 4L, 4L),
                            FieldSpec("rcvAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpRcvinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.rcvSid)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.rcvSsn)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.rcvFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.rcvPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.rcvTsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.rcvCumtsn)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.rcvContext)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.rcvAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpRcvinfo> = TYPE_LAYOUT
    }
}

public open class SctpNxtinfo(
    public var nxtSid: kotlin.UShort,
    public var nxtFlags: kotlin.UShort,
    public var nxtPpid: kotlin.UInt,
    public var nxtLength: kotlin.UInt,
    public var nxtAssocId: SctpAssocT,
) {
    public open fun clone(): SctpNxtinfo = SctpNxtinfo(nxtSid, nxtFlags, nxtPpid, nxtLength, nxtAssocId)

    override fun toString(): String = "sctp_nxtinfo { nxt_sid: $nxtSid, nxt_flags: $nxtFlags, nxt_ppid: $nxtPpid, nxt_length: $nxtLength, nxt_assoc_id: $nxtAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpNxtinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpNxtinfo",
                    fields =
                        listOf(
                            FieldSpec("nxtSid", 2L, 2L),
                            FieldSpec("nxtFlags", 2L, 2L),
                            FieldSpec("nxtPpid", 4L, 4L),
                            FieldSpec("nxtLength", 4L, 4L),
                            FieldSpec("nxtAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpNxtinfo(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.nxtSid)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.nxtFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.nxtPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nxtLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.nxtAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpNxtinfo> = TYPE_LAYOUT
    }
}

public open class SctpRecvvRn(
    public var recvvRcvinfo: SctpRcvinfo,
    public var recvvNxtinfo: SctpNxtinfo,
) {
    public open fun clone(): SctpRecvvRn = SctpRecvvRn(recvvRcvinfo, recvvNxtinfo)

    override fun toString(): String = "sctp_recvv_rn { recvv_rcvinfo: $recvvRcvinfo, recvv_nxtinfo: $recvvNxtinfo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpRecvvRn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpRecvvRn",
                    fields =
                        listOf(
                            FieldSpec("recvvRcvinfo", 28L, 4L),
                            FieldSpec("recvvNxtinfo", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpRecvvRn(
                        (SctpRcvinfo.typeLayout()).readNative(addr),
                        (SctpNxtinfo.typeLayout()).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (SctpRcvinfo.typeLayout()).writeNative(addr, value.recvvRcvinfo)
                    (SctpNxtinfo.typeLayout()).writeNative(addr + 28L, value.recvvNxtinfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpRecvvRn> = TYPE_LAYOUT
    }
}

public open class SctpSendvSpa(
    public var sendvFlags: kotlin.UInt,
    public var sendvSndinfo: SctpSndinfo,
    public var sendvPrinfo: SctpPrinfo,
    public var sendvAuthinfo: SctpAuthinfo,
) {
    public open fun clone(): SctpSendvSpa = SctpSendvSpa(sendvFlags, sendvSndinfo, sendvPrinfo, sendvAuthinfo)

    override fun toString(): String = "sctp_sendv_spa { sendv_flags: $sendvFlags, sendv_sndinfo: $sendvSndinfo, sendv_prinfo: $sendvPrinfo, sendv_authinfo: $sendvAuthinfo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSendvSpa> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSendvSpa",
                    fields =
                        listOf(
                            FieldSpec("sendvFlags", 4L, 4L),
                            FieldSpec("sendvSndinfo", 16L, 4L),
                            FieldSpec("sendvPrinfo", 8L, 4L),
                            FieldSpec("sendvAuthinfo", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSendvSpa(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (SctpSndinfo.typeLayout()).readNative(addr + 4L),
                        (SctpPrinfo.typeLayout()).readNative(addr + 20L),
                        (SctpAuthinfo.typeLayout()).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.sendvFlags)
                    (SctpSndinfo.typeLayout()).writeNative(addr + 4L, value.sendvSndinfo)
                    (SctpPrinfo.typeLayout()).writeNative(addr + 20L, value.sendvPrinfo)
                    (SctpAuthinfo.typeLayout()).writeNative(addr + 28L, value.sendvAuthinfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSendvSpa> = TYPE_LAYOUT
    }
}

public open class SctpSndAllCompletes(
    public var sallStream: kotlin.UShort,
    public var sallFlags: kotlin.UShort,
    public var sallPpid: kotlin.UInt,
    public var sallContext: kotlin.UInt,
    public var sallNumSent: kotlin.UInt,
    public var sallNumFailed: kotlin.UInt,
) {
    public open fun clone(): SctpSndAllCompletes = SctpSndAllCompletes(sallStream, sallFlags, sallPpid, sallContext, sallNumSent, sallNumFailed)

    override fun toString(): String = "sctp_snd_all_completes { sall_stream: $sallStream, sall_flags: $sallFlags, sall_ppid: $sallPpid, sall_context: $sallContext, sall_num_sent: $sallNumSent, sall_num_failed: $sallNumFailed }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSndAllCompletes> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSndAllCompletes",
                    fields =
                        listOf(
                            FieldSpec("sallStream", 2L, 2L),
                            FieldSpec("sallFlags", 2L, 2L),
                            FieldSpec("sallPpid", 4L, 4L),
                            FieldSpec("sallContext", 4L, 4L),
                            FieldSpec("sallNumSent", 4L, 4L),
                            FieldSpec("sallNumFailed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSndAllCompletes(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sallStream)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sallFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sallPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sallContext)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.sallNumSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.sallNumFailed)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSndAllCompletes> = TYPE_LAYOUT
    }
}

public open class SctpPcbinfo(
    public var epCount: kotlin.UInt,
    public var asocCount: kotlin.UInt,
    public var laddrCount: kotlin.UInt,
    public var raddrCount: kotlin.UInt,
    public var chkCount: kotlin.UInt,
    public var readqCount: kotlin.UInt,
    public var freeChunks: kotlin.UInt,
    public var streamOque: kotlin.UInt,
) {
    public open fun clone(): SctpPcbinfo = SctpPcbinfo(epCount, asocCount, laddrCount, raddrCount, chkCount, readqCount, freeChunks, streamOque)

    override fun toString(): String = "sctp_pcbinfo { ep_count: $epCount, asoc_count: $asocCount, laddr_count: $laddrCount, raddr_count: $raddrCount, chk_count: $chkCount, readq_count: $readqCount, free_chunks: $freeChunks, stream_oque: $streamOque }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpPcbinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpPcbinfo",
                    fields =
                        listOf(
                            FieldSpec("epCount", 4L, 4L),
                            FieldSpec("asocCount", 4L, 4L),
                            FieldSpec("laddrCount", 4L, 4L),
                            FieldSpec("raddrCount", 4L, 4L),
                            FieldSpec("chkCount", 4L, 4L),
                            FieldSpec("readqCount", 4L, 4L),
                            FieldSpec("freeChunks", 4L, 4L),
                            FieldSpec("streamOque", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpPcbinfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.epCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.asocCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.laddrCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.raddrCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.chkCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.readqCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.freeChunks)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.streamOque)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpPcbinfo> = TYPE_LAYOUT
    }
}

public open class SctpSockstat(
    public var ssAssocId: SctpAssocT,
    public var ssTotalSndbuf: kotlin.UInt,
    public var ssTotalRecvBuf: kotlin.UInt,
) {
    public open fun clone(): SctpSockstat = SctpSockstat(ssAssocId, ssTotalSndbuf, ssTotalRecvBuf)

    override fun toString(): String = "sctp_sockstat { ss_assoc_id: $ssAssocId, ss_total_sndbuf: $ssTotalSndbuf, ss_total_recv_buf: $ssTotalRecvBuf }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSockstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSockstat",
                    fields =
                        listOf(
                            FieldSpec("ssAssocId", 4L, 4L),
                            FieldSpec("ssTotalSndbuf", 4L, 4L),
                            FieldSpec("ssTotalRecvBuf", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSockstat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ssAssocId)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ssTotalSndbuf)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.ssTotalRecvBuf)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSockstat> = TYPE_LAYOUT
    }
}

public open class SctpAssocChange(
    public var sacType: kotlin.UShort,
    public var sacFlags: kotlin.UShort,
    public var sacLength: kotlin.UInt,
    public var sacState: kotlin.UShort,
    public var sacError: kotlin.UShort,
    public var sacOutboundStreams: kotlin.UShort,
    public var sacInboundStreams: kotlin.UShort,
    public var sacAssocId: SctpAssocT,
    public var sacInfo: UByteArray,
) {
    public open fun clone(): SctpAssocChange = SctpAssocChange(sacType, sacFlags, sacLength, sacState, sacError, sacOutboundStreams, sacInboundStreams, sacAssocId, sacInfo.copyOf())

    override fun toString(): String = "sctp_assoc_change { sac_type: $sacType, sac_flags: $sacFlags, sac_length: $sacLength, sac_state: $sacState, sac_error: $sacError, sac_outbound_streams: $sacOutboundStreams, sac_inbound_streams: $sacInboundStreams, sac_assoc_id: $sacAssocId, sac_info: ${sacInfo.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpAssocChange> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpAssocChange",
                    fields =
                        listOf(
                            FieldSpec("sacType", 2L, 2L),
                            FieldSpec("sacFlags", 2L, 2L),
                            FieldSpec("sacLength", 4L, 4L),
                            FieldSpec("sacState", 2L, 2L),
                            FieldSpec("sacError", 2L, 2L),
                            FieldSpec("sacOutboundStreams", 2L, 2L),
                            FieldSpec("sacInboundStreams", 2L, 2L),
                            FieldSpec("sacAssocId", 4L, 4L),
                            FieldSpec("sacInfo", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpAssocChange(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sacType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sacFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sacLength)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.sacState)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.sacError)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.sacOutboundStreams)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.sacInboundStreams)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.sacAssocId)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 20L, value.sacInfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpAssocChange> = TYPE_LAYOUT
    }
}

public open class SctpPaddrChange(
    public var spcType: kotlin.UShort,
    public var spcFlags: kotlin.UShort,
    public var spcLength: kotlin.UInt,
    public var spcAaddr: SockaddrStorage,
    public var spcState: kotlin.UInt,
    public var spcError: kotlin.UInt,
    public var spcAssocId: SctpAssocT,
) {
    public open fun clone(): SctpPaddrChange = SctpPaddrChange(spcType, spcFlags, spcLength, spcAaddr.clone(), spcState, spcError, spcAssocId)

    override fun toString(): String = "sctp_paddr_change { spc_type: $spcType, spc_flags: $spcFlags, spc_length: $spcLength, spc_aaddr: $spcAaddr, spc_state: $spcState, spc_error: $spcError, spc_assoc_id: $spcAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpPaddrChange> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpPaddrChange",
                    fields =
                        listOf(
                            FieldSpec("spcType", 2L, 2L),
                            FieldSpec("spcFlags", 2L, 2L),
                            FieldSpec("spcLength", 4L, 4L),
                            FieldSpec("spcAaddr", SockaddrStorage.typeLayout().sizeBytes, SockaddrStorage.typeLayout().alignBytes),
                            FieldSpec("spcState", 4L, 4L),
                            FieldSpec("spcError", 4L, 4L),
                            FieldSpec("spcAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpPaddrChange(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (SockaddrStorage.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcAaddr")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcState")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcError")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcAssocId")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.spcType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.spcFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.spcLength)
                    (SockaddrStorage.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcAaddr"), value.spcAaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcState"), value.spcState)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcError"), value.spcError)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spcAssocId"), value.spcAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpPaddrChange> = TYPE_LAYOUT
    }
}

public open class SctpRemoteError(
    public var sreType: kotlin.UShort,
    public var sreFlags: kotlin.UShort,
    public var sreLength: kotlin.UInt,
    public var sreError: kotlin.UShort,
    public var sreAssocId: SctpAssocT,
    public var sreData: UByteArray,
) {
    public open fun clone(): SctpRemoteError = SctpRemoteError(sreType, sreFlags, sreLength, sreError, sreAssocId, sreData.copyOf())

    override fun toString(): String = "sctp_remote_error { sre_type: $sreType, sre_flags: $sreFlags, sre_length: $sreLength, sre_error: $sreError, sre_assoc_id: $sreAssocId, sre_data: ${sreData.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpRemoteError> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpRemoteError",
                    fields =
                        listOf(
                            FieldSpec("sreType", 2L, 2L),
                            FieldSpec("sreFlags", 2L, 2L),
                            FieldSpec("sreLength", 4L, 4L),
                            FieldSpec("sreError", 2L, 2L),
                            FieldSpec("sreAssocId", 4L, 4L),
                            FieldSpec("sreData", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpRemoteError(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sreType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sreFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sreLength)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.sreError)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.sreAssocId)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 16L, value.sreData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpRemoteError> = TYPE_LAYOUT
    }
}

public open class SctpSendFailedEvent(
    public var ssfeType: kotlin.UShort,
    public var ssfeFlags: kotlin.UShort,
    public var ssfeLength: kotlin.UInt,
    public var ssfeError: kotlin.UInt,
    public var ssfeInfo: SctpSndinfo,
    public var ssfeAssocId: SctpAssocT,
    public var ssfeData: UByteArray,
) {
    public open fun clone(): SctpSendFailedEvent = SctpSendFailedEvent(ssfeType, ssfeFlags, ssfeLength, ssfeError, ssfeInfo, ssfeAssocId, ssfeData.copyOf())

    override fun toString(): String = "sctp_send_failed_event { ssfe_type: $ssfeType, ssfe_flags: $ssfeFlags, ssfe_length: $ssfeLength, ssfe_error: $ssfeError, ssfe_info: $ssfeInfo, ssfe_assoc_id: $ssfeAssocId, ssfe_data: ${ssfeData.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSendFailedEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSendFailedEvent",
                    fields =
                        listOf(
                            FieldSpec("ssfeType", 2L, 2L),
                            FieldSpec("ssfeFlags", 2L, 2L),
                            FieldSpec("ssfeLength", 4L, 4L),
                            FieldSpec("ssfeError", 4L, 4L),
                            FieldSpec("ssfeInfo", 16L, 4L),
                            FieldSpec("ssfeAssocId", 4L, 4L),
                            FieldSpec("ssfeData", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSendFailedEvent(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (SctpSndinfo.typeLayout()).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssfeType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.ssfeFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ssfeLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.ssfeError)
                    (SctpSndinfo.typeLayout()).writeNative(addr + 12L, value.ssfeInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ssfeAssocId)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 32L, value.ssfeData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSendFailedEvent> = TYPE_LAYOUT
    }
}

public open class SctpShutdownEvent(
    public var sseType: kotlin.UShort,
    public var sseFlags: kotlin.UShort,
    public var sseLength: kotlin.UInt,
    public var sseAssocId: SctpAssocT,
) {
    public open fun clone(): SctpShutdownEvent = SctpShutdownEvent(sseType, sseFlags, sseLength, sseAssocId)

    override fun toString(): String = "sctp_shutdown_event { sse_type: $sseType, sse_flags: $sseFlags, sse_length: $sseLength, sse_assoc_id: $sseAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpShutdownEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpShutdownEvent",
                    fields =
                        listOf(
                            FieldSpec("sseType", 2L, 2L),
                            FieldSpec("sseFlags", 2L, 2L),
                            FieldSpec("sseLength", 4L, 4L),
                            FieldSpec("sseAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpShutdownEvent(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sseType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sseFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sseLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.sseAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpShutdownEvent> = TYPE_LAYOUT
    }
}

public open class SctpAdaptationEvent(
    public var saiType: kotlin.UShort,
    public var saiFlags: kotlin.UShort,
    public var saiLength: kotlin.UInt,
    public var saiAdaptationInd: kotlin.UInt,
    public var saiAssocId: SctpAssocT,
) {
    public open fun clone(): SctpAdaptationEvent = SctpAdaptationEvent(saiType, saiFlags, saiLength, saiAdaptationInd, saiAssocId)

    override fun toString(): String = "sctp_adaptation_event { sai_type: $saiType, sai_flags: $saiFlags, sai_length: $saiLength, sai_adaptation_ind: $saiAdaptationInd, sai_assoc_id: $saiAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpAdaptationEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpAdaptationEvent",
                    fields =
                        listOf(
                            FieldSpec("saiType", 2L, 2L),
                            FieldSpec("saiFlags", 2L, 2L),
                            FieldSpec("saiLength", 4L, 4L),
                            FieldSpec("saiAdaptationInd", 4L, 4L),
                            FieldSpec("saiAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpAdaptationEvent(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.saiType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.saiFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.saiLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.saiAdaptationInd)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.saiAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpAdaptationEvent> = TYPE_LAYOUT
    }
}

public open class SctpSetadaptation(
    public var ssbAdaptationInd: kotlin.UInt,
) {
    public open fun clone(): SctpSetadaptation = SctpSetadaptation(ssbAdaptationInd)

    override fun toString(): String = "sctp_setadaptation { ssb_adaptation_ind: $ssbAdaptationInd }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSetadaptation> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSetadaptation",
                    fields =
                        listOf(
                            FieldSpec("ssbAdaptationInd", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSetadaptation(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ssbAdaptationInd)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSetadaptation> = TYPE_LAYOUT
    }
}

public open class SctpPdapiEvent(
    public var pdapiType: kotlin.UShort,
    public var pdapiFlags: kotlin.UShort,
    public var pdapiLength: kotlin.UInt,
    public var pdapiIndication: kotlin.UInt,
    public var pdapiStream: kotlin.UShort,
    public var pdapiSeq: kotlin.UShort,
    public var pdapiAssocId: SctpAssocT,
) {
    public open fun clone(): SctpPdapiEvent = SctpPdapiEvent(pdapiType, pdapiFlags, pdapiLength, pdapiIndication, pdapiStream, pdapiSeq, pdapiAssocId)

    override fun toString(): String = "sctp_pdapi_event { pdapi_type: $pdapiType, pdapi_flags: $pdapiFlags, pdapi_length: $pdapiLength, pdapi_indication: $pdapiIndication, pdapi_stream: $pdapiStream, pdapi_seq: $pdapiSeq, pdapi_assoc_id: $pdapiAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpPdapiEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpPdapiEvent",
                    fields =
                        listOf(
                            FieldSpec("pdapiType", 2L, 2L),
                            FieldSpec("pdapiFlags", 2L, 2L),
                            FieldSpec("pdapiLength", 4L, 4L),
                            FieldSpec("pdapiIndication", 4L, 4L),
                            FieldSpec("pdapiStream", 2L, 2L),
                            FieldSpec("pdapiSeq", 2L, 2L),
                            FieldSpec("pdapiAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpPdapiEvent(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.pdapiType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.pdapiFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pdapiLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pdapiIndication)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.pdapiStream)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.pdapiSeq)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pdapiAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpPdapiEvent> = TYPE_LAYOUT
    }
}

public open class SctpSenderDryEvent(
    public var senderDryType: kotlin.UShort,
    public var senderDryFlags: kotlin.UShort,
    public var senderDryLength: kotlin.UInt,
    public var senderDryAssocId: SctpAssocT,
) {
    public open fun clone(): SctpSenderDryEvent = SctpSenderDryEvent(senderDryType, senderDryFlags, senderDryLength, senderDryAssocId)

    override fun toString(): String = "sctp_sender_dry_event { sender_dry_type: $senderDryType, sender_dry_flags: $senderDryFlags, sender_dry_length: $senderDryLength, sender_dry_assoc_id: $senderDryAssocId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpSenderDryEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpSenderDryEvent",
                    fields =
                        listOf(
                            FieldSpec("senderDryType", 2L, 2L),
                            FieldSpec("senderDryFlags", 2L, 2L),
                            FieldSpec("senderDryLength", 4L, 4L),
                            FieldSpec("senderDryAssocId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpSenderDryEvent(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.senderDryType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.senderDryFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.senderDryLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.senderDryAssocId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpSenderDryEvent> = TYPE_LAYOUT
    }
}

public open class SctpStreamResetEvent(
    public var strresetType: kotlin.UShort,
    public var strresetFlags: kotlin.UShort,
    public var strresetLength: kotlin.UInt,
    public var strresetAssocId: SctpAssocT,
    public var strresetStreamList: UShortArray,
) {
    public open fun clone(): SctpStreamResetEvent = SctpStreamResetEvent(strresetType, strresetFlags, strresetLength, strresetAssocId, strresetStreamList.copyOf())

    override fun toString(): String = "sctp_stream_reset_event { strreset_type: $strresetType, strreset_flags: $strresetFlags, strreset_length: $strresetLength, strreset_assoc_id: $strresetAssocId, strreset_stream_list: ${strresetStreamList.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpStreamResetEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpStreamResetEvent",
                    fields =
                        listOf(
                            FieldSpec("strresetType", 2L, 2L),
                            FieldSpec("strresetFlags", 2L, 2L),
                            FieldSpec("strresetLength", 4L, 4L),
                            FieldSpec("strresetAssocId", 4L, 4L),
                            FieldSpec("strresetStreamList", 0L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpStreamResetEvent(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uShortArray(0)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.strresetType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.strresetFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.strresetLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.strresetAssocId)
                    (PrimitiveArrayLayouts.uShortArray(0)).writeNative(addr + 12L, value.strresetStreamList)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpStreamResetEvent> = TYPE_LAYOUT
    }
}

public open class SctpStreamChangeEvent(
    public var strchangeType: kotlin.UShort,
    public var strchangeFlags: kotlin.UShort,
    public var strchangeLength: kotlin.UInt,
    public var strchangeAssocId: SctpAssocT,
    public var strchangeInstrms: kotlin.UShort,
    public var strchangeOutstrms: kotlin.UShort,
) {
    public open fun clone(): SctpStreamChangeEvent = SctpStreamChangeEvent(strchangeType, strchangeFlags, strchangeLength, strchangeAssocId, strchangeInstrms, strchangeOutstrms)

    override fun toString(): String = "sctp_stream_change_event { strchange_type: $strchangeType, strchange_flags: $strchangeFlags, strchange_length: $strchangeLength, strchange_assoc_id: $strchangeAssocId, strchange_instrms: $strchangeInstrms, strchange_outstrms: $strchangeOutstrms }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpStreamChangeEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpStreamChangeEvent",
                    fields =
                        listOf(
                            FieldSpec("strchangeType", 2L, 2L),
                            FieldSpec("strchangeFlags", 2L, 2L),
                            FieldSpec("strchangeLength", 4L, 4L),
                            FieldSpec("strchangeAssocId", 4L, 4L),
                            FieldSpec("strchangeInstrms", 2L, 2L),
                            FieldSpec("strchangeOutstrms", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SctpStreamChangeEvent(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.strchangeType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.strchangeFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.strchangeLength)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.strchangeAssocId)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.strchangeInstrms)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.strchangeOutstrms)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpStreamChangeEvent> = TYPE_LAYOUT
    }
}

public open class Filedesc internal constructor(
    fdFilesCtorArg: MutPtr,
    fdMapCtorArg: MutPtr,
    public var fdFreefile: CInt,
    public var fdRefcnt: CInt,
    public var fdHoldcnt: CInt,
    public var fdSx: Sx,
    public var fdKqlist: Kqlist,
    public var fdHoldleaderscount: CInt,
    public var fdHoldleaderswakeup: CInt,
) {
    public var fdFiles: MutPtr = fdFilesCtorArg
        internal set

    public var fdMap: MutPtr = fdMapCtorArg
        internal set

    public open fun clone(): Filedesc = Filedesc(fdFiles, fdMap, fdFreefile, fdRefcnt, fdHoldcnt, fdSx, fdKqlist, fdHoldleaderscount, fdHoldleaderswakeup)

    override fun toString(): String = "filedesc { fd_files: $fdFiles, fd_map: $fdMap, fd_freefile: $fdFreefile, fd_refcnt: $fdRefcnt, fd_holdcnt: $fdHoldcnt, fd_sx: $fdSx, fd_kqlist: $fdKqlist, fd_holdleaderscount: $fdHoldleaderscount, fd_holdleaderswakeup: $fdHoldleaderswakeup }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Filedesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Filedesc",
                    fields =
                        listOf(
                            FieldSpec("fdFiles", 8L, 8L),
                            FieldSpec("fdMap", 8L, 8L),
                            FieldSpec("fdFreefile", 4L, 4L),
                            FieldSpec("fdRefcnt", 4L, 4L),
                            FieldSpec("fdHoldcnt", 4L, 4L),
                            FieldSpec("fdSx", Sx.typeLayout().sizeBytes, Sx.typeLayout().alignBytes),
                            FieldSpec("fdKqlist", 16L, 8L),
                            FieldSpec("fdHoldleaderscount", 4L, 4L),
                            FieldSpec("fdHoldleaderswakeup", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Filedesc(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (Sx.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdSx")),
                        (Kqlist.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdKqlist")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdHoldleaderscount")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdHoldleaderswakeup")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.fdFiles)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.fdMap)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.fdFreefile)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.fdRefcnt)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.fdHoldcnt)
                    (Sx.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdSx"), value.fdSx)
                    (Kqlist.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdKqlist"), value.fdKqlist)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdHoldleaderscount"), value.fdHoldleaderscount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdHoldleaderswakeup"), value.fdHoldleaderswakeup)
                },
            )

        public fun typeLayout(): StructTypeLayout<Filedesc> = TYPE_LAYOUT

        public operator fun invoke(
            fdFiles: MutPtr,
            fdMap: MutPtr,
            fdFreefile: CInt,
            fdRefcnt: CInt,
            fdHoldcnt: CInt,
            fdSx: Sx,
            fdKqlist: Kqlist,
            fdHoldleaderscount: CInt,
            fdHoldleaderswakeup: CInt,
        ): Filedesc =
            Filedesc(
                fdFilesCtorArg = fdFiles,
                fdMapCtorArg = fdMap,
                fdFreefile = fdFreefile,
                fdRefcnt = fdRefcnt,
                fdHoldcnt = fdHoldcnt,
                fdSx = fdSx,
                fdKqlist = fdKqlist,
                fdHoldleaderscount = fdHoldleaderscount,
                fdHoldleaderswakeup = fdHoldleaderswakeup,
            )
    }
}

public open class Fdescenttbl internal constructor(
    public var fdtNfiles: CInt,
    fdtOfilesCtorArg: List<MutPtr>,
) {
    public var fdtOfiles: List<MutPtr> = fdtOfilesCtorArg
        internal set

    public open fun clone(): Fdescenttbl = Fdescenttbl(fdtNfiles, fdtOfiles)

    override fun toString(): String = "fdescenttbl { fdt_nfiles: $fdtNfiles, fdt_ofiles: $fdtOfiles }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fdescenttbl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fdescenttbl",
                    fields =
                        listOf(
                            FieldSpec("fdtNfiles", 4L, 4L),
                            FieldSpec("fdtOfiles", 0L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fdescenttbl(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 0)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.fdtNfiles)
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 0)).writeNative(addr + 8L, value.fdtOfiles)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fdescenttbl> = TYPE_LAYOUT

        public operator fun invoke(
            fdtNfiles: CInt,
            fdtOfiles: List<MutPtr>,
        ): Fdescenttbl =
            Fdescenttbl(
                fdtNfiles = fdtNfiles,
                fdtOfilesCtorArg = fdtOfiles,
            )
    }
}

public open class Sx(
    public var lockObject: LockObject,
    public var sxLock: UintptrT,
) {
    public open fun clone(): Sx = Sx(lockObject, sxLock)

    override fun toString(): String = "sx { lock_object: $lockObject, sx_lock: $sxLock }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sx",
                    fields =
                        listOf(
                            FieldSpec("lockObject", 24L, 8L),
                            FieldSpec("sxLock", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sx(
                        (LockObject.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sxLock")),
                    )
                },
                { addr, value ->
                    (LockObject.typeLayout()).writeNative(addr, value.lockObject)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sxLock"), value.sxLock)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sx> = TYPE_LAYOUT
    }
}

public open class LockObject internal constructor(
    loNameCtorArg: ConstPtr,
    public var loFlags: CUint,
    public var loData: CUint,
    loWitnessCtorArg: MutPtr,
) {
    public var loName: ConstPtr = loNameCtorArg
        internal set

    // This is normally `class witness`.
    public var loWitness: MutPtr = loWitnessCtorArg
        internal set

    public open fun clone(): LockObject = LockObject(loName, loFlags, loData, loWitness)

    override fun toString(): String = "lock_object { lo_name: $loName, lo_flags: $loFlags, lo_data: $loData, lo_witness: $loWitness }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LockObject> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LockObject",
                    fields =
                        listOf(
                            FieldSpec("loName", 8L, 8L),
                            FieldSpec("loFlags", 4L, 4L),
                            FieldSpec("loData", 4L, 4L),
                            FieldSpec("loWitness", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LockObject(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.loName)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.loFlags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.loData)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.loWitness)
                },
            )

        public fun typeLayout(): StructTypeLayout<LockObject> = TYPE_LAYOUT

        public operator fun invoke(
            loName: ConstPtr,
            loFlags: CUint,
            loData: CUint,
            loWitness: MutPtr,
        ): LockObject =
            LockObject(
                loNameCtorArg = loName,
                loFlags = loFlags,
                loData = loData,
                loWitnessCtorArg = loWitness,
            )
    }
}

public open class Kqlist internal constructor(
    tqhFirstCtorArg: MutPtr,
    tqhLastCtorArg: MutPtr,
) {
    public var tqhFirst: MutPtr = tqhFirstCtorArg
        internal set

    public var tqhLast: MutPtr = tqhLastCtorArg
        internal set

    public open fun clone(): Kqlist = Kqlist(tqhFirst, tqhLast)

    override fun toString(): String = "kqlist { tqh_first: $tqhFirst, tqh_last: $tqhLast }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kqlist> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kqlist",
                    fields =
                        listOf(
                            FieldSpec("tqhFirst", 8L, 8L),
                            FieldSpec("tqhLast", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Kqlist(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.tqhFirst)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.tqhLast)
                },
            )

        public fun typeLayout(): StructTypeLayout<Kqlist> = TYPE_LAYOUT

        public operator fun invoke(
            tqhFirst: MutPtr,
            tqhLast: MutPtr,
        ): Kqlist =
            Kqlist(
                tqhFirstCtorArg = tqhFirst,
                tqhLastCtorArg = tqhLast,
            )
    }
}

public open class Splice(
    public var spFd: CInt,
    public var spMax: OffT,
    public var spIdle: Timeval,
) {
    public open fun clone(): Splice = Splice(spFd, spMax, spIdle.clone())

    override fun toString(): String = "splice { sp_fd: $spFd, sp_max: $spMax, sp_idle: $spIdle }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Splice> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Splice",
                    fields =
                        listOf(
                            FieldSpec("spFd", 4L, 4L),
                            FieldSpec("spMax", 8L, 8L),
                            FieldSpec("spIdle", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Splice(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spIdle")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.spFd)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.spMax)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spIdle"), value.spIdle)
                },
            )

        public fun typeLayout(): StructTypeLayout<Splice> = TYPE_LAYOUT
    }
}

public open class Utmpx(
    public var utType: CShort,
    public var utTv: Timeval,
    public var utId: MutableList<CChar>,
    public var utPid: PidT,
    public var utUser: MutableList<CChar>,
    public var utLine: MutableList<CChar>,
    public var utHost: MutableList<CChar>,
    public var utSpare: MutableList<CChar>,
) {
    public open fun clone(): Utmpx = Utmpx(utType, utTv.clone(), utId.toMutableList(), utPid, utUser.toMutableList(), utLine.toMutableList(), utHost.toMutableList(), utSpare.toMutableList())

    override fun toString(): String = "utmpx { ut_type: $utType, ut_tv: $utTv, ut_id: $utId, ut_pid: $utPid, ut_user: $utUser, ut_line: $utLine, ut_host: $utHost, __ut_spare: $utSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utId", 8L, 1L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utUser", 32L, 1L),
                            FieldSpec("utLine", 16L, 1L),
                            FieldSpec("utHost", 128L, 1L),
                            FieldSpec("utSpare", 64L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 128)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.utType)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser"), value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 128)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSpare"), value.utSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class Xucred(
    public var crVersion: CUint,
    public var crUid: UidT,
    public var crNgroups: CShort,
    public var crGroups: UIntArray,
    public var crPidCAnonymousUnion: CAnonymousCrPid,
) {
    public open fun clone(): Xucred = Xucred(crVersion, crUid, crNgroups, crGroups.copyOf(), crPidCAnonymousUnion)

    override fun toString(): String = "xucred { cr_version: $crVersion, cr_uid: $crUid, cr_ngroups: $crNgroups, cr_groups: ${crGroups.asList()}, cr_pid__c_anonymous_union: $crPidCAnonymousUnion }"

    public companion object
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
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlLen, sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData.toMutableList())

    override fun toString(): String = "sockaddr_dl { sdl_len: $sdlLen, sdl_family: $sdlFamily, sdl_index: $sdlIndex, sdl_type: $sdlType, sdl_nlen: $sdlNlen, sdl_alen: $sdlAlen, sdl_slen: $sdlSlen, sdl_data: $sdlData }"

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
                            FieldSpec("sdlData", 46L, 1L),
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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 46)).readNative(addr + 8L).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 46)).writeNative(addr + 8L, value.sdlData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrDl> = TYPE_LAYOUT
    }
}

public open class MqAttr(
    public var mqFlags: CLong,
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqCurmsgs: CLong,
    public var reserved: MutableList<CLong>,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs, reserved.toMutableList())

    override fun toString(): String = "mq_attr { mq_flags: $mqFlags, mq_maxmsg: $mqMaxmsg, mq_msgsize: $mqMsgsize, mq_curmsgs: $mqCurmsgs, __reserved: $reserved }"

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
                            FieldSpec("reserved", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags"), value.mqFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg"), value.mqMaxmsg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize"), value.mqMsgsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs"), value.mqCurmsgs)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class Ptsstat(
    public var dev: kotlin.ULong,
    public var devname: MutableList<CChar>,
) {
    public open fun clone(): Ptsstat = Ptsstat(dev, devname.toMutableList())

    override fun toString(): String = "ptsstat { dev: $dev, devname: $devname }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ptsstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ptsstat",
                    fields =
                        listOf(
                            FieldSpec("dev", 8L, 8L),
                            FieldSpec("devname", ((SPECNAMELEN.toUsize() + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ptsstat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (SPECNAMELEN.toUsize() + 1u).toIndex())).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dev)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (SPECNAMELEN.toUsize() + 1u).toIndex())).writeNative(addr + 8L, value.devname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ptsstat> = TYPE_LAYOUT
    }
}

public open class Elf32Auxinfo(
    public var aType: CInt,
    public var aUn: CAnonymousElf32AuxvUnion,
) {
    public open fun clone(): Elf32Auxinfo = Elf32Auxinfo(aType, aUn)

    override fun toString(): String = "Elf32_Auxinfo { a_type: $aType, a_un: $aUn }"

    public companion object
}

public open class Ifreq(
    /**
     * if name, e.g. "en0"
     */
    public var ifrName: MutableList<CChar>,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName.toMutableList(), ifrIfru)

    override fun toString(): String = "ifreq { ifr_name: $ifrName, ifr_ifru: $ifrIfru }"

    public companion object
}

public open class IfData(
    /**
     * ethernet, tokenring, etc
     */
    public var ifiType: UByte,
    /**
     * e.g., AUI, Thinnet, 10base-T, etc
     */
    public var ifiPhysical: UByte,
    /**
     * media address length
     */
    public var ifiAddrlen: UByte,
    /**
     * media header length
     */
    public var ifiHdrlen: UByte,
    /**
     * current link state
     */
    public var ifiLinkState: UByte,
    /**
     * carp vhid
     */
    public var ifiVhid: UByte,
    /**
     * length of this data struct
     */
    public var ifiDatalen: kotlin.UShort,
    /**
     * maximum transmission unit
     */
    public var ifiMtu: kotlin.UInt,
    /**
     * routing metric (external only)
     */
    public var ifiMetric: kotlin.UInt,
    /**
     * linespeed
     */
    public var ifiBaudrate: kotlin.ULong,
    /**
     * packets received on interface
     */
    public var ifiIpackets: kotlin.ULong,
    /**
     * input errors on interface
     */
    public var ifiIerrors: kotlin.ULong,
    /**
     * packets sent on interface
     */
    public var ifiOpackets: kotlin.ULong,
    /**
     * output errors on interface
     */
    public var ifiOerrors: kotlin.ULong,
    /**
     * collisions on csma interfaces
     */
    public var ifiCollisions: kotlin.ULong,
    /**
     * total number of octets received
     */
    public var ifiIbytes: kotlin.ULong,
    /**
     * total number of octets sent
     */
    public var ifiObytes: kotlin.ULong,
    /**
     * packets received via multicast
     */
    public var ifiImcasts: kotlin.ULong,
    /**
     * packets sent via multicast
     */
    public var ifiOmcasts: kotlin.ULong,
    /**
     * dropped on input
     */
    public var ifiIqdrops: kotlin.ULong,
    /**
     * dropped on output
     */
    public var ifiOqdrops: kotlin.ULong,
    /**
     * destined for unsupported protocol
     */
    public var ifiNoproto: kotlin.ULong,
    /**
     * HW offload capabilities, see IFCAP
     */
    public var ifiHwassist: kotlin.ULong,
    /**
     * uptime at attach or stat reset
     */
    public var ifiEpoch: CAnonymousIfiEpoch,
    /**
     * time of last administrative change
     */
    public var ifiLastchange: CAnonymousIfiLastchange,
) {
    public open fun clone(): IfData = IfData(ifiType, ifiPhysical, ifiAddrlen, ifiHdrlen, ifiLinkState, ifiVhid, ifiDatalen, ifiMtu, ifiMetric, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiOqdrops, ifiNoproto, ifiHwassist, ifiEpoch, ifiLastchange)

    override fun toString(): String = "if_data { ifi_type: $ifiType, ifi_physical: $ifiPhysical, ifi_addrlen: $ifiAddrlen, ifi_hdrlen: $ifiHdrlen, ifi_link_state: $ifiLinkState, ifi_vhid: $ifiVhid, ifi_datalen: $ifiDatalen, ifi_mtu: $ifiMtu, ifi_metric: $ifiMetric, ifi_baudrate: $ifiBaudrate, ifi_ipackets: $ifiIpackets, ifi_ierrors: $ifiIerrors, ifi_opackets: $ifiOpackets, ifi_oerrors: $ifiOerrors, ifi_collisions: $ifiCollisions, ifi_ibytes: $ifiIbytes, ifi_obytes: $ifiObytes, ifi_imcasts: $ifiImcasts, ifi_omcasts: $ifiOmcasts, ifi_iqdrops: $ifiIqdrops, ifi_oqdrops: $ifiOqdrops, ifi_noproto: $ifiNoproto, ifi_hwassist: $ifiHwassist, __ifi_epoch: $ifiEpoch, __ifi_lastchange: $ifiLastchange }"

    public companion object
}

public open class Ifstat(
    /**
     * if name, e.g. "en0"
     */
    public var ifsName: MutableList<CChar>,
    public var ascii: MutableList<CChar>,
) {
    public open fun clone(): Ifstat = Ifstat(ifsName.toMutableList(), ascii.toMutableList())

    override fun toString(): String = "ifstat { ifs_name: $ifsName, ascii: $ascii }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifstat",
                    fields =
                        listOf(
                            FieldSpec("ifsName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ascii", ((IFSTATMAX.toUsize() + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifstat(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFSTATMAX.toUsize() + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ascii")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifsName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFSTATMAX.toUsize() + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ascii"), value.ascii)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifstat> = TYPE_LAYOUT
    }
}

public open class Ifrsskey(
    /**
     * if name, e.g. "en0"
     */
    public var ifrkName: MutableList<CChar>,
    /**
     * RSS_FUNC_
     */
    public var ifrkFunc: UByte,
    public var ifrkSpare0: UByte,
    public var ifrkKeylen: kotlin.UShort,
    public var ifrkKey: UByteArray,
) {
    public open fun clone(): Ifrsskey = Ifrsskey(ifrkName.toMutableList(), ifrkFunc, ifrkSpare0, ifrkKeylen, ifrkKey.copyOf())

    override fun toString(): String = "ifrsskey { ifrk_name: $ifrkName, ifrk_func: $ifrkFunc, ifrk_spare0: $ifrkSpare0, ifrk_keylen: $ifrkKeylen, ifrk_key: ${ifrkKey.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifrsskey> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifrsskey",
                    fields =
                        listOf(
                            FieldSpec("ifrkName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifrkFunc", 1L, 1L),
                            FieldSpec("ifrkSpare0", 1L, 1L),
                            FieldSpec("ifrkKeylen", 2L, 2L),
                            FieldSpec("ifrkKey", ((RSS_KEYLEN.toUsize()).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifrsskey(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkFunc")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkSpare0")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkKeylen")),
                        (PrimitiveArrayLayouts.uByteArray((RSS_KEYLEN.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkKey")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifrkName)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkFunc"), value.ifrkFunc)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkSpare0"), value.ifrkSpare0)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkKeylen"), value.ifrkKeylen)
                    (PrimitiveArrayLayouts.uByteArray((RSS_KEYLEN.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifrkKey"), value.ifrkKey)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifrsskey> = TYPE_LAYOUT
    }
}

public open class Ifdownreason(
    public var ifdrName: MutableList<CChar>,
    public var ifdrReason: kotlin.UInt,
    public var ifdrVendor: kotlin.UInt,
    public var ifdrMsg: MutableList<CChar>,
) {
    public open fun clone(): Ifdownreason = Ifdownreason(ifdrName.toMutableList(), ifdrReason, ifdrVendor, ifdrMsg.toMutableList())

    override fun toString(): String = "ifdownreason { ifdr_name: $ifdrName, ifdr_reason: $ifdrReason, ifdr_vendor: $ifdrVendor, ifdr_msg: $ifdrMsg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifdownreason> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifdownreason",
                    fields =
                        listOf(
                            FieldSpec("ifdrName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifdrReason", 4L, 4L),
                            FieldSpec("ifdrVendor", 4L, 4L),
                            FieldSpec("ifdrMsg", ((IFDR_MSG_SIZE.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifdownreason(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdrReason")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdrVendor")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFDR_MSG_SIZE.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdrMsg")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFNAMSIZ).toIndex())).writeNative(addr, value.ifdrName)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdrReason"), value.ifdrReason)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdrVendor"), value.ifdrVendor)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (IFDR_MSG_SIZE.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifdrMsg"), value.ifdrMsg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifdownreason> = TYPE_LAYOUT
    }
}

public open class Sctphdr(
    public var srcPort: kotlin.UShort,
    public var destPort: kotlin.UShort,
    public var vTag: kotlin.UInt,
    public var checksum: kotlin.UInt,
) {
    public open fun clone(): Sctphdr = Sctphdr(srcPort, destPort, vTag, checksum)

    override fun toString(): String = "sctphdr { src_port: $srcPort, dest_port: $destPort, v_tag: $vTag, checksum: $checksum }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sctphdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sctphdr",
                    fields =
                        listOf(
                            FieldSpec("srcPort", 2L, 2L),
                            FieldSpec("destPort", 2L, 2L),
                            FieldSpec("vTag", 4L, 4L),
                            FieldSpec("checksum", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    Sctphdr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.srcPort)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.destPort)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.vTag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.checksum)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sctphdr> = TYPE_LAYOUT
    }
}

public open class SctpChunkhdr(
    public var chunkType: UByte,
    public var chunkFlags: UByte,
    public var chunkLength: kotlin.UShort,
) {
    public open fun clone(): SctpChunkhdr = SctpChunkhdr(chunkType, chunkFlags, chunkLength)

    override fun toString(): String = "sctp_chunkhdr { chunk_type: $chunkType, chunk_flags: $chunkFlags, chunk_length: $chunkLength }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpChunkhdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpChunkhdr",
                    fields =
                        listOf(
                            FieldSpec("chunkType", 1L, 1L),
                            FieldSpec("chunkFlags", 1L, 1L),
                            FieldSpec("chunkLength", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpChunkhdr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.chunkType)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.chunkFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.chunkLength)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpChunkhdr> = TYPE_LAYOUT
    }
}

public open class SctpParamhdr(
    public var paramType: kotlin.UShort,
    public var paramLength: kotlin.UShort,
) {
    public open fun clone(): SctpParamhdr = SctpParamhdr(paramType, paramLength)

    override fun toString(): String = "sctp_paramhdr { param_type: $paramType, param_length: $paramLength }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpParamhdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpParamhdr",
                    fields =
                        listOf(
                            FieldSpec("paramType", 2L, 2L),
                            FieldSpec("paramLength", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpParamhdr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.paramType)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.paramLength)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpParamhdr> = TYPE_LAYOUT
    }
}

public open class SctpGenErrorCause(
    public var code: kotlin.UShort,
    public var length: kotlin.UShort,
    public var info: UByteArray,
) {
    public open fun clone(): SctpGenErrorCause = SctpGenErrorCause(code, length, info.copyOf())

    override fun toString(): String = "sctp_gen_error_cause { code: $code, length: $length, info: ${info.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpGenErrorCause> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpGenErrorCause",
                    fields =
                        listOf(
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("length", 2L, 2L),
                            FieldSpec("info", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpGenErrorCause(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.code)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.length)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 4L, value.info)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpGenErrorCause> = TYPE_LAYOUT
    }
}

public open class SctpErrorCause(
    public var code: kotlin.UShort,
    public var length: kotlin.UShort,
) {
    public open fun clone(): SctpErrorCause = SctpErrorCause(code, length)

    override fun toString(): String = "sctp_error_cause { code: $code, length: $length }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorCause> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorCause",
                    fields =
                        listOf(
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("length", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorCause(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.code)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.length)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorCause> = TYPE_LAYOUT
    }
}

public open class SctpErrorInvalidStream(
    public var cause: SctpErrorCause,
    public var streamId: kotlin.UShort,
    public var reserved: kotlin.UShort,
) {
    public open fun clone(): SctpErrorInvalidStream = SctpErrorInvalidStream(cause, streamId, reserved)

    override fun toString(): String = "sctp_error_invalid_stream { cause: $cause, stream_id: $streamId, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorInvalidStream> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorInvalidStream",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                            FieldSpec("streamId", 2L, 2L),
                            FieldSpec("reserved", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorInvalidStream(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.streamId)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorInvalidStream> = TYPE_LAYOUT
    }
}

public open class SctpErrorMissingParam(
    public var cause: SctpErrorCause,
    public var numMissingParams: kotlin.UInt,
    public var tpe: UByteArray,
) {
    public open fun clone(): SctpErrorMissingParam = SctpErrorMissingParam(cause, numMissingParams, tpe.copyOf())

    override fun toString(): String = "sctp_error_missing_param { cause: $cause, num_missing_params: $numMissingParams, tpe: ${tpe.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorMissingParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorMissingParam",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                            FieldSpec("numMissingParams", 4L, 4L),
                            FieldSpec("tpe", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorMissingParam(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.numMissingParams)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 8L, value.tpe)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorMissingParam> = TYPE_LAYOUT
    }
}

public open class SctpErrorStaleCookie(
    public var cause: SctpErrorCause,
    public var staleTime: kotlin.UInt,
) {
    public open fun clone(): SctpErrorStaleCookie = SctpErrorStaleCookie(cause, staleTime)

    override fun toString(): String = "sctp_error_stale_cookie { cause: $cause, stale_time: $staleTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorStaleCookie> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorStaleCookie",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                            FieldSpec("staleTime", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorStaleCookie(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.staleTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorStaleCookie> = TYPE_LAYOUT
    }
}

public open class SctpErrorOutOfResource(
    public var cause: SctpErrorCause,
) {
    public open fun clone(): SctpErrorOutOfResource = SctpErrorOutOfResource(cause)

    override fun toString(): String = "sctp_error_out_of_resource { cause: $cause }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorOutOfResource> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorOutOfResource",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorOutOfResource(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorOutOfResource> = TYPE_LAYOUT
    }
}

public open class SctpErrorUnresolvAddr(
    public var cause: SctpErrorCause,
) {
    public open fun clone(): SctpErrorUnresolvAddr = SctpErrorUnresolvAddr(cause)

    override fun toString(): String = "sctp_error_unresolv_addr { cause: $cause }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorUnresolvAddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorUnresolvAddr",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorUnresolvAddr(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorUnresolvAddr> = TYPE_LAYOUT
    }
}

public open class SctpErrorUnrecognizedChunk(
    public var cause: SctpErrorCause,
    public var ch: SctpChunkhdr,
) {
    public open fun clone(): SctpErrorUnrecognizedChunk = SctpErrorUnrecognizedChunk(cause, ch)

    override fun toString(): String = "sctp_error_unrecognized_chunk { cause: $cause, ch: $ch }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorUnrecognizedChunk> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorUnrecognizedChunk",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                            FieldSpec("ch", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorUnrecognizedChunk(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                        (SctpChunkhdr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                    (SctpChunkhdr.typeLayout()).writeNative(addr + 4L, value.ch)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorUnrecognizedChunk> = TYPE_LAYOUT
    }
}

public open class SctpErrorNoUserData(
    public var cause: SctpErrorCause,
    public var tsn: kotlin.UInt,
) {
    public open fun clone(): SctpErrorNoUserData = SctpErrorNoUserData(cause, tsn)

    override fun toString(): String = "sctp_error_no_user_data { cause: $cause, tsn: $tsn }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorNoUserData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorNoUserData",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                            FieldSpec("tsn", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorNoUserData(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tsn)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorNoUserData> = TYPE_LAYOUT
    }
}

public open class SctpErrorAuthInvalidHmac(
    public var cause: SctpErrorCause,
    public var hmacId: kotlin.UShort,
) {
    public open fun clone(): SctpErrorAuthInvalidHmac = SctpErrorAuthInvalidHmac(cause, hmacId)

    override fun toString(): String = "sctp_error_auth_invalid_hmac { cause: $cause, hmac_id: $hmacId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SctpErrorAuthInvalidHmac> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SctpErrorAuthInvalidHmac",
                    fields =
                        listOf(
                            FieldSpec("cause", 4L, 1L),
                            FieldSpec("hmacId", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SctpErrorAuthInvalidHmac(
                        (SctpErrorCause.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (SctpErrorCause.typeLayout()).writeNative(addr, value.cause)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.hmacId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SctpErrorAuthInvalidHmac> = TYPE_LAYOUT
    }
}

public open class KinfoFile(
    public var kfStructsize: CInt,
    public var kfType: CInt,
    public var kfFd: CInt,
    public var kfRefCount: CInt,
    public var kfFlags: CInt,
    public var kfPad0: CInt,
    public var kfOffset: Long,
    public var priv: UByteArray,
    // Note(freebsd): this is really a giant union
    public var kfStatus: kotlin.UShort,
    public var kfPad1: kotlin.UShort,
    public var kfIspare0: CInt,
    public var kfCapRights: CapRightsT,
    public var kfCapSpare: kotlin.ULong,
    public var kfPath: MutableList<CChar>,
) {
    public open fun clone(): KinfoFile = KinfoFile(kfStructsize, kfType, kfFd, kfRefCount, kfFlags, kfPad0, kfOffset, priv.copyOf(), kfStatus, kfPad1, kfIspare0, kfCapRights, kfCapSpare, kfPath.toMutableList())

    override fun toString(): String = "kinfo_file { kf_structsize: $kfStructsize, kf_type: $kfType, kf_fd: $kfFd, kf_ref_count: $kfRefCount, kf_flags: $kfFlags, _kf_pad0: $kfPad0, kf_offset: $kfOffset, _priv: ${priv.asList()}, kf_status: $kfStatus, _kf_pad1: $kfPad1, _kf_ispare0: $kfIspare0, kf_cap_rights: $kfCapRights, _kf_cap_spare: $kfCapSpare, kf_path: $kfPath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoFile> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoFile",
                    fields =
                        listOf(
                            FieldSpec("kfStructsize", 4L, 4L),
                            FieldSpec("kfType", 4L, 4L),
                            FieldSpec("kfFd", 4L, 4L),
                            FieldSpec("kfRefCount", 4L, 4L),
                            FieldSpec("kfFlags", 4L, 4L),
                            FieldSpec("kfPad0", 4L, 4L),
                            FieldSpec("kfOffset", 8L, 8L),
                            FieldSpec("priv", 304L, 1L),
                            FieldSpec("kfStatus", 2L, 2L),
                            FieldSpec("kfPad1", 2L, 2L),
                            FieldSpec("kfIspare0", 4L, 4L),
                            FieldSpec("kfCapRights", 16L, 8L),
                            FieldSpec("kfCapSpare", 8L, 8L),
                            FieldSpec("kfPath", ((PATH_MAX.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoFile(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uByteArray(304)).readNative(addr + 32L),
                        (PrimitiveLayouts.U16).readNative(addr + 336L),
                        (PrimitiveLayouts.U16).readNative(addr + 338L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 340L),
                        (CapRightsT.typeLayout()).readNative(addr + 344L),
                        (PrimitiveLayouts.U64).readNative(addr + 360L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PATH_MAX.toUsize()).toIndex())).readNative(addr + 368L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.kfStructsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.kfType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.kfFd)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.kfRefCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.kfFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.kfPad0)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.kfOffset)
                    (PrimitiveArrayLayouts.uByteArray(304)).writeNative(addr + 32L, value.priv)
                    (PrimitiveLayouts.U16).writeNative(addr + 336L, value.kfStatus)
                    (PrimitiveLayouts.U16).writeNative(addr + 338L, value.kfPad1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 340L, value.kfIspare0)
                    (CapRightsT.typeLayout()).writeNative(addr + 344L, value.kfCapRights)
                    (PrimitiveLayouts.U64).writeNative(addr + 360L, value.kfCapSpare)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PATH_MAX.toUsize()).toIndex())).writeNative(addr + 368L, value.kfPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoFile> = TYPE_LAYOUT
    }
}

public class CAnonymousCrPid internal constructor(
    crUnusedCtorArg: MutPtr?,
    public var crPid: PidT?,
) {
    public var crUnused: MutPtr? = crUnusedCtorArg
        internal set

    public constructor() : this(
        crUnusedCtorArg = null,
        crPid = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_cr_pid").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousCrPid): Boolean = this.crPid == other.crPid

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.crPid!!).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousCrPid -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            crUnused: MutPtr? = null,
            crPid: PidT? = null,
        ): CAnonymousCrPid =
            CAnonymousCrPid(
                crUnusedCtorArg = crUnused,
                crPid = crPid,
            )

        public fun typeLayout(): TypeLayout<CAnonymousCrPid> =
            object : TypeLayout<CAnonymousCrPid> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.I32).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.I32).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousCrPid =
                    CAnonymousCrPid((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.I32).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousCrPid) {
                    value.crUnused?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.crPid?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                }
            }
    }
}

public open class Sigevent(
    public var sigevNotify: CInt,
    public var sigevSigno: CInt,
    public var sigevValue: Sigval,
    // The rest of the structure is actually a union.  We expose only
    // sigevNotifyThreadId because it's the most useful union member.
    public var sigevNotifyThreadId: LwpidT,
    public var unused1: CInt,
    public var unused2: MutableList<CLong>,
) {
    public open fun clone(): Sigevent = Sigevent(sigevNotify, sigevSigno, sigevValue.clone(), sigevNotifyThreadId, unused1, unused2.toMutableList())

    override fun toString(): String = "sigevent { sigev_notify: $sigevNotify, sigev_signo: $sigevSigno, sigev_value: $sigevValue, sigev_notify_thread_id: $sigevNotifyThreadId, __unused1: $unused1, __unused2: $unused2 }"

    public open fun eq(other: Sigevent): Boolean = this.sigevNotify == other.sigevNotify && this.sigevSigno == other.sigevSigno && this.sigevValue == other.sigevValue && this.sigevNotifyThreadId == other.sigevNotifyThreadId

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.sigevNotify).hashCode()
        state = 31 * state + (this.sigevSigno).hashCode()
        state = 31 * state + (this.sigevValue).hashCode()
        state = 31 * state + (this.sigevNotifyThreadId).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Sigevent -> this.eq(other)
            else -> false
        }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigevent",
                    fields =
                        listOf(
                            FieldSpec("sigevNotify", 4L, 4L),
                            FieldSpec("sigevSigno", 4L, 4L),
                            FieldSpec("sigevValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("sigevNotifyThreadId", 4L, 4L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("unused2", ((7).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigevent(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyThreadId")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 7)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.sigevNotify)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.sigevSigno)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue"), value.sigevValue)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyThreadId"), value.sigevNotifyThreadId)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 7)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigevent> = TYPE_LAYOUT
    }
}

public open class CAnonymousElf32AuxvUnion(
    public var aVal: CInt? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_elf32_auxv_union").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: CAnonymousElf32AuxvUnion): Boolean = this.aVal == other.aVal

    public override fun hashCode(): Int {
        kotlin.error("traits")
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousElf32AuxvUnion -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousElf32AuxvUnion> =
            object : TypeLayout<CAnonymousElf32AuxvUnion> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.C_INT).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.C_INT).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousElf32AuxvUnion =
                    CAnonymousElf32AuxvUnion(aVal = (PrimitiveLayouts.C_INT).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousElf32AuxvUnion) {
                    value.aVal?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                }
            }
    }
}

public open class CAnonymousIfiEpoch(
    public var tt: TimeT? = null,
    public var ph: kotlin.ULong? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifi_epoch").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: CAnonymousIfiEpoch): Boolean = this.tt == other.tt && this.ph == other.ph

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.tt!!).hashCode()
            state = 31 * state + (this.ph!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfiEpoch -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousIfiEpoch> =
            object : TypeLayout<CAnonymousIfiEpoch> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.I64).alignBytes, (PrimitiveLayouts.U64).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.I64).sizeBytes, (PrimitiveLayouts.U64).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfiEpoch =
                    CAnonymousIfiEpoch(tt = (PrimitiveLayouts.I64).readNative(addr), ph = (PrimitiveLayouts.U64).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfiEpoch) {
                    value.tt?.let { (PrimitiveLayouts.I64).writeNative(addr, it) }
                    value.ph?.let { (PrimitiveLayouts.U64).writeNative(addr, it) }
                }
            }
    }
}

public open class CAnonymousIfiLastchange(
    public var tv: Timeval? = null,
    public var ph: CAnonymousPh? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifi_lastchange").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: CAnonymousIfiLastchange): Boolean = this.tv == other.tv && this.ph == other.ph

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.tv!!).hashCode()
            state = 31 * state + (this.ph!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfiLastchange -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousIfiLastchange> =
            object : TypeLayout<CAnonymousIfiLastchange> {
                override val alignBytes: Long = listOf((Timeval.typeLayout()).alignBytes, (CAnonymousPh.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Timeval.typeLayout()).sizeBytes, (CAnonymousPh.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfiLastchange =
                    CAnonymousIfiLastchange(tv = (Timeval.typeLayout()).readNative(addr), ph = (CAnonymousPh.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfiLastchange) {
                    value.tv?.let { (Timeval.typeLayout()).writeNative(addr, it) }
                    value.ph?.let { (CAnonymousPh.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var ifruBuffer: IfreqBuffer?,
    public var ifruFlags: MutableList<CShort>?,
    public var ifruIndex: CShort?,
    public var ifruJid: CInt?,
    public var ifruMetric: CInt?,
    public var ifruMtu: CInt?,
    public var ifruPhys: CInt?,
    public var ifruMedia: CInt?,
    ifruDataCtorArg: CaddrT?,
    public var ifruCap: MutableList<CInt>?,
    public var ifruFib: CUint?,
    public var ifruVlanPcp: CUchar?,
) {
    public var ifruData: CaddrT? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruDstaddr = null,
        ifruBroadaddr = null,
        ifruBuffer = null,
        ifruFlags = null,
        ifruIndex = null,
        ifruJid = null,
        ifruMetric = null,
        ifruMtu = null,
        ifruPhys = null,
        ifruMedia = null,
        ifruDataCtorArg = null,
        ifruCap = null,
        ifruFib = null,
        ifruVlanPcp = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifr_ifru").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousIfrIfru): Boolean = this.ifruAddr == other.ifruAddr && this.ifruDstaddr == other.ifruDstaddr && this.ifruBroadaddr == other.ifruBroadaddr && this.ifruBuffer == other.ifruBuffer && this.ifruFlags == other.ifruFlags && this.ifruIndex == other.ifruIndex && this.ifruJid == other.ifruJid && this.ifruMetric == other.ifruMetric && this.ifruMtu == other.ifruMtu && this.ifruPhys == other.ifruPhys && this.ifruMedia == other.ifruMedia && this.ifruData == other.ifruData && this.ifruCap == other.ifruCap && this.ifruFib == other.ifruFib && this.ifruVlanPcp == other.ifruVlanPcp

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.ifruAddr!!).hashCode()
        state = 31 * state + (this.ifruDstaddr!!).hashCode()
        state = 31 * state + (this.ifruBroadaddr!!).hashCode()
        state = 31 * state + (this.ifruBuffer!!).hashCode()
        state = 31 * state + (this.ifruFlags!!).hashCode()
        state = 31 * state + (this.ifruIndex!!).hashCode()
        state = 31 * state + (this.ifruJid!!).hashCode()
        state = 31 * state + (this.ifruMetric!!).hashCode()
        state = 31 * state + (this.ifruMtu!!).hashCode()
        state = 31 * state + (this.ifruPhys!!).hashCode()
        state = 31 * state + (this.ifruMedia!!).hashCode()
        state = 31 * state + (this.ifruData!!).hashCode()
        state = 31 * state + (this.ifruCap!!).hashCode()
        state = 31 * state + (this.ifruFib!!).hashCode()
        state = 31 * state + (this.ifruVlanPcp!!).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfrIfru -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            ifruAddr: Sockaddr? = null,
            ifruDstaddr: Sockaddr? = null,
            ifruBroadaddr: Sockaddr? = null,
            ifruBuffer: IfreqBuffer? = null,
            ifruFlags: MutableList<CShort>? = null,
            ifruIndex: CShort? = null,
            ifruJid: CInt? = null,
            ifruMetric: CInt? = null,
            ifruMtu: CInt? = null,
            ifruPhys: CInt? = null,
            ifruMedia: CInt? = null,
            ifruData: CaddrT? = null,
            ifruCap: MutableList<CInt>? = null,
            ifruFib: CUint? = null,
            ifruVlanPcp: CUchar? = null,
        ): CAnonymousIfrIfru =
            CAnonymousIfrIfru(
                ifruAddr = ifruAddr,
                ifruDstaddr = ifruDstaddr,
                ifruBroadaddr = ifruBroadaddr,
                ifruBuffer = ifruBuffer,
                ifruFlags = ifruFlags,
                ifruIndex = ifruIndex,
                ifruJid = ifruJid,
                ifruMetric = ifruMetric,
                ifruMtu = ifruMtu,
                ifruPhys = ifruPhys,
                ifruMedia = ifruMedia,
                ifruDataCtorArg = ifruData,
                ifruCap = ifruCap,
                ifruFib = ifruFib,
                ifruVlanPcp = ifruVlanPcp,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfrIfru> =
            object : TypeLayout<CAnonymousIfrIfru> {
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (IfreqBuffer.typeLayout()).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).alignBytes, (PrimitiveLayouts.C_SHORT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).alignBytes, (PrimitiveLayouts.C_UINT).alignBytes, (PrimitiveLayouts.C_UCHAR).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (IfreqBuffer.typeLayout()).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).sizeBytes, (PrimitiveLayouts.C_SHORT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).sizeBytes, (PrimitiveLayouts.C_UINT).sizeBytes, (PrimitiveLayouts.C_UCHAR).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (IfreqBuffer.typeLayout()).readNative(addr), (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).readNative(addr).toMutableList(), (PrimitiveLayouts.C_SHORT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr).toMutableList(), (PrimitiveLayouts.C_UINT).readNative(addr), (PrimitiveLayouts.C_UCHAR).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBuffer?.let { (IfreqBuffer.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).writeNative(addr, it) }
                    value.ifruIndex?.let { (PrimitiveLayouts.C_SHORT).writeNative(addr, it) }
                    value.ifruJid?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMetric?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMtu?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruPhys?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMedia?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruData?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifruCap?.let { (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr, it) }
                    value.ifruFib?.let { (PrimitiveLayouts.C_UINT).writeNative(addr, it) }
                    value.ifruVlanPcp?.let { (PrimitiveLayouts.C_UCHAR).writeNative(addr, it) }
                }
            }
    }
}

public class CAnonymousIfcIfcu internal constructor(
    ifcuBufCtorArg: CaddrT?,
    ifcuReqCtorArg: MutPtr?,
) {
    public var ifcuBuf: CaddrT? = ifcuBufCtorArg
        internal set

    public var ifcuReq: MutPtr? = ifcuReqCtorArg
        internal set

    public constructor() : this(
        ifcuBufCtorArg = null,
        ifcuReqCtorArg = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifc_ifcu").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousIfcIfcu): Boolean = this.ifcuBuf == other.ifcuBuf && (((this.ifcuReq)?.rawAddress ?: 0L).toULong() == ((other.ifcuReq)?.rawAddress ?: 0L).toULong())

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.ifcuBuf!!).hashCode()
        state = 31 * state + (this.ifcuReq!!).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfcIfcu -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            ifcuBuf: CaddrT? = null,
            ifcuReq: MutPtr? = null,
        ): CAnonymousIfcIfcu =
            CAnonymousIfcIfcu(
                ifcuBufCtorArg = ifcuBuf,
                ifcuReqCtorArg = ifcuReq,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfcIfcu> =
            object : TypeLayout<CAnonymousIfcIfcu> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfcIfcu =
                    CAnonymousIfcIfcu((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfcIfcu) {
                    value.ifcuBuf?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifcuReq?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}

public open class UcontextT internal constructor(
    public var ucSigmask: SigsetT,
    ucMcontextCtorArg: McontextT,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    public var ucFlags: CInt,
    public var spare: MutableList<CInt>,
) {
    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucSigmask.clone(), ucMcontext.clone(), ucLink, ucStack.clone(), ucFlags, spare.toMutableList())

    override fun toString(): String = "ucontext_t { uc_sigmask: $ucSigmask, uc_mcontext: $ucMcontext, uc_link: $ucLink, uc_stack: $ucStack, uc_flags: $ucFlags, __spare__: $spare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("ucMcontext", McontextT.typeLayout().sizeBytes, McontextT.typeLayout().alignBytes),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("ucFlags", 4L, 4L),
                            FieldSpec("spare", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink")),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink"), value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags"), value.ucFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare"), value.spare)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucSigmask: SigsetT,
            ucMcontext: McontextT,
            ucLink: MutPtr,
            ucStack: StackT,
            ucFlags: CInt,
            spare: MutableList<CInt>,
        ): UcontextT =
            UcontextT(
                ucSigmask = ucSigmask,
                ucMcontextCtorArg = ucMcontext,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucFlags = ucFlags,
                spare = spare,
            )
    }
}

public open class Xinpgen(
    public var xigLen: KsizeT,
    public var xigCount: kotlin.UInt,
    public var xigSpare32: kotlin.UInt,
    public var xigGen: InpGenT,
    public var xigSogen: SoGenT,
    public var xigSpare64: ULongArray,
) {
    public open fun clone(): Xinpgen = Xinpgen(xigLen, xigCount, xigSpare32, xigGen, xigSogen, xigSpare64.copyOf())

    override fun toString(): String = "xinpgen { xig_len: $xigLen, xig_count: $xigCount, _xig_spare32: $xigSpare32, xig_gen: $xigGen, xig_sogen: $xigSogen, _xig_spare64: ${xigSpare64.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Xinpgen> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Xinpgen",
                    fields =
                        listOf(
                            FieldSpec("xigLen", 8L, 8L),
                            FieldSpec("xigCount", 4L, 4L),
                            FieldSpec("xigSpare32", 4L, 4L),
                            FieldSpec("xigGen", 8L, 8L),
                            FieldSpec("xigSogen", 8L, 8L),
                            FieldSpec("xigSpare64", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    Xinpgen(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.xigLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.xigCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.xigSpare32)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.xigGen)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.xigSogen)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 32L, value.xigSpare64)
                },
            )

        public fun typeLayout(): StructTypeLayout<Xinpgen> = TYPE_LAYOUT
    }
}

public open class InAddr4in6(
    public var ia46Pad32: UIntArray,
    public var ia46Addr4: InAddr,
) {
    public open fun clone(): InAddr4in6 = InAddr4in6(ia46Pad32.copyOf(), ia46Addr4.clone())

    override fun toString(): String = "in_addr_4in6 { _ia46_pad32: ${ia46Pad32.asList()}, ia46_addr4: $ia46Addr4 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InAddr4in6> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InAddr4in6",
                    fields =
                        listOf(
                            FieldSpec("ia46Pad32", 12L, 4L),
                            FieldSpec("ia46Addr4", InAddr.typeLayout().sizeBytes, InAddr.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InAddr4in6(
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia46Addr4")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr, value.ia46Pad32)
                    (InAddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia46Addr4"), value.ia46Addr4)
                },
            )

        public fun typeLayout(): StructTypeLayout<InAddr4in6> = TYPE_LAYOUT
    }
}

public open class InDependaddr(
    public var id46Addr: InAddr4in6? = null,
    public var id6Addr: In6Addr? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "in_dependaddr").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()
}

public open class InEndpoints(
    public var ieFport: kotlin.UShort,
    public var ieLport: kotlin.UShort,
    public var ieDependfaddr: InDependaddr,
    public var ieDependladdr: InDependaddr,
    public var ie6Zoneid: kotlin.UInt,
) {
    public open fun clone(): InEndpoints = InEndpoints(ieFport, ieLport, ieDependfaddr, ieDependladdr, ie6Zoneid)

    override fun toString(): String = "in_endpoints { ie_fport: $ieFport, ie_lport: $ieLport, ie_dependfaddr: $ieDependfaddr, ie_dependladdr: $ieDependladdr, ie6_zoneid: $ie6Zoneid }"

    public companion object
}

public open class InConninfo(
    public var incFlags: UByte,
    public var incLen: UByte,
    public var incFibnum: kotlin.UShort,
    public var incIe: InEndpoints,
) {
    public open fun clone(): InConninfo = InConninfo(incFlags, incLen, incFibnum, incIe)

    override fun toString(): String = "in_conninfo { inc_flags: $incFlags, inc_len: $incLen, inc_fibnum: $incFibnum, inc_ie: $incIe }"

    public companion object
}

public open class XktlsSessionOnedir(
    // Note: this field is called `gen` in upstream FreeBSD, but `gen` is
    // reserved keyword in Rust since the 2024 Edition, hence `gennum`.
    public var gennum: kotlin.ULong,
    public var rsrv1: ULongArray,
    public var rsrv2: UIntArray,
    public var iv: UByteArray,
    public var cipherAlgorithm: Int,
    public var authAlgorithm: Int,
    public var cipherKeyLen: kotlin.UShort,
    public var ivLen: kotlin.UShort,
    public var authKeyLen: kotlin.UShort,
    public var maxFrameLen: kotlin.UShort,
    public var tlsVmajor: UByte,
    public var tlsVminor: UByte,
    public var tlsHlen: UByte,
    public var tlsTlen: UByte,
    public var tlsBs: UByte,
    public var flags: UByte,
    public var drvStLen: kotlin.UShort,
    public var ifnet: MutableList<CChar>,
) {
    public open fun clone(): XktlsSessionOnedir = XktlsSessionOnedir(gennum, rsrv1.copyOf(), rsrv2.copyOf(), iv.copyOf(), cipherAlgorithm, authAlgorithm, cipherKeyLen, ivLen, authKeyLen, maxFrameLen, tlsVmajor, tlsVminor, tlsHlen, tlsTlen, tlsBs, flags, drvStLen, ifnet.toMutableList())

    override fun toString(): String = "xktls_session_onedir { gennum: $gennum, _rsrv1: ${rsrv1.asList()}, _rsrv2: ${rsrv2.asList()}, iv: ${iv.asList()}, cipher_algorithm: $cipherAlgorithm, auth_algorithm: $authAlgorithm, cipher_key_len: $cipherKeyLen, iv_len: $ivLen, auth_key_len: $authKeyLen, max_frame_len: $maxFrameLen, tls_vmajor: $tlsVmajor, tls_vminor: $tlsVminor, tls_hlen: $tlsHlen, tls_tlen: $tlsTlen, tls_bs: $tlsBs, flags: $flags, drv_st_len: $drvStLen, ifnet: $ifnet }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XktlsSessionOnedir> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XktlsSessionOnedir",
                    fields =
                        listOf(
                            FieldSpec("gennum", 8L, 8L),
                            FieldSpec("rsrv1", 64L, 8L),
                            FieldSpec("rsrv2", 32L, 4L),
                            FieldSpec("iv", 32L, 1L),
                            FieldSpec("cipherAlgorithm", 4L, 4L),
                            FieldSpec("authAlgorithm", 4L, 4L),
                            FieldSpec("cipherKeyLen", 2L, 2L),
                            FieldSpec("ivLen", 2L, 2L),
                            FieldSpec("authKeyLen", 2L, 2L),
                            FieldSpec("maxFrameLen", 2L, 2L),
                            FieldSpec("tlsVmajor", 1L, 1L),
                            FieldSpec("tlsVminor", 1L, 1L),
                            FieldSpec("tlsHlen", 1L, 1L),
                            FieldSpec("tlsTlen", 1L, 1L),
                            FieldSpec("tlsBs", 1L, 1L),
                            FieldSpec("flags", 1L, 1L),
                            FieldSpec("drvStLen", 2L, 2L),
                            FieldSpec("ifnet", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XktlsSessionOnedir(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveArrayLayouts.uLongArray(8)).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uIntArray(8)).readNative(addr + 72L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 136L),
                        (PrimitiveLayouts.I32).readNative(addr + 140L),
                        (PrimitiveLayouts.U16).readNative(addr + 144L),
                        (PrimitiveLayouts.U16).readNative(addr + 146L),
                        (PrimitiveLayouts.U16).readNative(addr + 148L),
                        (PrimitiveLayouts.U16).readNative(addr + 150L),
                        (PrimitiveLayouts.U8).readNative(addr + 152L),
                        (PrimitiveLayouts.U8).readNative(addr + 153L),
                        (PrimitiveLayouts.U8).readNative(addr + 154L),
                        (PrimitiveLayouts.U8).readNative(addr + 155L),
                        (PrimitiveLayouts.U8).readNative(addr + 156L),
                        (PrimitiveLayouts.U8).readNative(addr + 157L),
                        (PrimitiveLayouts.U16).readNative(addr + 158L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + 160L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.gennum)
                    (PrimitiveArrayLayouts.uLongArray(8)).writeNative(addr + 8L, value.rsrv1)
                    (PrimitiveArrayLayouts.uIntArray(8)).writeNative(addr + 72L, value.rsrv2)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 104L, value.iv)
                    (PrimitiveLayouts.I32).writeNative(addr + 136L, value.cipherAlgorithm)
                    (PrimitiveLayouts.I32).writeNative(addr + 140L, value.authAlgorithm)
                    (PrimitiveLayouts.U16).writeNative(addr + 144L, value.cipherKeyLen)
                    (PrimitiveLayouts.U16).writeNative(addr + 146L, value.ivLen)
                    (PrimitiveLayouts.U16).writeNative(addr + 148L, value.authKeyLen)
                    (PrimitiveLayouts.U16).writeNative(addr + 150L, value.maxFrameLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 152L, value.tlsVmajor)
                    (PrimitiveLayouts.U8).writeNative(addr + 153L, value.tlsVminor)
                    (PrimitiveLayouts.U8).writeNative(addr + 154L, value.tlsHlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 155L, value.tlsTlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 156L, value.tlsBs)
                    (PrimitiveLayouts.U8).writeNative(addr + 157L, value.flags)
                    (PrimitiveLayouts.U16).writeNative(addr + 158L, value.drvStLen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + 160L, value.ifnet)
                },
            )

        public fun typeLayout(): StructTypeLayout<XktlsSessionOnedir> = TYPE_LAYOUT
    }
}

public open class XktlsSession(
    public var tsz: kotlin.UInt,
    public var fsz: kotlin.UInt,
    public var inpGencnt: kotlin.ULong,
    public var soPcb: KvaddrT,
    public var coninf: InConninfo,
    public var rxVlanId: CUshort,
    public var rcv: XktlsSessionOnedir,
    public var snd: XktlsSessionOnedir,
) {
    public open fun clone(): XktlsSession = XktlsSession(tsz, fsz, inpGencnt, soPcb, coninf, rxVlanId, rcv, snd)

    override fun toString(): String = "xktls_session { tsz: $tsz, fsz: $fsz, inp_gencnt: $inpGencnt, so_pcb: $soPcb, coninf: $coninf, rx_vlan_id: $rxVlanId, rcv: $rcv, snd: $snd }"

    public companion object
}
