@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nuttx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UInt,
    public var stGid: UInt,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stAtim: Timespec,
    public var stMtim: Timespec,
    public var stCtim: Timespec,
    public var stBlksize: BlksizeT,
    public var stBlocks: Long,
    public var reserved: IntArray,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtim, stMtim, stCtim, stBlksize, stBlocks, reserved)

    override fun toString(): String = "Stat(stDev=$stDev, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stSize=$stSize, stAtim=$stAtim, stMtim=$stMtim, stCtim=$stCtim, stBlksize=$stBlksize, stBlocks=$stBlocks, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stIno", 2L, 2L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stAtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("stMtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("stCtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("stBlksize", 2L, 2L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.stMode)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stGid)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stSize)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim"), value.stAtim)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim"), value.stMtim)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim"), value.stCtim)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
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

public open class Passwd internal constructor(
    pwNameCtorArg: ConstPtr,
    pwPasswdCtorArg: ConstPtr,
    public var pwUid: UInt,
    public var pwGid: UInt,
    pwGecosCtorArg: ConstPtr,
    pwDirCtorArg: ConstPtr,
    pwShellCtorArg: ConstPtr,
    public var reserved: IntArray,
) {
    public var pwName: ConstPtr = pwNameCtorArg
        internal set

    public var pwPasswd: ConstPtr = pwPasswdCtorArg
        internal set

    public var pwGecos: ConstPtr = pwGecosCtorArg
        internal set

    public var pwDir: ConstPtr = pwDirCtorArg
        internal set

    public var pwShell: ConstPtr = pwShellCtorArg
        internal set

    public open fun clone(): Passwd = Passwd(pwName, pwPasswd, pwUid, pwGid, pwGecos, pwDir, pwShell, reserved)

    override fun toString(): String = "Passwd(pwName=$pwName, pwPasswd=$pwPasswd, pwUid=$pwUid, pwGid=$pwGid, pwGecos=$pwGecos, pwDir=$pwDir, pwShell=$pwShell, reserved=$reserved)"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Passwd(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pwGid)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 24L, value.pwGecos)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 32L, value.pwDir)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 40L, value.pwShell)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + 48L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Passwd> = TYPE_LAYOUT

        public operator fun invoke(
            pwName: ConstPtr,
            pwPasswd: ConstPtr,
            pwUid: UInt,
            pwGid: UInt,
            pwGecos: ConstPtr,
            pwDir: ConstPtr,
            pwShell: ConstPtr,
            reserved: IntArray,
        ): Passwd =
            Passwd(
                pwNameCtorArg = pwName,
                pwPasswdCtorArg = pwPasswd,
                pwUid = pwUid,
                pwGid = pwGid,
                pwGecosCtorArg = pwGecos,
                pwDirCtorArg = pwDir,
                pwShellCtorArg = pwShell,
                reserved = reserved,
            )
    }
}

