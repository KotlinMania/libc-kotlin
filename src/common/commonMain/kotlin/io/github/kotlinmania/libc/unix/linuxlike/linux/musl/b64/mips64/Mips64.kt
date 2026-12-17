// port-lint: source unix/linux_like/linux/musl/b64/mips64.rs
package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.mips64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.FsidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.Fsblkcnt64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.FsblkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.Fsfilcnt64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.FsfilcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.TimeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public typealias WcharT = Int

public typealias U64 = CUlong

public typealias S64 = CLong

public typealias NlinkT = CUint

public typealias BlksizeT = Long

public typealias Stat64 = Stat

public open class Stat(
    public var stDev: DevT,
    public var pad1: MutableList<CInt>,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var pad2: MutableList<CUint>,
    public var stSize: OffT,
    public var pad3: CInt,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stBlksize: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.BlksizeT,
    public var pad4: CUint,
    public var stBlocks: BlkcntT,
    public var pad5: MutableList<CInt>,
) {
    public open fun clone(): Stat = Stat(stDev, pad1.toMutableList(), stIno, stMode, stNlink, stUid, stGid, stRdev, pad2.toMutableList(), stSize, pad3, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stBlksize, pad4, stBlocks, pad5.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, __pad1: $pad1, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, __pad2: $pad2, st_size: $stSize, __pad3: $pad3, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_blksize: $stBlksize, __pad4: $pad4, st_blocks: $stBlocks, __pad5: $pad5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("pad1", 12L, 4L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("pad2", 8L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("pad3", 4L, 4L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("pad4", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("pad5", 56L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 2)).readNative(addr + 56L).toMutableList(),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad4")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 14)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad5")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).writeNative(addr + 8L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.stRdev)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 2)).writeNative(addr + 56L, value.pad2)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stSize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 72L, value.pad3)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad4"), value.pad4)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 14)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad5"), value.pad5)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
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

public open class IpcPerm(
    public var key: KeyT,
    public var ipcPermKey: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var seq: CInt,
    public var pad1: CInt,
    public var unused1: CUlong,
    public var unused2: CUlong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, ipcPermKey, uid, gid, cuid, cgid, mode, seq, pad1, unused1, unused2)

    override fun toString(): String = "ipc_perm { __key: $key, __ipc_perm_key: $ipcPermKey, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __seq: $seq, __pad1: $pad1, __unused1: $unused1, __unused2: $unused2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("key", 4L, 4L),
                            FieldSpec("ipcPermKey", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("unused1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("unused2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.key)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ipcPermKey)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.seq)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.pad1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fBavail: FsblkcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFlags: CUlong,
    public var fSpare: MutableList<CUlong>,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fFrsize, fBlocks, fBfree, fFiles, fFfree, fBavail, fFsid.clone(), fNamelen, fFlags, fSpare.toMutableList())

    override fun toString(): String = "statfs { f_type: $fType, f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_files: $fFiles, f_ffree: $fFfree, f_bavail: $fBavail, f_fsid: $fFsid, f_namelen: $fNamelen, f_flags: $fFlags, f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", ((5).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Statfs64(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: Fsblkcnt64T,
    public var fBfree: Fsblkcnt64T,
    public var fFiles: Fsfilcnt64T,
    public var fFfree: Fsfilcnt64T,
    public var fBavail: Fsblkcnt64T,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFlags: CUlong,
    public var fSpare: MutableList<CUlong>,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fFrsize, fBlocks, fBfree, fFiles, fFfree, fBavail, fFsid.clone(), fNamelen, fFlags, fSpare.toMutableList())

    override fun toString(): String = "statfs64 { f_type: $fType, f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_files: $fFiles, f_ffree: $fFfree, f_bavail: $fBavail, f_fsid: $fFsid, f_namelen: $fNamelen, f_flags: $fFlags, f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", ((5).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
    }
}

public val SIGSTKSZ: SizeT = 8192u.toUsize()

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

public val SYS_READ: CLong = 5000.toCLong() + 0.toCLong()

public val SYS_WRITE: CLong = 5000.toCLong() + 1.toCLong()

public val SYS_OPEN: CLong = 5000.toCLong() + 2.toCLong()

public val SYS_CLOSE: CLong = 5000.toCLong() + 3.toCLong()

public val SYS_STAT: CLong = 5000.toCLong() + 4.toCLong()

public val SYS_FSTAT: CLong = 5000.toCLong() + 5.toCLong()

public val SYS_LSTAT: CLong = 5000.toCLong() + 6.toCLong()

public val SYS_POLL: CLong = 5000.toCLong() + 7.toCLong()

public val SYS_LSEEK: CLong = 5000.toCLong() + 8.toCLong()

public val SYS_MMAP: CLong = 5000.toCLong() + 9.toCLong()

public val SYS_MPROTECT: CLong = 5000.toCLong() + 10.toCLong()

public val SYS_MUNMAP: CLong = 5000.toCLong() + 11.toCLong()

public val SYS_BRK: CLong = 5000.toCLong() + 12.toCLong()

public val SYS_RT_SIGACTION: CLong = 5000.toCLong() + 13.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 5000.toCLong() + 14.toCLong()

public val SYS_IOCTL: CLong = 5000.toCLong() + 15.toCLong()

public val SYS_PREAD64: CLong = 5000.toCLong() + 16.toCLong()

public val SYS_PWRITE64: CLong = 5000.toCLong() + 17.toCLong()

public val SYS_READV: CLong = 5000.toCLong() + 18.toCLong()

public val SYS_WRITEV: CLong = 5000.toCLong() + 19.toCLong()

public val SYS_ACCESS: CLong = 5000.toCLong() + 20.toCLong()

public val SYS_PIPE: CLong = 5000.toCLong() + 21.toCLong()

