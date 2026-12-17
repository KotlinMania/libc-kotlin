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
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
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

    override fun toString(): String = "__c_anonymous_fpchip_state { cw: $cw, sw: $sw, fctw: $fctw, __fx_rsvd: $fxRsvd, fop: $fop, rip: $rip, rdp: $rdp, mxcsr: $mxcsr, mxcsr_mask: $mxcsrMask, st: $st, xmm: $xmm, __fx_ign: $fxIgn, status: $status, xstatus: $xstatus }"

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

    override fun toString(): String = "__c_anonymous_Elf64_Phdr { p_type: $pType, p_flags: $pFlags, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousElf64Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousElf64Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pOffset", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pVaddr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pPaddr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pFilesz", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pMemsz", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pAlign", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousElf64Phdr(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pOffset")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVaddr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPaddr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pFilesz")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pMemsz")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pAlign")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.pType)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.pFlags)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pOffset"), value.pOffset)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pVaddr"), value.pVaddr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pPaddr"), value.pPaddr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pFilesz"), value.pFilesz)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pMemsz"), value.pMemsz)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pAlign"), value.pAlign)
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

    override fun toString(): String = "dl_phdr_info { dlpi_addr: $dlpiAddr, dlpi_name: $dlpiName, dlpi_phdr: $dlpiPhdr, dlpi_phnum: $dlpiPhnum, dlpi_adds: $dlpiAdds, dlpi_subs: $dlpiSubs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlPhdrInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlPhdrInfo",
                    fields =
                        listOf(
                            FieldSpec("dlpiAddr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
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
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiAddr")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiName")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiPhdr")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiPhnum")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiAdds")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiSubs")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiAddr"), value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiName"), value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiPhdr"), value.dlpiPhdr)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiPhnum"), value.dlpiPhnum)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiAdds"), value.dlpiAdds)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiSubs"), value.dlpiSubs)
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

    override fun toString(): String = "fpregset_t { fp_reg_set: $fpRegSet }"

    public companion object
}

public open class McontextT(
    public var gregs: MutableList<GregT>,
    public var fpregs: FpregsetT,
) {
    public open fun clone(): McontextT = McontextT(gregs.toMutableList(), fpregs)

    override fun toString(): String = "mcontext_t { gregs: $gregs, fpregs: $fpregs }"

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

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_sigmask: $ucSigmask, uc_stack: $ucStack, uc_mcontext: $ucMcontext }"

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
public val REG_GSBASE: CInt = 27.toCInt()

public val REG_FSBASE: CInt = 26.toCInt()

public val REG_DS: CInt = 25.toCInt()

public val REG_ES: CInt = 24.toCInt()

public val REG_GS: CInt = 23.toCInt()

public val REG_FS: CInt = 22.toCInt()

public val REG_SS: CInt = 21.toCInt()

public val REG_RSP: CInt = 20.toCInt()

public val REG_RFL: CInt = 19.toCInt()

public val REG_CS: CInt = 18.toCInt()

public val REG_RIP: CInt = 17.toCInt()

public val REG_ERR: CInt = 16.toCInt()

public val REG_TRAPNO: CInt = 15.toCInt()

public val REG_RAX: CInt = 14.toCInt()

public val REG_RCX: CInt = 13.toCInt()

public val REG_RDX: CInt = 12.toCInt()

public val REG_RBX: CInt = 11.toCInt()

public val REG_RBP: CInt = 10.toCInt()

public val REG_RSI: CInt = 9.toCInt()

public val REG_RDI: CInt = 8.toCInt()

public val REG_R8: CInt = 7.toCInt()

public val REG_R9: CInt = 6.toCInt()

public val REG_R10: CInt = 5.toCInt()

public val REG_R11: CInt = 4.toCInt()

public val REG_R12: CInt = 3.toCInt()

public val REG_R13: CInt = 2.toCInt()

public val REG_R14: CInt = 1.toCInt()

public val REG_R15: CInt = 0.toCInt()
