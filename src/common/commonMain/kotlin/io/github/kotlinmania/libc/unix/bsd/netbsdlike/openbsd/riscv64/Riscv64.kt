// port-lint: source unix/bsd/netbsdlike/openbsd/riscv64.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.riscv64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public typealias UcontextT = Sigcontext

public open class Sigcontext(
    public var scUnused: CInt,
    public var scMask: CInt,
    public var scRa: CLong,
    public var scSp: CLong,
    public var scGp: CLong,
    public var scTp: CLong,
    public var scT: MutableList<CLong>,
    public var scS: MutableList<CLong>,
    public var scA: MutableList<CLong>,
    public var scSepc: CLong,
    public var scF: MutableList<CLong>,
    public var scFcsr: CLong,
    public var scCookie: CLong,
) {
    public open fun clone(): Sigcontext = Sigcontext(scUnused, scMask, scRa, scSp, scGp, scTp, scT.toMutableList(), scS.toMutableList(), scA.toMutableList(), scSepc, scF.toMutableList(), scFcsr, scCookie)

    override fun toString(): String = "sigcontext { __sc_unused: $scUnused, sc_mask: $scMask, sc_ra: $scRa, sc_sp: $scSp, sc_gp: $scGp, sc_tp: $scTp, sc_t: $scT, sc_s: $scS, sc_a: $scA, sc_sepc: $scSepc, sc_f: $scF, sc_fcsr: $scFcsr, sc_cookie: $scCookie }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigcontext",
                    fields =
                        listOf(
                            FieldSpec("scUnused", 4L, 4L),
                            FieldSpec("scMask", 4L, 4L),
                            FieldSpec("scRa", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scSp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scGp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scTp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scT", ((7).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scS", ((12).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scA", ((8).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scSepc", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scF", ((32).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scFcsr", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scCookie", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigcontext(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRa")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSp")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scGp")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scTp")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 7)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scT")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 12)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scS")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scA")).toMutableList(),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSepc")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scF")).toMutableList(),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scFcsr")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCookie")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.scUnused)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.scMask)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRa"), value.scRa)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSp"), value.scSp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scGp"), value.scGp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scTp"), value.scTp)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 7)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scT"), value.scT)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 12)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scS"), value.scS)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scA"), value.scA)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSepc"), value.scSepc)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scF"), value.scF)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scFcsr"), value.scFcsr)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCookie"), value.scCookie)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigcontext> = TYPE_LAYOUT
    }
}

public val MAX_PAGE_SHIFT: UInt = 12u

public val ALIGNBYTES: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG) - 1u
