@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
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
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public fun interface FnCallback {
    public operator fun invoke()
}

public open class Reg32(
    public var rFs: UInt,
    public var rEs: UInt,
    public var rDs: UInt,
    public var rEdi: UInt,
    public var rEsi: UInt,
    public var rEbp: UInt,
    public var rIsp: UInt,
    public var rEbx: UInt,
    public var rEdx: UInt,
    public var rEcx: UInt,
    public var rEax: UInt,
    public var rTrapno: UInt,
    public var rErr: UInt,
    public var rEip: UInt,
    public var rCs: UInt,
    public var rEflags: UInt,
    public var rEsp: UInt,
    public var rSs: UInt,
    public var rGs: UInt,
) {
    public open fun clone(): Reg32 = Reg32(rFs, rEs, rDs, rEdi, rEsi, rEbp, rIsp, rEbx, rEdx, rEcx, rEax, rTrapno, rErr, rEip, rCs, rEflags, rEsp, rSs, rGs)

    override fun toString(): String = "reg32 { r_fs: $rFs, r_es: $rEs, r_ds: $rDs, r_edi: $rEdi, r_esi: $rEsi, r_ebp: $rEbp, r_isp: $rIsp, r_ebx: $rEbx, r_edx: $rEdx, r_ecx: $rEcx, r_eax: $rEax, r_trapno: $rTrapno, r_err: $rErr, r_eip: $rEip, r_cs: $rCs, r_eflags: $rEflags, r_esp: $rEsp, r_ss: $rSs, r_gs: $rGs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Reg32> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Reg32",
                    fields =
                        listOf(
                            FieldSpec("rFs", 4L, 4L),
                            FieldSpec("rEs", 4L, 4L),
                            FieldSpec("rDs", 4L, 4L),
                            FieldSpec("rEdi", 4L, 4L),
                            FieldSpec("rEsi", 4L, 4L),
                            FieldSpec("rEbp", 4L, 4L),
                            FieldSpec("rIsp", 4L, 4L),
                            FieldSpec("rEbx", 4L, 4L),
                            FieldSpec("rEdx", 4L, 4L),
                            FieldSpec("rEcx", 4L, 4L),
                            FieldSpec("rEax", 4L, 4L),
                            FieldSpec("rTrapno", 4L, 4L),
                            FieldSpec("rErr", 4L, 4L),
                            FieldSpec("rEip", 4L, 4L),
                            FieldSpec("rCs", 4L, 4L),
                            FieldSpec("rEflags", 4L, 4L),
                            FieldSpec("rEsp", 4L, 4L),
                            FieldSpec("rSs", 4L, 4L),
                            FieldSpec("rGs", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Reg32(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.rFs)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.rEs)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.rDs)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.rEdi)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.rEsi)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.rEbp)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.rIsp)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.rEbx)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.rEdx)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.rEcx)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.rEax)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.rTrapno)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.rErr)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.rEip)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.rCs)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.rEflags)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.rEsp)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.rSs)
                    (PrimitiveLayouts.U32).writeNative(addr + 72L, value.rGs)
                },
            )

        public fun typeLayout(): StructTypeLayout<Reg32> = TYPE_LAYOUT
    }
}

