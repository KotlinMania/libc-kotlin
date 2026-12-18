@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.bsd.BlkcntT
import io.github.kotlinmania.libc.unix.bsd.FsidT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.libc.unix.bsd.Sockaddr
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IpcPerm
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.InoT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.ModeT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.NlinkT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.TimeT
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.result.Result

public open class IpMreqn(
    public var imrMultiaddr: InAddr,
    public var imrAddress: InAddr,
    public var imrIfindex: CInt,
) {
    public open fun clone(): IpMreqn = IpMreqn(imrMultiaddr.clone(), imrAddress.clone(), imrIfindex)

    override fun toString(): String = "ip_mreqn { imr_multiaddr: $imrMultiaddr, imr_address: $imrAddress, imr_ifindex: $imrIfindex }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreqn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreqn",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrAddress", 4L, 4L),
                            FieldSpec("imrIfindex", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreqn(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrAddress)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.imrIfindex)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreqn> = TYPE_LAYOUT
    }
}

public open class GlobT internal constructor(
    public var glPathc: SizeT,
    public var glMatchc: SizeT,
    public var glOffs: SizeT,
    public var glFlags: CInt,
    glPathvCtorArg: MutPtr,
    unused1CtorArg: MutPtr,
    unused2CtorArg: MutPtr,
    unused3CtorArg: MutPtr,
    unused4CtorArg: MutPtr,
    unused5CtorArg: MutPtr,
    unused6CtorArg: MutPtr,
    unused7CtorArg: MutPtr,
) {
    public var glPathv: MutPtr = glPathvCtorArg
        internal set

    public var unused1: MutPtr = unused1CtorArg
        internal set

    public var unused2: MutPtr = unused2CtorArg
        internal set

    public var unused3: MutPtr = unused3CtorArg
        internal set

    public var unused4: MutPtr = unused4CtorArg
        internal set

    public var unused5: MutPtr = unused5CtorArg
        internal set

    public var unused6: MutPtr = unused6CtorArg
        internal set

    public var unused7: MutPtr = unused7CtorArg
        internal set

    public open fun clone(): GlobT = GlobT(glPathc, glMatchc, glOffs, glFlags, glPathv, unused1, unused2, unused3, unused4, unused5, unused6, unused7)

    override fun toString(): String = "glob_t { gl_pathc: $glPathc, gl_matchc: $glMatchc, gl_offs: $glOffs, gl_flags: $glFlags, gl_pathv: $glPathv, __unused1: $unused1, __unused2: $unused2, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5, __unused6: $unused6, __unused7: $unused7 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glMatchc", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glOffs", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glFlags", 4L, 4L),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                            FieldSpec("unused3", 8L, 8L),
                            FieldSpec("unused4", 8L, 8L),
                            FieldSpec("unused5", 8L, 8L),
                            FieldSpec("unused6", 8L, 8L),
                            FieldSpec("unused7", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GlobT(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glMatchc")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc"), value.glPathc)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glMatchc"), value.glMatchc)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs"), value.glOffs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags"), value.glFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv"), value.glPathv)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6"), value.unused6)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7"), value.unused7)
                },
            )

        public fun typeLayout(): StructTypeLayout<GlobT> = TYPE_LAYOUT

        public operator fun invoke(
            glPathc: SizeT,
            glMatchc: SizeT,
            glOffs: SizeT,
            glFlags: CInt,
            glPathv: MutPtr,
            unused1: MutPtr,
            unused2: MutPtr,
            unused3: MutPtr,
            unused4: MutPtr,
            unused5: MutPtr,
            unused6: MutPtr,
            unused7: MutPtr,
        ): GlobT =
            GlobT(
                glPathc = glPathc,
                glMatchc = glMatchc,
                glOffs = glOffs,
                glFlags = glFlags,
                glPathvCtorArg = glPathv,
                unused1CtorArg = unused1,
                unused2CtorArg = unused2,
                unused3CtorArg = unused3,
                unused4CtorArg = unused4,
                unused5CtorArg = unused5,
                unused6CtorArg = unused6,
                unused7CtorArg = unused7,
            )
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
    public var tmGmtoff: CLong,
    tmZoneCtorArg: ConstPtr,
) {
    public var tmZone: ConstPtr = tmZoneCtorArg
        internal set

    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst, tmGmtoff, tmZone)

    override fun toString(): String = "tm { tm_sec: $tmSec, tm_min: $tmMin, tm_hour: $tmHour, tm_mday: $tmMday, tm_mon: $tmMon, tm_year: $tmYear, tm_wday: $tmWday, tm_yday: $tmYday, tm_isdst: $tmIsdst, tm_gmtoff: $tmGmtoff, tm_zone: $tmZone }"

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
                            FieldSpec("tmGmtoff", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmZone", 8L, 8L),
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
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmGmtoff")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone")),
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
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmGmtoff"), value.tmGmtoff)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone"), value.tmZone)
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
            tmGmtoff: CLong,
            tmZone: ConstPtr,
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

public open class UfsArgs internal constructor(
    fspecCtorArg: MutPtr,
    public var exportInfo: ExportArgs,
) {
    public var fspec: MutPtr = fspecCtorArg
        internal set

    public open fun clone(): UfsArgs = UfsArgs(fspec, exportInfo)

    override fun toString(): String = "ufs_args { fspec: $fspec, export_info: $exportInfo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UfsArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UfsArgs",
                    fields =
                        listOf(
                            FieldSpec("fspec", 8L, 8L),
                            FieldSpec("exportInfo", 120L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UfsArgs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (ExportArgs.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.fspec)
                    (ExportArgs.typeLayout()).writeNative(addr + 8L, value.exportInfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<UfsArgs> = TYPE_LAYOUT

        public operator fun invoke(
            fspec: MutPtr,
            exportInfo: ExportArgs,
        ): UfsArgs =
            UfsArgs(
                fspecCtorArg = fspec,
                exportInfo = exportInfo,
            )
    }
}

public open class MfsArgs internal constructor(
    fspecCtorArg: MutPtr,
    public var exportInfo: ExportArgs,
    baseCtorArg: MutPtr,
    public var size: CUlong,
) {
    public var fspec: MutPtr = fspecCtorArg
        internal set

    // https://github.com/openbsd/src/blob/HEAD/sys/sys/types.h#L134
    public var base: MutPtr = baseCtorArg
        internal set

    public open fun clone(): MfsArgs = MfsArgs(fspec, exportInfo, base, size)

    override fun toString(): String = "mfs_args { fspec: $fspec, export_info: $exportInfo, base: $base, size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MfsArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MfsArgs",
                    fields =
                        listOf(
                            FieldSpec("fspec", 8L, 8L),
                            FieldSpec("exportInfo", 120L, 8L),
                            FieldSpec("base", 8L, 8L),
                            FieldSpec("size", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MfsArgs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (ExportArgs.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 128L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.fspec)
                    (ExportArgs.typeLayout()).writeNative(addr + 8L, value.exportInfo)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 128L, value.base)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<MfsArgs> = TYPE_LAYOUT

        public operator fun invoke(
            fspec: MutPtr,
            exportInfo: ExportArgs,
            base: MutPtr,
            size: CUlong,
        ): MfsArgs =
            MfsArgs(
                fspecCtorArg = fspec,
                exportInfo = exportInfo,
                baseCtorArg = base,
                size = size,
            )
    }
}

public open class IsoArgs internal constructor(
    fspecCtorArg: MutPtr,
    public var exportInfo: ExportArgs,
    public var flags: CInt,
    public var sess: CInt,
) {
    public var fspec: MutPtr = fspecCtorArg
        internal set

    public open fun clone(): IsoArgs = IsoArgs(fspec, exportInfo, flags, sess)

    override fun toString(): String = "iso_args { fspec: $fspec, export_info: $exportInfo, flags: $flags, sess: $sess }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IsoArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IsoArgs",
                    fields =
                        listOf(
                            FieldSpec("fspec", 8L, 8L),
                            FieldSpec("exportInfo", 120L, 8L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("sess", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IsoArgs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (ExportArgs.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 128L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 132L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.fspec)
                    (ExportArgs.typeLayout()).writeNative(addr + 8L, value.exportInfo)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 128L, value.flags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 132L, value.sess)
                },
            )

        public fun typeLayout(): StructTypeLayout<IsoArgs> = TYPE_LAYOUT

        public operator fun invoke(
            fspec: MutPtr,
            exportInfo: ExportArgs,
            flags: CInt,
            sess: CInt,
        ): IsoArgs =
            IsoArgs(
                fspecCtorArg = fspec,
                exportInfo = exportInfo,
                flags = flags,
                sess = sess,
            )
    }
}

public open class NfsArgs internal constructor(
    public var version: CInt,
    addrCtorArg: MutPtr,
    public var addrlen: CInt,
    public var sotype: CInt,
    public var proto: CInt,
    fhCtorArg: MutPtr,
    public var fhsize: CInt,
    public var flags: CInt,
    public var wsize: CInt,
    public var rsize: CInt,
    public var readdirsize: CInt,
    public var timeo: CInt,
    public var retrans: CInt,
    public var maxgrouplist: CInt,
    public var readahead: CInt,
    public var leaseterm: CInt,
    public var deadthresh: CInt,
    hostnameCtorArg: MutPtr,
    public var acregmin: CInt,
    public var acregmax: CInt,
    public var acdirmin: CInt,
    public var acdirmax: CInt,
) {
    public var addr: MutPtr = addrCtorArg
        internal set

    public var fh: MutPtr = fhCtorArg
        internal set

    public var hostname: MutPtr = hostnameCtorArg
        internal set

    public open fun clone(): NfsArgs = NfsArgs(version, addr, addrlen, sotype, proto, fh, fhsize, flags, wsize, rsize, readdirsize, timeo, retrans, maxgrouplist, readahead, leaseterm, deadthresh, hostname, acregmin, acregmax, acdirmin, acdirmax)

    override fun toString(): String = "nfs_args { version: $version, addr: $addr, addrlen: $addrlen, sotype: $sotype, proto: $proto, fh: $fh, fhsize: $fhsize, flags: $flags, wsize: $wsize, rsize: $rsize, readdirsize: $readdirsize, timeo: $timeo, retrans: $retrans, maxgrouplist: $maxgrouplist, readahead: $readahead, leaseterm: $leaseterm, deadthresh: $deadthresh, hostname: $hostname, acregmin: $acregmin, acregmax: $acregmax, acdirmin: $acdirmin, acdirmax: $acdirmax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NfsArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NfsArgs",
                    fields =
                        listOf(
                            FieldSpec("version", 4L, 4L),
                            FieldSpec("addr", 8L, 8L),
                            FieldSpec("addrlen", 4L, 4L),
                            FieldSpec("sotype", 4L, 4L),
                            FieldSpec("proto", 4L, 4L),
                            FieldSpec("fh", 8L, 8L),
                            FieldSpec("fhsize", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("wsize", 4L, 4L),
                            FieldSpec("rsize", 4L, 4L),
                            FieldSpec("readdirsize", 4L, 4L),
                            FieldSpec("timeo", 4L, 4L),
                            FieldSpec("retrans", 4L, 4L),
                            FieldSpec("maxgrouplist", 4L, 4L),
                            FieldSpec("readahead", 4L, 4L),
                            FieldSpec("leaseterm", 4L, 4L),
                            FieldSpec("deadthresh", 4L, 4L),
                            FieldSpec("hostname", 8L, 8L),
                            FieldSpec("acregmin", 4L, 4L),
                            FieldSpec("acregmax", 4L, 4L),
                            FieldSpec("acdirmin", 4L, 4L),
                            FieldSpec("acdirmax", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NfsArgs(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 48L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 52L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 56L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 60L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 64L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 68L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 72L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 76L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 80L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 88L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 96L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 100L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 104L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 108L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.version)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.addr)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.addrlen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.sotype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.proto)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.fh)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 40L, value.fhsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.flags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 48L, value.wsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 52L, value.rsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 56L, value.readdirsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 60L, value.timeo)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 64L, value.retrans)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 68L, value.maxgrouplist)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 72L, value.readahead)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 76L, value.leaseterm)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 80L, value.deadthresh)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 88L, value.hostname)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 96L, value.acregmin)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 100L, value.acregmax)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 104L, value.acdirmin)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 108L, value.acdirmax)
                },
            )

        public fun typeLayout(): StructTypeLayout<NfsArgs> = TYPE_LAYOUT

        public operator fun invoke(
            version: CInt,
            addr: MutPtr,
            addrlen: CInt,
            sotype: CInt,
            proto: CInt,
            fh: MutPtr,
            fhsize: CInt,
            flags: CInt,
            wsize: CInt,
            rsize: CInt,
            readdirsize: CInt,
            timeo: CInt,
            retrans: CInt,
            maxgrouplist: CInt,
            readahead: CInt,
            leaseterm: CInt,
            deadthresh: CInt,
            hostname: MutPtr,
            acregmin: CInt,
            acregmax: CInt,
            acdirmin: CInt,
            acdirmax: CInt,
        ): NfsArgs =
            NfsArgs(
                version = version,
                addrCtorArg = addr,
                addrlen = addrlen,
                sotype = sotype,
                proto = proto,
                fhCtorArg = fh,
                fhsize = fhsize,
                flags = flags,
                wsize = wsize,
                rsize = rsize,
                readdirsize = readdirsize,
                timeo = timeo,
                retrans = retrans,
                maxgrouplist = maxgrouplist,
                readahead = readahead,
                leaseterm = leaseterm,
                deadthresh = deadthresh,
                hostnameCtorArg = hostname,
                acregmin = acregmin,
                acregmax = acregmax,
                acdirmin = acdirmin,
                acdirmax = acdirmax,
            )
    }
}

