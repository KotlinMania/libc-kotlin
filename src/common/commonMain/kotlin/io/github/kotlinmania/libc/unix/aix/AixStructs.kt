@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.aix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.Int64T
import io.github.kotlinmania.libc.Uint16T
import io.github.kotlinmania.libc.Uint32T
import io.github.kotlinmania.libc.Uint64T
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.aix.powerpc64.SigsetT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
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
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public fun interface FnCallback {
    public operator fun invoke(value: Sigval)
}

public open class FsidT(
    public var value: UIntArray,
) {
    public open fun clone(): FsidT = FsidT(value)

    override fun toString(): String = "FsidT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FsidT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FsidT",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FsidT(
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<FsidT> = TYPE_LAYOUT
    }
}

public open class Fsid64T(
    public var value: ULongArray,
) {
    public open fun clone(): Fsid64T = Fsid64T(value)

    override fun toString(): String = "Fsid64T(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fsid64T> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fsid64T",
                    fields =
                        listOf(
                            FieldSpec("value", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fsid64T(
                        (PrimitiveArrayLayouts.uLongArray(2)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fsid64T> = TYPE_LAYOUT
    }
}

public open class Timezone(
    public var tzMinuteswest: CInt,
    public var tzDsttime: CInt,
) {
    public open fun clone(): Timezone = Timezone(tzMinuteswest, tzDsttime)

    override fun toString(): String = "Timezone(tzMinuteswest=$tzMinuteswest, tzDsttime=$tzDsttime)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timezone> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timezone",
                    fields =
                        listOf(
                            FieldSpec("tzMinuteswest", 4L, 4L),
                            FieldSpec("tzDsttime", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timezone(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tzMinuteswest)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tzDsttime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timezone> = TYPE_LAYOUT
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

public open class Dirent(
    public var dOffset: CUlong,
    public var dIno: InoT,
    public var dReclen: CUshort,
    public var dNamlen: CUshort,
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dOffset, dIno, dReclen, dNamlen, dName)

    override fun toString(): String = "Dirent(dOffset=$dOffset, dIno=$dIno, dReclen=$dReclen, dNamlen=$dNamlen, dName=$dName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dOffset", 8L, 8L),
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dNamlen", 2L, 2L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dIno)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.dNamlen)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 20L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: UByteArray,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cCc=$cCc)"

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
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(NCCS)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveArrayLayouts.uByteArray(NCCS)).writeNative(addr + 16L, value.cCc)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Flock64(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lSysid: CUint,
    public var lPid: PidT,
    public var lVfs: CInt,
    public var lStart: Off64T,
    public var lLen: Off64T,
) {
    public open fun clone(): Flock64 = Flock64(lType, lWhence, lSysid, lPid, lVfs, lStart, lLen)

    override fun toString(): String = "Flock64(lType=$lType, lWhence=$lWhence, lSysid=$lSysid, lPid=$lPid, lVfs=$lVfs, lStart=$lStart, lLen=$lLen)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock64",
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
                    Flock64(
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

        public fun typeLayout(): StructTypeLayout<Flock64> = TYPE_LAYOUT
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: CInt,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SocklenT,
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
                            FieldSpec("msgIovlen", 4L, 4L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 4L, 4L),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: CInt,
            msgControl: MutPtr,
            msgControllen: SocklenT,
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

public open class Statvfs64(
    public var fBsize: Blksize64T,
    public var fFrsize: Blksize64T,
    public var fBlocks: Blkcnt64T,
    public var fBfree: Blkcnt64T,
    public var fBavail: Blkcnt64T,
    public var fFiles: Blkcnt64T,
    public var fFfree: Blkcnt64T,
    public var fFavail: Blkcnt64T,
    public var fFsid: Fsid64T,
    public var fBasetype: UByteArray,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fFstr: UByteArray,
    public var fFiller: ULongArray,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fBasetype, fFlag, fNamemax, fFstr, fFiller)

    override fun toString(): String = "Statvfs64(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fBasetype=$fBasetype, fFlag=$fFlag, fNamemax=$fNamemax, fFstr=$fFstr, fFiller=$fFiller)"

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
                            FieldSpec("fFsid", 16L, 8L),
                            FieldSpec("fBasetype", 16L, 1L),
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fFstr", 32L, 1L),
                            FieldSpec("fFiller", 128L, 8L),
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
                        (Fsid64T.typeLayout()).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 112L),
                        (PrimitiveArrayLayouts.uLongArray(16)).readNative(addr + 144L),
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
                    (Fsid64T.typeLayout()).writeNative(addr + 64L, value.fFsid)
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr + 80L, value.fBasetype)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.fNamemax)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 112L, value.fFstr)
                    (PrimitiveArrayLayouts.uLongArray(16)).writeNative(addr + 144L, value.fFiller)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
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
    leftParenthesisCtorArg: MutPtr,
    rightParenthesisCtorArg: MutPtr,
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

    public var leftParenthesis: MutPtr = leftParenthesisCtorArg
        internal set

    public var rightParenthesis: MutPtr = rightParenthesisCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, leftParenthesis, rightParenthesis, intPCsPrecedes, intPSepBySpace, intNCsPrecedes, intNSepBySpace, intPSignPosn, intNSignPosn)

    override fun toString(): String = "Lconv(decimalPoint=$decimalPoint, thousandsSep=$thousandsSep, grouping=$grouping, intCurrSymbol=$intCurrSymbol, currencySymbol=$currencySymbol, monDecimalPoint=$monDecimalPoint, monThousandsSep=$monThousandsSep, monGrouping=$monGrouping, positiveSign=$positiveSign, negativeSign=$negativeSign, intFracDigits=$intFracDigits, fracDigits=$fracDigits, pCsPrecedes=$pCsPrecedes, pSepBySpace=$pSepBySpace, nCsPrecedes=$nCsPrecedes, nSepBySpace=$nSepBySpace, pSignPosn=$pSignPosn, nSignPosn=$nSignPosn, leftParenthesis=$leftParenthesis, rightParenthesis=$rightParenthesis, intPCsPrecedes=$intPCsPrecedes, intPSepBySpace=$intPSepBySpace, intNCsPrecedes=$intNCsPrecedes, intNSepBySpace=$intNSepBySpace, intPSignPosn=$intPSignPosn, intNSignPosn=$intNSignPosn)"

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
                            FieldSpec("leftParenthesis", 8L, 8L),
                            FieldSpec("rightParenthesis", 8L, 8L),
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
                        (PrimitiveLayouts.U8).readNative(addr + 80L),
                        (PrimitiveLayouts.U8).readNative(addr + 81L),
                        (PrimitiveLayouts.U8).readNative(addr + 82L),
                        (PrimitiveLayouts.U8).readNative(addr + 83L),
                        (PrimitiveLayouts.U8).readNative(addr + 84L),
                        (PrimitiveLayouts.U8).readNative(addr + 85L),
                        (PrimitiveLayouts.U8).readNative(addr + 86L),
                        (PrimitiveLayouts.U8).readNative(addr + 87L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 88L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 96L),
                        (PrimitiveLayouts.U8).readNative(addr + 104L),
                        (PrimitiveLayouts.U8).readNative(addr + 105L),
                        (PrimitiveLayouts.U8).readNative(addr + 106L),
                        (PrimitiveLayouts.U8).readNative(addr + 107L),
                        (PrimitiveLayouts.U8).readNative(addr + 108L),
                        (PrimitiveLayouts.U8).readNative(addr + 109L),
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
                    (PrimitiveLayouts.U8).writeNative(addr + 80L, value.intFracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 81L, value.fracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 82L, value.pCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 83L, value.pSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 84L, value.nCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 85L, value.nSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 86L, value.pSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 87L, value.nSignPosn)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 88L, value.leftParenthesis)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 96L, value.rightParenthesis)
                    (PrimitiveLayouts.U8).writeNative(addr + 104L, value.intPCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 105L, value.intPSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 106L, value.intNCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 107L, value.intNSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 108L, value.intPSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 109L, value.intNSignPosn)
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
            leftParenthesis: MutPtr,
            rightParenthesis: MutPtr,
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
                leftParenthesisCtorArg = leftParenthesis,
                rightParenthesisCtorArg = rightParenthesis,
                intPCsPrecedes = intPCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intNCsPrecedes = intNCsPrecedes,
                intNSepBySpace = intNSepBySpace,
                intPSignPosn = intPSignPosn,
                intNSignPosn = intNSignPosn,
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