public open class Reg(
    public var rR15: Long,
    public var rR14: Long,
    public var rR13: Long,
    public var rR12: Long,
    public var rR11: Long,
    public var rR10: Long,
    public var rR9: Long,
    public var rR8: Long,
    public var rRdi: Long,
    public var rRsi: Long,
    public var rRbp: Long,
    public var rRbx: Long,
    public var rRdx: Long,
    public var rRcx: Long,
    public var rRax: Long,
    public var rTrapno: UInt,
    public var rFs: UShort,
    public var rGs: UShort,
    public var rErr: UInt,
    public var rEs: UShort,
    public var rDs: UShort,
    public var rRip: Long,
    public var rCs: Long,
    public var rRflags: Long,
    public var rRsp: Long,
    public var rSs: Long,
) {
    public open fun clone(): Reg = Reg(rR15, rR14, rR13, rR12, rR11, rR10, rR9, rR8, rRdi, rRsi, rRbp, rRbx, rRdx, rRcx, rRax, rTrapno, rFs, rGs, rErr, rEs, rDs, rRip, rCs, rRflags, rRsp, rSs)

    override fun toString(): String = "reg { r_r15: $rR15, r_r14: $rR14, r_r13: $rR13, r_r12: $rR12, r_r11: $rR11, r_r10: $rR10, r_r9: $rR9, r_r8: $rR8, r_rdi: $rRdi, r_rsi: $rRsi, r_rbp: $rRbp, r_rbx: $rRbx, r_rdx: $rRdx, r_rcx: $rRcx, r_rax: $rRax, r_trapno: $rTrapno, r_fs: $rFs, r_gs: $rGs, r_err: $rErr, r_es: $rEs, r_ds: $rDs, r_rip: $rRip, r_cs: $rCs, r_rflags: $rRflags, r_rsp: $rRsp, r_ss: $rSs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Reg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Reg",
                    fields =
                        listOf(
                            FieldSpec("rR15", 8L, 8L),
                            FieldSpec("rR14", 8L, 8L),
                            FieldSpec("rR13", 8L, 8L),
                            FieldSpec("rR12", 8L, 8L),
                            FieldSpec("rR11", 8L, 8L),
                            FieldSpec("rR10", 8L, 8L),
                            FieldSpec("rR9", 8L, 8L),
                            FieldSpec("rR8", 8L, 8L),
                            FieldSpec("rRdi", 8L, 8L),
                            FieldSpec("rRsi", 8L, 8L),
                            FieldSpec("rRbp", 8L, 8L),
                            FieldSpec("rRbx", 8L, 8L),
                            FieldSpec("rRdx", 8L, 8L),
                            FieldSpec("rRcx", 8L, 8L),
                            FieldSpec("rRax", 8L, 8L),
                            FieldSpec("rTrapno", 4L, 4L),
                            FieldSpec("rFs", 2L, 2L),
                            FieldSpec("rGs", 2L, 2L),
                            FieldSpec("rErr", 4L, 4L),
                            FieldSpec("rEs", 2L, 2L),
                            FieldSpec("rDs", 2L, 2L),
                            FieldSpec("rRip", 8L, 8L),
                            FieldSpec("rCs", 8L, 8L),
                            FieldSpec("rRflags", 8L, 8L),
                            FieldSpec("rRsp", 8L, 8L),
                            FieldSpec("rSs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Reg(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (PrimitiveLayouts.U16).readNative(addr + 124L),
                        (PrimitiveLayouts.U16).readNative(addr + 126L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U16).readNative(addr + 132L),
                        (PrimitiveLayouts.U16).readNative(addr + 134L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.I64).readNative(addr + 144L),
                        (PrimitiveLayouts.I64).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
                        (PrimitiveLayouts.I64).readNative(addr + 168L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.rR15)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.rR14)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.rR13)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.rR12)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.rR11)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.rR10)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.rR9)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.rR8)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.rRdi)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.rRsi)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.rRbp)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.rRbx)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.rRdx)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.rRcx)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.rRax)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.rTrapno)
                    (PrimitiveLayouts.U16).writeNative(addr + 124L, value.rFs)
                    (PrimitiveLayouts.U16).writeNative(addr + 126L, value.rGs)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.rErr)
                    (PrimitiveLayouts.U16).writeNative(addr + 132L, value.rEs)
                    (PrimitiveLayouts.U16).writeNative(addr + 134L, value.rDs)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.rRip)
                    (PrimitiveLayouts.I64).writeNative(addr + 144L, value.rCs)
                    (PrimitiveLayouts.I64).writeNative(addr + 152L, value.rRflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.rRsp)
                    (PrimitiveLayouts.I64).writeNative(addr + 168L, value.rSs)
                },
            )

        public fun typeLayout(): StructTypeLayout<Reg> = TYPE_LAYOUT
    }
}

public open class Fpreg32(
    public var fprEnv: UIntArray,
    public var fprAcc: List<UByteArray>,
    public var fprExSw: UInt,
    public var fprPad: UByteArray,
) {
    public open fun clone(): Fpreg32 = Fpreg32(fprEnv.copyOf(), fprAcc, fprExSw, fprPad.copyOf())

    override fun toString(): String = "fpreg32 { fpr_env: ${fprEnv.asList()}, fpr_acc: $fprAcc, fpr_ex_sw: $fprExSw, fpr_pad: ${fprPad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fpreg32> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fpreg32",
                    fields =
                        listOf(
                            FieldSpec("fprEnv", 28L, 4L),
                            FieldSpec("fprAcc", 80L, 1L),
                            FieldSpec("fprExSw", 4L, 4L),
                            FieldSpec("fprPad", 64L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fpreg32(
                        (PrimitiveArrayLayouts.uIntArray(7)).readNative(addr),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(10), 8)).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 108L),
                        (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr + 112L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(7)).writeNative(addr, value.fprEnv)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(10), 8)).writeNative(addr + 28L, value.fprAcc)
                    (PrimitiveLayouts.U32).writeNative(addr + 108L, value.fprExSw)
                    (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr + 112L, value.fprPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fpreg32> = TYPE_LAYOUT
    }
}

