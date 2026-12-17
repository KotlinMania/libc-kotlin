// port-lint: source unix/nto/x86_64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias WcharT = UInt

public typealias TimeT = Long

public open class X8664CpuRegisters(
    public var rdi: ULong,
    public var rsi: ULong,
    public var rdx: ULong,
    public var r10: ULong,
    public var r8: ULong,
    public var r9: ULong,
    public var rax: ULong,
    public var rbx: ULong,
    public var rbp: ULong,
    public var rcx: ULong,
    public var r11: ULong,
    public var r12: ULong,
    public var r13: ULong,
    public var r14: ULong,
    public var r15: ULong,
    public var rip: ULong,
    public var cs: UInt,
    public var rsvd1: UInt,
    public var rflags: ULong,
    public var rsp: ULong,
    public var ss: UInt,
    public var rsvd2: UInt,
) {
    public open fun clone(): X8664CpuRegisters = X8664CpuRegisters(rdi, rsi, rdx, r10, r8, r9, rax, rbx, rbp, rcx, r11, r12, r13, r14, r15, rip, cs, rsvd1, rflags, rsp, ss, rsvd2)

    override fun toString(): String = "x86_64_cpu_registers { rdi: $rdi, rsi: $rsi, rdx: $rdx, r10: $r10, r8: $r8, r9: $r9, rax: $rax, rbx: $rbx, rbp: $rbp, rcx: $rcx, r11: $r11, r12: $r12, r13: $r13, r14: $r14, r15: $r15, rip: $rip, cs: $cs, rsvd1: $rsvd1, rflags: $rflags, rsp: $rsp, ss: $ss, rsvd2: $rsvd2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<X8664CpuRegisters> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "X8664CpuRegisters",
                    fields =
                        listOf(
                            FieldSpec("rdi", 8L, 8L),
                            FieldSpec("rsi", 8L, 8L),
                            FieldSpec("rdx", 8L, 8L),
                            FieldSpec("r10", 8L, 8L),
                            FieldSpec("r8", 8L, 8L),
                            FieldSpec("r9", 8L, 8L),
                            FieldSpec("rax", 8L, 8L),
                            FieldSpec("rbx", 8L, 8L),
                            FieldSpec("rbp", 8L, 8L),
                            FieldSpec("rcx", 8L, 8L),
                            FieldSpec("r11", 8L, 8L),
                            FieldSpec("r12", 8L, 8L),
                            FieldSpec("r13", 8L, 8L),
                            FieldSpec("r14", 8L, 8L),
                            FieldSpec("r15", 8L, 8L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("cs", 4L, 4L),
                            FieldSpec("rsvd1", 4L, 4L),
                            FieldSpec("rflags", 8L, 8L),
                            FieldSpec("rsp", 8L, 8L),
                            FieldSpec("ss", 4L, 4L),
                            FieldSpec("rsvd2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    X8664CpuRegisters(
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
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 132L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U32).readNative(addr + 152L),
                        (PrimitiveLayouts.U32).readNative(addr + 156L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rdi)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rsi)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.rdx)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.r10)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.r8)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.r9)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.rax)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.rbx)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.rbp)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.rcx)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.r11)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.r12)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.r13)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.r14)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.r15)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.rip)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.cs)
                    (PrimitiveLayouts.U32).writeNative(addr + 132L, value.rsvd1)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.rflags)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.rsp)
                    (PrimitiveLayouts.U32).writeNative(addr + 152L, value.ss)
                    (PrimitiveLayouts.U32).writeNative(addr + 156L, value.rsvd2)
                },
            )

        public fun typeLayout(): StructTypeLayout<X8664CpuRegisters> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var cpu: X8664CpuRegisters,
    public var fpu: X8664FpuRegisters,
) {
    public open fun clone(): McontextT = McontextT(cpu, fpu)

    override fun toString(): String = "mcontext_t { cpu: $cpu, fpu: $fpu }"

    public companion object
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssSize: SizeT,
    public var ssFlags: CInt,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssSize, ssFlags)

    override fun toString(): String = "stack_t { ss_sp: $ssSp, ss_size: $ssSize, ss_flags: $ssFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize"), value.ssSize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags"), value.ssFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssSize: SizeT,
            ssFlags: CInt,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssSize = ssSize,
                ssFlags = ssFlags,
            )
    }
}

