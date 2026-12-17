@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.S32
import io.github.kotlinmania.libc.unix.linuxlike.linux.U16
import io.github.kotlinmania.libc.unix.linuxlike.linux.U32
import io.github.kotlinmania.libc.unix.linuxlike.linux.U8
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Msghdr
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.S64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.U64
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// intentionally not public, only used for fdSet
// https://github.com/search?q=repo%3Atorvalds%2Flinux+%22%23define+_IOC_NONE%22&type=code
// LFS64 extensions
//
// * musl and Emscripten has 64-bit versions only so aliases the LFS64 symbols to the standard ones
// * ulibc doesn't have preadv64/pwritev64
// The statx syscall, available on some libcs.
public open class InAddr(
    public var sAddr: InAddrT,
) {
    public open fun clone(): InAddr = InAddr(sAddr)

    override fun toString(): String = "in_addr { s_addr: $sAddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InAddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InAddr",
                    fields =
                        listOf(
                            FieldSpec("sAddr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InAddr(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.sAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InAddr> = TYPE_LAYOUT
    }
}

public open class IpMreq(
    public var imrMultiaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreq = IpMreq(imrMultiaddr.clone(), imrInterface.clone())

    override fun toString(): String = "ip_mreq { imr_multiaddr: $imrMultiaddr, imr_interface: $imrInterface }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreq",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreq(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreq> = TYPE_LAYOUT
    }
}

public open class IpMreqn(
    public var imrMultiaddr: InAddr,
    public var imrAddress: InAddr,
    public var imrIfindex: CInt,
) {
    public open fun clone(): IpMreqn = IpMreqn(imrMultiaddr.clone(), imrAddress.clone(), imrIfindex)

    override fun toString(): String = "ip_mreqn { imr_multiaddr: $imrMultiaddr, imr_address: $imrAddress, imr_ifindex: $imrIfindex }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreqn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreqn",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrAddress", 4L, 4L),
                            FieldSpec("imrIfindex", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreqn(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrAddress)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.imrIfindex)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreqn> = TYPE_LAYOUT
    }
}

public open class IpMreqSource(
    public var imrMultiaddr: InAddr,
    public var imrInterface: InAddr,
    public var imrSourceaddr: InAddr,
) {
    public open fun clone(): IpMreqSource = IpMreqSource(imrMultiaddr.clone(), imrInterface.clone(), imrSourceaddr.clone())

    override fun toString(): String = "ip_mreq_source { imr_multiaddr: $imrMultiaddr, imr_interface: $imrInterface, imr_sourceaddr: $imrSourceaddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreqSource> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreqSource",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
                            FieldSpec("imrSourceaddr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreqSource(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (InAddr.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrInterface)
                    (InAddr.typeLayout()).writeNative(addr + 8L, value.imrSourceaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreqSource> = TYPE_LAYOUT
    }
}

public open class Sockaddr(
    public var saFamily: SaFamilyT,
    public var saData: MutableList<CChar>,
) {
    public open fun clone(): Sockaddr = Sockaddr(saFamily, saData.toMutableList())

    override fun toString(): String = "sockaddr { sa_family: $saFamily, sa_data: $saData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saFamily", 2L, 2L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.saFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr.clone(), sinZero.copyOf())

    override fun toString(): String = "sockaddr_in { sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: ${sinZero.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinFamily", 2L, 2L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class SockaddrIn6(
    public var sin6Family: SaFamilyT,
    public var sin6Port: InPortT,
    public var sin6Flowinfo: UInt,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Family, sin6Port, sin6Flowinfo, sin6Addr.clone(), sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId }"

    public companion object
}

// The order of the `aiAddr` field in this struct is crucial
// for converting between the Rust and C types.
public open class Addrinfo internal constructor(
    public var aiFlags: CInt,
    public var aiFamily: CInt,
    public var aiSocktype: CInt,
    public var aiProtocol: CInt,
    public var aiAddrlen: SocklenT,
    aiAddrCtorArg: MutPtr,
    aiCanonnameCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
) {
    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiAddr, aiCanonname, aiNext)

    override fun toString(): String = "addrinfo { ai_flags: $aiFlags, ai_family: $aiFamily, ai_socktype: $aiSocktype, ai_protocol: $aiProtocol, ai_addrlen: $aiAddrlen, ai_addr: $aiAddr, ai_canonname: $aiCanonname, ai_next: $aiNext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Addrinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Addrinfo",
                    fields =
                        listOf(
                            FieldSpec("aiFlags", 4L, 4L),
                            FieldSpec("aiFamily", 4L, 4L),
                            FieldSpec("aiSocktype", 4L, 4L),
                            FieldSpec("aiProtocol", 4L, 4L),
                            FieldSpec("aiAddrlen", 4L, 4L),
                            FieldSpec("aiAddr", 8L, 8L),
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Addrinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.aiAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.aiNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: CInt,
            aiFamily: CInt,
            aiSocktype: CInt,
            aiProtocol: CInt,
            aiAddrlen: SocklenT,
            aiAddr: MutPtr,
            aiCanonname: MutPtr,
            aiNext: MutPtr,
        ): Addrinfo =
            Addrinfo(
                aiFlags = aiFlags,
                aiFamily = aiFamily,
                aiSocktype = aiSocktype,
                aiProtocol = aiProtocol,
                aiAddrlen = aiAddrlen,
                aiAddrCtorArg = aiAddr,
                aiCanonnameCtorArg = aiCanonname,
                aiNextCtorArg = aiNext,
            )
    }
}

