@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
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
import io.github.kotlinmania.libc.unix.linuxlike.linux.Ino64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.U32
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.FsblkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.FsfilcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.FswordT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.ShmattT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.SigsetT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.TimeT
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
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask.clone(), saFlags, saRestorer)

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
    public var fSpare: LongArray,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fSpare.copyOf())

    override fun toString(): String = "statfs { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_spare: ${fSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fSpare", 40L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveArrayLayouts.longArray(5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveArrayLayouts.longArray(5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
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

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: MutableList<CInt>,
    public var align: ULongArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad.toMutableList(), align.copyOf())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, _pad: $pad, _align: ${align.asList()} }"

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
                            FieldSpec("align", 0L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).readNative(addr + 12L).toMutableList(),
                        (PrimitiveArrayLayouts.uLongArray(0)).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).writeNative(addr + 12L, value.pad)
                    (PrimitiveArrayLayouts.uLongArray(0)).writeNative(addr + 128L, value.align)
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

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: NlinkT,
    public var stMode: ModeT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var pad0: CInt,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: Long,
    public var stMtime: TimeT,
    public var stMtimeNsec: Long,
    public var stCtime: TimeT,
    public var stCtimeNsec: Long,
    public var unused: LongArray,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, pad0, stRdev, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, unused.copyOf())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, __pad0: $pad0, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __unused: ${unused.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("pad0", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("unused", 24L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveArrayLayouts.longArray(3)).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stGid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 36L, value.pad0)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stCtimeNsec)
                    (PrimitiveArrayLayouts.longArray(3)).writeNative(addr + 120L, value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Stat64(
    public var stDev: DevT,
    public var stIno: Ino64T,
    public var stNlink: NlinkT,
    public var stMode: ModeT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var pad0: CInt,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: Blkcnt64T,
    public var stAtime: TimeT,
    public var stAtimeNsec: Long,
    public var stMtime: TimeT,
    public var stMtimeNsec: Long,
    public var stCtime: TimeT,
    public var stCtimeNsec: Long,
    public var reserved: LongArray,
) {
    public open fun clone(): Stat64 = Stat64(stDev, stIno, stNlink, stMode, stUid, stGid, pad0, stRdev, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, reserved.copyOf())

    override fun toString(): String = "stat64 { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, __pad0: $pad0, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __reserved: ${reserved.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat64",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("pad0", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("reserved", 24L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveArrayLayouts.longArray(3)).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stGid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 36L, value.pad0)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stCtimeNsec)
                    (PrimitiveArrayLayouts.longArray(3)).writeNative(addr + 120L, value.reserved)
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
    public var fSpare: LongArray,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.copyOf())

    override fun toString(): String = "statfs64 { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: ${fSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fSpare", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveArrayLayouts.longArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveArrayLayouts.longArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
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
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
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
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var size: ULongArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(size.copyOf())

    override fun toString(): String = "pthread_attr_t { __size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("size", 56L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.uLongArray(7)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(7)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class LibcFpxreg(
    public var significand: UShortArray,
    public var exponent: UShort,
    public var private: UShortArray,
) {
    public open fun clone(): LibcFpxreg = LibcFpxreg(significand.copyOf(), exponent, private.copyOf())

    override fun toString(): String = "_libc_fpxreg { significand: ${significand.asList()}, exponent: $exponent, __private: ${private.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpxreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpxreg",
                    fields =
                        listOf(
                            FieldSpec("significand", 8L, 2L),
                            FieldSpec("exponent", 2L, 2L),
                            FieldSpec("private", 6L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpxreg(
                        (PrimitiveArrayLayouts.uShortArray(4)).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uShortArray(3)).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uShortArray(4)).writeNative(addr, value.significand)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.exponent)
                    (PrimitiveArrayLayouts.uShortArray(3)).writeNative(addr + 10L, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpxreg> = TYPE_LAYOUT
    }
}