public open class MsdosfsArgs internal constructor(
    fspecCtorArg: MutPtr,
    public var exportInfo: ExportArgs,
    public var uid: UidT,
    public var gid: GidT,
    public var mask: ModeT,
    public var flags: CInt,
) {
    public var fspec: MutPtr = fspecCtorArg
        internal set

    public open fun clone(): MsdosfsArgs = MsdosfsArgs(fspec, exportInfo, uid, gid, mask, flags)

    override fun toString(): String = "msdosfs_args { fspec: $fspec, export_info: $exportInfo, uid: $uid, gid: $gid, mask: $mask, flags: $flags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsdosfsArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsdosfsArgs",
                    fields =
                        listOf(
                            FieldSpec("fspec", 8L, 8L),
                            FieldSpec("exportInfo", 120L, 8L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("mask", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsdosfsArgs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (ExportArgs.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 132L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 140L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.fspec)
                    (ExportArgs.typeLayout()).writeNative(addr + 8L, value.exportInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 132L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.mask)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 140L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsdosfsArgs> = TYPE_LAYOUT

        public operator fun invoke(
            fspec: MutPtr,
            exportInfo: ExportArgs,
            uid: UidT,
            gid: GidT,
            mask: ModeT,
            flags: CInt,
        ): MsdosfsArgs =
            MsdosfsArgs(
                fspecCtorArg = fspec,
                exportInfo = exportInfo,
                uid = uid,
                gid = gid,
                mask = mask,
                flags = flags,
            )
    }
}

public open class NtfsArgs internal constructor(
    fspecCtorArg: MutPtr,
    public var exportInfo: ExportArgs,
    public var uid: UidT,
    public var gid: GidT,
    public var mode: ModeT,
    public var flag: CUlong,
) {
    public var fspec: MutPtr = fspecCtorArg
        internal set

    public open fun clone(): NtfsArgs = NtfsArgs(fspec, exportInfo, uid, gid, mode, flag)

    override fun toString(): String = "ntfs_args { fspec: $fspec, export_info: $exportInfo, uid: $uid, gid: $gid, mode: $mode, flag: $flag }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NtfsArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NtfsArgs",
                    fields =
                        listOf(
                            FieldSpec("fspec", 8L, 8L),
                            FieldSpec("exportInfo", 120L, 8L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("flag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NtfsArgs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (ExportArgs.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 132L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flag")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.fspec)
                    (ExportArgs.typeLayout()).writeNative(addr + 8L, value.exportInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 132L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.mode)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flag"), value.flag)
                },
            )

        public fun typeLayout(): StructTypeLayout<NtfsArgs> = TYPE_LAYOUT

        public operator fun invoke(
            fspec: MutPtr,
            exportInfo: ExportArgs,
            uid: UidT,
            gid: GidT,
            mode: ModeT,
            flag: CUlong,
        ): NtfsArgs =
            NtfsArgs(
                fspecCtorArg = fspec,
                exportInfo = exportInfo,
                uid = uid,
                gid = gid,
                mode = mode,
                flag = flag,
            )
    }
}

public open class UdfArgs internal constructor(
    fspecCtorArg: MutPtr,
    public var lastblock: UInt,
) {
    public var fspec: MutPtr = fspecCtorArg
        internal set

    public open fun clone(): UdfArgs = UdfArgs(fspec, lastblock)

    override fun toString(): String = "udf_args { fspec: $fspec, lastblock: $lastblock }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UdfArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UdfArgs",
                    fields =
                        listOf(
                            FieldSpec("fspec", 8L, 8L),
                            FieldSpec("lastblock", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UdfArgs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.fspec)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.lastblock)
                },
            )

        public fun typeLayout(): StructTypeLayout<UdfArgs> = TYPE_LAYOUT

        public operator fun invoke(
            fspec: MutPtr,
            lastblock: UInt,
        ): UdfArgs =
            UdfArgs(
                fspecCtorArg = fspec,
                lastblock = lastblock,
            )
    }
}

public open class TmpfsArgs(
    public var taVersion: CInt,
    public var taNodesMax: InoT,
    public var taSizeMax: OffT,
    public var taRootUid: UidT,
    public var taRootGid: GidT,
    public var taRootMode: ModeT,
) {
    public open fun clone(): TmpfsArgs = TmpfsArgs(taVersion, taNodesMax, taSizeMax, taRootUid, taRootGid, taRootMode)

    override fun toString(): String = "tmpfs_args { ta_version: $taVersion, ta_nodes_max: $taNodesMax, ta_size_max: $taSizeMax, ta_root_uid: $taRootUid, ta_root_gid: $taRootGid, ta_root_mode: $taRootMode }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TmpfsArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TmpfsArgs",
                    fields =
                        listOf(
                            FieldSpec("taVersion", 4L, 4L),
                            FieldSpec("taNodesMax", 8L, 8L),
                            FieldSpec("taSizeMax", 8L, 8L),
                            FieldSpec("taRootUid", 4L, 4L),
                            FieldSpec("taRootGid", 4L, 4L),
                            FieldSpec("taRootMode", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TmpfsArgs(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.taVersion)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.taNodesMax)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.taSizeMax)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.taRootUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.taRootGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.taRootMode)
                },
            )

        public fun typeLayout(): StructTypeLayout<TmpfsArgs> = TYPE_LAYOUT
    }
}

public open class FusefsArgs internal constructor(
    nameCtorArg: MutPtr,
    public var fd: CInt,
    public var maxRead: CInt,
    public var allowOther: CInt,
) {
    public var name: MutPtr = nameCtorArg
        internal set

    public open fun clone(): FusefsArgs = FusefsArgs(name, fd, maxRead, allowOther)

    override fun toString(): String = "fusefs_args { name: $name, fd: $fd, max_read: $maxRead, allow_other: $allowOther }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FusefsArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FusefsArgs",
                    fields =
                        listOf(
                            FieldSpec("name", 8L, 8L),
                            FieldSpec("fd", 4L, 4L),
                            FieldSpec("maxRead", 4L, 4L),
                            FieldSpec("allowOther", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FusefsArgs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.name)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.fd)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.maxRead)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.allowOther)
                },
            )

        public fun typeLayout(): StructTypeLayout<FusefsArgs> = TYPE_LAYOUT

        public operator fun invoke(
            name: MutPtr,
            fd: CInt,
            maxRead: CInt,
            allowOther: CInt,
        ): FusefsArgs =
            FusefsArgs(
                nameCtorArg = name,
                fd = fd,
                maxRead = maxRead,
                allowOther = allowOther,
            )
    }
}

public open class Xucred(
    public var crUid: UidT,
    public var crGid: GidT,
    public var crNgroups: CShort,
    // https://github.com/openbsd/src/blob/HEAD/sys/sys/syslimits.h#L44
    public var crGroups: UIntArray,
) {
    public open fun clone(): Xucred = Xucred(crUid, crGid, crNgroups, crGroups.copyOf())

    override fun toString(): String = "xucred { cr_uid: $crUid, cr_gid: $crGid, cr_ngroups: $crNgroups, cr_groups: ${crGroups.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Xucred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Xucred",
                    fields =
                        listOf(
                            FieldSpec("crUid", 4L, 4L),
                            FieldSpec("crGid", 4L, 4L),
                            FieldSpec("crNgroups", 2L, 2L),
                            FieldSpec("crGroups", 64L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Xucred(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uIntArray(16)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.crUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.crGid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 8L, value.crNgroups)
                    (PrimitiveArrayLayouts.uIntArray(16)).writeNative(addr + 12L, value.crGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Xucred> = TYPE_LAYOUT
    }
}

public open class ExportArgs internal constructor(
    public var exFlags: CInt,
    public var exRoot: UidT,
    public var exAnon: Xucred,
    exAddrCtorArg: MutPtr,
    public var exAddrlen: CInt,
    exMaskCtorArg: MutPtr,
    public var exMasklen: CInt,
) {
    public var exAddr: MutPtr = exAddrCtorArg
        internal set

    public var exMask: MutPtr = exMaskCtorArg
        internal set

    public open fun clone(): ExportArgs = ExportArgs(exFlags, exRoot, exAnon.clone(), exAddr, exAddrlen, exMask, exMasklen)

    override fun toString(): String = "export_args { ex_flags: $exFlags, ex_root: $exRoot, ex_anon: $exAnon, ex_addr: $exAddr, ex_addrlen: $exAddrlen, ex_mask: $exMask, ex_masklen: $exMasklen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ExportArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ExportArgs",
                    fields =
                        listOf(
                            FieldSpec("exFlags", 4L, 4L),
                            FieldSpec("exRoot", 4L, 4L),
                            FieldSpec("exAnon", 76L, 4L),
                            FieldSpec("exAddr", 8L, 8L),
                            FieldSpec("exAddrlen", 4L, 4L),
                            FieldSpec("exMask", 8L, 8L),
                            FieldSpec("exMasklen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ExportArgs(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (Xucred.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 88L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 96L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 104L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 112L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.exFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.exRoot)
                    (Xucred.typeLayout()).writeNative(addr + 8L, value.exAnon)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 88L, value.exAddr)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 96L, value.exAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 104L, value.exMask)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 112L, value.exMasklen)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExportArgs> = TYPE_LAYOUT

        public operator fun invoke(
            exFlags: CInt,
            exRoot: UidT,
            exAnon: Xucred,
            exAddr: MutPtr,
            exAddrlen: CInt,
            exMask: MutPtr,
            exMasklen: CInt,
        ): ExportArgs =
            ExportArgs(
                exFlags = exFlags,
                exRoot = exRoot,
                exAnon = exAnon,
                exAddrCtorArg = exAddr,
                exAddrlen = exAddrlen,
                exMaskCtorArg = exMask,
                exMasklen = exMasklen,
            )
    }
}

public open class IpMreq(
    public var imrMultiaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreq = IpMreq(imrMultiaddr.clone(), imrInterface.clone())

    override fun toString(): String = "ip_mreq { imr_multiaddr: $imrMultiaddr, imr_interface: $imrInterface }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreq",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreq(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreq> = TYPE_LAYOUT
    }
}

public open class InAddr(
    public var sAddr: InAddrT,
) {
    public open fun clone(): InAddr = InAddr(sAddr)

    override fun toString(): String = "in_addr { s_addr: $sAddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InAddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InAddr",
                    fields =
                        listOf(
                            FieldSpec("sAddr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InAddr(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.sAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InAddr> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinLen: UByte,
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: ByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr.clone(), sinZero.copyOf())

    override fun toString(): String = "sockaddr_in { sin_len: $sinLen, sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: ${sinZero.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinLen", 1L, 1L),
                            FieldSpec("sinFamily", 1L, 1L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.byteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.byteArray(8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class Splice(
    public var spFd: CInt,
    public var spMax: OffT,
    public var spIdle: Timeval,
) {
    public open fun clone(): Splice = Splice(spFd, spMax, spIdle.clone())

    override fun toString(): String = "splice { sp_fd: $spFd, sp_max: $spMax, sp_idle: $spIdle }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Splice> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Splice",
                    fields =
                        listOf(
                            FieldSpec("spFd", 4L, 4L),
                            FieldSpec("spMax", 8L, 8L),
                            FieldSpec("spIdle", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Splice(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spIdle")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.spFd)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.spMax)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spIdle"), value.spIdle)
                },
            )

        public fun typeLayout(): StructTypeLayout<Splice> = TYPE_LAYOUT
    }
}

public open class Kevent internal constructor(
    public var ident: UintptrT,
    public var filter: CShort,
    public var flags: CUshort,
    public var fflags: CUint,
    public var data: Long,
    udataCtorArg: MutPtr,
) {
    public var udata: MutPtr = udataCtorArg
        internal set

    public open fun clone(): Kevent = Kevent(ident, filter, flags, fflags, data, udata)

    override fun toString(): String = "kevent { ident: $ident, filter: $filter, flags: $flags, fflags: $fflags, data: $data, udata: $udata }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent",
                    fields =
                        listOf(
                            FieldSpec("ident", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("filter", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("fflags", 4L, 4L),
                            FieldSpec("data", 8L, 8L),
                            FieldSpec("udata", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Kevent(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident"), value.ident)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter"), value.filter)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags"), value.flags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags"), value.fflags)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data"), value.data)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata"), value.udata)
                },
            )

        public fun typeLayout(): StructTypeLayout<Kevent> = TYPE_LAYOUT

        public operator fun invoke(
            ident: UintptrT,
            filter: CShort,
            flags: CUshort,
            fflags: CUint,
            data: Long,
            udata: MutPtr,
        ): Kevent =
            Kevent(
                ident = ident,
                filter = filter,
                flags = flags,
                fflags = fflags,
                data = data,
                udataCtorArg = udata,
            )
    }
}