public open class SockaddrLl(
    public var sllFamily: CUshort,
    public var sllProtocol: CUshort,
    public var sllIfindex: CInt,
    public var sllHatype: CUshort,
    public var sllPkttype: CUchar,
    public var sllHalen: CUchar,
    public var sllAddr: MutableList<CUchar>,
) {
    public open fun clone(): SockaddrLl = SockaddrLl(sllFamily, sllProtocol, sllIfindex, sllHatype, sllPkttype, sllHalen, sllAddr.toMutableList())

    override fun toString(): String = "sockaddr_ll { sll_family: $sllFamily, sll_protocol: $sllProtocol, sll_ifindex: $sllIfindex, sll_hatype: $sllHatype, sll_pkttype: $sllPkttype, sll_halen: $sllHalen, sll_addr: $sllAddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrLl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrLl",
                    fields =
                        listOf(
                            FieldSpec("sllFamily", 2L, 2L),
                            FieldSpec("sllProtocol", 2L, 2L),
                            FieldSpec("sllIfindex", 4L, 4L),
                            FieldSpec("sllHatype", 2L, 2L),
                            FieldSpec("sllPkttype", 1L, 1L),
                            FieldSpec("sllHalen", 1L, 1L),
                            FieldSpec("sllAddr", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrLl(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 10L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 11L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 8)).readNative(addr + 12L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.sllFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.sllProtocol)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.sllIfindex)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 8L, value.sllHatype)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 10L, value.sllPkttype)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 11L, value.sllHalen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 8)).writeNative(addr + 12L, value.sllAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrLl> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var fdsBits: MutableList<CUlong>,
) {
    public open fun clone(): FdSet = FdSet(fdsBits.toMutableList())

    override fun toString(): String = "fd_set { fds_bits: $fdsBits }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("fdsBits", ((FD_SETSIZE / ULONG_SIZE).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, (FD_SETSIZE / ULONG_SIZE).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdsBits")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, (FD_SETSIZE / ULONG_SIZE).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fdsBits"), value.fdsBits)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class Tm internal constructor(
    public var tmSec: CInt,
    public var tmMin: CInt,
    public var tmHour: CInt,
    public var tmMday: CInt,
    public var tmMon: CInt,
    public var tmYear: CInt,
    public var tmWday: CInt,
    public var tmYday: CInt,
    public var tmIsdst: CInt,
    public var tmGmtoff: CLong,
    tmZoneCtorArg: ConstPtr,
) {
    public var tmZone: ConstPtr = tmZoneCtorArg
        internal set

    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst, tmGmtoff, tmZone)

    override fun toString(): String = "tm { tm_sec: $tmSec, tm_min: $tmMin, tm_hour: $tmHour, tm_mday: $tmMday, tm_mon: $tmMon, tm_year: $tmYear, tm_wday: $tmWday, tm_yday: $tmYday, tm_isdst: $tmIsdst, tm_gmtoff: $tmGmtoff, tm_zone: $tmZone }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tm",
                    fields =
                        listOf(
                            FieldSpec("tmSec", 4L, 4L),
                            FieldSpec("tmMin", 4L, 4L),
                            FieldSpec("tmHour", 4L, 4L),
                            FieldSpec("tmMday", 4L, 4L),
                            FieldSpec("tmMon", 4L, 4L),
                            FieldSpec("tmYear", 4L, 4L),
                            FieldSpec("tmWday", 4L, 4L),
                            FieldSpec("tmYday", 4L, 4L),
                            FieldSpec("tmIsdst", 4L, 4L),
                            FieldSpec("tmGmtoff", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmZone", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tm(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmGmtoff")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.tmSec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.tmMin)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.tmHour)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.tmMday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.tmMon)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.tmYear)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.tmWday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.tmYday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.tmIsdst)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmGmtoff"), value.tmGmtoff)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone"), value.tmZone)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT

        public operator fun invoke(
            tmSec: CInt,
            tmMin: CInt,
            tmHour: CInt,
            tmMday: CInt,
            tmMon: CInt,
            tmYear: CInt,
            tmWday: CInt,
            tmYday: CInt,
            tmIsdst: CInt,
            tmGmtoff: CLong,
            tmZone: ConstPtr,
        ): Tm =
            Tm(
                tmSec = tmSec,
                tmMin = tmMin,
                tmHour = tmHour,
                tmMday = tmMday,
                tmMon = tmMon,
                tmYear = tmYear,
                tmWday = tmWday,
                tmYday = tmYday,
                tmIsdst = tmIsdst,
                tmGmtoff = tmGmtoff,
                tmZoneCtorArg = tmZone,
            )
    }
}

public open class SchedParam(
    public var schedPriority: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority)

    override fun toString(): String = "sched_param { sched_priority: $schedPriority }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.schedPriority)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT
    }
}