public open class LibcXmmreg(
    public var element: UIntArray,
) {
    public open fun clone(): LibcXmmreg = LibcXmmreg(element.copyOf())

    override fun toString(): String = "_libc_xmmreg { element: ${element.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcXmmreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcXmmreg",
                    fields =
                        listOf(
                            FieldSpec("element", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcXmmreg(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.element)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcXmmreg> = TYPE_LAYOUT
    }
}

public open class LibcFpstate(
    public var cwd: UShort,
    public var swd: UShort,
    public var ftw: UShort,
    public var fop: UShort,
    public var rip: ULong,
    public var rdp: ULong,
    public var mxcsr: UInt,
    public var mxcrMask: UInt,
    public var st: List<LibcFpxreg>,
    public var xmm: List<LibcXmmreg>,
    public var private: ULongArray,
) {
    public open fun clone(): LibcFpstate = LibcFpstate(cwd, swd, ftw, fop, rip, rdp, mxcsr, mxcrMask, st, xmm, private.copyOf())

    override fun toString(): String = "_libc_fpstate { cwd: $cwd, swd: $swd, ftw: $ftw, fop: $fop, rip: $rip, rdp: $rdp, mxcsr: $mxcsr, mxcr_mask: $mxcrMask, _st: $st, _xmm: $xmm, __private: ${private.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpstate> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpstate",
                    fields =
                        listOf(
                            FieldSpec("cwd", 2L, 2L),
                            FieldSpec("swd", 2L, 2L),
                            FieldSpec("ftw", 2L, 2L),
                            FieldSpec("fop", 2L, 2L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("rdp", 8L, 8L),
                            FieldSpec("mxcsr", 4L, 4L),
                            FieldSpec("mxcrMask", 4L, 4L),
                            FieldSpec("st", 128L, 2L),
                            FieldSpec("xmm", 256L, 4L),
                            FieldSpec("private", 96L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpstate(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (fixedListTypeLayout(LibcFpxreg.typeLayout(), 8)).readNative(addr + 32L),
                        (fixedListTypeLayout(LibcXmmreg.typeLayout(), 16)).readNative(addr + 160L),
                        (PrimitiveArrayLayouts.uLongArray(12)).readNative(addr + 416L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.cwd)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.swd)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.ftw)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.fop)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rip)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.rdp)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mxcsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.mxcrMask)
                    (fixedListTypeLayout(LibcFpxreg.typeLayout(), 8)).writeNative(addr + 32L, value.st)
                    (fixedListTypeLayout(LibcXmmreg.typeLayout(), 16)).writeNative(addr + 160L, value.xmm)
                    (PrimitiveArrayLayouts.uLongArray(12)).writeNative(addr + 416L, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpstate> = TYPE_LAYOUT
    }
}

