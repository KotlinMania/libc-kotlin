// port-lint: source unix/solarish/x86_64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.solarish.SigsetT
import io.github.kotlinmania.libc.unix.solarish.StackT
import io.github.kotlinmania.libc.unix.solarish.Upad128T
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias GregT = CLong

public typealias Elf64Addr = CUlong

public typealias Elf64Half = CUshort

public typealias Elf64Off = CUlong

public typealias Elf64Sword = CInt

public typealias Elf64Sxword = CLong

public typealias Elf64Word = CUint

public typealias Elf64Xword = CUlong

public typealias Elf64Lword = CUlong

public typealias Elf64Phdr = CAnonymousElf64Phdr

public open class CAnonymousFpchipState(
    public var cw: UShort,
    public var sw: UShort,
    public var fctw: UByte,
    public var fxRsvd: UByte,
    public var fop: UShort,
    public var rip: ULong,
    public var rdp: ULong,
    public var mxcsr: UInt,
    public var mxcsrMask: UInt,
    public var st: List<Upad128T>,
    public var xmm: List<Upad128T>,
    public var fxIgn: List<Upad128T>,
    public var status: UInt,
    public var xstatus: UInt,
) {
    public open fun clone(): CAnonymousFpchipState = CAnonymousFpchipState(cw, sw, fctw, fxRsvd, fop, rip, rdp, mxcsr, mxcsrMask, st, xmm, fxIgn, status, xstatus)

    override fun toString(): String = "CAnonymousFpchipState(cw=$cw, sw=$sw, fctw=$fctw, fxRsvd=$fxRsvd, fop=$fop, rip=$rip, rdp=$rdp, mxcsr=$mxcsr, mxcsrMask=$mxcsrMask, st=$st, xmm=$xmm, fxIgn=$fxIgn, status=$status, xstatus=$xstatus)"

    public companion object
}

public open class CAnonymousElf64Phdr(
    public var pType: Elf64Word,
    public var pFlags: Elf64Word,
    public var pOffset: Elf64Off,
    public var pVaddr: Elf64Addr,
    public var pPaddr: Elf64Addr,
    public var pFilesz: Elf64Xword,
    public var pMemsz: Elf64Xword,
    public var pAlign: Elf64Xword,
) {
    public open fun clone(): CAnonymousElf64Phdr = CAnonymousElf64Phdr(pType, pFlags, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pAlign)

    override fun toString(): String = "CAnonymousElf64Phdr(pType=$pType, pFlags=$pFlags, pOffset=$pOffset, pVaddr=$pVaddr, pPaddr=$pPaddr, pFilesz=$pFilesz, pMemsz=$pMemsz, pAlign=$pAlign)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousElf64Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousElf64Phdr",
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
                    CAnonymousElf64Phdr(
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

        public fun typeLayout(): StructTypeLayout<CAnonymousElf64Phdr> = TYPE_LAYOUT
    }
}

public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: Elf64Addr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: Elf64Half,
    public var dlpiAdds: CUlonglong,
    public var dlpiSubs: CUlonglong,
) {
    public var dlpiName: ConstPtr = dlpiNameCtorArg
        internal set

    public var dlpiPhdr: ConstPtr = dlpiPhdrCtorArg
        internal set

    public open fun clone(): DlPhdrInfo = DlPhdrInfo(dlpiAddr, dlpiName, dlpiPhdr, dlpiPhnum, dlpiAdds, dlpiSubs)

    override fun toString(): String = "DlPhdrInfo(dlpiAddr=$dlpiAddr, dlpiName=$dlpiName, dlpiPhdr=$dlpiPhdr, dlpiPhnum=$dlpiPhnum, dlpiAdds=$dlpiAdds, dlpiSubs=$dlpiSubs)"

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
                            FieldSpec("dlpiAdds", 8L, 8L),
                            FieldSpec("dlpiSubs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlPhdrInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.dlpiAdds)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.dlpiSubs)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlPhdrInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dlpiAddr: Elf64Addr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: Elf64Half,
            dlpiAdds: CUlonglong,
            dlpiSubs: CUlonglong,
        ): DlPhdrInfo =
            DlPhdrInfo(
                dlpiAddr = dlpiAddr,
                dlpiNameCtorArg = dlpiName,
                dlpiPhdrCtorArg = dlpiPhdr,
                dlpiPhnum = dlpiPhnum,
                dlpiAdds = dlpiAdds,
                dlpiSubs = dlpiSubs,
            )
    }
}

public open class FpregsetT(
    public var fpRegSet: CAnonymousFpRegSet,
) {
    public open fun clone(): FpregsetT = FpregsetT(fpRegSet)

    override fun toString(): String = "FpregsetT(fpRegSet=$fpRegSet)"

    public companion object
}

public open class McontextT(
    public var gregs: LongArray,
    public var fpregs: FpregsetT,
) {
    public open fun clone(): McontextT = McontextT(gregs, fpregs)

    override fun toString(): String = "McontextT(gregs=$gregs, fpregs=$fpregs)"

    public companion object
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucSigmask: SigsetT,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucSigmask, ucStack, ucMcontext)

    override fun toString(): String = "UcontextT(ucFlags=$ucFlags, ucLink=$ucLink, ucSigmask=$ucSigmask, ucStack=$ucStack, ucMcontext=$ucMcontext)"

    public companion object {
        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucSigmask: SigsetT,
            ucStack: StackT,
            ucMcontext: McontextT,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucSigmask = ucSigmask,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
            )
    }
}

public open class CAnonymousFpRegSet(
    public var fpchipState: CAnonymousFpchipState? = null,
    public var fFpregs: List<UIntArray>? = null,
) {
    public open fun eq(other: CAnonymousFpRegSet): Boolean = this.fpchipState == other.fpchipState || (this.fFpregs!!.zip(other.fFpregs!!)).all({ (a, b) -> a.contentEquals(b) })

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.fFpregs!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousFpRegSet -> this.eq(other)
            else -> false
        }
}

// sys/regset.h
public val REG_GSBASE: CInt = 27

public val REG_FSBASE: CInt = 26

public val REG_DS: CInt = 25

public val REG_ES: CInt = 24

public val REG_GS: CInt = 23

public val REG_FS: CInt = 22

public val REG_SS: CInt = 21

public val REG_RSP: CInt = 20

public val REG_RFL: CInt = 19

public val REG_CS: CInt = 18

public val REG_RIP: CInt = 17

public val REG_ERR: CInt = 16

public val REG_TRAPNO: CInt = 15

public val REG_RAX: CInt = 14

public val REG_RCX: CInt = 13

public val REG_RDX: CInt = 12

public val REG_RBX: CInt = 11

public val REG_RBP: CInt = 10

public val REG_RSI: CInt = 9

public val REG_RDI: CInt = 8

public val REG_R8: CInt = 7

public val REG_R9: CInt = 6

public val REG_R10: CInt = 5

public val REG_R11: CInt = 4

public val REG_R12: CInt = 3

public val REG_R13: CInt = 2

public val REG_R14: CInt = 1

public val REG_R15: CInt = 0