public open class Addrinfo internal constructor(
    public var aiFlags: CInt,
    public var aiFamily: CInt,
    public var aiSocktype: CInt,
    public var aiProtocol: CInt,
    public var aiAddrlen: CUlong,
    aiCanonnameCtorArg: MutPtr,
    aiAddrCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
    public var aiEflags: CInt,
) {
    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiCanonname, aiAddr, aiNext, aiEflags)

    override fun toString(): String = "Addrinfo(aiFlags=$aiFlags, aiFamily=$aiFamily, aiSocktype=$aiSocktype, aiProtocol=$aiProtocol, aiAddrlen=$aiAddrlen, aiCanonname=$aiCanonname, aiAddr=$aiAddr, aiNext=$aiNext, aiEflags=$aiEflags)"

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
                            FieldSpec("aiEflags", 4L, 4L),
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
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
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
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.aiEflags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: CInt,
            aiFamily: CInt,
            aiSocktype: CInt,
            aiProtocol: CInt,
            aiAddrlen: CUlong,
            aiCanonname: MutPtr,
            aiAddr: MutPtr,
            aiNext: MutPtr,
            aiEflags: CInt,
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
                aiEflags = aiEflags,
            )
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

public open class IpMreqSource(
    public var imrMultiaddr: InAddr,
    public var imrSourceaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreqSource = IpMreqSource(imrMultiaddr, imrSourceaddr, imrInterface)

    override fun toString(): String = "IpMreqSource(imrMultiaddr=$imrMultiaddr, imrSourceaddr=$imrSourceaddr, imrInterface=$imrInterface)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreqSource> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreqSource",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrSourceaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreqSource(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (InAddr.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrSourceaddr)
                    (InAddr.typeLayout()).writeNative(addr + 8L, value.imrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreqSource> = TYPE_LAYOUT
    }
}

public open class Sockaddr(
    public var saLen: CUchar,
    public var saFamily: SaFamilyT,
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saLen, saFamily, saData)

    override fun toString(): String = "Sockaddr(saLen=$saLen, saFamily=$saFamily, saData=$saData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saLen", 1L, 1L),
                            FieldSpec("saFamily", 1L, 1L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.saLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.saFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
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
    public var sdlData: UByteArray,
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlLen, sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData)

    override fun toString(): String = "SockaddrDl(sdlLen=$sdlLen, sdlFamily=$sdlFamily, sdlIndex=$sdlIndex, sdlType=$sdlType, sdlNlen=$sdlNlen, sdlAlen=$sdlAlen, sdlSlen=$sdlSlen, sdlData=$sdlData)"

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
                            FieldSpec("sdlData", 120L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrDl(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveArrayLayouts.uByteArray(120)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sdlLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sdlFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sdlIndex)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.sdlType)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.sdlNlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.sdlAlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.sdlSlen)
                    (PrimitiveArrayLayouts.uByteArray(120)).writeNative(addr + 8L, value.sdlData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrDl> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinLen: CUchar,
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr, sinZero)

    override fun toString(): String = "SockaddrIn(sinLen=$sinLen, sinFamily=$sinFamily, sinPort=$sinPort, sinAddr=$sinAddr, sinZero=$sinZero)"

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
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class SockaddrIn6(
    public var sin6Len: CUchar,
    public var sin6Family: CUchar,
    public var sin6Port: Uint16T,
    public var sin6Flowinfo: Uint32T,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: Uint32T,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Len, sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6ScopeId)

    override fun toString(): String = "SockaddrIn6(sin6Len=$sin6Len, sin6Family=$sin6Family, sin6Port=$sin6Port, sin6Flowinfo=$sin6Flowinfo, sin6Addr=$sin6Addr, sin6ScopeId=$sin6ScopeId)"

    public companion object
}