public val SYS_NEWSELECT: CLong = 5000.toCLong() + 22.toCLong()

public val SYS_SCHED_YIELD: CLong = 5000.toCLong() + 23.toCLong()

public val SYS_MREMAP: CLong = 5000.toCLong() + 24.toCLong()

public val SYS_MSYNC: CLong = 5000.toCLong() + 25.toCLong()

public val SYS_MINCORE: CLong = 5000.toCLong() + 26.toCLong()

public val SYS_MADVISE: CLong = 5000.toCLong() + 27.toCLong()

public val SYS_SHMGET: CLong = 5000.toCLong() + 28.toCLong()

public val SYS_SHMAT: CLong = 5000.toCLong() + 29.toCLong()

public val SYS_SHMCTL: CLong = 5000.toCLong() + 30.toCLong()

public val SYS_DUP: CLong = 5000.toCLong() + 31.toCLong()

public val SYS_DUP2: CLong = 5000.toCLong() + 32.toCLong()

public val SYS_PAUSE: CLong = 5000.toCLong() + 33.toCLong()

public val SYS_NANOSLEEP: CLong = 5000.toCLong() + 34.toCLong()

public val SYS_GETITIMER: CLong = 5000.toCLong() + 35.toCLong()

public val SYS_SETITIMER: CLong = 5000.toCLong() + 36.toCLong()

public val SYS_ALARM: CLong = 5000.toCLong() + 37.toCLong()

public val SYS_GETPID: CLong = 5000.toCLong() + 38.toCLong()

public val SYS_SENDFILE: CLong = 5000.toCLong() + 39.toCLong()

public val SYS_SOCKET: CLong = 5000.toCLong() + 40.toCLong()

public val SYS_CONNECT: CLong = 5000.toCLong() + 41.toCLong()

public val SYS_ACCEPT: CLong = 5000.toCLong() + 42.toCLong()

public val SYS_SENDTO: CLong = 5000.toCLong() + 43.toCLong()

public val SYS_RECVFROM: CLong = 5000.toCLong() + 44.toCLong()

public val SYS_SENDMSG: CLong = 5000.toCLong() + 45.toCLong()

public val SYS_RECVMSG: CLong = 5000.toCLong() + 46.toCLong()

public val SYS_SHUTDOWN: CLong = 5000.toCLong() + 47.toCLong()

public val SYS_BIND: CLong = 5000.toCLong() + 48.toCLong()

public val SYS_LISTEN: CLong = 5000.toCLong() + 49.toCLong()

public val SYS_GETSOCKNAME: CLong = 5000.toCLong() + 50.toCLong()

public val SYS_GETPEERNAME: CLong = 5000.toCLong() + 51.toCLong()

public val SYS_SOCKETPAIR: CLong = 5000.toCLong() + 52.toCLong()

public val SYS_SETSOCKOPT: CLong = 5000.toCLong() + 53.toCLong()

public val SYS_GETSOCKOPT: CLong = 5000.toCLong() + 54.toCLong()

public val SYS_CLONE: CLong = 5000.toCLong() + 55.toCLong()

public val SYS_FORK: CLong = 5000.toCLong() + 56.toCLong()

public val SYS_EXECVE: CLong = 5000.toCLong() + 57.toCLong()

public val SYS_EXIT: CLong = 5000.toCLong() + 58.toCLong()

public val SYS_WAIT4: CLong = 5000.toCLong() + 59.toCLong()

public val SYS_KILL: CLong = 5000.toCLong() + 60.toCLong()

public val SYS_UNAME: CLong = 5000.toCLong() + 61.toCLong()

public val SYS_SEMGET: CLong = 5000.toCLong() + 62.toCLong()

public val SYS_SEMOP: CLong = 5000.toCLong() + 63.toCLong()

public val SYS_SEMCTL: CLong = 5000.toCLong() + 64.toCLong()

public val SYS_SHMDT: CLong = 5000.toCLong() + 65.toCLong()

public val SYS_MSGGET: CLong = 5000.toCLong() + 66.toCLong()

public val SYS_MSGSND: CLong = 5000.toCLong() + 67.toCLong()

public val SYS_MSGRCV: CLong = 5000.toCLong() + 68.toCLong()

public val SYS_MSGCTL: CLong = 5000.toCLong() + 69.toCLong()

public val SYS_FCNTL: CLong = 5000.toCLong() + 70.toCLong()

public val SYS_FLOCK: CLong = 5000.toCLong() + 71.toCLong()

public val SYS_FSYNC: CLong = 5000.toCLong() + 72.toCLong()

public val SYS_FDATASYNC: CLong = 5000.toCLong() + 73.toCLong()

public val SYS_TRUNCATE: CLong = 5000.toCLong() + 74.toCLong()

public val SYS_FTRUNCATE: CLong = 5000.toCLong() + 75.toCLong()

public val SYS_GETDENTS: CLong = 5000.toCLong() + 76.toCLong()

public val SYS_GETCWD: CLong = 5000.toCLong() + 77.toCLong()

public val SYS_CHDIR: CLong = 5000.toCLong() + 78.toCLong()

public val SYS_FCHDIR: CLong = 5000.toCLong() + 79.toCLong()

public val SYS_RENAME: CLong = 5000.toCLong() + 80.toCLong()

public val SYS_MKDIR: CLong = 5000.toCLong() + 81.toCLong()

public val SYS_RMDIR: CLong = 5000.toCLong() + 82.toCLong()

public val SYS_CREAT: CLong = 5000.toCLong() + 83.toCLong()

public val SYS_LINK: CLong = 5000.toCLong() + 84.toCLong()

public val SYS_UNLINK: CLong = 5000.toCLong() + 85.toCLong()

