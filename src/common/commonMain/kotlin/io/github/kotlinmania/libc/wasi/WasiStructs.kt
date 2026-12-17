@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.wasi

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.Usize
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
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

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

public open class ClockidT internal constructor(
    valueCtorArg: ConstPtr,
) {
    public var value: ConstPtr = valueCtorArg
        internal set

    public var field0: ConstPtr
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): ClockidT = ClockidT(value)

    override fun toString(): String = "clockid_t($value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ClockidT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ClockidT",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 8L),
                        ),
                    repr = ReprKind.TRANSPARENT,
                ),
                { addr ->
                    ClockidT(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<ClockidT> = TYPE_LAYOUT

        public operator fun invoke(
            value: ConstPtr,
        ): ClockidT =
            ClockidT(
                valueCtorArg = value,
            )
    }
}

public open class FposT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16),
) {
    public var data: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(data: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)) : this(allocateNativeCell(data, AlignedTypeLayout(fieldLayout, 8L)), AlignedTypeLayout(fieldLayout, 8L))

    public fun pointerLayout(): TypeLayout<FposT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> FposT(ptr, layout) }, { it.data })

    public open fun clone(): FposT = FposT(data, fieldLayout)

    public companion object {
        public operator fun invoke(data: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)): FposT = FposT(data, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)): FposT = FposT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<FposT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 8L), { ptr, layout -> FposT(ptr, layout) }, { it.data })
    }
}

public open class Tm internal constructor(
    public var tmSec: CInt,
    public var tmMin: CInt,
    public var tmHour: CInt,
    public var tmMday: CInt,
    public var tmMon: CInt,
    public var tmYear: CInt,
    public var tmWday: CInt,
    public var tmYday: CInt,
    public var tmIsdst: CInt,
    public var tmGmtoff: CInt,
    tmZoneCtorArg: ConstPtr,
    public var tmNsec: CInt,
) {
    public var tmZone: ConstPtr = tmZoneCtorArg
        internal set

    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst, tmGmtoff, tmZone, tmNsec)

    override fun toString(): String = "tm { tm_sec: $tmSec, tm_min: $tmMin, tm_hour: $tmHour, tm_mday: $tmMday, tm_mon: $tmMon, tm_year: $tmYear, tm_wday: $tmWday, tm_yday: $tmYday, tm_isdst: $tmIsdst, __tm_gmtoff: $tmGmtoff, __tm_zone: $tmZone, __tm_nsec: $tmNsec }"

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
                            FieldSpec("tmGmtoff", 4L, 4L),
                            FieldSpec("tmZone", 8L, 8L),
                            FieldSpec("tmNsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tm(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 36L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.tmSec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.tmMin)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.tmHour)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.tmMday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.tmMon)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.tmYear)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.tmWday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.tmYday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.tmIsdst)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 36L, value.tmGmtoff)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 40L, value.tmZone)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 48L, value.tmNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT

        public operator fun invoke(
            tmSec: CInt,
            tmMin: CInt,
            tmHour: CInt,
            tmMday: CInt,
            tmMon: CInt,
            tmYear: CInt,
            tmWday: CInt,
            tmYday: CInt,
            tmIsdst: CInt,
            tmGmtoff: CInt,
            tmZone: ConstPtr,
            tmNsec: CInt,
        ): Tm =
            Tm(
                tmSec = tmSec,
                tmMin = tmMin,
                tmHour = tmHour,
                tmMday = tmMday,
                tmMon = tmMon,
                tmYear = tmYear,
                tmWday = tmWday,
                tmYday = tmYday,
                tmIsdst = tmIsdst,
                tmGmtoff = tmGmtoff,
                tmZoneCtorArg = tmZone,
                tmNsec = tmNsec,
            )
    }
}

public open class Timeval(
    public var tvSec: TimeT,
    public var tvUsec: SusecondsT,
) {
    public open fun clone(): Timeval = Timeval(tvSec, tvUsec)

    override fun toString(): String = "timeval { tv_sec: $tvSec, tv_usec: $tvUsec }"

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
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 8L, value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timeval> = TYPE_LAYOUT
    }
}

