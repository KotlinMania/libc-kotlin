// port-lint: source unix/bsd/freebsdlike/freebsd/riscv64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.riscv64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public typealias ClockT = Int

public typealias WcharT = CInt

public typealias TimeT = Long

public typealias SusecondsT = CLong

public typealias RegisterT = Long

public open class Gpregs(
    public var gpRa: RegisterT,
    public var gpSp: RegisterT,
    public var gpGp: RegisterT,
    public var gpTp: RegisterT,
    public var gpT: LongArray,
    public var gpS: LongArray,
    public var gpA: LongArray,
    public var gpSepc: RegisterT,
    public var gpSstatus: RegisterT,
) {
    public open fun clone(): Gpregs = Gpregs(gpRa, gpSp, gpGp, gpTp, gpT, gpS, gpA, gpSepc, gpSstatus)

    override fun toString(): String = "Gpregs(gpRa=$gpRa, gpSp=$gpSp, gpGp=$gpGp, gpTp=$gpTp, gpT=$gpT, gpS=$gpS, gpA=$gpA, gpSepc=$gpSepc, gpSstatus=$gpSstatus)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Gpregs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Gpregs",
                    fields =
                        listOf(
                            FieldSpec("gpRa", 8L, 8L),
                            FieldSpec("gpSp", 8L, 8L),
                            FieldSpec("gpGp", 8L, 8L),
                            FieldSpec("gpTp", 8L, 8L),
                            FieldSpec("gpT", 56L, 8L),
                            FieldSpec("gpS", 96L, 8L),
                            FieldSpec("gpA", 64L, 8L),
                            FieldSpec("gpSepc", 8L, 8L),
                            FieldSpec("gpSstatus", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Gpregs(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.longArray(7)).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.longArray(12)).readNative(addr + 88L),
                        (PrimitiveArrayLayouts.longArray(8)).readNative(addr + 184L),
                        (PrimitiveLayouts.I64).readNative(addr + 248L),
                        (PrimitiveLayouts.I64).readNative(addr + 256L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.gpRa)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.gpSp)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.gpGp)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.gpTp)
                    (PrimitiveArrayLayouts.longArray(7)).writeNative(addr + 32L, value.gpT)
                    (PrimitiveArrayLayouts.longArray(12)).writeNative(addr + 88L, value.gpS)
                    (PrimitiveArrayLayouts.longArray(8)).writeNative(addr + 184L, value.gpA)
                    (PrimitiveLayouts.I64).writeNative(addr + 248L, value.gpSepc)
                    (PrimitiveLayouts.I64).writeNative(addr + 256L, value.gpSstatus)
                },
            )

        public fun typeLayout(): StructTypeLayout<Gpregs> = TYPE_LAYOUT
    }
}

public open class Fpregs(
    public var fpX: List<ULongArray>,
    public var fpFcsr: ULong,
    public var fpFlags: CInt,
    public var pad: CInt,
) {
    public open fun clone(): Fpregs = Fpregs(fpX, fpFcsr, fpFlags, pad)

    override fun toString(): String = "Fpregs(fpX=$fpX, fpFcsr=$fpFcsr, fpFlags=$fpFlags, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fpregs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fpregs",
                    fields =
                        listOf(
                            FieldSpec("fpX", 512L, 8L),
                            FieldSpec("fpFcsr", 8L, 8L),
                            FieldSpec("fpFlags", 4L, 4L),
                            FieldSpec("pad", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Fpregs(
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uLongArray(2), 32)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 512L),
                        (PrimitiveLayouts.I32).readNative(addr + 520L),
                        (PrimitiveLayouts.I32).readNative(addr + 524L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uLongArray(2), 32)).writeNative(addr, value.fpX)
                    (PrimitiveLayouts.U64).writeNative(addr + 512L, value.fpFcsr)
                    (PrimitiveLayouts.I32).writeNative(addr + 520L, value.fpFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 524L, value.pad)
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
    public open fun clone(): McontextT = McontextT(mcGpregs, mcFpregs, mcFlags, mcPad, mcSpare)

    override fun toString(): String = "McontextT(mcGpregs=$mcGpregs, mcFpregs=$mcFpregs, mcFlags=$mcFlags, mcPad=$mcPad, mcSpare=$mcSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("mcGpregs", 264L, 8L),
                            FieldSpec("mcFpregs", 528L, 8L),
                            FieldSpec("mcFlags", 4L, 4L),
                            FieldSpec("mcPad", 4L, 4L),
                            FieldSpec("mcSpare", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (Gpregs.typeLayout()).readNative(addr),
                        (Fpregs.typeLayout()).readNative(addr + 264L),
                        (PrimitiveLayouts.I32).readNative(addr + 792L),
                        (PrimitiveLayouts.I32).readNative(addr + 796L),
                        (PrimitiveArrayLayouts.uLongArray(8)).readNative(addr + 800L),
                    )
                },
                { addr, value ->
                    (Gpregs.typeLayout()).writeNative(addr, value.mcGpregs)
                    (Fpregs.typeLayout()).writeNative(addr + 264L, value.mcFpregs)
                    (PrimitiveLayouts.I32).writeNative(addr + 792L, value.mcFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 796L, value.mcPad)
                    (PrimitiveArrayLayouts.uLongArray(8)).writeNative(addr + 800L, value.mcSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public val BIOCSRTIMEOUT: CUlong = 0x8010426duL

public val BIOCGRTIMEOUT: CUlong = 0x4010426euL

public val MAP_32BIT: CInt = 0x00080000

public val MINSIGSTKSZ: SizeT = 4096uL

// 1024 * 4
public val TIOCTIMESTAMP: CUlong = 0x40107459uL

public val ALIGNBYTES: Int = sizeOf<CLonglong>(typeLayoutT = PrimitiveLayouts.I64) - 1