public open class DlInfo internal constructor(
    dliFnameCtorArg: ConstPtr,
    dliFbaseCtorArg: MutPtr,
    dliSnameCtorArg: ConstPtr,
    dliSaddrCtorArg: MutPtr,
) {
    public var dliFname: ConstPtr = dliFnameCtorArg
        internal set

    public var dliFbase: MutPtr = dliFbaseCtorArg
        internal set

    public var dliSname: ConstPtr = dliSnameCtorArg
        internal set

    public var dliSaddr: MutPtr = dliSaddrCtorArg
        internal set

    public open fun clone(): DlInfo = DlInfo(dliFname, dliFbase, dliSname, dliSaddr)

    override fun toString(): String = "Dl_info { dli_fname: $dliFname, dli_fbase: $dliFbase, dli_sname: $dliSname, dli_saddr: $dliSaddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlInfo",
                    fields =
                        listOf(
                            FieldSpec("dliFname", 8L, 8L),
                            FieldSpec("dliFbase", 8L, 8L),
                            FieldSpec("dliSname", 8L, 8L),
                            FieldSpec("dliSaddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlInfo(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.dliFname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.dliFbase)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dliSname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.dliSaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dliFname: ConstPtr,
            dliFbase: MutPtr,
            dliSname: ConstPtr,
            dliSaddr: MutPtr,
        ): DlInfo =
            DlInfo(
                dliFnameCtorArg = dliFname,
                dliFbaseCtorArg = dliFbase,
                dliSnameCtorArg = dliSname,
                dliSaddrCtorArg = dliSaddr,
            )
    }
}

public open class Lconv internal constructor(
    decimalPointCtorArg: MutPtr,
    thousandsSepCtorArg: MutPtr,
    groupingCtorArg: MutPtr,
    intCurrSymbolCtorArg: MutPtr,
    currencySymbolCtorArg: MutPtr,
    monDecimalPointCtorArg: MutPtr,
    monThousandsSepCtorArg: MutPtr,
    monGroupingCtorArg: MutPtr,
    positiveSignCtorArg: MutPtr,
    negativeSignCtorArg: MutPtr,
    public var intFracDigits: CChar,
    public var fracDigits: CChar,
    public var pCsPrecedes: CChar,
    public var pSepBySpace: CChar,
    public var nCsPrecedes: CChar,
    public var nSepBySpace: CChar,
    public var pSignPosn: CChar,
    public var nSignPosn: CChar,
    public var intPCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
    public var intNCsPrecedes: CChar,
    public var intNSepBySpace: CChar,
    public var intPSignPosn: CChar,
    public var intNSignPosn: CChar,
) {
    public var decimalPoint: MutPtr = decimalPointCtorArg
        internal set

    public var thousandsSep: MutPtr = thousandsSepCtorArg
        internal set

    public var grouping: MutPtr = groupingCtorArg
        internal set

    public var intCurrSymbol: MutPtr = intCurrSymbolCtorArg
        internal set

    public var currencySymbol: MutPtr = currencySymbolCtorArg
        internal set

    public var monDecimalPoint: MutPtr = monDecimalPointCtorArg
        internal set

    public var monThousandsSep: MutPtr = monThousandsSepCtorArg
        internal set

    public var monGrouping: MutPtr = monGroupingCtorArg
        internal set

    public var positiveSign: MutPtr = positiveSignCtorArg
        internal set

    public var negativeSign: MutPtr = negativeSignCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intPCsPrecedes, intPSepBySpace, intNCsPrecedes, intNSepBySpace, intPSignPosn, intNSignPosn)

    override fun toString(): String = "lconv { decimal_point: $decimalPoint, thousands_sep: $thousandsSep, grouping: $grouping, int_curr_symbol: $intCurrSymbol, currency_symbol: $currencySymbol, mon_decimal_point: $monDecimalPoint, mon_thousands_sep: $monThousandsSep, mon_grouping: $monGrouping, positive_sign: $positiveSign, negative_sign: $negativeSign, int_frac_digits: $intFracDigits, frac_digits: $fracDigits, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, p_sign_posn: $pSignPosn, n_sign_posn: $nSignPosn, int_p_cs_precedes: $intPCsPrecedes, int_p_sep_by_space: $intPSepBySpace, int_n_cs_precedes: $intNCsPrecedes, int_n_sep_by_space: $intNSepBySpace, int_p_sign_posn: $intPSignPosn, int_n_sign_posn: $intNSignPosn }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lconv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lconv",
                    fields =
                        listOf(
                            FieldSpec("decimalPoint", 8L, 8L),
                            FieldSpec("thousandsSep", 8L, 8L),
                            FieldSpec("grouping", 8L, 8L),
                            FieldSpec("intCurrSymbol", 8L, 8L),
                            FieldSpec("currencySymbol", 8L, 8L),
                            FieldSpec("monDecimalPoint", 8L, 8L),
                            FieldSpec("monThousandsSep", 8L, 8L),
                            FieldSpec("monGrouping", 8L, 8L),
                            FieldSpec("positiveSign", 8L, 8L),
                            FieldSpec("negativeSign", 8L, 8L),
                            FieldSpec("intFracDigits", 1L, 1L),
                            FieldSpec("fracDigits", 1L, 1L),
                            FieldSpec("pCsPrecedes", 1L, 1L),
                            FieldSpec("pSepBySpace", 1L, 1L),
                            FieldSpec("nCsPrecedes", 1L, 1L),
                            FieldSpec("nSepBySpace", 1L, 1L),
                            FieldSpec("pSignPosn", 1L, 1L),
                            FieldSpec("nSignPosn", 1L, 1L),
                            FieldSpec("intPCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intNSepBySpace", 1L, 1L),
                            FieldSpec("intPSignPosn", 1L, 1L),
                            FieldSpec("intNSignPosn", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lconv(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 64L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 80L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 81L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 82L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 83L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 84L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 85L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 86L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 87L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 88L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 89L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 90L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 91L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 92L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 93L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.decimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.thousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.grouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.intCurrSymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.currencySymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.monDecimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.monThousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.monGrouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 64L, value.positiveSign)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 72L, value.negativeSign)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 80L, value.intFracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 81L, value.fracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 82L, value.pCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 83L, value.pSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 84L, value.nCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 85L, value.nSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 86L, value.pSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 87L, value.nSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 88L, value.intPCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 89L, value.intPSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 90L, value.intNCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 91L, value.intNSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 92L, value.intPSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 93L, value.intNSignPosn)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lconv> = TYPE_LAYOUT

        public operator fun invoke(
            decimalPoint: MutPtr,
            thousandsSep: MutPtr,
            grouping: MutPtr,
            intCurrSymbol: MutPtr,
            currencySymbol: MutPtr,
            monDecimalPoint: MutPtr,
            monThousandsSep: MutPtr,
            monGrouping: MutPtr,
            positiveSign: MutPtr,
            negativeSign: MutPtr,
            intFracDigits: CChar,
            fracDigits: CChar,
            pCsPrecedes: CChar,
            pSepBySpace: CChar,
            nCsPrecedes: CChar,
            nSepBySpace: CChar,
            pSignPosn: CChar,
            nSignPosn: CChar,
            intPCsPrecedes: CChar,
            intPSepBySpace: CChar,
            intNCsPrecedes: CChar,
            intNSepBySpace: CChar,
            intPSignPosn: CChar,
            intNSignPosn: CChar,
        ): Lconv =
            Lconv(
                decimalPointCtorArg = decimalPoint,
                thousandsSepCtorArg = thousandsSep,
                groupingCtorArg = grouping,
                intCurrSymbolCtorArg = intCurrSymbol,
                currencySymbolCtorArg = currencySymbol,
                monDecimalPointCtorArg = monDecimalPoint,
                monThousandsSepCtorArg = monThousandsSep,
                monGroupingCtorArg = monGrouping,
                positiveSignCtorArg = positiveSign,
                negativeSignCtorArg = negativeSign,
                intFracDigits = intFracDigits,
                fracDigits = fracDigits,
                pCsPrecedes = pCsPrecedes,
                pSepBySpace = pSepBySpace,
                nCsPrecedes = nCsPrecedes,
                nSepBySpace = nSepBySpace,
                pSignPosn = pSignPosn,
                nSignPosn = nSignPosn,
                intPCsPrecedes = intPCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intNCsPrecedes = intNCsPrecedes,
                intNSepBySpace = intNSepBySpace,
                intPSignPosn = intPSignPosn,
                intNSignPosn = intNSignPosn,
            )
    }
}

