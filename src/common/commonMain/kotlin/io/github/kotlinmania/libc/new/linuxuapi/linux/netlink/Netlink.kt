// port-lint: source new/linux_uapi/linux/netlink.rs
package io.github.kotlinmania.libc.new.linuxuapi.linux.netlink

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// Header: `uapi / linux / netlink.h`

public val NETLINK_ROUTE: CInt = 0.toCInt()

public val NETLINK_UNUSED: CInt = 1.toCInt()

public val NETLINK_USERSOCK: CInt = 2.toCInt()

public val NETLINK_FIREWALL: CInt = 3.toCInt()

public val NETLINK_SOCK_DIAG: CInt = 4.toCInt()

public val NETLINK_NFLOG: CInt = 5.toCInt()

public val NETLINK_XFRM: CInt = 6.toCInt()

public val NETLINK_SELINUX: CInt = 7.toCInt()

public val NETLINK_ISCSI: CInt = 8.toCInt()

public val NETLINK_AUDIT: CInt = 9.toCInt()

public val NETLINK_FIB_LOOKUP: CInt = 10.toCInt()

public val NETLINK_CONNECTOR: CInt = 11.toCInt()

public val NETLINK_NETFILTER: CInt = 12.toCInt()

public val NETLINK_IP6_FW: CInt = 13.toCInt()

public val NETLINK_DNRTMSG: CInt = 14.toCInt()

public val NETLINK_KOBJECT_UEVENT: CInt = 15.toCInt()

public val NETLINK_GENERIC: CInt = 16.toCInt()

public val NETLINK_SCSITRANSPORT: CInt = 18.toCInt()

public val NETLINK_ECRYPTFS: CInt = 19.toCInt()

public val NETLINK_RDMA: CInt = 20.toCInt()

public val NETLINK_CRYPTO: CInt = 21.toCInt()

public val NETLINK_INET_DIAG: CInt = NETLINK_SOCK_DIAG

public val MAX_LINKS: CInt = 32.toCInt()