public val SYS_SYMLINK: CLong = 5000.toCLong() + 86.toCLong()

public val SYS_READLINK: CLong = 5000.toCLong() + 87.toCLong()

public val SYS_CHMOD: CLong = 5000.toCLong() + 88.toCLong()

public val SYS_FCHMOD: CLong = 5000.toCLong() + 89.toCLong()

public val SYS_CHOWN: CLong = 5000.toCLong() + 90.toCLong()

public val SYS_FCHOWN: CLong = 5000.toCLong() + 91.toCLong()

public val SYS_LCHOWN: CLong = 5000.toCLong() + 92.toCLong()

public val SYS_UMASK: CLong = 5000.toCLong() + 93.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 5000.toCLong() + 94.toCLong()

public val SYS_GETRLIMIT: CLong = 5000.toCLong() + 95.toCLong()

public val SYS_GETRUSAGE: CLong = 5000.toCLong() + 96.toCLong()

public val SYS_SYSINFO: CLong = 5000.toCLong() + 97.toCLong()

public val SYS_TIMES: CLong = 5000.toCLong() + 98.toCLong()

public val SYS_PTRACE: CLong = 5000.toCLong() + 99.toCLong()

public val SYS_GETUID: CLong = 5000.toCLong() + 100.toCLong()

public val SYS_SYSLOG: CLong = 5000.toCLong() + 101.toCLong()

public val SYS_GETGID: CLong = 5000.toCLong() + 102.toCLong()

public val SYS_SETUID: CLong = 5000.toCLong() + 103.toCLong()

public val SYS_SETGID: CLong = 5000.toCLong() + 104.toCLong()

public val SYS_GETEUID: CLong = 5000.toCLong() + 105.toCLong()

public val SYS_GETEGID: CLong = 5000.toCLong() + 106.toCLong()

public val SYS_SETPGID: CLong = 5000.toCLong() + 107.toCLong()

public val SYS_GETPPID: CLong = 5000.toCLong() + 108.toCLong()

public val SYS_GETPGRP: CLong = 5000.toCLong() + 109.toCLong()

public val SYS_SETSID: CLong = 5000.toCLong() + 110.toCLong()

public val SYS_SETREUID: CLong = 5000.toCLong() + 111.toCLong()

public val SYS_SETREGID: CLong = 5000.toCLong() + 112.toCLong()

public val SYS_GETGROUPS: CLong = 5000.toCLong() + 113.toCLong()

public val SYS_SETGROUPS: CLong = 5000.toCLong() + 114.toCLong()

public val SYS_SETRESUID: CLong = 5000.toCLong() + 115.toCLong()

public val SYS_GETRESUID: CLong = 5000.toCLong() + 116.toCLong()

public val SYS_SETRESGID: CLong = 5000.toCLong() + 117.toCLong()

public val SYS_GETRESGID: CLong = 5000.toCLong() + 118.toCLong()

public val SYS_GETPGID: CLong = 5000.toCLong() + 119.toCLong()

public val SYS_SETFSUID: CLong = 5000.toCLong() + 120.toCLong()

public val SYS_SETFSGID: CLong = 5000.toCLong() + 121.toCLong()

public val SYS_GETSID: CLong = 5000.toCLong() + 122.toCLong()

public val SYS_CAPGET: CLong = 5000.toCLong() + 123.toCLong()

public val SYS_CAPSET: CLong = 5000.toCLong() + 124.toCLong()

public val SYS_RT_SIGPENDING: CLong = 5000.toCLong() + 125.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 5000.toCLong() + 126.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 5000.toCLong() + 127.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 5000.toCLong() + 128.toCLong()

public val SYS_SIGALTSTACK: CLong = 5000.toCLong() + 129.toCLong()

public val SYS_UTIME: CLong = 5000.toCLong() + 130.toCLong()

public val SYS_MKNOD: CLong = 5000.toCLong() + 131.toCLong()

public val SYS_PERSONALITY: CLong = 5000.toCLong() + 132.toCLong()

public val SYS_USTAT: CLong = 5000.toCLong() + 133.toCLong()

public val SYS_STATFS: CLong = 5000.toCLong() + 134.toCLong()

public val SYS_FSTATFS: CLong = 5000.toCLong() + 135.toCLong()

public val SYS_SYSFS: CLong = 5000.toCLong() + 136.toCLong()

public val SYS_GETPRIORITY: CLong = 5000.toCLong() + 137.toCLong()

public val SYS_SETPRIORITY: CLong = 5000.toCLong() + 138.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 5000.toCLong() + 139.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 5000.toCLong() + 140.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 5000.toCLong() + 141.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 5000.toCLong() + 142.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 5000.toCLong() + 143.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 5000.toCLong() + 144.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 5000.toCLong() + 145.toCLong()

public val SYS_MLOCK: CLong = 5000.toCLong() + 146.toCLong()

public val SYS_MUNLOCK: CLong = 5000.toCLong() + 147.toCLong()

public val SYS_MLOCKALL: CLong = 5000.toCLong() + 148.toCLong()

public val SYS_MUNLOCKALL: CLong = 5000.toCLong() + 149.toCLong()

public val SYS_VHANGUP: CLong = 5000.toCLong() + 150.toCLong()

public val SYS_PIVOT_ROOT: CLong = 5000.toCLong() + 151.toCLong()

public val SYS_SYSCTL: CLong = 5000.toCLong() + 152.toCLong()

public val SYS_PRCTL: CLong = 5000.toCLong() + 153.toCLong()

public val SYS_ADJTIMEX: CLong = 5000.toCLong() + 154.toCLong()

public val SYS_SETRLIMIT: CLong = 5000.toCLong() + 155.toCLong()

public val SYS_CHROOT: CLong = 5000.toCLong() + 156.toCLong()

