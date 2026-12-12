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
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke()
}

// intentionally not public, only used for fdSet
public open class Utsname(
    public var sysname: UByteArray,
    public var nodename: UByteArray,
    public var release: UByteArray,
    public var version: UByteArray,
    public var machine: UByteArray,
    public var domainname: UByteArray,
) {
    public open fun clone(): Utsname = Utsname(sysname, nodename, release, version, machine, domainname)

    override fun toString(): String = "Utsname(sysname=$sysname, nodename=$nodename, release=$release, version=$version, machine=$machine, domainname=$domainname)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utsname",
                    fields =
                        listOf(
                            FieldSpec("sysname", ((UTSLENGTH).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("nodename", ((UTSLENGTH).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("release", ((UTSLENGTH).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("version", ((UTSLENGTH).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("machine", ((UTSLENGTH).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("domainname", ((UTSLENGTH).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nodename")),
                        (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("release")),
                        (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version")),
                        (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("machine")),
                        (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("domainname")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).writeNative(addr, value.sysname)
                    (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nodename"), value.nodename)
                    (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("release"), value.release)
                    (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version"), value.version)
                    (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("machine"), value.machine)
                    (PrimitiveArrayLayouts.uByteArray(UTSLENGTH)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("domainname"), value.domainname)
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
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOff, dReclen, dType, dName)

    override fun toString(): String = "Dirent(dIno=$dIno, dOff=$dOff, dReclen=$dReclen, dType=$dType, dName=$dName)"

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
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U8).readNative(addr + 18L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 19L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U8).writeNative(addr + 18L, value.dType)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunFamily: SaFamilyT,
    public var sunPath: UByteArray,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunFamily, sunPath)

    override fun toString(): String = "SockaddrUn(sunFamily=$sunFamily, sunPath=$sunPath)"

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
                        (PrimitiveArrayLayouts.uByteArray(108)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sunFamily)
                    (PrimitiveArrayLayouts.uByteArray(108)).writeNative(addr + 2L, value.sunPath)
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
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssPadding, ssAlign)

    override fun toString(): String = "SockaddrStorage(ssFamily=$ssFamily, ssPadding=$ssPadding, ssAlign=$ssAlign)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssPadding", ((128 - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.U16) - sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.U64)).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("ssAlign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(128 - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.U16) - sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.U64))).readNative(addr + 2L),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(128 - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.U16) - sizeOf<CUlong>(typeLayoutT = PrimitiveLayouts.U64))).writeNative(addr + 2L, value.ssPadding)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign"), value.ssAlign)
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

    override fun toString(): String = "Addrinfo(aiFlags=$aiFlags, aiFamily=$aiFamily, aiSocktype=$aiSocktype, aiProtocol=$aiProtocol, aiAddrlen=$aiAddrlen, aiCanonname=$aiCanonname, aiAddr=$aiAddr, aiNext=$aiNext)"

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
                            FieldSpec("aiAddrlen", 8L, 8L),
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiAddr", 8L, 8L),
                            FieldSpec("aiNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Addrinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.aiAddrlen)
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

    override fun toString(): String = "DlInfo(dliFname=$dliFname, dliFbase=$dliFbase, dliSname=$dliSname, dliSaddr=$dliSaddr)"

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

    override fun toString(): String = "EpollEvent(events=$events, u64=$u64, pad=$pad)"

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
    public var fdsBits: ULongArray,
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
                            FieldSpec("fdsBits", ((FD_SETSIZE / ULONG_SIZE).toLong() * (PrimitiveLayouts.U64).strideBytes), 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (PrimitiveArrayLayouts.uLongArray(FD_SETSIZE / ULONG_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(FD_SETSIZE / ULONG_SIZE)).writeNative(addr, value.fdsBits)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class InAddr(
    public var sAddr: InAddrT,
) {
    public open fun clone(): InAddr = InAddr(sAddr)

    override fun toString(): String = "InAddr(sAddr=$sAddr)"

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

    override fun toString(): String = "IpMreq(imrMultiaddr=$imrMultiaddr, imrInterface=$imrInterface)"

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

    override fun toString(): String = "Lconv(currencySymbol=$currencySymbol, decimalPoint=$decimalPoint, fracDigits=$fracDigits, grouping=$grouping, intCurrSymbol=$intCurrSymbol, intFracDigits=$intFracDigits, monDecimalPoint=$monDecimalPoint, monGrouping=$monGrouping, monThousandsSep=$monThousandsSep, negativeSign=$negativeSign, nCsPrecedes=$nCsPrecedes, nSepBySpace=$nSepBySpace, nSignPosn=$nSignPosn, positiveSign=$positiveSign, pCsPrecedes=$pCsPrecedes, pSepBySpace=$pSepBySpace, pSignPosn=$pSignPosn, thousandsSep=$thousandsSep)"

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
                        (PrimitiveLayouts.U8).readNative(addr + 16L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U8).readNative(addr + 40L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.U8).readNative(addr + 80L),
                        (PrimitiveLayouts.U8).readNative(addr + 81L),
                        (PrimitiveLayouts.U8).readNative(addr + 82L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 88L),
                        (PrimitiveLayouts.U8).readNative(addr + 96L),
                        (PrimitiveLayouts.U8).readNative(addr + 97L),
                        (PrimitiveLayouts.U8).readNative(addr + 98L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 104L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.currencySymbol)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.decimalPoint)
                    (PrimitiveLayouts.U8).writeNative(addr + 16L, value.fracDigits)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 24L, value.grouping)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 32L, value.intCurrSymbol)
                    (PrimitiveLayouts.U8).writeNative(addr + 40L, value.intFracDigits)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 48L, value.monDecimalPoint)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 56L, value.monGrouping)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 64L, value.monThousandsSep)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 72L, value.negativeSign)
                    (PrimitiveLayouts.U8).writeNative(addr + 80L, value.nCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 81L, value.nSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 82L, value.nSignPosn)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 88L, value.positiveSign)
                    (PrimitiveLayouts.U8).writeNative(addr + 96L, value.pCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 97L, value.pSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 98L, value.pSignPosn)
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

    override fun toString(): String = "Msghdr(msgName=$msgName, msgNamelen=$msgNamelen, msgIov=$msgIov, msgIovlen=$msgIovlen, msgControl=$msgControl, msgControllen=$msgControllen, msgFlags=$msgFlags)"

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
                            FieldSpec("msgIovlen", 8L, 8L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 8L, 8L),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.msgFlags)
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

    override fun toString(): String = "Cmsghdr(cmsgLen=$cmsgLen, cmsgLevel=$cmsgLevel, cmsgType=$cmsgType)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmsgLen", 8L, 8L),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.cmsgLevel)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.cmsgType)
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

    override fun toString(): String = "Passwd(pwName=$pwName, pwPasswd=$pwPasswd, pwUid=$pwUid, pwGid=$pwGid, pwGecos=$pwGecos, pwDir=$pwDir, pwShell=$pwShell)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.pwGid)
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

    override fun toString(): String = "Sigaction(saSigaction=$saSigaction, saFlags=$saFlags, saRestorer=$saRestorer, saMask=$saMask)"

    public companion object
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

public open class Sockaddr(
    public var saFamily: SaFamilyT,
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saFamily, saData)

    override fun toString(): String = "Sockaddr(saFamily=$saFamily, saData=$saData)"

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
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.saFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr, sinZero)

    override fun toString(): String = "SockaddrIn(sinFamily=$sinFamily, sinPort=$sinPort, sinAddr=$sinAddr, sinZero=$sinZero)"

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
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 8L, value.sinZero)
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

    override fun toString(): String = "SockaddrIn6(sin6Family=$sin6Family, sin6Port=$sin6Port, sin6Flowinfo=$sin6Flowinfo, sin6Addr=$sin6Addr, sin6ScopeId=$sin6ScopeId)"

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
    public var pad: UByteArray,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, stRdev, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, pad)

    override fun toString(): String = "Stat(stDev=$stDev, stIno=$stIno, stNlink=$stNlink, stMode=$stMode, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stSize=$stSize, stBlksize=$stBlksize, stBlocks=$stBlocks, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, pad=$pad)"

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
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("pad", 24L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveArrayLayouts.uByteArray(24)).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.stUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stBlksize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stCtimeNsec)
                    (PrimitiveArrayLayouts.uByteArray(24)).writeNative(addr + 120L, value.pad)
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

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax)"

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
    public var cCc: UByteArray,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc, cIspeed, cOspeed)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cLine=$cLine, cCc=$cCc, cIspeed=$cIspeed, cOspeed=$cOspeed)"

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
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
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
                        (PrimitiveLayouts.U8).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uByteArray(NCCS)).readNative(addr + 17L),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.U8).writeNative(addr + 16L, value.cLine)
                    (PrimitiveArrayLayouts.uByteArray(NCCS)).writeNative(addr + 17L, value.cCc)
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

    override fun toString(): String = "Tm(tmSec=$tmSec, tmMin=$tmMin, tmHour=$tmHour, tmMday=$tmMday, tmMon=$tmMon, tmYear=$tmYear, tmWday=$tmWday, tmYday=$tmYday, tmIsdst=$tmIsdst, tmGmtoff=$tmGmtoff, tmZone=$tmZone)"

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
                            FieldSpec("tmGmtoff", 8L, 8L),
                            FieldSpec("tmZone", 8L, 8L),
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
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 48L),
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
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.tmGmtoff)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 48L, value.tmZone)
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

    override fun toString(): String = "Ucred(pid=$pid, uid=$uid, gid=$gid)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pid)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.gid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ucred> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var bytes: UByteArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(bytes)

    override fun toString(): String = "PthreadAttrT(bytes=$bytes)"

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
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_ATTR_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_ATTR_SIZE)).writeNative(addr, value.bytes)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadBarrierT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadBarrierT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadBarrierT = PthreadBarrierT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadBarrierT = PthreadBarrierT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadBarrierT = PthreadBarrierT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadBarrierT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIER_SIZE), 4L), { ptr, layout -> PthreadBarrierT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadBarrierattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadBarrierattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadBarrierattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadBarrierattrT = PthreadBarrierattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadBarrierattrT = PthreadBarrierattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadBarrierattrT = PthreadBarrierattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadBarrierattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_BARRIERATTR_SIZE), 4L), { ptr, layout -> PthreadBarrierattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadMutexT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadMutexT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadMutexT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadMutexT = PthreadMutexT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexT = PthreadMutexT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexT = PthreadMutexT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadMutexT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE), 4L), { ptr, layout -> PthreadMutexT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadRwlockT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadRwlockT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadRwlockT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockT = PthreadRwlockT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockT = PthreadRwlockT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadRwlockT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE), 4L), { ptr, layout -> PthreadRwlockT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadMutexattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadMutexattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadMutexattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexattrT = PthreadMutexattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadMutexattrT = PthreadMutexattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadMutexattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE), 4L), { ptr, layout -> PthreadMutexattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadRwlockattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 1L)), AlignedTypeLayout(fieldLayout, 1L))

    public fun pointerLayout(): TypeLayout<PthreadRwlockattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadRwlockattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockattrT = PthreadRwlockattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadRwlockattrT = PthreadRwlockattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadRwlockattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE), 1L), { ptr, layout -> PthreadRwlockattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadCondT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadCondT = PthreadCondT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondT = PthreadCondT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondT = PthreadCondT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE), 4L), { ptr, layout -> PthreadCondT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadCondattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondattrT = PthreadCondattrT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondattrT = PthreadCondattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE), 4L), { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadOnceT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadOnceT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadOnceT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadOnceT = PthreadOnceT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadOnceT = PthreadOnceT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadOnceT = PthreadOnceT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadOnceT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE), 4L), { ptr, layout -> PthreadOnceT(ptr, layout) }, { it.bytes })
    }
}

public open class PthreadSpinlockT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var bytes: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(bytes, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadSpinlockT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadSpinlockT(ptr, layout) }, { it.bytes })

    public open fun clone(): PthreadSpinlockT = PthreadSpinlockT(bytes, fieldLayout)

    public companion object {
        public operator fun invoke(bytes: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadSpinlockT = PthreadSpinlockT(bytes, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadSpinlockT = PthreadSpinlockT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadSpinlockT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(PTHREAD_SPINLOCK_SIZE), 4L), { ptr, layout -> PthreadSpinlockT(ptr, layout) }, { it.bytes })
    }
}