public open class Stat(
    public var stMode: ModeT,
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stSize: OffT,
    public var stBlocks: BlkcntT,
    public var stBlksize: BlksizeT,
    public var stFlags: UInt,
    public var stGen: UInt,
    public var stBirthtime: TimeT,
    public var stBirthtimeNsec: CLong,
) {
    public open fun clone(): Stat = Stat(stMode, stDev, stIno, stNlink, stUid, stGid, stRdev, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stSize, stBlocks, stBlksize, stFlags, stGen, stBirthtime, stBirthtimeNsec)

    override fun toString(): String = "stat { st_mode: $stMode, st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_size: $stSize, st_blocks: $stBlocks, st_blksize: $stBlksize, st_flags: $stFlags, st_gen: $stGen, st_birthtime: $stBirthtime, st_birthtime_nsec: $stBirthtimeNsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stFlags", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stBirthtime", 8L, 8L),
                            FieldSpec("stBirthtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stMode)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stGid)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags"), value.stFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen"), value.stGen)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime"), value.stBirthtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec"), value.stBirthtimeNsec)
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
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax)

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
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
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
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
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Addrinfo internal constructor(
    public var aiFlags: CInt,
    public var aiFamily: CInt,
    public var aiSocktype: CInt,
    public var aiProtocol: CInt,
    public var aiAddrlen: SocklenT,
    aiAddrCtorArg: MutPtr,
    aiCanonnameCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
) {
    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiAddr, aiCanonname, aiNext)

    override fun toString(): String = "addrinfo { ai_flags: $aiFlags, ai_family: $aiFamily, ai_socktype: $aiSocktype, ai_protocol: $aiProtocol, ai_addrlen: $aiAddrlen, ai_addr: $aiAddr, ai_canonname: $aiCanonname, ai_next: $aiNext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Addrinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Addrinfo",
                    fields =
                        listOf(
                            FieldSpec("aiFlags", 4L, 4L),
                            FieldSpec("aiFamily", 4L, 4L),
                            FieldSpec("aiSocktype", 4L, 4L),
                            FieldSpec("aiProtocol", 4L, 4L),
                            FieldSpec("aiAddrlen", 4L, 4L),
                            FieldSpec("aiAddr", 8L, 8L),
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Addrinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.aiAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.aiNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: CInt,
            aiFamily: CInt,
            aiSocktype: CInt,
            aiProtocol: CInt,
            aiAddrlen: SocklenT,
            aiAddr: MutPtr,
            aiCanonname: MutPtr,
            aiNext: MutPtr,
        ): Addrinfo =
            Addrinfo(
                aiFlags = aiFlags,
                aiFamily = aiFamily,
                aiSocktype = aiSocktype,
                aiProtocol = aiProtocol,
                aiAddrlen = aiAddrlen,
                aiAddrCtorArg = aiAddr,
                aiCanonnameCtorArg = aiCanonname,
                aiNextCtorArg = aiNext,
            )
    }
}

public open class DlInfo internal constructor(
    dliFnameCtorArg: ConstPtr,
    dliFbaseCtorArg: MutPtr,
    dliSnameCtorArg: ConstPtr,
    dliSaddrCtorArg: MutPtr,
) {
    public var dliFname: ConstPtr = dliFnameCtorArg
        internal set

    public var dliFbase: MutPtr = dliFbaseCtorArg
        internal set

    public var dliSname: ConstPtr = dliSnameCtorArg
        internal set

    public var dliSaddr: MutPtr = dliSaddrCtorArg
        internal set

    public open fun clone(): DlInfo = DlInfo(dliFname, dliFbase, dliSname, dliSaddr)

    override fun toString(): String = "Dl_info { dli_fname: $dliFname, dli_fbase: $dliFbase, dli_sname: $dliSname, dli_saddr: $dliSaddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlInfo",
                    fields =
                        listOf(
                            FieldSpec("dliFname", 8L, 8L),
                            FieldSpec("dliFbase", 8L, 8L),
                            FieldSpec("dliSname", 8L, 8L),
                            FieldSpec("dliSaddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlInfo(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.dliFname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.dliFbase)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dliSname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.dliSaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dliFname: ConstPtr,
            dliFbase: MutPtr,
            dliSname: ConstPtr,
            dliSaddr: MutPtr,
        ): DlInfo =
            DlInfo(
                dliFnameCtorArg = dliFname,
                dliFbaseCtorArg = dliFbase,
                dliSnameCtorArg = dliSname,
                dliSaddrCtorArg = dliSaddr,
            )
    }
}

public open class IfData(
    public var ifiType: CUchar,
    public var ifiAddrlen: CUchar,
    public var ifiHdrlen: CUchar,
    public var ifiLinkState: CUchar,
    public var ifiMtu: UInt,
    public var ifiMetric: UInt,
    public var ifiRdomain: UInt,
    public var ifiBaudrate: ULong,
    public var ifiIpackets: ULong,
    public var ifiIerrors: ULong,
    public var ifiOpackets: ULong,
    public var ifiOerrors: ULong,
    public var ifiCollisions: ULong,
    public var ifiIbytes: ULong,
    public var ifiObytes: ULong,
    public var ifiImcasts: ULong,
    public var ifiOmcasts: ULong,
    public var ifiIqdrops: ULong,
    public var ifiOqdrops: ULong,
    public var ifiNoproto: ULong,
    public var ifiCapabilities: UInt,
    public var ifiLastchange: Timeval,
) {
    public open fun clone(): IfData = IfData(ifiType, ifiAddrlen, ifiHdrlen, ifiLinkState, ifiMtu, ifiMetric, ifiRdomain, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiOqdrops, ifiNoproto, ifiCapabilities, ifiLastchange.clone())

    override fun toString(): String = "if_data { ifi_type: $ifiType, ifi_addrlen: $ifiAddrlen, ifi_hdrlen: $ifiHdrlen, ifi_link_state: $ifiLinkState, ifi_mtu: $ifiMtu, ifi_metric: $ifiMetric, ifi_rdomain: $ifiRdomain, ifi_baudrate: $ifiBaudrate, ifi_ipackets: $ifiIpackets, ifi_ierrors: $ifiIerrors, ifi_opackets: $ifiOpackets, ifi_oerrors: $ifiOerrors, ifi_collisions: $ifiCollisions, ifi_ibytes: $ifiIbytes, ifi_obytes: $ifiObytes, ifi_imcasts: $ifiImcasts, ifi_omcasts: $ifiOmcasts, ifi_iqdrops: $ifiIqdrops, ifi_oqdrops: $ifiOqdrops, ifi_noproto: $ifiNoproto, ifi_capabilities: $ifiCapabilities, ifi_lastchange: $ifiLastchange }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfData",
                    fields =
                        listOf(
                            FieldSpec("ifiType", 1L, 1L),
                            FieldSpec("ifiAddrlen", 1L, 1L),
                            FieldSpec("ifiHdrlen", 1L, 1L),
                            FieldSpec("ifiLinkState", 1L, 1L),
                            FieldSpec("ifiMtu", 4L, 4L),
                            FieldSpec("ifiMetric", 4L, 4L),
                            FieldSpec("ifiRdomain", 4L, 4L),
                            FieldSpec("ifiBaudrate", 8L, 8L),
                            FieldSpec("ifiIpackets", 8L, 8L),
                            FieldSpec("ifiIerrors", 8L, 8L),
                            FieldSpec("ifiOpackets", 8L, 8L),
                            FieldSpec("ifiOerrors", 8L, 8L),
                            FieldSpec("ifiCollisions", 8L, 8L),
                            FieldSpec("ifiIbytes", 8L, 8L),
                            FieldSpec("ifiObytes", 8L, 8L),
                            FieldSpec("ifiImcasts", 8L, 8L),
                            FieldSpec("ifiOmcasts", 8L, 8L),
                            FieldSpec("ifiIqdrops", 8L, 8L),
                            FieldSpec("ifiOqdrops", 8L, 8L),
                            FieldSpec("ifiNoproto", 8L, 8L),
                            FieldSpec("ifiCapabilities", 4L, 4L),
                            FieldSpec("ifiLastchange", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfData(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.ifiType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.ifiAddrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifiHdrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifiLinkState)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ifiMtu)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.ifiMetric)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.ifiRdomain)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ifiBaudrate)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ifiIpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ifiIerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ifiOpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ifiOerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ifiCollisions)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ifiIbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ifiObytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.ifiImcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ifiOmcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.ifiIqdrops)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.ifiOqdrops)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.ifiNoproto)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.ifiCapabilities)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange"), value.ifiLastchange)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfData> = TYPE_LAYOUT
    }
}

public open class IfMsghdr(
    public var ifmMsglen: CUshort,
    public var ifmVersion: CUchar,
    public var ifmType: CUchar,
    public var ifmHdrlen: CUshort,
    public var ifmIndex: CUshort,
    public var ifmTableid: CUshort,
    public var ifmPad1: CUchar,
    public var ifmPad2: CUchar,
    public var ifmAddrs: CInt,
    public var ifmFlags: CInt,
    public var ifmXflags: CInt,
    public var ifmData: IfData,
) {
    public open fun clone(): IfMsghdr = IfMsghdr(ifmMsglen, ifmVersion, ifmType, ifmHdrlen, ifmIndex, ifmTableid, ifmPad1, ifmPad2, ifmAddrs, ifmFlags, ifmXflags, ifmData.clone())

    override fun toString(): String = "if_msghdr { ifm_msglen: $ifmMsglen, ifm_version: $ifmVersion, ifm_type: $ifmType, ifm_hdrlen: $ifmHdrlen, ifm_index: $ifmIndex, ifm_tableid: $ifmTableid, ifm_pad1: $ifmPad1, ifm_pad2: $ifmPad2, ifm_addrs: $ifmAddrs, ifm_flags: $ifmFlags, ifm_xflags: $ifmXflags, ifm_data: $ifmData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfMsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifmMsglen", 2L, 2L),
                            FieldSpec("ifmVersion", 1L, 1L),
                            FieldSpec("ifmType", 1L, 1L),
                            FieldSpec("ifmHdrlen", 2L, 2L),
                            FieldSpec("ifmIndex", 2L, 2L),
                            FieldSpec("ifmTableid", 2L, 2L),
                            FieldSpec("ifmPad1", 1L, 1L),
                            FieldSpec("ifmPad2", 1L, 1L),
                            FieldSpec("ifmAddrs", 4L, 4L),
                            FieldSpec("ifmFlags", 4L, 4L),
                            FieldSpec("ifmXflags", 4L, 4L),
                            FieldSpec("ifmData", IfData.typeLayout().sizeBytes, IfData.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 10L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 11L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (IfData.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmType)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.ifmHdrlen)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.ifmIndex)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 8L, value.ifmTableid)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 10L, value.ifmPad1)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 11L, value.ifmPad2)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.ifmAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.ifmFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.ifmXflags)
                    (IfData.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData"), value.ifmData)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfMsghdr> = TYPE_LAYOUT
    }
}

public open class SockaddrDl(
    public var sdlLen: CUchar,
    public var sdlFamily: CUchar,
    public var sdlIndex: CUshort,
    public var sdlType: CUchar,
    public var sdlNlen: CUchar,
    public var sdlAlen: CUchar,
    public var sdlSlen: CUchar,
    public var sdlData: MutableList<CChar>,
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlLen, sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData.toMutableList())

    override fun toString(): String = "sockaddr_dl { sdl_len: $sdlLen, sdl_family: $sdlFamily, sdl_index: $sdlIndex, sdl_type: $sdlType, sdl_nlen: $sdlNlen, sdl_alen: $sdlAlen, sdl_slen: $sdlSlen, sdl_data: $sdlData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrDl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrDl",
                    fields =
                        listOf(
                            FieldSpec("sdlLen", 1L, 1L),
                            FieldSpec("sdlFamily", 1L, 1L),
                            FieldSpec("sdlIndex", 2L, 2L),
                            FieldSpec("sdlType", 1L, 1L),
                            FieldSpec("sdlNlen", 1L, 1L),
                            FieldSpec("sdlAlen", 1L, 1L),
                            FieldSpec("sdlSlen", 1L, 1L),
                            FieldSpec("sdlData", 24L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrDl(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 6L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 7L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 24)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.sdlLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.sdlFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.sdlIndex)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.sdlType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.sdlNlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 6L, value.sdlAlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 7L, value.sdlSlen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 24)).writeNative(addr + 8L, value.sdlData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrDl> = TYPE_LAYOUT
    }
}

