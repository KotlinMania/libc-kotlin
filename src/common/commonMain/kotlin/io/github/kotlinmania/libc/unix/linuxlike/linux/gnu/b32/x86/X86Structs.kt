@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.x86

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

    override fun toString(): String = "Sigaction(saSigaction=$saSigaction, saMask=$saMask, saFlags=$saFlags, saRestorer=$saRestorer)"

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
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare)

    override fun toString(): String = "Statfs(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fFrsize=$fFrsize, fFlags=$fFlags, fSpare=$fSpare)"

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
) {
    public open fun clone(): Flock64 = Flock64(lType, lWhence, lStart, lLen, lPid)

    override fun toString(): String = "Flock64(lType=$lType, lWhence=$lWhence, lStart=$lStart, lLen=$lLen, lPid=$lPid)"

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

        public fun typeLayout(): StructTypeLayout<Flock64> = TYPE_LAYOUT
    }
}

public open class LibcFpreg(
    public var significand: UShortArray,
    public var exponent: UShort,
) {
    public open fun clone(): LibcFpreg = LibcFpreg(significand, exponent)

    override fun toString(): String = "LibcFpreg(significand=$significand, exponent=$exponent)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpreg",
                    fields =
                        listOf(
                            FieldSpec("significand", 8L, 2L),
                            FieldSpec("exponent", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpreg(
                        (PrimitiveArrayLayouts.uShortArray(4)).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uShortArray(4)).writeNative(addr, value.significand)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.exponent)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpreg> = TYPE_LAYOUT
    }
}

public open class LibcFpstate(
    public var cw: CUlong,
    public var sw: CUlong,
    public var tag: CUlong,
    public var ipoff: CUlong,
    public var cssel: CUlong,
    public var dataoff: CUlong,
    public var datasel: CUlong,
    public var st: List<LibcFpreg>,
    public var status: CUlong,
) {
    public open fun clone(): LibcFpstate = LibcFpstate(cw, sw, tag, ipoff, cssel, dataoff, datasel, st, status)

    override fun toString(): String = "LibcFpstate(cw=$cw, sw=$sw, tag=$tag, ipoff=$ipoff, cssel=$cssel, dataoff=$dataoff, datasel=$datasel, st=$st, status=$status)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpstate> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpstate",
                    fields =
                        listOf(
                            FieldSpec("cw", 8L, 8L),
                            FieldSpec("sw", 8L, 8L),
                            FieldSpec("tag", 8L, 8L),
                            FieldSpec("ipoff", 8L, 8L),
                            FieldSpec("cssel", 8L, 8L),
                            FieldSpec("dataoff", 8L, 8L),
                            FieldSpec("datasel", 8L, 8L),
                            FieldSpec("st", 80L, 2L),
                            FieldSpec("status", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpstate(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (fixedListTypeLayout(LibcFpreg.typeLayout(), 8)).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.cw)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.sw)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.tag)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ipoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.cssel)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.dataoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.datasel)
                    (fixedListTypeLayout(LibcFpreg.typeLayout(), 8)).writeNative(addr + 56L, value.st)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.status)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpstate> = TYPE_LAYOUT
    }
}

public open class UserFpregsStruct(
    public var cwd: CLong,
    public var swd: CLong,
    public var twd: CLong,
    public var fip: CLong,
    public var fcs: CLong,
    public var foo: CLong,
    public var fos: CLong,
    public var stSpace: LongArray,
) {
    public open fun clone(): UserFpregsStruct = UserFpregsStruct(cwd, swd, twd, fip, fcs, foo, fos, stSpace)

    override fun toString(): String = "UserFpregsStruct(cwd=$cwd, swd=$swd, twd=$twd, fip=$fip, fcs=$fcs, foo=$foo, fos=$fos, stSpace=$stSpace)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserFpregsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserFpregsStruct",
                    fields =
                        listOf(
                            FieldSpec("cwd", 8L, 8L),
                            FieldSpec("swd", 8L, 8L),
                            FieldSpec("twd", 8L, 8L),
                            FieldSpec("fip", 8L, 8L),
                            FieldSpec("fcs", 8L, 8L),
                            FieldSpec("foo", 8L, 8L),
                            FieldSpec("fos", 8L, 8L),
                            FieldSpec("stSpace", 160L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserFpregsStruct(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveArrayLayouts.longArray(20)).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.cwd)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.swd)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.twd)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.fip)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.fcs)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.foo)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.fos)
                    (PrimitiveArrayLayouts.longArray(20)).writeNative(addr + 56L, value.stSpace)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserFpregsStruct> = TYPE_LAYOUT
    }
}

