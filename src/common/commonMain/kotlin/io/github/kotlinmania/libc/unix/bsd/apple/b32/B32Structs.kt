package io.github.kotlinmania.libc.unix.bsd.apple.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public open class IfData(
    public var ifiType: CUchar,
    public var ifiTypelen: CUchar,
    public var ifiPhysical: CUchar,
    public var ifiAddrlen: CUchar,
    public var ifiHdrlen: CUchar,
    public var ifiRecvquota: CUchar,
    public var ifiXmitquota: CUchar,
    public var ifiUnused1: CUchar,
    public var ifiMtu: UInt,
    public var ifiMetric: UInt,
    public var ifiBaudrate: UInt,
    public var ifiIpackets: UInt,
    public var ifiIerrors: UInt,
    public var ifiOpackets: UInt,
    public var ifiOerrors: UInt,
    public var ifiCollisions: UInt,
    public var ifiIbytes: UInt,
    public var ifiObytes: UInt,
    public var ifiImcasts: UInt,
    public var ifiOmcasts: UInt,
    public var ifiIqdrops: UInt,
    public var ifiNoproto: UInt,
    public var ifiRecvtiming: UInt,
    public var ifiXmittiming: UInt,
    public var ifiLastchange: Timeval,
    public var ifiUnused2: UInt,
    public var ifiHwassist: UInt,
    public var ifiReserved1: UInt,
    public var ifiReserved2: UInt,
) {
    public open fun clone(): IfData = IfData(ifiType, ifiTypelen, ifiPhysical, ifiAddrlen, ifiHdrlen, ifiRecvquota, ifiXmitquota, ifiUnused1, ifiMtu, ifiMetric, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiNoproto, ifiRecvtiming, ifiXmittiming, ifiLastchange, ifiUnused2, ifiHwassist, ifiReserved1, ifiReserved2)

    override fun toString(): String = "if_data { ifi_type: $ifiType, ifi_typelen: $ifiTypelen, ifi_physical: $ifiPhysical, ifi_addrlen: $ifiAddrlen, ifi_hdrlen: $ifiHdrlen, ifi_recvquota: $ifiRecvquota, ifi_xmitquota: $ifiXmitquota, ifi_unused1: $ifiUnused1, ifi_mtu: $ifiMtu, ifi_metric: $ifiMetric, ifi_baudrate: $ifiBaudrate, ifi_ipackets: $ifiIpackets, ifi_ierrors: $ifiIerrors, ifi_opackets: $ifiOpackets, ifi_oerrors: $ifiOerrors, ifi_collisions: $ifiCollisions, ifi_ibytes: $ifiIbytes, ifi_obytes: $ifiObytes, ifi_imcasts: $ifiImcasts, ifi_omcasts: $ifiOmcasts, ifi_iqdrops: $ifiIqdrops, ifi_noproto: $ifiNoproto, ifi_recvtiming: $ifiRecvtiming, ifi_xmittiming: $ifiXmittiming, ifi_lastchange: $ifiLastchange, ifi_unused2: $ifiUnused2, ifi_hwassist: $ifiHwassist, ifi_reserved1: $ifiReserved1, ifi_reserved2: $ifiReserved2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfData",
                    fields =
                        listOf(
                            FieldSpec("ifiType", 1L, 1L),
                            FieldSpec("ifiTypelen", 1L, 1L),
                            FieldSpec("ifiPhysical", 1L, 1L),
                            FieldSpec("ifiAddrlen", 1L, 1L),
                            FieldSpec("ifiHdrlen", 1L, 1L),
                            FieldSpec("ifiRecvquota", 1L, 1L),
                            FieldSpec("ifiXmitquota", 1L, 1L),
                            FieldSpec("ifiUnused1", 1L, 1L),
                            FieldSpec("ifiMtu", 4L, 4L),
                            FieldSpec("ifiMetric", 4L, 4L),
                            FieldSpec("ifiBaudrate", 4L, 4L),
                            FieldSpec("ifiIpackets", 4L, 4L),
                            FieldSpec("ifiIerrors", 4L, 4L),
                            FieldSpec("ifiOpackets", 4L, 4L),
                            FieldSpec("ifiOerrors", 4L, 4L),
                            FieldSpec("ifiCollisions", 4L, 4L),
                            FieldSpec("ifiIbytes", 4L, 4L),
                            FieldSpec("ifiObytes", 4L, 4L),
                            FieldSpec("ifiImcasts", 4L, 4L),
                            FieldSpec("ifiOmcasts", 4L, 4L),
                            FieldSpec("ifiIqdrops", 4L, 4L),
                            FieldSpec("ifiNoproto", 4L, 4L),
                            FieldSpec("ifiRecvtiming", 4L, 4L),
                            FieldSpec("ifiXmittiming", 4L, 4L),
                            FieldSpec("ifiLastchange", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("ifiUnused2", 4L, 4L),
                            FieldSpec("ifiHwassist", 4L, 4L),
                            FieldSpec("ifiReserved1", 4L, 4L),
                            FieldSpec("ifiReserved2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfData(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 6L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 7L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiUnused2")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiHwassist")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiReserved1")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiReserved2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.ifiType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.ifiTypelen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifiPhysical)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifiAddrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.ifiHdrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.ifiRecvquota)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 6L, value.ifiXmitquota)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 7L, value.ifiUnused1)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.ifiMtu)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.ifiMetric)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ifiBaudrate)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.ifiIpackets)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.ifiIerrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ifiOpackets)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.ifiOerrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.ifiCollisions)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.ifiIbytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.ifiObytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.ifiImcasts)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.ifiOmcasts)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.ifiIqdrops)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.ifiNoproto)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.ifiRecvtiming)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.ifiXmittiming)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange"), value.ifiLastchange)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiUnused2"), value.ifiUnused2)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiHwassist"), value.ifiHwassist)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiReserved1"), value.ifiReserved1)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiReserved2"), value.ifiReserved2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfData> = TYPE_LAYOUT
    }
}