public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: CLong,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec)

    override fun toString(): String = "timespec { tv_sec: $tvSec, tv_nsec: $tvNsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec"), value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

public open class Tms(
    public var tmsUtime: ClockT,
    public var tmsStime: ClockT,
    public var tmsCutime: ClockT,
    public var tmsCstime: ClockT,
) {
    public open fun clone(): Tms = Tms(tmsUtime, tmsStime, tmsCutime, tmsCstime)

    override fun toString(): String = "tms { tms_utime: $tmsUtime, tms_stime: $tmsStime, tms_cutime: $tmsCutime, tms_cstime: $tmsCstime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tms> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tms",
                    fields =
                        listOf(
                            FieldSpec("tmsUtime", 8L, 8L),
                            FieldSpec("tmsStime", 8L, 8L),
                            FieldSpec("tmsCutime", 8L, 8L),
                            FieldSpec("tmsCstime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tms(
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.tmsUtime)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 8L, value.tmsStime)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 16L, value.tmsCutime)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 24L, value.tmsCstime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tms> = TYPE_LAYOUT
    }
}

public open class Itimerspec(
    public var itInterval: Timespec,
    public var itValue: Timespec,
) {
    public open fun clone(): Itimerspec = Itimerspec(itInterval.clone(), itValue.clone())

    override fun toString(): String = "itimerspec { it_interval: $itInterval, it_value: $itValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerspec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerspec",
                    fields =
                        listOf(
                            FieldSpec("itInterval", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("itValue", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerspec(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval"), value.itInterval)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue"), value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerspec> = TYPE_LAYOUT
    }
}

public open class Iovec internal constructor(
    iovBaseCtorArg: MutPtr,
    public var iovLen: SizeT,
) {
    public var iovBase: MutPtr = iovBaseCtorArg
        internal set

    public open fun clone(): Iovec = Iovec(iovBase, iovLen)

    override fun toString(): String = "iovec { iov_base: $iovBase, iov_len: $iovLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Iovec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Iovec",
                    fields =
                        listOf(
                            FieldSpec("iovBase", 8L, 8L),
                            FieldSpec("iovLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Iovec(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.iovBase)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen"), value.iovLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Iovec> = TYPE_LAYOUT

        public operator fun invoke(
            iovBase: MutPtr,
            iovLen: SizeT,
        ): Iovec =
            Iovec(
                iovBaseCtorArg = iovBase,
                iovLen = iovLen,
            )
    }
}

public open class Lconv internal constructor(
    decimalPointCtorArg: MutPtr,
    thousandsSepCtorArg: MutPtr,
    groupingCtorArg: MutPtr,
    intCurrSymbolCtorArg: MutPtr,
    currencySymbolCtorArg: MutPtr,
    monDecimalPointCtorArg: MutPtr,
    monThousandsSepCtorArg: MutPtr,
    monGroupingCtorArg: MutPtr,
    positiveSignCtorArg: MutPtr,
    negativeSignCtorArg: MutPtr,
    public var intFracDigits: CChar,
    public var fracDigits: CChar,
    public var pCsPrecedes: CChar,
    public var pSepBySpace: CChar,
    public var nCsPrecedes: CChar,
    public var nSepBySpace: CChar,
    public var pSignPosn: CChar,
    public var nSignPosn: CChar,
    public var intPCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
    public var intNCsPrecedes: CChar,
    public var intNSepBySpace: CChar,
    public var intPSignPosn: CChar,
    public var intNSignPosn: CChar,
) {
    public var decimalPoint: MutPtr = decimalPointCtorArg
        internal set

    public var thousandsSep: MutPtr = thousandsSepCtorArg
        internal set

    public var grouping: MutPtr = groupingCtorArg
        internal set

    public var intCurrSymbol: MutPtr = intCurrSymbolCtorArg
        internal set

    public var currencySymbol: MutPtr = currencySymbolCtorArg
        internal set

    public var monDecimalPoint: MutPtr = monDecimalPointCtorArg
        internal set

    public var monThousandsSep: MutPtr = monThousandsSepCtorArg
        internal set

    public var monGrouping: MutPtr = monGroupingCtorArg
        internal set

    public var positiveSign: MutPtr = positiveSignCtorArg
        internal set

    public var negativeSign: MutPtr = negativeSignCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intPCsPrecedes, intPSepBySpace, intNCsPrecedes, intNSepBySpace, intPSignPosn, intNSignPosn)

    override fun toString(): String = "lconv { decimal_point: $decimalPoint, thousands_sep: $thousandsSep, grouping: $grouping, int_curr_symbol: $intCurrSymbol, currency_symbol: $currencySymbol, mon_decimal_point: $monDecimalPoint, mon_thousands_sep: $monThousandsSep, mon_grouping: $monGrouping, positive_sign: $positiveSign, negative_sign: $negativeSign, int_frac_digits: $intFracDigits, frac_digits: $fracDigits, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, p_sign_posn: $pSignPosn, n_sign_posn: $nSignPosn, int_p_cs_precedes: $intPCsPrecedes, int_p_sep_by_space: $intPSepBySpace, int_n_cs_precedes: $intNCsPrecedes, int_n_sep_by_space: $intNSepBySpace, int_p_sign_posn: $intPSignPosn, int_n_sign_posn: $intNSignPosn }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lconv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lconv",
                    fields =
                        listOf(
                            FieldSpec("decimalPoint", 8L, 8L),
                            FieldSpec("thousandsSep", 8L, 8L),
                            FieldSpec("grouping", 8L, 8L),
                            FieldSpec("intCurrSymbol", 8L, 8L),
                            FieldSpec("currencySymbol", 8L, 8L),
                            FieldSpec("monDecimalPoint", 8L, 8L),
                            FieldSpec("monThousandsSep", 8L, 8L),
                            FieldSpec("monGrouping", 8L, 8L),
                            FieldSpec("positiveSign", 8L, 8L),
                            FieldSpec("negativeSign", 8L, 8L),
                            FieldSpec("intFracDigits", 1L, 1L),
                            FieldSpec("fracDigits", 1L, 1L),
                            FieldSpec("pCsPrecedes", 1L, 1L),
                            FieldSpec("pSepBySpace", 1L, 1L),
                            FieldSpec("nCsPrecedes", 1L, 1L),
                            FieldSpec("nSepBySpace", 1L, 1L),
                            FieldSpec("pSignPosn", 1L, 1L),
                            FieldSpec("nSignPosn", 1L, 1L),
                            FieldSpec("intPCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intNSepBySpace", 1L, 1L),
                            FieldSpec("intPSignPosn", 1L, 1L),
                            FieldSpec("intNSignPosn", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lconv(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 80L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 81L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 82L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 83L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 84L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 85L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 86L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 87L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 88L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 89L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 90L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 91L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 92L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 93L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.decimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.thousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.grouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.intCurrSymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.currencySymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.monDecimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.monThousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.monGrouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 64L, value.positiveSign)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 72L, value.negativeSign)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 80L, value.intFracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 81L, value.fracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 82L, value.pCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 83L, value.pSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 84L, value.nCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 85L, value.nSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 86L, value.pSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 87L, value.nSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 88L, value.intPCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 89L, value.intPSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 90L, value.intNCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 91L, value.intNSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 92L, value.intPSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 93L, value.intNSignPosn)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lconv> = TYPE_LAYOUT

        public operator fun invoke(
            decimalPoint: MutPtr,
            thousandsSep: MutPtr,
            grouping: MutPtr,
            intCurrSymbol: MutPtr,
            currencySymbol: MutPtr,
            monDecimalPoint: MutPtr,
            monThousandsSep: MutPtr,
            monGrouping: MutPtr,
            positiveSign: MutPtr,
            negativeSign: MutPtr,
            intFracDigits: CChar,
            fracDigits: CChar,
            pCsPrecedes: CChar,
            pSepBySpace: CChar,
            nCsPrecedes: CChar,
            nSepBySpace: CChar,
            pSignPosn: CChar,
            nSignPosn: CChar,
            intPCsPrecedes: CChar,
            intPSepBySpace: CChar,
            intNCsPrecedes: CChar,
            intNSepBySpace: CChar,
            intPSignPosn: CChar,
            intNSignPosn: CChar,
        ): Lconv =
            Lconv(
                decimalPointCtorArg = decimalPoint,
                thousandsSepCtorArg = thousandsSep,
                groupingCtorArg = grouping,
                intCurrSymbolCtorArg = intCurrSymbol,
                currencySymbolCtorArg = currencySymbol,
                monDecimalPointCtorArg = monDecimalPoint,
                monThousandsSepCtorArg = monThousandsSep,
                monGroupingCtorArg = monGrouping,
                positiveSignCtorArg = positiveSign,
                negativeSignCtorArg = negativeSign,
                intFracDigits = intFracDigits,
                fracDigits = fracDigits,
                pCsPrecedes = pCsPrecedes,
                pSepBySpace = pSepBySpace,
                nCsPrecedes = nCsPrecedes,
                nSepBySpace = nSepBySpace,
                pSignPosn = pSignPosn,
                nSignPosn = nSignPosn,
                intPCsPrecedes = intPCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intNCsPrecedes = intNCsPrecedes,
                intNSepBySpace = intNSepBySpace,
                intPSignPosn = intPSignPosn,
                intNSignPosn = intNSignPosn,
            )
    }
}

