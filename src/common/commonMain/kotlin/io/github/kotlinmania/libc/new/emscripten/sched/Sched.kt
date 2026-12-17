// port-lint: source new/emscripten/sched.rs
package io.github.kotlinmania.libc.new.emscripten.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.linuxlike.emscripten.TimeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public open class CAnonSchedParamReserved2(
    public var reserved1: TimeT,
    public var reserved2: CLong,
) {
    public open fun clone(): CAnonSchedParamReserved2 = CAnonSchedParamReserved2(reserved1, reserved2)

    override fun toString(): String = "__c_anon_sched_param__reserved2 { __reserved1: $reserved1, __reserved2: $reserved2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonSchedParamReserved2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonSchedParamReserved2",
                    fields =
                        listOf(
                            FieldSpec("reserved1", 8L, 8L),
                            FieldSpec("reserved2", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonSchedParamReserved2(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.reserved1)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2"), value.reserved2)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonSchedParamReserved2> = TYPE_LAYOUT
    }
}

public open class SchedParam(
    public var schedPriority: CInt,
    public var reserved1: CInt,
    public var reserved2: MutableList<CLong>,
    public var reserved3: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, reserved1, reserved2.toMutableList(), reserved3)

    override fun toString(): String = "sched_param { sched_priority: $schedPriority, __reserved1: $reserved1, __reserved2: $reserved2, __reserved3: $reserved3 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("reserved1", 4L, 4L),
                            FieldSpec("reserved2", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("reserved3", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2")).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved3")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.schedPriority)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.reserved1)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2"), value.reserved2)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved3"), value.reserved3)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT
    }
}