public open class BpfHdr(
    public var bhTstamp: Timeval,
    public var bhCaplen: UInt,
    public var bhDatalen: UInt,
    public var bhHdrlen: CUshort,
) {
    public open fun clone(): BpfHdr = BpfHdr(bhTstamp, bhCaplen, bhDatalen, bhHdrlen)

    override fun toString(): String = "bpf_hdr { bh_tstamp: $bhTstamp, bh_caplen: $bhCaplen, bh_datalen: $bhDatalen, bh_hdrlen: $bhHdrlen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfHdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfHdr",
                    fields =
                        listOf(
                            FieldSpec("bhTstamp", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("bhCaplen", 4L, 4L),
                            FieldSpec("bhDatalen", 4L, 4L),
                            FieldSpec("bhHdrlen", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BpfHdr(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhTstamp")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhCaplen")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhDatalen")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhHdrlen")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhTstamp"), value.bhTstamp)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhCaplen"), value.bhCaplen)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhDatalen"), value.bhDatalen)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhHdrlen"), value.bhHdrlen)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfHdr> = TYPE_LAYOUT
    }
}

public open class MallocZoneT(
    public var private: MutableList<UintptrT>,
) {
    public open fun clone(): MallocZoneT = MallocZoneT(private.toMutableList())

    override fun toString(): String = "malloc_zone_t { __private: $private }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MallocZoneT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MallocZoneT",
                    fields =
                        listOf(
                            FieldSpec("private", ((18).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MallocZoneT(
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 18)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 18)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("private"), value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<MallocZoneT> = TYPE_LAYOUT
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(2),
) {
    public var priv: DoubleArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(2)) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 16L)), AlignedTypeLayout(fieldLayout, 16L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(2)): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(2)): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(2), 16L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
