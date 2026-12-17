// port-lint: source unix/bsd/freebsdlike/freebsd/aarch64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.U128
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.toUsize

public typealias ClockT = Int

public typealias WcharT = UInt

public typealias TimeT = Long

public typealias SusecondsT = Long

public typealias RegisterT = Long

public open class Gpregs(
    public var gpX: LongArray,
    public var gpLr: RegisterT,
    public var gpSp: RegisterT,
    public var gpElr: RegisterT,
    public var gpSpsr: UInt,
    public var gpPad: CInt,
) {
    public open fun clone(): Gpregs = Gpregs(gpX.copyOf(), gpLr, gpSp, gpElr, gpSpsr, gpPad)

    override fun toString(): String = "gpregs { gp_x: ${gpX.asList()}, gp_lr: $gpLr, gp_sp: $gpSp, gp_elr: $gpElr, gp_spsr: $gpSpsr, gp_pad: $gpPad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Gpregs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Gpregs",
                    fields =
                        listOf(
                            FieldSpec("gpX", 240L, 8L),
                            FieldSpec("gpLr", 8L, 8L),
                            FieldSpec("gpSp", 8L, 8L),
                            FieldSpec("gpElr", 8L, 8L),
                            FieldSpec("gpSpsr", 4L, 4L),
                            FieldSpec("gpPad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Gpregs(
                        (PrimitiveArrayLayouts.longArray(30)).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 240L),
                        (PrimitiveLayouts.I64).readNative(addr + 248L),
                        (PrimitiveLayouts.I64).readNative(addr + 256L),
                        (PrimitiveLayouts.U32).readNative(addr + 264L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 268L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(30)).writeNative(addr, value.gpX)
                    (PrimitiveLayouts.I64).writeNative(addr + 240L, value.gpLr)
                    (PrimitiveLayouts.I64).writeNative(addr + 248L, value.gpSp)
                    (PrimitiveLayouts.I64).writeNative(addr + 256L, value.gpElr)
                    (PrimitiveLayouts.U32).writeNative(addr + 264L, value.gpSpsr)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 268L, value.gpPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Gpregs> = TYPE_LAYOUT
    }
}

public open class Fpregs(
    public var fpQ: U128,
    public var fpSr: UInt,
    public var fpCr: UInt,
    public var fpFlags: CInt,
    public var fpPad: CInt,
) {
    public open fun clone(): Fpregs = Fpregs(fpQ, fpSr, fpCr, fpFlags, fpPad)

    override fun toString(): String = "fpregs { fp_q: $fpQ, fp_sr: $fpSr, fp_cr: $fpCr, fp_flags: $fpFlags, fp_pad: $fpPad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fpregs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fpregs",
                    fields =
                        listOf(
                            FieldSpec("fpQ", 16L, 16L),
                            FieldSpec("fpSr", 4L, 4L),
                            FieldSpec("fpCr", 4L, 4L),
                            FieldSpec("fpFlags", 4L, 4L),
                            FieldSpec("fpPad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fpregs(
                        (PrimitiveLayouts.U128).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U128).writeNative(addr, value.fpQ)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.fpSr)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.fpCr)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.fpFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.fpPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fpregs> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var mcGpregs: Gpregs,
    public var mcFpregs: Fpregs,
    public var mcFlags: CInt,
    public var mcPad: CInt,
    public var mcSpare: ULongArray,
) {
    public open fun clone(): McontextT = McontextT(mcGpregs, mcFpregs, mcFlags, mcPad, mcSpare.copyOf())

    override fun toString(): String = "mcontext_t { mc_gpregs: $mcGpregs, mc_fpregs: $mcFpregs, mc_flags: $mcFlags, mc_pad: $mcPad, mc_spare: ${mcSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("mcGpregs", 272L, 8L),
                            FieldSpec("mcFpregs", 32L, 16L),
                            FieldSpec("mcFlags", 4L, 4L),
                            FieldSpec("mcPad", 4L, 4L),
                            FieldSpec("mcSpare", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (Gpregs.typeLayout()).readNative(addr),
                        (Fpregs.typeLayout()).readNative(addr + 272L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 304L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 308L),
                        (PrimitiveArrayLayouts.uLongArray(8)).readNative(addr + 312L),
                    )
                },
                { addr, value ->
                    (Gpregs.typeLayout()).writeNative(addr, value.mcGpregs)
                    (Fpregs.typeLayout()).writeNative(addr + 272L, value.mcFpregs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 304L, value.mcFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 308L, value.mcPad)
                    (PrimitiveArrayLayouts.uLongArray(8)).writeNative(addr + 312L, value.mcSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public val BIOCSRTIMEOUT: CUlong = 0x8010426du.toCUlong()

public val BIOCGRTIMEOUT: CUlong = 0x4010426eu.toCUlong()

public val MAP_32BIT: CInt = 0x00080000.toCInt()

public val MINSIGSTKSZ: SizeT = 4096u.toUsize()

// 1024 * 4
public val TIOCTIMESTAMP: CUlong = 0x40107459u.toCUlong()

public val ALIGNBYTES: Usize = sizeOf<CLonglong>(typeLayoutT = PrimitiveLayouts.C_LONGLONG) - 1u