public open class UserRegsStruct(
    public var ebx: CLong,
    public var ecx: CLong,
    public var edx: CLong,
    public var esi: CLong,
    public var edi: CLong,
    public var ebp: CLong,
    public var eax: CLong,
    public var xds: CLong,
    public var xes: CLong,
    public var xfs: CLong,
    public var xgs: CLong,
    public var origEax: CLong,
    public var eip: CLong,
    public var xcs: CLong,
    public var eflags: CLong,
    public var esp: CLong,
    public var xss: CLong,
) {
    public open fun clone(): UserRegsStruct = UserRegsStruct(ebx, ecx, edx, esi, edi, ebp, eax, xds, xes, xfs, xgs, origEax, eip, xcs, eflags, esp, xss)

    override fun toString(): String = "UserRegsStruct(ebx=$ebx, ecx=$ecx, edx=$edx, esi=$esi, edi=$edi, ebp=$ebp, eax=$eax, xds=$xds, xes=$xes, xfs=$xfs, xgs=$xgs, origEax=$origEax, eip=$eip, xcs=$xcs, eflags=$eflags, esp=$esp, xss=$xss)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserRegsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserRegsStruct",
                    fields =
                        listOf(
                            FieldSpec("ebx", 8L, 8L),
                            FieldSpec("ecx", 8L, 8L),
                            FieldSpec("edx", 8L, 8L),
                            FieldSpec("esi", 8L, 8L),
                            FieldSpec("edi", 8L, 8L),
                            FieldSpec("ebp", 8L, 8L),
                            FieldSpec("eax", 8L, 8L),
                            FieldSpec("xds", 8L, 8L),
                            FieldSpec("xes", 8L, 8L),
                            FieldSpec("xfs", 8L, 8L),
                            FieldSpec("xgs", 8L, 8L),
                            FieldSpec("origEax", 8L, 8L),
                            FieldSpec("eip", 8L, 8L),
                            FieldSpec("xcs", 8L, 8L),
                            FieldSpec("eflags", 8L, 8L),
                            FieldSpec("esp", 8L, 8L),
                            FieldSpec("xss", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserRegsStruct(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.ebx)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ecx)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.edx)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.esi)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.edi)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.ebp)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.eax)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.xds)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.xes)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.xfs)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.xgs)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.origEax)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.eip)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.xcs)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.eflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.esp)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.xss)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserRegsStruct> = TYPE_LAYOUT
    }
}

