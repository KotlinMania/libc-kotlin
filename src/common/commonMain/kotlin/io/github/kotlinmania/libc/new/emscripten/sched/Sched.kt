// port-lint: source new/emscripten/sched.rs
package io.github.kotlinmania.libc.new.emscripten.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.linuxlike.emscripten.TimeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

public open class CAnonSchedParamReserved2(
    public var reserved1: TimeT,
    public var reserved2: CLong,
) {
    public open fun clone(): CAnonSchedParamReserved2 = CAnonSchedParamReserved2(reserved1, reserved2)

    override fun toString(): String = "CAnonSchedParamReserved2(reserved1=$reserved1, reserved2=$reserved2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonSchedParamReserved2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonSchedParamReserved2",
                    fields =
                        listOf(
                            FieldSpec("reserved1", 8L, 8L),
                            FieldSpec("reserved2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonSchedParamReserved2(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.reserved1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.reserved2)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonSchedParamReserved2> = TYPE_LAYOUT
    }
}

public open class SchedParam(
    public var schedPriority: CInt,
    public var reserved1: CInt,
    public var reserved2: LongArray,
    public var reserved3: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, reserved1, reserved2, reserved3)

    override fun toString(): String = "SchedParam(schedPriority=$schedPriority, reserved1=$reserved1, reserved2=$reserved2, reserved3=$reserved3)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("reserved1", 4L, 4L),
                            FieldSpec("reserved2", 32L, 8L),
                            FieldSpec("reserved3", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.longArray(4)).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.schedPriority)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.reserved1)
                    (PrimitiveArrayLayouts.longArray(4)).writeNative(addr + 8L, value.reserved2)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.reserved3)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT
    }
}