public open class Fpreg(
    public var fprEnv: ULongArray,
    public var fprAcc: List<UByteArray>,
    public var fprXacc: List<UByteArray>,
    public var fprSpare: ULongArray,
) {
    public open fun clone(): Fpreg = Fpreg(fprEnv.copyOf(), fprAcc, fprXacc, fprSpare.copyOf())

    override fun toString(): String = "fpreg { fpr_env: ${fprEnv.asList()}, fpr_acc: $fprAcc, fpr_xacc: $fprXacc, fpr_spare: ${fprSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fpreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fpreg",
                    fields =
                        listOf(
                            FieldSpec("fprEnv", 32L, 8L),
                            FieldSpec("fprAcc", 128L, 1L),
                            FieldSpec("fprXacc", 256L, 1L),
                            FieldSpec("fprSpare", 96L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fpreg(
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 8)).readNative(addr + 32L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 16)).readNative(addr + 160L),
                        (PrimitiveArrayLayouts.uLongArray(12)).readNative(addr + 416L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr, value.fprEnv)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 8)).writeNative(addr + 32L, value.fprAcc)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 16)).writeNative(addr + 160L, value.fprXacc)
                    (PrimitiveArrayLayouts.uLongArray(12)).writeNative(addr + 416L, value.fprSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fpreg> = TYPE_LAYOUT
    }
}

