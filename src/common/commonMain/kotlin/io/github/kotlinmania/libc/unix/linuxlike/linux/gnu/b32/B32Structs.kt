@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Timeval
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.csky.IpcPerm
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

public open class Stat(
    public var stDev: DevT,
    public var pad1: CUint,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var pad2: CUint,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var atimePad: CInt,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var mtimePad: CInt,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var ctimePad: CInt,
    public var glibcReserved4: CLong,
    public var glibcReserved5: CLong,
) {
    public open fun clone(): Stat = Stat(stDev, pad1, stIno, stMode, stNlink, stUid, stGid, stRdev, pad2, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, atimePad, stMtime, stMtimeNsec, mtimePad, stCtime, stCtimeNsec, ctimePad, glibcReserved4, glibcReserved5)

    override fun toString(): String = "Stat(stDev=$stDev, pad1=$pad1, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, pad2=$pad2, stSize=$stSize, stBlksize=$stBlksize, stBlocks=$stBlocks, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, atimePad=$atimePad, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, mtimePad=$mtimePad, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, ctimePad=$ctimePad, glibcReserved4=$glibcReserved4, glibcReserved5=$glibcReserved5)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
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
                            FieldSpec("glibcReserved4", 8L, 8L),
                            FieldSpec("glibcReserved5", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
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
                        (PrimitiveLayouts.I64).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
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
                    (PrimitiveLayouts.I64).writeNative(addr + 152L, value.glibcReserved4)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.glibcReserved5)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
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
    public var fUnused: CInt,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: IntArray,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fUnused, fFlag, fNamemax, fSpare)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fUnused=$fUnused, fFlag=$fFlag, fNamemax=$fNamemax, fSpare=$fSpare)"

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
                            FieldSpec("fUnused", 4L, 4L),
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

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var size: UIntArray,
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
                            FieldSpec("size", 36L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.uIntArray(9)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(9)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class SigsetT(
    public var value: ULongArray,
) {
    public open fun clone(): SigsetT = SigsetT(value)

    override fun toString(): String = "SigsetT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", 256L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Sysinfo(
    public var uptime: CLong,
    public var loads: ULongArray,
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
    public var f: UByteArray,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads, totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, f)

    override fun toString(): String = "Sysinfo(uptime=$uptime, loads=$loads, totalram=$totalram, freeram=$freeram, sharedram=$sharedram, bufferram=$bufferram, totalswap=$totalswap, freeswap=$freeswap, procs=$procs, pad=$pad, totalhigh=$totalhigh, freehigh=$freehigh, memUnit=$memUnit, f=$f)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysinfo",
                    fields =
                        listOf(
                            FieldSpec("uptime", 8L, 8L),
                            FieldSpec("loads", 24L, 8L),
                            FieldSpec("totalram", 8L, 8L),
                            FieldSpec("freeram", 8L, 8L),
                            FieldSpec("sharedram", 8L, 8L),
                            FieldSpec("bufferram", 8L, 8L),
                            FieldSpec("totalswap", 8L, 8L),
                            FieldSpec("freeswap", 8L, 8L),
                            FieldSpec("procs", 2L, 2L),
                            FieldSpec("pad", 2L, 2L),
                            FieldSpec("totalhigh", 8L, 8L),
                            FieldSpec("freehigh", 8L, 8L),
                            FieldSpec("memUnit", 4L, 4L),
                            FieldSpec("f", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uLongArray(3)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U16).readNative(addr + 80L),
                        (PrimitiveLayouts.U16).readNative(addr + 82L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 108L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.uptime)
                    (PrimitiveArrayLayouts.uLongArray(3)).writeNative(addr + 8L, value.loads)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.totalram)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.freeram)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.sharedram)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.bufferram)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.totalswap)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.freeswap)
                    (PrimitiveLayouts.U16).writeNative(addr + 80L, value.procs)
                    (PrimitiveLayouts.U16).writeNative(addr + 82L, value.pad)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.totalhigh)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.freehigh)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.memUnit)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 108L, value.f)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
    }
}

public open class SemidDs(
    public var semPerm: IpcPerm,
    public var semOtime: TimeT,
    public var reserved: SyscallUlongT,
    public var semCtime: TimeT,
    public var reserved2: SyscallUlongT,
    public var semNsems: SyscallUlongT,
    public var glibcReserved3: SyscallUlongT,
    public var glibcReserved4: SyscallUlongT,
) {
    public open fun clone(): SemidDs = SemidDs(semPerm, semOtime, reserved, semCtime, reserved2, semNsems, glibcReserved3, glibcReserved4)

    override fun toString(): String = "SemidDs(semPerm=$semPerm, semOtime=$semOtime, reserved=$reserved, semCtime=$semCtime, reserved2=$reserved2, semNsems=$semNsems, glibcReserved3=$glibcReserved3, glibcReserved4=$glibcReserved4)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemidDs",
                    fields =
                        listOf(
                            FieldSpec("semPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("semOtime", 8L, 8L),
                            FieldSpec("reserved", 8L, 8L),
                            FieldSpec("semCtime", 8L, 8L),
                            FieldSpec("reserved2", 8L, 8L),
                            FieldSpec("semNsems", 8L, 8L),
                            FieldSpec("glibcReserved3", 8L, 8L),
                            FieldSpec("glibcReserved4", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm"), value.semPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime"), value.semOtime)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime"), value.semCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2"), value.reserved2)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems"), value.semNsems)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3"), value.glibcReserved3)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4"), value.glibcReserved4)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemidDs> = TYPE_LAYOUT
    }
}

