// port-lint: source unix/bsd/netbsdlike/openbsd/aarch64.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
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
    public var scSp: CUlong,
    public var scLr: CUlong,
    public var scElr: CUlong,
    public var scSpsr: CUlong,
    public var scX: MutableList<CUlong>,
    public var scCookie: CLong,
) {
    public open fun clone(): Sigcontext = Sigcontext(scUnused, scMask, scSp, scLr, scElr, scSpsr, scX.toMutableList(), scCookie)

    override fun toString(): String = "sigcontext { __sc_unused: $scUnused, sc_mask: $scMask, sc_sp: $scSp, sc_lr: $scLr, sc_elr: $scElr, sc_spsr: $scSpsr, sc_x: $scX, sc_cookie: $scCookie }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigcontext",
                    fields =
                        listOf(
                            FieldSpec("scUnused", 4L, 4L),
                            FieldSpec("scMask", 4L, 4L),
                            FieldSpec("scSp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("scLr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("scElr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("scSpsr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("scX", ((30).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("scCookie", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigcontext(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scLr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scElr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSpsr")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 30)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scX")).toMutableList(),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCookie")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.scUnused)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.scMask)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSp"), value.scSp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scLr"), value.scLr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scElr"), value.scElr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSpsr"), value.scSpsr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 30)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scX"), value.scX)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCookie"), value.scCookie)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigcontext> = TYPE_LAYOUT
    }
}

public val MAX_PAGE_SHIFT: UInt = 12u

public val ALIGNBYTES: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG) - 1u
