// port-lint: source unix/aix/powerpc64.rs
package io.github.kotlinmania.libc.unix.aix.powerpc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.aix.BlkcntT
import io.github.kotlinmania.libc.unix.aix.BlksizeT
import io.github.kotlinmania.libc.unix.aix.CaddrT
import io.github.kotlinmania.libc.unix.aix.DevT
import io.github.kotlinmania.libc.unix.aix.FsblkcntT
import io.github.kotlinmania.libc.unix.aix.FsfilcntT
import io.github.kotlinmania.libc.unix.aix.Fsid64T
import io.github.kotlinmania.libc.unix.aix.InoT
import io.github.kotlinmania.libc.unix.aix.IpcPerm
import io.github.kotlinmania.libc.unix.aix.ModeT
import io.github.kotlinmania.libc.unix.aix.NlinkT
import io.github.kotlinmania.libc.unix.aix.OffT
import io.github.kotlinmania.libc.unix.aix.Sigevent
import io.github.kotlinmania.libc.unix.aix.StTimespec
import io.github.kotlinmania.libc.unix.aix.StackT
import io.github.kotlinmania.libc.unix.aix.TimeT
import io.github.kotlinmania.libc.unix.aix.UioRw
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke(value: Sigval)
}

public fun interface FnCallback1 {
    public operator fun invoke(file: MutPtr, rw: UioRw, io: MutPtr, ext: CLong, secattr: MutPtr): CInt
}