public val SYS_SYNC: CLong = 5000.toCLong() + 157.toCLong()

public val SYS_ACCT: CLong = 5000.toCLong() + 158.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 5000.toCLong() + 159.toCLong()

public val SYS_MOUNT: CLong = 5000.toCLong() + 160.toCLong()

public val SYS_UMOUNT2: CLong = 5000.toCLong() + 161.toCLong()

public val SYS_SWAPON: CLong = 5000.toCLong() + 162.toCLong()

public val SYS_SWAPOFF: CLong = 5000.toCLong() + 163.toCLong()

public val SYS_REBOOT: CLong = 5000.toCLong() + 164.toCLong()

public val SYS_SETHOSTNAME: CLong = 5000.toCLong() + 165.toCLong()

public val SYS_SETDOMAINNAME: CLong = 5000.toCLong() + 166.toCLong()

public val SYS_CREATE_MODULE: CLong = 5000.toCLong() + 167.toCLong()

public val SYS_INIT_MODULE: CLong = 5000.toCLong() + 168.toCLong()

public val SYS_DELETE_MODULE: CLong = 5000.toCLong() + 169.toCLong()

public val SYS_GET_KERNEL_SYMS: CLong = 5000.toCLong() + 170.toCLong()

public val SYS_QUERY_MODULE: CLong = 5000.toCLong() + 171.toCLong()

public val SYS_QUOTACTL: CLong = 5000.toCLong() + 172.toCLong()

public val SYS_NFSSERVCTL: CLong = 5000.toCLong() + 173.toCLong()

public val SYS_GETPMSG: CLong = 5000.toCLong() + 174.toCLong()

public val SYS_PUTPMSG: CLong = 5000.toCLong() + 175.toCLong()

public val SYS_AFS_SYSCALL: CLong = 5000.toCLong() + 176.toCLong()

public val SYS_GETTID: CLong = 5000.toCLong() + 178.toCLong()

public val SYS_READAHEAD: CLong = 5000.toCLong() + 179.toCLong()

public val SYS_SETXATTR: CLong = 5000.toCLong() + 180.toCLong()

public val SYS_LSETXATTR: CLong = 5000.toCLong() + 181.toCLong()

public val SYS_FSETXATTR: CLong = 5000.toCLong() + 182.toCLong()

public val SYS_GETXATTR: CLong = 5000.toCLong() + 183.toCLong()

public val SYS_LGETXATTR: CLong = 5000.toCLong() + 184.toCLong()

public val SYS_FGETXATTR: CLong = 5000.toCLong() + 185.toCLong()

public val SYS_LISTXATTR: CLong = 5000.toCLong() + 186.toCLong()

public val SYS_LLISTXATTR: CLong = 5000.toCLong() + 187.toCLong()

public val SYS_FLISTXATTR: CLong = 5000.toCLong() + 188.toCLong()

public val SYS_REMOVEXATTR: CLong = 5000.toCLong() + 189.toCLong()

public val SYS_LREMOVEXATTR: CLong = 5000.toCLong() + 190.toCLong()

public val SYS_FREMOVEXATTR: CLong = 5000.toCLong() + 191.toCLong()

public val SYS_TKILL: CLong = 5000.toCLong() + 192.toCLong()

public val SYS_FUTEX: CLong = 5000.toCLong() + 194.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 5000.toCLong() + 195.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 5000.toCLong() + 196.toCLong()

public val SYS_CACHEFLUSH: CLong = 5000.toCLong() + 197.toCLong()

public val SYS_CACHECTL: CLong = 5000.toCLong() + 198.toCLong()

public val SYS_SYSMIPS: CLong = 5000.toCLong() + 199.toCLong()

public val SYS_IO_SETUP: CLong = 5000.toCLong() + 200.toCLong()

public val SYS_IO_DESTROY: CLong = 5000.toCLong() + 201.toCLong()

public val SYS_IO_GETEVENTS: CLong = 5000.toCLong() + 202.toCLong()

public val SYS_IO_SUBMIT: CLong = 5000.toCLong() + 203.toCLong()

public val SYS_IO_CANCEL: CLong = 5000.toCLong() + 204.toCLong()

public val SYS_EXIT_GROUP: CLong = 5000.toCLong() + 205.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 5000.toCLong() + 206.toCLong()

public val SYS_EPOLL_CREATE: CLong = 5000.toCLong() + 207.toCLong()

public val SYS_EPOLL_CTL: CLong = 5000.toCLong() + 208.toCLong()

public val SYS_EPOLL_WAIT: CLong = 5000.toCLong() + 209.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 5000.toCLong() + 210.toCLong()

public val SYS_RT_SIGRETURN: CLong = 5000.toCLong() + 211.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 5000.toCLong() + 212.toCLong()

public val SYS_RESTART_SYSCALL: CLong = 5000.toCLong() + 213.toCLong()

public val SYS_SEMTIMEDOP: CLong = 5000.toCLong() + 214.toCLong()

public val SYS_FADVISE64: CLong = 5000.toCLong() + 215.toCLong()

public val SYS_TIMER_CREATE: CLong = 5000.toCLong() + 216.toCLong()

public val SYS_TIMER_SETTIME: CLong = 5000.toCLong() + 217.toCLong()

public val SYS_TIMER_GETTIME: CLong = 5000.toCLong() + 218.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 5000.toCLong() + 219.toCLong()

public val SYS_TIMER_DELETE: CLong = 5000.toCLong() + 220.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 5000.toCLong() + 221.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 5000.toCLong() + 222.toCLong()

public val SYS_CLOCK_GETRES: CLong = 5000.toCLong() + 223.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 5000.toCLong() + 224.toCLong()

public val SYS_TGKILL: CLong = 5000.toCLong() + 225.toCLong()