public open class InPktinfo(
    public var ipiIfindex: CInt,
    public var ipiSpecDst: InAddr,
    public var ipiAddr: InAddr,
) {
    public open fun clone(): InPktinfo = InPktinfo(ipiIfindex, ipiSpecDst.clone(), ipiAddr.clone())

    override fun toString(): String = "in_pktinfo { ipi_ifindex: $ipiIfindex, ipi_spec_dst: $ipiSpecDst, ipi_addr: $ipiAddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InPktinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InPktinfo",
                    fields =
                        listOf(
                            FieldSpec("ipiIfindex", 4L, 4L),
                            FieldSpec("ipiSpecDst", 4L, 4L),
                            FieldSpec("ipiAddr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InPktinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (InAddr.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.ipiIfindex)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.ipiSpecDst)
                    (InAddr.typeLayout()).writeNative(addr + 8L, value.ipiAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InPktinfo> = TYPE_LAYOUT
    }
}

public open class Ifaddrs internal constructor(
    ifaNextCtorArg: MutPtr,
    ifaNameCtorArg: MutPtr,
    public var ifaFlags: CUint,
    ifaAddrCtorArg: MutPtr,
    ifaNetmaskCtorArg: MutPtr,
    ifaIfuCtorArg: MutPtr,
    ifaDataCtorArg: MutPtr,
) {
    public var ifaNext: MutPtr = ifaNextCtorArg
        internal set

    public var ifaName: MutPtr = ifaNameCtorArg
        internal set

    public var ifaAddr: MutPtr = ifaAddrCtorArg
        internal set

    public var ifaNetmask: MutPtr = ifaNetmaskCtorArg
        internal set

    public var ifaIfu: MutPtr = ifaIfuCtorArg
        internal set

    // Note(union) This should be a union
    public var ifaData: MutPtr = ifaDataCtorArg
        internal set

    public open fun clone(): Ifaddrs = Ifaddrs(ifaNext, ifaName, ifaFlags, ifaAddr, ifaNetmask, ifaIfu, ifaData)

    override fun toString(): String = "ifaddrs { ifa_next: $ifaNext, ifa_name: $ifaName, ifa_flags: $ifaFlags, ifa_addr: $ifaAddr, ifa_netmask: $ifaNetmask, ifa_ifu: $ifaIfu, ifa_data: $ifaData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifaddrs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifaddrs",
                    fields =
                        listOf(
                            FieldSpec("ifaNext", 8L, 8L),
                            FieldSpec("ifaName", 8L, 8L),
                            FieldSpec("ifaFlags", 4L, 4L),
                            FieldSpec("ifaAddr", 8L, 8L),
                            FieldSpec("ifaNetmask", 8L, 8L),
                            FieldSpec("ifaIfu", 8L, 8L),
                            FieldSpec("ifaData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifaddrs(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ifaNext)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ifaName)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.ifaFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.ifaAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.ifaNetmask)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.ifaIfu)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.ifaData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifaddrs> = TYPE_LAYOUT

        public operator fun invoke(
            ifaNext: MutPtr,
            ifaName: MutPtr,
            ifaFlags: CUint,
            ifaAddr: MutPtr,
            ifaNetmask: MutPtr,
            ifaIfu: MutPtr,
            ifaData: MutPtr,
        ): Ifaddrs =
            Ifaddrs(
                ifaNextCtorArg = ifaNext,
                ifaNameCtorArg = ifaName,
                ifaFlags = ifaFlags,
                ifaAddrCtorArg = ifaAddr,
                ifaNetmaskCtorArg = ifaNetmask,
                ifaIfuCtorArg = ifaIfu,
                ifaDataCtorArg = ifaData,
            )
    }
}

public open class In6Rtmsg(
    public var rtmsgDst: In6Addr,
    public var rtmsgSrc: In6Addr,
    public var rtmsgGateway: In6Addr,
    public var rtmsgType: UInt,
    public var rtmsgDstLen: UShort,
    public var rtmsgSrcLen: UShort,
    public var rtmsgMetric: UInt,
    public var rtmsgInfo: CUlong,
    public var rtmsgFlags: UInt,
    public var rtmsgIfindex: CInt,
) {
    public open fun clone(): In6Rtmsg = In6Rtmsg(rtmsgDst.clone(), rtmsgSrc.clone(), rtmsgGateway.clone(), rtmsgType, rtmsgDstLen, rtmsgSrcLen, rtmsgMetric, rtmsgInfo, rtmsgFlags, rtmsgIfindex)

    override fun toString(): String = "in6_rtmsg { rtmsg_dst: $rtmsgDst, rtmsg_src: $rtmsgSrc, rtmsg_gateway: $rtmsgGateway, rtmsg_type: $rtmsgType, rtmsg_dst_len: $rtmsgDstLen, rtmsg_src_len: $rtmsgSrcLen, rtmsg_metric: $rtmsgMetric, rtmsg_info: $rtmsgInfo, rtmsg_flags: $rtmsgFlags, rtmsg_ifindex: $rtmsgIfindex }"

    public companion object
}

public open class Arpreq(
    public var arpPa: Sockaddr,
    public var arpHa: Sockaddr,
    public var arpFlags: CInt,
    public var arpNetmask: Sockaddr,
    public var arpDev: MutableList<CChar>,
) {
    public open fun clone(): Arpreq = Arpreq(arpPa.clone(), arpHa.clone(), arpFlags, arpNetmask.clone(), arpDev.toMutableList())

    override fun toString(): String = "arpreq { arp_pa: $arpPa, arp_ha: $arpHa, arp_flags: $arpFlags, arp_netmask: $arpNetmask, arp_dev: $arpDev }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Arpreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Arpreq",
                    fields =
                        listOf(
                            FieldSpec("arpPa", 16L, 2L),
                            FieldSpec("arpHa", 16L, 2L),
                            FieldSpec("arpFlags", 4L, 4L),
                            FieldSpec("arpNetmask", 16L, 2L),
                            FieldSpec("arpDev", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Arpreq(
                        (Sockaddr.typeLayout()).readNative(addr),
                        (Sockaddr.typeLayout()).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (Sockaddr.typeLayout()).readNative(addr + 36L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + 52L).toMutableList(),
                    )
                },
                { addr, value ->
                    (Sockaddr.typeLayout()).writeNative(addr, value.arpPa)
                    (Sockaddr.typeLayout()).writeNative(addr + 16L, value.arpHa)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.arpFlags)
                    (Sockaddr.typeLayout()).writeNative(addr + 36L, value.arpNetmask)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + 52L, value.arpDev)
                },
            )

        public fun typeLayout(): StructTypeLayout<Arpreq> = TYPE_LAYOUT
    }
}

