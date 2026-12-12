// port-lint: source unix/aix/powerpc64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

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
    public var ssSet: ULongArray,
) {
    public open fun clone(): SigsetT = SigsetT(ssSet)

    override fun toString(): String = "SigsetT(ssSet=$ssSet)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("ssSet", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr, value.ssSet)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var fdsBits: LongArray,
) {
    public open fun clone(): FdSet = FdSet(fdsBits)

    override fun toString(): String = "FdSet(fdsBits=$fdsBits)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("fdsBits", 8192L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (PrimitiveArrayLayouts.longArray(1024)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(1024)).writeNative(addr, value.fdsBits)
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

    override fun toString(): String = "Flock(lType=$lType, lWhence=$lWhence, lSysid=$lSysid, lPid=$lPid, lVfs=$lVfs, lStart=$lStart, lLen=$lLen)"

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
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.lType)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.lSysid)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.lPid)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.lVfs)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.lLen)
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
    public var fBasetype: UByteArray,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fFstr: UByteArray,
    public var fFiller: ULongArray,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fBasetype, fFlag, fNamemax, fFstr, fFiller)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fBasetype=$fBasetype, fFlag=$fFlag, fNamemax=$fNamemax, fFstr=$fFstr, fFiller=$fFiller)"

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
                            FieldSpec("fBasetype", 16L, 1L),
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fFstr", 32L, 1L),
                            FieldSpec("fFiller", 128L, 8L),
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
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 104L),
                        (PrimitiveArrayLayouts.uLongArray(16)).readNative(addr + 136L),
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
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr + 72L, value.fBasetype)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.fNamemax)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 104L, value.fFstr)
                    (PrimitiveArrayLayouts.uLongArray(16)).writeNative(addr + 136L, value.fFiller)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var rwWord: LongArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(rwWord)

    override fun toString(): String = "PthreadRwlockT(rwWord=$rwWord)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("rwWord", 80L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveArrayLayouts.longArray(10)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(10)).writeNative(addr, value.rwWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var cvWord: LongArray,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(cvWord)

    override fun toString(): String = "PthreadCondT(cvWord=$cvWord)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("cvWord", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveArrayLayouts.longArray(6)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(6)).writeNative(addr, value.cvWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    public var mtWord: LongArray,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(mtWord)

    override fun toString(): String = "PthreadMutexT(mtWord=$mtWord)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("mtWord", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveArrayLayouts.longArray(8)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(8)).writeNative(addr, value.mtWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadOnceT(
    public var onWord: LongArray,
) {
    public open fun clone(): PthreadOnceT = PthreadOnceT(onWord)

    override fun toString(): String = "PthreadOnceT(onWord=$onWord)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadOnceT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadOnceT",
                    fields =
                        listOf(
                            FieldSpec("onWord", 72L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadOnceT(
                        (PrimitiveArrayLayouts.longArray(9)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(9)).writeNative(addr, value.onWord)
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
    public var stReserved: UIntArray,
    public var stPadtoLl: CUint,
    public var stSize: OffT,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stFlag, stUid, stGid, stRdev, stSsize, stAtim, stMtim, stCtim, stBlksize, stBlocks, stVfstype, stVfs, stType, stGen, stReserved, stPadtoLl, stSize)

    override fun toString(): String = "Stat(stDev=$stDev, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stFlag=$stFlag, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stSsize=$stSsize, stAtim=$stAtim, stMtim=$stMtim, stCtim=$stCtim, stBlksize=$stBlksize, stBlocks=$stBlocks, stVfstype=$stVfstype, stVfs=$stVfs, stType=$stType, stGen=$stGen, stReserved=$stReserved, stPadtoLl=$stPadtoLl, stSize=$stSize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stFlag", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSsize", 4L, 4L),
                            FieldSpec("stAtim", StTimespec.typeLayout().sizeBytes, StTimespec.typeLayout().alignBytes),
                            FieldSpec("stMtim", StTimespec.typeLayout().sizeBytes, StTimespec.typeLayout().alignBytes),
                            FieldSpec("stCtim", StTimespec.typeLayout().sizeBytes, StTimespec.typeLayout().alignBytes),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stVfstype", 4L, 4L),
                            FieldSpec("stVfs", 4L, 4L),
                            FieldSpec("stType", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stReserved", 36L, 4L),
                            FieldSpec("stPadtoLl", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (StTimespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim")),
                        (StTimespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim")),
                        (StTimespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfstype")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfs")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stType")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen")),
                        (PrimitiveArrayLayouts.uIntArray(9)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stReserved")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stPadtoLl")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stMode)
                    (PrimitiveLayouts.I16).writeNative(addr + 20L, value.stNlink)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.stFlag)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.stRdev)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.stSsize)
                    (StTimespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim"), value.stAtim)
                    (StTimespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim"), value.stMtim)
                    (StTimespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim"), value.stCtim)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfstype"), value.stVfstype)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stVfs"), value.stVfs)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stType"), value.stType)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen"), value.stGen)
                    (PrimitiveArrayLayouts.uIntArray(9)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stReserved"), value.stReserved)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stPadtoLl"), value.stPadtoLl)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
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
    public var fFname: UByteArray,
    public var fFpack: UByteArray,
    public var fNameMax: CInt,
) {
    public open fun clone(): Statfs = Statfs(fVersion, fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fVfstype, fFsize, fVfsnumber, fVfsoff, fVfslen, fVfsvers, fFname, fFpack, fNameMax)

    override fun toString(): String = "Statfs(fVersion=$fVersion, fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fVfstype=$fVfstype, fFsize=$fFsize, fVfsnumber=$fVfsnumber, fVfsoff=$fVfsoff, fVfslen=$fVfslen, fVfsvers=$fVfsvers, fFname=$fFname, fFpack=$fFpack, fNameMax=$fNameMax)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fVersion", 4L, 4L),
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", Fsid64T.typeLayout().sizeBytes, Fsid64T.typeLayout().alignBytes),
                            FieldSpec("fVfstype", 4L, 4L),
                            FieldSpec("fFsize", 8L, 8L),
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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (Fsid64T.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfstype")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsnumber")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsoff")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfslen")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsvers")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFname")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFpack")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNameMax")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.fVersion)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (Fsid64T.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfstype"), value.fVfstype)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsize"), value.fFsize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsnumber"), value.fVfsnumber)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsoff"), value.fVfsoff)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfslen"), value.fVfslen)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fVfsvers"), value.fVfsvers)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFname"), value.fFname)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFpack"), value.fFpack)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNameMax"), value.fNameMax)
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
    public var aioReserved: UIntArray,
    public var aioSigevTid: CLong,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var aioHandle: MutPtr = aioHandleCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioLioOpcode, aioFildes, aioWord1, aioOffset, aioBuf, aioReturn, aioErrno, aioNbytes, aioReqprio, aioSigevent, aioWord2, aioFp, aioHandle, aioReserved, aioSigevTid)

    override fun toString(): String = "Aiocb(aioLioOpcode=$aioLioOpcode, aioFildes=$aioFildes, aioWord1=$aioWord1, aioOffset=$aioOffset, aioBuf=$aioBuf, aioReturn=$aioReturn, aioErrno=$aioErrno, aioNbytes=$aioNbytes, aioReqprio=$aioReqprio, aioSigevent=$aioSigevent, aioWord2=$aioWord2, aioFp=$aioFp, aioHandle=$aioHandle, aioReserved=$aioReserved, aioSigevTid=$aioSigevTid)"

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
            aioReserved: UIntArray,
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
    public var v: UIntArray,
) {
    public open fun clone(): VmxregT = VmxregT(v)

    override fun toString(): String = "VmxregT(v=$v)"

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
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.v)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmxregT> = TYPE_LAYOUT
    }
}