// Define lockDataInstrumented as an empty enum
public open class LockDataInstrumented(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public open class SigsetT(
    public var ssSet: MutableList<CUlong>,
) {
    public open fun clone(): SigsetT = SigsetT(ssSet.toMutableList())

    override fun toString(): String = "sigset_t { ss_set: $ssSet }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("ssSet", ((4).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSet")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSet"), value.ssSet)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var fdsBits: MutableList<CLong>,
) {
    public open fun clone(): FdSet = FdSet(fdsBits.toMutableList())

    override fun toString(): String = "fd_set { fds_bits: $fdsBits }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("fdsBits", ((1024).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 1024)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdsBits")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 1024)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdsBits"), value.fdsBits)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lSysid: CUint,
    public var lPid: PidT,
    public var lVfs: CInt,
    public var lStart: OffT,
    public var lLen: OffT,
) {
    public open fun clone(): Flock = Flock(lType, lWhence, lSysid, lPid, lVfs, lStart, lLen)

    override fun toString(): String = "flock { l_type: $lType, l_whence: $lWhence, l_sysid: $lSysid, l_pid: $lPid, l_vfs: $lVfs, l_start: $lStart, l_len: $lLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lSysid", 4L, 4L),
                            FieldSpec("lPid", 4L, 4L),
                            FieldSpec("lVfs", 4L, 4L),
                            FieldSpec("lStart", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("lLen", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lStart")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.lSysid)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.lPid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.lVfs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lStart"), value.lStart)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lLen"), value.lLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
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
    public var fBasetype: MutableList<CChar>,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fFstr: MutableList<CChar>,
    public var fFiller: MutableList<CUlong>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fBasetype.toMutableList(), fFlag, fNamemax, fFstr.toMutableList(), fFiller.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_basetype: $fBasetype, f_flag: $fFlag, f_namemax: $fNamemax, f_fstr: $fFstr, f_filler: $fFiller }"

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
                            FieldSpec("fBasetype", 16L, 1L),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFstr", 32L, 1L),
                            FieldSpec("fFiller", ((16).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBasetype")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstr")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiller")).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBasetype"), value.fBasetype)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstr"), value.fFstr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiller"), value.fFiller)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var rwWord: MutableList<CLong>,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(rwWord.toMutableList())

    override fun toString(): String = "pthread_rwlock_t { __rw_word: $rwWord }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("rwWord", ((10).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 10)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwWord")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 10)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rwWord"), value.rwWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var cvWord: MutableList<CLong>,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(cvWord.toMutableList())

    override fun toString(): String = "pthread_cond_t { __cv_word: $cvWord }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("cvWord", ((6).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cvWord")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cvWord"), value.cvWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    public var mtWord: MutableList<CLong>,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(mtWord.toMutableList())

    override fun toString(): String = "pthread_mutex_t { __mt_word: $mtWord }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("mtWord", ((8).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mtWord")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mtWord"), value.mtWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadOnceT(
    public var onWord: MutableList<CLong>,
) {
    public open fun clone(): PthreadOnceT = PthreadOnceT(onWord.toMutableList())

    override fun toString(): String = "pthread_once_t { __on_word: $onWord }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadOnceT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadOnceT",
                    fields =
                        listOf(
                            FieldSpec("onWord", ((9).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadOnceT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 9)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("onWord")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 9)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("onWord"), value.onWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadOnceT> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stFlag: CUshort,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSsize: CInt,
    public var stAtim: StTimespec,
    public var stMtim: StTimespec,
    public var stCtim: StTimespec,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stVfstype: CInt,
    public var stVfs: CUint,
    public var stType: CUint,
    public var stGen: CUint,
    public var stReserved: MutableList<CUint>,
    public var stPadtoLl: CUint,
    public var stSize: OffT,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stFlag, stUid, stGid, stRdev, stSsize, stAtim, stMtim, stCtim, stBlksize, stBlocks, stVfstype, stVfs, stType, stGen, stReserved.toMutableList(), stPadtoLl, stSize)

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_flag: $stFlag, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_ssize: $stSsize, st_atim: $stAtim, st_mtim: $stMtim, st_ctim: $stCtim, st_blksize: $stBlksize, st_blocks: $stBlocks, st_vfstype: $stVfstype, st_vfs: $stVfs, st_type: $stType, st_gen: $stGen, st_reserved: $stReserved, st_padto_ll: $stPadtoLl, st_size: $stSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stIno", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stFlag", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stSsize", 4L, 4L),
                            FieldSpec("stAtim", StTimespec.typeLayout().sizeBytes, StTimespec.typeLayout().alignBytes),
                            FieldSpec("stMtim", StTimespec.typeLayout().sizeBytes, StTimespec.typeLayout().alignBytes),
                            FieldSpec("stCtim", StTimespec.typeLayout().sizeBytes, StTimespec.typeLayout().alignBytes),
                            FieldSpec("stBlksize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlocks", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stVfstype", 4L, 4L),
                            FieldSpec("stVfs", 4L, 4L),
                            FieldSpec("stType", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stReserved", 36L, 4L),
                            FieldSpec("stPadtoLl", 4L, 4L),
                            FieldSpec("stSize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlag")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSsize")),
                        (StTimespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim")),
                        (StTimespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim")),
                        (StTimespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfstype")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfs")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stType")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 9)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stReserved")).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stPadtoLl")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev"), value.stDev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno"), value.stIno)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode"), value.stMode)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink"), value.stNlink)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlag"), value.stFlag)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid"), value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid"), value.stGid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev"), value.stRdev)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSsize"), value.stSsize)
                    (StTimespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim"), value.stAtim)
                    (StTimespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim"), value.stMtim)
                    (StTimespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim"), value.stCtim)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfstype"), value.stVfstype)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfs"), value.stVfs)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stType"), value.stType)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen"), value.stGen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 9)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stReserved"), value.stReserved)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stPadtoLl"), value.stPadtoLl)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fVersion: CInt,
    public var fType: CInt,
    public var fBsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsblkcntT,
    public var fFfree: FsblkcntT,
    public var fFsid: Fsid64T,
    public var fVfstype: CInt,
    public var fFsize: CUlong,
    public var fVfsnumber: CInt,
    public var fVfsoff: CInt,
    public var fVfslen: CInt,
    public var fVfsvers: CInt,
    public var fFname: MutableList<CChar>,
    public var fFpack: MutableList<CChar>,
    public var fNameMax: CInt,
) {
    public open fun clone(): Statfs = Statfs(fVersion, fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fVfstype, fFsize, fVfsnumber, fVfsoff, fVfslen, fVfsvers, fFname.toMutableList(), fFpack.toMutableList(), fNameMax)

    override fun toString(): String = "statfs { f_version: $fVersion, f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_vfstype: $fVfstype, f_fsize: $fFsize, f_vfsnumber: $fVfsnumber, f_vfsoff: $fVfsoff, f_vfslen: $fVfslen, f_vfsvers: $fVfsvers, f_fname: $fFname, f_fpack: $fFpack, f_name_max: $fNameMax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fVersion", 4L, 4L),
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", Fsid64T.typeLayout().sizeBytes, Fsid64T.typeLayout().alignBytes),
                            FieldSpec("fVfstype", 4L, 4L),
                            FieldSpec("fFsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fVfsnumber", 4L, 4L),
                            FieldSpec("fVfsoff", 4L, 4L),
                            FieldSpec("fVfslen", 4L, 4L),
                            FieldSpec("fVfsvers", 4L, 4L),
                            FieldSpec("fFname", 32L, 1L),
                            FieldSpec("fFpack", 32L, 1L),
                            FieldSpec("fNameMax", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (Fsid64T.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfstype")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsize")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsnumber")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsoff")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfslen")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsvers")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFname")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFpack")).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNameMax")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.fVersion)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.fType)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (Fsid64T.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfstype"), value.fVfstype)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsize"), value.fFsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsnumber"), value.fVfsnumber)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsoff"), value.fVfsoff)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfslen"), value.fVfslen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsvers"), value.fVfsvers)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFname"), value.fFname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFpack"), value.fFpack)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNameMax"), value.fNameMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Aiocb internal constructor(
    public var aioLioOpcode: CInt,
    public var aioFildes: CInt,
    public var aioWord1: CInt,
    public var aioOffset: OffT,
    aioBufCtorArg: MutPtr,
    public var aioReturn: SsizeT,
    public var aioErrno: CInt,
    public var aioNbytes: SizeT,
    public var aioReqprio: CInt,
    public var aioSigevent: Sigevent,
    public var aioWord2: CInt,
    public var aioFp: CInt,
    aioHandleCtorArg: MutPtr,
    public var aioReserved: MutableList<CUint>,
    public var aioSigevTid: CLong,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var aioHandle: MutPtr = aioHandleCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioLioOpcode, aioFildes, aioWord1, aioOffset, aioBuf, aioReturn, aioErrno, aioNbytes, aioReqprio, aioSigevent.clone(), aioWord2, aioFp, aioHandle, aioReserved.toMutableList(), aioSigevTid)

    override fun toString(): String = "aiocb { aio_lio_opcode: $aioLioOpcode, aio_fildes: $aioFildes, aio_word1: $aioWord1, aio_offset: $aioOffset, aio_buf: $aioBuf, aio_return: $aioReturn, aio_errno: $aioErrno, aio_nbytes: $aioNbytes, aio_reqprio: $aioReqprio, aio_sigevent: $aioSigevent, aio_word2: $aioWord2, aio_fp: $aioFp, aio_handle: $aioHandle, aio_reserved: $aioReserved, aio_sigev_tid: $aioSigevTid }"

    public companion object {
        public operator fun invoke(
            aioLioOpcode: CInt,
            aioFildes: CInt,
            aioWord1: CInt,
            aioOffset: OffT,
            aioBuf: MutPtr,
            aioReturn: SsizeT,
            aioErrno: CInt,
            aioNbytes: SizeT,
            aioReqprio: CInt,
            aioSigevent: Sigevent,
            aioWord2: CInt,
            aioFp: CInt,
            aioHandle: MutPtr,
            aioReserved: MutableList<CUint>,
            aioSigevTid: CLong,
        ): Aiocb =
            Aiocb(
                aioLioOpcode = aioLioOpcode,
                aioFildes = aioFildes,
                aioWord1 = aioWord1,
                aioOffset = aioOffset,
                aioBufCtorArg = aioBuf,
                aioReturn = aioReturn,
                aioErrno = aioErrno,
                aioNbytes = aioNbytes,
                aioReqprio = aioReqprio,
                aioSigevent = aioSigevent,
                aioWord2 = aioWord2,
                aioFp = aioFp,
                aioHandleCtorArg = aioHandle,
                aioReserved = aioReserved,
                aioSigevTid = aioSigevTid,
            )
    }
}

