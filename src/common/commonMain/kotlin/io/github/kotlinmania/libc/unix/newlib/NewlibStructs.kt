@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.newlib.generic.SigsetT
import io.github.kotlinmania.rustlang.core.Usize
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
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke(arg1: CInt)
}

// supports multicast
// The order of the `aiAddr` field in this struct is crucial
// for converting between the Rust and C types.
public open class Addrinfo internal constructor(
    public var aiFlags: CInt,
    public var aiFamily: CInt,
    public var aiSocktype: CInt,
    public var aiProtocol: CInt,
    public var aiAddrlen: SocklenT,
    aiCanonnameCtorArg: MutPtr,
    aiAddrCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
) {
    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiCanonname, aiAddr, aiNext)

    override fun toString(): String = "addrinfo { ai_flags: $aiFlags, ai_family: $aiFamily, ai_socktype: $aiSocktype, ai_protocol: $aiProtocol, ai_addrlen: $aiAddrlen, ai_canonname: $aiCanonname, ai_addr: $aiAddr, ai_next: $aiNext }"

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
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiAddr", 8L, 8L),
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
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiAddr)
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
            aiCanonname: MutPtr,
            aiAddr: MutPtr,
            aiNext: MutPtr,
        ): Addrinfo =
            Addrinfo(
                aiFlags = aiFlags,
                aiFamily = aiFamily,
                aiSocktype = aiSocktype,
                aiProtocol = aiProtocol,
                aiAddrlen = aiAddrlen,
                aiCanonnameCtorArg = aiCanonname,
                aiAddrCtorArg = aiAddr,
                aiNextCtorArg = aiNext,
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
    public var intNCsPrecedes: CChar,
    public var intNSepBySpace: CChar,
    public var intNSignPosn: CChar,
    public var intPCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
    public var intPSignPosn: CChar,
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

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intNCsPrecedes, intNSepBySpace, intNSignPosn, intPCsPrecedes, intPSepBySpace, intPSignPosn)

    override fun toString(): String = "lconv { decimal_point: $decimalPoint, thousands_sep: $thousandsSep, grouping: $grouping, int_curr_symbol: $intCurrSymbol, currency_symbol: $currencySymbol, mon_decimal_point: $monDecimalPoint, mon_thousands_sep: $monThousandsSep, mon_grouping: $monGrouping, positive_sign: $positiveSign, negative_sign: $negativeSign, int_frac_digits: $intFracDigits, frac_digits: $fracDigits, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, p_sign_posn: $pSignPosn, n_sign_posn: $nSignPosn, int_n_cs_precedes: $intNCsPrecedes, int_n_sep_by_space: $intNSepBySpace, int_n_sign_posn: $intNSignPosn, int_p_cs_precedes: $intPCsPrecedes, int_p_sep_by_space: $intPSepBySpace, int_p_sign_posn: $intPSignPosn }"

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
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intNSepBySpace", 1L, 1L),
                            FieldSpec("intNSignPosn", 1L, 1L),
                            FieldSpec("intPCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
                            FieldSpec("intPSignPosn", 1L, 1L),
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
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 88L, value.intNCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 89L, value.intNSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 90L, value.intNSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 91L, value.intPCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 92L, value.intPSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 93L, value.intPSignPosn)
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
            intNCsPrecedes: CChar,
            intNSepBySpace: CChar,
            intNSignPosn: CChar,
            intPCsPrecedes: CChar,
            intPSepBySpace: CChar,
            intPSignPosn: CChar,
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
                intNCsPrecedes = intNCsPrecedes,
                intNSepBySpace = intNSepBySpace,
                intNSignPosn = intNSignPosn,
                intPCsPrecedes = intPCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intPSignPosn = intPSignPosn,
            )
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

    override fun toString(): String = "tm { tm_sec: $tmSec, tm_min: $tmMin, tm_hour: $tmHour, tm_mday: $tmMday, tm_mon: $tmMon, tm_year: $tmYear, tm_wday: $tmWday, tm_yday: $tmYday, tm_isdst: $tmIsdst }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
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
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT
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
                            FieldSpec("fFiles", 4L, 4L),
                            FieldSpec("fFfree", 4L, 4L),
                            FieldSpec("fFavail", 4L, 4L),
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
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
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
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saHandler: CFnPtr,
    public var saMask: SigsetT,
    public var saFlags: CInt,
) {
    public open fun clone(): Sigaction = Sigaction(saHandler, saMask.clone(), saFlags)

    override fun toString(): String = "sigaction { sa_handler: $saHandler, sa_mask: $saMask, sa_flags: $saFlags }"

    public companion object
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssFlags: CInt,
    public var ssSize: Usize,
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
            ssSize: Usize,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssFlags = ssFlags,
                ssSize = ssSize,
            )
    }
}

