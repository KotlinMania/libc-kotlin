// port-lint: source unix/bsd/freebsdlike/freebsd/arm.rs
package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.arm

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public typealias ClockT = UInt

public typealias WcharT = UInt

public typealias TimeT = Long

public typealias SusecondsT = Int

public typealias RegisterT = Int

public typealias GregT = CUint

public typealias GregsetT = MutableList<GregT>

public open class McontextT internal constructor(
    public var gregs: GregsetT,
    public var mcVfpSize: Usize,
    mcVfpPtrCtorArg: MutPtr,
    public var mcSpare: MutableList<CUint>,
) {
    public var mcVfpPtr: MutPtr = mcVfpPtrCtorArg
        internal set

    public open fun clone(): McontextT = McontextT(gregs.toMutableList(), mcVfpSize, mcVfpPtr, mcSpare.toMutableList())

    override fun toString(): String = "mcontext_t { __gregs: $gregs, mc_vfp_size: $mcVfpSize, mc_vfp_ptr: $mcVfpPtr, mc_spare: $mcSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", 68L, 4L),
                            FieldSpec("mcVfpSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("mcVfpPtr", 8L, 8L),
                            FieldSpec("mcSpare", 132L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 17)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcVfpSize")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcVfpPtr")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 33)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 17)).writeNative(addr, value.gregs)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcVfpSize"), value.mcVfpSize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcVfpPtr"), value.mcVfpPtr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 33)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mcSpare"), value.mcSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT

        public operator fun invoke(
            gregs: GregsetT,
            mcVfpSize: Usize,
            mcVfpPtr: MutPtr,
            mcSpare: MutableList<CUint>,
        ): McontextT =
            McontextT(
                gregs = gregs,
                mcVfpSize = mcVfpSize,
                mcVfpPtrCtorArg = mcVfpPtr,
                mcSpare = mcSpare,
            )
    }
}

public val BIOCSRTIMEOUT: CUlong = 0x8010426du.toCUlong()

public val BIOCGRTIMEOUT: CUlong = 0x4010426eu.toCUlong()

public val MAP_32BIT: CInt = 0x00080000.toCInt()

public val MINSIGSTKSZ: SizeT = 4096u.toUsize()

// 1024 * 4
public val TIOCTIMESTAMP: CUlong = 0x40107459u.toCUlong()

public val ALIGNBYTES: Usize = sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.C_INT) - 1u