public open class SockaddrStorage(
    public var ssLen: CUchar,
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssAlign: Int64T,
    public var ssPad2: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1, ssAlign, ssPad2)

    override fun toString(): String = "SockaddrStorage(ssLen=$ssLen, ssFamily=$ssFamily, ssPad1=$ssPad1, ssAlign=$ssAlign, ssPad2=$ssPad2)"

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
                            FieldSpec("ssAlign", 8L, 8L),
                            FieldSpec("ssPad2", 1265L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(1265)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssAlign)
                    (PrimitiveArrayLayouts.uByteArray(1265)).writeNative(addr + 16L, value.ssPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunLen: CUchar,
    public var sunFamily: SaFamilyT,
    public var sunPath: UByteArray,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunLen, sunFamily, sunPath)

    override fun toString(): String = "SockaddrUn(sunLen=$sunLen, sunFamily=$sunFamily, sunPath=$sunPath)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrUn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrUn",
                    fields =
                        listOf(
                            FieldSpec("sunLen", 1L, 1L),
                            FieldSpec("sunFamily", 1L, 1L),
                            FieldSpec("sunPath", 1023L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(1023)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sunLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sunFamily)
                    (PrimitiveArrayLayouts.uByteArray(1023)).writeNative(addr + 2L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
    }
}

public open class StTimespec(
    public var tvSec: TimeT,
    public var tvNsec: CInt,
) {
    public open fun clone(): StTimespec = StTimespec(tvSec, tvNsec)

    override fun toString(): String = "StTimespec(tvSec=$tvSec, tvNsec=$tvNsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StTimespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StTimespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StTimespec(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<StTimespec> = TYPE_LAYOUT
    }
}

public open class Statfs64(
    public var fVersion: CInt,
    public var fType: CInt,
    public var fBsize: Blksize64T,
    public var fBlocks: Blkcnt64T,
    public var fBfree: Blkcnt64T,
    public var fBavail: Blkcnt64T,
    public var fFiles: Uint64T,
    public var fFfree: Uint64T,
    public var fFsid: Fsid64T,
    public var fVfstype: CInt,
    public var fFsize: Blksize64T,
    public var fVfsnumber: CInt,
    public var fVfsoff: CInt,
    public var fVfslen: CInt,
    public var fVfsvers: CInt,
    public var fFname: UByteArray,
    public var fFpack: UByteArray,
    public var fNameMax: CInt,
) {
    public open fun clone(): Statfs64 = Statfs64(fVersion, fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fVfstype, fFsize, fVfsnumber, fVfsoff, fVfslen, fVfsvers, fFname, fFpack, fNameMax)

    override fun toString(): String = "Statfs64(fVersion=$fVersion, fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fVfstype=$fVfstype, fFsize=$fFsize, fVfsnumber=$fVfsnumber, fVfsoff=$fVfsoff, fVfslen=$fVfslen, fVfsvers=$fVfsvers, fFname=$fFname, fFpack=$fFpack, fNameMax=$fNameMax)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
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
                            FieldSpec("fFsid", 16L, 8L),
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
                    Statfs64(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (Fsid64T.typeLayout()).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 92L),
                        (PrimitiveLayouts.I32).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 100L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 104L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 136L),
                        (PrimitiveLayouts.I32).readNative(addr + 168L),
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
                    (Fsid64T.typeLayout()).writeNative(addr + 56L, value.fFsid)
                    (PrimitiveLayouts.I32).writeNative(addr + 72L, value.fVfstype)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fFsize)
                    (PrimitiveLayouts.I32).writeNative(addr + 88L, value.fVfsnumber)
                    (PrimitiveLayouts.I32).writeNative(addr + 92L, value.fVfsoff)
                    (PrimitiveLayouts.I32).writeNative(addr + 96L, value.fVfslen)
                    (PrimitiveLayouts.I32).writeNative(addr + 100L, value.fVfsvers)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 104L, value.fFname)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 136L, value.fFpack)
                    (PrimitiveLayouts.I32).writeNative(addr + 168L, value.fNameMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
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

public open class Utsname(
    public var sysname: UByteArray,
    public var nodename: UByteArray,
    public var release: UByteArray,
    public var version: UByteArray,
    public var machine: UByteArray,
) {
    public open fun clone(): Utsname = Utsname(sysname, nodename, release, version, machine)

    override fun toString(): String = "Utsname(sysname=$sysname, nodename=$nodename, release=$release, version=$version, machine=$machine)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utsname",
                    fields =
                        listOf(
                            FieldSpec("sysname", 32L, 1L),
                            FieldSpec("nodename", 32L, 1L),
                            FieldSpec("release", 32L, 1L),
                            FieldSpec("version", 32L, 1L),
                            FieldSpec("machine", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 96L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr, value.sysname)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 32L, value.nodename)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 64L, value.release)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 96L, value.version)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 128L, value.machine)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

public open class Xutsname(
    public var nid: CUint,
    public var reserved: CInt,
    public var longnid: CUlonglong,
) {
    public open fun clone(): Xutsname = Xutsname(nid, reserved, longnid)

    override fun toString(): String = "Xutsname(nid=$nid, reserved=$reserved, longnid=$longnid)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Xutsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Xutsname",
                    fields =
                        listOf(
                            FieldSpec("nid", 4L, 4L),
                            FieldSpec("reserved", 4L, 4L),
                            FieldSpec("longnid", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Xutsname(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nid)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.reserved)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.longnid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Xutsname> = TYPE_LAYOUT
    }
}

