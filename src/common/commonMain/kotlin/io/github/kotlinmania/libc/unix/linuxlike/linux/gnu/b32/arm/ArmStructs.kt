package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.arm

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.FsidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Blkcnt64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.BlksizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.FsblkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.FsfilcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.FswordT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.MsglenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.MsgqnumT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.NlinkT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.ShmattT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.SigsetT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.TimeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke()
}

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saFlags: CInt,
    public var saRestorer: CFnPtr?,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask, saFlags, saRestorer)

    override fun toString(): String = "sigaction { sa_sigaction: $saSigaction, sa_mask: $saMask, sa_flags: $saFlags, sa_restorer: ${saRestorer?.let { "Some($it)" } ?: "None"} }"

    public companion object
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
    public var fSpare: IntArray,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare.copyOf())

    override fun toString(): String = "statfs { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: ${fSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fBsize", 4L, 4L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 4L, 4L),
                            FieldSpec("fFrsize", 4L, 4L),
                            FieldSpec("fFlags", 4L, 4L),
                            FieldSpec("fSpare", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.fType)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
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

public open class IpcPerm(
    public var key: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: CUshort,
    public var pad1: CUshort,
    public var seq: CUshort,
    public var pad2: CUshort,
    public var unused1: CUlong,
    public var unused2: CUlong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, uid, gid, cuid, cgid, mode, pad1, seq, pad2, unused1, unused2)

    override fun toString(): String = "ipc_perm { __key: $key, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __pad1: $pad1, __seq: $seq, __pad2: $pad2, __unused1: $unused1, __unused2: $unused2 }"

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
                            FieldSpec("mode", 2L, 2L),
                            FieldSpec("pad1", 2L, 2L),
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
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 22L),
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
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 20L, value.mode)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 22L, value.pad1)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 24L, value.seq)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 26L, value.pad2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class Stat64(
    public var stDev: DevT,
    public var pad1: CUint,
    public var stIno: CUlong,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var pad2: CUint,
    public var stSize: Off64T,
    public var stBlksize: BlksizeT,
    public var stBlocks: Blkcnt64T,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var atimePad: CInt,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var mtimePad: CInt,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var ctimePad: CInt,
) {
    public open fun clone(): Stat64 = Stat64(stDev, pad1, stIno, stMode, stNlink, stUid, stGid, stRdev, pad2, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, atimePad, stMtime, stMtimeNsec, mtimePad, stCtime, stCtimeNsec, ctimePad)

    override fun toString(): String = "stat64 { st_dev: $stDev, __pad1: $pad1, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, __pad2: $pad2, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, _atime_pad: $atimePad, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, _mtime_pad: $mtimePad, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, _ctime_pad: $ctimePad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat64",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("stIno", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("pad2", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("atimePad", 4L, 4L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mtimePad", 4L, 4L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ctimePad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("atimePad")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mtimePad")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ctimePad")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.pad1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno"), value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode"), value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink"), value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid"), value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid"), value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev"), value.stRdev)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("atimePad"), value.atimePad)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mtimePad"), value.mtimePad)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ctimePad"), value.ctimePad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat64> = TYPE_LAYOUT
    }
}

public open class Statfs64(
    public var fType: FswordT,
    public var fBsize: FswordT,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: ULong,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFsid: FsidT,
    public var fNamelen: FswordT,
    public var fFrsize: FswordT,
    public var fFlags: FswordT,
    public var fSpare: IntArray,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare.copyOf())

    override fun toString(): String = "statfs64 { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: ${fSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fBsize", 4L, 4L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 4L, 4L),
                            FieldSpec("fFrsize", 4L, 4L),
                            FieldSpec("fFlags", 4L, 4L),
                            FieldSpec("fSpare", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.fType)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
    }
}