public open class Sockpeercred(
    public var uid: UidT,
    public var gid: GidT,
    public var pid: PidT,
) {
    public open fun clone(): Sockpeercred = Sockpeercred(uid, gid, pid)

    override fun toString(): String = "sockpeercred { uid: $uid, gid: $gid, pid: $pid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockpeercred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockpeercred",
                    fields =
                        listOf(
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("pid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockpeercred(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.gid)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.pid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockpeercred> = TYPE_LAYOUT
    }
}

public open class Arphdr(
    public var arHrd: UShort,
    public var arPro: UShort,
    public var arHln: UByte,
    public var arPln: UByte,
    public var arOp: UShort,
) {
    public open fun clone(): Arphdr = Arphdr(arHrd, arPro, arHln, arPln, arOp)

    override fun toString(): String = "arphdr { ar_hrd: $arHrd, ar_pro: $arPro, ar_hln: $arHln, ar_pln: $arPln, ar_op: $arOp }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Arphdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Arphdr",
                    fields =
                        listOf(
                            FieldSpec("arHrd", 2L, 2L),
                            FieldSpec("arPro", 2L, 2L),
                            FieldSpec("arHln", 1L, 1L),
                            FieldSpec("arPln", 1L, 1L),
                            FieldSpec("arOp", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Arphdr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.arHrd)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.arPro)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.arHln)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.arPln)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.arOp)
                },
            )

        public fun typeLayout(): StructTypeLayout<Arphdr> = TYPE_LAYOUT
    }
}

public open class ShmidDs internal constructor(
    public var shmPerm: IpcPerm,
    public var shmSegsz: CInt,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: CShort,
    public var shmAtime: TimeT,
    public var shmAtimensec: CLong,
    public var shmDtime: TimeT,
    public var shmDtimensec: CLong,
    public var shmCtime: TimeT,
    public var shmCtimensec: CLong,
    shmInternalCtorArg: MutPtr,
) {
    public var shmInternal: MutPtr = shmInternalCtorArg
        internal set

    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmLpid, shmCpid, shmNattch, shmAtime, shmAtimensec, shmDtime, shmDtimensec, shmCtime, shmCtimensec, shmInternal)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_lpid: $shmLpid, shm_cpid: $shmCpid, shm_nattch: $shmNattch, shm_atime: $shmAtime, __shm_atimensec: $shmAtimensec, shm_dtime: $shmDtime, __shm_dtimensec: $shmDtimensec, shm_ctime: $shmCtime, __shm_ctimensec: $shmCtimensec, shm_internal: $shmInternal }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 2L, 2L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmAtimensec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmDtimensec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmCtimensec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmInternal", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtimensec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtimensec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtimensec")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtimensec"), value.shmAtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtimensec"), value.shmDtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtimensec"), value.shmCtimensec)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal"), value.shmInternal)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT

        public operator fun invoke(
            shmPerm: IpcPerm,
            shmSegsz: CInt,
            shmLpid: PidT,
            shmCpid: PidT,
            shmNattch: CShort,
            shmAtime: TimeT,
            shmAtimensec: CLong,
            shmDtime: TimeT,
            shmDtimensec: CLong,
            shmCtime: TimeT,
            shmCtimensec: CLong,
            shmInternal: MutPtr,
        ): ShmidDs =
            ShmidDs(
                shmPerm = shmPerm,
                shmSegsz = shmSegsz,
                shmLpid = shmLpid,
                shmCpid = shmCpid,
                shmNattch = shmNattch,
                shmAtime = shmAtime,
                shmAtimensec = shmAtimensec,
                shmDtime = shmDtime,
                shmDtimensec = shmDtimensec,
                shmCtime = shmCtime,
                shmCtimensec = shmCtimensec,
                shmInternalCtorArg = shmInternal,
            )
    }
}

// elf.h
public open class Elf32Phdr(
    public var pType: Elf32Word,
    public var pOffset: Elf32Off,
    public var pVaddr: Elf32Addr,
    public var pPaddr: Elf32Addr,
    public var pFilesz: Elf32Word,
    public var pMemsz: Elf32Word,
    public var pFlags: Elf32Word,
    public var pAlign: Elf32Word,
) {
    public open fun clone(): Elf32Phdr = Elf32Phdr(pType, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pFlags, pAlign)

    override fun toString(): String = "Elf32_Phdr { p_type: $pType, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_flags: $pFlags, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pOffset", 4L, 4L),
                            FieldSpec("pVaddr", 4L, 4L),
                            FieldSpec("pPaddr", 4L, 4L),
                            FieldSpec("pFilesz", 4L, 4L),
                            FieldSpec("pMemsz", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pAlign", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pVaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.pPaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pFilesz)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pMemsz)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.pFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Phdr> = TYPE_LAYOUT
    }
}

public open class Elf64Phdr(
    public var pType: Elf64Word,
    public var pFlags: Elf64Word,
    public var pOffset: Elf64Off,
    public var pVaddr: Elf64Addr,
    public var pPaddr: Elf64Addr,
    public var pFilesz: Elf64Xword,
    public var pMemsz: Elf64Xword,
    public var pAlign: Elf64Xword,
) {
    public open fun clone(): Elf64Phdr = Elf64Phdr(pType, pFlags, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pAlign)

    override fun toString(): String = "Elf64_Phdr { p_type: $pType, p_flags: $pFlags, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pOffset", 8L, 8L),
                            FieldSpec("pVaddr", 8L, 8L),
                            FieldSpec("pPaddr", 8L, 8L),
                            FieldSpec("pFilesz", 8L, 8L),
                            FieldSpec("pMemsz", 8L, 8L),
                            FieldSpec("pAlign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pVaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.pPaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.pFilesz)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pMemsz)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Phdr> = TYPE_LAYOUT
    }
}

// link.h
public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: ElfAddr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: ElfHalf,
) {
    public var dlpiName: ConstPtr = dlpiNameCtorArg
        internal set

    public var dlpiPhdr: ConstPtr = dlpiPhdrCtorArg
        internal set

    public open fun clone(): DlPhdrInfo = DlPhdrInfo(dlpiAddr, dlpiName, dlpiPhdr, dlpiPhnum)

    override fun toString(): String = "dl_phdr_info { dlpi_addr: $dlpiAddr, dlpi_name: $dlpiName, dlpi_phdr: $dlpiPhdr, dlpi_phnum: $dlpiPhnum }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlPhdrInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlPhdrInfo",
                    fields =
                        listOf(
                            FieldSpec("dlpiAddr", 8L, 8L),
                            FieldSpec("dlpiName", 8L, 8L),
                            FieldSpec("dlpiPhdr", 8L, 8L),
                            FieldSpec("dlpiPhnum", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlPhdrInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlPhdrInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dlpiAddr: ElfAddr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: ElfHalf,
        ): DlPhdrInfo =
            DlPhdrInfo(
                dlpiAddr = dlpiAddr,
                dlpiNameCtorArg = dlpiName,
                dlpiPhdrCtorArg = dlpiPhdr,
                dlpiPhnum = dlpiPhnum,
            )
    }
}