public open class Cmsghdr(
    public var cmsgLen: SocklenT,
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
                            FieldSpec("cmsgLen", 4L, 4L),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.cmsgLevel)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class Sigevent internal constructor(
    public var sigevValue: Sigval,
    public var sigevSigno: CInt,
    public var sigevNotify: CInt,
    public var sigevNotifyFunction: CFnPtr,
    sigevNotifyAttributesCtorArg: MutPtr,
) {
    public var sigevNotifyAttributes: MutPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevValue, sigevSigno, sigevNotify, sigevNotifyFunction, sigevNotifyAttributes)

    override fun toString(): String = "Sigevent(sigevValue=$sigevValue, sigevSigno=$sigevSigno, sigevNotify=$sigevNotify, sigevNotifyFunction=$sigevNotifyFunction, sigevNotifyAttributes=$sigevNotifyAttributes)"

    public companion object {
        public operator fun invoke(
            sigevValue: Sigval,
            sigevSigno: CInt,
            sigevNotify: CInt,
            sigevNotifyFunction: CFnPtr,
            sigevNotifyAttributes: MutPtr,
        ): Sigevent =
            Sigevent(
                sigevValue = sigevValue,
                sigevSigno = sigevSigno,
                sigevNotify = sigevNotify,
                sigevNotifyFunction = sigevNotifyFunction,
                sigevNotifyAttributesCtorArg = sigevNotifyAttributes,
            )
    }
}

public open class Osigevent internal constructor(
    sevtValueCtorArg: MutPtr,
    public var sevtSigno: SignalT,
) {
    public var sevtValue: MutPtr = sevtValueCtorArg
        internal set

    public open fun clone(): Osigevent = Osigevent(sevtValue, sevtSigno)

    override fun toString(): String = "Osigevent(sevtValue=$sevtValue, sevtSigno=$sevtSigno)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Osigevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Osigevent",
                    fields =
                        listOf(
                            FieldSpec("sevtValue", 8L, 8L),
                            FieldSpec("sevtSigno", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Osigevent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.sevtValue)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.sevtSigno)
                },
            )

        public fun typeLayout(): StructTypeLayout<Osigevent> = TYPE_LAYOUT

        public operator fun invoke(
            sevtValue: MutPtr,
            sevtSigno: SignalT,
        ): Osigevent =
            Osigevent(
                sevtValueCtorArg = sevtValue,
                sevtSigno = sevtSigno,
            )
    }
}

public open class PollCtl(
    public var cmd: CShort,
    public var events: CShort,
    public var fd: CInt,
) {
    public open fun clone(): PollCtl = PollCtl(cmd, events, fd)

    override fun toString(): String = "PollCtl(cmd=$cmd, events=$events, fd=$fd)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PollCtl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PollCtl",
                    fields =
                        listOf(
                            FieldSpec("cmd", 2L, 2L),
                            FieldSpec("events", 2L, 2L),
                            FieldSpec("fd", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PollCtl(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.events)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.fd)
                },
            )

        public fun typeLayout(): StructTypeLayout<PollCtl> = TYPE_LAYOUT
    }
}

public open class SfParms internal constructor(
    headerDataCtorArg: MutPtr,
    public var headerLength: CUint,
    public var fileDescriptor: CInt,
    public var fileSize: Uint64T,
    public var fileOffset: Uint64T,
    public var fileBytes: Int64T,
    trailerDataCtorArg: MutPtr,
    public var trailerLength: CUint,
    public var bytesSent: Uint64T,
) {
    public var headerData: MutPtr = headerDataCtorArg
        internal set

    public var trailerData: MutPtr = trailerDataCtorArg
        internal set

    public open fun clone(): SfParms = SfParms(headerData, headerLength, fileDescriptor, fileSize, fileOffset, fileBytes, trailerData, trailerLength, bytesSent)

    override fun toString(): String = "SfParms(headerData=$headerData, headerLength=$headerLength, fileDescriptor=$fileDescriptor, fileSize=$fileSize, fileOffset=$fileOffset, fileBytes=$fileBytes, trailerData=$trailerData, trailerLength=$trailerLength, bytesSent=$bytesSent)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SfParms> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SfParms",
                    fields =
                        listOf(
                            FieldSpec("headerData", 8L, 8L),
                            FieldSpec("headerLength", 4L, 4L),
                            FieldSpec("fileDescriptor", 4L, 4L),
                            FieldSpec("fileSize", 8L, 8L),
                            FieldSpec("fileOffset", 8L, 8L),
                            FieldSpec("fileBytes", 8L, 8L),
                            FieldSpec("trailerData", 8L, 8L),
                            FieldSpec("trailerLength", 4L, 4L),
                            FieldSpec("bytesSent", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SfParms(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.headerData)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.headerLength)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.fileDescriptor)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fileSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fileOffset)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.fileBytes)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.trailerData)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.trailerLength)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.bytesSent)
                },
            )

        public fun typeLayout(): StructTypeLayout<SfParms> = TYPE_LAYOUT

        public operator fun invoke(
            headerData: MutPtr,
            headerLength: CUint,
            fileDescriptor: CInt,
            fileSize: Uint64T,
            fileOffset: Uint64T,
            fileBytes: Int64T,
            trailerData: MutPtr,
            trailerLength: CUint,
            bytesSent: Uint64T,
        ): SfParms =
            SfParms(
                headerDataCtorArg = headerData,
                headerLength = headerLength,
                fileDescriptor = fileDescriptor,
                fileSize = fileSize,
                fileOffset = fileOffset,
                fileBytes = fileBytes,
                trailerDataCtorArg = trailerData,
                trailerLength = trailerLength,
                bytesSent = bytesSent,
            )
    }
}

public open class Mmsghdr(
    public var msgHdr: Msghdr,
    public var msgLen: CUint,
) {
    public open fun clone(): Mmsghdr = Mmsghdr(msgHdr, msgLen)

    override fun toString(): String = "Mmsghdr(msgHdr=$msgHdr, msgLen=$msgLen)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mmsghdr",
                    fields =
                        listOf(
                            FieldSpec("msgHdr", 48L, 8L),
                            FieldSpec("msgLen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mmsghdr(
                        (Msghdr.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (Msghdr.typeLayout()).writeNative(addr, value.msgHdr)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.msgLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mmsghdr> = TYPE_LAYOUT
    }
}

public open class SchedParam(
    public var schedPriority: CInt,
    public var schedPolicy: CInt,
    public var schedReserved: IntArray,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, schedPolicy, schedReserved)

    override fun toString(): String = "SchedParam(schedPriority=$schedPriority, schedPolicy=$schedPolicy, schedReserved=$schedReserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("schedPolicy", 4L, 4L),
                            FieldSpec("schedReserved", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.schedPriority)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.schedPolicy)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 8L, value.schedReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT
    }
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssSize: SizeT,
    public var ssFlags: CInt,
    public var pad: IntArray,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssSize, ssFlags, pad)

    override fun toString(): String = "StackT(ssSp=$ssSp, ssSize=$ssSize, ssFlags=$ssFlags, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("pad", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ssSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.ssFlags)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + 20L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssSize: SizeT,
            ssFlags: CInt,
            pad: IntArray,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssSize = ssSize,
                ssFlags = ssFlags,
                pad = pad,
            )
    }
}