public open class SemT(
    public var value: IntArray,
) {
    public open fun clone(): SemT = SemT(value)

    override fun toString(): String = "SemT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("value", ((SEM_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (PrimitiveArrayLayouts.intArray(SEM_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(SEM_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var value: IntArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(value)

    override fun toString(): String = "PthreadAttrT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_ATTR_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.intArray(PTHREAD_ATTR_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(PTHREAD_ATTR_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    public var value: IntArray,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(value)

    override fun toString(): String = "PthreadMutexT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_MUTEX_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveArrayLayouts.intArray(PTHREAD_MUTEX_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(PTHREAD_MUTEX_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var value: IntArray,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(value)

    override fun toString(): String = "PthreadCondT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_COND_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveArrayLayouts.intArray(PTHREAD_COND_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(PTHREAD_COND_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT(
    public var value: IntArray,
) {
    public open fun clone(): PthreadCondattrT = PthreadCondattrT(value)

    override fun toString(): String = "PthreadCondattrT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_CONDATTR_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveArrayLayouts.intArray(PTHREAD_CONDATTR_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(PTHREAD_CONDATTR_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT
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

public open class Lconv internal constructor(
    decimalPointCtorArg: ConstPtr,
    thousandsSepCtorArg: ConstPtr,
    groupingCtorArg: ConstPtr,
    intCurrSymbolCtorArg: ConstPtr,
    currencySymbolCtorArg: ConstPtr,
    monDecimalPointCtorArg: ConstPtr,
    monThousandsSepCtorArg: ConstPtr,
    monGroupingCtorArg: ConstPtr,
    positiveSignCtorArg: ConstPtr,
    negativeSignCtorArg: ConstPtr,
    public var intFracDigits: Byte,
    public var fracDigits: Byte,
    public var pCsPrecedes: Byte,
    public var pSepBySpace: Byte,
    public var nCsPrecedes: Byte,
    public var nSepBySpace: Byte,
    public var pSignPosn: Byte,
    public var nSignPosn: Byte,
    public var intNCsPrecedes: Byte,
    public var intNSepBySpace: Byte,
    public var intNSignPosn: Byte,
    public var intPCsPrecedes: Byte,
    public var intPSepBySpace: Byte,
    public var intPSignPosn: Byte,
    public var reserved: IntArray,
) {
    public var decimalPoint: ConstPtr = decimalPointCtorArg
        internal set

    public var thousandsSep: ConstPtr = thousandsSepCtorArg
        internal set

    public var grouping: ConstPtr = groupingCtorArg
        internal set

    public var intCurrSymbol: ConstPtr = intCurrSymbolCtorArg
        internal set

    public var currencySymbol: ConstPtr = currencySymbolCtorArg
        internal set

    public var monDecimalPoint: ConstPtr = monDecimalPointCtorArg
        internal set

    public var monThousandsSep: ConstPtr = monThousandsSepCtorArg
        internal set

    public var monGrouping: ConstPtr = monGroupingCtorArg
        internal set

    public var positiveSign: ConstPtr = positiveSignCtorArg
        internal set

    public var negativeSign: ConstPtr = negativeSignCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intNCsPrecedes, intNSepBySpace, intNSignPosn, intPCsPrecedes, intPSepBySpace, intPSignPosn, reserved)

    override fun toString(): String = "Lconv(decimalPoint=$decimalPoint, thousandsSep=$thousandsSep, grouping=$grouping, intCurrSymbol=$intCurrSymbol, currencySymbol=$currencySymbol, monDecimalPoint=$monDecimalPoint, monThousandsSep=$monThousandsSep, monGrouping=$monGrouping, positiveSign=$positiveSign, negativeSign=$negativeSign, intFracDigits=$intFracDigits, fracDigits=$fracDigits, pCsPrecedes=$pCsPrecedes, pSepBySpace=$pSepBySpace, nCsPrecedes=$nCsPrecedes, nSepBySpace=$nSepBySpace, pSignPosn=$pSignPosn, nSignPosn=$nSignPosn, intNCsPrecedes=$intNCsPrecedes, intNSepBySpace=$intNSepBySpace, intNSignPosn=$intNSignPosn, intPCsPrecedes=$intPCsPrecedes, intPSepBySpace=$intPSepBySpace, intPSignPosn=$intPSignPosn, reserved=$reserved)"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lconv(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.I8).readNative(addr + 80L),
                        (PrimitiveLayouts.I8).readNative(addr + 81L),
                        (PrimitiveLayouts.I8).readNative(addr + 82L),
                        (PrimitiveLayouts.I8).readNative(addr + 83L),
                        (PrimitiveLayouts.I8).readNative(addr + 84L),
                        (PrimitiveLayouts.I8).readNative(addr + 85L),
                        (PrimitiveLayouts.I8).readNative(addr + 86L),
                        (PrimitiveLayouts.I8).readNative(addr + 87L),
                        (PrimitiveLayouts.I8).readNative(addr + 88L),
                        (PrimitiveLayouts.I8).readNative(addr + 89L),
                        (PrimitiveLayouts.I8).readNative(addr + 90L),
                        (PrimitiveLayouts.I8).readNative(addr + 91L),
                        (PrimitiveLayouts.I8).readNative(addr + 92L),
                        (PrimitiveLayouts.I8).readNative(addr + 93L),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + 96L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.decimalPoint)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.thousandsSep)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.grouping)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 24L, value.intCurrSymbol)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 32L, value.currencySymbol)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 40L, value.monDecimalPoint)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 48L, value.monThousandsSep)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 56L, value.monGrouping)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 64L, value.positiveSign)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 72L, value.negativeSign)
                    (PrimitiveLayouts.I8).writeNative(addr + 80L, value.intFracDigits)
                    (PrimitiveLayouts.I8).writeNative(addr + 81L, value.fracDigits)
                    (PrimitiveLayouts.I8).writeNative(addr + 82L, value.pCsPrecedes)
                    (PrimitiveLayouts.I8).writeNative(addr + 83L, value.pSepBySpace)
                    (PrimitiveLayouts.I8).writeNative(addr + 84L, value.nCsPrecedes)
                    (PrimitiveLayouts.I8).writeNative(addr + 85L, value.nSepBySpace)
                    (PrimitiveLayouts.I8).writeNative(addr + 86L, value.pSignPosn)
                    (PrimitiveLayouts.I8).writeNative(addr + 87L, value.nSignPosn)
                    (PrimitiveLayouts.I8).writeNative(addr + 88L, value.intNCsPrecedes)
                    (PrimitiveLayouts.I8).writeNative(addr + 89L, value.intNSepBySpace)
                    (PrimitiveLayouts.I8).writeNative(addr + 90L, value.intNSignPosn)
                    (PrimitiveLayouts.I8).writeNative(addr + 91L, value.intPCsPrecedes)
                    (PrimitiveLayouts.I8).writeNative(addr + 92L, value.intPSepBySpace)
                    (PrimitiveLayouts.I8).writeNative(addr + 93L, value.intPSignPosn)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + 96L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lconv> = TYPE_LAYOUT

        public operator fun invoke(
            decimalPoint: ConstPtr,
            thousandsSep: ConstPtr,
            grouping: ConstPtr,
            intCurrSymbol: ConstPtr,
            currencySymbol: ConstPtr,
            monDecimalPoint: ConstPtr,
            monThousandsSep: ConstPtr,
            monGrouping: ConstPtr,
            positiveSign: ConstPtr,
            negativeSign: ConstPtr,
            intFracDigits: Byte,
            fracDigits: Byte,
            pCsPrecedes: Byte,
            pSepBySpace: Byte,
            nCsPrecedes: Byte,
            nSepBySpace: Byte,
            pSignPosn: Byte,
            nSignPosn: Byte,
            intNCsPrecedes: Byte,
            intNSepBySpace: Byte,
            intNSignPosn: Byte,
            intPCsPrecedes: Byte,
            intPSepBySpace: Byte,
            intPSignPosn: Byte,
            reserved: IntArray,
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
                reserved = reserved,
            )
    }
}