public open class ArpreqOld(
    public var arpPa: Sockaddr,
    public var arpHa: Sockaddr,
    public var arpFlags: CInt,
    public var arpNetmask: Sockaddr,
) {
    public open fun clone(): ArpreqOld = ArpreqOld(arpPa.clone(), arpHa.clone(), arpFlags, arpNetmask.clone())

    override fun toString(): String = "arpreq_old { arp_pa: $arpPa, arp_ha: $arpHa, arp_flags: $arpFlags, arp_netmask: $arpNetmask }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ArpreqOld> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ArpreqOld",
                    fields =
                        listOf(
                            FieldSpec("arpPa", 16L, 2L),
                            FieldSpec("arpHa", 16L, 2L),
                            FieldSpec("arpFlags", 4L, 4L),
                            FieldSpec("arpNetmask", 16L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ArpreqOld(
                        (Sockaddr.typeLayout()).readNative(addr),
                        (Sockaddr.typeLayout()).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (Sockaddr.typeLayout()).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (Sockaddr.typeLayout()).writeNative(addr, value.arpPa)
                    (Sockaddr.typeLayout()).writeNative(addr + 16L, value.arpHa)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.arpFlags)
                    (Sockaddr.typeLayout()).writeNative(addr + 36L, value.arpNetmask)
                },
            )

        public fun typeLayout(): StructTypeLayout<ArpreqOld> = TYPE_LAYOUT
    }
}