public open class PosixSpawnattrT(
    public var posixAttrFlags: CShort,
    public var posixAttrPgroup: PidT,
    public var posixAttrSigmask: SigsetT,
    public var posixAttrSigdefault: SigsetT,
    public var posixAttrSchedpolicy: CInt,
    public var posixAttrSchedparam: SchedParam,
) {
    public open fun clone(): PosixSpawnattrT = PosixSpawnattrT(posixAttrFlags, posixAttrPgroup, posixAttrSigmask, posixAttrSigdefault, posixAttrSchedpolicy, posixAttrSchedparam)

    override fun toString(): String = "PosixSpawnattrT(posixAttrFlags=$posixAttrFlags, posixAttrPgroup=$posixAttrPgroup, posixAttrSigmask=$posixAttrSigmask, posixAttrSigdefault=$posixAttrSigdefault, posixAttrSchedpolicy=$posixAttrSchedpolicy, posixAttrSchedparam=$posixAttrSchedparam)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PosixSpawnattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PosixSpawnattrT",
                    fields =
                        listOf(
                            FieldSpec("posixAttrFlags", 2L, 2L),
                            FieldSpec("posixAttrPgroup", 4L, 4L),
                            FieldSpec("posixAttrSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("posixAttrSigdefault", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("posixAttrSchedpolicy", 4L, 4L),
                            FieldSpec("posixAttrSchedparam", 32L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PosixSpawnattrT(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSigmask")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSigdefault")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSchedpolicy")),
                        (SchedParam.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSchedparam")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.posixAttrFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.posixAttrPgroup)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSigmask"), value.posixAttrSigmask)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSigdefault"), value.posixAttrSigdefault)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSchedpolicy"), value.posixAttrSchedpolicy)
                    (SchedParam.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("posixAttrSchedparam"), value.posixAttrSchedparam)
                },
            )

        public fun typeLayout(): StructTypeLayout<PosixSpawnattrT> = TYPE_LAYOUT
    }
}

public open class GlobT internal constructor(
    public var glPathc: SizeT,
    glPathvCtorArg: MutPtr,
    public var glOffs: SizeT,
    glPadrCtorArg: MutPtr,
    glPtxCtorArg: MutPtr,
) {
    public var glPathv: MutPtr = glPathvCtorArg
        internal set

    public var glPadr: MutPtr = glPadrCtorArg
        internal set

    public var glPtx: MutPtr = glPtxCtorArg
        internal set

    public open fun clone(): GlobT = GlobT(glPathc, glPathv, glOffs, glPadr, glPtx)

    override fun toString(): String = "GlobT(glPathc=$glPathc, glPathv=$glPathv, glOffs=$glOffs, glPadr=$glPadr, glPtx=$glPtx)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", 8L, 8L),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("glOffs", 8L, 8L),
                            FieldSpec("glPadr", 8L, 8L),
                            FieldSpec("glPtx", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GlobT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.glPathc)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.glPathv)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.glOffs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.glPadr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.glPtx)
                },
            )

        public fun typeLayout(): StructTypeLayout<GlobT> = TYPE_LAYOUT

        public operator fun invoke(
            glPathc: SizeT,
            glPathv: MutPtr,
            glOffs: SizeT,
            glPadr: MutPtr,
            glPtx: MutPtr,
        ): GlobT =
            GlobT(
                glPathc = glPathc,
                glPathvCtorArg = glPathv,
                glOffs = glOffs,
                glPadrCtorArg = glPadr,
                glPtxCtorArg = glPtx,
            )
    }
}

public open class Mallinfo(
    public var arena: CUlong,
    public var ordblks: CInt,
    public var smblks: CInt,
    public var hblks: CInt,
    public var hblkhd: CInt,
    public var usmblks: CUlong,
    public var fsmblks: CUlong,
    public var uordblks: CUlong,
    public var fordblks: CUlong,
    public var keepcost: CInt,
) {
    public open fun clone(): Mallinfo = Mallinfo(arena, ordblks, smblks, hblks, hblkhd, usmblks, fsmblks, uordblks, fordblks, keepcost)

    override fun toString(): String = "Mallinfo(arena=$arena, ordblks=$ordblks, smblks=$smblks, hblks=$hblks, hblkhd=$hblkhd, usmblks=$usmblks, fsmblks=$fsmblks, uordblks=$uordblks, fordblks=$fordblks, keepcost=$keepcost)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mallinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mallinfo",
                    fields =
                        listOf(
                            FieldSpec("arena", 8L, 8L),
                            FieldSpec("ordblks", 4L, 4L),
                            FieldSpec("smblks", 4L, 4L),
                            FieldSpec("hblks", 4L, 4L),
                            FieldSpec("hblkhd", 4L, 4L),
                            FieldSpec("usmblks", 8L, 8L),
                            FieldSpec("fsmblks", 8L, 8L),
                            FieldSpec("uordblks", 8L, 8L),
                            FieldSpec("fordblks", 8L, 8L),
                            FieldSpec("keepcost", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mallinfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.arena)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ordblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.smblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.hblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.hblkhd)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.usmblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fsmblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.uordblks)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fordblks)
                    (PrimitiveLayouts.I32).writeNative(addr + 56L, value.keepcost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mallinfo> = TYPE_LAYOUT
    }
}

public open class ExitStatus(
    public var eTermination: CShort,
    public var eExit: CShort,
) {
    public open fun clone(): ExitStatus = ExitStatus(eTermination, eExit)

    override fun toString(): String = "ExitStatus(eTermination=$eTermination, eExit=$eExit)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ExitStatus> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ExitStatus",
                    fields =
                        listOf(
                            FieldSpec("eTermination", 2L, 2L),
                            FieldSpec("eExit", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ExitStatus(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.eTermination)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.eExit)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExitStatus> = TYPE_LAYOUT
    }
}

