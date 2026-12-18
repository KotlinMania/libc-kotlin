// port-lint: source new/netbsd/net/if_.rs
package io.github.kotlinmania.libc.new.netbsd.net.ifbranch

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.new.qurt.Timespec
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.SockaddrStorage
import io.github.kotlinmania.libc.unix.newlib.aarch64.Sockaddr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `net / if.h`
//
// <https://github.com/NetBSD/src/tree/trunk/sys/timex.h>

// supports multicast
public open class IfData(
    public var ifiType: CUchar,
    public var ifiAddrlen: CUchar,
    public var ifiHdrlen: CUchar,
    public var ifiLinkState: CInt,
    public var ifiMtu: ULong,
    public var ifiMetric: ULong,
    public var ifiBaudrate: ULong,
    public var ifiIpackets: ULong,
    public var ifiIerrors: ULong,
    public var ifiOpackets: ULong,
    public var ifiOerrors: ULong,
    public var ifiCollisions: ULong,
    public var ifiIbytes: ULong,
    public var ifiObytes: ULong,
    public var ifiImcasts: ULong,
    public var ifiOmcasts: ULong,
    public var ifiIqdrops: ULong,
    public var ifiNoproto: ULong,
    public var ifiLastchange: Timespec,
) {
    public open fun clone(): IfData = IfData(ifiType, ifiAddrlen, ifiHdrlen, ifiLinkState, ifiMtu, ifiMetric, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiNoproto, ifiLastchange.clone())

    override fun toString(): String = "if_data { ifi_type: $ifiType, ifi_addrlen: $ifiAddrlen, ifi_hdrlen: $ifiHdrlen, ifi_link_state: $ifiLinkState, ifi_mtu: $ifiMtu, ifi_metric: $ifiMetric, ifi_baudrate: $ifiBaudrate, ifi_ipackets: $ifiIpackets, ifi_ierrors: $ifiIerrors, ifi_opackets: $ifiOpackets, ifi_oerrors: $ifiOerrors, ifi_collisions: $ifiCollisions, ifi_ibytes: $ifiIbytes, ifi_obytes: $ifiObytes, ifi_imcasts: $ifiImcasts, ifi_omcasts: $ifiOmcasts, ifi_iqdrops: $ifiIqdrops, ifi_noproto: $ifiNoproto, ifi_lastchange: $ifiLastchange }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfData",
                    fields =
                        listOf(
                            FieldSpec("ifiType", 1L, 1L),
                            FieldSpec("ifiAddrlen", 1L, 1L),
                            FieldSpec("ifiHdrlen", 1L, 1L),
                            FieldSpec("ifiLinkState", 4L, 4L),
                            FieldSpec("ifiMtu", 8L, 8L),
                            FieldSpec("ifiMetric", 8L, 8L),
                            FieldSpec("ifiBaudrate", 8L, 8L),
                            FieldSpec("ifiIpackets", 8L, 8L),
                            FieldSpec("ifiIerrors", 8L, 8L),
                            FieldSpec("ifiOpackets", 8L, 8L),
                            FieldSpec("ifiOerrors", 8L, 8L),
                            FieldSpec("ifiCollisions", 8L, 8L),
                            FieldSpec("ifiIbytes", 8L, 8L),
                            FieldSpec("ifiObytes", 8L, 8L),
                            FieldSpec("ifiImcasts", 8L, 8L),
                            FieldSpec("ifiOmcasts", 8L, 8L),
                            FieldSpec("ifiIqdrops", 8L, 8L),
                            FieldSpec("ifiNoproto", 8L, 8L),
                            FieldSpec("ifiLastchange", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfData(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.ifiType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.ifiAddrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifiHdrlen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifiLinkState)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ifiMtu)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ifiMetric)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ifiBaudrate)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ifiIpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ifiIerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ifiOpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ifiOerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ifiCollisions)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ifiIbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.ifiObytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ifiImcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.ifiOmcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.ifiIqdrops)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.ifiNoproto)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange"), value.ifiLastchange)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfData> = TYPE_LAYOUT
    }
}

public val LINK_STATE_UNKNOWN: CInt = 0.toCInt()

// link invalid/unknown
public val LINK_STATE_DOWN: CInt = 1.toCInt()

