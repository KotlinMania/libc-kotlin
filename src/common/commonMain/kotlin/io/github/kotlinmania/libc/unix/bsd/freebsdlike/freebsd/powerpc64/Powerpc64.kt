// port-lint: source unix/bsd/freebsdlike/freebsd/powerpc64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.powerpc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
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

public typealias ClockT = UInt

public typealias WcharT = Int

public typealias TimeT = Long

public typealias SusecondsT = Long

public typealias RegisterT = Long

public open class McontextT(
    public var mcVers: CInt,
    public var mcFlags: CInt,
    public var mcOnstack: CInt,
    public var mcLen: CInt,
    public var mcAvec: ULongArray,
    public var mcAv: UIntArray,
    public var mcFrame: LongArray,
    public var mcFpreg: ULongArray,
    public var mcVsxfpreg: ULongArray,
) {
    public open fun clone(): McontextT = McontextT(mcVers, mcFlags, mcOnstack, mcLen, mcAvec.copyOf(), mcAv.copyOf(), mcFrame.copyOf(), mcFpreg.copyOf(), mcVsxfpreg.copyOf())

    override fun toString(): String = "mcontext_t { mc_vers: $mcVers, mc_flags: $mcFlags, mc_onstack: $mcOnstack, mc_len: $mcLen, mc_avec: ${mcAvec.asList()}, mc_av: ${mcAv.asList()}, mc_frame: ${mcFrame.asList()}, mc_fpreg: ${mcFpreg.asList()}, mc_vsxfpreg: ${mcVsxfpreg.asList()} }"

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
                            FieldSpec("mcFrame", 336L, 8L),
                            FieldSpec("mcFpreg", 264L, 8L),
                            FieldSpec("mcVsxfpreg", 256L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uLongArray(64)).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr + 528L),
                        (PrimitiveArrayLayouts.longArray(42)).readNative(addr + 536L),
                        (PrimitiveArrayLayouts.uLongArray(33)).readNative(addr + 872L),
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr + 1136L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.mcVers)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.mcFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.mcOnstack)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.mcLen)
                    (PrimitiveArrayLayouts.uLongArray(64)).writeNative(addr + 16L, value.mcAvec)
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr + 528L, value.mcAv)
                    (PrimitiveArrayLayouts.longArray(42)).writeNative(addr + 536L, value.mcFrame)
                    (PrimitiveArrayLayouts.uLongArray(33)).writeNative(addr + 872L, value.mcFpreg)
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr + 1136L, value.mcVsxfpreg)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public val BIOCSRTIMEOUT: CUlong = 0x8010426du.toCUlong()

public val BIOCGRTIMEOUT: CUlong = 0x4010426eu.toCUlong()

public val MAP_32BIT: CInt = 0x00080000.toCInt()

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

// 512 * 4
public val TIOCTIMESTAMP: CUlong = 0x40107459u.toCUlong()

public val ALIGNBYTES: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG) - 1u