public val SYS_UTIMES: CLong = 5000.toCLong() + 226.toCLong()

public val SYS_MBIND: CLong = 5000.toCLong() + 227.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 5000.toCLong() + 228.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 5000.toCLong() + 229.toCLong()

public val SYS_MQ_OPEN: CLong = 5000.toCLong() + 230.toCLong()

public val SYS_MQ_UNLINK: CLong = 5000.toCLong() + 231.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 5000.toCLong() + 232.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 5000.toCLong() + 233.toCLong()

public val SYS_MQ_NOTIFY: CLong = 5000.toCLong() + 234.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 5000.toCLong() + 235.toCLong()

public val SYS_VSERVER: CLong = 5000.toCLong() + 236.toCLong()

public val SYS_WAITID: CLong = 5000.toCLong() + 237.toCLong()

// pub const SysSysSetaltroot: cLong = 5000 + 238;
public val SYS_ADD_KEY: CLong = 5000.toCLong() + 239.toCLong()

public val SYS_REQUEST_KEY: CLong = 5000.toCLong() + 240.toCLong()

public val SYS_KEYCTL: CLong = 5000.toCLong() + 241.toCLong()

public val SYS_SET_THREAD_AREA: CLong = 5000.toCLong() + 242.toCLong()

public val SYS_INOTIFY_INIT: CLong = 5000.toCLong() + 243.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 5000.toCLong() + 244.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 5000.toCLong() + 245.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 5000.toCLong() + 246.toCLong()

public val SYS_OPENAT: CLong = 5000.toCLong() + 247.toCLong()

public val SYS_MKDIRAT: CLong = 5000.toCLong() + 248.toCLong()

public val SYS_MKNODAT: CLong = 5000.toCLong() + 249.toCLong()

public val SYS_FCHOWNAT: CLong = 5000.toCLong() + 250.toCLong()

public val SYS_FUTIMESAT: CLong = 5000.toCLong() + 251.toCLong()

public val SYS_NEWFSTATAT: CLong = 5000.toCLong() + 252.toCLong()

public val SYS_UNLINKAT: CLong = 5000.toCLong() + 253.toCLong()

public val SYS_RENAMEAT: CLong = 5000.toCLong() + 254.toCLong()

public val SYS_LINKAT: CLong = 5000.toCLong() + 255.toCLong()

public val SYS_SYMLINKAT: CLong = 5000.toCLong() + 256.toCLong()

public val SYS_READLINKAT: CLong = 5000.toCLong() + 257.toCLong()

public val SYS_FCHMODAT: CLong = 5000.toCLong() + 258.toCLong()

public val SYS_FACCESSAT: CLong = 5000.toCLong() + 259.toCLong()

public val SYS_PSELECT6: CLong = 5000.toCLong() + 260.toCLong()

public val SYS_PPOLL: CLong = 5000.toCLong() + 261.toCLong()

public val SYS_UNSHARE: CLong = 5000.toCLong() + 262.toCLong()

public val SYS_SPLICE: CLong = 5000.toCLong() + 263.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 5000.toCLong() + 264.toCLong()

public val SYS_TEE: CLong = 5000.toCLong() + 265.toCLong()

public val SYS_VMSPLICE: CLong = 5000.toCLong() + 266.toCLong()

public val SYS_MOVE_PAGES: CLong = 5000.toCLong() + 267.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 5000.toCLong() + 268.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 5000.toCLong() + 269.toCLong()

public val SYS_KEXEC_LOAD: CLong = 5000.toCLong() + 270.toCLong()

public val SYS_GETCPU: CLong = 5000.toCLong() + 271.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 5000.toCLong() + 272.toCLong()

public val SYS_IOPRIO_SET: CLong = 5000.toCLong() + 273.toCLong()

public val SYS_IOPRIO_GET: CLong = 5000.toCLong() + 274.toCLong()

public val SYS_UTIMENSAT: CLong = 5000.toCLong() + 275.toCLong()

public val SYS_SIGNALFD: CLong = 5000.toCLong() + 276.toCLong()

public val SYS_TIMERFD: CLong = 5000.toCLong() + 277.toCLong()

public val SYS_EVENTFD: CLong = 5000.toCLong() + 278.toCLong()

public val SYS_FALLOCATE: CLong = 5000.toCLong() + 279.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 5000.toCLong() + 280.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 5000.toCLong() + 281.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 5000.toCLong() + 282.toCLong()

public val SYS_SIGNALFD4: CLong = 5000.toCLong() + 283.toCLong()

public val SYS_EVENTFD2: CLong = 5000.toCLong() + 284.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 5000.toCLong() + 285.toCLong()

public val SYS_DUP3: CLong = 5000.toCLong() + 286.toCLong()

public val SYS_PIPE2: CLong = 5000.toCLong() + 287.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 5000.toCLong() + 288.toCLong()

public val SYS_PREADV: CLong = 5000.toCLong() + 289.toCLong()

public val SYS_PWRITEV: CLong = 5000.toCLong() + 290.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 5000.toCLong() + 291.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 5000.toCLong() + 292.toCLong()

public val SYS_ACCEPT4: CLong = 5000.toCLong() + 293.toCLong()

public val SYS_RECVMMSG: CLong = 5000.toCLong() + 294.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 5000.toCLong() + 295.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 5000.toCLong() + 296.toCLong()

public val SYS_PRLIMIT64: CLong = 5000.toCLong() + 297.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 5000.toCLong() + 298.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 5000.toCLong() + 299.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 5000.toCLong() + 300.toCLong()

public val SYS_SYNCFS: CLong = 5000.toCLong() + 301.toCLong()

public val SYS_SENDMMSG: CLong = 5000.toCLong() + 302.toCLong()