public open class VmxContextT(
    public var vr: List<VmxregT>,
    public var pad1: UIntArray,
    public var vscr: CUint,
    public var vrsave: CUint,
    public var pad2: UIntArray,
) {
    public open fun clone(): VmxContextT = VmxContextT(vr, pad1, vscr, vrsave, pad2)

    override fun toString(): String = "VmxContextT(vr=$vr, pad1=$pad1, vscr=$vscr, vrsave=$vrsave, pad2=$pad2)"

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
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr + 512L),
                        (PrimitiveLayouts.U32).readNative(addr + 524L),
                        (PrimitiveLayouts.U32).readNative(addr + 528L),
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr + 532L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(VmxregT.typeLayout(), 32)).writeNative(addr, value.vr)
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr + 512L, value.pad1)
                    (PrimitiveLayouts.U32).writeNative(addr + 524L, value.vscr)
                    (PrimitiveLayouts.U32).writeNative(addr + 528L, value.vrsave)
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr + 532L, value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmxContextT> = TYPE_LAYOUT
    }
}

public open class VsxContextT(
    public var vsrDw1: ULongArray,
) {
    public open fun clone(): VsxContextT = VsxContextT(vsrDw1)

    override fun toString(): String = "VsxContextT(vsrDw1=$vsrDw1)"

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
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.vsrDw1)
                },
            )

        public fun typeLayout(): StructTypeLayout<VsxContextT> = TYPE_LAYOUT
    }
}