// sys/sysctl.h
public open class KinfoProc(
    public var pForw: ULong,
    public var pBack: ULong,
    public var pPaddr: ULong,
    public var pAddr: ULong,
    public var pFd: ULong,
    public var pStats: ULong,
    public var pLimit: ULong,
    public var pVmspace: ULong,
    public var pSigacts: ULong,
    public var pSess: ULong,
    public var pTsess: ULong,
    public var pRu: ULong,
    public var pEflag: Int,
    public var pExitsig: Int,
    public var pFlag: Int,
    public var pPid: Int,
    public var pPpid: Int,
    public var pSid: Int,
    public var pPgid: Int,
    public var pTpgid: Int,
    public var pUid: UInt,
    public var pRuid: UInt,
    public var pGid: UInt,
    public var pRgid: UInt,
    public var pGroups: UIntArray,
    public var pNgroups: Short,
    public var pJobc: Short,
    public var pTdev: UInt,
    public var pEstcpu: UInt,
    public var pRtimeSec: UInt,
    public var pRtimeUsec: UInt,
    public var pCpticks: Int,
    public var pPctcpu: UInt,
    public var pSwtime: UInt,
    public var pSlptime: UInt,
    public var pSchedflags: Int,
    public var pUticks: ULong,
    public var pSticks: ULong,
    public var pIticks: ULong,
    public var pTracep: ULong,
    public var pTraceflag: Int,
    public var pHoldcnt: Int,
    public var pSiglist: Int,
    public var pSigmask: UInt,
    public var pSigignore: UInt,
    public var pSigcatch: UInt,
    public var pStat: Byte,
    public var pPriority: UByte,
    public var pUsrpri: UByte,
    public var pNice: UByte,
    public var pXstat: UShort,
    public var pSpare: UShort,
    public var pComm: MutableList<CChar>,
    public var pWmesg: MutableList<CChar>,
    public var pWchan: ULong,
    public var pLogin: MutableList<CChar>,
    public var pVmRssize: Int,
    public var pVmTsize: Int,
    public var pVmDsize: Int,
    public var pVmSsize: Int,
    public var pUvalid: Long,
    public var pUstartSec: ULong,
    public var pUstartUsec: UInt,
    public var pUutimeSec: UInt,
    public var pUutimeUsec: UInt,
    public var pUstimeSec: UInt,
    public var pUstimeUsec: UInt,
    public var pUruMaxrss: ULong,
    public var pUruIxrss: ULong,
    public var pUruIdrss: ULong,
    public var pUruIsrss: ULong,
    public var pUruMinflt: ULong,
    public var pUruMajflt: ULong,
    public var pUruNswap: ULong,
    public var pUruInblock: ULong,
    public var pUruOublock: ULong,
    public var pUruMsgsnd: ULong,
    public var pUruMsgrcv: ULong,
    public var pUruNsignals: ULong,
    public var pUruNvcsw: ULong,
    public var pUruNivcsw: ULong,
    public var pUctimeSec: UInt,
    public var pUctimeUsec: UInt,
    public var pPsflags: UInt,
    public var pAcflag: UInt,
    public var pSvuid: UInt,
    public var pSvgid: UInt,
    public var pEmul: MutableList<CChar>,
    public var pRlimRssCur: ULong,
    public var pCpuid: ULong,
    public var pVmMapSize: ULong,
    public var pTid: Int,
    public var pRtableid: UInt,
    public var pPledge: ULong,
    public var pName: MutableList<CChar>,
) {
    public open fun clone(): KinfoProc = KinfoProc(pForw, pBack, pPaddr, pAddr, pFd, pStats, pLimit, pVmspace, pSigacts, pSess, pTsess, pRu, pEflag, pExitsig, pFlag, pPid, pPpid, pSid, pPgid, pTpgid, pUid, pRuid, pGid, pRgid, pGroups.copyOf(), pNgroups, pJobc, pTdev, pEstcpu, pRtimeSec, pRtimeUsec, pCpticks, pPctcpu, pSwtime, pSlptime, pSchedflags, pUticks, pSticks, pIticks, pTracep, pTraceflag, pHoldcnt, pSiglist, pSigmask, pSigignore, pSigcatch, pStat, pPriority, pUsrpri, pNice, pXstat, pSpare, pComm.toMutableList(), pWmesg.toMutableList(), pWchan, pLogin.toMutableList(), pVmRssize, pVmTsize, pVmDsize, pVmSsize, pUvalid, pUstartSec, pUstartUsec, pUutimeSec, pUutimeUsec, pUstimeSec, pUstimeUsec, pUruMaxrss, pUruIxrss, pUruIdrss, pUruIsrss, pUruMinflt, pUruMajflt, pUruNswap, pUruInblock, pUruOublock, pUruMsgsnd, pUruMsgrcv, pUruNsignals, pUruNvcsw, pUruNivcsw, pUctimeSec, pUctimeUsec, pPsflags, pAcflag, pSvuid, pSvgid, pEmul.toMutableList(), pRlimRssCur, pCpuid, pVmMapSize, pTid, pRtableid, pPledge, pName.toMutableList())

    override fun toString(): String = "kinfo_proc { p_forw: $pForw, p_back: $pBack, p_paddr: $pPaddr, p_addr: $pAddr, p_fd: $pFd, p_stats: $pStats, p_limit: $pLimit, p_vmspace: $pVmspace, p_sigacts: $pSigacts, p_sess: $pSess, p_tsess: $pTsess, p_ru: $pRu, p_eflag: $pEflag, p_exitsig: $pExitsig, p_flag: $pFlag, p_pid: $pPid, p_ppid: $pPpid, p_sid: $pSid, p__pgid: $pPgid, p_tpgid: $pTpgid, p_uid: $pUid, p_ruid: $pRuid, p_gid: $pGid, p_rgid: $pRgid, p_groups: ${pGroups.asList()}, p_ngroups: $pNgroups, p_jobc: $pJobc, p_tdev: $pTdev, p_estcpu: $pEstcpu, p_rtime_sec: $pRtimeSec, p_rtime_usec: $pRtimeUsec, p_cpticks: $pCpticks, p_pctcpu: $pPctcpu, p_swtime: $pSwtime, p_slptime: $pSlptime, p_schedflags: $pSchedflags, p_uticks: $pUticks, p_sticks: $pSticks, p_iticks: $pIticks, p_tracep: $pTracep, p_traceflag: $pTraceflag, p_holdcnt: $pHoldcnt, p_siglist: $pSiglist, p_sigmask: $pSigmask, p_sigignore: $pSigignore, p_sigcatch: $pSigcatch, p_stat: $pStat, p_priority: $pPriority, p_usrpri: $pUsrpri, p_nice: $pNice, p_xstat: $pXstat, p_spare: $pSpare, p_comm: $pComm, p_wmesg: $pWmesg, p_wchan: $pWchan, p_login: $pLogin, p_vm_rssize: $pVmRssize, p_vm_tsize: $pVmTsize, p_vm_dsize: $pVmDsize, p_vm_ssize: $pVmSsize, p_uvalid: $pUvalid, p_ustart_sec: $pUstartSec, p_ustart_usec: $pUstartUsec, p_uutime_sec: $pUutimeSec, p_uutime_usec: $pUutimeUsec, p_ustime_sec: $pUstimeSec, p_ustime_usec: $pUstimeUsec, p_uru_maxrss: $pUruMaxrss, p_uru_ixrss: $pUruIxrss, p_uru_idrss: $pUruIdrss, p_uru_isrss: $pUruIsrss, p_uru_minflt: $pUruMinflt, p_uru_majflt: $pUruMajflt, p_uru_nswap: $pUruNswap, p_uru_inblock: $pUruInblock, p_uru_oublock: $pUruOublock, p_uru_msgsnd: $pUruMsgsnd, p_uru_msgrcv: $pUruMsgrcv, p_uru_nsignals: $pUruNsignals, p_uru_nvcsw: $pUruNvcsw, p_uru_nivcsw: $pUruNivcsw, p_uctime_sec: $pUctimeSec, p_uctime_usec: $pUctimeUsec, p_psflags: $pPsflags, p_acflag: $pAcflag, p_svuid: $pSvuid, p_svgid: $pSvgid, p_emul: $pEmul, p_rlim_rss_cur: $pRlimRssCur, p_cpuid: $pCpuid, p_vm_map_size: $pVmMapSize, p_tid: $pTid, p_rtableid: $pRtableid, p_pledge: $pPledge, p_name: $pName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoProc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoProc",
                    fields =
                        listOf(
                            FieldSpec("pForw", 8L, 8L),
                            FieldSpec("pBack", 8L, 8L),
                            FieldSpec("pPaddr", 8L, 8L),
                            FieldSpec("pAddr", 8L, 8L),
                            FieldSpec("pFd", 8L, 8L),
                            FieldSpec("pStats", 8L, 8L),
                            FieldSpec("pLimit", 8L, 8L),
                            FieldSpec("pVmspace", 8L, 8L),
                            FieldSpec("pSigacts", 8L, 8L),
                            FieldSpec("pSess", 8L, 8L),
                            FieldSpec("pTsess", 8L, 8L),
                            FieldSpec("pRu", 8L, 8L),
                            FieldSpec("pEflag", 4L, 4L),
                            FieldSpec("pExitsig", 4L, 4L),
                            FieldSpec("pFlag", 4L, 4L),
                            FieldSpec("pPid", 4L, 4L),
                            FieldSpec("pPpid", 4L, 4L),
                            FieldSpec("pSid", 4L, 4L),
                            FieldSpec("pPgid", 4L, 4L),
                            FieldSpec("pTpgid", 4L, 4L),
                            FieldSpec("pUid", 4L, 4L),
                            FieldSpec("pRuid", 4L, 4L),
                            FieldSpec("pGid", 4L, 4L),
                            FieldSpec("pRgid", 4L, 4L),
                            FieldSpec("pGroups", ((KI_NGROUPS.toUsize()).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                            FieldSpec("pNgroups", 2L, 2L),
                            FieldSpec("pJobc", 2L, 2L),
                            FieldSpec("pTdev", 4L, 4L),
                            FieldSpec("pEstcpu", 4L, 4L),
                            FieldSpec("pRtimeSec", 4L, 4L),
                            FieldSpec("pRtimeUsec", 4L, 4L),
                            FieldSpec("pCpticks", 4L, 4L),
                            FieldSpec("pPctcpu", 4L, 4L),
                            FieldSpec("pSwtime", 4L, 4L),
                            FieldSpec("pSlptime", 4L, 4L),
                            FieldSpec("pSchedflags", 4L, 4L),
                            FieldSpec("pUticks", 8L, 8L),
                            FieldSpec("pSticks", 8L, 8L),
                            FieldSpec("pIticks", 8L, 8L),
                            FieldSpec("pTracep", 8L, 8L),
                            FieldSpec("pTraceflag", 4L, 4L),
                            FieldSpec("pHoldcnt", 4L, 4L),
                            FieldSpec("pSiglist", 4L, 4L),
                            FieldSpec("pSigmask", 4L, 4L),
                            FieldSpec("pSigignore", 4L, 4L),
                            FieldSpec("pSigcatch", 4L, 4L),
                            FieldSpec("pStat", 1L, 1L),
                            FieldSpec("pPriority", 1L, 1L),
                            FieldSpec("pUsrpri", 1L, 1L),
                            FieldSpec("pNice", 1L, 1L),
                            FieldSpec("pXstat", 2L, 2L),
                            FieldSpec("pSpare", 2L, 2L),
                            FieldSpec("pComm", ((KI_MAXCOMLEN.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("pWmesg", ((KI_WMESGLEN.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("pWchan", 8L, 8L),
                            FieldSpec("pLogin", ((KI_MAXLOGNAME.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("pVmRssize", 4L, 4L),
                            FieldSpec("pVmTsize", 4L, 4L),
                            FieldSpec("pVmDsize", 4L, 4L),
                            FieldSpec("pVmSsize", 4L, 4L),
                            FieldSpec("pUvalid", 8L, 8L),
                            FieldSpec("pUstartSec", 8L, 8L),
                            FieldSpec("pUstartUsec", 4L, 4L),
                            FieldSpec("pUutimeSec", 4L, 4L),
                            FieldSpec("pUutimeUsec", 4L, 4L),
                            FieldSpec("pUstimeSec", 4L, 4L),
                            FieldSpec("pUstimeUsec", 4L, 4L),
                            FieldSpec("pUruMaxrss", 8L, 8L),
                            FieldSpec("pUruIxrss", 8L, 8L),
                            FieldSpec("pUruIdrss", 8L, 8L),
                            FieldSpec("pUruIsrss", 8L, 8L),
                            FieldSpec("pUruMinflt", 8L, 8L),
                            FieldSpec("pUruMajflt", 8L, 8L),
                            FieldSpec("pUruNswap", 8L, 8L),
                            FieldSpec("pUruInblock", 8L, 8L),
                            FieldSpec("pUruOublock", 8L, 8L),
                            FieldSpec("pUruMsgsnd", 8L, 8L),
                            FieldSpec("pUruMsgrcv", 8L, 8L),
                            FieldSpec("pUruNsignals", 8L, 8L),
                            FieldSpec("pUruNvcsw", 8L, 8L),
                            FieldSpec("pUruNivcsw", 8L, 8L),
                            FieldSpec("pUctimeSec", 4L, 4L),
                            FieldSpec("pUctimeUsec", 4L, 4L),
                            FieldSpec("pPsflags", 4L, 4L),
                            FieldSpec("pAcflag", 4L, 4L),
                            FieldSpec("pSvuid", 4L, 4L),
                            FieldSpec("pSvgid", 4L, 4L),
                            FieldSpec("pEmul", ((KI_EMULNAMELEN.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("pRlimRssCur", 8L, 8L),
                            FieldSpec("pCpuid", 8L, 8L),
                            FieldSpec("pVmMapSize", 8L, 8L),
                            FieldSpec("pTid", 4L, 4L),
                            FieldSpec("pRtableid", 4L, 4L),
                            FieldSpec("pPledge", 8L, 8L),
                            FieldSpec("pName", ((KI_MAXCOMLEN.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoProc(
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
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 100L),
                        (PrimitiveLayouts.I32).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 108L),
                        (PrimitiveLayouts.I32).readNative(addr + 112L),
                        (PrimitiveLayouts.I32).readNative(addr + 116L),
                        (PrimitiveLayouts.I32).readNative(addr + 120L),
                        (PrimitiveLayouts.I32).readNative(addr + 124L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 132L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.U32).readNative(addr + 140L),
                        (PrimitiveArrayLayouts.uIntArray((KI_NGROUPS.toUsize()).toIndex())).readNative(addr + 144L),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNgroups")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pJobc")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTdev")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEstcpu")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeUsec")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpticks")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPctcpu")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSwtime")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSlptime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSchedflags")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUticks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSticks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pIticks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTracep")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTraceflag")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pHoldcnt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSiglist")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigmask")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigignore")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigcatch")),
                        (PrimitiveLayouts.I8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pStat")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPriority")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUsrpri")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNice")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pXstat")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSpare")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_MAXCOMLEN.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pComm")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_WMESGLEN.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWmesg")).toMutableList(),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWchan")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_MAXLOGNAME.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pLogin")).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmRssize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmTsize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmDsize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmSsize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUvalid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartUsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeUsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeUsec")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMaxrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIxrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIdrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIsrss")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMinflt")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMajflt")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNswap")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruInblock")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruOublock")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgsnd")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgrcv")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNsignals")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNvcsw")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNivcsw")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeSec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeUsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPsflags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pAcflag")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvuid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvgid")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_EMULNAMELEN.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEmul")).toMutableList(),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRlimRssCur")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpuid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmMapSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtableid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPledge")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_MAXCOMLEN.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pName")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.pForw)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pBack)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pPaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.pAddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.pFd)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pStats)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.pLimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.pVmspace)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.pSigacts)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.pSess)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.pTsess)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.pRu)
                    (PrimitiveLayouts.I32).writeNative(addr + 96L, value.pEflag)
                    (PrimitiveLayouts.I32).writeNative(addr + 100L, value.pExitsig)
                    (PrimitiveLayouts.I32).writeNative(addr + 104L, value.pFlag)
                    (PrimitiveLayouts.I32).writeNative(addr + 108L, value.pPid)
                    (PrimitiveLayouts.I32).writeNative(addr + 112L, value.pPpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 116L, value.pSid)
                    (PrimitiveLayouts.I32).writeNative(addr + 120L, value.pPgid)
                    (PrimitiveLayouts.I32).writeNative(addr + 124L, value.pTpgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.pUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 132L, value.pRuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.pGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 140L, value.pRgid)
                    (PrimitiveArrayLayouts.uIntArray((KI_NGROUPS.toUsize()).toIndex())).writeNative(addr + 144L, value.pGroups)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNgroups"), value.pNgroups)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pJobc"), value.pJobc)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTdev"), value.pTdev)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEstcpu"), value.pEstcpu)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeSec"), value.pRtimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtimeUsec"), value.pRtimeUsec)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpticks"), value.pCpticks)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPctcpu"), value.pPctcpu)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSwtime"), value.pSwtime)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSlptime"), value.pSlptime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSchedflags"), value.pSchedflags)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUticks"), value.pUticks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSticks"), value.pSticks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pIticks"), value.pIticks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTracep"), value.pTracep)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTraceflag"), value.pTraceflag)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pHoldcnt"), value.pHoldcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSiglist"), value.pSiglist)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigmask"), value.pSigmask)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigignore"), value.pSigignore)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSigcatch"), value.pSigcatch)
                    (PrimitiveLayouts.I8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pStat"), value.pStat)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPriority"), value.pPriority)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUsrpri"), value.pUsrpri)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pNice"), value.pNice)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pXstat"), value.pXstat)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSpare"), value.pSpare)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_MAXCOMLEN.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pComm"), value.pComm)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_WMESGLEN.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWmesg"), value.pWmesg)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pWchan"), value.pWchan)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_MAXLOGNAME.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pLogin"), value.pLogin)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmRssize"), value.pVmRssize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmTsize"), value.pVmTsize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmDsize"), value.pVmDsize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmSsize"), value.pVmSsize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUvalid"), value.pUvalid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartSec"), value.pUstartSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstartUsec"), value.pUstartUsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeSec"), value.pUutimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUutimeUsec"), value.pUutimeUsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeSec"), value.pUstimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUstimeUsec"), value.pUstimeUsec)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMaxrss"), value.pUruMaxrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIxrss"), value.pUruIxrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIdrss"), value.pUruIdrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruIsrss"), value.pUruIsrss)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMinflt"), value.pUruMinflt)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMajflt"), value.pUruMajflt)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNswap"), value.pUruNswap)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruInblock"), value.pUruInblock)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruOublock"), value.pUruOublock)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgsnd"), value.pUruMsgsnd)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruMsgrcv"), value.pUruMsgrcv)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNsignals"), value.pUruNsignals)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNvcsw"), value.pUruNvcsw)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUruNivcsw"), value.pUruNivcsw)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeSec"), value.pUctimeSec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pUctimeUsec"), value.pUctimeUsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPsflags"), value.pPsflags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pAcflag"), value.pAcflag)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvuid"), value.pSvuid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pSvgid"), value.pSvgid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_EMULNAMELEN.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pEmul"), value.pEmul)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRlimRssCur"), value.pRlimRssCur)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pCpuid"), value.pCpuid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVmMapSize"), value.pVmMapSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pTid"), value.pTid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pRtableid"), value.pRtableid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPledge"), value.pPledge)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (KI_MAXCOMLEN.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pName"), value.pName)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoProc> = TYPE_LAYOUT
    }
}