public open class Arphdr(
    public var arHrd: UShort,
    public var arPro: UShort,
    public var arHln: UByte,
    public var arPln: UByte,
    public var arOp: UShort,
) {
    public open fun clone(): Arphdr = Arphdr(arHrd, arPro, arHln, arPln, arOp)

    override fun toString(): String = "arphdr { ar_hrd: $arHrd, ar_pro: $arPro, ar_hln: $arHln, ar_pln: $arPln, ar_op: $arOp }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Arphdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Arphdr",
                    fields =
                        listOf(
                            FieldSpec("arHrd", 2L, 2L),
                            FieldSpec("arPro", 2L, 2L),
                            FieldSpec("arHln", 1L, 1L),
                            FieldSpec("arPln", 1L, 1L),
                            FieldSpec("arOp", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Arphdr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.arHrd)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.arPro)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.arHln)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.arPln)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.arOp)
                },
            )

        public fun typeLayout(): StructTypeLayout<Arphdr> = TYPE_LAYOUT
    }
}

public open class Mmsghdr(
    public var msgHdr: Msghdr,
    public var msgLen: CUint,
) {
    public open fun clone(): Mmsghdr = Mmsghdr(msgHdr.clone(), msgLen)

    override fun toString(): String = "mmsghdr { msg_hdr: $msgHdr, msg_len: $msgLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mmsghdr",
                    fields =
                        listOf(
                            FieldSpec("msgHdr", Msghdr.typeLayout().sizeBytes, Msghdr.typeLayout().alignBytes),
                            FieldSpec("msgLen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mmsghdr(
                        (Msghdr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgHdr")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLen")),
                    )
                },
                { addr, value ->
                    (Msghdr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgHdr"), value.msgHdr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLen"), value.msgLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mmsghdr> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunFamily: SaFamilyT,
    public var sunPath: MutableList<CChar>,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunFamily, sunPath.toMutableList())

    override fun toString(): String = "sockaddr_un { sun_family: $sunFamily, sun_path: $sunPath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrUn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrUn",
                    fields =
                        listOf(
                            FieldSpec("sunFamily", 2L, 2L),
                            FieldSpec("sunPath", 108L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sunFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).writeNative(addr + 2L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssFamily: SaFamilyT,
    public var ssPad2: UByteArray,
    public var ssAlign: SizeT,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssPad2.copyOf(), ssAlign)

    override fun toString(): String = "sockaddr_storage { ss_family: $ssFamily, __ss_pad2: ${ssPad2.asList()}, __ss_align: $ssAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssPad2", ((128u.toUsize() - 2u.toUsize() - 8u.toUsize()).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("ssAlign", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray((128u.toUsize() - 2u.toUsize() - 8u.toUsize()).toIndex())).readNative(addr + 2L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray((128u.toUsize() - 2u.toUsize() - 8u.toUsize()).toIndex())).writeNative(addr + 2L, value.ssPad2)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign"), value.ssAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class Utsname(
    public var sysname: MutableList<CChar>,
    public var nodename: MutableList<CChar>,
    public var release: MutableList<CChar>,
    public var version: MutableList<CChar>,
    public var machine: MutableList<CChar>,
    public var domainname: MutableList<CChar>,
) {
    public open fun clone(): Utsname = Utsname(sysname.toMutableList(), nodename.toMutableList(), release.toMutableList(), version.toMutableList(), machine.toMutableList(), domainname.toMutableList())

    override fun toString(): String = "utsname { sysname: $sysname, nodename: $nodename, release: $release, version: $version, machine: $machine, domainname: $domainname }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utsname",
                    fields =
                        listOf(
                            FieldSpec("sysname", 65L, 1L),
                            FieldSpec("nodename", 65L, 1L),
                            FieldSpec("release", 65L, 1L),
                            FieldSpec("version", 65L, 1L),
                            FieldSpec("machine", 65L, 1L),
                            FieldSpec("domainname", 65L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 65L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 130L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 195L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 260L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).readNative(addr + 325L).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr, value.sysname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 65L, value.nodename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 130L, value.release)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 195L, value.version)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 260L, value.machine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 65)).writeNative(addr + 325L, value.domainname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

public open class IfNameindex internal constructor(
    public var ifIndex: CUint,
    ifNameCtorArg: MutPtr,
) {
    public var ifName: MutPtr = ifNameCtorArg
        internal set

    public open fun clone(): IfNameindex = IfNameindex(ifIndex, ifName)

    override fun toString(): String = "if_nameindex { if_index: $ifIndex, if_name: $ifName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfNameindex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfNameindex",
                    fields =
                        listOf(
                            FieldSpec("ifIndex", 4L, 4L),
                            FieldSpec("ifName", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfNameindex(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.ifIndex)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ifName)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfNameindex> = TYPE_LAYOUT

        public operator fun invoke(
            ifIndex: CUint,
            ifName: MutPtr,
        ): IfNameindex =
            IfNameindex(
                ifIndex = ifIndex,
                ifNameCtorArg = ifName,
            )
    }
}

public open class FileCloneRange(
    public var srcFd: S64,
    public var srcOffset: U64,
    public var srcLength: U64,
    public var destOffset: U64,
) {
    public open fun clone(): FileCloneRange = FileCloneRange(srcFd, srcOffset, srcLength, destOffset)

    override fun toString(): String = "file_clone_range { src_fd: $srcFd, src_offset: $srcOffset, src_length: $srcLength, dest_offset: $destOffset }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FileCloneRange> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FileCloneRange",
                    fields =
                        listOf(
                            FieldSpec("srcFd", 8L, 8L),
                            FieldSpec("srcOffset", 8L, 8L),
                            FieldSpec("srcLength", 8L, 8L),
                            FieldSpec("destOffset", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FileCloneRange(
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.srcFd)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.srcOffset)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 16L, value.srcLength)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 24L, value.destOffset)
                },
            )

        public fun typeLayout(): StructTypeLayout<FileCloneRange> = TYPE_LAYOUT
    }
}

