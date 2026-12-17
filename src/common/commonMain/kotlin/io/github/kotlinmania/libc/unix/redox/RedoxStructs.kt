@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.redox

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.SizeT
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
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public fun interface FnCallback {
    public operator fun invoke()
}

// intentionally not public, only used for fdSet
public open class Utsname(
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
                            FieldSpec("sysname", ((UTSLENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("nodename", ((UTSLENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("release", ((UTSLENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("version", ((UTSLENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("machine", ((UTSLENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("domainname", ((UTSLENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nodename")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("release")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("machine")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("domainname")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).writeNative(addr, value.sysname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nodename"), value.nodename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("release"), value.release)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version"), value.version)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("machine"), value.machine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTSLENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("domainname"), value.domainname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dIno: InoT,
    public var dOff: OffT,
    public var dReclen: CUshort,
    public var dType: CUchar,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOff, dReclen, dType, dName.toMutableList())

    override fun toString(): String = "dirent { d_ino: $dIno, d_off: $dOff, d_reclen: $dReclen, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dOff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 18L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 19L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 18L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunFamily: SaFamilyT,
    public var sunPath: MutableList<CChar>,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunFamily, sunPath.toMutableList())

    override fun toString(): String = "sockaddr_un { sun_family: $sunFamily, sun_path: $sunPath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrUn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrUn",
                    fields =
                        listOf(
                            FieldSpec("sunFamily", 2L, 2L),
                            FieldSpec("sunPath", 108L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sunFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).writeNative(addr + 2L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssFamily: SaFamilyT,
    public var ssPadding: UByteArray,
    public var ssAlign: CUlong,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssPadding.copyOf(), ssAlign)

    override fun toString(): String = "sockaddr_storage { ss_family: $ssFamily, __ss_padding: ${ssPadding.asList()}, __ss_align: $ssAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssPadding", ((128u.toUsize() - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.U16) - sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.C_ULONG)).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("ssAlign", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray((128u.toUsize() - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.U16) - sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.C_ULONG)).toIndex())).readNative(addr + 2L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray((128u.toUsize() - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.U16) - sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.C_ULONG)).toIndex())).writeNative(addr + 2L, value.ssPadding)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign"), value.ssAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class Addrinfo internal constructor(
    public var aiFlags: CInt,
    public var aiFamily: CInt,
    public var aiSocktype: CInt,
    public var aiProtocol: CInt,
    public var aiAddrlen: SizeT,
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
                            FieldSpec("aiAddrlen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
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
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddrlen")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiCanonname")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddr")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiNext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddrlen"), value.aiAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiCanonname"), value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddr"), value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiNext"), value.aiNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: CInt,
            aiFamily: CInt,
            aiSocktype: CInt,
            aiProtocol: CInt,
            aiAddrlen: SizeT,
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

public open class EpollEvent(
    public var events: UInt,
    public var u64: ULong,
    public var pad: ULong,
) {
    public open fun clone(): EpollEvent = EpollEvent(events, u64, pad)

    override fun toString(): String = "epoll_event { events: $events, u64: $u64, _pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<EpollEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "EpollEvent",
                    fields =
                        listOf(
                            FieldSpec("events", 4L, 4L),
                            FieldSpec("u64", 8L, 8L),
                            FieldSpec("pad", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    EpollEvent(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.events)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.u64)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<EpollEvent> = TYPE_LAYOUT
    }
}

public open class FdSet(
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

public open class IpMreq(
    public var imrMultiaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreq = IpMreq(imrMultiaddr, imrInterface)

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

public open class Lconv internal constructor(
    currencySymbolCtorArg: ConstPtr,
    decimalPointCtorArg: ConstPtr,
    public var fracDigits: CChar,
    groupingCtorArg: ConstPtr,
    intCurrSymbolCtorArg: ConstPtr,
    public var intFracDigits: CChar,
    monDecimalPointCtorArg: ConstPtr,
    monGroupingCtorArg: ConstPtr,
    monThousandsSepCtorArg: ConstPtr,
    negativeSignCtorArg: ConstPtr,
    public var nCsPrecedes: CChar,
    public var nSepBySpace: CChar,
    public var nSignPosn: CChar,
    positiveSignCtorArg: ConstPtr,
    public var pCsPrecedes: CChar,
    public var pSepBySpace: CChar,
    public var pSignPosn: CChar,
    thousandsSepCtorArg: ConstPtr,
) {
    public var currencySymbol: ConstPtr = currencySymbolCtorArg
        internal set

    public var decimalPoint: ConstPtr = decimalPointCtorArg
        internal set

    public var grouping: ConstPtr = groupingCtorArg
        internal set

    public var intCurrSymbol: ConstPtr = intCurrSymbolCtorArg
        internal set

    public var monDecimalPoint: ConstPtr = monDecimalPointCtorArg
        internal set

    public var monGrouping: ConstPtr = monGroupingCtorArg
        internal set

    public var monThousandsSep: ConstPtr = monThousandsSepCtorArg
        internal set

    public var negativeSign: ConstPtr = negativeSignCtorArg
        internal set

    public var positiveSign: ConstPtr = positiveSignCtorArg
        internal set

    public var thousandsSep: ConstPtr = thousandsSepCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(currencySymbol, decimalPoint, fracDigits, grouping, intCurrSymbol, intFracDigits, monDecimalPoint, monGrouping, monThousandsSep, negativeSign, nCsPrecedes, nSepBySpace, nSignPosn, positiveSign, pCsPrecedes, pSepBySpace, pSignPosn, thousandsSep)

    override fun toString(): String = "lconv { currency_symbol: $currencySymbol, decimal_point: $decimalPoint, frac_digits: $fracDigits, grouping: $grouping, int_curr_symbol: $intCurrSymbol, int_frac_digits: $intFracDigits, mon_decimal_point: $monDecimalPoint, mon_grouping: $monGrouping, mon_thousands_sep: $monThousandsSep, negative_sign: $negativeSign, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, n_sign_posn: $nSignPosn, positive_sign: $positiveSign, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, p_sign_posn: $pSignPosn, thousands_sep: $thousandsSep }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lconv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lconv",
                    fields =
                        listOf(
                            FieldSpec("currencySymbol", 8L, 8L),
                            FieldSpec("decimalPoint", 8L, 8L),
                            FieldSpec("fracDigits", 1L, 1L),
                            FieldSpec("grouping", 8L, 8L),
                            FieldSpec("intCurrSymbol", 8L, 8L),
                            FieldSpec("intFracDigits", 1L, 1L),
                            FieldSpec("monDecimalPoint", 8L, 8L),
                            FieldSpec("monGrouping", 8L, 8L),
                            FieldSpec("monThousandsSep", 8L, 8L),
                            FieldSpec("negativeSign", 8L, 8L),
                            FieldSpec("nCsPrecedes", 1L, 1L),
                            FieldSpec("nSepBySpace", 1L, 1L),
                            FieldSpec("nSignPosn", 1L, 1L),
                            FieldSpec("positiveSign", 8L, 8L),
                            FieldSpec("pCsPrecedes", 1L, 1L),
                            FieldSpec("pSepBySpace", 1L, 1L),
                            FieldSpec("pSignPosn", 1L, 1L),
                            FieldSpec("thousandsSep", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lconv(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 16L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 40L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 80L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 81L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 82L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 88L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 96L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 97L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 98L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 104L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.currencySymbol)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.decimalPoint)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 16L, value.fracDigits)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 24L, value.grouping)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 32L, value.intCurrSymbol)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 40L, value.intFracDigits)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 48L, value.monDecimalPoint)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 56L, value.monGrouping)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 64L, value.monThousandsSep)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 72L, value.negativeSign)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 80L, value.nCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 81L, value.nSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 82L, value.nSignPosn)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 88L, value.positiveSign)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 96L, value.pCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 97L, value.pSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 98L, value.pSignPosn)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 104L, value.thousandsSep)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lconv> = TYPE_LAYOUT

        public operator fun invoke(
            currencySymbol: ConstPtr,
            decimalPoint: ConstPtr,
            fracDigits: CChar,
            grouping: ConstPtr,
            intCurrSymbol: ConstPtr,
            intFracDigits: CChar,
            monDecimalPoint: ConstPtr,
            monGrouping: ConstPtr,
            monThousandsSep: ConstPtr,
            negativeSign: ConstPtr,
            nCsPrecedes: CChar,
            nSepBySpace: CChar,
            nSignPosn: CChar,
            positiveSign: ConstPtr,
            pCsPrecedes: CChar,
            pSepBySpace: CChar,
            pSignPosn: CChar,
            thousandsSep: ConstPtr,
        ): Lconv =
            Lconv(
                currencySymbolCtorArg = currencySymbol,
                decimalPointCtorArg = decimalPoint,
                fracDigits = fracDigits,
                groupingCtorArg = grouping,
                intCurrSymbolCtorArg = intCurrSymbol,
                intFracDigits = intFracDigits,
                monDecimalPointCtorArg = monDecimalPoint,
                monGroupingCtorArg = monGrouping,
                monThousandsSepCtorArg = monThousandsSep,
                negativeSignCtorArg = negativeSign,
                nCsPrecedes = nCsPrecedes,
                nSepBySpace = nSepBySpace,
                nSignPosn = nSignPosn,
                positiveSignCtorArg = positiveSign,
                pCsPrecedes = pCsPrecedes,
                pSepBySpace = pSepBySpace,
                pSignPosn = pSignPosn,
                thousandsSepCtorArg = thousandsSep,
            )
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: SizeT,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SizeT,
    public var msgFlags: CInt,
) {
    public var msgName: MutPtr = msgNameCtorArg
        internal set

    public var msgIov: MutPtr = msgIovCtorArg
        internal set

    public var msgControl: MutPtr = msgControlCtorArg
        internal set

    public open fun clone(): Msghdr = Msghdr(msgName, msgNamelen, msgIov, msgIovlen, msgControl, msgControllen, msgFlags)

    override fun toString(): String = "msghdr { msg_name: $msgName, msg_namelen: $msgNamelen, msg_iov: $msgIov, msg_iovlen: $msgIovlen, msg_control: $msgControl, msg_controllen: $msgControllen, msg_flags: $msgFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msghdr",
                    fields =
                        listOf(
                            FieldSpec("msgName", 8L, 8L),
                            FieldSpec("msgNamelen", 4L, 4L),
                            FieldSpec("msgIov", 8L, 8L),
                            FieldSpec("msgIovlen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgIovlen")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControl")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControllen")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgIovlen"), value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControl"), value.msgControl)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgControllen"), value.msgControllen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgFlags"), value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: SizeT,
            msgControl: MutPtr,
            msgControllen: SizeT,
            msgFlags: CInt,
        ): Msghdr =
            Msghdr(
                msgNameCtorArg = msgName,
                msgNamelen = msgNamelen,
                msgIovCtorArg = msgIov,
                msgIovlen = msgIovlen,
                msgControlCtorArg = msgControl,
                msgControllen = msgControllen,
                msgFlags = msgFlags,
            )
    }
}