public open class FsaveArea64(
    public var fpuControlWord: UInt,
    public var fpuStatusWord: UInt,
    public var fpuTagWord: UInt,
    public var fpuIp: UInt,
    public var fpuCs: UInt,
    public var fpuOp: UInt,
    public var fpuDs: UInt,
    public var stRegs: UByteArray,
) {
    public open fun clone(): FsaveArea64 = FsaveArea64(fpuControlWord, fpuStatusWord, fpuTagWord, fpuIp, fpuCs, fpuOp, fpuDs, stRegs.copyOf())

    override fun toString(): String = "fsave_area_64 { fpu_control_word: $fpuControlWord, fpu_status_word: $fpuStatusWord, fpu_tag_word: $fpuTagWord, fpu_ip: $fpuIp, fpu_cs: $fpuCs, fpu_op: $fpuOp, fpu_ds: $fpuDs, st_regs: ${stRegs.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FsaveArea64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FsaveArea64",
                    fields =
                        listOf(
                            FieldSpec("fpuControlWord", 4L, 4L),
                            FieldSpec("fpuStatusWord", 4L, 4L),
                            FieldSpec("fpuTagWord", 4L, 4L),
                            FieldSpec("fpuIp", 4L, 4L),
                            FieldSpec("fpuCs", 4L, 4L),
                            FieldSpec("fpuOp", 4L, 4L),
                            FieldSpec("fpuDs", 4L, 4L),
                            FieldSpec("stRegs", 80L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FsaveArea64(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.fpuControlWord)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.fpuStatusWord)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.fpuTagWord)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.fpuIp)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.fpuCs)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.fpuOp)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.fpuDs)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 28L, value.stRegs)
                },
            )

        public fun typeLayout(): StructTypeLayout<FsaveArea64> = TYPE_LAYOUT
    }
}

public open class FxsaveArea64(
    public var fpuControlWord: UShort,
    public var fpuStatusWord: UShort,
    public var fpuTagWord: UShort,
    public var fpuOperand: UShort,
    public var fpuRip: ULong,
    public var fpuRdp: ULong,
    public var mxcsr: UInt,
    public var mxcsrMask: UInt,
    public var stRegs: UByteArray,
    public var xmmRegs: UByteArray,
    public var reserved2: UByteArray,
) {
    public open fun clone(): FxsaveArea64 = FxsaveArea64(fpuControlWord, fpuStatusWord, fpuTagWord, fpuOperand, fpuRip, fpuRdp, mxcsr, mxcsrMask, stRegs.copyOf(), xmmRegs.copyOf(), reserved2.copyOf())

    override fun toString(): String = "fxsave_area_64 { fpu_control_word: $fpuControlWord, fpu_status_word: $fpuStatusWord, fpu_tag_word: $fpuTagWord, fpu_operand: $fpuOperand, fpu_rip: $fpuRip, fpu_rdp: $fpuRdp, mxcsr: $mxcsr, mxcsr_mask: $mxcsrMask, st_regs: ${stRegs.asList()}, xmm_regs: ${xmmRegs.asList()}, reserved2: ${reserved2.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FxsaveArea64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FxsaveArea64",
                    fields =
                        listOf(
                            FieldSpec("fpuControlWord", 2L, 2L),
                            FieldSpec("fpuStatusWord", 2L, 2L),
                            FieldSpec("fpuTagWord", 2L, 2L),
                            FieldSpec("fpuOperand", 2L, 2L),
                            FieldSpec("fpuRip", 8L, 8L),
                            FieldSpec("fpuRdp", 8L, 8L),
                            FieldSpec("mxcsr", 4L, 4L),
                            FieldSpec("mxcsrMask", 4L, 4L),
                            FieldSpec("stRegs", 128L, 1L),
                            FieldSpec("xmmRegs", 128L, 1L),
                            FieldSpec("reserved2", 224L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FxsaveArea64(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr + 160L),
                        (PrimitiveArrayLayouts.uByteArray(224)).readNative(addr + 288L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.fpuControlWord)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.fpuStatusWord)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.fpuTagWord)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.fpuOperand)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fpuRip)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fpuRdp)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mxcsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.mxcsrMask)
                    (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr + 32L, value.stRegs)
                    (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr + 160L, value.xmmRegs)
                    (PrimitiveArrayLayouts.uByteArray(224)).writeNative(addr + 288L, value.reserved2)
                },
            )

        public fun typeLayout(): StructTypeLayout<FxsaveArea64> = TYPE_LAYOUT
    }
}