public open class Utmp(
    public var utUser: UByteArray,
    public var utId: UByteArray,
    public var utLine: UByteArray,
    public var utPid: PidT,
    public var utType: CShort,
    public var utTime: Time64T,
    public var utExit: ExitStatus,
    public var utHost: UByteArray,
    public var dblWordPad: CInt,
    public var reservedA: IntArray,
    public var reservedV: IntArray,
) {
    public open fun clone(): Utmp = Utmp(utUser, utId, utLine, utPid, utType, utTime, utExit, utHost, dblWordPad, reservedA, reservedV)

    override fun toString(): String = "Utmp(utUser=$utUser, utId=$utId, utLine=$utLine, utPid=$utPid, utType=$utType, utTime=$utTime, utExit=$utExit, utHost=$utHost, dblWordPad=$dblWordPad, reservedA=$reservedA, reservedV=$reservedV)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmp",
                    fields =
                        listOf(
                            FieldSpec("utUser", 256L, 1L),
                            FieldSpec("utId", 14L, 1L),
                            FieldSpec("utLine", 64L, 1L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utTime", 8L, 8L),
                            FieldSpec("utExit", 4L, 2L),
                            FieldSpec("utHost", 256L, 1L),
                            FieldSpec("dblWordPad", 4L, 4L),
                            FieldSpec("reservedA", 8L, 4L),
                            FieldSpec("reservedV", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmp(
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 256L),
                        (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr + 270L),
                        (PrimitiveLayouts.I32).readNative(addr + 336L),
                        (PrimitiveLayouts.I16).readNative(addr + 340L),
                        (PrimitiveLayouts.I64).readNative(addr + 344L),
                        (ExitStatus.typeLayout()).readNative(addr + 352L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 356L),
                        (PrimitiveLayouts.I32).readNative(addr + 612L),
                        (PrimitiveArrayLayouts.intArray(2)).readNative(addr + 616L),
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 624L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr, value.utUser)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 256L, value.utId)
                    (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr + 270L, value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + 336L, value.utPid)
                    (PrimitiveLayouts.I16).writeNative(addr + 340L, value.utType)
                    (PrimitiveLayouts.I64).writeNative(addr + 344L, value.utTime)
                    (ExitStatus.typeLayout()).writeNative(addr + 352L, value.utExit)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 356L, value.utHost)
                    (PrimitiveLayouts.I32).writeNative(addr + 612L, value.dblWordPad)
                    (PrimitiveArrayLayouts.intArray(2)).writeNative(addr + 616L, value.reservedA)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 624L, value.reservedV)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmp> = TYPE_LAYOUT
    }
}

public open class RegmatchT(
    public var rmSo: RegoffT,
    public var rmEo: RegoffT,
) {
    public open fun clone(): RegmatchT = RegmatchT(rmSo, rmEo)

    override fun toString(): String = "RegmatchT(rmSo=$rmSo, rmEo=$rmEo)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegmatchT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegmatchT",
                    fields =
                        listOf(
                            FieldSpec("rmSo", 8L, 8L),
                            FieldSpec("rmEo", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegmatchT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.rmSo)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.rmEo)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegmatchT> = TYPE_LAYOUT
    }
}

public open class RegexT internal constructor(
    public var reNsub: SizeT,
    reCompCtorArg: MutPtr,
    public var reCflags: CInt,
    public var reErroff: SizeT,
    public var reLen: SizeT,
    public var reUcoll: UIntArray,
    reLsubCtorArg: List<MutPtr>,
    reEsubCtorArg: List<MutPtr>,
    reMapCtorArg: MutPtr,
    public var maxsub: CInt,
    unusedCtorArg: List<MutPtr>,
) {
    public var reComp: MutPtr = reCompCtorArg
        internal set

    public var reLsub: List<MutPtr> = reLsubCtorArg
        internal set

    public var reEsub: List<MutPtr> = reEsubCtorArg
        internal set

    public var reMap: MutPtr = reMapCtorArg
        internal set

    public var unused: List<MutPtr> = unusedCtorArg
        internal set

    public open fun clone(): RegexT = RegexT(reNsub, reComp, reCflags, reErroff, reLen, reUcoll, reLsub, reEsub, reMap, maxsub, unused)

    override fun toString(): String = "RegexT(reNsub=$reNsub, reComp=$reComp, reCflags=$reCflags, reErroff=$reErroff, reLen=$reLen, reUcoll=$reUcoll, reLsub=$reLsub, reEsub=$reEsub, reMap=$reMap, maxsub=$maxsub, unused=$unused)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegexT",
                    fields =
                        listOf(
                            FieldSpec("reNsub", 8L, 8L),
                            FieldSpec("reComp", 8L, 8L),
                            FieldSpec("reCflags", 4L, 4L),
                            FieldSpec("reErroff", 8L, 8L),
                            FieldSpec("reLen", 8L, 8L),
                            FieldSpec("reUcoll", 8L, 4L),
                            FieldSpec("reLsub", 192L, 8L),
                            FieldSpec("reEsub", 192L, 8L),
                            FieldSpec("reMap", 8L, 8L),
                            FieldSpec("maxsub", 4L, 4L),
                            FieldSpec("unused", 272L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegexT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 40L),
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 24)).readNative(addr + 48L),
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 24)).readNative(addr + 240L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 432L),
                        (PrimitiveLayouts.I32).readNative(addr + 440L),
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 34)).readNative(addr + 448L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.reNsub)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.reComp)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.reCflags)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.reErroff)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.reLen)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 40L, value.reUcoll)
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 24)).writeNative(addr + 48L, value.reLsub)
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 24)).writeNative(addr + 240L, value.reEsub)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 432L, value.reMap)
                    (PrimitiveLayouts.I32).writeNative(addr + 440L, value.maxsub)
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 34)).writeNative(addr + 448L, value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegexT> = TYPE_LAYOUT

        public operator fun invoke(
            reNsub: SizeT,
            reComp: MutPtr,
            reCflags: CInt,
            reErroff: SizeT,
            reLen: SizeT,
            reUcoll: UIntArray,
            reLsub: List<MutPtr>,
            reEsub: List<MutPtr>,
            reMap: MutPtr,
            maxsub: CInt,
            unused: List<MutPtr>,
        ): RegexT =
            RegexT(
                reNsub = reNsub,
                reCompCtorArg = reComp,
                reCflags = reCflags,
                reErroff = reErroff,
                reLen = reLen,
                reUcoll = reUcoll,
                reLsubCtorArg = reLsub,
                reEsubCtorArg = reEsub,
                reMapCtorArg = reMap,
                maxsub = maxsub,
                unusedCtorArg = unused,
            )
    }
}

