@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// Standard C library types
// Division result types and structures
public open class DivT(
    public var quot: CInt,
    public var rem: CInt,
) {
    public open fun clone(): DivT = DivT(quot, rem)

    override fun toString(): String = "DivT(quot=$quot, rem=$rem)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DivT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DivT",
                    fields =
                        listOf(
                            FieldSpec("quot", 4L, 4L),
                            FieldSpec("rem", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DivT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.quot)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.rem)
                },
            )

        public fun typeLayout(): StructTypeLayout<DivT> = TYPE_LAYOUT
    }
}

public open class LdivT(
    public var quot: CLong,
    public var rem: CLong,
) {
    public open fun clone(): LdivT = LdivT(quot, rem)

    override fun toString(): String = "LdivT(quot=$quot, rem=$rem)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LdivT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LdivT",
                    fields =
                        listOf(
                            FieldSpec("quot", 8L, 8L),
                            FieldSpec("rem", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LdivT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.quot)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.rem)
                },
            )

        public fun typeLayout(): StructTypeLayout<LdivT> = TYPE_LAYOUT
    }
}

public open class LldivT(
    public var quot: CLonglong,
    public var rem: CLonglong,
) {
    public open fun clone(): LldivT = LldivT(quot, rem)

    override fun toString(): String = "LldivT(quot=$quot, rem=$rem)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LldivT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LldivT",
                    fields =
                        listOf(
                            FieldSpec("quot", 8L, 8L),
                            FieldSpec("rem", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LldivT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.quot)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.rem)
                },
            )

        public fun typeLayout(): StructTypeLayout<LldivT> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stAtime: TimeT,
    public var stMtime: TimeT,
    public var stCtime: TimeT,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stRdev, stSize, stAtime, stMtime, stCtime)

    override fun toString(): String = "Stat(stDev=$stDev, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stRdev=$stRdev, stSize=$stSize, stAtime=$stAtime, stMtime=$stMtime, stCtime=$stCtime)"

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
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stNlink)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stCtime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Tm(
    public var tmSec: CInt,
    public var tmMin: CInt,
    public var tmHour: CInt,
    public var tmMday: CInt,
    public var tmMon: CInt,
    public var tmYear: CInt,
    public var tmWday: CInt,
    public var tmYday: CInt,
    public var tmIsdst: CInt,
) {
    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst)

    override fun toString(): String = "Tm(tmSec=$tmSec, tmMin=$tmMin, tmHour=$tmHour, tmMday=$tmMday, tmMon=$tmMon, tmYear=$tmYear, tmWday=$tmWday, tmYday=$tmYday, tmIsdst=$tmIsdst)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tm",
                    fields =
                        listOf(
                            FieldSpec("tmSec", 4L, 4L),
                            FieldSpec("tmMin", 4L, 4L),
                            FieldSpec("tmHour", 4L, 4L),
                            FieldSpec("tmMday", 4L, 4L),
                            FieldSpec("tmMon", 4L, 4L),
                            FieldSpec("tmYear", 4L, 4L),
                            FieldSpec("tmWday", 4L, 4L),
                            FieldSpec("tmYday", 4L, 4L),
                            FieldSpec("tmIsdst", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tm(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tmSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tmMin)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.tmHour)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.tmMday)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.tmMon)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.tmYear)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.tmWday)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.tmYday)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.tmIsdst)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT
    }
}

public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: CLong,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec)

    override fun toString(): String = "Timespec(tvSec=$tvSec, tvNsec=$tvNsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

public open class Timeval(
    public var tvSec: TimeT,
    public var tvUsec: SusecondsT,
) {
    public open fun clone(): Timeval = Timeval(tvSec, tvUsec)

    override fun toString(): String = "Timeval(tvSec=$tvSec, tvUsec=$tvUsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvUsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timeval> = TYPE_LAYOUT
    }
}