public open class UserRegsStruct(
    public var r15: CUlonglong,
    public var r14: CUlonglong,
    public var r13: CUlonglong,
    public var r12: CUlonglong,
    public var rbp: CUlonglong,
    public var rbx: CUlonglong,
    public var r11: CUlonglong,
    public var r10: CUlonglong,
    public var r9: CUlonglong,
    public var r8: CUlonglong,
    public var rax: CUlonglong,
    public var rcx: CUlonglong,
    public var rdx: CUlonglong,
    public var rsi: CUlonglong,
    public var rdi: CUlonglong,
    public var origRax: CUlonglong,
    public var rip: CUlonglong,
    public var cs: CUlonglong,
    public var eflags: CUlonglong,
    public var rsp: CUlonglong,
    public var ss: CUlonglong,
    public var fsBase: CUlonglong,
    public var gsBase: CUlonglong,
    public var ds: CUlonglong,
    public var es: CUlonglong,
    public var fs: CUlonglong,
    public var gs: CUlonglong,
) {
    public open fun clone(): UserRegsStruct = UserRegsStruct(r15, r14, r13, r12, rbp, rbx, r11, r10, r9, r8, rax, rcx, rdx, rsi, rdi, origRax, rip, cs, eflags, rsp, ss, fsBase, gsBase, ds, es, fs, gs)

    override fun toString(): String = "user_regs_struct { r15: $r15, r14: $r14, r13: $r13, r12: $r12, rbp: $rbp, rbx: $rbx, r11: $r11, r10: $r10, r9: $r9, r8: $r8, rax: $rax, rcx: $rcx, rdx: $rdx, rsi: $rsi, rdi: $rdi, orig_rax: $origRax, rip: $rip, cs: $cs, eflags: $eflags, rsp: $rsp, ss: $ss, fs_base: $fsBase, gs_base: $gsBase, ds: $ds, es: $es, fs: $fs, gs: $gs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserRegsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserRegsStruct",
                    fields =
                        listOf(
                            FieldSpec("r15", 8L, 8L),
                            FieldSpec("r14", 8L, 8L),
                            FieldSpec("r13", 8L, 8L),
                            FieldSpec("r12", 8L, 8L),
                            FieldSpec("rbp", 8L, 8L),
                            FieldSpec("rbx", 8L, 8L),
                            FieldSpec("r11", 8L, 8L),
                            FieldSpec("r10", 8L, 8L),
                            FieldSpec("r9", 8L, 8L),
                            FieldSpec("r8", 8L, 8L),
                            FieldSpec("rax", 8L, 8L),
                            FieldSpec("rcx", 8L, 8L),
                            FieldSpec("rdx", 8L, 8L),
                            FieldSpec("rsi", 8L, 8L),
                            FieldSpec("rdi", 8L, 8L),
                            FieldSpec("origRax", 8L, 8L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("cs", 8L, 8L),
                            FieldSpec("eflags", 8L, 8L),
                            FieldSpec("rsp", 8L, 8L),
                            FieldSpec("ss", 8L, 8L),
                            FieldSpec("fsBase", 8L, 8L),
                            FieldSpec("gsBase", 8L, 8L),
                            FieldSpec("ds", 8L, 8L),
                            FieldSpec("es", 8L, 8L),
                            FieldSpec("fs", 8L, 8L),
                            FieldSpec("gs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserRegsStruct(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 24L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 40L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 48L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 56L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 64L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 72L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 80L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 88L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 96L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 104L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 112L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 120L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 128L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 136L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 144L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 152L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 160L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 168L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 176L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 184L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 192L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 200L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 208L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.r15)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.r14)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 16L, value.r13)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 24L, value.r12)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.rbp)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 40L, value.rbx)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 48L, value.r11)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 56L, value.r10)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 64L, value.r9)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 72L, value.r8)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 80L, value.rax)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 88L, value.rcx)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 96L, value.rdx)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 104L, value.rsi)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 112L, value.rdi)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 120L, value.origRax)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 128L, value.rip)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 136L, value.cs)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 144L, value.eflags)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 152L, value.rsp)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 160L, value.ss)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 168L, value.fsBase)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 176L, value.gsBase)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 184L, value.ds)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 192L, value.es)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 200L, value.fs)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 208L, value.gs)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserRegsStruct> = TYPE_LAYOUT
    }
}

public open class User internal constructor(
    public var regs: UserRegsStruct,
    public var uFpvalid: CInt,
    public var i387: UserFpregsStruct,
    public var uTsize: CUlonglong,
    public var uDsize: CUlonglong,
    public var uSsize: CUlonglong,
    public var startCode: CUlonglong,
    public var startStack: CUlonglong,
    public var signal: CLonglong,
    public var reserved: CInt,
    uAr0CtorArg: MutPtr,
    uFpstateCtorArg: MutPtr,
    public var magic: CUlonglong,
    public var uComm: MutableList<CChar>,
    public var uDebugreg: MutableList<CUlonglong>,
) {
    public var uAr0: MutPtr = uAr0CtorArg
        internal set

    public var uFpstate: MutPtr = uFpstateCtorArg
        internal set

    public open fun clone(): User = User(regs.clone(), uFpvalid, i387.clone(), uTsize, uDsize, uSsize, startCode, startStack, signal, reserved, uAr0, uFpstate, magic, uComm.toMutableList(), uDebugreg.toMutableList())

    override fun toString(): String = "user { regs: $regs, u_fpvalid: $uFpvalid, i387: $i387, u_tsize: $uTsize, u_dsize: $uDsize, u_ssize: $uSsize, start_code: $startCode, start_stack: $startStack, signal: $signal, __reserved: $reserved, u_ar0: $uAr0, u_fpstate: $uFpstate, magic: $magic, u_comm: $uComm, u_debugreg: $uDebugreg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<User> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "User",
                    fields =
                        listOf(
                            FieldSpec("regs", 216L, 8L),
                            FieldSpec("uFpvalid", 4L, 4L),
                            FieldSpec("i387", 512L, 8L),
                            FieldSpec("uTsize", 8L, 8L),
                            FieldSpec("uDsize", 8L, 8L),
                            FieldSpec("uSsize", 8L, 8L),
                            FieldSpec("startCode", 8L, 8L),
                            FieldSpec("startStack", 8L, 8L),
                            FieldSpec("signal", 8L, 8L),
                            FieldSpec("reserved", 4L, 4L),
                            FieldSpec("uAr0", 8L, 8L),
                            FieldSpec("uFpstate", 8L, 8L),
                            FieldSpec("magic", 8L, 8L),
                            FieldSpec("uComm", 32L, 1L),
                            FieldSpec("uDebugreg", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    User(
                        (UserRegsStruct.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 216L),
                        (UserFpregsStruct.typeLayout()).readNative(addr + 224L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 736L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 744L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 752L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 760L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 768L),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 776L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 784L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 792L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 800L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 808L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + 816L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 8)).readNative(addr + 848L).toMutableList(),
                    )
                },
                { addr, value ->
                    (UserRegsStruct.typeLayout()).writeNative(addr, value.regs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 216L, value.uFpvalid)
                    (UserFpregsStruct.typeLayout()).writeNative(addr + 224L, value.i387)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 736L, value.uTsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 744L, value.uDsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 752L, value.uSsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 760L, value.startCode)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 768L, value.startStack)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 776L, value.signal)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 784L, value.reserved)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 792L, value.uAr0)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 800L, value.uFpstate)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 808L, value.magic)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + 816L, value.uComm)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 8)).writeNative(addr + 848L, value.uDebugreg)
                },
            )

        public fun typeLayout(): StructTypeLayout<User> = TYPE_LAYOUT

        public operator fun invoke(
            regs: UserRegsStruct,
            uFpvalid: CInt,
            i387: UserFpregsStruct,
            uTsize: CUlonglong,
            uDsize: CUlonglong,
            uSsize: CUlonglong,
            startCode: CUlonglong,
            startStack: CUlonglong,
            signal: CLonglong,
            reserved: CInt,
            uAr0: MutPtr,
            uFpstate: MutPtr,
            magic: CUlonglong,
            uComm: MutableList<CChar>,
            uDebugreg: MutableList<CUlonglong>,
        ): User =
            User(
                regs = regs,
                uFpvalid = uFpvalid,
                i387 = i387,
                uTsize = uTsize,
                uDsize = uDsize,
                uSsize = uSsize,
                startCode = startCode,
                startStack = startStack,
                signal = signal,
                reserved = reserved,
                uAr0CtorArg = uAr0,
                uFpstateCtorArg = uFpstate,
                magic = magic,
                uComm = uComm,
                uDebugreg = uDebugreg,
            )
    }
}

