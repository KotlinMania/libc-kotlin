// port-lint: source new/netbsd/utmp_.rs
package io.github.kotlinmania.libc.new.netbsd.utmp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.TimeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// Header: `utmp.h`
//
// <https://github.com/NetBSD/src/blob/master/include/utmp.h>

public val UT_NAMESIZE: Usize = 8u.toUsize()

public val UT_LINESIZE: Usize = 8u.toUsize()

public val UT_HOSTSIZE: Usize = 16u.toUsize()

public open class Lastlog(
    public var llTime: TimeT,
    public var llLine: MutableList<CChar>,
    public var llHost: MutableList<CChar>,
) {
    public open fun clone(): Lastlog = Lastlog(llTime, llLine.toMutableList(), llHost.toMutableList())

    override fun toString(): String = "lastlog { ll_time: $llTime, ll_line: $llLine, ll_host: $llHost }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlog> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlog",
                    fields =
                        listOf(
                            FieldSpec("llTime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("llLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("llHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlog(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTime")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTime"), value.llTime)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine"), value.llLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lastlog> = TYPE_LAYOUT
    }
}

public open class Utmp(
    public var utLine: MutableList<CChar>,
    public var utName: MutableList<CChar>,
    public var utHost: MutableList<CChar>,
    public var utTime: TimeT,
) {
    public open fun clone(): Utmp = Utmp(utLine.toMutableList(), utName.toMutableList(), utHost.toMutableList(), utTime)

    override fun toString(): String = "utmp { ut_line: $utLine, ut_name: $utName, ut_host: $utHost, ut_time: $utTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmp",
                    fields =
                        listOf(
                            FieldSpec("utLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utName", ((UT_NAMESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utTime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmp(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_NAMESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utName")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).writeNative(addr, value.utLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_NAMESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utName"), value.utName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime"), value.utTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmp> = TYPE_LAYOUT
    }
}

public expect fun utmpname(file: ConstPtr): CInt

public expect fun setutent()

public expect fun getutent(): MutPtr

public expect fun endutent()