public open class User internal constructor(
    public var regs: UserRegsStruct,
    public var uFpvalid: CInt,
    public var i387: UserFpregsStruct,
    public var uTsize: CUlong,
    public var uDsize: CUlong,
    public var uSsize: CUlong,
    public var startCode: CUlong,
    public var startStack: CUlong,
    public var signal: CLong,
    public var reserved: CInt,
    uAr0CtorArg: MutPtr,
    uFpstateCtorArg: MutPtr,
    public var magic: CUlong,
    public var uComm: UByteArray,
    public var uDebugreg: IntArray,
) {
    public var uAr0: MutPtr = uAr0CtorArg
        internal set

    public var uFpstate: MutPtr = uFpstateCtorArg
        internal set

    public open fun clone(): User = User(regs, uFpvalid, i387, uTsize, uDsize, uSsize, startCode, startStack, signal, reserved, uAr0, uFpstate, magic, uComm, uDebugreg)

    override fun toString(): String = "User(regs=$regs, uFpvalid=$uFpvalid, i387=$i387, uTsize=$uTsize, uDsize=$uDsize, uSsize=$uSsize, startCode=$startCode, startStack=$startStack, signal=$signal, reserved=$reserved, uAr0=$uAr0, uFpstate=$uFpstate, magic=$magic, uComm=$uComm, uDebugreg=$uDebugreg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<User> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "User",
                    fields =
                        listOf(
                            FieldSpec("regs", 136L, 8L),
                            FieldSpec("uFpvalid", 4L, 4L),
                            FieldSpec("i387", 216L, 8L),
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
                            FieldSpec("uDebugreg", 32L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    User(
                        (UserRegsStruct.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 136L),
                        (UserFpregsStruct.typeLayout()).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 360L),
                        (PrimitiveLayouts.U64).readNative(addr + 368L),
                        (PrimitiveLayouts.U64).readNative(addr + 376L),
                        (PrimitiveLayouts.U64).readNative(addr + 384L),
                        (PrimitiveLayouts.U64).readNative(addr + 392L),
                        (PrimitiveLayouts.I64).readNative(addr + 400L),
                        (PrimitiveLayouts.I32).readNative(addr + 408L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 416L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 424L),
                        (PrimitiveLayouts.U64).readNative(addr + 432L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 440L),
                        (PrimitiveArrayLayouts.intArray(8)).readNative(addr + 472L),
                    )
                },
                { addr, value ->
                    (UserRegsStruct.typeLayout()).writeNative(addr, value.regs)
                    (PrimitiveLayouts.I32).writeNative(addr + 136L, value.uFpvalid)
                    (UserFpregsStruct.typeLayout()).writeNative(addr + 144L, value.i387)
                    (PrimitiveLayouts.U64).writeNative(addr + 360L, value.uTsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 368L, value.uDsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 376L, value.uSsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 384L, value.startCode)
                    (PrimitiveLayouts.U64).writeNative(addr + 392L, value.startStack)
                    (PrimitiveLayouts.I64).writeNative(addr + 400L, value.signal)
                    (PrimitiveLayouts.I32).writeNative(addr + 408L, value.reserved)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 416L, value.uAr0)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 424L, value.uFpstate)
                    (PrimitiveLayouts.U64).writeNative(addr + 432L, value.magic)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 440L, value.uComm)
                    (PrimitiveArrayLayouts.intArray(8)).writeNative(addr + 472L, value.uDebugreg)
                },
            )

        public fun typeLayout(): StructTypeLayout<User> = TYPE_LAYOUT

        public operator fun invoke(
            regs: UserRegsStruct,
            uFpvalid: CInt,
            i387: UserFpregsStruct,
            uTsize: CUlong,
            uDsize: CUlong,
            uSsize: CUlong,
            startCode: CUlong,
            startStack: CUlong,
            signal: CLong,
            reserved: CInt,
            uAr0: MutPtr,
            uFpstate: MutPtr,
            magic: CUlong,
            uComm: UByteArray,
            uDebugreg: IntArray,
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
    public var gregs: IntArray,
    fpregsCtorArg: MutPtr,
    public var oldmask: CUlong,
    public var cr2: CUlong,
) {
    public var fpregs: MutPtr = fpregsCtorArg
        internal set

    public open fun clone(): McontextT = McontextT(gregs, fpregs, oldmask, cr2)

    override fun toString(): String = "McontextT(gregs=$gregs, fpregs=$fpregs, oldmask=$oldmask, cr2=$cr2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", 76L, 4L),
                            FieldSpec("fpregs", 8L, 8L),
                            FieldSpec("oldmask", 8L, 8L),
                            FieldSpec("cr2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveArrayLayouts.intArray(19)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(19)).writeNative(addr, value.gregs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 80L, value.fpregs)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.oldmask)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.cr2)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT

        public operator fun invoke(
            gregs: IntArray,
            fpregs: MutPtr,
            oldmask: CUlong,
            cr2: CUlong,
        ): McontextT =
            McontextT(
                gregs = gregs,
                fpregsCtorArg = fpregs,
                oldmask = oldmask,
                cr2 = cr2,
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
    public var unused1: CUlong,
    public var unused2: CUlong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, uid, gid, cuid, cgid, mode, pad1, seq, pad2, unused1, unused2)

    override fun toString(): String = "IpcPerm(key=$key, uid=$uid, gid=$gid, cuid=$cuid, cgid=$cgid, mode=$mode, pad1=$pad1, seq=$seq, pad2=$pad2, unused1=$unused1, unused2=$unused2)"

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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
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
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.mode)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.pad1)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.seq)
                    (PrimitiveLayouts.U16).writeNative(addr + 26L, value.pad2)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.unused1)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.unused2)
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

    override fun toString(): String = "Stat64(stDev=$stDev, pad1=$pad1, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, pad2=$pad2, stSize=$stSize, stBlksize=$stBlksize, stBlocks=$stBlocks, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, atimePad=$atimePad, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, mtimePad=$mtimePad, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, ctimePad=$ctimePad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat64",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("stIno", 8L, 8L),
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
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("atimePad", 4L, 4L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("mtimePad", 4L, 4L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("ctimePad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I32).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.I32).readNative(addr + 144L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.pad2)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 64L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stAtimeNsec)
                    (PrimitiveLayouts.I32).writeNative(addr + 96L, value.atimePad)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stMtimeNsec)
                    (PrimitiveLayouts.I32).writeNative(addr + 120L, value.mtimePad)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.stCtimeNsec)
                    (PrimitiveLayouts.I32).writeNative(addr + 144L, value.ctimePad)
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
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare)

    override fun toString(): String = "Statfs64(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fFrsize=$fFrsize, fFlags=$fFlags, fSpare=$fSpare)"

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
    public var fSpare: IntArray,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fUnused, fFlag, fNamemax, fSpare)

    override fun toString(): String = "Statvfs64(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fUnused=$fUnused, fFlag=$fFlag, fNamemax=$fNamemax, fSpare=$fSpare)"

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
                            FieldSpec("fUnused", 4L, 4L),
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
                        (PrimitiveLayouts.I32).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 96L),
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
                    (PrimitiveLayouts.I32).writeNative(addr + 72L, value.fUnused)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.fNamemax)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 96L, value.fSpare)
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

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmAtime=$shmAtime, unused1=$unused1, shmDtime=$shmDtime, unused2=$unused2, shmCtime=$shmCtime, unused3=$unused3, shmCpid=$shmCpid, shmLpid=$shmLpid, shmNattch=$shmNattch, unused4=$unused4, unused5=$unused5)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 48L, 8L),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("unused3", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 108L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shmSegsz)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.shmAtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.shmDtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.unused2)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.shmCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.unused3)
                    (PrimitiveLayouts.I32).writeNative(addr + 104L, value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 108L, value.shmLpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.unused4)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.unused5)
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

    override fun toString(): String = "MsqidDs(msgPerm=$msgPerm, msgStime=$msgStime, glibcReserved1=$glibcReserved1, msgRtime=$msgRtime, glibcReserved2=$glibcReserved2, msgCtime=$msgCtime, glibcReserved3=$glibcReserved3, msgCbytes=$msgCbytes, msgQnum=$msgQnum, msgQbytes=$msgQbytes, msgLspid=$msgLspid, msgLrpid=$msgLrpid, glibcReserved4=$glibcReserved4, glibcReserved5=$glibcReserved5)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", 48L, 8L),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("glibcReserved1", 8L, 8L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("glibcReserved2", 8L, 8L),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("glibcReserved3", 8L, 8L),
                            FieldSpec("msgCbytes", 8L, 8L),
                            FieldSpec("msgQnum", 8L, 8L),
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("glibcReserved4", 8L, 8L),
                            FieldSpec("glibcReserved5", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.I32).readNative(addr + 120L),
                        (PrimitiveLayouts.I32).readNative(addr + 124L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.msgPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.msgStime)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.glibcReserved1)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.msgRtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.glibcReserved2)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.msgCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.glibcReserved3)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.msgCbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + 120L, value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + 124L, value.msgLrpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.glibcReserved4)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.glibcReserved5)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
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

