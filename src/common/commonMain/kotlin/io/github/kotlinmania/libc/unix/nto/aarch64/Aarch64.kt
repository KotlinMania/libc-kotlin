// port-lint: source unix/nto/aarch64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias WcharT = UInt

public typealias TimeT = Long

public open class Aarch64QregT(
    public var qlo: ULong,
    public var qhi: ULong,
) {
    public open fun clone(): Aarch64QregT = Aarch64QregT(qlo, qhi)

    override fun toString(): String = "aarch64_qreg_t { qlo: $qlo, qhi: $qhi }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aarch64QregT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aarch64QregT",
                    fields =
                        listOf(
                            FieldSpec("qlo", 8L, 8L),
                            FieldSpec("qhi", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aarch64QregT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.qlo)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.qhi)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aarch64QregT> = TYPE_LAYOUT
    }
}

public open class Aarch64FpuRegisters(
    public var reg: List<Aarch64QregT>,
    public var fpsr: UInt,
    public var fpcr: UInt,
) {
    public open fun clone(): Aarch64FpuRegisters = Aarch64FpuRegisters(reg, fpsr, fpcr)

    override fun toString(): String = "aarch64_fpu_registers { reg: $reg, fpsr: $fpsr, fpcr: $fpcr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aarch64FpuRegisters> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aarch64FpuRegisters",
                    fields =
                        listOf(
                            FieldSpec("reg", 512L, 8L),
                            FieldSpec("fpsr", 4L, 4L),
                            FieldSpec("fpcr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aarch64FpuRegisters(
                        (fixedListTypeLayout(Aarch64QregT.typeLayout(), 32)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 512L),
                        (PrimitiveLayouts.U32).readNative(addr + 516L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(Aarch64QregT.typeLayout(), 32)).writeNative(addr, value.reg)
                    (PrimitiveLayouts.U32).writeNative(addr + 512L, value.fpsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 516L, value.fpcr)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aarch64FpuRegisters> = TYPE_LAYOUT
    }
}

public open class Aarch64CpuRegisters(
    public var gpr: ULongArray,
    public var elr: ULong,
    public var pstate: ULong,
) {
    public open fun clone(): Aarch64CpuRegisters = Aarch64CpuRegisters(gpr.copyOf(), elr, pstate)

    override fun toString(): String = "aarch64_cpu_registers { gpr: ${gpr.asList()}, elr: $elr, pstate: $pstate }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aarch64CpuRegisters> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aarch64CpuRegisters",
                    fields =
                        listOf(
                            FieldSpec("gpr", 256L, 8L),
                            FieldSpec("elr", 8L, 8L),
                            FieldSpec("pstate", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aarch64CpuRegisters(
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 256L),
                        (PrimitiveLayouts.U64).readNative(addr + 264L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.gpr)
                    (PrimitiveLayouts.U64).writeNative(addr + 256L, value.elr)
                    (PrimitiveLayouts.U64).writeNative(addr + 264L, value.pstate)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aarch64CpuRegisters> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var cpu: Aarch64CpuRegisters,
    public var fpu: Aarch64FpuRegisters,
) {
    public open fun clone(): McontextT = McontextT(cpu, fpu)

    override fun toString(): String = "mcontext_t { cpu: $cpu, fpu: $fpu }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("cpu", 272L, 8L),
                            FieldSpec("fpu", 520L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    McontextT(
                        (Aarch64CpuRegisters.typeLayout()).readNative(addr),
                        (Aarch64FpuRegisters.typeLayout()).readNative(addr + 272L),
                    )
                },
                { addr, value ->
                    (Aarch64CpuRegisters.typeLayout()).writeNative(addr, value.cpu)
                    (Aarch64FpuRegisters.typeLayout()).writeNative(addr + 272L, value.fpu)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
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