public open class VmxregT(
    public var v: MutableList<CUint>,
) {
    public open fun clone(): VmxregT = VmxregT(v.toMutableList())

    override fun toString(): String = "__vmxreg_t { __v: $v }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VmxregT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VmxregT",
                    fields =
                        listOf(
                            FieldSpec("v", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VmxregT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).writeNative(addr, value.v)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmxregT> = TYPE_LAYOUT
    }
}

public open class VmxContextT(
    public var vr: List<VmxregT>,
    public var pad1: MutableList<CUint>,
    public var vscr: CUint,
    public var vrsave: CUint,
    public var pad2: MutableList<CUint>,
) {
    public open fun clone(): VmxContextT = VmxContextT(vr, pad1.toMutableList(), vscr, vrsave, pad2.toMutableList())

    override fun toString(): String = "__vmx_context_t { __vr: $vr, __pad1: $pad1, __vscr: $vscr, __vrsave: $vrsave, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VmxContextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VmxContextT",
                    fields =
                        listOf(
                            FieldSpec("vr", 512L, 4L),
                            FieldSpec("pad1", 12L, 4L),
                            FieldSpec("vscr", 4L, 4L),
                            FieldSpec("vrsave", 4L, 4L),
                            FieldSpec("pad2", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VmxContextT(
                        (fixedListTypeLayout(VmxregT.typeLayout(), 32)).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).readNative(addr + 512L).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 524L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 528L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).readNative(addr + 532L).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(VmxregT.typeLayout(), 32)).writeNative(addr, value.vr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).writeNative(addr + 512L, value.pad1)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 524L, value.vscr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 528L, value.vrsave)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).writeNative(addr + 532L, value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmxContextT> = TYPE_LAYOUT
    }
}

public open class VsxContextT(
    public var vsrDw1: MutableList<CUlonglong>,
) {
    public open fun clone(): VsxContextT = VsxContextT(vsrDw1.toMutableList())

    override fun toString(): String = "__vsx_context_t { __vsr_dw1: $vsrDw1 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VsxContextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VsxContextT",
                    fields =
                        listOf(
                            FieldSpec("vsrDw1", 256L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VsxContextT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 32)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 32)).writeNative(addr, value.vsrDw1)
                },
            )

        public fun typeLayout(): StructTypeLayout<VsxContextT> = TYPE_LAYOUT
    }
}

