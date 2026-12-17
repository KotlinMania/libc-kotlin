@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib.vita

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.newlib.BlkcntT
import io.github.kotlinmania.libc.unix.newlib.BlksizeT
import io.github.kotlinmania.libc.unix.newlib.DevT
import io.github.kotlinmania.libc.unix.newlib.InAddr
import io.github.kotlinmania.libc.unix.newlib.InoT
import io.github.kotlinmania.libc.unix.newlib.ModeT
import io.github.kotlinmania.libc.unix.newlib.NlinkT
import io.github.kotlinmania.libc.unix.newlib.OffT
import io.github.kotlinmania.libc.unix.newlib.SaFamilyT
import io.github.kotlinmania.libc.unix.newlib.SocklenT
import io.github.kotlinmania.libc.unix.newlib.TimeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: CInt,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SocklenT,
    public var msgFlags: CInt,
) {
    public var msgName: MutPtr = msgNameCtorArg
        internal set

    public var msgIov: MutPtr = msgIovCtorArg
        internal set

    public var msgControl: MutPtr = msgControlCtorArg
        internal set

    public open fun clone(): Msghdr = Msghdr(msgName, msgNamelen, msgIov, msgIovlen, msgControl, msgControllen, msgFlags)

    override fun toString(): String = "msghdr { msg_name: $msgName, msg_namelen: $msgNamelen, msg_iov: $msgIov, msg_iovlen: $msgIovlen, msg_control: $msgControl, msg_controllen: $msgControllen, msg_flags: $msgFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msghdr",
                    fields =
                        listOf(
                            FieldSpec("msgName", 8L, 8L),
                            FieldSpec("msgNamelen", 4L, 4L),
                            FieldSpec("msgIov", 8L, 8L),
                            FieldSpec("msgIovlen", 4L, 4L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 4L, 4L),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: CInt,
            msgControl: MutPtr,
            msgControllen: SocklenT,
            msgFlags: CInt,
        ): Msghdr =
            Msghdr(
                msgNameCtorArg = msgName,
                msgNamelen = msgNamelen,
                msgIovCtorArg = msgIov,
                msgIovlen = msgIovlen,
                msgControlCtorArg = msgControl,
                msgControllen = msgControllen,
                msgFlags = msgFlags,
            )
    }
}

public open class Sockaddr(
    public var saLen: UByte,
    public var saFamily: SaFamilyT,
    public var saData: MutableList<CChar>,
) {
    public open fun clone(): Sockaddr = Sockaddr(saLen, saFamily, saData.toMutableList())

    override fun toString(): String = "sockaddr { sa_len: $saLen, sa_family: $saFamily, sa_data: $saData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saLen", 1L, 1L),
                            FieldSpec("saFamily", 1L, 1L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.saLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.saFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class SockaddrIn6(
    public var sin6Len: UByte,
    public var sin6Family: SaFamilyT,
    public var sin6Port: InPortT,
    public var sin6Flowinfo: UInt,
    public var sin6Addr: In6Addr,
    public var sin6Vport: InPortT,
    public var sin6ScopeId: UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Len, sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6Vport, sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_len: $sin6Len, sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_vport: $sin6Vport, sin6_scope_id: $sin6ScopeId }"

    public companion object
}

public open class SockaddrIn(
    public var sinLen: UByte,
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinVport: InPortT,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr, sinVport, sinZero.copyOf())

    override fun toString(): String = "sockaddr_in { sin_len: $sinLen, sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_vport: $sinVport, sin_zero: ${sinZero.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinLen", 1L, 1L),
                            FieldSpec("sinFamily", 1L, 1L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", InAddr.typeLayout().sizeBytes, InAddr.typeLayout().alignBytes),
                            FieldSpec("sinVport", 2L, 2L),
                            FieldSpec("sinZero", 6L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinAddr")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinVport")),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinZero")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinAddr"), value.sinAddr)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinVport"), value.sinVport)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinZero"), value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var ssLen: UByte,
    public var sunFamily: SaFamilyT,
    public var sunPath: MutableList<CChar>,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(ssLen, sunFamily, sunPath.toMutableList())

    override fun toString(): String = "sockaddr_un { ss_len: $ssLen, sun_family: $sunFamily, sun_path: $sunPath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrUn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrUn",
                    fields =
                        listOf(
                            FieldSpec("ssLen", 1L, 1L),
                            FieldSpec("sunFamily", 1L, 1L),
                            FieldSpec("sunPath", 108L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sunFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).writeNative(addr + 2L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssLen: UByte,
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssAlign: Long,
    public var ssPad2: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1.copyOf(), ssAlign, ssPad2.copyOf())

    override fun toString(): String = "sockaddr_storage { ss_len: $ssLen, ss_family: $ssFamily, __ss_pad1: ${ssPad1.asList()}, __ss_align: $ssAlign, __ss_pad2: ${ssPad2.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssLen", 1L, 1L),
                            FieldSpec("ssFamily", 1L, 1L),
                            FieldSpec("ssPad1", 2L, 1L),
                            FieldSpec("ssAlign", 8L, 8L),
                            FieldSpec("ssPad2", 116L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(2)).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(116)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(2)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssAlign)
                    (PrimitiveArrayLayouts.uByteArray(116)).writeNative(addr + 16L, value.ssPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class SchedParam(
    public var schedPriority: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority)

    override fun toString(): String = "sched_param { sched_priority: $schedPriority }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.schedPriority)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stAtime: TimeT,
    public var stMtime: TimeT,
    public var stCtime: TimeT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stSpare4: MutableList<CLong>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtime, stMtime, stCtime, stBlksize, stBlocks, stSpare4.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_atime: $stAtime, st_mtime: $stMtime, st_ctime: $stCtime, st_blksize: $stBlksize, st_blocks: $stBlocks, st_spare4: $stSpare4 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stIno", 4L, 4L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stAtime", 4L, 4L),
                            FieldSpec("stMtime", 4L, 4L),
                            FieldSpec("stCtime", 4L, 4L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", 4L, 4L),
                            FieldSpec("stSpare4", ((2).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 52L),
                        (PrimitiveLayouts.I32).readNative(addr + 56L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare4")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.stIno)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.stMode)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.stAtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.stMtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.stCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 52L, value.stBlksize)
                    (PrimitiveLayouts.I32).writeNative(addr + 56L, value.stBlocks)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare4"), value.stSpare4)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var offset: UByteArray,
    public var dName: MutableList<CChar>,
    public var pad: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(offset.copyOf(), dName.toMutableList(), pad.copyOf())

    override fun toString(): String = "dirent { __offset: ${offset.asList()}, d_name: $dName, __pad: ${pad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("offset", 88L, 1L),
                            FieldSpec("dName", 256L, 1L),
                            FieldSpec("pad", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveArrayLayouts.uByteArray(88)).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 88L).toMutableList(),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 344L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(88)).writeNative(addr, value.offset)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 88L, value.dName)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 344L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}