public open class Xmmreg(
    public var xmmEnv: UIntArray,
    public var xmmAcc: List<UByteArray>,
    public var xmmReg: List<UByteArray>,
    public var xmmPad: UByteArray,
) {
    public open fun clone(): Xmmreg = Xmmreg(xmmEnv.copyOf(), xmmAcc, xmmReg, xmmPad.copyOf())

    override fun toString(): String = "xmmreg { xmm_env: ${xmmEnv.asList()}, xmm_acc: $xmmAcc, xmm_reg: $xmmReg, xmm_pad: ${xmmPad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Xmmreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Xmmreg",
                    fields =
                        listOf(
                            FieldSpec("xmmEnv", 32L, 4L),
                            FieldSpec("xmmAcc", 128L, 1L),
                            FieldSpec("xmmReg", 128L, 1L),
                            FieldSpec("xmmPad", 224L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Xmmreg(
                        (PrimitiveArrayLayouts.uIntArray(8)).readNative(addr),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 8)).readNative(addr + 32L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 8)).readNative(addr + 160L),
                        (PrimitiveArrayLayouts.uByteArray(224)).readNative(addr + 288L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(8)).writeNative(addr, value.xmmEnv)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 8)).writeNative(addr + 32L, value.xmmAcc)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 8)).writeNative(addr + 160L, value.xmmReg)
                    (PrimitiveArrayLayouts.uByteArray(224)).writeNative(addr + 288L, value.xmmPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Xmmreg> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var mcOnstack: RegisterT,
    public var mcRdi: RegisterT,
    public var mcRsi: RegisterT,
    public var mcRdx: RegisterT,
    public var mcRcx: RegisterT,
    public var mcR8: RegisterT,
    public var mcR9: RegisterT,
    public var mcRax: RegisterT,
    public var mcRbx: RegisterT,
    public var mcRbp: RegisterT,
    public var mcR10: RegisterT,
    public var mcR11: RegisterT,
    public var mcR12: RegisterT,
    public var mcR13: RegisterT,
    public var mcR14: RegisterT,
    public var mcR15: RegisterT,
    public var mcTrapno: UInt,
    public var mcFs: UShort,
    public var mcGs: UShort,
    public var mcAddr: RegisterT,
    public var mcFlags: UInt,
    public var mcEs: UShort,
    public var mcDs: UShort,
    public var mcErr: RegisterT,
    public var mcRip: RegisterT,
    public var mcCs: RegisterT,
    public var mcRflags: RegisterT,
    public var mcRsp: RegisterT,
    public var mcSs: RegisterT,
    public var mcLen: CLong,
    public var mcFpformat: CLong,
    public var mcOwnedfp: CLong,
    public var mcFpstate: MutableList<CLong>,
    public var mcFsbase: RegisterT,
    public var mcGsbase: RegisterT,
    public var mcXfpustate: RegisterT,
    public var mcXfpustateLen: RegisterT,
    // freebsd < 15
    public var mcSpare: MutableList<CLong>,
    // freebsd >= 15
    public var mcTlsbase: RegisterT,
) {
    public open fun clone(): McontextT = McontextT(mcOnstack, mcRdi, mcRsi, mcRdx, mcRcx, mcR8, mcR9, mcRax, mcRbx, mcRbp, mcR10, mcR11, mcR12, mcR13, mcR14, mcR15, mcTrapno, mcFs, mcGs, mcAddr, mcFlags, mcEs, mcDs, mcErr, mcRip, mcCs, mcRflags, mcRsp, mcSs, mcLen, mcFpformat, mcOwnedfp, mcFpstate.toMutableList(), mcFsbase, mcGsbase, mcXfpustate, mcXfpustateLen, mcSpare.toMutableList(), mcTlsbase)

    override fun toString(): String = "mcontext_t { mc_onstack: $mcOnstack, mc_rdi: $mcRdi, mc_rsi: $mcRsi, mc_rdx: $mcRdx, mc_rcx: $mcRcx, mc_r8: $mcR8, mc_r9: $mcR9, mc_rax: $mcRax, mc_rbx: $mcRbx, mc_rbp: $mcRbp, mc_r10: $mcR10, mc_r11: $mcR11, mc_r12: $mcR12, mc_r13: $mcR13, mc_r14: $mcR14, mc_r15: $mcR15, mc_trapno: $mcTrapno, mc_fs: $mcFs, mc_gs: $mcGs, mc_addr: $mcAddr, mc_flags: $mcFlags, mc_es: $mcEs, mc_ds: $mcDs, mc_err: $mcErr, mc_rip: $mcRip, mc_cs: $mcCs, mc_rflags: $mcRflags, mc_rsp: $mcRsp, mc_ss: $mcSs, mc_len: $mcLen, mc_fpformat: $mcFpformat, mc_ownedfp: $mcOwnedfp, mc_fpstate: $mcFpstate, mc_fsbase: $mcFsbase, mc_gsbase: $mcGsbase, mc_xfpustate: $mcXfpustate, mc_xfpustate_len: $mcXfpustateLen, mc_spare: $mcSpare, mc_tlsbase: $mcTlsbase }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("mcOnstack", 8L, 8L),
                            FieldSpec("mcRdi", 8L, 8L),
                            FieldSpec("mcRsi", 8L, 8L),
                            FieldSpec("mcRdx", 8L, 8L),
                            FieldSpec("mcRcx", 8L, 8L),
                            FieldSpec("mcR8", 8L, 8L),
                            FieldSpec("mcR9", 8L, 8L),
                            FieldSpec("mcRax", 8L, 8L),
                            FieldSpec("mcRbx", 8L, 8L),
                            FieldSpec("mcRbp", 8L, 8L),
                            FieldSpec("mcR10", 8L, 8L),
                            FieldSpec("mcR11", 8L, 8L),
                            FieldSpec("mcR12", 8L, 8L),
                            FieldSpec("mcR13", 8L, 8L),
                            FieldSpec("mcR14", 8L, 8L),
                            FieldSpec("mcR15", 8L, 8L),
                            FieldSpec("mcTrapno", 4L, 4L),
                            FieldSpec("mcFs", 2L, 2L),
                            FieldSpec("mcGs", 2L, 2L),
                            FieldSpec("mcAddr", 8L, 8L),
                            FieldSpec("mcFlags", 4L, 4L),
                            FieldSpec("mcEs", 2L, 2L),
                            FieldSpec("mcDs", 2L, 2L),
                            FieldSpec("mcErr", 8L, 8L),
                            FieldSpec("mcRip", 8L, 8L),
                            FieldSpec("mcCs", 8L, 8L),
                            FieldSpec("mcRflags", 8L, 8L),
                            FieldSpec("mcRsp", 8L, 8L),
                            FieldSpec("mcSs", 8L, 8L),
                            FieldSpec("mcLen", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcFpformat", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcOwnedfp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcFpstate", ((64).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcFsbase", 8L, 8L),
                            FieldSpec("mcGsbase", 8L, 8L),
                            FieldSpec("mcXfpustate", 8L, 8L),
                            FieldSpec("mcXfpustateLen", 8L, 8L),
                            FieldSpec("mcSpare", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mcTlsbase", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U16).readNative(addr + 132L),
                        (PrimitiveLayouts.U16).readNative(addr + 134L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.U32).readNative(addr + 144L),
                        (PrimitiveLayouts.U16).readNative(addr + 148L),
                        (PrimitiveLayouts.U16).readNative(addr + 150L),
                        (PrimitiveLayouts.I64).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
                        (PrimitiveLayouts.I64).readNative(addr + 168L),
                        (PrimitiveLayouts.I64).readNative(addr + 176L),
                        (PrimitiveLayouts.I64).readNative(addr + 184L),
                        (PrimitiveLayouts.I64).readNative(addr + 192L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcLen")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpformat")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcOwnedfp")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpstate")).toMutableList(),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFsbase")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcGsbase")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcXfpustate")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcXfpustateLen")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcSpare")).toMutableList(),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcTlsbase")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mcOnstack)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mcRdi)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mcRsi)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mcRdx)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.mcRcx)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.mcR8)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.mcR9)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.mcRax)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.mcRbx)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.mcRbp)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.mcR10)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.mcR11)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.mcR12)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.mcR13)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.mcR14)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.mcR15)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.mcTrapno)
                    (PrimitiveLayouts.U16).writeNative(addr + 132L, value.mcFs)
                    (PrimitiveLayouts.U16).writeNative(addr + 134L, value.mcGs)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.mcAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 144L, value.mcFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 148L, value.mcEs)
                    (PrimitiveLayouts.U16).writeNative(addr + 150L, value.mcDs)
                    (PrimitiveLayouts.I64).writeNative(addr + 152L, value.mcErr)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.mcRip)
                    (PrimitiveLayouts.I64).writeNative(addr + 168L, value.mcCs)
                    (PrimitiveLayouts.I64).writeNative(addr + 176L, value.mcRflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 184L, value.mcRsp)
                    (PrimitiveLayouts.I64).writeNative(addr + 192L, value.mcSs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcLen"), value.mcLen)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpformat"), value.mcFpformat)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcOwnedfp"), value.mcOwnedfp)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFpstate"), value.mcFpstate)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcFsbase"), value.mcFsbase)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcGsbase"), value.mcGsbase)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcXfpustate"), value.mcXfpustate)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcXfpustateLen"), value.mcXfpustateLen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcSpare"), value.mcSpare)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcTlsbase"), value.mcTlsbase)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public class CAnonymousElf64AuxvUnion internal constructor(
    public var aVal: CLong?,
    aPtrCtorArg: MutPtr?,
    public var aFcn: CFnPtr?,
) {
    public var aPtr: MutPtr? = aPtrCtorArg
        internal set

    public constructor() : this(
        aVal = null,
        aPtrCtorArg = null,
        aFcn = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_elf64_auxv_union").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    // Note(msrv): suggested method was added in 1.85
    public fun eq(other: CAnonymousElf64AuxvUnion): Boolean = this.aVal == other.aVal || (((this.aPtr)?.rawAddress ?: 0L).toULong() == ((other.aPtr)?.rawAddress ?: 0L).toULong()) || this.aFcn == other.aFcn

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousElf64AuxvUnion -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            aVal: CLong? = null,
            aPtr: MutPtr? = null,
            aFcn: CFnPtr? = null,
        ): CAnonymousElf64AuxvUnion =
            CAnonymousElf64AuxvUnion(
                aVal = aVal,
                aPtrCtorArg = aPtr,
                aFcn = aFcn,
            )
    }
}

public open class Elf64Auxinfo(
    public var aType: CLong,
    public var aUn: CAnonymousElf64AuxvUnion,
) {
    public open fun clone(): Elf64Auxinfo = Elf64Auxinfo(aType, aUn)

    override fun toString(): String = "Elf64_Auxinfo { a_type: $aType, a_un: $aUn }"

    public companion object
}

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
