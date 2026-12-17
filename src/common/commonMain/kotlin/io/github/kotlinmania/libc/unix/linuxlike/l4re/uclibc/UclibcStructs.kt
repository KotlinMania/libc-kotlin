@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc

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
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.FsidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.Sockaddr
import io.github.kotlinmania.libc.unix.linuxlike.l4re.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.Fsblkcnt64T
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.FsblkcntT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.Fsfilcnt64T
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.FsfilcntT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.FswordT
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
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public open class Cmsghdr(
    public var cmsgLen: SizeT,
    public var cmsgLevel: CInt,
    public var cmsgType: CInt,
) {
    public open fun clone(): Cmsghdr = Cmsghdr(cmsgLen, cmsgLevel, cmsgType)

    override fun toString(): String = "cmsghdr { cmsg_len: $cmsgLen, cmsg_level: $cmsgLevel, cmsg_type: $cmsgType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmsgLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLen")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLevel")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgType")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLen"), value.cmsgLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLevel"), value.cmsgLevel)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgType"), value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: SizeT,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SizeT,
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
                            FieldSpec("msgIovlen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgIovlen")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControl")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControllen")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgIovlen"), value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControl"), value.msgControl)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControllen"), value.msgControllen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFlags"), value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: SizeT,
            msgControl: MutPtr,
            msgControllen: SizeT,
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

public open class Statfs(
    public var fType: FswordT,
    public var fBsize: FswordT,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFsid: FsidT,
    public var fNamelen: FswordT,
    public var fFrsize: FswordT,
    public var fFlags: FswordT,
    public var fSpare: MutableList<FswordT>,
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
                            FieldSpec("fType", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fSpare", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Statfs64(
    public var fType: FswordT,
    public var fBsize: FswordT,
    public var fBlocks: Fsblkcnt64T,
    public var fBfree: Fsblkcnt64T,
    public var fBavail: Fsblkcnt64T,
    public var fFiles: Fsfilcnt64T,
    public var fFfree: Fsfilcnt64T,
    public var fFsid: FsidT,
    public var fNamelen: FswordT,
    public var fFrsize: FswordT,
    public var fFlags: FswordT,
    public var fSpare: MutableList<FswordT>,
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
                            FieldSpec("fType", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("fSpare", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
    }
}

public open class Statvfs64(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: Fsfilcnt64T,
    public var fBfree: Fsfilcnt64T,
    public var fBavail: Fsfilcnt64T,
    public var fFiles: Fsfilcnt64T,
    public var fFfree: Fsfilcnt64T,
    public var fFavail: Fsfilcnt64T,
    public var fFsid: CUlong,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: MutableList<CInt>,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare.toMutableList())

    override fun toString(): String = "statvfs64 { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs64",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
    }
}