public open class Pollfd(
    public var fd: CInt,
    public var events: CShort,
    public var revents: CShort,
) {
    public open fun clone(): Pollfd = Pollfd(fd, events, revents)

    override fun toString(): String = "pollfd { fd: $fd, events: $events, revents: $revents }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Pollfd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Pollfd",
                    fields =
                        listOf(
                            FieldSpec("fd", 4L, 4L),
                            FieldSpec("events", 2L, 2L),
                            FieldSpec("revents", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Pollfd(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.fd)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.events)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 6L, value.revents)
                },
            )

        public fun typeLayout(): StructTypeLayout<Pollfd> = TYPE_LAYOUT
    }
}

public open class Rusage(
    public var ruUtime: Timeval,
    public var ruStime: Timeval,
) {
    public open fun clone(): Rusage = Rusage(ruUtime.clone(), ruStime.clone())

    override fun toString(): String = "rusage { ru_utime: $ruUtime, ru_stime: $ruStime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rusage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rusage",
                    fields =
                        listOf(
                            FieldSpec("ruUtime", 16L, 8L),
                            FieldSpec("ruStime", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rusage(
                        (Timeval.typeLayout()).readNative(addr),
                        (Timeval.typeLayout()).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr, value.ruUtime)
                    (Timeval.typeLayout()).writeNative(addr + 16L, value.ruStime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rusage> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: NlinkT,
    public var stMode: ModeT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var pad0: CUint,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtim: Timespec,
    public var stMtim: Timespec,
    public var stCtim: Timespec,
    public var reserved: MutableList<CLonglong>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, pad0, stRdev, stSize, stBlksize, stBlocks, stAtim.clone(), stMtim.clone(), stCtim.clone(), reserved.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, __pad0: $pad0, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atim: $stAtim, st_mtim: $stMtim, st_ctim: $stCtim, __reserved: $reserved }"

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
                            FieldSpec("stBlksize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("stMtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("stCtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("reserved", 24L, 8L),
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
                        (PrimitiveLayouts.C_UINT).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONGLONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stGid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 36L, value.pad0)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stSize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim"), value.stAtim)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim"), value.stMtim)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim"), value.stCtim)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONGLONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var nfds: Usize,
    public var fds: MutableList<CInt>,
) {
    public open fun clone(): FdSet = FdSet(nfds, fds.toMutableList())

    override fun toString(): String = "fd_set { __nfds: $nfds, __fds: $fds }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("nfds", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("fds", ((FD_SETSIZE).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nfds")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, (FD_SETSIZE).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fds")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nfds"), value.nfds)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, (FD_SETSIZE).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fds"), value.fds)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var size: MutableList<CLong>,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(size.toMutableList())

    override fun toString(): String = "pthread_attr_t { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("size", ((9).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 9)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 9)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT(
    public var attr: CUint,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(attr)

    override fun toString(): String = "pthread_mutexattr_t { __attr: $attr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("attr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.attr)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT(
    public var attr: CUint,
) {
    public open fun clone(): PthreadCondattrT = PthreadCondattrT(attr)

    override fun toString(): String = "pthread_condattr_t { __attr: $attr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("attr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.attr)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierattrT(
    public var attr: CUint,
) {
    public open fun clone(): PthreadBarrierattrT = PthreadBarrierattrT(attr)

    override fun toString(): String = "pthread_barrierattr_t { __attr: $attr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierattrT",
                    fields =
                        listOf(
                            FieldSpec("attr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierattrT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.attr)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadBarrierattrT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockattrT(
    public var attr: MutableList<CUint>,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(attr.toMutableList())

    override fun toString(): String = "pthread_rwlockattr_t { __attr: $attr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("attr", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 2)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 2)).writeNative(addr, value.attr)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT internal constructor(
    sizeCtorArg: List<MutPtr>,
) {
    public var size: List<MutPtr> = sizeCtorArg
        internal set

    public open fun clone(): PthreadCondT = PthreadCondT(size)

    override fun toString(): String = "pthread_cond_t { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("size", 96L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 12)).readNative(addr),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 12)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT

        public operator fun invoke(
            size: List<MutPtr>,
        ): PthreadCondT =
            PthreadCondT(
                sizeCtorArg = size,
            )
    }
}

public open class PthreadMutexT internal constructor(
    sizeCtorArg: List<MutPtr>,
) {
    public var size: List<MutPtr> = sizeCtorArg
        internal set

    public open fun clone(): PthreadMutexT = PthreadMutexT(size)

    override fun toString(): String = "pthread_mutex_t { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("size", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 6)).readNative(addr),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 6)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT

        public operator fun invoke(
            size: List<MutPtr>,
        ): PthreadMutexT =
            PthreadMutexT(
                sizeCtorArg = size,
            )
    }
}

