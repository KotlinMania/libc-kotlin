// port-lint: source unix/bsd/netbsdlike/openbsd/riscv64.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.riscv64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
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
    public var scRa: CLong,
    public var scSp: CLong,
    public var scGp: CLong,
    public var scTp: CLong,
    public var scT: LongArray,
    public var scS: LongArray,
    public var scA: LongArray,
    public var scSepc: CLong,
    public var scF: LongArray,
    public var scFcsr: CLong,
    public var scCookie: CLong,
) {
    public open fun clone(): Sigcontext = Sigcontext(scUnused, scMask, scRa, scSp, scGp, scTp, scT, scS, scA, scSepc, scF, scFcsr, scCookie)

    override fun toString(): String = "Sigcontext(scUnused=$scUnused, scMask=$scMask, scRa=$scRa, scSp=$scSp, scGp=$scGp, scTp=$scTp, scT=$scT, scS=$scS, scA=$scA, scSepc=$scSepc, scF=$scF, scFcsr=$scFcsr, scCookie=$scCookie)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigcontext",
                    fields =
                        listOf(
                            FieldSpec("scUnused", 4L, 4L),
                            FieldSpec("scMask", 4L, 4L),
                            FieldSpec("scRa", 8L, 8L),
                            FieldSpec("scSp", 8L, 8L),
                            FieldSpec("scGp", 8L, 8L),
                            FieldSpec("scTp", 8L, 8L),
                            FieldSpec("scT", 56L, 8L),
                            FieldSpec("scS", 96L, 8L),
                            FieldSpec("scA", 64L, 8L),
                            FieldSpec("scSepc", 8L, 8L),
                            FieldSpec("scF", 256L, 8L),
                            FieldSpec("scFcsr", 8L, 8L),
                            FieldSpec("scCookie", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigcontext(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.longArray(7)).readNative(addr + 40L),
                        (PrimitiveArrayLayouts.longArray(12)).readNative(addr + 96L),
                        (PrimitiveArrayLayouts.longArray(8)).readNative(addr + 192L),
                        (PrimitiveLayouts.I64).readNative(addr + 256L),
                        (PrimitiveArrayLayouts.longArray(32)).readNative(addr + 264L),
                        (PrimitiveLayouts.I64).readNative(addr + 520L),
                        (PrimitiveLayouts.I64).readNative(addr + 528L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.scUnused)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.scMask)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.scRa)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.scSp)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.scGp)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.scTp)
                    (PrimitiveArrayLayouts.longArray(7)).writeNative(addr + 40L, value.scT)
                    (PrimitiveArrayLayouts.longArray(12)).writeNative(addr + 96L, value.scS)
                    (PrimitiveArrayLayouts.longArray(8)).writeNative(addr + 192L, value.scA)
                    (PrimitiveLayouts.I64).writeNative(addr + 256L, value.scSepc)
                    (PrimitiveArrayLayouts.longArray(32)).writeNative(addr + 264L, value.scF)
                    (PrimitiveLayouts.I64).writeNative(addr + 520L, value.scFcsr)
                    (PrimitiveLayouts.I64).writeNative(addr + 528L, value.scCookie)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigcontext> = TYPE_LAYOUT
    }
}

public val MAX_PAGE_SHIFT: UInt = 12u

public val ALIGNBYTES: Int = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.I64) - 1