public open class IpcPerm(
    public var key: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: CUint,
    public var seq: CUshort,
    public var pad2: CUshort,
    public var unused1: CUlong,
    public var unused2: CUlong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, uid, gid, cuid, cgid, mode, seq, pad2, unused1, unused2)

    override fun toString(): String = "ipc_perm { __key: $key, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __seq: $seq, __pad2: $pad2, __unused1: $unused1, __unused2: $unused2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("key", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 2L, 2L),
                            FieldSpec("pad2", 2L, 2L),
                            FieldSpec("unused1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("unused2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 26L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.key)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cgid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.mode)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 24L, value.seq)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 26L, value.pad2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class Statvfs(
    // Different than GNU!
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
    public var fSpare: MutableList<CInt>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Sysinfo(
    public var uptime: CLong,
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
    public var f: MutableList<CChar>,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads.toMutableList(), totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, f.toMutableList())

    override fun toString(): String = "sysinfo { uptime: $uptime, loads: $loads, totalram: $totalram, freeram: $freeram, sharedram: $sharedram, bufferram: $bufferram, totalswap: $totalswap, freeswap: $freeswap, procs: $procs, pad: $pad, totalhigh: $totalhigh, freehigh: $freehigh, mem_unit: $memUnit, _f: $f }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysinfo",
                    fields =
                        listOf(
                            FieldSpec("uptime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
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
                            FieldSpec("f", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime")),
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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("f")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime"), value.uptime)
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
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("f"), value.f)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
    }
}

public open class RegexT internal constructor(
    bufferCtorArg: MutPtr,
    public var allocated: SizeT,
    public var used: SizeT,
    public var syntax: CUlong,
    fastmapCtorArg: MutPtr,
    translateCtorArg: MutPtr,
    public var reNsub: SizeT,
    public var bitfield: UByte,
) {
    public var buffer: MutPtr = bufferCtorArg
        internal set

    public var fastmap: MutPtr = fastmapCtorArg
        internal set

    public var translate: MutPtr = translateCtorArg
        internal set

    public open fun clone(): RegexT = RegexT(buffer, allocated, used, syntax, fastmap, translate, reNsub, bitfield)

    override fun toString(): String = "regex_t { __buffer: $buffer, __allocated: $allocated, __used: $used, __syntax: $syntax, __fastmap: $fastmap, __translate: $translate, __re_nsub: $reNsub, __bitfield: $bitfield }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegexT",
                    fields =
                        listOf(
                            FieldSpec("buffer", 8L, 8L),
                            FieldSpec("allocated", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("used", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("syntax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fastmap", 8L, 8L),
                            FieldSpec("translate", 8L, 8L),
                            FieldSpec("reNsub", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("bitfield", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegexT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("allocated")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("used")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("syntax")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fastmap")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("translate")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bitfield")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.buffer)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("allocated"), value.allocated)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("used"), value.used)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("syntax"), value.syntax)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fastmap"), value.fastmap)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("translate"), value.translate)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub"), value.reNsub)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bitfield"), value.bitfield)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegexT> = TYPE_LAYOUT

        public operator fun invoke(
            buffer: MutPtr,
            allocated: SizeT,
            used: SizeT,
            syntax: CUlong,
            fastmap: MutPtr,
            translate: MutPtr,
            reNsub: SizeT,
            bitfield: UByte,
        ): RegexT =
            RegexT(
                bufferCtorArg = buffer,
                allocated = allocated,
                used = used,
                syntax = syntax,
                fastmapCtorArg = fastmap,
                translateCtorArg = translate,
                reNsub = reNsub,
                bitfield = bitfield,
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
) {
    public open fun clone(): TcpInfo = TcpInfo(tcpiState, tcpiCaState, tcpiRetransmits, tcpiProbes, tcpiBackoff, tcpiOptions, tcpiSndRcvWscale, tcpiRto, tcpiAto, tcpiSndMss, tcpiRcvMss, tcpiUnacked, tcpiSacked, tcpiLost, tcpiRetrans, tcpiFackets, tcpiLastDataSent, tcpiLastAckSent, tcpiLastDataRecv, tcpiLastAckRecv, tcpiPmtu, tcpiRcvSsthresh, tcpiRtt, tcpiRttvar, tcpiSndSsthresh, tcpiSndCwnd, tcpiAdvmss, tcpiReordering, tcpiRcvRtt, tcpiRcvSpace, tcpiTotalRetrans)

    override fun toString(): String = "tcp_info { tcpi_state: $tcpiState, tcpi_ca_state: $tcpiCaState, tcpi_retransmits: $tcpiRetransmits, tcpi_probes: $tcpiProbes, tcpi_backoff: $tcpiBackoff, tcpi_options: $tcpiOptions, tcpi_snd_rcv_wscale: $tcpiSndRcvWscale, tcpi_rto: $tcpiRto, tcpi_ato: $tcpiAto, tcpi_snd_mss: $tcpiSndMss, tcpi_rcv_mss: $tcpiRcvMss, tcpi_unacked: $tcpiUnacked, tcpi_sacked: $tcpiSacked, tcpi_lost: $tcpiLost, tcpi_retrans: $tcpiRetrans, tcpi_fackets: $tcpiFackets, tcpi_last_data_sent: $tcpiLastDataSent, tcpi_last_ack_sent: $tcpiLastAckSent, tcpi_last_data_recv: $tcpiLastDataRecv, tcpi_last_ack_recv: $tcpiLastAckRecv, tcpi_pmtu: $tcpiPmtu, tcpi_rcv_ssthresh: $tcpiRcvSsthresh, tcpi_rtt: $tcpiRtt, tcpi_rttvar: $tcpiRttvar, tcpi_snd_ssthresh: $tcpiSndSsthresh, tcpi_snd_cwnd: $tcpiSndCwnd, tcpi_advmss: $tcpiAdvmss, tcpi_reordering: $tcpiReordering, tcpi_rcv_rtt: $tcpiRcvRtt, tcpi_rcv_space: $tcpiRcvSpace, tcpi_total_retrans: $tcpiTotalRetrans }"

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
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpInfo> = TYPE_LAYOUT
    }
}

public open class SchedParam(
    public var schedPriority: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority)

    override fun toString(): String = "__sched_param { __sched_priority: $schedPriority }"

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