public open class Statvfs64(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: ULong,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFavail: ULong,
    public var fFsid: CUlong,
    public var fUnused: CInt,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: MutableList<CInt>,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fUnused, fFlag, fNamemax, fSpare.toMutableList())

    override fun toString(): String = "statvfs64 { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, __f_unused: $fUnused, f_flag: $fFlag, f_namemax: $fNamemax, __f_spare: $fSpare }"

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
                            FieldSpec("fUnused", 4L, 4L),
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
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fUnused")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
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
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fUnused"), value.fUnused)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmAtime: TimeT,
    public var unused1: CUlong,
    public var shmDtime: TimeT,
    public var unused2: CUlong,
    public var shmCtime: TimeT,
    public var unused3: CUlong,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: ShmattT,
    public var unused4: CUlong,
    public var unused5: CUlong,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmAtime, unused1, shmDtime, unused2, shmCtime, unused3, shmCpid, shmLpid, shmNattch, unused4, unused5)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_atime: $shmAtime, __unused1: $unused1, shm_dtime: $shmDtime, __unused2: $unused2, shm_ctime: $shmCtime, __unused3: $unused3, shm_cpid: $shmCpid, shm_lpid: $shmLpid, shm_nattch: $shmNattch, __unused4: $unused4, __unused5: $unused5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("unused1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("unused2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("unused3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("unused4", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("unused5", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class MsqidDs(
    public var msgPerm: IpcPerm,
    public var msgStime: TimeT,
    public var glibcReserved1: CUlong,
    public var msgRtime: TimeT,
    public var glibcReserved2: CUlong,
    public var msgCtime: TimeT,
    public var glibcReserved3: CUlong,
    public var msgCbytes: CUlong,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var glibcReserved4: CUlong,
    public var glibcReserved5: CUlong,
) {
    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgStime, glibcReserved1, msgRtime, glibcReserved2, msgCtime, glibcReserved3, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, glibcReserved4, glibcReserved5)

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, msg_stime: $msgStime, __glibc_reserved1: $glibcReserved1, msg_rtime: $msgRtime, __glibc_reserved2: $glibcReserved2, msg_ctime: $msgCtime, __glibc_reserved3: $glibcReserved3, __msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, __glibc_reserved4: $glibcReserved4, __glibc_reserved5: $glibcReserved5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("glibcReserved1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("glibcReserved2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("glibcReserved3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgCbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQnum", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("glibcReserved4", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("glibcReserved5", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved1")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved2")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved5")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved1"), value.glibcReserved1)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved2"), value.glibcReserved2)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3"), value.glibcReserved3)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4"), value.glibcReserved4)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved5"), value.glibcReserved5)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: MutableList<CInt>,
    public var align: MutableList<Usize>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad.toMutableList(), align.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, _pad: $pad, _align: $align }"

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

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssFlags: CInt,
    public var ssSize: SizeT,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssFlags, ssSize)

    override fun toString(): String = "stack_t { ss_sp: $ssSp, ss_flags: $ssFlags, ss_size: $ssSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("ssSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ssFlags)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize"), value.ssSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssFlags: CInt,
            ssSize: SizeT,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssFlags = ssFlags,
                ssSize = ssSize,
            )
    }
}