public open class TmContextT(
    public var vmx: VmxContextT,
    public var vsx: VsxContextT,
    public var gpr: MutableList<CUlonglong>,
    public var lr: CUlonglong,
    public var ctr: CUlonglong,
    public var cr: CUint,
    public var xer: CUint,
    public var amr: CUlonglong,
    public var texasr: CUlonglong,
    public var tfiar: CUlonglong,
    public var tfhar: CUlonglong,
    public var ppr: CUlonglong,
    public var dscr: CUlonglong,
    public var tar: CUlonglong,
    public var fpscr: CUint,
    public var fpscrx: CUint,
    public var fpr: List<FpregT>,
    public var tmcontext: CChar,
    public var tmstate: CChar,
    public var prevowner: CChar,
    public var pad: MutableList<CChar>,
) {
    public open fun clone(): TmContextT = TmContextT(vmx, vsx, gpr.toMutableList(), lr, ctr, cr, xer, amr, texasr, tfiar, tfhar, ppr, dscr, tar, fpscr, fpscrx, fpr, tmcontext, tmstate, prevowner, pad.toMutableList())

    override fun toString(): String = "__tm_context_t { vmx: $vmx, vsx: $vsx, gpr: $gpr, lr: $lr, ctr: $ctr, cr: $cr, xer: $xer, amr: $amr, texasr: $texasr, tfiar: $tfiar, tfhar: $tfhar, ppr: $ppr, dscr: $dscr, tar: $tar, fpscr: $fpscr, fpscrx: $fpscrx, fpr: $fpr, tmcontext: $tmcontext, tmstate: $tmstate, prevowner: $prevowner, pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TmContextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TmContextT",
                    fields =
                        listOf(
                            FieldSpec("vmx", 544L, 4L),
                            FieldSpec("vsx", 256L, 8L),
                            FieldSpec("gpr", 256L, 8L),
                            FieldSpec("lr", 8L, 8L),
                            FieldSpec("ctr", 8L, 8L),
                            FieldSpec("cr", 4L, 4L),
                            FieldSpec("xer", 4L, 4L),
                            FieldSpec("amr", 8L, 8L),
                            FieldSpec("texasr", 8L, 8L),
                            FieldSpec("tfiar", 8L, 8L),
                            FieldSpec("tfhar", 8L, 8L),
                            FieldSpec("ppr", 8L, 8L),
                            FieldSpec("dscr", 8L, 8L),
                            FieldSpec("tar", 8L, 8L),
                            FieldSpec("fpscr", 4L, 4L),
                            FieldSpec("fpscrx", 4L, 4L),
                            FieldSpec("fpr", 256L, 8L),
                            FieldSpec("tmcontext", 1L, 1L),
                            FieldSpec("tmstate", 1L, 1L),
                            FieldSpec("prevowner", 1L, 1L),
                            FieldSpec("pad", 5L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TmContextT(
                        (VmxContextT.typeLayout()).readNative(addr),
                        (VsxContextT.typeLayout()).readNative(addr + 544L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 32)).readNative(addr + 800L).toMutableList(),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1056L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1064L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 1072L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 1076L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1080L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1088L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1096L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1104L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1112L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1120L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 1128L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 1136L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 1140L),
                        (fixedListTypeLayout(FpregT.typeLayout(), 32)).readNative(addr + 1144L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 1400L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 1401L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 1402L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 5)).readNative(addr + 1403L).toMutableList(),
                    )
                },
                { addr, value ->
                    (VmxContextT.typeLayout()).writeNative(addr, value.vmx)
                    (VsxContextT.typeLayout()).writeNative(addr + 544L, value.vsx)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 32)).writeNative(addr + 800L, value.gpr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1056L, value.lr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1064L, value.ctr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 1072L, value.cr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 1076L, value.xer)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1080L, value.amr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1088L, value.texasr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1096L, value.tfiar)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1104L, value.tfhar)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1112L, value.ppr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1120L, value.dscr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 1128L, value.tar)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 1136L, value.fpscr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 1140L, value.fpscrx)
                    (fixedListTypeLayout(FpregT.typeLayout(), 32)).writeNative(addr + 1144L, value.fpr)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 1400L, value.tmcontext)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 1401L, value.tmstate)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 1402L, value.prevowner)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 5)).writeNative(addr + 1403L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<TmContextT> = TYPE_LAYOUT
    }
}