public open class Cmsghdr(
    public var cmsgLen: SizeT,
    public var cmsgLevel: CInt,
    public var cmsgType: CInt,
) {
    public open fun clone(): Cmsghdr = Cmsghdr(cmsgLen, cmsgLevel, cmsgType)

    override fun toString(): String = "cmsghdr { cmsg_len: $cmsgLen, cmsg_level: $cmsgLevel, cmsg_type: $cmsgType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmsgLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLen")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLevel")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgType")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLen"), value.cmsgLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgLevel"), value.cmsgLevel)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cmsgType"), value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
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
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.pwGid)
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

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saFlags: CUlong,
    public var saRestorer: CFnPtr?,
    public var saMask: SigsetT,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saFlags, saRestorer, saMask)

    override fun toString(): String = "sigaction { sa_sigaction: $saSigaction, sa_flags: $saFlags, sa_restorer: ${saRestorer?.let { "Some($it)" } ?: "None"}, sa_mask: $saMask }"

    public companion object
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: MutableList<CInt>,
    public var align: MutableList<Usize>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad.toMutableList(), align.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, _pad: $pad, _align: $align }"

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
                            FieldSpec("align", ((0).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).readNative(addr + 12L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).writeNative(addr + 12L, value.pad)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align"), value.align)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Sockaddr(
    public var saFamily: SaFamilyT,
    public var saData: MutableList<CChar>,
) {
    public open fun clone(): Sockaddr = Sockaddr(saFamily, saData.toMutableList())

    override fun toString(): String = "sockaddr { sa_family: $saFamily, sa_data: $saData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saFamily", 2L, 2L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.saFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: MutableList<CChar>,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr, sinZero.toMutableList())

    override fun toString(): String = "sockaddr_in { sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: $sinZero }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinFamily", 2L, 2L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class SockaddrIn6(
    public var sin6Family: SaFamilyT,
    public var sin6Port: InPortT,
    public var sin6Flowinfo: UInt,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId }"

    public companion object
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: NlinkT,
    public var stMode: ModeT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var pad: MutableList<CChar>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, stRdev, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, pad.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, _pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad", 24L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev")),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 24)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink"), value.stNlink)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode"), value.stMode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid"), value.stUid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid"), value.stGid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev"), value.stRdev)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 24)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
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
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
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
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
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
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: MutableList<CcT>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_line: $cLine, c_cc: $cCc, c_ispeed: $cIspeed, c_ospeed: $cOspeed }"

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
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 17L).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 16L, value.cLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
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

