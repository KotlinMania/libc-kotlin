@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.sparc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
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
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke()
}

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var reserved0: CInt,
    public var saFlags: CInt,
    public var saRestorer: CFnPtr?,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask, reserved0, saFlags, saRestorer)

    override fun toString(): String = "Sigaction(saSigaction=$saSigaction, saMask=$saMask, reserved0=$reserved0, saFlags=$saFlags, saRestorer=$saRestorer)"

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
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fSpare)

    override fun toString(): String = "Statfs(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fFrsize=$fFrsize, fSpare=$fSpare)"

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

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: IntArray,
    public var align: IntArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad, align)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siErrno=$siErrno, siCode=$siCode, pad=$pad, align=$align)"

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
                            FieldSpec("align", 0L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.intArray(29)).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.intArray(0)).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveArrayLayouts.intArray(29)).writeNative(addr + 12L, value.pad)
                    (PrimitiveArrayLayouts.intArray(0)).writeNative(addr + 128L, value.align)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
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

    override fun toString(): String = "Flock(lType=$lType, lWhence=$lWhence, lStart=$lStart, lLen=$lLen, lPid=$lPid)"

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
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.lType)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.lWhence)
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
    public var reserved: CShort,
) {
    public open fun clone(): Flock64 = Flock64(lType, lWhence, lStart, lLen, lPid, reserved)

    override fun toString(): String = "Flock64(lType=$lType, lWhence=$lWhence, lStart=$lStart, lLen=$lLen, lPid=$lPid, reserved=$reserved)"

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
                            FieldSpec("reserved", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock64(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I16).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.lType)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.lPid)
                    (PrimitiveLayouts.I16).writeNative(addr + 28L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock64> = TYPE_LAYOUT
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

    override fun toString(): String = "StackT(ssSp=$ssSp, ssFlags=$ssFlags, ssSize=$ssSize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("ssSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ssFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ssSize)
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
    public var pad0: ULong,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var pad1: ULong,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var unused: LongArray,
) {
    public open fun clone(): Stat = Stat(stDev, pad0, stIno, stMode, stNlink, stUid, stGid, stRdev, pad1, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, unused)

    override fun toString(): String = "Stat(stDev=$stDev, pad0=$pad0, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, pad1=$pad1, stSize=$stSize, stBlksize=$stBlksize, stBlocks=$stBlocks, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, unused=$unused)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("pad0", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("unused", 16L, 8L),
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
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pad0)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.pad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.stCtimeNsec)
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr + 128L, value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Stat64(
    public var stDev: DevT,
    public var pad0: ULong,
    public var stIno: Ino64T,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var pad2: CInt,
    public var stSize: Off64T,
    public var stBlksize: BlksizeT,
    public var stBlocks: Blkcnt64T,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var reserved: LongArray,
) {
    public open fun clone(): Stat64 = Stat64(stDev, pad0, stIno, stMode, stNlink, stUid, stGid, stRdev, pad2, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, reserved)

    override fun toString(): String = "Stat64(stDev=$stDev, pad0=$pad0, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, pad2=$pad2, stSize=$stSize, stBlksize=$stBlksize, stBlocks=$stBlocks, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat64",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("pad0", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("pad2", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("reserved", 16L, 8L),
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
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pad0)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.pad2)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.stCtimeNsec)
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr + 128L, value.reserved)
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
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare)

    override fun toString(): String = "Statfs64(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fFrsize=$fFrsize, fFlags=$fFlags, fSpare=$fSpare)"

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
    public var fSpare: IntArray,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax, fSpare=$fSpare)"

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
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fSpare", 24L, 4L),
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
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 88L),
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
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fNamemax)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 88L, value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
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
    public var fSpare: IntArray,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare)

    override fun toString(): String = "Statvfs64(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs64",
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
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 88L),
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
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fNamemax)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 88L, value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var size: ULongArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(size)

    override fun toString(): String = "PthreadAttrT(size=$size)"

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

public open class IpcPerm(
    public var key: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var pad0: UShort,
    public var seq: CUshort,
    public var unused1: CUlonglong,
    public var unused2: CUlonglong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, uid, gid, cuid, cgid, mode, pad0, seq, unused1, unused2)

    override fun toString(): String = "IpcPerm(key=$key, uid=$uid, gid=$gid, cuid=$cuid, cgid=$cgid, mode=$mode, pad0=$pad0, seq=$seq, unused1=$unused1, unused2=$unused2)"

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
                            FieldSpec("pad0", 2L, 2L),
                            FieldSpec("seq", 2L, 2L),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                        (PrimitiveLayouts.U16).readNative(addr + 26L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.key)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.mode)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.pad0)
                    (PrimitiveLayouts.U16).writeNative(addr + 26L, value.seq)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.unused1)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmSegsz: SizeT,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: ShmattT,
    public var reserved1: CUlong,
    public var reserved2: CUlong,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmAtime, shmDtime, shmCtime, shmSegsz, shmCpid, shmLpid, shmNattch, reserved1, reserved2)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmSegsz=$shmSegsz, shmCpid=$shmCpid, shmLpid=$shmLpid, shmNattch=$shmNattch, reserved1=$reserved1, reserved2=$reserved2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 48L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("reserved1", 8L, 8L),
                            FieldSpec("reserved2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.I32).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 84L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.shmCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + 80L, value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 84L, value.shmLpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.reserved1)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.reserved2)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<LongArray> = NativeHandleTypeLayout(),
) {
    public var priv: LongArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: LongArray, fieldLayout: TypeLayout<LongArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 16L)), AlignedTypeLayout(fieldLayout, 16L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: LongArray, fieldLayout: TypeLayout<LongArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<LongArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.longArray(4), 16L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