public open class UserFpxregsStruct(
    public var cwd: CUshort,
    public var swd: CUshort,
    public var twd: CUshort,
    public var fop: CUshort,
    public var fip: CLong,
    public var fcs: CLong,
    public var foo: CLong,
    public var fos: CLong,
    public var mxcsr: CLong,
    public var reserved: CLong,
    public var stSpace: LongArray,
    public var xmmSpace: LongArray,
    public var padding: LongArray,
) {
    public open fun clone(): UserFpxregsStruct = UserFpxregsStruct(cwd, swd, twd, fop, fip, fcs, foo, fos, mxcsr, reserved, stSpace, xmmSpace, padding)

    override fun toString(): String = "UserFpxregsStruct(cwd=$cwd, swd=$swd, twd=$twd, fop=$fop, fip=$fip, fcs=$fcs, foo=$foo, fos=$fos, mxcsr=$mxcsr, reserved=$reserved, stSpace=$stSpace, xmmSpace=$xmmSpace, padding=$padding)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserFpxregsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserFpxregsStruct",
                    fields =
                        listOf(
                            FieldSpec("cwd", 2L, 2L),
                            FieldSpec("swd", 2L, 2L),
                            FieldSpec("twd", 2L, 2L),
                            FieldSpec("fop", 2L, 2L),
                            FieldSpec("fip", 8L, 8L),
                            FieldSpec("fcs", 8L, 8L),
                            FieldSpec("foo", 8L, 8L),
                            FieldSpec("fos", 8L, 8L),
                            FieldSpec("mxcsr", 8L, 8L),
                            FieldSpec("reserved", 8L, 8L),
                            FieldSpec("stSpace", 256L, 8L),
                            FieldSpec("xmmSpace", 256L, 8L),
                            FieldSpec("padding", 448L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserFpxregsStruct(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveArrayLayouts.longArray(32)).readNative(addr + 56L),
                        (PrimitiveArrayLayouts.longArray(32)).readNative(addr + 312L),
                        (PrimitiveArrayLayouts.longArray(56)).readNative(addr + 568L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.cwd)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.swd)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.twd)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.fop)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fip)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.fcs)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.foo)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.fos)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.mxcsr)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.reserved)
                    (PrimitiveArrayLayouts.longArray(32)).writeNative(addr + 56L, value.stSpace)
                    (PrimitiveArrayLayouts.longArray(32)).writeNative(addr + 312L, value.xmmSpace)
                    (PrimitiveArrayLayouts.longArray(56)).writeNative(addr + 568L, value.padding)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserFpxregsStruct> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmask: SigsetT,
    public var private: UByteArray,
    public var ssp: ULongArray,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack, ucMcontext, ucSigmask, private, ssp)

    override fun toString(): String = "UcontextT(ucFlags=$ucFlags, ucLink=$ucLink, ucStack=$ucStack, ucMcontext=$ucMcontext, ucSigmask=$ucSigmask, private=$private, ssp=$ssp)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucFlags", 8L, 8L),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucStack", 24L, 8L),
                            FieldSpec("ucMcontext", 104L, 8L),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("private", 112L, 1L),
                            FieldSpec("ssp", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (StackT.typeLayout()).readNative(addr + 16L),
                        (McontextT.typeLayout()).readNative(addr + 40L),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (PrimitiveArrayLayouts.uByteArray(112)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private")),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssp")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ucFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + 16L, value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + 40L, value.ucMcontext)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (PrimitiveArrayLayouts.uByteArray(112)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private"), value.private)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssp"), value.ssp)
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
            ssp: ULongArray,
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
    public val fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout(),
) {
    public var priv: DoubleArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 16L)), AlignedTypeLayout(fieldLayout, 16L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(6), 16L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