public open class Rlimit64(
    public var rlimCur: Rlim64T,
    public var rlimMax: Rlim64T,
) {
    public open fun clone(): Rlimit64 = Rlimit64(rlimCur, rlimMax)

    override fun toString(): String = "Rlimit64(rlimCur=$rlimCur, rlimMax=$rlimMax)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rlimit64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rlimit64",
                    fields =
                        listOf(
                            FieldSpec("rlimCur", 8L, 8L),
                            FieldSpec("rlimMax", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rlimit64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rlimMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rlimit64> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: ShmattT,
    public var shmCnattch: ShmattT,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmHandle: Uint32T,
    public var shmExtshm: CInt,
    public var shmPagesize: Int64T,
    public var shmLba: Uint64T,
    public var shmReserved0: Int64T,
    public var shmReserved1: Int64T,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmLpid, shmCpid, shmNattch, shmCnattch, shmAtime, shmDtime, shmCtime, shmHandle, shmExtshm, shmPagesize, shmLba, shmReserved0, shmReserved1)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmLpid=$shmLpid, shmCpid=$shmCpid, shmNattch=$shmNattch, shmCnattch=$shmCnattch, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmHandle=$shmHandle, shmExtshm=$shmExtshm, shmPagesize=$shmPagesize, shmLba=$shmLba, shmReserved0=$shmReserved0, shmReserved1=$shmReserved1)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 28L, 4L),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("shmCnattch", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmHandle", 4L, 4L),
                            FieldSpec("shmExtshm", 4L, 4L),
                            FieldSpec("shmPagesize", 8L, 8L),
                            FieldSpec("shmLba", 8L, 8L),
                            FieldSpec("shmReserved0", 8L, 8L),
                            FieldSpec("shmReserved1", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 92L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.shmCpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.shmCnattch)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.shmCtime)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.shmHandle)
                    (PrimitiveLayouts.I32).writeNative(addr + 92L, value.shmExtshm)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.shmPagesize)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.shmLba)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.shmReserved0)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.shmReserved1)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class Stat64(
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
    public var stSize: Off64T,
) {
    public open fun clone(): Stat64 = Stat64(stDev, stIno, stMode, stNlink, stFlag, stUid, stGid, stRdev, stSsize, stAtim, stMtim, stCtim, stBlksize, stBlocks, stVfstype, stVfs, stType, stGen, stReserved, stSize)

    override fun toString(): String = "Stat64(stDev=$stDev, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stFlag=$stFlag, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stSsize=$stSsize, stAtim=$stAtim, stMtim=$stMtim, stCtim=$stCtim, stBlksize=$stBlksize, stBlocks=$stBlocks, stVfstype=$stVfstype, stVfs=$stVfs, stType=$stType, stGen=$stGen, stReserved=$stReserved, stSize=$stSize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat64",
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
                            FieldSpec("stAtim", 16L, 8L),
                            FieldSpec("stMtim", 16L, 8L),
                            FieldSpec("stCtim", 16L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stVfstype", 4L, 4L),
                            FieldSpec("stVfs", 4L, 4L),
                            FieldSpec("stType", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stReserved", 40L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (StTimespec.typeLayout()).readNative(addr + 48L),
                        (StTimespec.typeLayout()).readNative(addr + 64L),
                        (StTimespec.typeLayout()).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (PrimitiveLayouts.U32).readNative(addr + 124L),
                        (PrimitiveArrayLayouts.uIntArray(10)).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 168L),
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
                    (StTimespec.typeLayout()).writeNative(addr + 48L, value.stAtim)
                    (StTimespec.typeLayout()).writeNative(addr + 64L, value.stMtim)
                    (StTimespec.typeLayout()).writeNative(addr + 80L, value.stCtim)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + 112L, value.stVfstype)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.stVfs)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.stType)
                    (PrimitiveLayouts.U32).writeNative(addr + 124L, value.stGen)
                    (PrimitiveArrayLayouts.uIntArray(10)).writeNative(addr + 128L, value.stReserved)
                    (PrimitiveLayouts.I64).writeNative(addr + 168L, value.stSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat64> = TYPE_LAYOUT
    }
}

public open class Mntent internal constructor(
    mntFsnameCtorArg: MutPtr,
    mntDirCtorArg: MutPtr,
    mntTypeCtorArg: MutPtr,
    mntOptsCtorArg: MutPtr,
    public var mntFreq: CInt,
    public var mntPassno: CInt,
) {
    public var mntFsname: MutPtr = mntFsnameCtorArg
        internal set

    public var mntDir: MutPtr = mntDirCtorArg
        internal set

    public var mntType: MutPtr = mntTypeCtorArg
        internal set

    public var mntOpts: MutPtr = mntOptsCtorArg
        internal set

    public open fun clone(): Mntent = Mntent(mntFsname, mntDir, mntType, mntOpts, mntFreq, mntPassno)

    override fun toString(): String = "Mntent(mntFsname=$mntFsname, mntDir=$mntDir, mntType=$mntType, mntOpts=$mntOpts, mntFreq=$mntFreq, mntPassno=$mntPassno)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mntent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mntent",
                    fields =
                        listOf(
                            FieldSpec("mntFsname", 8L, 8L),
                            FieldSpec("mntDir", 8L, 8L),
                            FieldSpec("mntType", 8L, 8L),
                            FieldSpec("mntOpts", 8L, 8L),
                            FieldSpec("mntFreq", 4L, 4L),
                            FieldSpec("mntPassno", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mntent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.mntFsname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.mntDir)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.mntType)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.mntOpts)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.mntFreq)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.mntPassno)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mntent> = TYPE_LAYOUT

        public operator fun invoke(
            mntFsname: MutPtr,
            mntDir: MutPtr,
            mntType: MutPtr,
            mntOpts: MutPtr,
            mntFreq: CInt,
            mntPassno: CInt,
        ): Mntent =
            Mntent(
                mntFsnameCtorArg = mntFsname,
                mntDirCtorArg = mntDir,
                mntTypeCtorArg = mntType,
                mntOptsCtorArg = mntOpts,
                mntFreq = mntFreq,
                mntPassno = mntPassno,
            )
    }
}