public open class PthreadRwlockT internal constructor(
    sizeCtorArg: List<MutPtr>,
) {
    public var size: List<MutPtr> = sizeCtorArg
        internal set

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(size)

    override fun toString(): String = "pthread_rwlock_t { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("size", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 8)).readNative(addr),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 8)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT

        public operator fun invoke(
            size: List<MutPtr>,
        ): PthreadRwlockT =
            PthreadRwlockT(
                sizeCtorArg = size,
            )
    }
}

public open class PthreadBarrierT internal constructor(
    sizeCtorArg: List<MutPtr>,
) {
    public var size: List<MutPtr> = sizeCtorArg
        internal set

    public open fun clone(): PthreadBarrierT = PthreadBarrierT(size)

    override fun toString(): String = "pthread_barrier_t { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadBarrierT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadBarrierT",
                    fields =
                        listOf(
                            FieldSpec("size", 40L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadBarrierT(
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 5)).readNative(addr),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 5)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadBarrierT> = TYPE_LAYOUT

        public operator fun invoke(
            size: List<MutPtr>,
        ): PthreadBarrierT =
            PthreadBarrierT(
                sizeCtorArg = size,
            )
    }
}

// Declare dirent outside of s! so that it doesn't implement Copy, Eq, Hash,
// etc., since it contains a flexible array member with a dynamic size.
public open class Dirent(
    public var dIno: InoT,
    public var dType: CUchar,
    /**
     * dName is declared in WASI libc as a flexible array member, which
     * can't be directly expressed in Rust. As an imperfect workaround,
     * declare it as a zero-length array instead.
     */
    public var dName: MutableList<CChar>,
) {
    override fun toString(): String = "dirent { d_ino: $dIno, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).readNative(addr + 9L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 8L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).writeNative(addr + 9L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}
