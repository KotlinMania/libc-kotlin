@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public open class PthreadAttrT(
    public var size: UIntArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(size.copyOf())

    override fun toString(): String = "pthread_attr_t { __size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("size", 36L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.uIntArray(9)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(9)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class SigsetT(
    public var value: MutableList<CUlong>,
) {
    public open fun clone(): SigsetT = SigsetT(value.toMutableList())

    override fun toString(): String = "sigset_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", ((32).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class SemT(
    public var value: MutableList<CInt>,
) {
    public open fun clone(): SemT = SemT(value.toMutableList())

    override fun toString(): String = "sem_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("value", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}