public open class Ucred(
    public var pid: PidT,
    public var uid: UidT,
    public var gid: GidT,
) {
    public open fun clone(): Ucred = Ucred(pid, uid, gid)

    override fun toString(): String = "ucred { pid: $pid, uid: $uid, gid: $gid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ucred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ucred",
                    fields =
                        listOf(
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ucred(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.gid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ucred> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var bytes: UByteArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(bytes.copyOf())

    override fun toString(): String = "pthread_attr_t { bytes: ${bytes.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("bytes", ((PTHREAD_ATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_ATTR_SIZE.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_ATTR_SIZE.toIndex())).writeNative(addr, value.bytes)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIER_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIER_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadBarrierT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadBarrierT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadBarrierT = PthreadBarrierT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIER_SIZE.toIndex())): PthreadBarrierT = PthreadBarrierT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIER_SIZE.toIndex())): PthreadBarrierT = PthreadBarrierT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadBarrierT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIER_SIZE.toIndex()), 4L), { ptr, layout -> PthreadBarrierT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadBarrierattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIERATTR_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIERATTR_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadBarrierattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadBarrierattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadBarrierattrT = PthreadBarrierattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIERATTR_SIZE.toIndex())): PthreadBarrierattrT = PthreadBarrierattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIERATTR_SIZE.toIndex())): PthreadBarrierattrT = PthreadBarrierattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadBarrierattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIERATTR_SIZE.toIndex()), 4L), { ptr, layout -> PthreadBarrierattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadMutexT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadMutexT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadMutexT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadMutexT = PthreadMutexT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex())): PthreadMutexT = PthreadMutexT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex())): PthreadMutexT = PthreadMutexT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadMutexT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex()), 4L), { ptr, layout -> PthreadMutexT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadRwlockT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadRwlockT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadRwlockT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex())): PthreadRwlockT = PthreadRwlockT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex())): PthreadRwlockT = PthreadRwlockT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadRwlockT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex()), 4L), { ptr, layout -> PthreadRwlockT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadMutexattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadMutexattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadMutexattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE.toIndex())): PthreadMutexattrT = PthreadMutexattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE.toIndex())): PthreadMutexattrT = PthreadMutexattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadMutexattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE.toIndex()), 4L), { ptr, layout -> PthreadMutexattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadRwlockattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 1L)), AlignedTypeLayout(fieldLayout, 1L))

    public fun pointerLayout(): TypeLayout<PthreadRwlockattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadRwlockattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE.toIndex())): PthreadRwlockattrT = PthreadRwlockattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE.toIndex())): PthreadRwlockattrT = PthreadRwlockattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadRwlockattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE.toIndex()), 1L), { ptr, layout -> PthreadRwlockattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadCondT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadCondT = PthreadCondT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex())): PthreadCondT = PthreadCondT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex())): PthreadCondT = PthreadCondT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex()), 4L), { ptr, layout -> PthreadCondT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadCondattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE.toIndex())): PthreadCondattrT = PthreadCondattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE.toIndex())): PthreadCondattrT = PthreadCondattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE.toIndex()), 4L), { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadOnceT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadOnceT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadOnceT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadOnceT = PthreadOnceT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE.toIndex())): PthreadOnceT = PthreadOnceT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE.toIndex())): PthreadOnceT = PthreadOnceT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadOnceT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE.toIndex()), 4L), { ptr, layout -> PthreadOnceT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadSpinlockT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_SPINLOCK_SIZE.toIndex()),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_SPINLOCK_SIZE.toIndex())) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadSpinlockT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadSpinlockT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadSpinlockT = PthreadSpinlockT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_SPINLOCK_SIZE.toIndex())): PthreadSpinlockT = PthreadSpinlockT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(PTHREAD_SPINLOCK_SIZE.toIndex())): PthreadSpinlockT = PthreadSpinlockT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadSpinlockT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_SPINLOCK_SIZE.toIndex()), 4L), { ptr, layout -> PthreadSpinlockT(ptr, layout) }, { it.bytes })
    }
}