public open class Context64(
    public var gpr: MutableList<CUlonglong>,
    public var msr: CUlonglong,
    public var iar: CUlonglong,
    public var lr: CUlonglong,
    public var ctr: CUlonglong,
    public var cr: CUint,
    public var xer: CUint,
    public var fpscr: CUint,
    public var fpscrx: CUint,
    public var except: MutableList<CUlonglong>,
    public var fpr: List<FpregT>,
    public var fpeu: CChar,
    public var fpinfo: CChar,
    public var fpscr2431: CChar,
    public var pad: MutableList<CChar>,
    public var excpType: CInt,
) {
    public open fun clone(): Context64 = Context64(gpr.toMutableList(), msr, iar, lr, ctr, cr, xer, fpscr, fpscrx, except.toMutableList(), fpr, fpeu, fpinfo, fpscr2431, pad.toMutableList(), excpType)

    override fun toString(): String = "__context64 { gpr: $gpr, msr: $msr, iar: $iar, lr: $lr, ctr: $ctr, cr: $cr, xer: $xer, fpscr: $fpscr, fpscrx: $fpscrx, except: $except, fpr: $fpr, fpeu: $fpeu, fpinfo: $fpinfo, fpscr24_31: $fpscr2431, pad: $pad, excp_type: $excpType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Context64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Context64",
                    fields =
                        listOf(
                            FieldSpec("gpr", 256L, 8L),
                            FieldSpec("msr", 8L, 8L),
                            FieldSpec("iar", 8L, 8L),
                            FieldSpec("lr", 8L, 8L),
                            FieldSpec("ctr", 8L, 8L),
                            FieldSpec("cr", 4L, 4L),
                            FieldSpec("xer", 4L, 4L),
                            FieldSpec("fpscr", 4L, 4L),
                            FieldSpec("fpscrx", 4L, 4L),
                            FieldSpec("except", 8L, 8L),
                            FieldSpec("fpr", 256L, 8L),
                            FieldSpec("fpeu", 1L, 1L),
                            FieldSpec("fpinfo", 1L, 1L),
                            FieldSpec("fpscr2431", 1L, 1L),
                            FieldSpec("pad", 1L, 1L),
                            FieldSpec("excpType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Context64(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 32)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 256L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 264L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 272L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 280L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 288L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 292L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 296L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 300L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 1)).readNative(addr + 304L).toMutableList(),
                        (fixedListTypeLayout(FpregT.typeLayout(), 32)).readNative(addr + 312L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 568L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 569L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 570L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1)).readNative(addr + 571L).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + 572L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 32)).writeNative(addr, value.gpr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 256L, value.msr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 264L, value.iar)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 272L, value.lr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 280L, value.ctr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 288L, value.cr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 292L, value.xer)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 296L, value.fpscr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 300L, value.fpscrx)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 1)).writeNative(addr + 304L, value.except)
                    (fixedListTypeLayout(FpregT.typeLayout(), 32)).writeNative(addr + 312L, value.fpr)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 568L, value.fpeu)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 569L, value.fpinfo)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 570L, value.fpscr2431)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1)).writeNative(addr + 571L, value.pad)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 572L, value.excpType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Context64> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var jmpContext: Context64,
) {
    public open fun clone(): McontextT = McontextT(jmpContext)

    override fun toString(): String = "mcontext_t { jmp_context: $jmpContext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("jmpContext", 576L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (Context64.typeLayout()).readNative(addr),
                    )
                },
                { addr, value ->
                    (Context64.typeLayout()).writeNative(addr, value.jmpContext)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public open class ExtctxT(
    public var flags: CUint,
    public var rsvd1: MutableList<CUint>,
    public var vmx: VmxContextT,
    public var ukeys: MutableList<CUint>,
    public var vsx: VsxContextT,
    public var tm: TmContextT,
    public var reserved: MutableList<CChar>,
    public var extctxMagic: CInt,
) {
    public open fun clone(): ExtctxT = ExtctxT(flags, rsvd1.toMutableList(), vmx, ukeys.toMutableList(), vsx, tm, reserved.toMutableList(), extctxMagic)

    override fun toString(): String = "__extctx_t { __flags: $flags, __rsvd1: $rsvd1, __vmx: $vmx, __ukeys: $ukeys, __vsx: $vsx, __tm: $tm, __reserved: $reserved, __extctx_magic: $extctxMagic }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ExtctxT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ExtctxT",
                    fields =
                        listOf(
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("rsvd1", 12L, 4L),
                            FieldSpec("vmx", 544L, 4L),
                            FieldSpec("ukeys", 8L, 4L),
                            FieldSpec("vsx", 256L, 8L),
                            FieldSpec("tm", 1408L, 8L),
                            FieldSpec("reserved", 1860L, 1L),
                            FieldSpec("extctxMagic", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ExtctxT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).readNative(addr + 4L).toMutableList(),
                        (VmxContextT.typeLayout()).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 2)).readNative(addr + 560L).toMutableList(),
                        (VsxContextT.typeLayout()).readNative(addr + 568L),
                        (TmContextT.typeLayout()).readNative(addr + 824L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1860)).readNative(addr + 2232L).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4092L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.flags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).writeNative(addr + 4L, value.rsvd1)
                    (VmxContextT.typeLayout()).writeNative(addr + 16L, value.vmx)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 2)).writeNative(addr + 560L, value.ukeys)
                    (VsxContextT.typeLayout()).writeNative(addr + 568L, value.vsx)
                    (TmContextT.typeLayout()).writeNative(addr + 824L, value.tm)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1860)).writeNative(addr + 2232L, value.reserved)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4092L, value.extctxMagic)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExtctxT> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var scOnstack: CInt,
    public var ucSigmask: SigsetT,
    public var scUerror: CInt,
    ucMcontextCtorArg: McontextT,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    extctxCtorArg: MutPtr,
    public var extctxMagic: CInt,
    public var pad: MutableList<CInt>,
) {
    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var extctx: MutPtr = extctxCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(scOnstack, ucSigmask.clone(), scUerror, ucMcontext.clone(), ucLink, ucStack.clone(), extctx, extctxMagic, pad.toMutableList())

    override fun toString(): String = "ucontext_t { __sc_onstack: $scOnstack, uc_sigmask: $ucSigmask, __sc_uerror: $scUerror, uc_mcontext: $ucMcontext, uc_link: $ucLink, uc_stack: $ucStack, __extctx: $extctx, __extctx_magic: $extctxMagic, __pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("scOnstack", 4L, 4L),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("scUerror", 4L, 4L),
                            FieldSpec("ucMcontext", 576L, 8L),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("extctx", 8L, 8L),
                            FieldSpec("extctxMagic", 4L, 4L),
                            FieldSpec("pad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scUerror")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink")),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctx")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctxMagic")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.scOnstack)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scUerror"), value.scUerror)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink"), value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctx"), value.extctx)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctxMagic"), value.extctxMagic)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 1)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            scOnstack: CInt,
            ucSigmask: SigsetT,
            scUerror: CInt,
            ucMcontext: McontextT,
            ucLink: MutPtr,
            ucStack: StackT,
            extctx: MutPtr,
            extctxMagic: CInt,
            pad: MutableList<CInt>,
        ): UcontextT =
            UcontextT(
                scOnstack = scOnstack,
                ucSigmask = ucSigmask,
                scUerror = scUerror,
                ucMcontextCtorArg = ucMcontext,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                extctxCtorArg = extctx,
                extctxMagic = extctxMagic,
                pad = pad,
            )
    }
}

