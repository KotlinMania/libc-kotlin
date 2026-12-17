// port-lint: source new/netbsd/sys/time.rs
package io.github.kotlinmania.libc.new.netbsd.sys.time

import io.github.kotlinmania.libc.new.qurt.ClockidT
import io.github.kotlinmania.libc.new.qurt.Timespec
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// Header: `sys / time.h`
//
// <https://github.com/NetBSD/src/blob/trunk/sys/sys/time.h>

public open class Itimerspec(
    public var itInterval: Timespec,
    public var itValue: Timespec,
) {
    public open fun clone(): Itimerspec = Itimerspec(itInterval, itValue)

    override fun toString(): String = "itimerspec { it_interval: $itInterval, it_value: $itValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerspec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerspec",
                    fields =
                        listOf(
                            FieldSpec("itInterval", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("itValue", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerspec(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval"), value.itInterval)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue"), value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerspec> = TYPE_LAYOUT
    }
}

public val CLOCK_THREAD_CPUTIME_ID: ClockidT = 0x20000000.toCInt()

public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 0x40000000.toCInt()
