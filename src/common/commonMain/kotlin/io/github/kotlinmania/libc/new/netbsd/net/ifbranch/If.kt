// port-lint: source new/netbsd/net/if_.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.netbsd.net.ifbranch

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.new.qurt.Timespec
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.SockaddrStorage
import io.github.kotlinmania.libc.unix.newlib.aarch64.Sockaddr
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
    public open fun clone(): IfData = IfData(ifiType, ifiAddrlen, ifiHdrlen, ifiLinkState, ifiMtu, ifiMetric, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiNoproto, ifiLastchange)

    override fun toString(): String = "IfData(ifiType=$ifiType, ifiAddrlen=$ifiAddrlen, ifiHdrlen=$ifiHdrlen, ifiLinkState=$ifiLinkState, ifiMtu=$ifiMtu, ifiMetric=$ifiMetric, ifiBaudrate=$ifiBaudrate, ifiIpackets=$ifiIpackets, ifiIerrors=$ifiIerrors, ifiOpackets=$ifiOpackets, ifiOerrors=$ifiOerrors, ifiCollisions=$ifiCollisions, ifiIbytes=$ifiIbytes, ifiObytes=$ifiObytes, ifiImcasts=$ifiImcasts, ifiOmcasts=$ifiOmcasts, ifiIqdrops=$ifiIqdrops, ifiNoproto=$ifiNoproto, ifiLastchange=$ifiLastchange)"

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
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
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
                    (PrimitiveLayouts.U8).writeNative(addr, value.ifiType)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ifiAddrlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.ifiHdrlen)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ifiLinkState)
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

public val LINK_STATE_UNKNOWN: CInt = 0

// link invalid/unknown
public val LINK_STATE_DOWN: CInt = 1

// link is down
public val LINK_STATE_UP: CInt = 2

// link is up
public val IFF_UP: CInt = 0x0001

// interface is up
public val IFF_BROADCAST: CInt = 0x0002

// broadcast address valid
public val IFF_DEBUG: CInt = 0x0004

// turn on debugging
public val IFF_LOOPBACK: CInt = 0x0008

// is a loopback net
public val IFF_POINTOPOINT: CInt = 0x0010

// interface is point-to-point link
public val IFF_RUNNING: CInt = 0x0040

// resources allocated
public val IFF_NOARP: CInt = 0x0080

// no address resolution protocol
public val IFF_PROMISC: CInt = 0x0100

// receive all packets
public val IFF_ALLMULTI: CInt = 0x0200

// receive all multicast packets
public val IFF_OACTIVE: CInt = 0x0400

// transmission in progress
public val IFF_SIMPLEX: CInt = 0x0800

// can't hear own transmissions
public val IFF_LINK0: CInt = 0x1000

// per link layer defined bit
public val IFF_LINK1: CInt = 0x2000

// per link layer defined bit
public val IFF_LINK2: CInt = 0x4000

// per link layer defined bit
public val IFF_MULTICAST: CInt = 0x8000

public open class IfMsghdr(
    public var ifmMsglen: CUshort,
    public var ifmVersion: CUchar,
    public var ifmType: CUchar,
    public var ifmAddrs: CInt,
    public var ifmFlags: CInt,
    public var ifmIndex: CUshort,
    public var ifmData: IfData,
) {
    public open fun clone(): IfMsghdr = IfMsghdr(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmData)

    override fun toString(): String = "IfMsghdr(ifmMsglen=$ifmMsglen, ifmVersion=$ifmVersion, ifmType=$ifmType, ifmAddrs=$ifmAddrs, ifmFlags=$ifmFlags, ifmIndex=$ifmIndex, ifmData=$ifmData)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 12L),
                        (IfData.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ifmMsglen)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.ifmVersion)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.ifmType)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ifmAddrs)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ifmFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 12L, value.ifmIndex)
                    (IfData.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData"), value.ifmData)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfMsghdr> = TYPE_LAYOUT
    }
}

public open class Ifreq(
    public var ifrName: UByteArray,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName, ifrIfru)

    override fun toString(): String = "Ifreq(ifrName=$ifrName, ifrIfru=$ifrIfru)"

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
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (SockaddrStorage.typeLayout()).alignBytes, (PrimitiveLayouts.I16).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (CAnonymousIfrIfruIfruB.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (SockaddrStorage.typeLayout()).sizeBytes, (PrimitiveLayouts.I16).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (CAnonymousIfrIfruIfruB.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (SockaddrStorage.typeLayout()).readNative(addr), (PrimitiveLayouts.I16).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.U32).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (CAnonymousIfrIfruIfruB.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.space?.let { (SockaddrStorage.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (PrimitiveLayouts.I16).writeNative(addr, it) }
                    value.ifruAddrflags?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruMetrics?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruMtu?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruDlt?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruValue?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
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

    override fun toString(): String = "CAnonymousIfrIfruIfruB(bBuflen=$bBuflen, bBuf=$bBuf)"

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

    override fun toString(): String = "Ifconf(ifcLen=$ifcLen, ifcIfcu=$ifcIfcu)"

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
