// port-lint: source new/apple/xnu/mach/arm/_structs.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.xnu.mach.arm.structs

import io.github.kotlinmania.libc.Uint128T
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

// Header: `arm / _structs.h`
//
// <https://github.com/apple-oss-distributions/xnu/blob/main/osfmk/mach/arm/_structs.h>

public open class DarwinArmExceptionState64(
    public var far: ULong,
    public var esr: UInt,
    public var exception: UInt,
) {
    public open fun clone(): DarwinArmExceptionState64 = DarwinArmExceptionState64(far, esr, exception)

    override fun toString(): String = "__darwin_arm_exception_state64 { __far: $far, __esr: $esr, __exception: $exception }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinArmExceptionState64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinArmExceptionState64",
                    fields =
                        listOf(
                            FieldSpec("far", 8L, 8L),
                            FieldSpec("esr", 4L, 4L),
                            FieldSpec("exception", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinArmExceptionState64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.far)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.esr)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.exception)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinArmExceptionState64> = TYPE_LAYOUT
    }
}

public open class DarwinArmThreadState64(
    public var x: ULongArray,
    public var fp: ULong,
    public var lr: ULong,
    public var sp: ULong,
    public var pc: ULong,
    public var cpsr: UInt,
    public var pad: UInt,
) {
    public open fun clone(): DarwinArmThreadState64 = DarwinArmThreadState64(x.copyOf(), fp, lr, sp, pc, cpsr, pad)

    override fun toString(): String = "__darwin_arm_thread_state64 { __x: ${x.asList()}, __fp: $fp, __lr: $lr, __sp: $sp, __pc: $pc, __cpsr: $cpsr, __pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinArmThreadState64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinArmThreadState64",
                    fields =
                        listOf(
                            FieldSpec("x", 232L, 8L),
                            FieldSpec("fp", 8L, 8L),
                            FieldSpec("lr", 8L, 8L),
                            FieldSpec("sp", 8L, 8L),
                            FieldSpec("pc", 8L, 8L),
                            FieldSpec("cpsr", 4L, 4L),
                            FieldSpec("pad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinArmThreadState64(
                        (PrimitiveArrayLayouts.uLongArray(29)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 232L),
                        (PrimitiveLayouts.U64).readNative(addr + 240L),
                        (PrimitiveLayouts.U64).readNative(addr + 248L),
                        (PrimitiveLayouts.U64).readNative(addr + 256L),
                        (PrimitiveLayouts.U32).readNative(addr + 264L),
                        (PrimitiveLayouts.U32).readNative(addr + 268L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(29)).writeNative(addr, value.x)
                    (PrimitiveLayouts.U64).writeNative(addr + 232L, value.fp)
                    (PrimitiveLayouts.U64).writeNative(addr + 240L, value.lr)
                    (PrimitiveLayouts.U64).writeNative(addr + 248L, value.sp)
                    (PrimitiveLayouts.U64).writeNative(addr + 256L, value.pc)
                    (PrimitiveLayouts.U32).writeNative(addr + 264L, value.cpsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 268L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinArmThreadState64> = TYPE_LAYOUT
    }
}

public open class DarwinArmNeonState64(
    public var v: List<Uint128T>,
    public var fpsr: UInt,
    public var fpcr: UInt,
) {
    public open fun clone(): DarwinArmNeonState64 = DarwinArmNeonState64(v, fpsr, fpcr)

    override fun toString(): String = "__darwin_arm_neon_state64 { __v: $v, __fpsr: $fpsr, __fpcr: $fpcr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinArmNeonState64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinArmNeonState64",
                    fields =
                        listOf(
                            FieldSpec("v", 512L, 16L),
                            FieldSpec("fpsr", 4L, 4L),
                            FieldSpec("fpcr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinArmNeonState64(
                        (fixedListTypeLayout(PrimitiveLayouts.U128, 32)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 512L),
                        (PrimitiveLayouts.U32).readNative(addr + 516L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.U128, 32)).writeNative(addr, value.v)
                    (PrimitiveLayouts.U32).writeNative(addr + 512L, value.fpsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 516L, value.fpcr)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinArmNeonState64> = TYPE_LAYOUT
    }
}