public open class Utmpx(
    public var utUser: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utLine: MutableList<CChar>,
    public var utPid: PidT,
    public var utType: CShort,
    public var utTv: Timeval,
    public var utHost: MutableList<CChar>,
    public var dblWordPad: CInt,
    public var reservedA: MutableList<CInt>,
    public var reservedV: MutableList<CInt>,
) {
    public open fun clone(): Utmpx = Utmpx(utUser.toMutableList(), utId.toMutableList(), utLine.toMutableList(), utPid, utType, utTv.clone(), utHost.toMutableList(), dblWordPad, reservedA.toMutableList(), reservedV.toMutableList())

    override fun toString(): String = "utmpx { ut_user: $utUser, ut_id: $utId, ut_line: $utLine, ut_pid: $utPid, ut_type: $utType, ut_tv: $utTv, ut_host: $utHost, __dbl_word_pad: $dblWordPad, __reservedA: $reservedA, __reservedV: $reservedV }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utUser", 256L, 1L),
                            FieldSpec("utId", 14L, 1L),
                            FieldSpec("utLine", 64L, 1L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utHost", 256L, 1L),
                            FieldSpec("dblWordPad", 4L, 4L),
                            FieldSpec("reservedA", 8L, 4L),
                            FieldSpec("reservedV", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).readNative(addr + 256L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 64)).readNative(addr + 270L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + 336L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 340L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dblWordPad")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedA")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedV")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr, value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).writeNative(addr + 256L, value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 64)).writeNative(addr + 270L, value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + 336L, value.utPid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 340L, value.utType)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dblWordPad"), value.dblWordPad)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedA"), value.reservedA)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedV"), value.reservedV)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class PthreadSpinlockT(
    public var spWord: MutableList<CLong>,
) {
    public open fun clone(): PthreadSpinlockT = PthreadSpinlockT(spWord.toMutableList())

    override fun toString(): String = "pthread_spinlock_t { __sp_word: $spWord }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadSpinlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadSpinlockT",
                    fields =
                        listOf(
                            FieldSpec("spWord", ((3).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadSpinlockT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spWord")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spWord"), value.spWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadSpinlockT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT(
    public var brWord: MutableList<CLong>,
) {
    public open fun clone(): PthreadBarrierT = PthreadBarrierT(brWord.toMutableList())

    override fun toString(): String = "pthread_barrier_t { __br_word: $brWord }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierT",
                    fields =
                        listOf(
                            FieldSpec("brWord", ((5).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("brWord")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("brWord"), value.brWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadBarrierT> = TYPE_LAYOUT
    }
}

public open class MsqidDs(
    public var msgPerm: IpcPerm,
    public var msgFirst: CUint,
    public var msgLast: CUint,
    public var msgCbytes: CUint,
    public var msgQnum: CUint,
    public var msgQbytes: CUlong,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var msgStime: TimeT,
    public var msgRtime: TimeT,
    public var msgCtime: TimeT,
    public var msgRwait: CInt,
    public var msgWwait: CInt,
    public var msgReqevents: CUshort,
) {
    public open fun clone(): MsqidDs = MsqidDs(msgPerm.clone(), msgFirst, msgLast, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, msgStime, msgRtime, msgCtime, msgRwait, msgWwait, msgReqevents)

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, msg_first: $msgFirst, msg_last: $msgLast, msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, msg_stime: $msgStime, msg_rtime: $msgRtime, msg_ctime: $msgCtime, msg_rwait: $msgRwait, msg_wwait: $msgWwait, msg_reqevents: $msgReqevents }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("msgFirst", 4L, 4L),
                            FieldSpec("msgLast", 4L, 4L),
                            FieldSpec("msgCbytes", 4L, 4L),
                            FieldSpec("msgQnum", 4L, 4L),
                            FieldSpec("msgQbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("msgStime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgRtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgRwait", 4L, 4L),
                            FieldSpec("msgWwait", 4L, 4L),
                            FieldSpec("msgReqevents", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFirst")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLast")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRwait")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgWwait")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgReqevents")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFirst"), value.msgFirst)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLast"), value.msgLast)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRwait"), value.msgRwait)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgWwait"), value.msgWwait)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgReqevents"), value.msgReqevents)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    internal var siPid: PidT,
    internal var siUid: UidT,
    internal var siStatus: CInt,
    internal var siAddr: MutPtr,
    public var siBand: CLong,
    internal var siValue: Sigval,
    public var siFlags: CInt,
    public var pad: MutableList<CInt>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, siPid, siUid, siStatus, siAddr, siBand, siValue.clone(), siFlags, pad.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, si_pid: $siPid, si_uid: $siUid, si_status: $siStatus, si_addr: $siAddr, si_band: $siBand, si_value: $siValue, __si_flags: $siFlags, __pad: $pad }"

    public open fun siAddr(): MutPtr = this.siAddr

    public open fun siValue(): Sigval = this.siValue

    public open fun siPid(): PidT = this.siPid

    public open fun siUid(): UidT = this.siUid

    public open fun siStatus(): CInt = this.siStatus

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
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siStatus", 4L, 4L),
                            FieldSpec("siAddr", 8L, 8L),
                            FieldSpec("siBand", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("siValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("siFlags", 4L, 4L),
                            FieldSpec("pad", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siBand")),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siValue")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.siUid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.siStatus)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.siAddr)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siBand"), value.siBand)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siValue"), value.siValue)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siFlags"), value.siFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class PollfdExt(
    public var fd: CInt,
    public var events: CShort,
    public var revents: CShort,
    public var data: PollfdExtU,
) {
    public open fun clone(): PollfdExt = PollfdExt(fd, events, revents, data)

    override fun toString(): String = "pollfd_ext { fd: $fd, events: $events, revents: $revents, data: $data }"

    public companion object
}

