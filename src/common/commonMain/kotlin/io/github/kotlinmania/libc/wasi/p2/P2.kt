// port-lint: source wasi/p2.rs
package io.github.kotlinmania.libc.wasi.p2

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.wasi.SizeT
import io.github.kotlinmania.libc.wasi.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias SaFamilyT = CUshort

public typealias InPortT = CUshort

public typealias InAddrT = CUint

public typealias SocklenT = CUint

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
                            FieldSpec("saData", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.saFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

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
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.sAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InAddr> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr.clone())

    override fun toString(): String = "sockaddr_in { sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr }"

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
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.sinFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class In6Addr internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<MutableList<CUchar>> = TransparentTypeLayout<MutableList<CUchar>, List<CUchar>>(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), { it.toMutableList() }, { it }),
) {
    public var s6Addr: MutableList<CUchar>
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(s6Addr: MutableList<CUchar>, fieldLayout: TypeLayout<MutableList<CUchar>> = TransparentTypeLayout<MutableList<CUchar>, List<CUchar>>(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), { it.toMutableList() }, { it })) : this(allocateNativeCell(s6Addr, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(fieldLayout, { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })

    public open fun clone(): In6Addr = In6Addr(s6Addr, fieldLayout)

    public companion object {
        public operator fun invoke(s6Addr: MutableList<CUchar>, fieldLayout: TypeLayout<MutableList<CUchar>> = TransparentTypeLayout<MutableList<CUchar>, List<CUchar>>(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), { it.toMutableList() }, { it })): In6Addr = In6Addr(s6Addr, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<MutableList<CUchar>> = TransparentTypeLayout<MutableList<CUchar>, List<CUchar>>(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), { it.toMutableList() }, { it })): In6Addr = In6Addr(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(AlignedTypeLayout(TransparentTypeLayout<MutableList<CUchar>, List<CUchar>>(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), { it.toMutableList() }, { it }), 4L), { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })
    }
}

public open class SockaddrIn6(
    public var sin6Family: SaFamilyT,
    public var sin6Port: InPortT,
    public var sin6Flowinfo: CUint,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: CUint,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Family, sin6Port, sin6Flowinfo, sin6Addr.clone(), sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId }"

    public companion object
}

public open class SockaddrStorage(
    public var ssFamily: SaFamilyT,
    public var ssData: MutableList<CChar>,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssData.toMutableList())

    override fun toString(): String = "sockaddr_storage { ss_family: $ssFamily, __ss_data: $ssData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssData", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ssFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + 2L, value.ssData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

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
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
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
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.aiAddrlen)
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

public open class Ipv6Mreq(
    public var ipv6mrMultiaddr: In6Addr,
    public var ipv6mrInterface: CUint,
) {
    public open fun clone(): Ipv6Mreq = Ipv6Mreq(ipv6mrMultiaddr.clone(), ipv6mrInterface)

    override fun toString(): String = "ipv6_mreq { ipv6mr_multiaddr: $ipv6mrMultiaddr, ipv6mr_interface: $ipv6mrInterface }"

    public companion object
}

public open class Linger(
    public var lOnoff: CInt,
    public var lLinger: CInt,
) {
    public open fun clone(): Linger = Linger(lOnoff, lLinger)

    override fun toString(): String = "linger { l_onoff: $lOnoff, l_linger: $lLinger }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Linger> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Linger",
                    fields =
                        listOf(
                            FieldSpec("lOnoff", 4L, 4L),
                            FieldSpec("lLinger", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Linger(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.lOnoff)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.lLinger)
                },
            )

        public fun typeLayout(): StructTypeLayout<Linger> = TYPE_LAYOUT
    }
}

public val SHUT_RD: CInt = 1.toCInt() shl 0

public val SHUT_WR: CInt = 1.toCInt() shl 1

public val SHUT_RDWR: CInt = SHUT_RD or SHUT_WR

public val MSG_NOSIGNAL: CInt = 0x4000.toCInt()

public val MSG_PEEK: CInt = 0x0002.toCInt()

public val SO_REUSEADDR: CInt = 2.toCInt()

public val SO_TYPE: CInt = 3.toCInt()

public val SO_ERROR: CInt = 4.toCInt()

public val SO_BROADCAST: CInt = 6.toCInt()

public val SO_SNDBUF: CInt = 7.toCInt()

public val SO_RCVBUF: CInt = 8.toCInt()

public val SO_KEEPALIVE: CInt = 9.toCInt()

public val SO_LINGER: CInt = 13.toCInt()

public val SO_ACCEPTCONN: CInt = 30.toCInt()

public val SO_PROTOCOL: CInt = 38.toCInt()

public val SO_DOMAIN: CInt = 39.toCInt()

public val SO_RCVTIMEO: CInt = 66.toCInt()

public val SO_SNDTIMEO: CInt = 67.toCInt()

public val SOCK_DGRAM: CInt = 5.toCInt()

public val SOCK_STREAM: CInt = 6.toCInt()

public val SOCK_NONBLOCK: CInt = 0x00004000.toCInt()

public val SOL_SOCKET: CInt = 0x7fffffff.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_INET: CInt = 1.toCInt()

public val AF_INET6: CInt = 2.toCInt()

public val IPPROTO_IP: CInt = 0.toCInt()

public val IPPROTO_TCP: CInt = 6.toCInt()

public val IPPROTO_UDP: CInt = 17.toCInt()

public val IPPROTO_IPV6: CInt = 41.toCInt()

public val IP_TTL: CInt = 2.toCInt()

public val IP_MULTICAST_TTL: CInt = 33.toCInt()

public val IP_MULTICAST_LOOP: CInt = 34.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 35.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 36.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 16.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 19.toCInt()

public val IPV6_JOIN_GROUP: CInt = 20.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 21.toCInt()

public val IPV6_V6ONLY: CInt = 26.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = IPV6_JOIN_GROUP

public val IPV6_DROP_MEMBERSHIP: CInt = IPV6_LEAVE_GROUP

public val TCP_NODELAY: CInt = 1.toCInt()

public val TCP_KEEPIDLE: CInt = 4.toCInt()

public val TCP_KEEPINTVL: CInt = 5.toCInt()

public val TCP_KEEPCNT: CInt = 6.toCInt()

public val EAI_SYSTEM: CInt = -11.toCInt()

public expect fun socket(domain: CInt, type: CInt, protocol: CInt): CInt

public expect fun connect(fd: CInt, name: ConstPtr, addrlen: SocklenT): CInt

public expect fun bind(socket: CInt, addr: ConstPtr, addrlen: SocklenT): CInt

public expect fun listen(socket: CInt, backlog: CInt): CInt

public expect fun accept(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt

public expect fun accept4(socket: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt

public expect fun getsockname(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt

public expect fun getpeername(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt

public expect fun sendto(socket: CInt, buffer: ConstPtr, length: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT

public expect fun recvfrom(socket: CInt, buffer: MutPtr, length: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT

public expect fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt

public expect fun setsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: ConstPtr, optlen: SocklenT): CInt

public expect fun getaddrinfo(host: ConstPtr, serv: ConstPtr, hint: ConstPtr, res: MutPtr): CInt

public expect fun freeaddrinfo(p: MutPtr)

public expect fun gaiStrerror(ecode: CInt): ConstPtr
