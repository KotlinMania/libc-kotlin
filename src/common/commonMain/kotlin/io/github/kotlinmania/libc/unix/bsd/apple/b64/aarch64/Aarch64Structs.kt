@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

public open class MallocZoneT(
    public var private: ULongArray,
) {
    public open fun clone(): MallocZoneT = MallocZoneT(private)

    override fun toString(): String = "MallocZoneT(private=$private)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MallocZoneT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MallocZoneT",
                    fields =
                        listOf(
                            FieldSpec("private", 144L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MallocZoneT(
                        (PrimitiveArrayLayouts.uLongArray(18)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(18)).writeNative(addr, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<MallocZoneT> = TYPE_LAYOUT
    }
}

public open class MaxAlignT(
    public var priv: Double,
) {
    public open fun clone(): MaxAlignT = MaxAlignT(priv)

    override fun toString(): String = "MaxAlignT(priv=$priv)"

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