public open class Tm internal constructor(
    public var tmSec: Int,
    public var tmMin: Int,
    public var tmHour: Int,
    public var tmMday: Int,
    public var tmMon: Int,
    public var tmYear: Int,
    public var tmWday: Int,
    public var tmYday: Int,
    public var tmIsdst: Int,
    public var tmGmtoff: Int,
    tmZoneCtorArg: ConstPtr,
    public var reserved: IntArray,
) {
    public var tmZone: ConstPtr = tmZoneCtorArg
        internal set

    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst, tmGmtoff, tmZone, reserved)

    override fun toString(): String = "Tm(tmSec=$tmSec, tmMin=$tmMin, tmHour=$tmHour, tmMday=$tmMday, tmMon=$tmMon, tmYear=$tmYear, tmWday=$tmWday, tmYday=$tmYday, tmIsdst=$tmIsdst, tmGmtoff=$tmGmtoff, tmZone=$tmZone, reserved=$reserved)"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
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
                        (PrimitiveLayouts.ISIZE32).readNative(addr + 36L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + 48L),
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
                    (PrimitiveLayouts.ISIZE32).writeNative(addr + 36L, value.tmGmtoff)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 40L, value.tmZone)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + 48L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT

        public operator fun invoke(
            tmSec: Int,
            tmMin: Int,
            tmHour: Int,
            tmMday: Int,
            tmMon: Int,
            tmYear: Int,
            tmWday: Int,
            tmYday: Int,
            tmIsdst: Int,
            tmGmtoff: Int,
            tmZone: ConstPtr,
            reserved: IntArray,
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
                reserved = reserved,
            )
    }
}

public open class Addrinfo internal constructor(
    public var aiFlags: Int,
    public var aiFamily: Int,
    public var aiSocktype: Int,
    public var aiProtocol: Int,
    public var aiAddrlen: SocklenT,
    aiAddrCtorArg: MutPtr,
    aiCanonnameCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
    public var reserved: IntArray,
) {
    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiAddr, aiCanonname, aiNext, reserved)

    override fun toString(): String = "Addrinfo(aiFlags=$aiFlags, aiFamily=$aiFamily, aiSocktype=$aiSocktype, aiProtocol=$aiProtocol, aiAddrlen=$aiAddrlen, aiAddr=$aiAddr, aiCanonname=$aiCanonname, aiNext=$aiNext, reserved=$reserved)"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Addrinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.aiAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.aiNext)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + 48L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: Int,
            aiFamily: Int,
            aiSocktype: Int,
            aiProtocol: Int,
            aiAddrlen: SocklenT,
            aiAddr: MutPtr,
            aiCanonname: MutPtr,
            aiNext: MutPtr,
            reserved: IntArray,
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
                reserved = reserved,
            )
    }
}