public val SYS_SETNS: CLong = 5000.toCLong() + 303.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 5000.toCLong() + 304.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 5000.toCLong() + 305.toCLong()

public val SYS_KCMP: CLong = 5000.toCLong() + 306.toCLong()

public val SYS_FINIT_MODULE: CLong = 5000.toCLong() + 307.toCLong()

public val SYS_GETDENTS64: CLong = 5000.toCLong() + 308.toCLong()

public val SYS_SCHED_SETATTR: CLong = 5000.toCLong() + 309.toCLong()

public val SYS_SCHED_GETATTR: CLong = 5000.toCLong() + 310.toCLong()

public val SYS_RENAMEAT2: CLong = 5000.toCLong() + 311.toCLong()

public val SYS_SECCOMP: CLong = 5000.toCLong() + 312.toCLong()

public val SYS_GETRANDOM: CLong = 5000.toCLong() + 313.toCLong()

public val SYS_MEMFD_CREATE: CLong = 5000.toCLong() + 314.toCLong()

public val SYS_BPF: CLong = 5000.toCLong() + 315.toCLong()

public val SYS_EXECVEAT: CLong = 5000.toCLong() + 316.toCLong()

public val SYS_USERFAULTFD: CLong = 5000.toCLong() + 317.toCLong()

public val SYS_MEMBARRIER: CLong = 5000.toCLong() + 318.toCLong()

public val SYS_MLOCK2: CLong = 5000.toCLong() + 319.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 5000.toCLong() + 320.toCLong()

public val SYS_PREADV2: CLong = 5000.toCLong() + 321.toCLong()

public val SYS_PWRITEV2: CLong = 5000.toCLong() + 322.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 5000.toCLong() + 323.toCLong()

public val SYS_PKEY_ALLOC: CLong = 5000.toCLong() + 324.toCLong()

public val SYS_PKEY_FREE: CLong = 5000.toCLong() + 325.toCLong()

public val SYS_STATX: CLong = 5000.toCLong() + 326.toCLong()

public val SYS_PIDFD_SEND_SIGNAL: CLong = 5000.toCLong() + 424.toCLong()

public val SYS_IO_URING_SETUP: CLong = 5000.toCLong() + 425.toCLong()

public val SYS_IO_URING_ENTER: CLong = 5000.toCLong() + 426.toCLong()

public val SYS_IO_URING_REGISTER: CLong = 5000.toCLong() + 427.toCLong()

public val SYS_OPEN_TREE: CLong = 5000.toCLong() + 428.toCLong()

public val SYS_MOVE_MOUNT: CLong = 5000.toCLong() + 429.toCLong()

public val SYS_FSOPEN: CLong = 5000.toCLong() + 430.toCLong()

public val SYS_FSCONFIG: CLong = 5000.toCLong() + 431.toCLong()

public val SYS_FSMOUNT: CLong = 5000.toCLong() + 432.toCLong()

public val SYS_FSPICK: CLong = 5000.toCLong() + 433.toCLong()

public val SYS_PIDFD_OPEN: CLong = 5000.toCLong() + 434.toCLong()

public val SYS_CLONE3: CLong = 5000.toCLong() + 435.toCLong()

public val SYS_CLOSE_RANGE: CLong = 5000.toCLong() + 436.toCLong()

public val SYS_OPENAT2: CLong = 5000.toCLong() + 437.toCLong()

public val SYS_PIDFD_GETFD: CLong = 5000.toCLong() + 438.toCLong()

public val SYS_FACCESSAT2: CLong = 5000.toCLong() + 439.toCLong()

public val SYS_PROCESS_MADVISE: CLong = 5000.toCLong() + 440.toCLong()

public val SYS_EPOLL_PWAIT2: CLong = 5000.toCLong() + 441.toCLong()

public val SYS_MOUNT_SETATTR: CLong = 5000.toCLong() + 442.toCLong()

public val SYS_QUOTACTL_FD: CLong = 5000.toCLong() + 443.toCLong()

public val SYS_LANDLOCK_CREATE_RULESET: CLong = 5000.toCLong() + 444.toCLong()

public val SYS_LANDLOCK_ADD_RULE: CLong = 5000.toCLong() + 445.toCLong()

public val SYS_LANDLOCK_RESTRICT_SELF: CLong = 5000.toCLong() + 446.toCLong()

public val SYS_MEMFD_SECRET: CLong = 5000.toCLong() + 447.toCLong()

public val SYS_PROCESS_MRELEASE: CLong = 5000.toCLong() + 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 5000.toCLong() + 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 5000.toCLong() + 450.toCLong()

public val O_DIRECT: CInt = 0x8000.toCInt()

public val O_DIRECTORY: CInt = 0x10000.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val O_APPEND: CInt = 8.toCInt()

public val O_CREAT: CInt = 256.toCInt()

public val O_EXCL: CInt = 1024.toCInt()

public val O_NOCTTY: CInt = 2048.toCInt()

public val O_NONBLOCK: CInt = 128.toCInt()

public val O_SYNC: CInt = 0x4010.toCInt()

public val O_RSYNC: CInt = 0x4010.toCInt()

public val O_DSYNC: CInt = 0x10.toCInt()

public val O_ASYNC: CInt = 0x1000.toCInt()

public val O_LARGEFILE: CInt = 0x2000.toCInt()

public val EDEADLK: CInt = 45.toCInt()

public val ENAMETOOLONG: CInt = 78.toCInt()

public val ENOLCK: CInt = 46.toCInt()

public val ENOSYS: CInt = 89.toCInt()

public val ENOTEMPTY: CInt = 93.toCInt()

public val ELOOP: CInt = 90.toCInt()

public val ENOMSG: CInt = 35.toCInt()

public val EIDRM: CInt = 36.toCInt()

public val ECHRNG: CInt = 37.toCInt()

