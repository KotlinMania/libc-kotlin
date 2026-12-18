// port-lint: source new/apple/libpthread/pthread_/sched.rs
package io.github.kotlinmania.libc.new.apple.libpthread.pthread.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public open class SchedParam(
    public var schedPriority: CInt,
    public var opaque: MutableList<CChar>,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, opaque.toMutableList())

    override fun toString(): String = "sched_param { sched_priority: $schedPriority, __opaque: $opaque }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("opaque", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.schedPriority)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).writeNative(addr + 4L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT
    }
}