// link is down
public val LINK_STATE_UP: CInt = 2.toCInt()

// link is up
public val IFF_UP: CInt = 0x0001.toCInt()

// interface is up
public val IFF_BROADCAST: CInt = 0x0002.toCInt()

// broadcast address valid
public val IFF_DEBUG: CInt = 0x0004.toCInt()

// turn on debugging
public val IFF_LOOPBACK: CInt = 0x0008.toCInt()

// is a loopback net
public val IFF_POINTOPOINT: CInt = 0x0010.toCInt()

// interface is point-to-point link
public val IFF_RUNNING: CInt = 0x0040.toCInt()

// resources allocated
public val IFF_NOARP: CInt = 0x0080.toCInt()

// no address resolution protocol
public val IFF_PROMISC: CInt = 0x0100.toCInt()

// receive all packets
public val IFF_ALLMULTI: CInt = 0x0200.toCInt()

// receive all multicast packets
public val IFF_OACTIVE: CInt = 0x0400.toCInt()

// transmission in progress
public val IFF_SIMPLEX: CInt = 0x0800.toCInt()

// can't hear own transmissions
public val IFF_LINK0: CInt = 0x1000.toCInt()

// per link layer defined bit
public val IFF_LINK1: CInt = 0x2000.toCInt()

// per link layer defined bit
public val IFF_LINK2: CInt = 0x4000.toCInt()

// per link layer defined bit
public val IFF_MULTICAST: CInt = 0x8000.toCInt()

public open class IfMsghdr(
    public var ifmMsglen: CUshort,
    public var ifmVersion: CUchar,
    public var ifmType: CUchar,
    public var ifmAddrs: CInt,
    public var ifmFlags: CInt,
    public var ifmIndex: CUshort,
    public var ifmData: IfData,
) {
    public open fun clone(): IfMsghdr = IfMsghdr(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmData.clone())

    override fun toString(): String = "if_msghdr { ifm_msglen: $ifmMsglen, ifm_version: $ifmVersion, ifm_type: $ifmType, ifm_addrs: $ifmAddrs, ifm_flags: $ifmFlags, ifm_index: $ifmIndex, ifm_data: $ifmData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfMsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifmMsglen", 2L, 2L),
                            FieldSpec("ifmVersion", 1L, 1L),
                            FieldSpec("ifmType", 1L, 1L),
                            FieldSpec("ifmAddrs", 4L, 4L),
                            FieldSpec("ifmFlags", 4L, 4L),
                            FieldSpec("ifmIndex", 2L, 2L),
                            FieldSpec("ifmData", IfData.typeLayout().sizeBytes, IfData.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    IfMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (IfData.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifmAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifmFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifmIndex)
                    (IfData.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData"), value.ifmData)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfMsghdr> = TYPE_LAYOUT
    }
}