public open class FpuExtentionSavearea64(
    public var other: UByteArray,
    public var xstateBv: ULong,
    public var xstateUndef: ULongArray,
    public var xstateInfo: UByteArray,
) {
    public open fun clone(): FpuExtentionSavearea64 = FpuExtentionSavearea64(other.copyOf(), xstateBv, xstateUndef.copyOf(), xstateInfo.copyOf())

    override fun toString(): String = "fpu_extention_savearea_64 { other: ${other.asList()}, xstate_bv: $xstateBv, xstate_undef: ${xstateUndef.asList()}, xstate_info: ${xstateInfo.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FpuExtentionSavearea64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FpuExtentionSavearea64",
                    fields =
                        listOf(
                            FieldSpec("other", 512L, 1L),
                            FieldSpec("xstateBv", 8L, 8L),
                            FieldSpec("xstateUndef", 56L, 8L),
                            FieldSpec("xstateInfo", 224L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FpuExtentionSavearea64(
                        (PrimitiveArrayLayouts.uByteArray(512)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 512L),
                        (PrimitiveArrayLayouts.uLongArray(7)).readNative(addr + 520L),
                        (PrimitiveArrayLayouts.uByteArray(224)).readNative(addr + 576L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(512)).writeNative(addr, value.other)
                    (PrimitiveLayouts.U64).writeNative(addr + 512L, value.xstateBv)
                    (PrimitiveArrayLayouts.uLongArray(7)).writeNative(addr + 520L, value.xstateUndef)
                    (PrimitiveArrayLayouts.uByteArray(224)).writeNative(addr + 576L, value.xstateInfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<FpuExtentionSavearea64> = TYPE_LAYOUT
    }
}

public open class X8664FpuRegisters(
    public var fsaveArea: FsaveArea64? = null,
    public var fxsaveArea: FxsaveArea64? = null,
    public var xsaveArea: FpuExtentionSavearea64? = null,
    public var data: UByteArray? = null,
) {
    public open fun eq(other: X8664FpuRegisters): Boolean = this.fsaveArea == other.fsaveArea || this.fxsaveArea == other.fxsaveArea || this.xsaveArea == other.xsaveArea

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.fsaveArea!!).hashCode()
            state = 31 * state + (this.fxsaveArea!!).hashCode()
            state = 31 * state + (this.xsaveArea!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is X8664FpuRegisters -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<X8664FpuRegisters> =
            object : TypeLayout<X8664FpuRegisters> {
                override val alignBytes: Long = listOf((FsaveArea64.typeLayout()).alignBytes, (FxsaveArea64.typeLayout()).alignBytes, (FpuExtentionSavearea64.typeLayout()).alignBytes, (PrimitiveArrayLayouts.uByteArray(1024)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((FsaveArea64.typeLayout()).sizeBytes, (FxsaveArea64.typeLayout()).sizeBytes, (FpuExtentionSavearea64.typeLayout()).sizeBytes, (PrimitiveArrayLayouts.uByteArray(1024)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): X8664FpuRegisters =
                    X8664FpuRegisters(fsaveArea = (FsaveArea64.typeLayout()).readNative(addr), fxsaveArea = (FxsaveArea64.typeLayout()).readNative(addr), xsaveArea = (FpuExtentionSavearea64.typeLayout()).readNative(addr), data = (PrimitiveArrayLayouts.uByteArray(1024)).readNative(addr))
                override fun writeNative(addr: Long, value: X8664FpuRegisters) {
                    value.fsaveArea?.let { (FsaveArea64.typeLayout()).writeNative(addr, it) }
                    value.fxsaveArea?.let { (FxsaveArea64.typeLayout()).writeNative(addr, it) }
                    value.xsaveArea?.let { (FpuExtentionSavearea64.typeLayout()).writeNative(addr, it) }
                    value.data?.let { (PrimitiveArrayLayouts.uByteArray(1024)).writeNative(addr, it) }
                }
            }
    }
}