public open class TmContextT(
    public var vmx: VmxContextT,
    public var vsx: VsxContextT,
    public var gpr: ULongArray,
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
    public var pad: UByteArray,
) {
    public open fun clone(): TmContextT = TmContextT(vmx, vsx, gpr, lr, ctr, cr, xer, amr, texasr, tfiar, tfhar, ppr, dscr, tar, fpscr, fpscrx, fpr, tmcontext, tmstate, prevowner, pad)

    override fun toString(): String = "TmContextT(vmx=$vmx, vsx=$vsx, gpr=$gpr, lr=$lr, ctr=$ctr, cr=$cr, xer=$xer, amr=$amr, texasr=$texasr, tfiar=$tfiar, tfhar=$tfhar, ppr=$ppr, dscr=$dscr, tar=$tar, fpscr=$fpscr, fpscrx=$fpscrx, fpr=$fpr, tmcontext=$tmcontext, tmstate=$tmstate, prevowner=$prevowner, pad=$pad)"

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
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr + 800L),
                        (PrimitiveLayouts.U64).readNative(addr + 1056L),
                        (PrimitiveLayouts.U64).readNative(addr + 1064L),
                        (PrimitiveLayouts.U32).readNative(addr + 1072L),
                        (PrimitiveLayouts.U32).readNative(addr + 1076L),
                        (PrimitiveLayouts.U64).readNative(addr + 1080L),
                        (PrimitiveLayouts.U64).readNative(addr + 1088L),
                        (PrimitiveLayouts.U64).readNative(addr + 1096L),
                        (PrimitiveLayouts.U64).readNative(addr + 1104L),
                        (PrimitiveLayouts.U64).readNative(addr + 1112L),
                        (PrimitiveLayouts.U64).readNative(addr + 1120L),
                        (PrimitiveLayouts.U64).readNative(addr + 1128L),
                        (PrimitiveLayouts.U32).readNative(addr + 1136L),
                        (PrimitiveLayouts.U32).readNative(addr + 1140L),
                        (fixedListTypeLayout(FpregT.typeLayout(), 32)).readNative(addr + 1144L),
                        (PrimitiveLayouts.U8).readNative(addr + 1400L),
                        (PrimitiveLayouts.U8).readNative(addr + 1401L),
                        (PrimitiveLayouts.U8).readNative(addr + 1402L),
                        (PrimitiveArrayLayouts.uByteArray(5)).readNative(addr + 1403L),
                    )
                },
                { addr, value ->
                    (VmxContextT.typeLayout()).writeNative(addr, value.vmx)
                    (VsxContextT.typeLayout()).writeNative(addr + 544L, value.vsx)
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr + 800L, value.gpr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1056L, value.lr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1064L, value.ctr)
                    (PrimitiveLayouts.U32).writeNative(addr + 1072L, value.cr)
                    (PrimitiveLayouts.U32).writeNative(addr + 1076L, value.xer)
                    (PrimitiveLayouts.U64).writeNative(addr + 1080L, value.amr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1088L, value.texasr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1096L, value.tfiar)
                    (PrimitiveLayouts.U64).writeNative(addr + 1104L, value.tfhar)
                    (PrimitiveLayouts.U64).writeNative(addr + 1112L, value.ppr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1120L, value.dscr)
                    (PrimitiveLayouts.U64).writeNative(addr + 1128L, value.tar)
                    (PrimitiveLayouts.U32).writeNative(addr + 1136L, value.fpscr)
                    (PrimitiveLayouts.U32).writeNative(addr + 1140L, value.fpscrx)
                    (fixedListTypeLayout(FpregT.typeLayout(), 32)).writeNative(addr + 1144L, value.fpr)
                    (PrimitiveLayouts.U8).writeNative(addr + 1400L, value.tmcontext)
                    (PrimitiveLayouts.U8).writeNative(addr + 1401L, value.tmstate)
                    (PrimitiveLayouts.U8).writeNative(addr + 1402L, value.prevowner)
                    (PrimitiveArrayLayouts.uByteArray(5)).writeNative(addr + 1403L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<TmContextT> = TYPE_LAYOUT
    }
}