public class KernelSimpleLock internal constructor(
    public var slock: CLong?,
    slockpCtorArg: MutPtr?,
) {
    public var slockp: MutPtr? = slockpCtorArg
        internal set

    public constructor() : this(
        slock = null,
        slockpCtorArg = null,
    )

    public companion object {
        public operator fun invoke(
            slock: CLong? = null,
            slockp: MutPtr? = null,
        ): KernelSimpleLock =
            KernelSimpleLock(
                slock = slock,
                slockpCtorArg = slockp,
            )

        public fun typeLayout(): TypeLayout<KernelSimpleLock> =
            object : TypeLayout<KernelSimpleLock> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.C_LONG).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.C_LONG).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): KernelSimpleLock =
                    KernelSimpleLock((PrimitiveLayouts.C_LONG).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: KernelSimpleLock) {
                    value.slock?.let { (PrimitiveLayouts.C_LONG).writeNative(addr, it) }
                    value.slockp?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}

public open class FileopsT(
    public var foRw: CFnPtr?,
    public var foIoctl: CFnPtr?,
    public var foSelect: CFnPtr?,
    public var foClose: CFnPtr?,
    public var foFstat: CFnPtr?,
) {
    public open fun clone(): FileopsT = FileopsT(foRw, foIoctl, foSelect, foClose, foFstat)

    override fun toString(): String = "fileops_t { fo_rw: ${foRw?.let { "Some($it)" } ?: "None"}, fo_ioctl: ${foIoctl?.let { "Some($it)" } ?: "None"}, fo_select: ${foSelect?.let { "Some($it)" } ?: "None"}, fo_close: ${foClose?.let { "Some($it)" } ?: "None"}, fo_fstat: ${foFstat?.let { "Some($it)" } ?: "None"} }"

    public companion object
}

public open class File internal constructor(
    public var fFlag: CLong,
    public var fCount: CInt,
    public var fOptions: CShort,
    public var fType: CShort,
    fDataCtorArg: MutPtr,
    public var fOffset: CLonglong,
    public var fDirOff: CLong,
    fCredCtorArg: MutPtr,
    public var fLock: KernelSimpleLock,
    public var fOffsetLock: KernelSimpleLock,
    fVinfoCtorArg: CaddrT,
    fOpsCtorArg: MutPtr,
    fParentpCtorArg: CaddrT,
    fFnamepCtorArg: CaddrT,
    public var fFdata: MutableList<CChar>,
) {
    // Should be pointer to `vnode`
    public var fData: MutPtr = fDataCtorArg
        internal set

    // Should be pointer to `cred`
    public var fCred: MutPtr = fCredCtorArg
        internal set

    public var fVinfo: CaddrT = fVinfoCtorArg
        internal set

    public var fOps: MutPtr = fOpsCtorArg
        internal set

    public var fParentp: CaddrT = fParentpCtorArg
        internal set

    public var fFnamep: CaddrT = fFnamepCtorArg
        internal set

    public open fun clone(): File = File(fFlag, fCount, fOptions, fType, fData, fOffset, fDirOff, fCred, fLock, fOffsetLock, fVinfo, fOps, fParentp, fFnamep, fFdata.toMutableList())

    override fun toString(): String = "file { f_flag: $fFlag, f_count: $fCount, f_options: $fOptions, f_type: $fType, f_data: $fData, f_offset: $fOffset, f_dir_off: $fDirOff, f_cred: $fCred, f_lock: $fLock, f_offset_lock: $fOffsetLock, f_vinfo: $fVinfo, f_ops: $fOps, f_parentp: $fParentp, f_fnamep: $fFnamep, f_fdata: $fFdata }"

    public companion object {
        public operator fun invoke(
            fFlag: CLong,
            fCount: CInt,
            fOptions: CShort,
            fType: CShort,
            fData: MutPtr,
            fOffset: CLonglong,
            fDirOff: CLong,
            fCred: MutPtr,
            fLock: KernelSimpleLock,
            fOffsetLock: KernelSimpleLock,
            fVinfo: CaddrT,
            fOps: MutPtr,
            fParentp: CaddrT,
            fFnamep: CaddrT,
            fFdata: MutableList<CChar>,
        ): File =
            File(
                fFlag = fFlag,
                fCount = fCount,
                fOptions = fOptions,
                fType = fType,
                fDataCtorArg = fData,
                fOffset = fOffset,
                fDirOff = fDirOff,
                fCredCtorArg = fCred,
                fLock = fLock,
                fOffsetLock = fOffsetLock,
                fVinfoCtorArg = fVinfo,
                fOpsCtorArg = fOps,
                fParentpCtorArg = fParentp,
                fFnamepCtorArg = fFnamep,
                fFdata = fFdata,
            )
    }
}

public class LdInfoFile internal constructor(
    public var ldinfoFd: CInt?,
    ldinfoFpCtorArg: MutPtr?,
    public var coreOffset: CLong?,
) {
    public var ldinfoFp: MutPtr? = ldinfoFpCtorArg
        internal set

    public constructor() : this(
        ldinfoFd = null,
        ldinfoFpCtorArg = null,
        coreOffset = null,
    )

    public companion object {
        public operator fun invoke(
            ldinfoFd: CInt? = null,
            ldinfoFp: MutPtr? = null,
            coreOffset: CLong? = null,
        ): LdInfoFile =
            LdInfoFile(
                ldinfoFd = ldinfoFd,
                ldinfoFpCtorArg = ldinfoFp,
                coreOffset = coreOffset,
            )

        public fun typeLayout(): TypeLayout<LdInfoFile> =
            object : TypeLayout<LdInfoFile> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.C_LONG).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.C_LONG).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): LdInfoFile =
                    LdInfoFile((PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.C_LONG).readNative(addr))
                override fun writeNative(addr: Long, value: LdInfoFile) {
                    value.ldinfoFd?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ldinfoFp?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.coreOffset?.let { (PrimitiveLayouts.C_LONG).writeNative(addr, it) }
                }
            }
    }
}