public open class KinfoVmentry(
    public var kveStart: CUlong,
    public var kveEnd: CUlong,
    public var kveGuard: CUlong,
    public var kveFspace: CUlong,
    public var kveFspaceAugment: CUlong,
    public var kveOffset: ULong,
    public var kveWiredCount: CInt,
    public var kveEtype: CInt,
    public var kveProtection: CInt,
    public var kveMaxProtection: CInt,
    public var kveAdvice: CInt,
    public var kveInheritance: CInt,
    public var kveFlags: UByte,
) {
    public open fun clone(): KinfoVmentry = KinfoVmentry(kveStart, kveEnd, kveGuard, kveFspace, kveFspaceAugment, kveOffset, kveWiredCount, kveEtype, kveProtection, kveMaxProtection, kveAdvice, kveInheritance, kveFlags)

    override fun toString(): String = "kinfo_vmentry { kve_start: $kveStart, kve_end: $kveEnd, kve_guard: $kveGuard, kve_fspace: $kveFspace, kve_fspace_augment: $kveFspaceAugment, kve_offset: $kveOffset, kve_wired_count: $kveWiredCount, kve_etype: $kveEtype, kve_protection: $kveProtection, kve_max_protection: $kveMaxProtection, kve_advice: $kveAdvice, kve_inheritance: $kveInheritance, kve_flags: $kveFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<KinfoVmentry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "KinfoVmentry",
                    fields =
                        listOf(
                            FieldSpec("kveStart", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("kveEnd", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("kveGuard", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("kveFspace", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("kveFspaceAugment", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("kveOffset", 8L, 8L),
                            FieldSpec("kveWiredCount", 4L, 4L),
                            FieldSpec("kveEtype", 4L, 4L),
                            FieldSpec("kveProtection", 4L, 4L),
                            FieldSpec("kveMaxProtection", 4L, 4L),
                            FieldSpec("kveAdvice", 4L, 4L),
                            FieldSpec("kveInheritance", 4L, 4L),
                            FieldSpec("kveFlags", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    KinfoVmentry(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveStart")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveEnd")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveGuard")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveFspace")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveFspaceAugment")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveOffset")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveWiredCount")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveEtype")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveProtection")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveMaxProtection")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveAdvice")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveInheritance")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveStart"), value.kveStart)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveEnd"), value.kveEnd)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveGuard"), value.kveGuard)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveFspace"), value.kveFspace)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveFspaceAugment"), value.kveFspaceAugment)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveOffset"), value.kveOffset)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveWiredCount"), value.kveWiredCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveEtype"), value.kveEtype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveProtection"), value.kveProtection)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveMaxProtection"), value.kveMaxProtection)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveAdvice"), value.kveAdvice)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveInheritance"), value.kveInheritance)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kveFlags"), value.kveFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<KinfoVmentry> = TYPE_LAYOUT
    }
}

public open class PtraceState(
    public var peReportEvent: CInt,
    public var peOtherPid: PidT,
    public var peTid: PidT,
) {
    public open fun clone(): PtraceState = PtraceState(peReportEvent, peOtherPid, peTid)

    override fun toString(): String = "ptrace_state { pe_report_event: $peReportEvent, pe_other_pid: $peOtherPid, pe_tid: $peTid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceState> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceState",
                    fields =
                        listOf(
                            FieldSpec("peReportEvent", 4L, 4L),
                            FieldSpec("peOtherPid", 4L, 4L),
                            FieldSpec("peTid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceState(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.peReportEvent)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.peOtherPid)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.peTid)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceState> = TYPE_LAYOUT
    }
}

public open class PtraceThreadState(
    public var ptsTid: PidT,
    public var ptsName: MutableList<CChar>,
) {
    public open fun clone(): PtraceThreadState = PtraceThreadState(ptsTid, ptsName.toMutableList())

    override fun toString(): String = "ptrace_thread_state { pts_tid: $ptsTid, pts_name: $ptsName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceThreadState> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceThreadState",
                    fields =
                        listOf(
                            FieldSpec("ptsTid", 4L, 4L),
                            FieldSpec("ptsName", ((PT_PTS_NAMELEN.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceThreadState(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PT_PTS_NAMELEN.toUsize()).toIndex())).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.ptsTid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PT_PTS_NAMELEN.toUsize()).toIndex())).writeNative(addr + 4L, value.ptsName)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceThreadState> = TYPE_LAYOUT
    }
}

// search.h
public open class Entry internal constructor(
    keyCtorArg: MutPtr,
    dataCtorArg: MutPtr,
) {
    public var key: MutPtr = keyCtorArg
        internal set

    public var data: MutPtr = dataCtorArg
        internal set

    public open fun clone(): Entry = Entry(key, data)

    override fun toString(): String = "entry { key: $key, data: $data }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Entry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Entry",
                    fields =
                        listOf(
                            FieldSpec("key", 8L, 8L),
                            FieldSpec("data", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Entry(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.key)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<Entry> = TYPE_LAYOUT

        public operator fun invoke(
            key: MutPtr,
            data: MutPtr,
        ): Entry =
            Entry(
                keyCtorArg = key,
                dataCtorArg = data,
            )
    }
}

public open class Ifreq(
    public var ifrName: MutableList<CChar>,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName.toMutableList(), ifrIfru)

    override fun toString(): String = "ifreq { ifr_name: $ifrName, ifr_ifru: $ifrIfru }"

    public companion object
}