public open class SockaddrNl(
    public var nlFamily: SaFamilyT,
    public var nlPad: CUshort,
    public var nlPid: UInt,
    public var nlGroups: UInt,
) {
    public open fun clone(): SockaddrNl = SockaddrNl(nlFamily, nlPad, nlPid, nlGroups)

    override fun toString(): String = "sockaddr_nl { nl_family: $nlFamily, nl_pad: $nlPad, nl_pid: $nlPid, nl_groups: $nlGroups }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrNl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrNl",
                    fields =
                        listOf(
                            FieldSpec("nlFamily", 1L, 1L),
                            FieldSpec("nlPad", 2L, 2L),
                            FieldSpec("nlPid", 4L, 4L),
                            FieldSpec("nlGroups", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrNl(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.nlFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.nlPad)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.nlPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nlGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrNl> = TYPE_LAYOUT
    }
}

public open class Nlmsghdr(
    public var nlmsgLen: UInt,
    public var nlmsgType: UShort,
    public var nlmsgFlags: UShort,
    public var nlmsgSeq: UInt,
    public var nlmsgPid: UInt,
) {
    public open fun clone(): Nlmsghdr = Nlmsghdr(nlmsgLen, nlmsgType, nlmsgFlags, nlmsgSeq, nlmsgPid)

    override fun toString(): String = "nlmsghdr { nlmsg_len: $nlmsgLen, nlmsg_type: $nlmsgType, nlmsg_flags: $nlmsgFlags, nlmsg_seq: $nlmsgSeq, nlmsg_pid: $nlmsgPid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Nlmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Nlmsghdr",
                    fields =
                        listOf(
                            FieldSpec("nlmsgLen", 4L, 4L),
                            FieldSpec("nlmsgType", 2L, 2L),
                            FieldSpec("nlmsgFlags", 2L, 2L),
                            FieldSpec("nlmsgSeq", 4L, 4L),
                            FieldSpec("nlmsgPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Nlmsghdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nlmsgLen)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.nlmsgType)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.nlmsgFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nlmsgSeq)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.nlmsgPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Nlmsghdr> = TYPE_LAYOUT
    }
}

public val NLM_F_REQUEST: CInt = 1.toCInt()

public val NLM_F_MULTI: CInt = 2.toCInt()

public val NLM_F_ACK: CInt = 4.toCInt()

public val NLM_F_ECHO: CInt = 8.toCInt()

public val NLM_F_DUMP_INTR: CInt = 16.toCInt()

public val NLM_F_DUMP_FILTERED: CInt = 32.toCInt()

public val NLM_F_ROOT: CInt = 0x100.toCInt()

public val NLM_F_MATCH: CInt = 0x200.toCInt()

public val NLM_F_ATOMIC: CInt = 0x400.toCInt()

public val NLM_F_DUMP: CInt = NLM_F_ROOT or NLM_F_MATCH

public val NLM_F_REPLACE: CInt = 0x100.toCInt()

public val NLM_F_EXCL: CInt = 0x200.toCInt()

public val NLM_F_CREATE: CInt = 0x400.toCInt()

public val NLM_F_APPEND: CInt = 0x800.toCInt()

public val NLM_F_NONREC: CInt = 0x100.toCInt()

public val NLM_F_CAPPED: CInt = 0x100.toCInt()

public val NLM_F_ACK_TLVS: CInt = 0x200.toCInt()

public val NLMSG_NOOP: CInt = 0x1.toCInt()

public val NLMSG_ERROR: CInt = 0x2.toCInt()

public val NLMSG_DONE: CInt = 0x3.toCInt()

public val NLMSG_OVERRUN: CInt = 0x4.toCInt()

public val NLMSG_MIN_TYPE: CInt = 0x10.toCInt()

public open class Nlmsgerr(
    public var error: CInt,
    public var msg: Nlmsghdr,
) {
    public open fun clone(): Nlmsgerr = Nlmsgerr(error, msg.clone())

    override fun toString(): String = "nlmsgerr { error: $error, msg: $msg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Nlmsgerr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Nlmsgerr",
                    fields =
                        listOf(
                            FieldSpec("error", 4L, 4L),
                            FieldSpec("msg", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Nlmsgerr(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (Nlmsghdr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.error)
                    (Nlmsghdr.typeLayout()).writeNative(addr + 4L, value.msg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Nlmsgerr> = TYPE_LAYOUT
    }
}

public val NETLINK_ADD_MEMBERSHIP: CInt = 1.toCInt()

public val NETLINK_DROP_MEMBERSHIP: CInt = 2.toCInt()

public val NETLINK_PKTINFO: CInt = 3.toCInt()

public val NETLINK_BROADCAST_ERROR: CInt = 4.toCInt()

public val NETLINK_NO_ENOBUFS: CInt = 5.toCInt()

public val NETLINK_RX_RING: CInt = 6.toCInt()

public val NETLINK_TX_RING: CInt = 7.toCInt()

public val NETLINK_LISTEN_ALL_NSID: CInt = 8.toCInt()

public val NETLINK_LIST_MEMBERSHIPS: CInt = 9.toCInt()

public val NETLINK_CAP_ACK: CInt = 10.toCInt()

public val NETLINK_EXT_ACK: CInt = 11.toCInt()

public val NETLINK_GET_STRICT_CHK: CInt = 12.toCInt()

public open class NlPktinfo(
    public var group: UInt,
) {
    public open fun clone(): NlPktinfo = NlPktinfo(group)

    override fun toString(): String = "nl_pktinfo { group: $group }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NlPktinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NlPktinfo",
                    fields =
                        listOf(
                            FieldSpec("group", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NlPktinfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.group)
                },
            )

        public fun typeLayout(): StructTypeLayout<NlPktinfo> = TYPE_LAYOUT
    }
}

public open class NlMmapReq(
    public var nmBlockSize: CUint,
    public var nmBlockNr: CUint,
    public var nmFrameSize: CUint,
    public var nmFrameNr: CUint,
) {
    public open fun clone(): NlMmapReq = NlMmapReq(nmBlockSize, nmBlockNr, nmFrameSize, nmFrameNr)

    override fun toString(): String = "nl_mmap_req { nm_block_size: $nmBlockSize, nm_block_nr: $nmBlockNr, nm_frame_size: $nmFrameSize, nm_frame_nr: $nmFrameNr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NlMmapReq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NlMmapReq",
                    fields =
                        listOf(
                            FieldSpec("nmBlockSize", 4L, 4L),
                            FieldSpec("nmBlockNr", 4L, 4L),
                            FieldSpec("nmFrameSize", 4L, 4L),
                            FieldSpec("nmFrameNr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NlMmapReq(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.nmBlockSize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.nmBlockNr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.nmFrameSize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.nmFrameNr)
                },
            )

        public fun typeLayout(): StructTypeLayout<NlMmapReq> = TYPE_LAYOUT
    }
}

public open class NlMmapHdr(
    public var nmStatus: CUint,
    public var nmLen: CUint,
    public var nmGroup: UInt,
    public var nmPid: UInt,
    public var nmUid: UInt,
    public var nmGid: UInt,
) {
    public open fun clone(): NlMmapHdr = NlMmapHdr(nmStatus, nmLen, nmGroup, nmPid, nmUid, nmGid)

    override fun toString(): String = "nl_mmap_hdr { nm_status: $nmStatus, nm_len: $nmLen, nm_group: $nmGroup, nm_pid: $nmPid, nm_uid: $nmUid, nm_gid: $nmGid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NlMmapHdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NlMmapHdr",
                    fields =
                        listOf(
                            FieldSpec("nmStatus", 4L, 4L),
                            FieldSpec("nmLen", 4L, 4L),
                            FieldSpec("nmGroup", 4L, 4L),
                            FieldSpec("nmPid", 4L, 4L),
                            FieldSpec("nmUid", 4L, 4L),
                            FieldSpec("nmGid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NlMmapHdr(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.nmStatus)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.nmLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nmGroup)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.nmPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.nmUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.nmGid)
                },
            )

        public fun typeLayout(): StructTypeLayout<NlMmapHdr> = TYPE_LAYOUT
    }
}

public open class Nlattr(
    public var nlaLen: UShort,
    public var nlaType: UShort,
) {
    public open fun clone(): Nlattr = Nlattr(nlaLen, nlaType)

    override fun toString(): String = "nlattr { nla_len: $nlaLen, nla_type: $nlaType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Nlattr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Nlattr",
                    fields =
                        listOf(
                            FieldSpec("nlaLen", 2L, 2L),
                            FieldSpec("nlaType", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Nlattr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.nlaLen)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.nlaType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Nlattr> = TYPE_LAYOUT
    }
}

public val NLA_F_NESTED: CInt = 1.toCInt() shl 15

public val NLA_F_NET_BYTEORDER: CInt = 1.toCInt() shl 14

public val NLA_TYPE_MASK: CInt = (NLA_F_NESTED or NLA_F_NET_BYTEORDER).inv()

public val NLA_ALIGNTO: CInt = 4.toCInt()

public fun nlaAlign(len: CInt): CInt = ((len) + NLA_ALIGNTO - 1.toCInt()) and (NLA_ALIGNTO - 1.toCInt()).inv()