public open class LdInfo internal constructor(
    public var ldinfoNext: CUint,
    public var ldinfoFlags: CUint,
    public var file: LdInfoFile,
    ldinfoTextorgCtorArg: MutPtr,
    public var ldinfoTextsize: CUlong,
    ldinfoDataorgCtorArg: MutPtr,
    public var ldinfoDatasize: CUlong,
    public var ldinfoFilename: MutableList<CChar>,
) {
    public var ldinfoTextorg: MutPtr = ldinfoTextorgCtorArg
        internal set

    public var ldinfoDataorg: MutPtr = ldinfoDataorgCtorArg
        internal set

    public open fun clone(): LdInfo = LdInfo(ldinfoNext, ldinfoFlags, file, ldinfoTextorg, ldinfoTextsize, ldinfoDataorg, ldinfoDatasize, ldinfoFilename.toMutableList())

    override fun toString(): String = "ld_info { ldinfo_next: $ldinfoNext, ldinfo_flags: $ldinfoFlags, _file: $file, ldinfo_textorg: $ldinfoTextorg, ldinfo_textsize: $ldinfoTextsize, ldinfo_dataorg: $ldinfoDataorg, ldinfo_datasize: $ldinfoDatasize, ldinfo_filename: $ldinfoFilename }"

    public companion object {
        public operator fun invoke(
            ldinfoNext: CUint,
            ldinfoFlags: CUint,
            file: LdInfoFile,
            ldinfoTextorg: MutPtr,
            ldinfoTextsize: CUlong,
            ldinfoDataorg: MutPtr,
            ldinfoDatasize: CUlong,
            ldinfoFilename: MutableList<CChar>,
        ): LdInfo =
            LdInfo(
                ldinfoNext = ldinfoNext,
                ldinfoFlags = ldinfoFlags,
                file = file,
                ldinfoTextorgCtorArg = ldinfoTextorg,
                ldinfoTextsize = ldinfoTextsize,
                ldinfoDataorgCtorArg = ldinfoDataorg,
                ldinfoDatasize = ldinfoDatasize,
                ldinfoFilename = ldinfoFilename,
            )
    }
}

public class PollfdExtU internal constructor(
    addrCtorArg: MutPtr?,
    public var data32: UInt?,
    public var data: ULong?,
) {
    public var addr: MutPtr? = addrCtorArg
        internal set

    public constructor() : this(
        addrCtorArg = null,
        data32 = null,
        data = null,
    )

    public fun eq(other: PollfdExtU): Boolean = (((this.addr)?.rawAddress ?: 0L).toULong() == ((other.addr)?.rawAddress ?: 0L).toULong()) && this.data32 == other.data32 && this.data == other.data

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.addr!!).hashCode()
            state = 31 * state + (this.data!!).hashCode()
            state = 31 * state + (this.data32!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is PollfdExtU -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            addr: MutPtr? = null,
            data32: UInt? = null,
            data: ULong? = null,
        ): PollfdExtU =
            PollfdExtU(
                addrCtorArg = addr,
                data32 = data32,
                data = data,
            )

        public fun typeLayout(): TypeLayout<PollfdExtU> =
            object : TypeLayout<PollfdExtU> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.U64).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.U64).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): PollfdExtU =
                    PollfdExtU((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.U32).readNative(addr), (PrimitiveLayouts.U64).readNative(addr))
                override fun writeNative(addr: Long, value: PollfdExtU) {
                    value.addr?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.data32?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.data?.let { (PrimitiveLayouts.U64).writeNative(addr, it) }
                }
            }
    }
}

public open class FpregT(
    public var d: CDouble,
) {
    public open fun clone(): FpregT = FpregT(d)

    override fun toString(): String = "fpreg_t { d: $d }"

    public open fun eq(other: FpregT): Boolean = this.d == other.d

    public override fun hashCode(): Int {
        var state = 0
        val d: ULong = (this.d.toDouble()).toRawBits().toULong()
        state = 31 * state + (d).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is FpregT -> this.eq(other)
            else -> false
        }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FpregT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FpregT",
                    fields =
                        listOf(
                            FieldSpec("d", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FpregT(
                        (PrimitiveLayouts.C_DOUBLE).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_DOUBLE).writeNative(addr, value.d)
                },
            )

        public fun typeLayout(): StructTypeLayout<FpregT> = TYPE_LAYOUT
    }
}

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(mtWord = mutableListOf(0.toCLong(), 2.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong()))

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(cvWord = mutableListOf(0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 2.toCLong(), 0.toCLong()))

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(rwWord = mutableListOf(2.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong()))

public val PTHREAD_ONCE_INIT: PthreadOnceT
    get() = PthreadOnceT(onWord = mutableListOf(0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong(), 2.toCLong(), 0.toCLong(), 0.toCLong(), 0.toCLong()))

public val RLIM_INFINITY: CUlong = 0x7fffffffffffffffuL.toCUlong()

public expect fun getsystemcfg(label: CInt): CUlong