public val EL2NSYNC: CInt = 38.toCInt()

public val EL3HLT: CInt = 39.toCInt()

public val EL3RST: CInt = 40.toCInt()

public val ELNRNG: CInt = 41.toCInt()

public val EUNATCH: CInt = 42.toCInt()

public val ENOCSI: CInt = 43.toCInt()

public val EL2HLT: CInt = 44.toCInt()

public val EBADE: CInt = 50.toCInt()

public val EBADR: CInt = 51.toCInt()

public val EXFULL: CInt = 52.toCInt()

public val ENOANO: CInt = 53.toCInt()

public val EBADRQC: CInt = 54.toCInt()

public val EBADSLT: CInt = 55.toCInt()

public val EDEADLOCK: CInt = 56.toCInt()

public val EMULTIHOP: CInt = 74.toCInt()

public val EOVERFLOW: CInt = 79.toCInt()

public val ENOTUNIQ: CInt = 80.toCInt()

public val EBADFD: CInt = 81.toCInt()

public val EBADMSG: CInt = 77.toCInt()

public val EREMCHG: CInt = 82.toCInt()

public val ELIBACC: CInt = 83.toCInt()

public val ELIBBAD: CInt = 84.toCInt()

public val ELIBSCN: CInt = 85.toCInt()

public val ELIBMAX: CInt = 86.toCInt()

public val ELIBEXEC: CInt = 87.toCInt()

public val EILSEQ: CInt = 88.toCInt()

public val ERESTART: CInt = 91.toCInt()

public val ESTRPIPE: CInt = 92.toCInt()

public val EUSERS: CInt = 94.toCInt()

public val ENOTSOCK: CInt = 95.toCInt()

public val EDESTADDRREQ: CInt = 96.toCInt()

public val EMSGSIZE: CInt = 97.toCInt()

public val EPROTOTYPE: CInt = 98.toCInt()

public val ENOPROTOOPT: CInt = 99.toCInt()

public val EPROTONOSUPPORT: CInt = 120.toCInt()

public val ESOCKTNOSUPPORT: CInt = 121.toCInt()

public val EOPNOTSUPP: CInt = 122.toCInt()

public val ENOTSUP: CInt = EOPNOTSUPP

public val EPFNOSUPPORT: CInt = 123.toCInt()

public val EAFNOSUPPORT: CInt = 124.toCInt()

public val EADDRINUSE: CInt = 125.toCInt()

public val EADDRNOTAVAIL: CInt = 126.toCInt()

public val ENETDOWN: CInt = 127.toCInt()

public val ENETUNREACH: CInt = 128.toCInt()

public val ENETRESET: CInt = 129.toCInt()

public val ECONNABORTED: CInt = 130.toCInt()

public val ECONNRESET: CInt = 131.toCInt()

public val ENOBUFS: CInt = 132.toCInt()

public val EISCONN: CInt = 133.toCInt()

public val ENOTCONN: CInt = 134.toCInt()

public val ESHUTDOWN: CInt = 143.toCInt()

public val ETOOMANYREFS: CInt = 144.toCInt()

public val ETIMEDOUT: CInt = 145.toCInt()

public val ECONNREFUSED: CInt = 146.toCInt()

public val EHOSTDOWN: CInt = 147.toCInt()

public val EHOSTUNREACH: CInt = 148.toCInt()

public val EALREADY: CInt = 149.toCInt()

public val EINPROGRESS: CInt = 150.toCInt()

public val ESTALE: CInt = 151.toCInt()

public val EUCLEAN: CInt = 135.toCInt()

public val ENOTNAM: CInt = 137.toCInt()

public val ENAVAIL: CInt = 138.toCInt()

public val EISNAM: CInt = 139.toCInt()

public val EREMOTEIO: CInt = 140.toCInt()

public val EDQUOT: CInt = 1133.toCInt()

public val ENOMEDIUM: CInt = 159.toCInt()

public val EMEDIUMTYPE: CInt = 160.toCInt()

public val ECANCELED: CInt = 158.toCInt()

public val ENOKEY: CInt = 161.toCInt()

public val EKEYEXPIRED: CInt = 162.toCInt()

public val EKEYREVOKED: CInt = 163.toCInt()

public val EKEYREJECTED: CInt = 164.toCInt()

public val EOWNERDEAD: CInt = 165.toCInt()

public val ENOTRECOVERABLE: CInt = 166.toCInt()

public val ERFKILL: CInt = 167.toCInt()

public val MAP_ANON: CInt = 0x800.toCInt()

public val MAP_GROWSDOWN: CInt = 0x1000.toCInt()

public val MAP_DENYWRITE: CInt = 0x2000.toCInt()

public val MAP_EXECUTABLE: CInt = 0x4000.toCInt()

public val MAP_LOCKED: CInt = 0x8000.toCInt()

public val MAP_NORESERVE: CInt = 0x400.toCInt()

public val MAP_POPULATE: CInt = 0x10000.toCInt()

public val MAP_NONBLOCK: CInt = 0x20000.toCInt()

public val MAP_STACK: CInt = 0x40000.toCInt()

public val MAP_HUGETLB: CInt = 0x080000.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000008.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00010000.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGCHLD: CInt = 18.toCInt()

public val SIGBUS: CInt = 10.toCInt()

public val SIGTTIN: CInt = 26.toCInt()

public val SIGTTOU: CInt = 27.toCInt()

public val SIGXCPU: CInt = 30.toCInt()

public val SIGXFSZ: CInt = 31.toCInt()

public val SIGVTALRM: CInt = 28.toCInt()

public val SIGPROF: CInt = 29.toCInt()

public val SIGWINCH: CInt = 20.toCInt()

public val SIGUSR1: CInt = 16.toCInt()