public open class McontextT internal constructor(
    public var gregs: LongArray,
    fpregsCtorArg: MutPtr,
    public var private: ULongArray,
) {
    public var fpregs: MutPtr = fpregsCtorArg
        internal set

    public open fun clone(): McontextT = McontextT(gregs.copyOf(), fpregs, private.copyOf())

    override fun toString(): String = "mcontext_t { gregs: ${gregs.asList()}, fpregs: $fpregs, __private: ${private.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", 184L, 8L),
                            FieldSpec("fpregs", 8L, 8L),
                            FieldSpec("private", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveArrayLayouts.longArray(23)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 184L),
                        (PrimitiveArrayLayouts.uLongArray(8)).readNative(addr + 192L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(23)).writeNative(addr, value.gregs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 184L, value.fpregs)
                    (PrimitiveArrayLayouts.uLongArray(8)).writeNative(addr + 192L, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT

        public operator fun invoke(
            gregs: LongArray,
            fpregs: MutPtr,
            private: ULongArray,
        ): McontextT =
            McontextT(
                gregs = gregs,
                fpregsCtorArg = fpregs,
                private = private,
            )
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
    public var unused1: ULong,
    public var unused2: ULong,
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
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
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
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.unused1)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: ShmattT,
    public var unused4: ULong,
    public var unused5: ULong,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmAtime, shmDtime, shmCtime, shmCpid, shmLpid, shmNattch, unused4, unused5)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime, shm_cpid: $shmCpid, shm_lpid: $shmLpid, shm_nattch: $shmNattch, __unused4: $unused4, __unused5: $unused5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 48L, 8L),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("unused4", 8L, 8L),
                            FieldSpec("unused5", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class PtraceRseqConfiguration(
    public var rseqAbiPointer: U64,
    public var rseqAbiSize: U32,
    public var signature: U32,
    public var flags: U32,
    public var pad: U32,
) {
    public open fun clone(): PtraceRseqConfiguration = PtraceRseqConfiguration(rseqAbiPointer, rseqAbiSize, signature, flags, pad)

    override fun toString(): String = "ptrace_rseq_configuration { rseq_abi_pointer: $rseqAbiPointer, rseq_abi_size: $rseqAbiSize, signature: $signature, flags: $flags, pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceRseqConfiguration> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceRseqConfiguration",
                    fields =
                        listOf(
                            FieldSpec("rseqAbiPointer", 8L, 8L),
                            FieldSpec("rseqAbiSize", 4L, 4L),
                            FieldSpec("signature", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("pad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceRseqConfiguration(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.rseqAbiPointer)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.rseqAbiSize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.signature)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.flags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceRseqConfiguration> = TYPE_LAYOUT
    }
}

public open class CloneArgs(
    public var flags: CUlonglong,
    public var pidfd: CUlonglong,
    public var childTid: CUlonglong,
    public var parentTid: CUlonglong,
    public var exitSignal: CUlonglong,
    public var stack: CUlonglong,
    public var stackSize: CUlonglong,
    public var tls: CUlonglong,
    public var setTid: CUlonglong,
    public var setTidSize: CUlonglong,
    public var cgroup: CUlonglong,
) {
    public open fun clone(): CloneArgs = CloneArgs(flags, pidfd, childTid, parentTid, exitSignal, stack, stackSize, tls, setTid, setTidSize, cgroup)

    override fun toString(): String = "clone_args { flags: $flags, pidfd: $pidfd, child_tid: $childTid, parent_tid: $parentTid, exit_signal: $exitSignal, stack: $stack, stack_size: $stackSize, tls: $tls, set_tid: $setTid, set_tid_size: $setTidSize, cgroup: $cgroup }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CloneArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CloneArgs",
                    fields =
                        listOf(
                            FieldSpec("flags", 8L, 8L),
                            FieldSpec("pidfd", 8L, 8L),
                            FieldSpec("childTid", 8L, 8L),
                            FieldSpec("parentTid", 8L, 8L),
                            FieldSpec("exitSignal", 8L, 8L),
                            FieldSpec("stack", 8L, 8L),
                            FieldSpec("stackSize", 8L, 8L),
                            FieldSpec("tls", 8L, 8L),
                            FieldSpec("setTid", 8L, 8L),
                            FieldSpec("setTidSize", 8L, 8L),
                            FieldSpec("cgroup", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    CloneArgs(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 24L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 40L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 48L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 56L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 64L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 72L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 80L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.flags)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.pidfd)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 16L, value.childTid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 24L, value.parentTid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.exitSignal)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 40L, value.stack)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 48L, value.stackSize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 56L, value.tls)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 64L, value.setTid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 72L, value.setTidSize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 80L, value.cgroup)
                },
            )

        public fun typeLayout(): StructTypeLayout<CloneArgs> = TYPE_LAYOUT
    }
}

