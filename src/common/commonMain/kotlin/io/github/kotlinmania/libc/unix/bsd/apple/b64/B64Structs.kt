package io.github.kotlinmania.libc.unix.bsd.apple.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

public open class Timeval32(
    public var tvSec: Int,
    public var tvUsec: Int,
) {
    public open fun clone(): Timeval32 = Timeval32(tvSec, tvUsec)

    override fun toString(): String = "timeval32 { tv_sec: $tvSec, tv_usec: $tvUsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval32> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval32",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 4L, 4L),
                            FieldSpec("tvUsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval32(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timeval32> = TYPE_LAYOUT
    }
}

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
    public var ifiLastchange: Timeval32,
    public var ifiUnused2: UInt,
    public var ifiHwassist: UInt,
    public var ifiReserved1: UInt,
    public var ifiReserved2: UInt,
) {
    public open fun clone(): IfData = IfData(ifiType, ifiTypelen, ifiPhysical, ifiAddrlen, ifiHdrlen, ifiRecvquota, ifiXmitquota, ifiUnused1, ifiMtu, ifiMetric, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiNoproto, ifiRecvtiming, ifiXmittiming, ifiLastchange.clone(), ifiUnused2, ifiHwassist, ifiReserved1, ifiReserved2)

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
                            FieldSpec("ifiLastchange", 8L, 4L),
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
                        (Timeval32.typeLayout()).readNative(addr + 72L),
                        (PrimitiveLayouts.U32).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 84L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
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
                    (Timeval32.typeLayout()).writeNative(addr + 72L, value.ifiLastchange)
                    (PrimitiveLayouts.U32).writeNative(addr + 80L, value.ifiUnused2)
                    (PrimitiveLayouts.U32).writeNative(addr + 84L, value.ifiHwassist)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.ifiReserved1)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.ifiReserved2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfData> = TYPE_LAYOUT
    }
}

public open class BpfHdr(
    public var bhTstamp: Timeval32,
    public var bhCaplen: UInt,
    public var bhDatalen: UInt,
    public var bhHdrlen: CUshort,
) {
    public open fun clone(): BpfHdr = BpfHdr(bhTstamp.clone(), bhCaplen, bhDatalen, bhHdrlen)

    override fun toString(): String = "bpf_hdr { bh_tstamp: $bhTstamp, bh_caplen: $bhCaplen, bh_datalen: $bhDatalen, bh_hdrlen: $bhHdrlen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfHdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfHdr",
                    fields =
                        listOf(
                            FieldSpec("bhTstamp", 8L, 4L),
                            FieldSpec("bhCaplen", 4L, 4L),
                            FieldSpec("bhDatalen", 4L, 4L),
                            FieldSpec("bhHdrlen", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BpfHdr(
                        (Timeval32.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (Timeval32.typeLayout()).writeNative(addr, value.bhTstamp)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.bhCaplen)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.bhDatalen)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 16L, value.bhHdrlen)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfHdr> = TYPE_LAYOUT
    }
}
