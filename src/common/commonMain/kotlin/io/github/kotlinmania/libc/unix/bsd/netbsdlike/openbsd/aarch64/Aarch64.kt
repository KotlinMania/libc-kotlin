// port-lint: source unix/bsd/netbsdlike/openbsd/aarch64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public typealias UcontextT = Sigcontext

public open class Sigcontext(
    public var scUnused: CInt,
    public var scMask: CInt,
    public var scSp: CUlong,
    public var scLr: CUlong,
    public var scElr: CUlong,
    public var scSpsr: CUlong,
    public var scX: ULongArray,
    public var scCookie: CLong,
) {
    public open fun clone(): Sigcontext = Sigcontext(scUnused, scMask, scSp, scLr, scElr, scSpsr, scX, scCookie)

    override fun toString(): String = "Sigcontext(scUnused=$scUnused, scMask=$scMask, scSp=$scSp, scLr=$scLr, scElr=$scElr, scSpsr=$scSpsr, scX=$scX, scCookie=$scCookie)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigcontext",
                    fields =
                        listOf(
                            FieldSpec("scUnused", 4L, 4L),
                            FieldSpec("scMask", 4L, 4L),
                            FieldSpec("scSp", 8L, 8L),
                            FieldSpec("scLr", 8L, 8L),
                            FieldSpec("scElr", 8L, 8L),
                            FieldSpec("scSpsr", 8L, 8L),
                            FieldSpec("scX", 240L, 8L),
                            FieldSpec("scCookie", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigcontext(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.uLongArray(30)).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 280L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.scUnused)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.scMask)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.scSp)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.scLr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.scElr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.scSpsr)
                    (PrimitiveArrayLayouts.uLongArray(30)).writeNative(addr + 40L, value.scX)
                    (PrimitiveLayouts.I64).writeNative(addr + 280L, value.scCookie)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigcontext> = TYPE_LAYOUT
    }
}

public val MAX_PAGE_SHIFT: UInt = 12u

public val ALIGNBYTES: Int = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.I64) - 1
