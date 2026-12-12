// port-lint: source new/netbsd/utmp_.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.netbsd.utmp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.TimeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `utmp.h`
//
// <https://github.com/NetBSD/src/blob/master/include/utmp.h>

public val UT_NAMESIZE: Int = 8

public val UT_LINESIZE: Int = 8

public val UT_HOSTSIZE: Int = 16

public open class Lastlog(
    public var llTime: TimeT,
    public var llLine: UByteArray,
    public var llHost: UByteArray,
) {
    public open fun clone(): Lastlog = Lastlog(llTime, llLine, llHost)

    override fun toString(): String = "Lastlog(llTime=$llTime, llLine=$llLine, llHost=$llHost)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlog> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlog",
                    fields =
                        listOf(
                            FieldSpec("llTime", 8L, 8L),
                            FieldSpec("llLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("llHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlog(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.llTime)
                    (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).writeNative(addr + 8L, value.llLine)
                    (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lastlog> = TYPE_LAYOUT
    }
}

public open class Utmp(
    public var utLine: UByteArray,
    public var utName: UByteArray,
    public var utHost: UByteArray,
    public var utTime: TimeT,
) {
    public open fun clone(): Utmp = Utmp(utLine, utName, utHost, utTime)

    override fun toString(): String = "Utmp(utLine=$utLine, utName=$utName, utHost=$utHost, utTime=$utTime)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmp",
                    fields =
                        listOf(
                            FieldSpec("utLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utName", ((UT_NAMESIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("utTime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmp(
                        (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(UT_NAMESIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utName")),
                        (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(UT_LINESIZE)).writeNative(addr, value.utLine)
                    (PrimitiveArrayLayouts.uByteArray(UT_NAMESIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utName"), value.utName)
                    (PrimitiveArrayLayouts.uByteArray(UT_HOSTSIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime"), value.utTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmp> = TYPE_LAYOUT
    }
}

public expect fun utmpname(file: ConstPtr): CInt

public expect fun setutent()

public expect fun getutent(): MutPtr

public expect fun endutent()