public open class TcpInfo(
    public var tcpiState: UByte,
    public var tcpiCaState: UByte,
    public var tcpiRetransmits: UByte,
    public var tcpiProbes: UByte,
    public var tcpiBackoff: UByte,
    public var tcpiOptions: UByte,
    public var tcpiSndWscale: UByte,
    public var tcpiRcvWscale: UByte,
    public var tcpiRto: UInt,
    public var tcpiAto: UInt,
    public var tcpiSndMss: UInt,
    public var tcpiRcvMss: UInt,
    public var tcpiUnacked: UInt,
    public var tcpiSacked: UInt,
    public var tcpiLost: UInt,
    public var tcpiRetrans: UInt,
    public var tcpiFackets: UInt,
    public var tcpiLastDataSent: UInt,
    public var tcpiLastAckSent: UInt,
    public var tcpiLastDataRecv: UInt,
    public var tcpiLastAckRecv: UInt,
    public var tcpiPmtu: UInt,
    public var tcpiRcvSsthresh: UInt,
    public var tcpiRtt: UInt,
    public var tcpiRttvar: UInt,
    public var tcpiSndSsthresh: UInt,
    public var tcpiSndCwnd: UInt,
    public var tcpiAdvmss: UInt,
    public var tcpiReordering: UInt,
    public var tcpiRcvRtt: UInt,
    public var tcpiRcvSpace: UInt,
    public var tcpiSndWnd: UInt,
    public var tcpiSndNxt: UInt,
    public var tcpiRcvNxt: UInt,
    public var tcpiToeTid: UInt,
    public var tcpiSndRexmitpack: UInt,
    public var tcpiRcvOoopack: UInt,
    public var tcpiSndZerowin: UInt,
    public var tcpiRttmin: UInt,
    public var tcpiMaxSndwnd: UInt,
    public var tcpiRcvAdv: UInt,
    public var tcpiRcvUp: UInt,
    public var tcpiSndUna: UInt,
    public var tcpiSndUp: UInt,
    public var tcpiSndWl1: UInt,
    public var tcpiSndWl2: UInt,
    public var tcpiSndMax: UInt,
    public var tcpiTsRecent: UInt,
    public var tcpiTsRecentAge: UInt,
    public var tcpiRfbufCnt: UInt,
    public var tcpiRfbufTs: UInt,
    public var tcpiSoRcvSbCc: UInt,
    public var tcpiSoRcvSbHiwat: UInt,
    public var tcpiSoRcvSbLowat: UInt,
    public var tcpiSoRcvSbWat: UInt,
    public var tcpiSoSndSbCc: UInt,
    public var tcpiSoSndSbHiwat: UInt,
    public var tcpiSoSndSbLowat: UInt,
    public var tcpiSoSndSbWat: UInt,
) {
    public open fun clone(): TcpInfo = TcpInfo(tcpiState, tcpiCaState, tcpiRetransmits, tcpiProbes, tcpiBackoff, tcpiOptions, tcpiSndWscale, tcpiRcvWscale, tcpiRto, tcpiAto, tcpiSndMss, tcpiRcvMss, tcpiUnacked, tcpiSacked, tcpiLost, tcpiRetrans, tcpiFackets, tcpiLastDataSent, tcpiLastAckSent, tcpiLastDataRecv, tcpiLastAckRecv, tcpiPmtu, tcpiRcvSsthresh, tcpiRtt, tcpiRttvar, tcpiSndSsthresh, tcpiSndCwnd, tcpiAdvmss, tcpiReordering, tcpiRcvRtt, tcpiRcvSpace, tcpiSndWnd, tcpiSndNxt, tcpiRcvNxt, tcpiToeTid, tcpiSndRexmitpack, tcpiRcvOoopack, tcpiSndZerowin, tcpiRttmin, tcpiMaxSndwnd, tcpiRcvAdv, tcpiRcvUp, tcpiSndUna, tcpiSndUp, tcpiSndWl1, tcpiSndWl2, tcpiSndMax, tcpiTsRecent, tcpiTsRecentAge, tcpiRfbufCnt, tcpiRfbufTs, tcpiSoRcvSbCc, tcpiSoRcvSbHiwat, tcpiSoRcvSbLowat, tcpiSoRcvSbWat, tcpiSoSndSbCc, tcpiSoSndSbHiwat, tcpiSoSndSbLowat, tcpiSoSndSbWat)

    override fun toString(): String = "tcp_info { tcpi_state: $tcpiState, __tcpi_ca_state: $tcpiCaState, __tcpi_retransmits: $tcpiRetransmits, __tcpi_probes: $tcpiProbes, __tcpi_backoff: $tcpiBackoff, tcpi_options: $tcpiOptions, tcpi_snd_wscale: $tcpiSndWscale, tcpi_rcv_wscale: $tcpiRcvWscale, tcpi_rto: $tcpiRto, __tcpi_ato: $tcpiAto, tcpi_snd_mss: $tcpiSndMss, tcpi_rcv_mss: $tcpiRcvMss, __tcpi_unacked: $tcpiUnacked, __tcpi_sacked: $tcpiSacked, __tcpi_lost: $tcpiLost, __tcpi_retrans: $tcpiRetrans, __tcpi_fackets: $tcpiFackets, tcpi_last_data_sent: $tcpiLastDataSent, tcpi_last_ack_sent: $tcpiLastAckSent, tcpi_last_data_recv: $tcpiLastDataRecv, tcpi_last_ack_recv: $tcpiLastAckRecv, __tcpi_pmtu: $tcpiPmtu, __tcpi_rcv_ssthresh: $tcpiRcvSsthresh, tcpi_rtt: $tcpiRtt, tcpi_rttvar: $tcpiRttvar, tcpi_snd_ssthresh: $tcpiSndSsthresh, tcpi_snd_cwnd: $tcpiSndCwnd, __tcpi_advmss: $tcpiAdvmss, __tcpi_reordering: $tcpiReordering, __tcpi_rcv_rtt: $tcpiRcvRtt, tcpi_rcv_space: $tcpiRcvSpace, tcpi_snd_wnd: $tcpiSndWnd, tcpi_snd_nxt: $tcpiSndNxt, tcpi_rcv_nxt: $tcpiRcvNxt, tcpi_toe_tid: $tcpiToeTid, tcpi_snd_rexmitpack: $tcpiSndRexmitpack, tcpi_rcv_ooopack: $tcpiRcvOoopack, tcpi_snd_zerowin: $tcpiSndZerowin, tcpi_rttmin: $tcpiRttmin, tcpi_max_sndwnd: $tcpiMaxSndwnd, tcpi_rcv_adv: $tcpiRcvAdv, tcpi_rcv_up: $tcpiRcvUp, tcpi_snd_una: $tcpiSndUna, tcpi_snd_up: $tcpiSndUp, tcpi_snd_wl1: $tcpiSndWl1, tcpi_snd_wl2: $tcpiSndWl2, tcpi_snd_max: $tcpiSndMax, tcpi_ts_recent: $tcpiTsRecent, tcpi_ts_recent_age: $tcpiTsRecentAge, tcpi_rfbuf_cnt: $tcpiRfbufCnt, tcpi_rfbuf_ts: $tcpiRfbufTs, tcpi_so_rcv_sb_cc: $tcpiSoRcvSbCc, tcpi_so_rcv_sb_hiwat: $tcpiSoRcvSbHiwat, tcpi_so_rcv_sb_lowat: $tcpiSoRcvSbLowat, tcpi_so_rcv_sb_wat: $tcpiSoRcvSbWat, tcpi_so_snd_sb_cc: $tcpiSoSndSbCc, tcpi_so_snd_sb_hiwat: $tcpiSoSndSbHiwat, tcpi_so_snd_sb_lowat: $tcpiSoSndSbLowat, tcpi_so_snd_sb_wat: $tcpiSoSndSbWat }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TcpInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TcpInfo",
                    fields =
                        listOf(
                            FieldSpec("tcpiState", 1L, 1L),
                            FieldSpec("tcpiCaState", 1L, 1L),
                            FieldSpec("tcpiRetransmits", 1L, 1L),
                            FieldSpec("tcpiProbes", 1L, 1L),
                            FieldSpec("tcpiBackoff", 1L, 1L),
                            FieldSpec("tcpiOptions", 1L, 1L),
                            FieldSpec("tcpiSndWscale", 1L, 1L),
                            FieldSpec("tcpiRcvWscale", 1L, 1L),
                            FieldSpec("tcpiRto", 4L, 4L),
                            FieldSpec("tcpiAto", 4L, 4L),
                            FieldSpec("tcpiSndMss", 4L, 4L),
                            FieldSpec("tcpiRcvMss", 4L, 4L),
                            FieldSpec("tcpiUnacked", 4L, 4L),
                            FieldSpec("tcpiSacked", 4L, 4L),
                            FieldSpec("tcpiLost", 4L, 4L),
                            FieldSpec("tcpiRetrans", 4L, 4L),
                            FieldSpec("tcpiFackets", 4L, 4L),
                            FieldSpec("tcpiLastDataSent", 4L, 4L),
                            FieldSpec("tcpiLastAckSent", 4L, 4L),
                            FieldSpec("tcpiLastDataRecv", 4L, 4L),
                            FieldSpec("tcpiLastAckRecv", 4L, 4L),
                            FieldSpec("tcpiPmtu", 4L, 4L),
                            FieldSpec("tcpiRcvSsthresh", 4L, 4L),
                            FieldSpec("tcpiRtt", 4L, 4L),
                            FieldSpec("tcpiRttvar", 4L, 4L),
                            FieldSpec("tcpiSndSsthresh", 4L, 4L),
                            FieldSpec("tcpiSndCwnd", 4L, 4L),
                            FieldSpec("tcpiAdvmss", 4L, 4L),
                            FieldSpec("tcpiReordering", 4L, 4L),
                            FieldSpec("tcpiRcvRtt", 4L, 4L),
                            FieldSpec("tcpiRcvSpace", 4L, 4L),
                            FieldSpec("tcpiSndWnd", 4L, 4L),
                            FieldSpec("tcpiSndNxt", 4L, 4L),
                            FieldSpec("tcpiRcvNxt", 4L, 4L),
                            FieldSpec("tcpiToeTid", 4L, 4L),
                            FieldSpec("tcpiSndRexmitpack", 4L, 4L),
                            FieldSpec("tcpiRcvOoopack", 4L, 4L),
                            FieldSpec("tcpiSndZerowin", 4L, 4L),
                            FieldSpec("tcpiRttmin", 4L, 4L),
                            FieldSpec("tcpiMaxSndwnd", 4L, 4L),
                            FieldSpec("tcpiRcvAdv", 4L, 4L),
                            FieldSpec("tcpiRcvUp", 4L, 4L),
                            FieldSpec("tcpiSndUna", 4L, 4L),
                            FieldSpec("tcpiSndUp", 4L, 4L),
                            FieldSpec("tcpiSndWl1", 4L, 4L),
                            FieldSpec("tcpiSndWl2", 4L, 4L),
                            FieldSpec("tcpiSndMax", 4L, 4L),
                            FieldSpec("tcpiTsRecent", 4L, 4L),
                            FieldSpec("tcpiTsRecentAge", 4L, 4L),
                            FieldSpec("tcpiRfbufCnt", 4L, 4L),
                            FieldSpec("tcpiRfbufTs", 4L, 4L),
                            FieldSpec("tcpiSoRcvSbCc", 4L, 4L),
                            FieldSpec("tcpiSoRcvSbHiwat", 4L, 4L),
                            FieldSpec("tcpiSoRcvSbLowat", 4L, 4L),
                            FieldSpec("tcpiSoRcvSbWat", 4L, 4L),
                            FieldSpec("tcpiSoSndSbCc", 4L, 4L),
                            FieldSpec("tcpiSoSndSbHiwat", 4L, 4L),
                            FieldSpec("tcpiSoSndSbLowat", 4L, 4L),
                            FieldSpec("tcpiSoSndSbWat", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TcpInfo(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U32).readNative(addr + 72L),
                        (PrimitiveLayouts.U32).readNative(addr + 76L),
                        (PrimitiveLayouts.U32).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 84L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveLayouts.U32).readNative(addr + 108L),
                        (PrimitiveLayouts.U32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (PrimitiveLayouts.U32).readNative(addr + 124L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 132L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.U32).readNative(addr + 140L),
                        (PrimitiveLayouts.U32).readNative(addr + 144L),
                        (PrimitiveLayouts.U32).readNative(addr + 148L),
                        (PrimitiveLayouts.U32).readNative(addr + 152L),
                        (PrimitiveLayouts.U32).readNative(addr + 156L),
                        (PrimitiveLayouts.U32).readNative(addr + 160L),
                        (PrimitiveLayouts.U32).readNative(addr + 164L),
                        (PrimitiveLayouts.U32).readNative(addr + 168L),
                        (PrimitiveLayouts.U32).readNative(addr + 172L),
                        (PrimitiveLayouts.U32).readNative(addr + 176L),
                        (PrimitiveLayouts.U32).readNative(addr + 180L),
                        (PrimitiveLayouts.U32).readNative(addr + 184L),
                        (PrimitiveLayouts.U32).readNative(addr + 188L),
                        (PrimitiveLayouts.U32).readNative(addr + 192L),
                        (PrimitiveLayouts.U32).readNative(addr + 196L),
                        (PrimitiveLayouts.U32).readNative(addr + 200L),
                        (PrimitiveLayouts.U32).readNative(addr + 204L),
                        (PrimitiveLayouts.U32).readNative(addr + 208L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.tcpiState)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.tcpiCaState)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.tcpiRetransmits)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.tcpiProbes)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.tcpiBackoff)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.tcpiOptions)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.tcpiSndWscale)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.tcpiRcvWscale)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tcpiRto)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tcpiAto)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.tcpiSndMss)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tcpiRcvMss)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.tcpiUnacked)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.tcpiSacked)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.tcpiLost)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.tcpiRetrans)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.tcpiFackets)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.tcpiLastDataSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.tcpiLastAckSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.tcpiLastDataRecv)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.tcpiLastAckRecv)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.tcpiPmtu)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.tcpiRcvSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.tcpiRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 72L, value.tcpiRttvar)
                    (PrimitiveLayouts.U32).writeNative(addr + 76L, value.tcpiSndSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 80L, value.tcpiSndCwnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 84L, value.tcpiAdvmss)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.tcpiReordering)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.tcpiRcvRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.tcpiRcvSpace)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.tcpiSndWnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.tcpiSndNxt)
                    (PrimitiveLayouts.U32).writeNative(addr + 108L, value.tcpiRcvNxt)
                    (PrimitiveLayouts.U32).writeNative(addr + 112L, value.tcpiToeTid)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.tcpiSndRexmitpack)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.tcpiRcvOoopack)
                    (PrimitiveLayouts.U32).writeNative(addr + 124L, value.tcpiSndZerowin)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.tcpiRttmin)
                    (PrimitiveLayouts.U32).writeNative(addr + 132L, value.tcpiMaxSndwnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.tcpiRcvAdv)
                    (PrimitiveLayouts.U32).writeNative(addr + 140L, value.tcpiRcvUp)
                    (PrimitiveLayouts.U32).writeNative(addr + 144L, value.tcpiSndUna)
                    (PrimitiveLayouts.U32).writeNative(addr + 148L, value.tcpiSndUp)
                    (PrimitiveLayouts.U32).writeNative(addr + 152L, value.tcpiSndWl1)
                    (PrimitiveLayouts.U32).writeNative(addr + 156L, value.tcpiSndWl2)
                    (PrimitiveLayouts.U32).writeNative(addr + 160L, value.tcpiSndMax)
                    (PrimitiveLayouts.U32).writeNative(addr + 164L, value.tcpiTsRecent)
                    (PrimitiveLayouts.U32).writeNative(addr + 168L, value.tcpiTsRecentAge)
                    (PrimitiveLayouts.U32).writeNative(addr + 172L, value.tcpiRfbufCnt)
                    (PrimitiveLayouts.U32).writeNative(addr + 176L, value.tcpiRfbufTs)
                    (PrimitiveLayouts.U32).writeNative(addr + 180L, value.tcpiSoRcvSbCc)
                    (PrimitiveLayouts.U32).writeNative(addr + 184L, value.tcpiSoRcvSbHiwat)
                    (PrimitiveLayouts.U32).writeNative(addr + 188L, value.tcpiSoRcvSbLowat)
                    (PrimitiveLayouts.U32).writeNative(addr + 192L, value.tcpiSoRcvSbWat)
                    (PrimitiveLayouts.U32).writeNative(addr + 196L, value.tcpiSoSndSbCc)
                    (PrimitiveLayouts.U32).writeNative(addr + 200L, value.tcpiSoSndSbHiwat)
                    (PrimitiveLayouts.U32).writeNative(addr + 204L, value.tcpiSoSndSbLowat)
                    (PrimitiveLayouts.U32).writeNative(addr + 208L, value.tcpiSoSndSbWat)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpInfo> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dFileno: InoT,
    public var dOff: OffT,
    public var dReclen: UShort,
    public var dType: UByte,
    public var dNamlen: UByte,
    public var dPadding: UByteArray,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dFileno, dOff, dReclen, dType, dNamlen, dPadding.copyOf(), dName.toMutableList())

    override fun toString(): String = "dirent { d_fileno: $dFileno, d_off: $dOff, d_reclen: $dReclen, d_type: $dType, d_namlen: $dNamlen, __d_padding: ${dPadding.asList()}, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dFileno", 8L, 8L),
                            FieldSpec("dOff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dNamlen", 1L, 1L),
                            FieldSpec("dPadding", 4L, 1L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U8).readNative(addr + 18L),
                        (PrimitiveLayouts.U8).readNative(addr + 19L),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 20L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 24L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dFileno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U8).writeNative(addr + 18L, value.dType)
                    (PrimitiveLayouts.U8).writeNative(addr + 19L, value.dNamlen)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + 20L, value.dPadding)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 24L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssLen: UByte,
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssPad2: Long,
    public var ssPad3: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1.copyOf(), ssPad2, ssPad3.copyOf())

    override fun toString(): String = "sockaddr_storage { ss_len: $ssLen, ss_family: $ssFamily, __ss_pad1: ${ssPad1.asList()}, __ss_pad2: $ssPad2, __ss_pad3: ${ssPad3.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssLen", 1L, 1L),
                            FieldSpec("ssFamily", 1L, 1L),
                            FieldSpec("ssPad1", 6L, 1L),
                            FieldSpec("ssPad2", 8L, 8L),
                            FieldSpec("ssPad3", 240L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(240)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssPad2)
                    (PrimitiveArrayLayouts.uByteArray(240)).writeNative(addr + 16L, value.ssPad3)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    internal var siCode: CInt,
    internal var siErrno: CInt,
    internal var siAddr: MutPtr,
    public var pad: UByteArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siCode, siErrno, siAddr, pad.copyOf())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_code: $siCode, si_errno: $siErrno, si_addr: $siAddr, __pad: ${pad.asList()} }"

    public open fun siAddr(): MutPtr = this.siAddr

    public open fun siCode(): CInt = this.siCode

    public open fun siErrno(): CInt = this.siErrno

    public open fun siPid(): PidT {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siCode: CInt,
            public var siErrno: CInt,
            public var pad: MutableList<CInt>,
            public var pid: PidT,
        )
        fun localTypeLayoutL747C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("pad", ((SI_PAD).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("pid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).readNative(addr + 12L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + structLayout.offsetOf("pid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siErrno)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).writeNative(addr + 12L, value.pad)
                    (PrimitiveLayouts.I32).writeNative(addr + structLayout.offsetOf("pid"), value.pid)
                },
            )
        }
        return (localTypeLayoutL747C15()).readNative(((constPtrFromRustCast(this)).cast()).rawAddress).pid
    }

    public open fun siUid(): UidT {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siCode: CInt,
            public var siErrno: CInt,
            public var pad: MutableList<CInt>,
            public var pid: PidT,
            public var uid: UidT,
        )
        fun localTypeLayoutL759C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("pad", ((SI_PAD).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).readNative(addr + 12L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + structLayout.offsetOf("pid")),
                        (PrimitiveLayouts.U32).readNative(addr + structLayout.offsetOf("uid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siErrno)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).writeNative(addr + 12L, value.pad)
                    (PrimitiveLayouts.I32).writeNative(addr + structLayout.offsetOf("pid"), value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + structLayout.offsetOf("uid"), value.uid)
                },
            )
        }
        return (localTypeLayoutL759C15()).readNative(((constPtrFromRustCast(this)).cast()).rawAddress).uid
    }

    public open fun siValue(): Sigval {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siCode: CInt,
            public var siErrno: CInt,
            public var pad: MutableList<CInt>,
            public var pid: PidT,
            public var uid: UidT,
            public var value: Sigval,
        )
        fun localTypeLayoutL772C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("pad", ((SI_PAD).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("value", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).readNative(addr + 12L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + structLayout.offsetOf("pid")),
                        (PrimitiveLayouts.U32).readNative(addr + structLayout.offsetOf("uid")),
                        (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("value")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siErrno)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).writeNative(addr + 12L, value.pad)
                    (PrimitiveLayouts.I32).writeNative(addr + structLayout.offsetOf("pid"), value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + structLayout.offsetOf("uid"), value.uid)
                    (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("value"), value.value)
                },
            )
        }
        return (localTypeLayoutL772C15()).readNative(((constPtrFromRustCast(this)).cast()).rawAddress).value
    }

    public open fun siStatus(): CInt {
        open class SiginfoProc(
            public var siSigno: CInt,
            public var siCode: CInt,
            public var siErrno: CInt,
            public var pad: MutableList<CInt>,
            public var pid: PidT,
            public var uid: UidT,
            public var utime: ClockT,
            public var stime: ClockT,
            public var status: CInt,
        )
        fun localTypeLayoutL786C15(): StructTypeLayout<SiginfoProc> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoProc",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("pad", ((SI_PAD).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("utime", 8L, 8L),
                            FieldSpec("stime", 8L, 8L),
                            FieldSpec("status", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoProc(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).readNative(addr + 12L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + structLayout.offsetOf("pid")),
                        (PrimitiveLayouts.U32).readNative(addr + structLayout.offsetOf("uid")),
                        (PrimitiveLayouts.I64).readNative(addr + structLayout.offsetOf("utime")),
                        (PrimitiveLayouts.I64).readNative(addr + structLayout.offsetOf("stime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + structLayout.offsetOf("status")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siErrno)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, SI_PAD.toIndex())).writeNative(addr + 12L, value.pad)
                    (PrimitiveLayouts.I32).writeNative(addr + structLayout.offsetOf("pid"), value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + structLayout.offsetOf("uid"), value.uid)
                    (PrimitiveLayouts.I64).writeNative(addr + structLayout.offsetOf("utime"), value.utime)
                    (PrimitiveLayouts.I64).writeNative(addr + structLayout.offsetOf("stime"), value.stime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + structLayout.offsetOf("status"), value.status)
                },
            )
        }
        return (localTypeLayoutL786C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).status
    }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoT",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siAddr", 8L, 8L),
                            FieldSpec("pad", 108L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uByteArray(108)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siErrno)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.siAddr)
                    (PrimitiveArrayLayouts.uByteArray(108)).writeNative(addr + 24L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Lastlog(
    public var llTime: TimeT,
    public var llLine: MutableList<CChar>,
    public var llHost: MutableList<CChar>,
) {
    public open fun clone(): Lastlog = Lastlog(llTime, llLine.toMutableList(), llHost.toMutableList())

    override fun toString(): String = "lastlog { ll_time: $llTime, ll_line: $llLine, ll_host: $llHost }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlog> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlog",
                    fields =
                        listOf(
                            FieldSpec("llTime", 8L, 8L),
                            FieldSpec("llLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("llHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlog(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).readNative(addr + 8L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.llTime)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).writeNative(addr + 8L, value.llLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lastlog> = TYPE_LAYOUT
    }
}

public open class Utmp(
    public var utLine: MutableList<CChar>,
    public var utName: MutableList<CChar>,
    public var utHost: MutableList<CChar>,
    public var utTime: TimeT,
) {
    public open fun clone(): Utmp = Utmp(utLine.toMutableList(), utName.toMutableList(), utHost.toMutableList(), utTime)

    override fun toString(): String = "utmp { ut_line: $utLine, ut_name: $utName, ut_host: $utHost, ut_time: $utTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmp",
                    fields =
                        listOf(
                            FieldSpec("utLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utName", ((UT_NAMESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utTime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmp(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_NAMESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utName")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).writeNative(addr, value.utLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_NAMESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utName"), value.utName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime"), value.utTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmp> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fFlags: UInt,
    public var fBsize: UInt,
    public var fIosize: UInt,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: Long,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFavail: Long,
    public var fSyncwrites: ULong,
    public var fSyncreads: ULong,
    public var fAsyncwrites: ULong,
    public var fAsyncreads: ULong,
    public var fFsid: FsidT,
    public var fNamemax: UInt,
    public var fOwner: UidT,
    public var fCtime: ULong,
    public var fFstypename: MutableList<CChar>,
    public var fMntonname: MutableList<CChar>,
    public var fMntfromname: MutableList<CChar>,
    public var fMntfromspec: MutableList<CChar>,
    public var mountInfo: MountInfo,
) {
    public open fun clone(): Statfs = Statfs(fFlags, fBsize, fIosize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fSyncwrites, fSyncreads, fAsyncwrites, fAsyncreads, fFsid.clone(), fNamemax, fOwner, fCtime, fFstypename.toMutableList(), fMntonname.toMutableList(), fMntfromname.toMutableList(), fMntfromspec.toMutableList(), mountInfo)

    override fun toString(): String = "statfs { f_flags: $fFlags, f_bsize: $fBsize, f_iosize: $fIosize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_syncwrites: $fSyncwrites, f_syncreads: $fSyncreads, f_asyncwrites: $fAsyncwrites, f_asyncreads: $fAsyncreads, f_fsid: $fFsid, f_namemax: $fNamemax, f_owner: $fOwner, f_ctime: $fCtime, f_fstypename: $fFstypename, f_mntonname: $fMntonname, f_mntfromname: $fMntfromname, f_mntfromspec: $fMntfromspec, mount_info: $mountInfo }"

    public companion object
}

public open class MountInfo(
    public var ufsArgs: UfsArgs? = null,
    public var mfsArgs: MfsArgs? = null,
    public var nfsArgs: NfsArgs? = null,
    public var isoArgs: IsoArgs? = null,
    public var msdosfsArgs: MsdosfsArgs? = null,
    public var ntfsArgs: NtfsArgs? = null,
    public var tmpfsArgs: TmpfsArgs? = null,
    public var align: MutableList<CChar>? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "mount_info").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: MountInfo): Boolean = (this.align!!.zip(other.align!!)).all({ (a, b) -> a == b })

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.align!!).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is MountInfo -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<MountInfo> =
            object : TypeLayout<MountInfo> {
                override val alignBytes: Long = listOf((UfsArgs.typeLayout()).alignBytes, (MfsArgs.typeLayout()).alignBytes, (NfsArgs.typeLayout()).alignBytes, (IsoArgs.typeLayout()).alignBytes, (MsdosfsArgs.typeLayout()).alignBytes, (NtfsArgs.typeLayout()).alignBytes, (TmpfsArgs.typeLayout()).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 160)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((UfsArgs.typeLayout()).sizeBytes, (MfsArgs.typeLayout()).sizeBytes, (NfsArgs.typeLayout()).sizeBytes, (IsoArgs.typeLayout()).sizeBytes, (MsdosfsArgs.typeLayout()).sizeBytes, (NtfsArgs.typeLayout()).sizeBytes, (TmpfsArgs.typeLayout()).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 160)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): MountInfo =
                    MountInfo(ufsArgs = (UfsArgs.typeLayout()).readNative(addr), mfsArgs = (MfsArgs.typeLayout()).readNative(addr), nfsArgs = (NfsArgs.typeLayout()).readNative(addr), isoArgs = (IsoArgs.typeLayout()).readNative(addr), msdosfsArgs = (MsdosfsArgs.typeLayout()).readNative(addr), ntfsArgs = (NtfsArgs.typeLayout()).readNative(addr), tmpfsArgs = (TmpfsArgs.typeLayout()).readNative(addr), align = (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 160)).readNative(addr).toMutableList())
                override fun writeNative(addr: Long, value: MountInfo) {
                    value.ufsArgs?.let { (UfsArgs.typeLayout()).writeNative(addr, it) }
                    value.mfsArgs?.let { (MfsArgs.typeLayout()).writeNative(addr, it) }
                    value.nfsArgs?.let { (NfsArgs.typeLayout()).writeNative(addr, it) }
                    value.isoArgs?.let { (IsoArgs.typeLayout()).writeNative(addr, it) }
                    value.msdosfsArgs?.let { (MsdosfsArgs.typeLayout()).writeNative(addr, it) }
                    value.ntfsArgs?.let { (NtfsArgs.typeLayout()).writeNative(addr, it) }
                    value.tmpfsArgs?.let { (TmpfsArgs.typeLayout()).writeNative(addr, it) }
                    value.align?.let { (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 160)).writeNative(addr, it) }
                }
            }
    }
}

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var ifruFlags: CShort?,
    public var ifruMetric: CInt?,
    public var ifruVnetid: Long?,
    public var ifruMedia: ULong?,
    ifruDataCtorArg: CaddrT?,
    public var ifruIndex: CUint?,
) {
    public var ifruData: CaddrT? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruDstaddr = null,
        ifruBroadaddr = null,
        ifruFlags = null,
        ifruMetric = null,
        ifruVnetid = null,
        ifruMedia = null,
        ifruDataCtorArg = null,
        ifruIndex = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifr_ifru").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousIfrIfru): Boolean = this.ifruAddr == other.ifruAddr && this.ifruDstaddr == other.ifruDstaddr && this.ifruBroadaddr == other.ifruBroadaddr && this.ifruFlags == other.ifruFlags && this.ifruMetric == other.ifruMetric && this.ifruVnetid == other.ifruVnetid && this.ifruMedia == other.ifruMedia && this.ifruData == other.ifruData && this.ifruIndex == other.ifruIndex

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.ifruAddr!!).hashCode()
            state = 31 * state + (this.ifruDstaddr!!).hashCode()
            state = 31 * state + (this.ifruBroadaddr!!).hashCode()
            state = 31 * state + (this.ifruFlags!!).hashCode()
            state = 31 * state + (this.ifruMetric!!).hashCode()
            state = 31 * state + (this.ifruVnetid!!).hashCode()
            state = 31 * state + (this.ifruMedia!!).hashCode()
            state = 31 * state + (this.ifruData!!).hashCode()
            state = 31 * state + (this.ifruIndex!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfrIfru -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            ifruAddr: Sockaddr? = null,
            ifruDstaddr: Sockaddr? = null,
            ifruBroadaddr: Sockaddr? = null,
            ifruFlags: CShort? = null,
            ifruMetric: CInt? = null,
            ifruVnetid: Long? = null,
            ifruMedia: ULong? = null,
            ifruData: CaddrT? = null,
            ifruIndex: CUint? = null,
        ): CAnonymousIfrIfru =
            CAnonymousIfrIfru(
                ifruAddr = ifruAddr,
                ifruDstaddr = ifruDstaddr,
                ifruBroadaddr = ifruBroadaddr,
                ifruFlags = ifruFlags,
                ifruMetric = ifruMetric,
                ifruVnetid = ifruVnetid,
                ifruMedia = ifruMedia,
                ifruDataCtorArg = ifruData,
                ifruIndex = ifruIndex,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfrIfru> =
            object : TypeLayout<CAnonymousIfrIfru> {
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (PrimitiveLayouts.C_SHORT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.I64).alignBytes, (PrimitiveLayouts.U64).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.C_UINT).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (PrimitiveLayouts.C_SHORT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.I64).sizeBytes, (PrimitiveLayouts.U64).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.C_UINT).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (PrimitiveLayouts.C_SHORT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.I64).readNative(addr), (PrimitiveLayouts.U64).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.C_UINT).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (PrimitiveLayouts.C_SHORT).writeNative(addr, it) }
                    value.ifruMetric?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruVnetid?.let { (PrimitiveLayouts.I64).writeNative(addr, it) }
                    value.ifruMedia?.let { (PrimitiveLayouts.U64).writeNative(addr, it) }
                    value.ifruData?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifruIndex?.let { (PrimitiveLayouts.C_UINT).writeNative(addr, it) }
                }
            }
    }
}