public open class IpcPerm(
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var seq: CUshort,
    public var reserved: CUshort,
    public var key: KeyT,
) {
    public open fun clone(): IpcPerm = IpcPerm(uid, gid, cuid, cgid, mode, seq, reserved, key)

    override fun toString(): String = "IpcPerm(uid=$uid, gid=$gid, cuid=$cuid, cgid=$cgid, mode=$mode, seq=$seq, reserved=$reserved, key=$key)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 2L, 2L),
                            FieldSpec("reserved", 2L, 2L),
                            FieldSpec("key", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.mode)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.seq)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.reserved)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.key)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class Entry internal constructor(
    keyCtorArg: MutPtr,
    dataCtorArg: MutPtr,
) {
    public var key: MutPtr = keyCtorArg
        internal set

    public var data: MutPtr = dataCtorArg
        internal set

    public open fun clone(): Entry = Entry(key, data)

    override fun toString(): String = "Entry(key=$key, data=$data)"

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

public open class MqAttr(
    public var mqFlags: CLong,
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqCurmsgs: CLong,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs)

    override fun toString(): String = "MqAttr(mqFlags=$mqFlags, mqMaxmsg=$mqMaxmsg, mqMsgsize=$mqMsgsize, mqCurmsgs=$mqCurmsgs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqFlags", 8L, 8L),
                            FieldSpec("mqMaxmsg", 8L, 8L),
                            FieldSpec("mqMsgsize", 8L, 8L),
                            FieldSpec("mqCurmsgs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mqFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mqMaxmsg)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mqMsgsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mqCurmsgs)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class Sembuf(
    public var semNum: CUshort,
    public var semOp: CShort,
    public var semFlg: CShort,
) {
    public open fun clone(): Sembuf = Sembuf(semNum, semOp, semFlg)

    override fun toString(): String = "Sembuf(semNum=$semNum, semOp=$semOp, semFlg=$semFlg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sembuf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sembuf",
                    fields =
                        listOf(
                            FieldSpec("semNum", 2L, 2L),
                            FieldSpec("semOp", 2L, 2L),
                            FieldSpec("semFlg", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sembuf(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.semNum)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.semOp)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.semFlg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sembuf> = TYPE_LAYOUT
    }
}

public open class IfNameindex internal constructor(
    public var ifIndex: CUint,
    ifNameCtorArg: MutPtr,
) {
    public var ifName: MutPtr = ifNameCtorArg
        internal set

    public open fun clone(): IfNameindex = IfNameindex(ifIndex, ifName)

    override fun toString(): String = "IfNameindex(ifIndex=$ifIndex, ifName=$ifName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfNameindex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfNameindex",
                    fields =
                        listOf(
                            FieldSpec("ifIndex", 4L, 4L),
                            FieldSpec("ifName", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfNameindex(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ifIndex)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ifName)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfNameindex> = TYPE_LAYOUT

        public operator fun invoke(
            ifIndex: CUint,
            ifName: MutPtr,
        ): IfNameindex =
            IfNameindex(
                ifIndex = ifIndex,
                ifNameCtorArg = ifName,
            )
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

public open class Sigaction(
    public var saSigaction: SighandlerT,
    // Note(union): this field is actually a union
    public var saMask: SigsetT,
    public var saFlags: CInt,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask, saFlags)

    override fun toString(): String = "Sigaction(saSigaction=$saSigaction, saMask=$saMask, saFlags=$saFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigaction> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigaction",
                    fields =
                        listOf(
                            FieldSpec("saSigaction", 8L, 8L),
                            FieldSpec("saMask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("saFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.saSigaction)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask"), value.saMask)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags"), value.saFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigaction> = TYPE_LAYOUT
    }
}

public open class PollCtlExt(
    public var version: UByte,
    public var command: UByte,
    public var events: CShort,
    public var fd: CInt,
    public var u: PollCtlExtU,
    public var reserved64: ULongArray,
) {
    public open fun clone(): PollCtlExt = PollCtlExt(version, command, events, fd, u, reserved64)

    override fun toString(): String = "PollCtlExt(version=$version, command=$command, events=$events, fd=$fd, u=$u, reserved64=$reserved64)"

    public companion object
}

public class PollCtlExtU internal constructor(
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

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__poll_ctl_ext_u").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: PollCtlExtU): Boolean = (((this.addr)?.rawAddress ?: 0L).toULong() == ((other.addr)?.rawAddress ?: 0L).toULong()) && this.data32 == other.data32 && this.data == other.data

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.addr!!).hashCode()
            state = 31 * state + (this.data32!!).hashCode()
            state = 31 * state + (this.data!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is PollCtlExtU -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            addr: MutPtr? = null,
            data32: UInt? = null,
            data: ULong? = null,
        ): PollCtlExtU =
            PollCtlExtU(
                addrCtorArg = addr,
                data32 = data32,
                data = data,
            )

        public fun typeLayout(): TypeLayout<PollCtlExtU> =
            object : TypeLayout<PollCtlExtU> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.U64).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.U64).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): PollCtlExtU =
                    PollCtlExtU((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.U32).readNative(addr), (PrimitiveLayouts.U64).readNative(addr))
                override fun writeNative(addr: Long, value: PollCtlExtU) {
                    value.addr?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.data32?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.data?.let { (PrimitiveLayouts.U64).writeNative(addr, it) }
                }
            }
    }
}
