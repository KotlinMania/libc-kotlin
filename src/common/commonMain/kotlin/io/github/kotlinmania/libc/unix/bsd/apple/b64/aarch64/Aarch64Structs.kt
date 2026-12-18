package io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public open class MallocZoneT(
    public var private: MutableList<UintptrT>,
) {
    public open fun clone(): MallocZoneT = MallocZoneT(private.toMutableList())

    override fun toString(): String = "malloc_zone_t { __private: $private }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MallocZoneT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MallocZoneT",
                    fields =
                        listOf(
                            FieldSpec("private", ((18).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MallocZoneT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 18)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 18)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private"), value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<MallocZoneT> = TYPE_LAYOUT
    }
}

public open class MaxAlignT(
    public var priv: Double,
) {
    public open fun clone(): MaxAlignT = MaxAlignT(priv)

    override fun toString(): String = "max_align_t { priv_: $priv }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MaxAlignT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MaxAlignT",
                    fields =
                        listOf(
                            FieldSpec("priv", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MaxAlignT(
                        (PrimitiveLayouts.F64).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.F64).writeNative(addr, value.priv)
                },
            )

        public fun typeLayout(): StructTypeLayout<MaxAlignT> = TYPE_LAYOUT
    }
}
