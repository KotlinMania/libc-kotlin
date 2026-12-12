// port-lint: source unix/bsd/freebsdlike/freebsd/arm.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.arm

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias ClockT = UInt

public typealias WcharT = UInt

public typealias TimeT = Long

public typealias SusecondsT = Int

public typealias RegisterT = Int

public typealias GregT = CUint

public typealias GregsetT = UIntArray

public open class McontextT internal constructor(
    public var gregs: GregsetT,
    public var mcVfpSize: Int,
    mcVfpPtrCtorArg: MutPtr,
    public var mcSpare: UIntArray,
) {
    public var mcVfpPtr: MutPtr = mcVfpPtrCtorArg
        internal set

    public open fun clone(): McontextT = McontextT(gregs, mcVfpSize, mcVfpPtr, mcSpare)

    override fun toString(): String = "McontextT(gregs=$gregs, mcVfpSize=$mcVfpSize, mcVfpPtr=$mcVfpPtr, mcSpare=$mcSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", 68L, 4L),
                            FieldSpec("mcVfpSize", 4L, 4L),
                            FieldSpec("mcVfpPtr", 8L, 8L),
                            FieldSpec("mcSpare", 132L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveArrayLayouts.uIntArray(17)).readNative(addr),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 68L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveArrayLayouts.uIntArray(33)).readNative(addr + 80L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(17)).writeNative(addr, value.gregs)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 68L, value.mcVfpSize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 72L, value.mcVfpPtr)
                    (PrimitiveArrayLayouts.uIntArray(33)).writeNative(addr + 80L, value.mcSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT

        public operator fun invoke(
            gregs: GregsetT,
            mcVfpSize: Int,
            mcVfpPtr: MutPtr,
            mcSpare: UIntArray,
        ): McontextT =
            McontextT(
                gregs = gregs,
                mcVfpSize = mcVfpSize,
                mcVfpPtrCtorArg = mcVfpPtr,
                mcSpare = mcSpare,
            )
    }
}

public val BIOCSRTIMEOUT: CUlong = 0x8010426duL

public val BIOCGRTIMEOUT: CUlong = 0x4010426euL

public val MAP_32BIT: CInt = 0x00080000

public val MINSIGSTKSZ: SizeT = 4096uL

// 1024 * 4
public val TIOCTIMESTAMP: CUlong = 0x40107459uL

public val ALIGNBYTES: Int = sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.I32) - 1