public open class PthreadFastlock(
    public var status: CLong,
    public var spinlock: CInt,
) {
    public open fun clone(): PthreadFastlock = PthreadFastlock(status, spinlock)

    override fun toString(): String = "_pthread_fastlock { __status: $status, __spinlock: $spinlock }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadFastlock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadFastlock",
                    fields =
                        listOf(
                            FieldSpec("status", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spinlock", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadFastlock(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spinlock")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status"), value.status)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spinlock"), value.spinlock)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadFastlock> = TYPE_LAYOUT
    }
}

public open class PthreadCondT internal constructor(
    public var cLock: PthreadFastlock,
    cWaitingCtorArg: PthreadDescr,
    public var padding: UByteArray,
    public var align: PthreadCondAlignT,
) {
    public var cWaiting: PthreadDescr = cWaitingCtorArg
        internal set

    public open fun clone(): PthreadCondT = PthreadCondT(cLock, cWaiting, padding.copyOf(), align)

    override fun toString(): String = "pthread_cond_t { __c_lock: $cLock, __c_waiting: $cWaiting, __padding: ${padding.asList()}, __align: $align }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("cLock", PthreadFastlock.typeLayout().sizeBytes, PthreadFastlock.typeLayout().alignBytes),
                            FieldSpec("cWaiting", 8L, 8L),
                            FieldSpec("padding", ((PTHREAD_COND_PADDING_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("align", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PthreadFastlock.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cLock")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cWaiting")),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_PADDING_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align")),
                    )
                },
                { addr, value ->
                    (PthreadFastlock.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cLock"), value.cLock)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cWaiting"), value.cWaiting)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_PADDING_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding"), value.padding)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align"), value.align)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT

        public operator fun invoke(
            cLock: PthreadFastlock,
            cWaiting: PthreadDescr,
            padding: UByteArray,
            align: PthreadCondAlignT,
        ): PthreadCondT =
            PthreadCondT(
                cLock = cLock,
                cWaitingCtorArg = cWaiting,
                padding = padding,
                align = align,
            )
    }
}

public open class PthreadCondattrT(
    public var dummy: CInt,
) {
    public open fun clone(): PthreadCondattrT = PthreadCondattrT(dummy)

    override fun toString(): String = "pthread_condattr_t { __dummy: $dummy }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("dummy", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.dummy)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT internal constructor(
    public var mReserved: CInt,
    public var mCount: CInt,
    mOwnerCtorArg: PthreadDescr,
    public var mKind: CInt,
    public var mLock: PthreadFastlock,
) {
    public var mOwner: PthreadDescr = mOwnerCtorArg
        internal set

    public open fun clone(): PthreadMutexT = PthreadMutexT(mReserved, mCount, mOwner, mKind, mLock)

    override fun toString(): String = "pthread_mutex_t { __m_reserved: $mReserved, __m_count: $mCount, __m_owner: $mOwner, __m_kind: $mKind, __m_lock: $mLock }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("mReserved", 4L, 4L),
                            FieldSpec("mCount", 4L, 4L),
                            FieldSpec("mOwner", 8L, 8L),
                            FieldSpec("mKind", 4L, 4L),
                            FieldSpec("mLock", PthreadFastlock.typeLayout().sizeBytes, PthreadFastlock.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PthreadFastlock.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mLock")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.mReserved)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.mCount)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.mOwner)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.mKind)
                    (PthreadFastlock.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mLock"), value.mLock)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT

        public operator fun invoke(
            mReserved: CInt,
            mCount: CInt,
            mOwner: PthreadDescr,
            mKind: CInt,
            mLock: PthreadFastlock,
        ): PthreadMutexT =
            PthreadMutexT(
                mReserved = mReserved,
                mCount = mCount,
                mOwnerCtorArg = mOwner,
                mKind = mKind,
                mLock = mLock,
            )
    }
}

public open class PthreadMutexattrT(
    public var mutexkind: CInt,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(mutexkind)

    override fun toString(): String = "pthread_mutexattr_t { __mutexkind: $mutexkind }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("mutexkind", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.mutexkind)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT internal constructor(
    public var rwLock: PthreadFastlock,
    public var rwReaders: CInt,
    rwWriterCtorArg: PthreadDescr,
    rwReadWaitingCtorArg: PthreadDescr,
    rwWriteWaitingCtorArg: PthreadDescr,
    public var rwKind: CInt,
    public var rwPshared: CInt,
) {
    public var rwWriter: PthreadDescr = rwWriterCtorArg
        internal set

    public var rwReadWaiting: PthreadDescr = rwReadWaitingCtorArg
        internal set

    public var rwWriteWaiting: PthreadDescr = rwWriteWaitingCtorArg
        internal set

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(rwLock, rwReaders, rwWriter, rwReadWaiting, rwWriteWaiting, rwKind, rwPshared)

    override fun toString(): String = "pthread_rwlock_t { __rw_lock: $rwLock, __rw_readers: $rwReaders, __rw_writer: $rwWriter, __rw_read_waiting: $rwReadWaiting, __rw_write_waiting: $rwWriteWaiting, __rw_kind: $rwKind, __rw_pshared: $rwPshared }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("rwLock", PthreadFastlock.typeLayout().sizeBytes, PthreadFastlock.typeLayout().alignBytes),
                            FieldSpec("rwReaders", 4L, 4L),
                            FieldSpec("rwWriter", 8L, 8L),
                            FieldSpec("rwReadWaiting", 8L, 8L),
                            FieldSpec("rwWriteWaiting", 8L, 8L),
                            FieldSpec("rwKind", 4L, 4L),
                            FieldSpec("rwPshared", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PthreadFastlock.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwLock")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwReaders")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwWriter")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwReadWaiting")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwWriteWaiting")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwKind")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwPshared")),
                    )
                },
                { addr, value ->
                    (PthreadFastlock.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwLock"), value.rwLock)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwReaders"), value.rwReaders)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwWriter"), value.rwWriter)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwReadWaiting"), value.rwReadWaiting)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwWriteWaiting"), value.rwWriteWaiting)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwKind"), value.rwKind)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwPshared"), value.rwPshared)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT

        public operator fun invoke(
            rwLock: PthreadFastlock,
            rwReaders: CInt,
            rwWriter: PthreadDescr,
            rwReadWaiting: PthreadDescr,
            rwWriteWaiting: PthreadDescr,
            rwKind: CInt,
            rwPshared: CInt,
        ): PthreadRwlockT =
            PthreadRwlockT(
                rwLock = rwLock,
                rwReaders = rwReaders,
                rwWriterCtorArg = rwWriter,
                rwReadWaitingCtorArg = rwReadWaiting,
                rwWriteWaitingCtorArg = rwWriteWaiting,
                rwKind = rwKind,
                rwPshared = rwPshared,
            )
    }
}

