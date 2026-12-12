// port-lint: source unix/bsd/freebsdlike/freebsd/powerpc.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.powerpc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public typealias ClockT = UInt

public typealias WcharT = Int

public typealias TimeT = Long

public typealias SusecondsT = Int

public typealias RegisterT = Int

public open class McontextT(
    public var mcVers: CInt,
    public var mcFlags: CInt,
    public var mcOnstack: CInt,
    public var mcLen: CInt,
    public var mcAvec: ULongArray,
    public var mcAv: UIntArray,
    public var mcFrame: IntArray,
    public var mcFpreg: ULongArray,
    public var mcVsxfpreg: ULongArray,
) {
    public open fun clone(): McontextT = McontextT(mcVers, mcFlags, mcOnstack, mcLen, mcAvec, mcAv, mcFrame, mcFpreg, mcVsxfpreg)

    override fun toString(): String = "McontextT(mcVers=$mcVers, mcFlags=$mcFlags, mcOnstack=$mcOnstack, mcLen=$mcLen, mcAvec=$mcAvec, mcAv=$mcAv, mcFrame=$mcFrame, mcFpreg=$mcFpreg, mcVsxfpreg=$mcVsxfpreg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("mcVers", 4L, 4L),
                            FieldSpec("mcFlags", 4L, 4L),
                            FieldSpec("mcOnstack", 4L, 4L),
                            FieldSpec("mcLen", 4L, 4L),
                            FieldSpec("mcAvec", 512L, 8L),
                            FieldSpec("mcAv", 8L, 4L),
                            FieldSpec("mcFrame", 168L, 4L),
                            FieldSpec("mcFpreg", 264L, 8L),
                            FieldSpec("mcVsxfpreg", 256L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uLongArray(64)).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 528L),
                        (PrimitiveArrayLayouts.intArray(42)).readNative(addr + 536L),
                        (PrimitiveArrayLayouts.uLongArray(33)).readNative(addr + 704L),
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr + 968L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.mcVers)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.mcFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.mcOnstack)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.mcLen)
                    (PrimitiveArrayLayouts.uLongArray(64)).writeNative(addr + 16L, value.mcAvec)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 528L, value.mcAv)
                    (PrimitiveArrayLayouts.intArray(42)).writeNative(addr + 536L, value.mcFrame)
                    (PrimitiveArrayLayouts.uLongArray(33)).writeNative(addr + 704L, value.mcFpreg)
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr + 968L, value.mcVsxfpreg)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public val BIOCSRTIMEOUT: CUlong = 0x8010426duL

public val BIOCGRTIMEOUT: CUlong = 0x4010426euL

public val MAP_32BIT: CInt = 0x00080000

public val MINSIGSTKSZ: SizeT = 2048uL

// 512 * 4
public val TIOCTIMESTAMP: CUlong = 0x40107459uL

public val ALIGNBYTES: Int = sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.I32) - 1