public open class Context64(
    public var gpr: ULongArray,
    public var msr: CUlonglong,
    public var iar: CUlonglong,
    public var lr: CUlonglong,
    public var ctr: CUlonglong,
    public var cr: CUint,
    public var xer: CUint,
    public var fpscr: CUint,
    public var fpscrx: CUint,
    public var except: ULongArray,
    public var fpr: List<FpregT>,
    public var fpeu: CChar,
    public var fpinfo: CChar,
    public var fpscr2431: CChar,
    public var pad: UByteArray,
    public var excpType: CInt,
) {
    public open fun clone(): Context64 = Context64(gpr, msr, iar, lr, ctr, cr, xer, fpscr, fpscrx, except, fpr, fpeu, fpinfo, fpscr2431, pad, excpType)

    override fun toString(): String = "Context64(gpr=$gpr, msr=$msr, iar=$iar, lr=$lr, ctr=$ctr, cr=$cr, xer=$xer, fpscr=$fpscr, fpscrx=$fpscrx, except=$except, fpr=$fpr, fpeu=$fpeu, fpinfo=$fpinfo, fpscr2431=$fpscr2431, pad=$pad, excpType=$excpType)"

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
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 256L),
                        (PrimitiveLayouts.U64).readNative(addr + 264L),
                        (PrimitiveLayouts.U64).readNative(addr + 272L),
                        (PrimitiveLayouts.U64).readNative(addr + 280L),
                        (PrimitiveLayouts.U32).readNative(addr + 288L),
                        (PrimitiveLayouts.U32).readNative(addr + 292L),
                        (PrimitiveLayouts.U32).readNative(addr + 296L),
                        (PrimitiveLayouts.U32).readNative(addr + 300L),
                        (PrimitiveArrayLayouts.uLongArray(1)).readNative(addr + 304L),
                        (fixedListTypeLayout(FpregT.typeLayout(), 32)).readNative(addr + 312L),
                        (PrimitiveLayouts.U8).readNative(addr + 568L),
                        (PrimitiveLayouts.U8).readNative(addr + 569L),
                        (PrimitiveLayouts.U8).readNative(addr + 570L),
                        (PrimitiveArrayLayouts.uByteArray(1)).readNative(addr + 571L),
                        (PrimitiveLayouts.I32).readNative(addr + 572L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.gpr)
                    (PrimitiveLayouts.U64).writeNative(addr + 256L, value.msr)
                    (PrimitiveLayouts.U64).writeNative(addr + 264L, value.iar)
                    (PrimitiveLayouts.U64).writeNative(addr + 272L, value.lr)
                    (PrimitiveLayouts.U64).writeNative(addr + 280L, value.ctr)
                    (PrimitiveLayouts.U32).writeNative(addr + 288L, value.cr)
                    (PrimitiveLayouts.U32).writeNative(addr + 292L, value.xer)
                    (PrimitiveLayouts.U32).writeNative(addr + 296L, value.fpscr)
                    (PrimitiveLayouts.U32).writeNative(addr + 300L, value.fpscrx)
                    (PrimitiveArrayLayouts.uLongArray(1)).writeNative(addr + 304L, value.except)
                    (fixedListTypeLayout(FpregT.typeLayout(), 32)).writeNative(addr + 312L, value.fpr)
                    (PrimitiveLayouts.U8).writeNative(addr + 568L, value.fpeu)
                    (PrimitiveLayouts.U8).writeNative(addr + 569L, value.fpinfo)
                    (PrimitiveLayouts.U8).writeNative(addr + 570L, value.fpscr2431)
                    (PrimitiveArrayLayouts.uByteArray(1)).writeNative(addr + 571L, value.pad)
                    (PrimitiveLayouts.I32).writeNative(addr + 572L, value.excpType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Context64> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var jmpContext: Context64,
) {
    public open fun clone(): McontextT = McontextT(jmpContext)

    override fun toString(): String = "McontextT(jmpContext=$jmpContext)"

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
    public var rsvd1: UIntArray,
    public var vmx: VmxContextT,
    public var ukeys: UIntArray,
    public var vsx: VsxContextT,
    public var tm: TmContextT,
    public var reserved: UByteArray,
    public var extctxMagic: CInt,
) {
    public open fun clone(): ExtctxT = ExtctxT(flags, rsvd1, vmx, ukeys, vsx, tm, reserved, extctxMagic)

    override fun toString(): String = "ExtctxT(flags=$flags, rsvd1=$rsvd1, vmx=$vmx, ukeys=$ukeys, vsx=$vsx, tm=$tm, reserved=$reserved, extctxMagic=$extctxMagic)"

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
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr + 4L),
                        (VmxContextT.typeLayout()).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 560L),
                        (VsxContextT.typeLayout()).readNative(addr + 568L),
                        (TmContextT.typeLayout()).readNative(addr + 824L),
                        (PrimitiveArrayLayouts.uByteArray(1860)).readNative(addr + 2232L),
                        (PrimitiveLayouts.I32).readNative(addr + 4092L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.flags)
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr + 4L, value.rsvd1)
                    (VmxContextT.typeLayout()).writeNative(addr + 16L, value.vmx)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 560L, value.ukeys)
                    (VsxContextT.typeLayout()).writeNative(addr + 568L, value.vsx)
                    (TmContextT.typeLayout()).writeNative(addr + 824L, value.tm)
                    (PrimitiveArrayLayouts.uByteArray(1860)).writeNative(addr + 2232L, value.reserved)
                    (PrimitiveLayouts.I32).writeNative(addr + 4092L, value.extctxMagic)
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
    public var pad: IntArray,
) {
    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var extctx: MutPtr = extctxCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(scOnstack, ucSigmask, scUerror, ucMcontext, ucLink, ucStack, extctx, extctxMagic, pad)

    override fun toString(): String = "UcontextT(scOnstack=$scOnstack, ucSigmask=$ucSigmask, scUerror=$scUerror, ucMcontext=$ucMcontext, ucLink=$ucLink, ucStack=$ucStack, extctx=$extctx, extctxMagic=$extctxMagic, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("scOnstack", 4L, 4L),
                            FieldSpec("ucSigmask", 32L, 8L),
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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (SigsetT.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (McontextT.typeLayout()).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 624L),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctx")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctxMagic")),
                        (PrimitiveArrayLayouts.intArray(1)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.scOnstack)
                    (SigsetT.typeLayout()).writeNative(addr + 8L, value.ucSigmask)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.scUerror)
                    (McontextT.typeLayout()).writeNative(addr + 48L, value.ucMcontext)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 624L, value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctx"), value.extctx)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extctxMagic"), value.extctxMagic)
                    (PrimitiveArrayLayouts.intArray(1)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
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
            pad: IntArray,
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
    public var utUser: UByteArray,
    public var utId: UByteArray,
    public var utLine: UByteArray,
    public var utPid: PidT,
    public var utType: CShort,
    public var utTv: Timeval,
    public var utHost: UByteArray,
    public var dblWordPad: CInt,
    public var reservedA: IntArray,
    public var reservedV: IntArray,
) {
    public open fun clone(): Utmpx = Utmpx(utUser, utId, utLine, utPid, utType, utTv, utHost, dblWordPad, reservedA, reservedV)

    override fun toString(): String = "Utmpx(utUser=$utUser, utId=$utId, utLine=$utLine, utPid=$utPid, utType=$utType, utTv=$utTv, utHost=$utHost, dblWordPad=$dblWordPad, reservedA=$reservedA, reservedV=$reservedV)"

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
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 256L),
                        (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr + 270L),
                        (PrimitiveLayouts.I32).readNative(addr + 336L),
                        (PrimitiveLayouts.I16).readNative(addr + 340L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dblWordPad")),
                        (PrimitiveArrayLayouts.intArray(2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedA")),
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedV")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr, value.utUser)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 256L, value.utId)
                    (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr + 270L, value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + 336L, value.utPid)
                    (PrimitiveLayouts.I16).writeNative(addr + 340L, value.utType)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dblWordPad"), value.dblWordPad)
                    (PrimitiveArrayLayouts.intArray(2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedA"), value.reservedA)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reservedV"), value.reservedV)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class PthreadSpinlockT(
    public var spWord: LongArray,
) {
    public open fun clone(): PthreadSpinlockT = PthreadSpinlockT(spWord)

    override fun toString(): String = "PthreadSpinlockT(spWord=$spWord)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadSpinlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadSpinlockT",
                    fields =
                        listOf(
                            FieldSpec("spWord", 24L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadSpinlockT(
                        (PrimitiveArrayLayouts.longArray(3)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(3)).writeNative(addr, value.spWord)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadSpinlockT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT(
    public var brWord: LongArray,
) {
    public open fun clone(): PthreadBarrierT = PthreadBarrierT(brWord)

    override fun toString(): String = "PthreadBarrierT(brWord=$brWord)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierT",
                    fields =
                        listOf(
                            FieldSpec("brWord", 40L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierT(
                        (PrimitiveArrayLayouts.longArray(5)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(5)).writeNative(addr, value.brWord)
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
    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgFirst, msgLast, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, msgStime, msgRtime, msgCtime, msgRwait, msgWwait, msgReqevents)

    override fun toString(): String = "MsqidDs(msgPerm=$msgPerm, msgFirst=$msgFirst, msgLast=$msgLast, msgCbytes=$msgCbytes, msgQnum=$msgQnum, msgQbytes=$msgQbytes, msgLspid=$msgLspid, msgLrpid=$msgLrpid, msgStime=$msgStime, msgRtime=$msgRtime, msgCtime=$msgCtime, msgRwait=$msgRwait, msgWwait=$msgWwait, msgReqevents=$msgReqevents)"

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
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("msgRwait", 4L, 4L),
                            FieldSpec("msgWwait", 4L, 4L),
                            FieldSpec("msgReqevents", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFirst")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLast")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRwait")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgWwait")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgReqevents")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFirst"), value.msgFirst)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLast"), value.msgLast)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRwait"), value.msgRwait)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgWwait"), value.msgWwait)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgReqevents"), value.msgReqevents)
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
    public var pad: IntArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, siPid, siUid, siStatus, siAddr, siBand, siValue, siFlags, pad)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siErrno=$siErrno, siCode=$siCode, siPid=$siPid, siUid=$siUid, siStatus=$siStatus, siAddr=$siAddr, siBand=$siBand, siValue=$siValue, siFlags=$siFlags, pad=$pad)"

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
                            FieldSpec("siBand", 8L, 8L),
                            FieldSpec("siValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("siFlags", 4L, 4L),
                            FieldSpec("pad", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siValue")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siFlags")),
                        (PrimitiveArrayLayouts.intArray(3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.siUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.siStatus)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.siAddr)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.siBand)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siValue"), value.siValue)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siFlags"), value.siFlags)
                    (PrimitiveArrayLayouts.intArray(3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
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

    override fun toString(): String = "PollfdExt(fd=$fd, events=$events, revents=$revents, data=$data)"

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
                override val alignBytes: Long = listOf((PrimitiveLayouts.I64).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.I64).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): KernelSimpleLock =
                    KernelSimpleLock((PrimitiveLayouts.I64).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: KernelSimpleLock) {
                    value.slock?.let { (PrimitiveLayouts.I64).writeNative(addr, it) }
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

    override fun toString(): String = "FileopsT(foRw=$foRw, foIoctl=$foIoctl, foSelect=$foSelect, foClose=$foClose, foFstat=$foFstat)"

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
    public var fFdata: UByteArray,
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

    public open fun clone(): File = File(fFlag, fCount, fOptions, fType, fData, fOffset, fDirOff, fCred, fLock, fOffsetLock, fVinfo, fOps, fParentp, fFnamep, fFdata)

    override fun toString(): String = "File(fFlag=$fFlag, fCount=$fCount, fOptions=$fOptions, fType=$fType, fData=$fData, fOffset=$fOffset, fDirOff=$fDirOff, fCred=$fCred, fLock=$fLock, fOffsetLock=$fOffsetLock, fVinfo=$fVinfo, fOps=$fOps, fParentp=$fParentp, fFnamep=$fFnamep, fFdata=$fFdata)"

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
            fFdata: UByteArray,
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
                override val alignBytes: Long = listOf((PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.I64).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.I64).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): LdInfoFile =
                    LdInfoFile((PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.I64).readNative(addr))
                override fun writeNative(addr: Long, value: LdInfoFile) {
                    value.ldinfoFd?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ldinfoFp?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.coreOffset?.let { (PrimitiveLayouts.I64).writeNative(addr, it) }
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
    public var ldinfoFilename: UByteArray,
) {
    public var ldinfoTextorg: MutPtr = ldinfoTextorgCtorArg
        internal set

    public var ldinfoDataorg: MutPtr = ldinfoDataorgCtorArg
        internal set

    public open fun clone(): LdInfo = LdInfo(ldinfoNext, ldinfoFlags, file, ldinfoTextorg, ldinfoTextsize, ldinfoDataorg, ldinfoDatasize, ldinfoFilename)

    override fun toString(): String = "LdInfo(ldinfoNext=$ldinfoNext, ldinfoFlags=$ldinfoFlags, file=$file, ldinfoTextorg=$ldinfoTextorg, ldinfoTextsize=$ldinfoTextsize, ldinfoDataorg=$ldinfoDataorg, ldinfoDatasize=$ldinfoDatasize, ldinfoFilename=$ldinfoFilename)"

    public companion object {
        public operator fun invoke(
            ldinfoNext: CUint,
            ldinfoFlags: CUint,
            file: LdInfoFile,
            ldinfoTextorg: MutPtr,
            ldinfoTextsize: CUlong,
            ldinfoDataorg: MutPtr,
            ldinfoDatasize: CUlong,
            ldinfoFilename: UByteArray,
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

    override fun toString(): String = "FpregT(d=$d)"

    public open fun eq(other: FpregT): Boolean = this.d == other.d

    public override fun hashCode(): Int {
        var state = 0
        val d: ULong = this.d.toRawBits().toULong()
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
                        (PrimitiveLayouts.F64).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.F64).writeNative(addr, value.d)
                },
            )

        public fun typeLayout(): StructTypeLayout<FpregT> = TYPE_LAYOUT
    }
}

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(mtWord = longArrayOf(0L, 2L, 0L, 0L, 0L, 0L, 0L, 0L))

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(cvWord = longArrayOf(0L, 0L, 0L, 0L, 2L, 0L))

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(rwWord = longArrayOf(2L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L))

public val PTHREAD_ONCE_INIT: PthreadOnceT
    get() = PthreadOnceT(onWord = longArrayOf(0L, 0L, 0L, 0L, 0L, 2L, 0L, 0L, 0L))

public val RLIM_INFINITY: CUlong = 0x7fffffffffffffffuL

public expect fun getsystemcfg(label: CInt): CUlong