public open class Timex(
    public var modes: CUint,
    public var pad1: CInt,
    public var offset: CLonglong,
    public var freq: CLonglong,
    public var maxerror: CLonglong,
    public var esterror: CLonglong,
    public var status: CInt,
    public var pad2: CInt,
    public var constant: CLonglong,
    public var precision: CLonglong,
    public var tolerance: CLonglong,
    public var time: Timeval,
    public var tick: CLonglong,
    public var ppsfreq: CLonglong,
    public var jitter: CLonglong,
    public var shift: CInt,
    public var pad3: CInt,
    public var stabil: CLonglong,
    public var jitcnt: CLonglong,
    public var calcnt: CLonglong,
    public var errcnt: CLonglong,
    public var stbcnt: CLonglong,
    public var tai: CInt,
    public var unused1: Int,
    public var unused2: Int,
    public var unused3: Int,
    public var unused4: Int,
    public var unused5: Int,
    public var unused6: Int,
    public var unused7: Int,
    public var unused8: Int,
    public var unused9: Int,
    public var unused10: Int,
    public var unused11: Int,
) {
    public open fun clone(): Timex = Timex(modes, pad1, offset, freq, maxerror, esterror, status, pad2, constant, precision, tolerance, time, tick, ppsfreq, jitter, shift, pad3, stabil, jitcnt, calcnt, errcnt, stbcnt, tai, unused1, unused2, unused3, unused4, unused5, unused6, unused7, unused8, unused9, unused10, unused11)

    override fun toString(): String = "Timex(modes=$modes, pad1=$pad1, offset=$offset, freq=$freq, maxerror=$maxerror, esterror=$esterror, status=$status, pad2=$pad2, constant=$constant, precision=$precision, tolerance=$tolerance, time=$time, tick=$tick, ppsfreq=$ppsfreq, jitter=$jitter, shift=$shift, pad3=$pad3, stabil=$stabil, jitcnt=$jitcnt, calcnt=$calcnt, errcnt=$errcnt, stbcnt=$stbcnt, tai=$tai, unused1=$unused1, unused2=$unused2, unused3=$unused3, unused4=$unused4, unused5=$unused5, unused6=$unused6, unused7=$unused7, unused8=$unused8, unused9=$unused9, unused10=$unused10, unused11=$unused11)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timex",
                    fields =
                        listOf(
                            FieldSpec("modes", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("offset", 8L, 8L),
                            FieldSpec("freq", 8L, 8L),
                            FieldSpec("maxerror", 8L, 8L),
                            FieldSpec("esterror", 8L, 8L),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("pad2", 4L, 4L),
                            FieldSpec("constant", 8L, 8L),
                            FieldSpec("precision", 8L, 8L),
                            FieldSpec("tolerance", 8L, 8L),
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("tick", 8L, 8L),
                            FieldSpec("ppsfreq", 8L, 8L),
                            FieldSpec("jitter", 8L, 8L),
                            FieldSpec("shift", 4L, 4L),
                            FieldSpec("pad3", 4L, 4L),
                            FieldSpec("stabil", 8L, 8L),
                            FieldSpec("jitcnt", 8L, 8L),
                            FieldSpec("calcnt", 8L, 8L),
                            FieldSpec("errcnt", 8L, 8L),
                            FieldSpec("stbcnt", 8L, 8L),
                            FieldSpec("tai", 4L, 4L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("unused3", 4L, 4L),
                            FieldSpec("unused4", 4L, 4L),
                            FieldSpec("unused5", 4L, 4L),
                            FieldSpec("unused6", 4L, 4L),
                            FieldSpec("unused7", 4L, 4L),
                            FieldSpec("unused8", 4L, 4L),
                            FieldSpec("unused9", 4L, 4L),
                            FieldSpec("unused10", 4L, 4L),
                            FieldSpec("unused11", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timex(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad3")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused8")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused9")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused10")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused11")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.modes)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.pad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.offset)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.freq)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.maxerror)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.esterror)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.status)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.pad2)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.constant)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.precision)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.tolerance)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick"), value.tick)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq"), value.ppsfreq)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter"), value.jitter)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift"), value.shift)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad3"), value.pad3)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil"), value.stabil)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt"), value.jitcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt"), value.calcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt"), value.errcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt"), value.stbcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai"), value.tai)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6"), value.unused6)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7"), value.unused7)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused8"), value.unused8)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused9"), value.unused9)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused10"), value.unused10)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused11"), value.unused11)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timex> = TYPE_LAYOUT
    }
}