public open class PthreadRwlockT(
    public var value: IntArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(value)

    override fun toString(): String = "PthreadRwlockT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_RWLOCK_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveArrayLayouts.intArray(PTHREAD_RWLOCK_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(PTHREAD_RWLOCK_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class Statvfs(
    public var fBsize: Int,
    public var fFrsize: Int,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsblkcntT,
    public var fFfree: FsblkcntT,
    public var fFavail: FsblkcntT,
    public var fFsid: Int,
    public var fFlag: Int,
    public var fNamemax: Int,
    public var reserved: IntArray,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, reserved)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", 4L, 4L),
                            FieldSpec("fFrsize", 4L, 4L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", 4L, 4L),
                            FieldSpec("fFlag", 4L, 4L),
                            FieldSpec("fNamemax", 4L, 4L),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.USIZE32).readNative(addr),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 56L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 60L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 64L),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + 68L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE32).writeNative(addr, value.fBsize)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 4L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFavail)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 56L, value.fFsid)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 60L, value.fFlag)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 64L, value.fNamemax)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + 68L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dType: UByte,
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dType, dName)

    override fun toString(): String = "Dirent(dType=$dType, dName=$dName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", ((NAME_MAX + 1).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(NAME_MAX + 1)).readNative(addr + 1L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.dType)
                    (PrimitiveArrayLayouts.uByteArray(NAME_MAX + 1)).writeNative(addr + 1L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var value: UIntArray,
) {
    public open fun clone(): FdSet = FdSet(value)

    override fun toString(): String = "FdSet(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("value", ((FDSET_SIZE).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (PrimitiveArrayLayouts.uIntArray(FDSET_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(FDSET_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class SigsetT(
    public var value: UIntArray,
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
                            FieldSpec("value", ((SIGSET_SIZE).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uIntArray(SIGSET_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(SIGSET_SIZE)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saHandler: Int,
    public var saMask: SigsetT,
    public var saFlags: Int,
    public var saUser: Int,
    public var reserved: IntArray,
) {
    public open fun clone(): Sigaction = Sigaction(saHandler, saMask, saFlags, saUser, reserved)

    override fun toString(): String = "Sigaction(saHandler=$saHandler, saMask=$saMask, saFlags=$saFlags, saUser=$saUser, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigaction> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigaction",
                    fields =
                        listOf(
                            FieldSpec("saHandler", 4L, 4L),
                            FieldSpec("saMask", SigsetT.typeLayout().sizeBytes, 4L),
                            FieldSpec("saFlags", 4L, 4L),
                            FieldSpec("saUser", 4L, 4L),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.USIZE32).readNative(addr),
                        (SigsetT.typeLayout()).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags")),
                        (PrimitiveLayouts.USIZE32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saUser")),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE32).writeNative(addr, value.saHandler)
                    (SigsetT.typeLayout()).writeNative(addr + 4L, value.saMask)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags"), value.saFlags)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saUser"), value.saUser)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigaction> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: UByteArray,
    public var cSpeed: SpeedT,
    public var reserved: IntArray,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc, cSpeed, reserved)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cCc=$cCc, cSpeed=$cSpeed, reserved=$reserved)"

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
                            FieldSpec("cCc", 12L, 1L),
                            FieldSpec("cSpeed", 8L, 8L),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(12)).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveArrayLayouts.uByteArray(12)).writeNative(addr + 16L, value.cCc)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.cSpeed)
                    (PrimitiveArrayLayouts.intArray(DEFAULT_RESERVED_SIZE)).writeNative(addr + 40L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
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
    public var ssData: UIntArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssData)

    override fun toString(): String = "SockaddrStorage(ssFamily=$ssFamily, ssData=$ssData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssData", ((SOCKADDR_STORAGE_SIZE).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uIntArray(SOCKADDR_STORAGE_SIZE)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uIntArray(SOCKADDR_STORAGE_SIZE)).writeNative(addr + 4L, value.ssData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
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

public open class Ipv6Mreq(
    public var ipv6mrMultiaddr: In6Addr,
    public var ipv6mrInterface: UInt,
) {
    public open fun clone(): Ipv6Mreq = Ipv6Mreq(ipv6mrMultiaddr, ipv6mrInterface)

    override fun toString(): String = "Ipv6Mreq(ipv6mrMultiaddr=$ipv6mrMultiaddr, ipv6mrInterface=$ipv6mrInterface)"

    public companion object
}
