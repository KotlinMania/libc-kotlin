@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nuttx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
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
    public var reserved: MutableList<Usize>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtim.clone(), stMtim.clone(), stCtim.clone(), stBlksize, stBlocks, reserved.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_atim: $stAtim, st_mtim: $stMtim, st_ctim: $stCtim, st_blksize: $stBlksize, st_blocks: $stBlocks, __reserved: $reserved }"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Sockaddr(
    public var saFamily: SaFamilyT,
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saFamily, saData.copyOf())

    override fun toString(): String = "sockaddr { sa_family: $saFamily, sa_data: ${saData.asList()} }"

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
    public var reserved: MutableList<Usize>,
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

    public open fun clone(): Passwd = Passwd(pwName, pwPasswd, pwUid, pwGid, pwGecos, pwDir, pwShell, reserved.toMutableList())

    override fun toString(): String = "passwd { pw_name: $pwName, pw_passwd: $pwPasswd, pw_uid: $pwUid, pw_gid: $pwGid, pw_gecos: $pwGecos, pw_dir: $pwDir, pw_shell: $pwShell, __reserved: $reserved }"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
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
            reserved: MutableList<Usize>,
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
    public var value: MutableList<Usize>,
) {
    public open fun clone(): SemT = SemT(value.toMutableList())

    override fun toString(): String = "sem_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("value", ((SEM_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, SEM_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, SEM_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT(
    public var value: MutableList<Usize>,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(value.toMutableList())

    override fun toString(): String = "pthread_attr_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_ATTR_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_ATTR_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_ATTR_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    public var value: MutableList<Usize>,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(value.toMutableList())

    override fun toString(): String = "pthread_mutex_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_MUTEX_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_MUTEX_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_MUTEX_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var value: MutableList<Usize>,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(value.toMutableList())

    override fun toString(): String = "pthread_cond_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_COND_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_COND_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_COND_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT(
    public var value: MutableList<Usize>,
) {
    public open fun clone(): PthreadCondattrT = PthreadCondattrT(value.toMutableList())

    override fun toString(): String = "pthread_condattr_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_CONDATTR_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_CONDATTR_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_CONDATTR_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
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
    public var reserved: MutableList<Usize>,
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

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intNCsPrecedes, intNSepBySpace, intNSignPosn, intPCsPrecedes, intPSepBySpace, intPSignPosn, reserved.toMutableList())

    override fun toString(): String = "lconv { decimal_point: $decimalPoint, thousands_sep: $thousandsSep, grouping: $grouping, int_curr_symbol: $intCurrSymbol, currency_symbol: $currencySymbol, mon_decimal_point: $monDecimalPoint, mon_thousands_sep: $monThousandsSep, mon_grouping: $monGrouping, positive_sign: $positiveSign, negative_sign: $negativeSign, int_frac_digits: $intFracDigits, frac_digits: $fracDigits, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, p_sign_posn: $pSignPosn, n_sign_posn: $nSignPosn, int_n_cs_precedes: $intNCsPrecedes, int_n_sep_by_space: $intNSepBySpace, int_n_sign_posn: $intNSignPosn, int_p_cs_precedes: $intPCsPrecedes, int_p_sep_by_space: $intPSepBySpace, int_p_sign_posn: $intPSignPosn, __reserved: $reserved }"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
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
            reserved: MutableList<Usize>,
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
    public var tmGmtoff: Isize,
    tmZoneCtorArg: ConstPtr,
    public var reserved: MutableList<Usize>,
) {
    public var tmZone: ConstPtr = tmZoneCtorArg
        internal set

    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst, tmGmtoff, tmZone, reserved.toMutableList())

    override fun toString(): String = "tm { tm_sec: $tmSec, tm_min: $tmMin, tm_hour: $tmHour, tm_mday: $tmMday, tm_mon: $tmMon, tm_year: $tmYear, tm_wday: $tmWday, tm_yday: $tmYday, tm_isdst: $tmIsdst, tm_gmtoff: $tmGmtoff, tm_zone: $tmZone, __reserved: $reserved }"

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
                            FieldSpec("tmGmtoff", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("tmZone", 8L, 8L),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmGmtoff")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone")),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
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
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmGmtoff"), value.tmGmtoff)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone"), value.tmZone)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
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
            tmGmtoff: Isize,
            tmZone: ConstPtr,
            reserved: MutableList<Usize>,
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
    public var reserved: MutableList<Usize>,
) {
    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiAddr, aiCanonname, aiNext, reserved.toMutableList())

    override fun toString(): String = "addrinfo { ai_flags: $aiFlags, ai_family: $aiFamily, ai_socktype: $aiSocktype, ai_protocol: $aiProtocol, ai_addrlen: $aiAddrlen, ai_addr: $aiAddr, ai_canonname: $aiCanonname, ai_next: $aiNext, __reserved: $reserved }"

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
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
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
            reserved: MutableList<Usize>,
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
    public var value: MutableList<Usize>,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(value.toMutableList())

    override fun toString(): String = "pthread_rwlock_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("value", ((PTHREAD_RWLOCK_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_RWLOCK_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, PTHREAD_RWLOCK_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class Statvfs(
    public var fBsize: Usize,
    public var fFrsize: Usize,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsblkcntT,
    public var fFfree: FsblkcntT,
    public var fFavail: FsblkcntT,
    public var fFsid: Usize,
    public var fFlag: Usize,
    public var fNamemax: Usize,
    public var reserved: MutableList<Usize>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, reserved.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dType: UByte,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dType, dName.toMutableList())

    override fun toString(): String = "dirent { d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", ((NAME_MAX + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (NAME_MAX + 1u).toIndex())).readNative(addr + 1L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (NAME_MAX + 1u).toIndex())).writeNative(addr + 1L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var value: UIntArray,
) {
    public open fun clone(): FdSet = FdSet(value.copyOf())

    override fun toString(): String = "fd_set { __val: ${value.asList()} }"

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
                        (PrimitiveArrayLayouts.uIntArray(FDSET_SIZE.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(FDSET_SIZE.toIndex())).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class SigsetT(
    public var value: UIntArray,
) {
    public open fun clone(): SigsetT = SigsetT(value.copyOf())

    override fun toString(): String = "sigset_t { __val: ${value.asList()} }"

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
                        (PrimitiveArrayLayouts.uIntArray(SIGSET_SIZE.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(SIGSET_SIZE.toIndex())).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saHandler: Usize,
    public var saMask: SigsetT,
    public var saFlags: Int,
    public var saUser: Usize,
    public var reserved: MutableList<Usize>,
) {
    public open fun clone(): Sigaction = Sigaction(saHandler, saMask.clone(), saFlags, saUser, reserved.toMutableList())

    override fun toString(): String = "sigaction { sa_handler: $saHandler, sa_mask: $saMask, sa_flags: $saFlags, sa_user: $saUser, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigaction> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigaction",
                    fields =
                        listOf(
                            FieldSpec("saHandler", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("saMask", SigsetT.typeLayout().sizeBytes, 4L),
                            FieldSpec("saFlags", 4L, 4L),
                            FieldSpec("saUser", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saHandler")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saUser")),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saHandler"), value.saHandler)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask"), value.saMask)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags"), value.saFlags)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saUser"), value.saUser)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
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
    public var reserved: MutableList<Usize>,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc.copyOf(), cSpeed, reserved.toMutableList())

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_cc: ${cCc.asList()}, c_speed: $cSpeed, __reserved: $reserved }"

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
                            FieldSpec("cSpeed", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("reserved", ((DEFAULT_RESERVED_SIZE).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cSpeed")),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveArrayLayouts.uByteArray(12)).writeNative(addr + 16L, value.cCc)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cSpeed"), value.cSpeed)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, DEFAULT_RESERVED_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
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
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr.clone(), sinZero.copyOf())

    override fun toString(): String = "sockaddr_in { sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: ${sinZero.asList()} }"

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
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Family, sin6Port, sin6Flowinfo, sin6Addr.clone(), sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId }"

    public companion object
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
    public var ssData: UIntArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssData.copyOf())

    override fun toString(): String = "sockaddr_storage { ss_family: $ssFamily, ss_data: ${ssData.asList()} }"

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
                        (PrimitiveArrayLayouts.uIntArray(SOCKADDR_STORAGE_SIZE.toIndex())).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uIntArray(SOCKADDR_STORAGE_SIZE.toIndex())).writeNative(addr + 4L, value.ssData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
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

public open class Ipv6Mreq(
    public var ipv6mrMultiaddr: In6Addr,
    public var ipv6mrInterface: UInt,
) {
    public open fun clone(): Ipv6Mreq = Ipv6Mreq(ipv6mrMultiaddr, ipv6mrInterface)

    override fun toString(): String = "ipv6_mreq { ipv6mr_multiaddr: $ipv6mrMultiaddr, ipv6mr_interface: $ipv6mrInterface }"

    public companion object
}