// linux/filter.h
public open class SockFilter(
    public var code: U16,
    public var jt: U8,
    public var jf: U8,
    public var k: U32,
) {
    public open fun clone(): SockFilter = SockFilter(code, jt, jf, k)

    override fun toString(): String = "sock_filter { code: $code, jt: $jt, jf: $jf, k: $k }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockFilter> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockFilter",
                    fields =
                        listOf(
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("jt", 1L, 1L),
                            FieldSpec("jf", 1L, 1L),
                            FieldSpec("k", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockFilter(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.code)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.jt)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.jf)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.k)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockFilter> = TYPE_LAYOUT
    }
}

public open class SockFprog internal constructor(
    public var len: CUshort,
    filterCtorArg: MutPtr,
) {
    public var filter: MutPtr = filterCtorArg
        internal set

    public open fun clone(): SockFprog = SockFprog(len, filter)

    override fun toString(): String = "sock_fprog { len: $len, filter: $filter }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockFprog> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockFprog",
                    fields =
                        listOf(
                            FieldSpec("len", 2L, 2L),
                            FieldSpec("filter", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockFprog(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.len)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.filter)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockFprog> = TYPE_LAYOUT

        public operator fun invoke(
            len: CUshort,
            filter: MutPtr,
        ): SockFprog =
            SockFprog(
                len = len,
                filterCtorArg = filter,
            )
    }
}

public open class Statx(
    public var stxMask: U32,
    public var stxBlksize: U32,
    public var stxAttributes: U64,
    public var stxNlink: U32,
    public var stxUid: U32,
    public var stxGid: U32,
    public var stxMode: U16,
    public var statxPad1: MutableList<U16>,
    public var stxIno: U64,
    public var stxSize: U64,
    public var stxBlocks: U64,
    public var stxAttributesMask: U64,
    public var stxAtime: StatxTimestamp,
    public var stxBtime: StatxTimestamp,
    public var stxCtime: StatxTimestamp,
    public var stxMtime: StatxTimestamp,
    public var stxRdevMajor: U32,
    public var stxRdevMinor: U32,
    public var stxDevMajor: U32,
    public var stxDevMinor: U32,
    public var stxMntId: U64,
    public var stxDioMemAlign: U32,
    public var stxDioOffsetAlign: U32,
    public var statxPad3: MutableList<U64>,
) {
    public open fun clone(): Statx = Statx(stxMask, stxBlksize, stxAttributes, stxNlink, stxUid, stxGid, stxMode, statxPad1.toMutableList(), stxIno, stxSize, stxBlocks, stxAttributesMask, stxAtime.clone(), stxBtime.clone(), stxCtime.clone(), stxMtime.clone(), stxRdevMajor, stxRdevMinor, stxDevMajor, stxDevMinor, stxMntId, stxDioMemAlign, stxDioOffsetAlign, statxPad3.toMutableList())

    override fun toString(): String = "statx { stx_mask: $stxMask, stx_blksize: $stxBlksize, stx_attributes: $stxAttributes, stx_nlink: $stxNlink, stx_uid: $stxUid, stx_gid: $stxGid, stx_mode: $stxMode, __statx_pad1: $statxPad1, stx_ino: $stxIno, stx_size: $stxSize, stx_blocks: $stxBlocks, stx_attributes_mask: $stxAttributesMask, stx_atime: $stxAtime, stx_btime: $stxBtime, stx_ctime: $stxCtime, stx_mtime: $stxMtime, stx_rdev_major: $stxRdevMajor, stx_rdev_minor: $stxRdevMinor, stx_dev_major: $stxDevMajor, stx_dev_minor: $stxDevMinor, stx_mnt_id: $stxMntId, stx_dio_mem_align: $stxDioMemAlign, stx_dio_offset_align: $stxDioOffsetAlign, __statx_pad3: $statxPad3 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statx",
                    fields =
                        listOf(
                            FieldSpec("stxMask", 4L, 4L),
                            FieldSpec("stxBlksize", 4L, 4L),
                            FieldSpec("stxAttributes", 8L, 8L),
                            FieldSpec("stxNlink", 4L, 4L),
                            FieldSpec("stxUid", 4L, 4L),
                            FieldSpec("stxGid", 4L, 4L),
                            FieldSpec("stxMode", 2L, 2L),
                            FieldSpec("statxPad1", 2L, 2L),
                            FieldSpec("stxIno", 8L, 8L),
                            FieldSpec("stxSize", 8L, 8L),
                            FieldSpec("stxBlocks", 8L, 8L),
                            FieldSpec("stxAttributesMask", 8L, 8L),
                            FieldSpec("stxAtime", 16L, 8L),
                            FieldSpec("stxBtime", 16L, 8L),
                            FieldSpec("stxCtime", 16L, 8L),
                            FieldSpec("stxMtime", 16L, 8L),
                            FieldSpec("stxRdevMajor", 4L, 4L),
                            FieldSpec("stxRdevMinor", 4L, 4L),
                            FieldSpec("stxDevMajor", 4L, 4L),
                            FieldSpec("stxDevMinor", 4L, 4L),
                            FieldSpec("stxMntId", 8L, 8L),
                            FieldSpec("stxDioMemAlign", 4L, 4L),
                            FieldSpec("stxDioOffsetAlign", 4L, 4L),
                            FieldSpec("statxPad3", 96L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statx(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 28L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_USHORT, 1)).readNative(addr + 30L).toMutableList(),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 40L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 48L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 56L),
                        (StatxTimestamp.typeLayout()).readNative(addr + 64L),
                        (StatxTimestamp.typeLayout()).readNative(addr + 80L),
                        (StatxTimestamp.typeLayout()).readNative(addr + 96L),
                        (StatxTimestamp.typeLayout()).readNative(addr + 112L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 128L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 132L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 136L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 140L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 144L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 152L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 156L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 12)).readNative(addr + 160L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.stxMask)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.stxBlksize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.stxAttributes)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.stxNlink)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.stxUid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 24L, value.stxGid)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 28L, value.stxMode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_USHORT, 1)).writeNative(addr + 30L, value.statxPad1)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.stxIno)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 40L, value.stxSize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 48L, value.stxBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 56L, value.stxAttributesMask)
                    (StatxTimestamp.typeLayout()).writeNative(addr + 64L, value.stxAtime)
                    (StatxTimestamp.typeLayout()).writeNative(addr + 80L, value.stxBtime)
                    (StatxTimestamp.typeLayout()).writeNative(addr + 96L, value.stxCtime)
                    (StatxTimestamp.typeLayout()).writeNative(addr + 112L, value.stxMtime)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 128L, value.stxRdevMajor)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 132L, value.stxRdevMinor)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 136L, value.stxDevMajor)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 140L, value.stxDevMinor)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 144L, value.stxMntId)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 152L, value.stxDioMemAlign)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 156L, value.stxDioOffsetAlign)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 12)).writeNative(addr + 160L, value.statxPad3)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statx> = TYPE_LAYOUT
    }
}