public open class FdSet(
    // Unverified
    public var fdsBits: MutableList<CUlong>,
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
                            FieldSpec("fdsBits", ((FD_SETSIZE / ULONG_SIZE).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, (FD_SETSIZE / ULONG_SIZE).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdsBits")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, (FD_SETSIZE / ULONG_SIZE).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdsBits"), value.fdsBits)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class Passwd internal constructor(
    pwNameCtorArg: MutPtr,
    pwPasswdCtorArg: MutPtr,
    public var pwUid: UidT,
    public var pwGid: GidT,
    pwGecosCtorArg: MutPtr,
    pwDirCtorArg: MutPtr,
    pwShellCtorArg: MutPtr,
) {
    // Unverified
    public var pwName: MutPtr = pwNameCtorArg
        internal set

    public var pwPasswd: MutPtr = pwPasswdCtorArg
        internal set

    public var pwGecos: MutPtr = pwGecosCtorArg
        internal set

    public var pwDir: MutPtr = pwDirCtorArg
        internal set

    public var pwShell: MutPtr = pwShellCtorArg
        internal set

    public open fun clone(): Passwd = Passwd(pwName, pwPasswd, pwUid, pwGid, pwGecos, pwDir, pwShell)

    override fun toString(): String = "passwd { pw_name: $pwName, pw_passwd: $pwPasswd, pw_uid: $pwUid, pw_gid: $pwGid, pw_gecos: $pwGecos, pw_dir: $pwDir, pw_shell: $pwShell }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Passwd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Passwd",
                    fields =
                        listOf(
                            FieldSpec("pwName", 8L, 8L),
                            FieldSpec("pwPasswd", 8L, 8L),
                            FieldSpec("pwUid", 4L, 4L),
                            FieldSpec("pwGid", 4L, 4L),
                            FieldSpec("pwGecos", 8L, 8L),
                            FieldSpec("pwDir", 8L, 8L),
                            FieldSpec("pwShell", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Passwd(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pwGid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.pwGecos)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.pwDir)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.pwShell)
                },
            )

        public fun typeLayout(): StructTypeLayout<Passwd> = TYPE_LAYOUT

        public operator fun invoke(
            pwName: MutPtr,
            pwPasswd: MutPtr,
            pwUid: UidT,
            pwGid: GidT,
            pwGecos: MutPtr,
            pwDir: MutPtr,
            pwShell: MutPtr,
        ): Passwd =
            Passwd(
                pwNameCtorArg = pwName,
                pwPasswdCtorArg = pwPasswd,
                pwUid = pwUid,
                pwGid = pwGid,
                pwGecosCtorArg = pwGecos,
                pwDirCtorArg = pwDir,
                pwShellCtorArg = pwShell,
            )
    }
}

public open class Termios(
    // Unverified
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: MutableList<CcT>,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc.toMutableList())

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_line: $cLine, c_cc: $cCc }"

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
                            FieldSpec("cLine", 1L, 1L),
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 17L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 16L, value.cLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 17L, value.cCc)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class SemT(
    // Unverified
    public var size: MutableList<CChar>,
) {
    public open fun clone(): SemT = SemT(size.toMutableList())

    override fun toString(): String = "sem_t { __size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("size", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class DlInfo internal constructor(
    dliFnameCtorArg: ConstPtr,
    dliFbaseCtorArg: MutPtr,
    dliSnameCtorArg: ConstPtr,
    dliSaddrCtorArg: MutPtr,
) {
    // Unverified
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

public open class Utsname(
    // Unverified
    public var sysname: MutableList<CChar>,
    public var nodename: MutableList<CChar>,
    public var release: MutableList<CChar>,
    public var version: MutableList<CChar>,
    public var machine: MutableList<CChar>,
    public var domainname: MutableList<CChar>,
) {
    public open fun clone(): Utsname = Utsname(sysname.toMutableList(), nodename.toMutableList(), release.toMutableList(), version.toMutableList(), machine.toMutableList(), domainname.toMutableList())

    override fun toString(): String = "utsname { sysname: $sysname, nodename: $nodename, release: $release, version: $version, machine: $machine, domainname: $domainname }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utsname",
                    fields =
                        listOf(
                            FieldSpec("sysname", 65L, 1L),
                            FieldSpec("nodename", 65L, 1L),
                            FieldSpec("release", 65L, 1L),
                            FieldSpec("version", 65L, 1L),
                            FieldSpec("machine", 65L, 1L),
                            FieldSpec("domainname", 65L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 65L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 130L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 195L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 260L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 325L).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr, value.sysname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 65L, value.nodename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 130L, value.release)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 195L, value.version)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 260L, value.machine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 325L, value.domainname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

public open class CpuSetT(
    // Unverified
    public var bits: UIntArray,
) {
    public open fun clone(): CpuSetT = CpuSetT(bits.copyOf())

    override fun toString(): String = "cpu_set_t { bits: ${bits.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuSetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuSetT",
                    fields =
                        listOf(
                            FieldSpec("bits", 128L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuSetT(
                        (PrimitiveArrayLayouts.uIntArray(32)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(32)).writeNative(addr, value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuSetT> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    // Unverified
    public var size: UByteArray,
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
                            FieldSpec("size", ((SIZEOF_PTHREAD_ATTR_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_ATTR_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_ATTR_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockattrT(
    // Unverified
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(size.copyOf())

    override fun toString(): String = "pthread_rwlockattr_t { __size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_RWLOCKATTR_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    // Unverified
    public var size: UByteArray,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(size.copyOf())

    override fun toString(): String = "pthread_mutex_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_MUTEX_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    // Unverified
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(size.copyOf())

    override fun toString(): String = "pthread_rwlock_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_RWLOCK_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT(
    // Unverified
    public var size: UByteArray,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(size.copyOf())

    override fun toString(): String = "pthread_mutexattr_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_MUTEXATTR_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex()),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex())) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 8L)), AlignedTypeLayout(fieldLayout, 8L))

    public fun pointerLayout(): TypeLayout<PthreadCondT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadCondT = PthreadCondT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex())): PthreadCondT = PthreadCondT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex())): PthreadCondT = PthreadCondT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex()), 8L), { ptr, layout -> PthreadCondT(ptr, layout) }, { it.size })
    }
}

public open class PthreadCondattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex()),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex())) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex())): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex())): PthreadCondattrT = PthreadCondattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex()), 4L), { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })
    }
}