public open class Ifreq(
    public var ifrName: MutableList<CChar>,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName.toMutableList(), ifrIfru)

    override fun toString(): String = "ifreq { ifr_name: $ifrName, ifr_ifru: $ifrIfru }"

    public companion object
}

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var space: SockaddrStorage?,
    public var ifruFlags: CShort?,
    public var ifruAddrflags: CInt?,
    public var ifruMetrics: CInt?,
    public var ifruMtu: CInt?,
    public var ifruDlt: CInt?,
    public var ifruValue: CUint?,
    ifruDataCtorArg: MutPtr?,
    // buf and buflen are deprecated but they contribute to union size
    public var ifruB: CAnonymousIfrIfruIfruB?,
) {
    public var ifruData: MutPtr? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruDstaddr = null,
        ifruBroadaddr = null,
        space = null,
        ifruFlags = null,
        ifruAddrflags = null,
        ifruMetrics = null,
        ifruMtu = null,
        ifruDlt = null,
        ifruValue = null,
        ifruDataCtorArg = null,
        ifruB = null,
    )

    public companion object {
        public operator fun invoke(
            ifruAddr: Sockaddr? = null,
            ifruDstaddr: Sockaddr? = null,
            ifruBroadaddr: Sockaddr? = null,
            space: SockaddrStorage? = null,
            ifruFlags: CShort? = null,
            ifruAddrflags: CInt? = null,
            ifruMetrics: CInt? = null,
            ifruMtu: CInt? = null,
            ifruDlt: CInt? = null,
            ifruValue: CUint? = null,
            ifruData: MutPtr? = null,
            ifruB: CAnonymousIfrIfruIfruB? = null,
        ): CAnonymousIfrIfru =
            CAnonymousIfrIfru(
                ifruAddr = ifruAddr,
                ifruDstaddr = ifruDstaddr,
                ifruBroadaddr = ifruBroadaddr,
                space = space,
                ifruFlags = ifruFlags,
                ifruAddrflags = ifruAddrflags,
                ifruMetrics = ifruMetrics,
                ifruMtu = ifruMtu,
                ifruDlt = ifruDlt,
                ifruValue = ifruValue,
                ifruDataCtorArg = ifruData,
                ifruB = ifruB,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfrIfru> =
            object : TypeLayout<CAnonymousIfrIfru> {
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (SockaddrStorage.typeLayout()).alignBytes, (PrimitiveLayouts.C_SHORT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_UINT).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (CAnonymousIfrIfruIfruB.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (SockaddrStorage.typeLayout()).sizeBytes, (PrimitiveLayouts.C_SHORT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_UINT).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (CAnonymousIfrIfruIfruB.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (SockaddrStorage.typeLayout()).readNative(addr), (PrimitiveLayouts.C_SHORT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_UINT).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (CAnonymousIfrIfruIfruB.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.space?.let { (SockaddrStorage.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (PrimitiveLayouts.C_SHORT).writeNative(addr, it) }
                    value.ifruAddrflags?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMetrics?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMtu?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruDlt?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruValue?.let { (PrimitiveLayouts.C_UINT).writeNative(addr, it) }
                    value.ifruData?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifruB?.let { (CAnonymousIfrIfruIfruB.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class CAnonymousIfrIfruIfruB internal constructor(
    public var bBuflen: UInt,
    bBufCtorArg: MutPtr,
) {
    public var bBuf: MutPtr = bBufCtorArg
        internal set

    public open fun clone(): CAnonymousIfrIfruIfruB = CAnonymousIfrIfruIfruB(bBuflen, bBuf)

    override fun toString(): String = "__c_anonymous_ifr_ifru_ifru_b { b_buflen: $bBuflen, b_buf: $bBuf }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousIfrIfruIfruB> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousIfrIfruIfruB",
                    fields =
                        listOf(
                            FieldSpec("bBuflen", 4L, 4L),
                            FieldSpec("bBuf", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousIfrIfruIfruB(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.bBuflen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.bBuf)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousIfrIfruIfruB> = TYPE_LAYOUT

        public operator fun invoke(
            bBuflen: UInt,
            bBuf: MutPtr,
        ): CAnonymousIfrIfruIfruB =
            CAnonymousIfrIfruIfruB(
                bBuflen = bBuflen,
                bBufCtorArg = bBuf,
            )
    }
}

public open class Ifconf(
    public var ifcLen: CInt,
    public var ifcIfcu: CAnonymousIfcIfcu,
) {
    public open fun clone(): Ifconf = Ifconf(ifcLen, ifcIfcu)

    override fun toString(): String = "ifconf { ifc_len: $ifcLen, ifc_ifcu: $ifcIfcu }"

    public companion object
}

public class CAnonymousIfcIfcu internal constructor(
    ifcuBufCtorArg: MutPtr?,
    ifcuReqCtorArg: MutPtr?,
) {
    public var ifcuBuf: MutPtr? = ifcuBufCtorArg
        internal set

    public var ifcuReq: MutPtr? = ifcuReqCtorArg
        internal set

    public constructor() : this(
        ifcuBufCtorArg = null,
        ifcuReqCtorArg = null,
    )

    public companion object {
        public operator fun invoke(
            ifcuBuf: MutPtr? = null,
            ifcuReq: MutPtr? = null,
        ): CAnonymousIfcIfcu =
            CAnonymousIfcIfcu(
                ifcuBufCtorArg = ifcuBuf,
                ifcuReqCtorArg = ifcuReq,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfcIfcu> =
            object : TypeLayout<CAnonymousIfcIfcu> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfcIfcu =
                    CAnonymousIfcIfcu((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfcIfcu) {
                    value.ifcuBuf?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifcuReq?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}