public open class McontextT(
    public var trapNo: CUlong,
    public var errorCode: CUlong,
    public var oldmask: CUlong,
    public var armR0: CUlong,
    public var armR1: CUlong,
    public var armR2: CUlong,
    public var armR3: CUlong,
    public var armR4: CUlong,
    public var armR5: CUlong,
    public var armR6: CUlong,
    public var armR7: CUlong,
    public var armR8: CUlong,
    public var armR9: CUlong,
    public var armR10: CUlong,
    public var armFp: CUlong,
    public var armIp: CUlong,
    public var armSp: CUlong,
    public var armLr: CUlong,
    public var armPc: CUlong,
    public var armCpsr: CUlong,
    public var faultAddress: CUlong,
) {
    public open fun clone(): McontextT = McontextT(trapNo, errorCode, oldmask, armR0, armR1, armR2, armR3, armR4, armR5, armR6, armR7, armR8, armR9, armR10, armFp, armIp, armSp, armLr, armPc, armCpsr, faultAddress)

    override fun toString(): String = "mcontext_t { trap_no: $trapNo, error_code: $errorCode, oldmask: $oldmask, arm_r0: $armR0, arm_r1: $armR1, arm_r2: $armR2, arm_r3: $armR3, arm_r4: $armR4, arm_r5: $armR5, arm_r6: $armR6, arm_r7: $armR7, arm_r8: $armR8, arm_r9: $armR9, arm_r10: $armR10, arm_fp: $armFp, arm_ip: $armIp, arm_sp: $armSp, arm_lr: $armLr, arm_pc: $armPc, arm_cpsr: $armCpsr, fault_address: $faultAddress }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("trapNo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("errorCode", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("oldmask", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR0", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR4", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR5", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR6", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR7", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR8", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR9", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR10", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armFp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armIp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armSp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armLr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armPc", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armCpsr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("faultAddress", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("trapNo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("oldmask")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR0")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR3")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR4")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR5")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR6")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR7")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR8")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR9")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR10")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armFp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armIp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armSp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armLr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armPc")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armCpsr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("faultAddress")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("trapNo"), value.trapNo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode"), value.errorCode)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("oldmask"), value.oldmask)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR0"), value.armR0)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR1"), value.armR1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR2"), value.armR2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR3"), value.armR3)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR4"), value.armR4)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR5"), value.armR5)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR6"), value.armR6)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR7"), value.armR7)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR8"), value.armR8)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR9"), value.armR9)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR10"), value.armR10)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armFp"), value.armFp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armIp"), value.armIp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armSp"), value.armSp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armLr"), value.armLr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armPc"), value.armPc)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armCpsr"), value.armCpsr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("faultAddress"), value.faultAddress)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public open class UserRegs(
    public var armR0: CUlong,
    public var armR1: CUlong,
    public var armR2: CUlong,
    public var armR3: CUlong,
    public var armR4: CUlong,
    public var armR5: CUlong,
    public var armR6: CUlong,
    public var armR7: CUlong,
    public var armR8: CUlong,
    public var armR9: CUlong,
    public var armR10: CUlong,
    public var armFp: CUlong,
    public var armIp: CUlong,
    public var armSp: CUlong,
    public var armLr: CUlong,
    public var armPc: CUlong,
    public var armCpsr: CUlong,
    public var armOrigR0: CUlong,
) {
    public open fun clone(): UserRegs = UserRegs(armR0, armR1, armR2, armR3, armR4, armR5, armR6, armR7, armR8, armR9, armR10, armFp, armIp, armSp, armLr, armPc, armCpsr, armOrigR0)

    override fun toString(): String = "user_regs { arm_r0: $armR0, arm_r1: $armR1, arm_r2: $armR2, arm_r3: $armR3, arm_r4: $armR4, arm_r5: $armR5, arm_r6: $armR6, arm_r7: $armR7, arm_r8: $armR8, arm_r9: $armR9, arm_r10: $armR10, arm_fp: $armFp, arm_ip: $armIp, arm_sp: $armSp, arm_lr: $armLr, arm_pc: $armPc, arm_cpsr: $armCpsr, arm_orig_r0: $armOrigR0 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserRegs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserRegs",
                    fields =
                        listOf(
                            FieldSpec("armR0", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR4", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR5", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR6", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR7", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR8", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR9", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR10", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armFp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armIp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armSp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armLr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armPc", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armCpsr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armOrigR0", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserRegs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR0")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR3")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR4")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR5")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR6")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR7")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR8")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR9")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR10")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armFp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armIp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armSp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armLr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armPc")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armCpsr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armOrigR0")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR0"), value.armR0)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR1"), value.armR1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR2"), value.armR2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR3"), value.armR3)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR4"), value.armR4)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR5"), value.armR5)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR6"), value.armR6)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR7"), value.armR7)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR8"), value.armR8)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR9"), value.armR9)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR10"), value.armR10)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armFp"), value.armFp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armIp"), value.armIp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armSp"), value.armSp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armLr"), value.armLr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armPc"), value.armPc)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armCpsr"), value.armCpsr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armOrigR0"), value.armOrigR0)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserRegs> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmask: SigsetT,
    public var ucRegspace: MutableList<CUlong>,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack, ucMcontext, ucSigmask, ucRegspace.toMutableList())

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_stack: $ucStack, uc_mcontext: $ucMcontext, uc_sigmask: $ucSigmask, uc_regspace: $ucRegspace }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("ucMcontext", McontextT.typeLayout().sizeBytes, McontextT.typeLayout().alignBytes),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("ucRegspace", ((128).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink")),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 128)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucRegspace")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags"), value.ucFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink"), value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 128)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucRegspace"), value.ucRegspace)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmask: SigsetT,
            ucRegspace: MutableList<CUlong>,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
                ucSigmask = ucSigmask,
                ucRegspace = ucRegspace,
            )
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<LongArray> = PrimitiveArrayLayouts.longArray(2),
) {
    public var priv: LongArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: LongArray, fieldLayout: TypeLayout<LongArray> = PrimitiveArrayLayouts.longArray(2)) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 8L)), AlignedTypeLayout(fieldLayout, 8L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: LongArray, fieldLayout: TypeLayout<LongArray> = PrimitiveArrayLayouts.longArray(2)): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<LongArray> = PrimitiveArrayLayouts.longArray(2)): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.longArray(2), 8L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