public open class PthreadRwlockattrT(
    public var lockkind: CInt,
    public var pshared: CInt,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(lockkind, pshared)

    override fun toString(): String = "pthread_rwlockattr_t { __lockkind: $lockkind, __pshared: $pshared }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("lockkind", 4L, 4L),
                            FieldSpec("pshared", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.lockkind)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.pshared)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT internal constructor(
    public var baLock: PthreadFastlock,
    public var baRequired: CInt,
    public var baPresent: CInt,
    baWaitingCtorArg: PthreadDescr,
) {
    public var baWaiting: PthreadDescr = baWaitingCtorArg
        internal set

    public open fun clone(): PthreadBarrierT = PthreadBarrierT(baLock, baRequired, baPresent, baWaiting)

    override fun toString(): String = "pthread_barrier_t { __ba_lock: $baLock, __ba_required: $baRequired, __ba_present: $baPresent, __ba_waiting: $baWaiting }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierT",
                    fields =
                        listOf(
                            FieldSpec("baLock", PthreadFastlock.typeLayout().sizeBytes, PthreadFastlock.typeLayout().alignBytes),
                            FieldSpec("baRequired", 4L, 4L),
                            FieldSpec("baPresent", 4L, 4L),
                            FieldSpec("baWaiting", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierT(
                        (PthreadFastlock.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baLock")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baRequired")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baPresent")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baWaiting")),
                    )
                },
                { addr, value ->
                    (PthreadFastlock.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baLock"), value.baLock)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baRequired"), value.baRequired)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baPresent"), value.baPresent)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baWaiting"), value.baWaiting)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadBarrierT> = TYPE_LAYOUT

        public operator fun invoke(
            baLock: PthreadFastlock,
            baRequired: CInt,
            baPresent: CInt,
            baWaiting: PthreadDescr,
        ): PthreadBarrierT =
            PthreadBarrierT(
                baLock = baLock,
                baRequired = baRequired,
                baPresent = baPresent,
                baWaitingCtorArg = baWaiting,
            )
    }
}

public open class PthreadBarrierattrT(
    public var pshared: CInt,
) {
    public open fun clone(): PthreadBarrierattrT = PthreadBarrierattrT(pshared)

    override fun toString(): String = "pthread_barrierattr_t { __pshared: $pshared }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierattrT",
                    fields =
                        listOf(
                            FieldSpec("pshared", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierattrT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.pshared)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadBarrierattrT> = TYPE_LAYOUT
    }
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
