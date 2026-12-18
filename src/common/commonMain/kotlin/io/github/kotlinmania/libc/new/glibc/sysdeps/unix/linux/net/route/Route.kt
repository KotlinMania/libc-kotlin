// port-lint: source new/glibc/sysdeps/unix/linux/net/route.rs
package io.github.kotlinmania.libc.new.glibc.sysdeps.unix.linux.net.route

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.bsd.Sockaddr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `net / route.h`
//
// Source header: `sysdeps / unix / sysv / linux / net / route.h`
// <https://github.com/bminor/glibc/blob/master/sysdeps/unix/sysv/linux/net/route.h>

public open class Rtentry internal constructor(
    public var rtPad1: CUlong,
    public var rtDst: Sockaddr,
    public var rtGateway: Sockaddr,
    public var rtGenmask: Sockaddr,
    public var rtFlags: CUshort,
    public var rtPad2: CShort,
    public var rtPad3: CUlong,
    public var rtTos: CUchar,
    public var rtClass: CUchar,
    // Note(1.0): private padding fields
    public var rtPad4: MutableList<CShort>,
    public var rtMetric: CShort,
    rtDevCtorArg: MutPtr,
    public var rtMtu: CUlong,
    public var rtWindow: CUlong,
    public var rtIrtt: CUshort,
) {
    public var rtDev: MutPtr = rtDevCtorArg
        internal set

    public open fun clone(): Rtentry = Rtentry(rtPad1, rtDst.clone(), rtGateway.clone(), rtGenmask.clone(), rtFlags, rtPad2, rtPad3, rtTos, rtClass, rtPad4.toMutableList(), rtMetric, rtDev, rtMtu, rtWindow, rtIrtt)

    override fun toString(): String = "rtentry { rt_pad1: $rtPad1, rt_dst: $rtDst, rt_gateway: $rtGateway, rt_genmask: $rtGenmask, rt_flags: $rtFlags, rt_pad2: $rtPad2, rt_pad3: $rtPad3, rt_tos: $rtTos, rt_class: $rtClass, rt_pad4: $rtPad4, rt_metric: $rtMetric, rt_dev: $rtDev, rt_mtu: $rtMtu, rt_window: $rtWindow, rt_irtt: $rtIrtt }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rtentry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rtentry",
                    fields =
                        listOf(
                            FieldSpec("rtPad1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtDst", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("rtGateway", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("rtGenmask", Sockaddr.typeLayout().sizeBytes, Sockaddr.typeLayout().alignBytes),
                            FieldSpec("rtFlags", 2L, 2L),
                            FieldSpec("rtPad2", 2L, 2L),
                            FieldSpec("rtPad3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtTos", 1L, 1L),
                            FieldSpec("rtClass", 1L, 1L),
                            FieldSpec("rtPad4", 6L, 2L),
                            FieldSpec("rtMetric", 2L, 2L),
                            FieldSpec("rtDev", 8L, 8L),
                            FieldSpec("rtMtu", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtWindow", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rtIrtt", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rtentry(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad1")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDst")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGateway")),
                        (Sockaddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGenmask")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtFlags")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad3")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtTos")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtClass")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad4")).toMutableList(),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMetric")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDev")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMtu")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtWindow")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtIrtt")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad1"), value.rtPad1)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDst"), value.rtDst)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGateway"), value.rtGateway)
                    (Sockaddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtGenmask"), value.rtGenmask)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtFlags"), value.rtFlags)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad2"), value.rtPad2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad3"), value.rtPad3)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtTos"), value.rtTos)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtClass"), value.rtClass)
                    (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtPad4"), value.rtPad4)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMetric"), value.rtMetric)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtDev"), value.rtDev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtMtu"), value.rtMtu)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtWindow"), value.rtWindow)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rtIrtt"), value.rtIrtt)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rtentry> = TYPE_LAYOUT

        public operator fun invoke(
            rtPad1: CUlong,
            rtDst: Sockaddr,
            rtGateway: Sockaddr,
            rtGenmask: Sockaddr,
            rtFlags: CUshort,
            rtPad2: CShort,
            rtPad3: CUlong,
            rtTos: CUchar,
            rtClass: CUchar,
            rtPad4: MutableList<CShort>,
            rtMetric: CShort,
            rtDev: MutPtr,
            rtMtu: CUlong,
            rtWindow: CUlong,
            rtIrtt: CUshort,
        ): Rtentry =
            Rtentry(
                rtPad1 = rtPad1,
                rtDst = rtDst,
                rtGateway = rtGateway,
                rtGenmask = rtGenmask,
                rtFlags = rtFlags,
                rtPad2 = rtPad2,
                rtPad3 = rtPad3,
                rtTos = rtTos,
                rtClass = rtClass,
                rtPad4 = rtPad4,
                rtMetric = rtMetric,
                rtDevCtorArg = rtDev,
                rtMtu = rtMtu,
                rtWindow = rtWindow,
                rtIrtt = rtIrtt,
            )
    }
}