public open class StatxTimestamp(
    public var tvSec: S64,
    public var tvNsec: U32,
    public var statxTimestampPad1: MutableList<S32>,
) {
    public open fun clone(): StatxTimestamp = StatxTimestamp(tvSec, tvNsec, statxTimestampPad1.toMutableList())

    override fun toString(): String = "statx_timestamp { tv_sec: $tvSec, tv_nsec: $tvNsec, __statx_timestamp_pad1: $statxTimestampPad1 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StatxTimestamp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StatxTimestamp",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 4L, 4L),
                            FieldSpec("statxTimestampPad1", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StatxTimestamp(
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 1)).readNative(addr + 12L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.tvNsec)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 1)).writeNative(addr + 12L, value.statxTimestampPad1)
                },
            )

        public fun typeLayout(): StructTypeLayout<StatxTimestamp> = TYPE_LAYOUT
    }
}

public open class EpollEvent(
    public var events: UInt,
    public var u64: ULong,
) {
    public open fun clone(): EpollEvent = EpollEvent(events, u64)

    override fun toString(): String = "epoll_event { events: $events, u64: $u64 }"

    public open fun eq(other: EpollEvent): Boolean = this.events == other.events && this.u64 == other.u64

    public override fun hashCode(): Int {
        var state = 0
        val events = this.events
        val u64 = this.u64
        state = 31 * state + (events).hashCode()
        state = 31 * state + (u64).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is EpollEvent -> this.eq(other)
            else -> false
        }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<EpollEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "EpollEvent",
                    fields =
                        listOf(
                            FieldSpec("events", 4L, 4L),
                            FieldSpec("u64", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    EpollEvent(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.events)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.u64)
                },
            )

        public fun typeLayout(): StructTypeLayout<EpollEvent> = TYPE_LAYOUT
    }
}

public open class Sigevent(
    public var sigevValue: Sigval,
    public var sigevSigno: CInt,
    public var sigevNotify: CInt,
    // Actually a union.  We only expose sigevNotifyThreadId because it's
    // the most useful member
    public var sigevNotifyThreadId: CInt,
    public var unused1: MutableList<CInt>,
) {
    public open fun clone(): Sigevent = Sigevent(sigevValue.clone(), sigevSigno, sigevNotify, sigevNotifyThreadId, unused1.toMutableList())

    override fun toString(): String = "sigevent { sigev_value: $sigevValue, sigev_signo: $sigevSigno, sigev_notify: $sigevNotify, sigev_notify_thread_id: $sigevNotifyThreadId, __unused1: $unused1 }"

    public open fun eq(other: Sigevent): Boolean = this.sigevValue == other.sigevValue && this.sigevSigno == other.sigevSigno && this.sigevNotify == other.sigevNotify && this.sigevNotifyThreadId == other.sigevNotifyThreadId

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.sigevValue).hashCode()
        state = 31 * state + (this.sigevSigno).hashCode()
        state = 31 * state + (this.sigevNotify).hashCode()
        state = 31 * state + (this.sigevNotifyThreadId).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Sigevent -> this.eq(other)
            else -> false
        }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigevent",
                    fields =
                        listOf(
                            FieldSpec("sigevValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("sigevSigno", 4L, 4L),
                            FieldSpec("sigevNotify", 4L, 4L),
                            FieldSpec("sigevNotifyThreadId", 4L, 4L),
                            FieldSpec("unused1", 44L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigevent(
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevSigno")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotify")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyThreadId")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 11)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")).toMutableList(),
                    )
                },
                { addr, value ->
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue"), value.sigevValue)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevSigno"), value.sigevSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotify"), value.sigevNotify)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyThreadId"), value.sigevNotifyThreadId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 11)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigevent> = TYPE_LAYOUT
    }
}