public val SIGUSR2: CInt = 17.toCInt()

public val SIGCONT: CInt = 25.toCInt()

public val SIGSTOP: CInt = 23.toCInt()

public val SIGTSTP: CInt = 24.toCInt()

public val SIGURG: CInt = 21.toCInt()

public val SIGIO: CInt = 22.toCInt()

public val SIGSYS: CInt = 12.toCInt()

public val SIGPOLL: CInt = 22.toCInt()

public val SIGPWR: CInt = 19.toCInt()

public val SIG_SETMASK: CInt = 3.toCInt()

public val SIG_BLOCK: CInt = 0x1.toCInt()

public val SIG_UNBLOCK: CInt = 0x2.toCInt()

public val POLLWRNORM: CShort = 0x004.toCShort()

public val POLLWRBAND: CShort = 0x100.toCShort()

public val VEOF: Usize = 16u.toUsize()

public val VEOL: Usize = 17u.toUsize()

public val VEOL2: Usize = 6u.toUsize()

public val VMIN: Usize = 4u.toUsize()

public val IEXTEN: TcflagT = 0x00000100u.toCUint()

public val TOSTOP: TcflagT = 0x00008000u.toCUint()

public val FLUSHO: TcflagT = 0x00002000u.toCUint()

public val EXTPROC: TcflagT = 65536u.toCUint()

public val F_GETLK: CInt = 14.toCInt()

public val F_GETOWN: CInt = 23.toCInt()

public val F_SETOWN: CInt = 24.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MCL_ONFAULT: CInt = 0x0004.toCInt()

public val CBAUD: TcflagT = 4111u.toCUint()

public val TAB1: TcflagT = 0x00000800u.toCUint()

public val TAB2: TcflagT = 0x00001000u.toCUint()

public val TAB3: TcflagT = 0x00001800u.toCUint()

public val CR1: TcflagT = 0x00000200u.toCUint()

public val CR2: TcflagT = 0x00000400u.toCUint()

public val CR3: TcflagT = 0x00000600u.toCUint()

public val FF1: TcflagT = 0x00008000u.toCUint()

public val BS1: TcflagT = 0x00002000u.toCUint()

public val VT1: TcflagT = 0x00004000u.toCUint()

public val VWERASE: Usize = 14u.toUsize()

public val VREPRINT: Usize = 12u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VSTART: Usize = 8u.toUsize()

public val VSTOP: Usize = 9u.toUsize()

public val VDISCARD: Usize = 13u.toUsize()

public val VTIME: Usize = 5u.toUsize()

public val IXON: TcflagT = 0x00000400u.toCUint()

public val IXOFF: TcflagT = 0x00001000u.toCUint()

public val ONLCR: TcflagT = 0x4u.toCUint()

public val CSIZE: TcflagT = 0x00000030u.toCUint()

public val CS6: TcflagT = 0x00000010u.toCUint()

public val CS7: TcflagT = 0x00000020u.toCUint()

public val CS8: TcflagT = 0x00000030u.toCUint()

public val CSTOPB: TcflagT = 0x00000040u.toCUint()

public val CREAD: TcflagT = 0x00000080u.toCUint()

public val PARENB: TcflagT = 0x00000100u.toCUint()

public val PARODD: TcflagT = 0x00000200u.toCUint()

public val HUPCL: TcflagT = 0x00000400u.toCUint()

public val CLOCAL: TcflagT = 0x00000800u.toCUint()

public val ECHOKE: TcflagT = 0x00000800u.toCUint()

public val ECHOE: TcflagT = 0x00000010u.toCUint()

public val ECHOK: TcflagT = 0x00000020u.toCUint()

public val ECHONL: TcflagT = 0x00000040u.toCUint()

public val ECHOPRT: TcflagT = 0x00000400u.toCUint()

public val ECHOCTL: TcflagT = 0x00000200u.toCUint()

public val ISIG: TcflagT = 0x00000001u.toCUint()

public val ICANON: TcflagT = 0x00000002u.toCUint()

public val PENDIN: TcflagT = 0x00004000u.toCUint()

public val NOFLSH: TcflagT = 0x00000080u.toCUint()

public val CIBAUD: TcflagT = 269418496u.toCUint()

public val CBAUDEX: TcflagT = 4096u.toCUint()

public val VSWTC: Usize = 7u.toUsize()

public val OLCUC: TcflagT = 2u.toCUint()

public val NLDLY: TcflagT = 256u.toCUint()

public val CRDLY: TcflagT = 1536u.toCUint()

public val TABDLY: TcflagT = 6144u.toCUint()

public val BSDLY: TcflagT = 8192u.toCUint()

public val FFDLY: TcflagT = 32768u.toCUint()

public val VTDLY: TcflagT = 16384u.toCUint()

public val XTABS: TcflagT = 6144u.toCUint()

public val B57600: SpeedT = 4097u.toCUint()

public val B115200: SpeedT = 4098u.toCUint()

public val B230400: SpeedT = 4099u.toCUint()

public val B460800: SpeedT = 4100u.toCUint()

public val B500000: SpeedT = 4101u.toCUint()

public val B576000: SpeedT = 4102u.toCUint()

public val B921600: SpeedT = 4103u.toCUint()

public val B1000000: SpeedT = 4104u.toCUint()

public val B1152000: SpeedT = 4105u.toCUint()

public val B1500000: SpeedT = 4106u.toCUint()

public val B2000000: SpeedT = 4107u.toCUint()

public val B2500000: SpeedT = 4108u.toCUint()

public val B3000000: SpeedT = 4109u.toCUint()

public val B3500000: SpeedT = 4110u.toCUint()

public val B4000000: SpeedT = 4111u.toCUint()

public val EHWPOISON: CInt = 168.toCInt()