public open class UserFpregsStruct(
    public var cwd: CUshort,
    public var swd: CUshort,
    public var ftw: CUshort,
    public var fop: CUshort,
    public var rip: CUlonglong,
    public var rdp: CUlonglong,
    public var mxcsr: CUint,
    public var mxcrMask: CUint,
    public var stSpace: MutableList<CUint>,
    public var xmmSpace: MutableList<CUint>,
    public var padding: MutableList<CUint>,
) {
    public open fun clone(): UserFpregsStruct = UserFpregsStruct(cwd, swd, ftw, fop, rip, rdp, mxcsr, mxcrMask, stSpace.toMutableList(), xmmSpace.toMutableList(), padding.toMutableList())

    override fun toString(): String = "user_fpregs_struct { cwd: $cwd, swd: $swd, ftw: $ftw, fop: $fop, rip: $rip, rdp: $rdp, mxcsr: $mxcsr, mxcr_mask: $mxcrMask, st_space: $stSpace, xmm_space: $xmmSpace, padding: $padding }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserFpregsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserFpregsStruct",
                    fields =
                        listOf(
                            FieldSpec("cwd", 2L, 2L),
                            FieldSpec("swd", 2L, 2L),
                            FieldSpec("ftw", 2L, 2L),
                            FieldSpec("fop", 2L, 2L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("rdp", 8L, 8L),
                            FieldSpec("mxcsr", 4L, 4L),
                            FieldSpec("mxcrMask", 4L, 4L),
                            FieldSpec("stSpace", 128L, 4L),
                            FieldSpec("xmmSpace", 256L, 4L),
                            FieldSpec("padding", 96L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserFpregsStruct(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 28L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 32)).readNative(addr + 32L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 64)).readNative(addr + 160L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 24)).readNative(addr + 416L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.cwd)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.swd)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.ftw)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.fop)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.rip)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 16L, value.rdp)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 24L, value.mxcsr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 28L, value.mxcrMask)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 32)).writeNative(addr + 32L, value.stSpace)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 64)).writeNative(addr + 160L, value.xmmSpace)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 24)).writeNative(addr + 416L, value.padding)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserFpregsStruct> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmask: SigsetT,
    public var private: UByteArray,
    public var ssp: MutableList<CUlonglong>,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack.clone(), ucMcontext.clone(), ucSigmask.clone(), private.copyOf(), ssp.toMutableList())

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_stack: $ucStack, uc_mcontext: $ucMcontext, uc_sigmask: $ucSigmask, __private: ${private.asList()}, __ssp: $ssp }"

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
                            FieldSpec("ucMcontext", 256L, 8L),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("private", 512L, 1L),
                            FieldSpec("ssp", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink")),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (PrimitiveArrayLayouts.uByteArray(512)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssp")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags"), value.ucFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink"), value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (PrimitiveArrayLayouts.uByteArray(512)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private"), value.private)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssp"), value.ssp)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmask: SigsetT,
            private: UByteArray,
            ssp: MutableList<CUlonglong>,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
                ucSigmask = ucSigmask,
                private = private,
                ssp = ssp,
            )
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4),
) {
    public var priv: DoubleArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4)) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 16L)), AlignedTypeLayout(fieldLayout, 16L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4)): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4)): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(4), 16L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