public open class Itimerspec(
    public var itInterval: Timespec,
    public var itValue: Timespec,
) {
    public open fun clone(): Itimerspec = Itimerspec(itInterval, itValue)

    override fun toString(): String = "Itimerspec(itInterval=$itInterval, itValue=$itValue)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerspec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerspec",
                    fields =
                        listOf(
                            FieldSpec("itInterval", 16L, 8L),
                            FieldSpec("itValue", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerspec(
                        (Timespec.typeLayout()).readNative(addr),
                        (Timespec.typeLayout()).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr, value.itInterval)
                    (Timespec.typeLayout()).writeNative(addr + 16L, value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerspec> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dIno: CLong,
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dIno, dName)

    override fun toString(): String = "Dirent(dIno=$dIno, dName=$dName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dName", 255L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(255)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.dIno)
                    (PrimitiveArrayLayouts.uByteArray(255)).writeNative(addr + 8L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class DIR(
    public var index: CInt,
    public var entry: Dirent,
) {
    public open fun clone(): DIR = DIR(index, entry)

    override fun toString(): String = "DIR(index=$index, entry=$entry)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DIR> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DIR",
                    fields =
                        listOf(
                            FieldSpec("index", 4L, 4L),
                            FieldSpec("entry", 264L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DIR(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (Dirent.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.index)
                    (Dirent.typeLayout()).writeNative(addr + 8L, value.entry)
                },
            )

        public fun typeLayout(): StructTypeLayout<DIR> = TYPE_LAYOUT
    }
}

// Terminal I/O structure (for compatibility, limited support on QuRT)
public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: UByteArray,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc, cIspeed, cOspeed)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cCc=$cCc, cIspeed=$cIspeed, cOspeed=$cOspeed)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Termios> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Termios",
                    fields =
                        listOf(
                            FieldSpec("cIflag", 4L, 4L),
                            FieldSpec("cOflag", 4L, 4L),
                            FieldSpec("cCflag", 4L, 4L),
                            FieldSpec("cLflag", 4L, 4L),
                            FieldSpec("cCc", 32L, 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 16L, value.cCc)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.cIspeed)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

// Resource limit structures (for compatibility, limited support on QuRT)
public open class Rlimit(
    public var rlimCur: RlimT,
    public var rlimMax: RlimT,
) {
    public open fun clone(): Rlimit = Rlimit(rlimCur, rlimMax)

    override fun toString(): String = "Rlimit(rlimCur=$rlimCur, rlimMax=$rlimMax)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rlimit> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rlimit",
                    fields =
                        listOf(
                            FieldSpec("rlimCur", 8L, 8L),
                            FieldSpec("rlimMax", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rlimit(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rlimMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rlimit> = TYPE_LAYOUT
    }
}

public open class Rusage(
    public var ruUtime: Timeval,
    public var ruStime: Timeval,
    public var ruMaxrss: CLong,
    public var ruIxrss: CLong,
    public var ruIdrss: CLong,
    public var ruIsrss: CLong,
    public var ruMinflt: CLong,
    public var ruMajflt: CLong,
    public var ruNswap: CLong,
    public var ruInblock: CLong,
    public var ruOublock: CLong,
    public var ruMsgsnd: CLong,
    public var ruMsgrcv: CLong,
    public var ruNsignals: CLong,
    public var ruNvcsw: CLong,
    public var ruNivcsw: CLong,
) {
    public open fun clone(): Rusage = Rusage(ruUtime, ruStime, ruMaxrss, ruIxrss, ruIdrss, ruIsrss, ruMinflt, ruMajflt, ruNswap, ruInblock, ruOublock, ruMsgsnd, ruMsgrcv, ruNsignals, ruNvcsw, ruNivcsw)

    override fun toString(): String = "Rusage(ruUtime=$ruUtime, ruStime=$ruStime, ruMaxrss=$ruMaxrss, ruIxrss=$ruIxrss, ruIdrss=$ruIdrss, ruIsrss=$ruIsrss, ruMinflt=$ruMinflt, ruMajflt=$ruMajflt, ruNswap=$ruNswap, ruInblock=$ruInblock, ruOublock=$ruOublock, ruMsgsnd=$ruMsgsnd, ruMsgrcv=$ruMsgrcv, ruNsignals=$ruNsignals, ruNvcsw=$ruNvcsw, ruNivcsw=$ruNivcsw)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rusage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rusage",
                    fields =
                        listOf(
                            FieldSpec("ruUtime", 16L, 8L),
                            FieldSpec("ruStime", 16L, 8L),
                            FieldSpec("ruMaxrss", 8L, 8L),
                            FieldSpec("ruIxrss", 8L, 8L),
                            FieldSpec("ruIdrss", 8L, 8L),
                            FieldSpec("ruIsrss", 8L, 8L),
                            FieldSpec("ruMinflt", 8L, 8L),
                            FieldSpec("ruMajflt", 8L, 8L),
                            FieldSpec("ruNswap", 8L, 8L),
                            FieldSpec("ruInblock", 8L, 8L),
                            FieldSpec("ruOublock", 8L, 8L),
                            FieldSpec("ruMsgsnd", 8L, 8L),
                            FieldSpec("ruMsgrcv", 8L, 8L),
                            FieldSpec("ruNsignals", 8L, 8L),
                            FieldSpec("ruNvcsw", 8L, 8L),
                            FieldSpec("ruNivcsw", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rusage(
                        (Timeval.typeLayout()).readNative(addr),
                        (Timeval.typeLayout()).readNative(addr + 16L),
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
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr, value.ruUtime)
                    (Timeval.typeLayout()).writeNative(addr + 16L, value.ruStime)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.ruMaxrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.ruIxrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.ruIdrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.ruIsrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.ruMinflt)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.ruMajflt)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.ruNswap)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.ruInblock)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.ruOublock)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.ruMsgsnd)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.ruMsgrcv)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.ruNsignals)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.ruNvcsw)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.ruNivcsw)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rusage> = TYPE_LAYOUT
    }
}

// File lock structure (for compatibility)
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
