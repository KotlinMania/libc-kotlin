@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.nto.aarch64.McontextT
import io.github.kotlinmania.libc.unix.nto.aarch64.StackT
import io.github.kotlinmania.libc.unix.nto.aarch64.TimeT
import io.github.kotlinmania.rustlang.core.I128
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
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
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public fun interface FnCallback {
    public operator fun invoke(arg0: ConstPtr, arg1: CInt): CInt
}

public fun interface FnCallback1 {
    public operator fun invoke(fake: MutPtr)
}

// intentionally not public, only used for fdSet
// QNX Network Stack Versioning:
//
// The `if` block targets the legacy `io - pkt` stack.
// - targetEnv = "nto70": QNX 7.0
// - targetEnv = "nto71": Standard QNX 7.1 (default legacy stack)
//
// The `else` block targets the modern `io - sock` stack.
// - targetEnv = "nto71Iosock": QNX 7.1 with the optional new stack
// - targetEnv = "nto80": QNX 8.0
public open class DirentExtra(
    public var dDatalen: UShort,
    public var dType: UShort,
    public var dReserved: UInt,
) {
    public open fun clone(): DirentExtra = DirentExtra(dDatalen, dType, dReserved)

    override fun toString(): String = "dirent_extra { d_datalen: $dDatalen, d_type: $dType, d_reserved: $dReserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DirentExtra> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DirentExtra",
                    fields =
                        listOf(
                            FieldSpec("dDatalen", 2L, 2L),
                            FieldSpec("dType", 2L, 2L),
                            FieldSpec("dReserved", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DirentExtra(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.dDatalen)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.dType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.dReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<DirentExtra> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stIno: InoT,
    public var stSize: OffT,
    public var stDev: DevT,
    public var stRdev: DevT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var oldStMtime: Time32t,
    public var oldStAtime: Time32t,
    public var oldStCtime: Time32t,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stBlocksize: BlksizeT,
    public var stNblocks: Int,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stMtim: Timespec,
    public var stAtim: Timespec,
    public var stCtim: Timespec,
) {
    public open fun clone(): Stat = Stat(stIno, stSize, stDev, stRdev, stUid, stGid, oldStMtime, oldStAtime, oldStCtime, stMode, stNlink, stBlocksize, stNblocks, stBlksize, stBlocks, stMtim, stAtim, stCtim)

    override fun toString(): String = "stat { st_ino: $stIno, st_size: $stSize, st_dev: $stDev, st_rdev: $stRdev, st_uid: $stUid, st_gid: $stGid, __old_st_mtime: $oldStMtime, __old_st_atime: $oldStAtime, __old_st_ctime: $oldStCtime, st_mode: $stMode, st_nlink: $stNlink, st_blocksize: $stBlocksize, st_nblocks: $stNblocks, st_blksize: $stBlksize, st_blocks: $stBlocks, st_mtim: $stMtim, st_atim: $stAtim, st_ctim: $stCtim }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("oldStMtime", 4L, 4L),
                            FieldSpec("oldStAtime", 4L, 4L),
                            FieldSpec("oldStCtime", 4L, 4L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stBlocksize", 4L, 4L),
                            FieldSpec("stNblocks", 4L, 4L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stMtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("stAtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("stCtim", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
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
                        (PrimitiveLayouts.I32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.stSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stDev)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stRdev)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.oldStMtime)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.oldStAtime)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.oldStCtime)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.stBlocksize)
                    (PrimitiveLayouts.I32).writeNative(addr + 56L, value.stNblocks)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.stBlksize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.stBlocks)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim"), value.stMtim)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim"), value.stAtim)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim"), value.stCtim)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class IpMreq(
    public var imrMultiaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreq = IpMreq(imrMultiaddr, imrInterface)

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

public open class Sockaddr(
    public var saLen: UByte,
    public var saFamily: SaFamilyT,
    public var saData: MutableList<CChar>,
) {
    public open fun clone(): Sockaddr = Sockaddr(saLen, saFamily, saData.toMutableList())

    override fun toString(): String = "sockaddr { sa_len: $saLen, sa_family: $saFamily, sa_data: $saData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saLen", 1L, 1L),
                            FieldSpec("saFamily", 1L, 1L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.saLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.saFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class SockaddrIn(
    public var sinLen: UByte,
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: ByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr, sinZero.copyOf())

    override fun toString(): String = "sockaddr_in { sin_len: $sinLen, sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: ${sinZero.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinLen", 1L, 1L),
                            FieldSpec("sinFamily", 1L, 1L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.byteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.byteArray(8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class SockaddrIn6(
    public var sin6Len: UByte,
    public var sin6Family: SaFamilyT,
    public var sin6Port: InPortT,
    public var sin6Flowinfo: UInt,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Len, sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_len: $sin6Len, sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId }"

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
    aiCanonnameCtorArg: MutPtr,
    aiAddrCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
) {
    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiCanonname, aiAddr, aiNext)

    override fun toString(): String = "addrinfo { ai_flags: $aiFlags, ai_family: $aiFamily, ai_socktype: $aiSocktype, ai_protocol: $aiProtocol, ai_addrlen: $aiAddrlen, ai_canonname: $aiCanonname, ai_addr: $aiAddr, ai_next: $aiNext }"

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
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiAddr", 8L, 8L),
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
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiAddr)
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
            aiCanonname: MutPtr,
            aiAddr: MutPtr,
            aiNext: MutPtr,
        ): Addrinfo =
            Addrinfo(
                aiFlags = aiFlags,
                aiFamily = aiFamily,
                aiSocktype = aiSocktype,
                aiProtocol = aiProtocol,
                aiAddrlen = aiAddrlen,
                aiCanonnameCtorArg = aiCanonname,
                aiAddrCtorArg = aiAddr,
                aiNextCtorArg = aiNext,
            )
    }
}

public open class FdSet(
    public var fdsBits: MutableList<CUint>,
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
                            FieldSpec("fdsBits", ((2u.toUsize() * FD_SETSIZE / ULONG_SIZE).toLong() * (PrimitiveLayouts.C_UINT).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, (2u.toUsize() * FD_SETSIZE / ULONG_SIZE).toIndex())).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, (2u.toUsize() * FD_SETSIZE / ULONG_SIZE).toIndex())).writeNative(addr, value.fdsBits)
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
    public var schedCurpriority: CInt,
    public var reserved: MutableList<CInt>,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, schedCurpriority, reserved.toMutableList())

    override fun toString(): String = "sched_param { sched_priority: $schedPriority, sched_curpriority: $schedCurpriority, reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("schedCurpriority", 4L, 4L),
                            FieldSpec("reserved", 40L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 10)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.schedPriority)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.schedCurpriority)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 10)).writeNative(addr + 8L, value.reserved)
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
    currencySymbolCtorArg: MutPtr,
    intCurrSymbolCtorArg: MutPtr,
    monDecimalPointCtorArg: MutPtr,
    monGroupingCtorArg: MutPtr,
    monThousandsSepCtorArg: MutPtr,
    negativeSignCtorArg: MutPtr,
    positiveSignCtorArg: MutPtr,
    public var fracDigits: CChar,
    public var intFracDigits: CChar,
    public var nCsPrecedes: CChar,
    public var nSepBySpace: CChar,
    public var nSignPosn: CChar,
    public var pCsPrecedes: CChar,
    public var pSepBySpace: CChar,
    public var pSignPosn: CChar,
    public var intNCsPrecedes: CChar,
    public var intNSepBySpace: CChar,
    public var intNSignPosn: CChar,
    public var intPCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
    public var intPSignPosn: CChar,
    decimalPointCtorArg: MutPtr,
    groupingCtorArg: MutPtr,
    thousandsSepCtorArg: MutPtr,
    fracGroupingCtorArg: MutPtr,
    fracSepCtorArg: MutPtr,
    falseValCtorArg: MutPtr,
    trueValCtorArg: MutPtr,
    noCtorArg: MutPtr,
    yesCtorArg: MutPtr,
    nostrCtorArg: MutPtr,
    yesstrCtorArg: MutPtr,
    reservedCtorArg: List<MutPtr>,
) {
    public var currencySymbol: MutPtr = currencySymbolCtorArg
        internal set

    public var intCurrSymbol: MutPtr = intCurrSymbolCtorArg
        internal set

    public var monDecimalPoint: MutPtr = monDecimalPointCtorArg
        internal set

    public var monGrouping: MutPtr = monGroupingCtorArg
        internal set

    public var monThousandsSep: MutPtr = monThousandsSepCtorArg
        internal set

    public var negativeSign: MutPtr = negativeSignCtorArg
        internal set

    public var positiveSign: MutPtr = positiveSignCtorArg
        internal set

    public var decimalPoint: MutPtr = decimalPointCtorArg
        internal set

    public var grouping: MutPtr = groupingCtorArg
        internal set

    public var thousandsSep: MutPtr = thousandsSepCtorArg
        internal set

    public var fracGrouping: MutPtr = fracGroupingCtorArg
        internal set

    public var fracSep: MutPtr = fracSepCtorArg
        internal set

    public var falseVal: MutPtr = falseValCtorArg
        internal set

    public var trueVal: MutPtr = trueValCtorArg
        internal set

    public var no: MutPtr = noCtorArg
        internal set

    public var yes: MutPtr = yesCtorArg
        internal set

    public var nostr: MutPtr = nostrCtorArg
        internal set

    public var yesstr: MutPtr = yesstrCtorArg
        internal set

    public var reserved: List<MutPtr> = reservedCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(currencySymbol, intCurrSymbol, monDecimalPoint, monGrouping, monThousandsSep, negativeSign, positiveSign, fracDigits, intFracDigits, nCsPrecedes, nSepBySpace, nSignPosn, pCsPrecedes, pSepBySpace, pSignPosn, intNCsPrecedes, intNSepBySpace, intNSignPosn, intPCsPrecedes, intPSepBySpace, intPSignPosn, decimalPoint, grouping, thousandsSep, fracGrouping, fracSep, falseVal, trueVal, no, yes, nostr, yesstr, reserved)

    override fun toString(): String = "lconv { currency_symbol: $currencySymbol, int_curr_symbol: $intCurrSymbol, mon_decimal_point: $monDecimalPoint, mon_grouping: $monGrouping, mon_thousands_sep: $monThousandsSep, negative_sign: $negativeSign, positive_sign: $positiveSign, frac_digits: $fracDigits, int_frac_digits: $intFracDigits, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, n_sign_posn: $nSignPosn, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, p_sign_posn: $pSignPosn, int_n_cs_precedes: $intNCsPrecedes, int_n_sep_by_space: $intNSepBySpace, int_n_sign_posn: $intNSignPosn, int_p_cs_precedes: $intPCsPrecedes, int_p_sep_by_space: $intPSepBySpace, int_p_sign_posn: $intPSignPosn, decimal_point: $decimalPoint, grouping: $grouping, thousands_sep: $thousandsSep, _Frac_grouping: $fracGrouping, _Frac_sep: $fracSep, _False: $falseVal, _True: $trueVal, _No: $no, _Yes: $yes, _Nostr: $nostr, _Yesstr: $yesstr, _Reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lconv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lconv",
                    fields =
                        listOf(
                            FieldSpec("currencySymbol", 8L, 8L),
                            FieldSpec("intCurrSymbol", 8L, 8L),
                            FieldSpec("monDecimalPoint", 8L, 8L),
                            FieldSpec("monGrouping", 8L, 8L),
                            FieldSpec("monThousandsSep", 8L, 8L),
                            FieldSpec("negativeSign", 8L, 8L),
                            FieldSpec("positiveSign", 8L, 8L),
                            FieldSpec("fracDigits", 1L, 1L),
                            FieldSpec("intFracDigits", 1L, 1L),
                            FieldSpec("nCsPrecedes", 1L, 1L),
                            FieldSpec("nSepBySpace", 1L, 1L),
                            FieldSpec("nSignPosn", 1L, 1L),
                            FieldSpec("pCsPrecedes", 1L, 1L),
                            FieldSpec("pSepBySpace", 1L, 1L),
                            FieldSpec("pSignPosn", 1L, 1L),
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intNSepBySpace", 1L, 1L),
                            FieldSpec("intNSignPosn", 1L, 1L),
                            FieldSpec("intPCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
                            FieldSpec("intPSignPosn", 1L, 1L),
                            FieldSpec("decimalPoint", 8L, 8L),
                            FieldSpec("grouping", 8L, 8L),
                            FieldSpec("thousandsSep", 8L, 8L),
                            FieldSpec("fracGrouping", 8L, 8L),
                            FieldSpec("fracSep", 8L, 8L),
                            FieldSpec("falseVal", 8L, 8L),
                            FieldSpec("trueVal", 8L, 8L),
                            FieldSpec("no", 8L, 8L),
                            FieldSpec("yes", 8L, 8L),
                            FieldSpec("nostr", 8L, 8L),
                            FieldSpec("yesstr", 8L, 8L),
                            FieldSpec("reserved", 64L, 8L),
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
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 56L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 57L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 58L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 59L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 60L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 61L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 62L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 63L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 64L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 65L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 66L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 67L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 68L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 69L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 80L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 88L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 96L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 104L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 112L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 120L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 128L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 136L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 144L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 152L),
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 8)).readNative(addr + 160L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.currencySymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.intCurrSymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.monDecimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.monGrouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.monThousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.negativeSign)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.positiveSign)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 56L, value.fracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 57L, value.intFracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 58L, value.nCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 59L, value.nSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 60L, value.nSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 61L, value.pCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 62L, value.pSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 63L, value.pSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 64L, value.intNCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 65L, value.intNSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 66L, value.intNSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 67L, value.intPCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 68L, value.intPSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 69L, value.intPSignPosn)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 72L, value.decimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 80L, value.grouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 88L, value.thousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 96L, value.fracGrouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 104L, value.fracSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 112L, value.falseVal)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 120L, value.trueVal)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 128L, value.no)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 136L, value.yes)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 144L, value.nostr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 152L, value.yesstr)
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 8)).writeNative(addr + 160L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lconv> = TYPE_LAYOUT

        public operator fun invoke(
            currencySymbol: MutPtr,
            intCurrSymbol: MutPtr,
            monDecimalPoint: MutPtr,
            monGrouping: MutPtr,
            monThousandsSep: MutPtr,
            negativeSign: MutPtr,
            positiveSign: MutPtr,
            fracDigits: CChar,
            intFracDigits: CChar,
            nCsPrecedes: CChar,
            nSepBySpace: CChar,
            nSignPosn: CChar,
            pCsPrecedes: CChar,
            pSepBySpace: CChar,
            pSignPosn: CChar,
            intNCsPrecedes: CChar,
            intNSepBySpace: CChar,
            intNSignPosn: CChar,
            intPCsPrecedes: CChar,
            intPSepBySpace: CChar,
            intPSignPosn: CChar,
            decimalPoint: MutPtr,
            grouping: MutPtr,
            thousandsSep: MutPtr,
            fracGrouping: MutPtr,
            fracSep: MutPtr,
            falseVal: MutPtr,
            trueVal: MutPtr,
            no: MutPtr,
            yes: MutPtr,
            nostr: MutPtr,
            yesstr: MutPtr,
            reserved: List<MutPtr>,
        ): Lconv =
            Lconv(
                currencySymbolCtorArg = currencySymbol,
                intCurrSymbolCtorArg = intCurrSymbol,
                monDecimalPointCtorArg = monDecimalPoint,
                monGroupingCtorArg = monGrouping,
                monThousandsSepCtorArg = monThousandsSep,
                negativeSignCtorArg = negativeSign,
                positiveSignCtorArg = positiveSign,
                fracDigits = fracDigits,
                intFracDigits = intFracDigits,
                nCsPrecedes = nCsPrecedes,
                nSepBySpace = nSepBySpace,
                nSignPosn = nSignPosn,
                pCsPrecedes = pCsPrecedes,
                pSepBySpace = pSepBySpace,
                pSignPosn = pSignPosn,
                intNCsPrecedes = intNCsPrecedes,
                intNSepBySpace = intNSepBySpace,
                intNSignPosn = intNSignPosn,
                intPCsPrecedes = intPCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intPSignPosn = intPSignPosn,
                decimalPointCtorArg = decimalPoint,
                groupingCtorArg = grouping,
                thousandsSepCtorArg = thousandsSep,
                fracGroupingCtorArg = fracGrouping,
                fracSepCtorArg = fracSep,
                falseValCtorArg = falseVal,
                trueValCtorArg = trueVal,
                noCtorArg = no,
                yesCtorArg = yes,
                nostrCtorArg = nostr,
                yesstrCtorArg = yesstr,
                reservedCtorArg = reserved,
            )
    }
}

public open class InPktinfo(
    public var ipiAddr: InAddr,
    public var ipiIfindex: CUint,
) {
    public open fun clone(): InPktinfo = InPktinfo(ipiAddr, ipiIfindex)

    override fun toString(): String = "in_pktinfo { ipi_addr: $ipiAddr, ipi_ifindex: $ipiIfindex }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InPktinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InPktinfo",
                    fields =
                        listOf(
                            FieldSpec("ipiAddr", 4L, 4L),
                            FieldSpec("ipiIfindex", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InPktinfo(
                        (InAddr.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.ipiAddr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.ipiIfindex)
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
    ifaDstaddrCtorArg: MutPtr,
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

    public var ifaDstaddr: MutPtr = ifaDstaddrCtorArg
        internal set

    public var ifaData: MutPtr = ifaDataCtorArg
        internal set

    public open fun clone(): Ifaddrs = Ifaddrs(ifaNext, ifaName, ifaFlags, ifaAddr, ifaNetmask, ifaDstaddr, ifaData)

    override fun toString(): String = "ifaddrs { ifa_next: $ifaNext, ifa_name: $ifaName, ifa_flags: $ifaFlags, ifa_addr: $ifaAddr, ifa_netmask: $ifaNetmask, ifa_dstaddr: $ifaDstaddr, ifa_data: $ifaData }"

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
                            FieldSpec("ifaDstaddr", 8L, 8L),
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
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.ifaDstaddr)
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
            ifaDstaddr: MutPtr,
            ifaData: MutPtr,
        ): Ifaddrs =
            Ifaddrs(
                ifaNextCtorArg = ifaNext,
                ifaNameCtorArg = ifaName,
                ifaFlags = ifaFlags,
                ifaAddrCtorArg = ifaAddr,
                ifaNetmaskCtorArg = ifaNetmask,
                ifaDstaddrCtorArg = ifaDstaddr,
                ifaDataCtorArg = ifaData,
            )
    }
}

public open class Arpreq(
    public var arpPa: Sockaddr,
    public var arpHa: Sockaddr,
    public var arpFlags: CInt,
) {
    public open fun clone(): Arpreq = Arpreq(arpPa, arpHa, arpFlags)

    override fun toString(): String = "arpreq { arp_pa: $arpPa, arp_ha: $arpHa, arp_flags: $arpFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Arpreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Arpreq",
                    fields =
                        listOf(
                            FieldSpec("arpPa", 16L, 1L),
                            FieldSpec("arpHa", 16L, 1L),
                            FieldSpec("arpFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Arpreq(
                        (Sockaddr.typeLayout()).readNative(addr),
                        (Sockaddr.typeLayout()).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (Sockaddr.typeLayout()).writeNative(addr, value.arpPa)
                    (Sockaddr.typeLayout()).writeNative(addr + 16L, value.arpHa)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.arpFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Arpreq> = TYPE_LAYOUT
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
    public open fun clone(): Mmsghdr = Mmsghdr(msgHdr, msgLen)

    override fun toString(): String = "mmsghdr { msg_hdr: $msgHdr, msg_len: $msgLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mmsghdr",
                    fields =
                        listOf(
                            FieldSpec("msgHdr", 48L, 8L),
                            FieldSpec("msgLen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mmsghdr(
                        (Msghdr.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (Msghdr.typeLayout()).writeNative(addr, value.msgHdr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 48L, value.msgLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mmsghdr> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siCode: CInt,
    public var siErrno: CInt,
    public var data: UByteArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siCode, siErrno, data.copyOf())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_code: $siCode, si_errno: $siErrno, __data: ${data.asList()} }"

    public open fun siAddr(): MutPtr {
        open class SiginfoSiAddr(
            public var pad: UByteArray,
            public var siAddr: MutPtr,
        )
        fun localTypeLayoutL3159C15(): StructTypeLayout<SiginfoSiAddr> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiAddr",
                    fields =
                        listOf(
                            FieldSpec("pad", 32L, 1L),
                            FieldSpec("siAddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiAddr(
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr, value.pad)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.siAddr)
                },
            )
        }
        return (localTypeLayoutL3159C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siAddr
    }

    public open fun siValue(): Sigval {
        open class SiginfoSiValue(
            public var pad: UByteArray,
            public var siValue: Sigval,
        )
        fun localTypeLayoutL3168C15(): StructTypeLayout<SiginfoSiValue> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiValue",
                    fields =
                        listOf(
                            FieldSpec("pad", 32L, 1L),
                            FieldSpec("siValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiValue(
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr),
                        (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("siValue")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr, value.pad)
                    (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("siValue"), value.siValue)
                },
            )
        }
        return (localTypeLayoutL3168C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siValue
    }

    public open fun siPid(): PidT {
        open class SiginfoSiPid(
            public var pad: UByteArray,
            public var siPid: PidT,
        )
        fun localTypeLayoutL3177C15(): StructTypeLayout<SiginfoSiPid> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiPid",
                    fields =
                        listOf(
                            FieldSpec("pad", 16L, 1L),
                            FieldSpec("siPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiPid(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.pad)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.siPid)
                },
            )
        }
        return (localTypeLayoutL3177C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siPid
    }

    public open fun siUid(): UidT {
        open class SiginfoSiUid(
            public var pad: UByteArray,
            public var siUid: UidT,
        )
        fun localTypeLayoutL3186C15(): StructTypeLayout<SiginfoSiUid> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiUid",
                    fields =
                        listOf(
                            FieldSpec("pad", 24L, 1L),
                            FieldSpec("siUid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiUid(
                        (PrimitiveArrayLayouts.uByteArray(24)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(24)).writeNative(addr, value.pad)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.siUid)
                },
            )
        }
        return (localTypeLayoutL3186C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siUid
    }

    public open fun siStatus(): CInt {
        open class SiginfoSiStatus(
            public var pad: UByteArray,
            public var siStatus: CInt,
        )
        fun localTypeLayoutL3195C15(): StructTypeLayout<SiginfoSiStatus> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSiStatus",
                    fields =
                        listOf(
                            FieldSpec("pad", 28L, 1L),
                            FieldSpec("siStatus", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSiStatus(
                        (PrimitiveArrayLayouts.uByteArray(28)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(28)).writeNative(addr, value.pad)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.siStatus)
                },
            )
        }
        return (localTypeLayoutL3195C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siStatus
    }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoT",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("data", 36L, 1L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(36)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siErrno)
                    (PrimitiveArrayLayouts.uByteArray(36)).writeNative(addr + 12L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saFlags: CInt,
    public var saMask: SigsetT,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saFlags, saMask)

    override fun toString(): String = "sigaction { sa_sigaction: $saSigaction, sa_flags: $saFlags, sa_mask: $saMask }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigaction> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigaction",
                    fields =
                        listOf(
                            FieldSpec("saSigaction", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("saFlags", 4L, 4L),
                            FieldSpec("saMask", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigaction")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigaction"), value.saSigaction)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags"), value.saFlags)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask"), value.saMask)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigaction> = TYPE_LAYOUT
    }
}

public open class Sync(
    public var union: CUint,
    public var owner: CUint,
) {
    public open fun clone(): Sync = Sync(union, owner)

    override fun toString(): String = "_sync { _union: $union, __owner: $owner }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sync> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sync",
                    fields =
                        listOf(
                            FieldSpec("union", 4L, 4L),
                            FieldSpec("owner", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sync(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.union)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.owner)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sync> = TYPE_LAYOUT
    }
}

public open class Rlimit64(
    public var rlimCur: Rlim64T,
    public var rlimMax: Rlim64T,
) {
    public open fun clone(): Rlimit64 = Rlimit64(rlimCur, rlimMax)

    override fun toString(): String = "rlimit64 { rlim_cur: $rlimCur, rlim_max: $rlimMax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rlimit64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rlimit64",
                    fields =
                        listOf(
                            FieldSpec("rlimCur", 8L, 8L),
                            FieldSpec("rlimMax", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rlimit64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rlimMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rlimit64> = TYPE_LAYOUT
    }
}

public open class GlobT internal constructor(
    public var glPathc: SizeT,
    public var glMatchc: CInt,
    glPathvCtorArg: MutPtr,
    public var glOffs: SizeT,
    public var glFlags: CInt,
    public var glErrfunc: CFnPtr,
    unused1CtorArg: MutPtr,
    unused2CtorArg: MutPtr,
    unused3CtorArg: MutPtr,
    unused4CtorArg: MutPtr,
    unused5CtorArg: MutPtr,
) {
    public var glPathv: MutPtr = glPathvCtorArg
        internal set

    public var unused1: MutPtr = unused1CtorArg
        internal set

    public var unused2: MutPtr = unused2CtorArg
        internal set

    public var unused3: MutPtr = unused3CtorArg
        internal set

    public var unused4: MutPtr = unused4CtorArg
        internal set

    public var unused5: MutPtr = unused5CtorArg
        internal set

    public open fun clone(): GlobT = GlobT(glPathc, glMatchc, glPathv, glOffs, glFlags, glErrfunc, unused1, unused2, unused3, unused4, unused5)

    override fun toString(): String = "glob_t { gl_pathc: $glPathc, gl_matchc: $glMatchc, gl_pathv: $glPathv, gl_offs: $glOffs, gl_flags: $glFlags, gl_errfunc: $glErrfunc, __unused1: $unused1, __unused2: $unused2, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5 }"

    public companion object {
        public operator fun invoke(
            glPathc: SizeT,
            glMatchc: CInt,
            glPathv: MutPtr,
            glOffs: SizeT,
            glFlags: CInt,
            glErrfunc: CFnPtr,
            unused1: MutPtr,
            unused2: MutPtr,
            unused3: MutPtr,
            unused4: MutPtr,
            unused5: MutPtr,
        ): GlobT =
            GlobT(
                glPathc = glPathc,
                glMatchc = glMatchc,
                glPathvCtorArg = glPathv,
                glOffs = glOffs,
                glFlags = glFlags,
                glErrfunc = glErrfunc,
                unused1CtorArg = unused1,
                unused2CtorArg = unused2,
                unused3CtorArg = unused3,
                unused4CtorArg = unused4,
                unused5CtorArg = unused5,
            )
    }
}

public open class Passwd internal constructor(
    pwNameCtorArg: MutPtr,
    pwPasswdCtorArg: MutPtr,
    public var pwUid: UidT,
    public var pwGid: GidT,
    pwAgeCtorArg: MutPtr,
    pwCommentCtorArg: MutPtr,
    pwGecosCtorArg: MutPtr,
    pwDirCtorArg: MutPtr,
    pwShellCtorArg: MutPtr,
) {
    public var pwName: MutPtr = pwNameCtorArg
        internal set

    public var pwPasswd: MutPtr = pwPasswdCtorArg
        internal set

    public var pwAge: MutPtr = pwAgeCtorArg
        internal set

    public var pwComment: MutPtr = pwCommentCtorArg
        internal set

    public var pwGecos: MutPtr = pwGecosCtorArg
        internal set

    public var pwDir: MutPtr = pwDirCtorArg
        internal set

    public var pwShell: MutPtr = pwShellCtorArg
        internal set

    public open fun clone(): Passwd = Passwd(pwName, pwPasswd, pwUid, pwGid, pwAge, pwComment, pwGecos, pwDir, pwShell)

    override fun toString(): String = "passwd { pw_name: $pwName, pw_passwd: $pwPasswd, pw_uid: $pwUid, pw_gid: $pwGid, pw_age: $pwAge, pw_comment: $pwComment, pw_gecos: $pwGecos, pw_dir: $pwDir, pw_shell: $pwShell }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Passwd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Passwd",
                    fields =
                        listOf(
                            FieldSpec("pwName", 8L, 8L),
                            FieldSpec("pwPasswd", 8L, 8L),
                            FieldSpec("pwUid", 4L, 4L),
                            FieldSpec("pwGid", 4L, 4L),
                            FieldSpec("pwAge", 8L, 8L),
                            FieldSpec("pwComment", 8L, 8L),
                            FieldSpec("pwGecos", 8L, 8L),
                            FieldSpec("pwDir", 8L, 8L),
                            FieldSpec("pwShell", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Passwd(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pwGid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.pwAge)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.pwComment)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.pwGecos)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.pwDir)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.pwShell)
                },
            )

        public fun typeLayout(): StructTypeLayout<Passwd> = TYPE_LAYOUT

        public operator fun invoke(
            pwName: MutPtr,
            pwPasswd: MutPtr,
            pwUid: UidT,
            pwGid: GidT,
            pwAge: MutPtr,
            pwComment: MutPtr,
            pwGecos: MutPtr,
            pwDir: MutPtr,
            pwShell: MutPtr,
        ): Passwd =
            Passwd(
                pwNameCtorArg = pwName,
                pwPasswdCtorArg = pwPasswd,
                pwUid = pwUid,
                pwGid = pwGid,
                pwAgeCtorArg = pwAge,
                pwCommentCtorArg = pwComment,
                pwGecosCtorArg = pwGecos,
                pwDirCtorArg = pwDir,
                pwShellCtorArg = pwShell,
            )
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

public open class Sembuf(
    public var semNum: CUshort,
    public var semOp: CShort,
    public var semFlg: CShort,
) {
    public open fun clone(): Sembuf = Sembuf(semNum, semOp, semFlg)

    override fun toString(): String = "sembuf { sem_num: $semNum, sem_op: $semOp, sem_flg: $semFlg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sembuf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sembuf",
                    fields =
                        listOf(
                            FieldSpec("semNum", 2L, 2L),
                            FieldSpec("semOp", 2L, 2L),
                            FieldSpec("semFlg", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sembuf(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.semNum)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.semOp)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.semFlg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sembuf> = TYPE_LAYOUT
    }
}

public open class Elf32Ehdr(
    public var eIdent: MutableList<CUchar>,
    public var eType: Elf32Half,
    public var eMachine: Elf32Half,
    public var eVersion: Elf32Word,
    public var eEntry: Elf32Addr,
    public var ePhoff: Elf32Off,
    public var eShoff: Elf32Off,
    public var eFlags: Elf32Word,
    public var eEhsize: Elf32Half,
    public var ePhentsize: Elf32Half,
    public var ePhnum: Elf32Half,
    public var eShentsize: Elf32Half,
    public var eShnum: Elf32Half,
    public var eShstrndx: Elf32Half,
) {
    public open fun clone(): Elf32Ehdr = Elf32Ehdr(eIdent.toMutableList(), eType, eMachine, eVersion, eEntry, ePhoff, eShoff, eFlags, eEhsize, ePhentsize, ePhnum, eShentsize, eShnum, eShstrndx)

    override fun toString(): String = "Elf32_Ehdr { e_ident: $eIdent, e_type: $eType, e_machine: $eMachine, e_version: $eVersion, e_entry: $eEntry, e_phoff: $ePhoff, e_shoff: $eShoff, e_flags: $eFlags, e_ehsize: $eEhsize, e_phentsize: $ePhentsize, e_phnum: $ePhnum, e_shentsize: $eShentsize, e_shnum: $eShnum, e_shstrndx: $eShstrndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Ehdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Ehdr",
                    fields =
                        listOf(
                            FieldSpec("eIdent", 16L, 1L),
                            FieldSpec("eType", 2L, 2L),
                            FieldSpec("eMachine", 2L, 2L),
                            FieldSpec("eVersion", 4L, 4L),
                            FieldSpec("eEntry", 4L, 4L),
                            FieldSpec("ePhoff", 4L, 4L),
                            FieldSpec("eShoff", 4L, 4L),
                            FieldSpec("eFlags", 4L, 4L),
                            FieldSpec("eEhsize", 2L, 2L),
                            FieldSpec("ePhentsize", 2L, 2L),
                            FieldSpec("ePhnum", 2L, 2L),
                            FieldSpec("eShentsize", 2L, 2L),
                            FieldSpec("eShnum", 2L, 2L),
                            FieldSpec("eShstrndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Ehdr(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U16).readNative(addr + 40L),
                        (PrimitiveLayouts.U16).readNative(addr + 42L),
                        (PrimitiveLayouts.U16).readNative(addr + 44L),
                        (PrimitiveLayouts.U16).readNative(addr + 46L),
                        (PrimitiveLayouts.U16).readNative(addr + 48L),
                        (PrimitiveLayouts.U16).readNative(addr + 50L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).writeNative(addr, value.eIdent)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.eType)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.eMachine)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.eVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.eEntry)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ePhoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.eShoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.eFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 40L, value.eEhsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 42L, value.ePhentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 44L, value.ePhnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 46L, value.eShentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 48L, value.eShnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 50L, value.eShstrndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Ehdr> = TYPE_LAYOUT
    }
}

public open class Elf64Ehdr(
    public var eIdent: MutableList<CUchar>,
    public var eType: Elf64Half,
    public var eMachine: Elf64Half,
    public var eVersion: Elf64Word,
    public var eEntry: Elf64Addr,
    public var ePhoff: Elf64Off,
    public var eShoff: Elf64Off,
    public var eFlags: Elf64Word,
    public var eEhsize: Elf64Half,
    public var ePhentsize: Elf64Half,
    public var ePhnum: Elf64Half,
    public var eShentsize: Elf64Half,
    public var eShnum: Elf64Half,
    public var eShstrndx: Elf64Half,
) {
    public open fun clone(): Elf64Ehdr = Elf64Ehdr(eIdent.toMutableList(), eType, eMachine, eVersion, eEntry, ePhoff, eShoff, eFlags, eEhsize, ePhentsize, ePhnum, eShentsize, eShnum, eShstrndx)

    override fun toString(): String = "Elf64_Ehdr { e_ident: $eIdent, e_type: $eType, e_machine: $eMachine, e_version: $eVersion, e_entry: $eEntry, e_phoff: $ePhoff, e_shoff: $eShoff, e_flags: $eFlags, e_ehsize: $eEhsize, e_phentsize: $ePhentsize, e_phnum: $ePhnum, e_shentsize: $eShentsize, e_shnum: $eShnum, e_shstrndx: $eShstrndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Ehdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Ehdr",
                    fields =
                        listOf(
                            FieldSpec("eIdent", 16L, 1L),
                            FieldSpec("eType", 2L, 2L),
                            FieldSpec("eMachine", 2L, 2L),
                            FieldSpec("eVersion", 4L, 4L),
                            FieldSpec("eEntry", 8L, 8L),
                            FieldSpec("ePhoff", 8L, 8L),
                            FieldSpec("eShoff", 8L, 8L),
                            FieldSpec("eFlags", 4L, 4L),
                            FieldSpec("eEhsize", 2L, 2L),
                            FieldSpec("ePhentsize", 2L, 2L),
                            FieldSpec("ePhnum", 2L, 2L),
                            FieldSpec("eShentsize", 2L, 2L),
                            FieldSpec("eShnum", 2L, 2L),
                            FieldSpec("eShstrndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Ehdr(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U16).readNative(addr + 52L),
                        (PrimitiveLayouts.U16).readNative(addr + 54L),
                        (PrimitiveLayouts.U16).readNative(addr + 56L),
                        (PrimitiveLayouts.U16).readNative(addr + 58L),
                        (PrimitiveLayouts.U16).readNative(addr + 60L),
                        (PrimitiveLayouts.U16).readNative(addr + 62L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).writeNative(addr, value.eIdent)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.eType)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.eMachine)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.eVersion)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.eEntry)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ePhoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.eShoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.eFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 52L, value.eEhsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 54L, value.ePhentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 56L, value.ePhnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 58L, value.eShentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 60L, value.eShnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 62L, value.eShstrndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Ehdr> = TYPE_LAYOUT
    }
}

public open class Elf32Sym(
    public var stName: Elf32Word,
    public var stValue: Elf32Addr,
    public var stSize: Elf32Word,
    public var stInfo: CUchar,
    public var stOther: CUchar,
    public var stShndx: Elf32Section,
) {
    public open fun clone(): Elf32Sym = Elf32Sym(stName, stValue, stSize, stInfo, stOther, stShndx)

    override fun toString(): String = "Elf32_Sym { st_name: $stName, st_value: $stValue, st_size: $stSize, st_info: $stInfo, st_other: $stOther, st_shndx: $stShndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Sym> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Sym",
                    fields =
                        listOf(
                            FieldSpec("stName", 4L, 4L),
                            FieldSpec("stValue", 4L, 4L),
                            FieldSpec("stSize", 4L, 4L),
                            FieldSpec("stInfo", 1L, 1L),
                            FieldSpec("stOther", 1L, 1L),
                            FieldSpec("stShndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Sym(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 13L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.stValue)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.stSize)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 12L, value.stInfo)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 13L, value.stOther)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.stShndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Sym> = TYPE_LAYOUT
    }
}

public open class Elf64Sym(
    public var stName: Elf64Word,
    public var stInfo: CUchar,
    public var stOther: CUchar,
    public var stShndx: Elf64Section,
    public var stValue: Elf64Addr,
    public var stSize: Elf64Xword,
) {
    public open fun clone(): Elf64Sym = Elf64Sym(stName, stInfo, stOther, stShndx, stValue, stSize)

    override fun toString(): String = "Elf64_Sym { st_name: $stName, st_info: $stInfo, st_other: $stOther, st_shndx: $stShndx, st_value: $stValue, st_size: $stSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Sym> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Sym",
                    fields =
                        listOf(
                            FieldSpec("stName", 4L, 4L),
                            FieldSpec("stInfo", 1L, 1L),
                            FieldSpec("stOther", 1L, 1L),
                            FieldSpec("stShndx", 2L, 2L),
                            FieldSpec("stValue", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Sym(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stName)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.stInfo)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.stOther)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.stShndx)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stValue)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Sym> = TYPE_LAYOUT
    }
}

public open class Elf32Phdr(
    public var pType: Elf32Word,
    public var pOffset: Elf32Off,
    public var pVaddr: Elf32Addr,
    public var pPaddr: Elf32Addr,
    public var pFilesz: Elf32Word,
    public var pMemsz: Elf32Word,
    public var pFlags: Elf32Word,
    public var pAlign: Elf32Word,
) {
    public open fun clone(): Elf32Phdr = Elf32Phdr(pType, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pFlags, pAlign)

    override fun toString(): String = "Elf32_Phdr { p_type: $pType, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_flags: $pFlags, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pOffset", 4L, 4L),
                            FieldSpec("pVaddr", 4L, 4L),
                            FieldSpec("pPaddr", 4L, 4L),
                            FieldSpec("pFilesz", 4L, 4L),
                            FieldSpec("pMemsz", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pAlign", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pVaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.pPaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pFilesz)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pMemsz)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.pFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Phdr> = TYPE_LAYOUT
    }
}

public open class Elf64Phdr(
    public var pType: Elf64Word,
    public var pFlags: Elf64Word,
    public var pOffset: Elf64Off,
    public var pVaddr: Elf64Addr,
    public var pPaddr: Elf64Addr,
    public var pFilesz: Elf64Xword,
    public var pMemsz: Elf64Xword,
    public var pAlign: Elf64Xword,
) {
    public open fun clone(): Elf64Phdr = Elf64Phdr(pType, pFlags, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pAlign)

    override fun toString(): String = "Elf64_Phdr { p_type: $pType, p_flags: $pFlags, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pOffset", 8L, 8L),
                            FieldSpec("pVaddr", 8L, 8L),
                            FieldSpec("pPaddr", 8L, 8L),
                            FieldSpec("pFilesz", 8L, 8L),
                            FieldSpec("pMemsz", 8L, 8L),
                            FieldSpec("pAlign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pVaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.pPaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.pFilesz)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pMemsz)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Phdr> = TYPE_LAYOUT
    }
}

public open class Elf32Shdr(
    public var shName: Elf32Word,
    public var shType: Elf32Word,
    public var shFlags: Elf32Word,
    public var shAddr: Elf32Addr,
    public var shOffset: Elf32Off,
    public var shSize: Elf32Word,
    public var shLink: Elf32Word,
    public var shInfo: Elf32Word,
    public var shAddralign: Elf32Word,
    public var shEntsize: Elf32Word,
) {
    public open fun clone(): Elf32Shdr = Elf32Shdr(shName, shType, shFlags, shAddr, shOffset, shSize, shLink, shInfo, shAddralign, shEntsize)

    override fun toString(): String = "Elf32_Shdr { sh_name: $shName, sh_type: $shType, sh_flags: $shFlags, sh_addr: $shAddr, sh_offset: $shOffset, sh_size: $shSize, sh_link: $shLink, sh_info: $shInfo, sh_addralign: $shAddralign, sh_entsize: $shEntsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Shdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Shdr",
                    fields =
                        listOf(
                            FieldSpec("shName", 4L, 4L),
                            FieldSpec("shType", 4L, 4L),
                            FieldSpec("shFlags", 4L, 4L),
                            FieldSpec("shAddr", 4L, 4L),
                            FieldSpec("shOffset", 4L, 4L),
                            FieldSpec("shSize", 4L, 4L),
                            FieldSpec("shLink", 4L, 4L),
                            FieldSpec("shInfo", 4L, 4L),
                            FieldSpec("shAddralign", 4L, 4L),
                            FieldSpec("shEntsize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Shdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.shName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.shType)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.shFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.shAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.shOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.shSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.shLink)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.shInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.shAddralign)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.shEntsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Shdr> = TYPE_LAYOUT
    }
}

public open class Elf64Shdr(
    public var shName: Elf64Word,
    public var shType: Elf64Word,
    public var shFlags: Elf64Xword,
    public var shAddr: Elf64Addr,
    public var shOffset: Elf64Off,
    public var shSize: Elf64Xword,
    public var shLink: Elf64Word,
    public var shInfo: Elf64Word,
    public var shAddralign: Elf64Xword,
    public var shEntsize: Elf64Xword,
) {
    public open fun clone(): Elf64Shdr = Elf64Shdr(shName, shType, shFlags, shAddr, shOffset, shSize, shLink, shInfo, shAddralign, shEntsize)

    override fun toString(): String = "Elf64_Shdr { sh_name: $shName, sh_type: $shType, sh_flags: $shFlags, sh_addr: $shAddr, sh_offset: $shOffset, sh_size: $shSize, sh_link: $shLink, sh_info: $shInfo, sh_addralign: $shAddralign, sh_entsize: $shEntsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Shdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Shdr",
                    fields =
                        listOf(
                            FieldSpec("shName", 4L, 4L),
                            FieldSpec("shType", 4L, 4L),
                            FieldSpec("shFlags", 8L, 8L),
                            FieldSpec("shAddr", 8L, 8L),
                            FieldSpec("shOffset", 8L, 8L),
                            FieldSpec("shSize", 8L, 8L),
                            FieldSpec("shLink", 4L, 4L),
                            FieldSpec("shInfo", 4L, 4L),
                            FieldSpec("shAddralign", 8L, 8L),
                            FieldSpec("shEntsize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Shdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.shName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.shType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.shFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.shAddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.shOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.shSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.shLink)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.shInfo)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shAddralign)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.shEntsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Shdr> = TYPE_LAYOUT
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: CUint,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr, ipi6Ifindex)

    override fun toString(): String = "in6_pktinfo { ipi6_addr: $ipi6Addr, ipi6_ifindex: $ipi6Ifindex }"

    public companion object
}

public open class InotifyEvent(
    public var wd: CInt,
    public var mask: UInt,
    public var cookie: UInt,
    public var len: UInt,
) {
    public open fun clone(): InotifyEvent = InotifyEvent(wd, mask, cookie, len)

    override fun toString(): String = "inotify_event { wd: $wd, mask: $mask, cookie: $cookie, len: $len }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InotifyEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InotifyEvent",
                    fields =
                        listOf(
                            FieldSpec("wd", 4L, 4L),
                            FieldSpec("mask", 4L, 4L),
                            FieldSpec("cookie", 4L, 4L),
                            FieldSpec("len", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InotifyEvent(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.wd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.mask)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cookie)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.len)
                },
            )

        public fun typeLayout(): StructTypeLayout<InotifyEvent> = TYPE_LAYOUT
    }
}

public open class RegmatchT(
    public var rmSo: RegoffT,
    public var rmEo: RegoffT,
) {
    public open fun clone(): RegmatchT = RegmatchT(rmSo, rmEo)

    override fun toString(): String = "regmatch_t { rm_so: $rmSo, rm_eo: $rmEo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegmatchT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegmatchT",
                    fields =
                        listOf(
                            FieldSpec("rmSo", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("rmEo", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegmatchT(
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmSo")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmEo")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmSo"), value.rmSo)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmEo"), value.rmEo)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegmatchT> = TYPE_LAYOUT
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: CInt,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SocklenT,
    public var msgFlags: CInt,
) {
    public var msgName: MutPtr = msgNameCtorArg
        internal set

    public var msgIov: MutPtr = msgIovCtorArg
        internal set

    public var msgControl: MutPtr = msgControlCtorArg
        internal set

    public open fun clone(): Msghdr = Msghdr(msgName, msgNamelen, msgIov, msgIovlen, msgControl, msgControllen, msgFlags)

    override fun toString(): String = "msghdr { msg_name: $msgName, msg_namelen: $msgNamelen, msg_iov: $msgIov, msg_iovlen: $msgIovlen, msg_control: $msgControl, msg_controllen: $msgControllen, msg_flags: $msgFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msghdr",
                    fields =
                        listOf(
                            FieldSpec("msgName", 8L, 8L),
                            FieldSpec("msgNamelen", 4L, 4L),
                            FieldSpec("msgIov", 8L, 8L),
                            FieldSpec("msgIovlen", 4L, 4L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 4L, 4L),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: CInt,
            msgControl: MutPtr,
            msgControllen: SocklenT,
            msgFlags: CInt,
        ): Msghdr =
            Msghdr(
                msgNameCtorArg = msgName,
                msgNamelen = msgNamelen,
                msgIovCtorArg = msgIov,
                msgIovlen = msgIovlen,
                msgControlCtorArg = msgControl,
                msgControllen = msgControllen,
                msgFlags = msgFlags,
            )
    }
}

public open class Cmsghdr(
    public var cmsgLen: SocklenT,
    public var cmsgLevel: CInt,
    public var cmsgType: CInt,
) {
    public open fun clone(): Cmsghdr = Cmsghdr(cmsgLen, cmsgLevel, cmsgType)

    override fun toString(): String = "cmsghdr { cmsg_len: $cmsgLen, cmsg_level: $cmsgLevel, cmsg_type: $cmsgType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmsgLen", 4L, 4L),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.cmsgLevel)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: MutableList<CcT>,
    public var reserved: MutableList<CUint>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc.toMutableList(), reserved.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_cc: $cCc, __reserved: $reserved, c_ispeed: $cIspeed, c_ospeed: $cOspeed }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Termios> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Termios",
                    fields =
                        listOf(
                            FieldSpec("cIflag", 4L, 4L),
                            FieldSpec("cOflag", 4L, 4L),
                            FieldSpec("cCflag", 4L, 4L),
                            FieldSpec("cLflag", 4L, 4L),
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                            FieldSpec("reserved", 12L, 4L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 16L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 16L, value.cCc)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Mallinfo(
    public var arena: CInt,
    public var ordblks: CInt,
    public var smblks: CInt,
    public var hblks: CInt,
    public var hblkhd: CInt,
    public var usmblks: CInt,
    public var fsmblks: CInt,
    public var uordblks: CInt,
    public var fordblks: CInt,
    public var keepcost: CInt,
) {
    public open fun clone(): Mallinfo = Mallinfo(arena, ordblks, smblks, hblks, hblkhd, usmblks, fsmblks, uordblks, fordblks, keepcost)

    override fun toString(): String = "mallinfo { arena: $arena, ordblks: $ordblks, smblks: $smblks, hblks: $hblks, hblkhd: $hblkhd, usmblks: $usmblks, fsmblks: $fsmblks, uordblks: $uordblks, fordblks: $fordblks, keepcost: $keepcost }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mallinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mallinfo",
                    fields =
                        listOf(
                            FieldSpec("arena", 4L, 4L),
                            FieldSpec("ordblks", 4L, 4L),
                            FieldSpec("smblks", 4L, 4L),
                            FieldSpec("hblks", 4L, 4L),
                            FieldSpec("hblkhd", 4L, 4L),
                            FieldSpec("usmblks", 4L, 4L),
                            FieldSpec("fsmblks", 4L, 4L),
                            FieldSpec("uordblks", 4L, 4L),
                            FieldSpec("fordblks", 4L, 4L),
                            FieldSpec("keepcost", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mallinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.arena)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ordblks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.smblks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.hblks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.hblkhd)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.usmblks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.fsmblks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.uordblks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.fordblks)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 36L, value.keepcost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mallinfo> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lType: Short,
    public var lWhence: Short,
    public var lZero1: Int,
    public var lStart: OffT,
    public var lLen: OffT,
    public var lPid: PidT,
    public var lSysid: UInt,
) {
    public open fun clone(): Flock = Flock(lType, lWhence, lZero1, lStart, lLen, lPid, lSysid)

    override fun toString(): String = "flock { l_type: $lType, l_whence: $lWhence, l_zero1: $lZero1, l_start: $lStart, l_len: $lLen, l_pid: $lPid, l_sysid: $lSysid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lZero1", 4L, 4L),
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                            FieldSpec("lPid", 4L, 4L),
                            FieldSpec("lSysid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.lType)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.lZero1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.lPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.lSysid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
    }
}

public open class Statvfs(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFavail: FsfilcntT,
    public var fFsid: CUlong,
    public var fBasetype: MutableList<CChar>,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fFiller: MutableList<CUint>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fBasetype.toMutableList(), fFlag, fNamemax, fFiller.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_basetype: $fBasetype, f_flag: $fFlag, f_namemax: $fNamemax, f_filler: $fFiller }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBasetype", 16L, 1L),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiller", 84L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBasetype")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 21)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiller")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBasetype"), value.fBasetype)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 21)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiller"), value.fFiller)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    public var aioReqprio: CInt,
    public var aioOffset: OffT,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioSigevent: Sigevent,
    public var aioLioOpcode: CInt,
    aioLioStateCtorArg: MutPtr,
    public var aioPad: MutableList<CInt>,
    aioNextCtorArg: MutPtr,
    public var aioFlag: CUint,
    public var aioIotype: CUint,
    public var aioResult: SsizeT,
    public var aioError: CUint,
    aioSuspendCtorArg: MutPtr,
    aioPlistCtorArg: MutPtr,
    public var aioPolicy: CInt,
    public var aioParam: SchedParam,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var aioLioState: MutPtr = aioLioStateCtorArg
        internal set

    public var aioNext: MutPtr = aioNextCtorArg
        internal set

    public var aioSuspend: MutPtr = aioSuspendCtorArg
        internal set

    public var aioPlist: MutPtr = aioPlistCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioReqprio, aioOffset, aioBuf, aioNbytes, aioSigevent, aioLioOpcode, aioLioState, aioPad.toMutableList(), aioNext, aioFlag, aioIotype, aioResult, aioError, aioSuspend, aioPlist, aioPolicy, aioParam)

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_reqprio: $aioReqprio, aio_offset: $aioOffset, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, aio_sigevent: $aioSigevent, aio_lio_opcode: $aioLioOpcode, _aio_lio_state: $aioLioState, _aio_pad: $aioPad, _aio_next: $aioNext, _aio_flag: $aioFlag, _aio_iotype: $aioIotype, _aio_result: $aioResult, _aio_error: $aioError, _aio_suspend: $aioSuspend, _aio_plist: $aioPlist, _aio_policy: $aioPolicy, _aio_param: $aioParam }"

    public companion object {
        public operator fun invoke(
            aioFildes: CInt,
            aioReqprio: CInt,
            aioOffset: OffT,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioSigevent: Sigevent,
            aioLioOpcode: CInt,
            aioLioState: MutPtr,
            aioPad: MutableList<CInt>,
            aioNext: MutPtr,
            aioFlag: CUint,
            aioIotype: CUint,
            aioResult: SsizeT,
            aioError: CUint,
            aioSuspend: MutPtr,
            aioPlist: MutPtr,
            aioPolicy: CInt,
            aioParam: SchedParam,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioReqprio = aioReqprio,
                aioOffset = aioOffset,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioSigevent = aioSigevent,
                aioLioOpcode = aioLioOpcode,
                aioLioStateCtorArg = aioLioState,
                aioPad = aioPad,
                aioNextCtorArg = aioNext,
                aioFlag = aioFlag,
                aioIotype = aioIotype,
                aioResult = aioResult,
                aioError = aioError,
                aioSuspendCtorArg = aioSuspend,
                aioPlistCtorArg = aioPlist,
                aioPolicy = aioPolicy,
                aioParam = aioParam,
            )
    }
}

public open class PthreadAttrT(
    public var data1: CLong,
    public var data2: UByteArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(data1, data2.copyOf())

    override fun toString(): String = "pthread_attr_t { __data1: $data1, __data2: ${data2.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("data1", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("data2", 96L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data1")),
                        (PrimitiveArrayLayouts.uByteArray(96)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data1"), value.data1)
                    (PrimitiveArrayLayouts.uByteArray(96)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data2"), value.data2)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class IpcPerm(
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var seq: CUint,
    public var key: KeyT,
    public var reserved: MutableList<CInt>,
) {
    public open fun clone(): IpcPerm = IpcPerm(uid, gid, cuid, cgid, mode, seq, key, reserved.toMutableList())

    override fun toString(): String = "ipc_perm { uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, seq: $seq, key: $key, _reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 4L, 4L),
                            FieldSpec("key", 4L, 4L),
                            FieldSpec("reserved", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 24L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).readNative(addr + 28L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.mode)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.seq)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 24L, value.key)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).writeNative(addr + 28L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class RegexT internal constructor(
    public var reMagic: CInt,
    public var reNsub: SizeT,
    reEndpCtorArg: ConstPtr,
    reGCtorArg: MutPtr,
) {
    public var reEndp: ConstPtr = reEndpCtorArg
        internal set

    public var reG: MutPtr = reGCtorArg
        internal set

    public open fun clone(): RegexT = RegexT(reMagic, reNsub, reEndp, reG)

    override fun toString(): String = "regex_t { re_magic: $reMagic, re_nsub: $reNsub, re_endp: $reEndp, re_g: $reG }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegexT",
                    fields =
                        listOf(
                            FieldSpec("reMagic", 4L, 4L),
                            FieldSpec("reNsub", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("reEndp", 8L, 8L),
                            FieldSpec("reG", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegexT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reEndp")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reG")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.reMagic)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub"), value.reNsub)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reEndp"), value.reEndp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reG"), value.reG)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegexT> = TYPE_LAYOUT

        public operator fun invoke(
            reMagic: CInt,
            reNsub: SizeT,
            reEndp: ConstPtr,
            reG: MutPtr,
        ): RegexT =
            RegexT(
                reMagic = reMagic,
                reNsub = reNsub,
                reEndpCtorArg = reEndp,
                reGCtorArg = reG,
            )
    }
}

public open class ThreadAttr internal constructor(
    public var flags: CInt,
    public var stacksize: SizeT,
    stackaddrCtorArg: MutPtr,
    public var exitfunc: CFnPtr?,
    public var policy: CInt,
    public var param: SchedParam,
    public var guardsize: CUint,
    public var prealloc: CUint,
    public var spare: MutableList<CInt>,
) {
    public var stackaddr: MutPtr = stackaddrCtorArg
        internal set

    public open fun clone(): ThreadAttr = ThreadAttr(flags, stacksize, stackaddr, exitfunc, policy, param, guardsize, prealloc, spare.toMutableList())

    override fun toString(): String = "_thread_attr { __flags: $flags, __stacksize: $stacksize, __stackaddr: $stackaddr, __exitfunc: ${exitfunc?.let { "Some($it)" } ?: "None"}, __policy: $policy, __param: $param, __guardsize: $guardsize, __prealloc: $prealloc, __spare: $spare }"

    public companion object {
        public operator fun invoke(
            flags: CInt,
            stacksize: SizeT,
            stackaddr: MutPtr,
            exitfunc: CFnPtr?,
            policy: CInt,
            param: SchedParam,
            guardsize: CUint,
            prealloc: CUint,
            spare: MutableList<CInt>,
        ): ThreadAttr =
            ThreadAttr(
                flags = flags,
                stacksize = stacksize,
                stackaddrCtorArg = stackaddr,
                exitfunc = exitfunc,
                policy = policy,
                param = param,
                guardsize = guardsize,
                prealloc = prealloc,
                spare = spare,
            )
    }
}

public open class SyncAttr(
    public var protocol: CInt,
    public var flags: CInt,
    public var prioceiling: CInt,
    public var clockid: CInt,
    public var count: CInt,
    public var reserved: MutableList<CInt>,
) {
    public open fun clone(): SyncAttr = SyncAttr(protocol, flags, prioceiling, clockid, count, reserved.toMutableList())

    override fun toString(): String = "_sync_attr { __protocol: $protocol, __flags: $flags, __prioceiling: $prioceiling, __clockid: $clockid, __count: $count, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SyncAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SyncAttr",
                    fields =
                        listOf(
                            FieldSpec("protocol", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("prioceiling", 4L, 4L),
                            FieldSpec("clockid", 4L, 4L),
                            FieldSpec("count", 4L, 4L),
                            FieldSpec("reserved", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SyncAttr(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).readNative(addr + 20L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.protocol)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.flags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.prioceiling)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.clockid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.count)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).writeNative(addr + 20L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<SyncAttr> = TYPE_LAYOUT
    }
}

public open class Sockcred(
    public var scUid: UidT,
    public var scEuid: UidT,
    public var scGid: GidT,
    public var scEgid: GidT,
    public var scNgroups: CInt,
    public var scGroups: UIntArray,
) {
    public open fun clone(): Sockcred = Sockcred(scUid, scEuid, scGid, scEgid, scNgroups, scGroups.copyOf())

    override fun toString(): String = "sockcred { sc_uid: $scUid, sc_euid: $scEuid, sc_gid: $scGid, sc_egid: $scEgid, sc_ngroups: $scNgroups, sc_groups: ${scGroups.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockcred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockcred",
                    fields =
                        listOf(
                            FieldSpec("scUid", 4L, 4L),
                            FieldSpec("scEuid", 4L, 4L),
                            FieldSpec("scGid", 4L, 4L),
                            FieldSpec("scEgid", 4L, 4L),
                            FieldSpec("scNgroups", 4L, 4L),
                            FieldSpec("scGroups", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockcred(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uIntArray(1)).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.scUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.scEuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.scGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.scEgid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.scNgroups)
                    (PrimitiveArrayLayouts.uIntArray(1)).writeNative(addr + 20L, value.scGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockcred> = TYPE_LAYOUT
    }
}

public open class BpfProgram internal constructor(
    public var bfLen: CUint,
    bfInsnsCtorArg: MutPtr,
) {
    public var bfInsns: MutPtr = bfInsnsCtorArg
        internal set

    public open fun clone(): BpfProgram = BpfProgram(bfLen, bfInsns)

    override fun toString(): String = "bpf_program { bf_len: $bfLen, bf_insns: $bfInsns }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfProgram> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfProgram",
                    fields =
                        listOf(
                            FieldSpec("bfLen", 4L, 4L),
                            FieldSpec("bfInsns", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BpfProgram(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.bfLen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.bfInsns)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfProgram> = TYPE_LAYOUT

        public operator fun invoke(
            bfLen: CUint,
            bfInsns: MutPtr,
        ): BpfProgram =
            BpfProgram(
                bfLen = bfLen,
                bfInsnsCtorArg = bfInsns,
            )
    }
}

public open class BpfStat(
    public var bsRecv: ULong,
    public var bsDrop: ULong,
    public var bsCapt: ULong,
    public var bsPadding: ULongArray,
) {
    public open fun clone(): BpfStat = BpfStat(bsRecv, bsDrop, bsCapt, bsPadding.copyOf())

    override fun toString(): String = "bpf_stat { bs_recv: $bsRecv, bs_drop: $bsDrop, bs_capt: $bsCapt, bs_padding: ${bsPadding.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfStat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfStat",
                    fields =
                        listOf(
                            FieldSpec("bsRecv", 8L, 8L),
                            FieldSpec("bsDrop", 8L, 8L),
                            FieldSpec("bsCapt", 8L, 8L),
                            FieldSpec("bsPadding", 104L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BpfStat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uLongArray(13)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.bsRecv)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.bsDrop)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.bsCapt)
                    (PrimitiveArrayLayouts.uLongArray(13)).writeNative(addr + 24L, value.bsPadding)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfStat> = TYPE_LAYOUT
    }
}

public open class BpfVersion(
    public var bvMajor: CUshort,
    public var bvMinor: CUshort,
) {
    public open fun clone(): BpfVersion = BpfVersion(bvMajor, bvMinor)

    override fun toString(): String = "bpf_version { bv_major: $bvMajor, bv_minor: $bvMinor }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfVersion> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfVersion",
                    fields =
                        listOf(
                            FieldSpec("bvMajor", 2L, 2L),
                            FieldSpec("bvMinor", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BpfVersion(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.bvMajor)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.bvMinor)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfVersion> = TYPE_LAYOUT
    }
}

public open class BpfHdr(
    public var bhTstamp: Timeval,
    public var bhCaplen: UInt,
    public var bhDatalen: UInt,
    public var bhHdrlen: UShort,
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
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhHdrlen")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhTstamp"), value.bhTstamp)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhCaplen"), value.bhCaplen)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhDatalen"), value.bhDatalen)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhHdrlen"), value.bhHdrlen)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfHdr> = TYPE_LAYOUT
    }
}

public open class BpfInsn(
    public var code: UShort,
    public var jt: CUchar,
    public var jf: CUchar,
    public var k: UInt,
) {
    public open fun clone(): BpfInsn = BpfInsn(code, jt, jf, k)

    override fun toString(): String = "bpf_insn { code: $code, jt: $jt, jf: $jf, k: $k }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfInsn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfInsn",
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
                    BpfInsn(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.code)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.jt)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.jf)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.k)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfInsn> = TYPE_LAYOUT
    }
}

public open class BpfDltlist internal constructor(
    public var bflLen: CUint,
    bflListCtorArg: MutPtr,
) {
    public var bflList: MutPtr = bflListCtorArg
        internal set

    public open fun clone(): BpfDltlist = BpfDltlist(bflLen, bflList)

    override fun toString(): String = "bpf_dltlist { bfl_len: $bflLen, bfl_list: $bflList }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfDltlist> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfDltlist",
                    fields =
                        listOf(
                            FieldSpec("bflLen", 4L, 4L),
                            FieldSpec("bflList", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BpfDltlist(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.bflLen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.bflList)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfDltlist> = TYPE_LAYOUT

        public operator fun invoke(
            bflLen: CUint,
            bflList: MutPtr,
        ): BpfDltlist =
            BpfDltlist(
                bflLen = bflLen,
                bflListCtorArg = bflList,
            )
    }
}

public open class Unpcbid(
    public var unpPid: PidT,
    public var unpEuid: UidT,
    public var unpEgid: GidT,
) {
    public open fun clone(): Unpcbid = Unpcbid(unpPid, unpEuid, unpEgid)

    override fun toString(): String = "unpcbid { unp_pid: $unpPid, unp_euid: $unpEuid, unp_egid: $unpEgid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Unpcbid> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Unpcbid",
                    fields =
                        listOf(
                            FieldSpec("unpPid", 4L, 4L),
                            FieldSpec("unpEuid", 4L, 4L),
                            FieldSpec("unpEgid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Unpcbid(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.unpPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.unpEuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.unpEgid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Unpcbid> = TYPE_LAYOUT
    }
}

public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: Elf64Addr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: Elf64Half,
) {
    public var dlpiName: ConstPtr = dlpiNameCtorArg
        internal set

    public var dlpiPhdr: ConstPtr = dlpiPhdrCtorArg
        internal set

    public open fun clone(): DlPhdrInfo = DlPhdrInfo(dlpiAddr, dlpiName, dlpiPhdr, dlpiPhnum)

    override fun toString(): String = "dl_phdr_info { dlpi_addr: $dlpiAddr, dlpi_name: $dlpiName, dlpi_phdr: $dlpiPhdr, dlpi_phnum: $dlpiPhnum }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlPhdrInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlPhdrInfo",
                    fields =
                        listOf(
                            FieldSpec("dlpiAddr", 8L, 8L),
                            FieldSpec("dlpiName", 8L, 8L),
                            FieldSpec("dlpiPhdr", 8L, 8L),
                            FieldSpec("dlpiPhnum", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlPhdrInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlPhdrInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dlpiAddr: Elf64Addr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: Elf64Half,
        ): DlPhdrInfo =
            DlPhdrInfo(
                dlpiAddr = dlpiAddr,
                dlpiNameCtorArg = dlpiName,
                dlpiPhdrCtorArg = dlpiPhdr,
                dlpiPhnum = dlpiPhnum,
            )
    }
}

public open class UcontextT internal constructor(
    ucLinkCtorArg: MutPtr,
    public var ucSigmask: SigsetT,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucLink, ucSigmask, ucStack, ucMcontext)

    override fun toString(): String = "ucontext_t { uc_link: $ucLink, uc_sigmask: $ucSigmask, uc_stack: $ucStack, uc_mcontext: $ucMcontext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucSigmask", 8L, 4L),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("ucMcontext", McontextT.typeLayout().sizeBytes, McontextT.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (SigsetT.typeLayout()).readNative(addr + 8L),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ucLink)
                    (SigsetT.typeLayout()).writeNative(addr + 8L, value.ucSigmask)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucLink: MutPtr,
            ucSigmask: SigsetT,
            ucStack: StackT,
            ucMcontext: McontextT,
        ): UcontextT =
            UcontextT(
                ucLinkCtorArg = ucLink,
                ucSigmask = ucSigmask,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
            )
    }
}

public open class SockaddrUn(
    public var sunLen: UByte,
    public var sunFamily: SaFamilyT,
    public var sunPath: MutableList<CChar>,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunLen, sunFamily, sunPath.toMutableList())

    override fun toString(): String = "sockaddr_un { sun_len: $sunLen, sun_family: $sunFamily, sun_path: $sunPath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrUn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrUn",
                    fields =
                        listOf(
                            FieldSpec("sunLen", 1L, 1L),
                            FieldSpec("sunFamily", 1L, 1L),
                            FieldSpec("sunPath", 104L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 104)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sunLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sunFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 104)).writeNative(addr + 2L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssLen: UByte,
    public var ssFamily: SaFamilyT,
    public var ssPad1: MutableList<CChar>,
    public var ssAlign: Long,
    public var ssPad2: MutableList<CChar>,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1.toMutableList(), ssAlign, ssPad2.toMutableList())

    override fun toString(): String = "sockaddr_storage { ss_len: $ssLen, ss_family: $ssFamily, __ss_pad1: $ssPad1, __ss_align: $ssAlign, __ss_pad2: $ssPad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssLen", 1L, 1L),
                            FieldSpec("ssFamily", 1L, 1L),
                            FieldSpec("ssPad1", 6L, 1L),
                            FieldSpec("ssAlign", 8L, 8L),
                            FieldSpec("ssPad2", 112L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 6)).readNative(addr + 2L).toMutableList(),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 112)).readNative(addr + 16L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 6)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssAlign)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 112)).writeNative(addr + 16L, value.ssPad2)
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
) {
    public open fun clone(): Utsname = Utsname(sysname.toMutableList(), nodename.toMutableList(), release.toMutableList(), version.toMutableList(), machine.toMutableList())

    override fun toString(): String = "utsname { sysname: $sysname, nodename: $nodename, release: $release, version: $version, machine: $machine }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utsname",
                    fields =
                        listOf(
                            FieldSpec("sysname", ((SYSNAME_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("nodename", ((SYSNAME_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("release", ((SYSNAME_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("version", ((SYSNAME_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("machine", ((SYSNAME_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nodename")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("release")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("machine")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).writeNative(addr, value.sysname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nodename"), value.nodename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("release"), value.release)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version"), value.version)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SYSNAME_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("machine"), value.machine)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

public open class Sigevent(
    public var sigevNotify: CInt,
    public var padding1: CInt,
    public var sigevSigno: CInt,
    // union
    public var padding2: CInt,
    public var sigevValue: Sigval,
    public var sigevUn2: Usize,
) {
    public open fun clone(): Sigevent = Sigevent(sigevNotify, padding1, sigevSigno, padding2, sigevValue, sigevUn2)

    override fun toString(): String = "sigevent { sigev_notify: $sigevNotify, __padding1: $padding1, sigev_signo: $sigevSigno, __padding2: $padding2, sigev_value: $sigevValue, __sigev_un2: $sigevUn2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigevent",
                    fields =
                        listOf(
                            FieldSpec("sigevNotify", 4L, 4L),
                            FieldSpec("padding1", 4L, 4L),
                            FieldSpec("sigevSigno", 4L, 4L),
                            FieldSpec("padding2", 4L, 4L),
                            FieldSpec("sigevValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("sigevUn2", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigevent(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevUn2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.sigevNotify)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.padding1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.sigevSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.padding2)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue"), value.sigevValue)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevUn2"), value.sigevUn2)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigevent> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dIno: InoT,
    public var dOffset: OffT,
    public var dReclen: CShort,
    public var dNamelen: CShort,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOffset, dReclen, dNamelen, dName.toMutableList())

    override fun toString(): String = "dirent { d_ino: $dIno, d_offset: $dOffset, d_reclen: $dReclen, d_namelen: $dNamelen, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dOffset", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dNamelen", 2L, 2L),
                            FieldSpec("dName", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 18L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1)).readNative(addr + 20L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOffset)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 18L, value.dNamelen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1)).writeNative(addr + 20L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class SigsetT(
    public var value: UIntArray,
) {
    public open fun clone(): SigsetT = SigsetT(value.copyOf())

    override fun toString(): String = "sigset_t { __val: ${value.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class MqAttr(
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqFlags: CLong,
    public var mqCurmsgs: CLong,
    public var mqSendwait: CLong,
    public var mqRecvwait: CLong,
) {
    public open fun clone(): MqAttr = MqAttr(mqMaxmsg, mqMsgsize, mqFlags, mqCurmsgs, mqSendwait, mqRecvwait)

    override fun toString(): String = "mq_attr { mq_maxmsg: $mqMaxmsg, mq_msgsize: $mqMsgsize, mq_flags: $mqFlags, mq_curmsgs: $mqCurmsgs, mq_sendwait: $mqSendwait, mq_recvwait: $mqRecvwait }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqMaxmsg", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqMsgsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqFlags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqCurmsgs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqSendwait", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqRecvwait", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqSendwait")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqRecvwait")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg"), value.mqMaxmsg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize"), value.mqMsgsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags"), value.mqFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs"), value.mqCurmsgs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqSendwait"), value.mqSendwait)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqRecvwait"), value.mqRecvwait)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class SockaddrDl(
    public var sdlLen: CUchar,
    public var sdlFamily: SaFamilyT,
    public var sdlIndex: UShort,
    public var sdlType: CUchar,
    public var sdlNlen: CUchar,
    public var sdlAlen: CUchar,
    public var sdlSlen: CUchar,
    public var sdlData: MutableList<CChar>,
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlLen, sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData.toMutableList())

    override fun toString(): String = "sockaddr_dl { sdl_len: $sdlLen, sdl_family: $sdlFamily, sdl_index: $sdlIndex, sdl_type: $sdlType, sdl_nlen: $sdlNlen, sdl_alen: $sdlAlen, sdl_slen: $sdlSlen, sdl_data: $sdlData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrDl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrDl",
                    fields =
                        listOf(
                            FieldSpec("sdlLen", 1L, 1L),
                            FieldSpec("sdlFamily", 1L, 1L),
                            FieldSpec("sdlIndex", 2L, 2L),
                            FieldSpec("sdlType", 1L, 1L),
                            FieldSpec("sdlNlen", 1L, 1L),
                            FieldSpec("sdlAlen", 1L, 1L),
                            FieldSpec("sdlSlen", 1L, 1L),
                            FieldSpec("sdlData", 12L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrDl(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 6L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 7L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.sdlLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sdlFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sdlIndex)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.sdlType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.sdlNlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 6L, value.sdlAlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 7L, value.sdlSlen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).writeNative(addr + 8L, value.sdlData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrDl> = TYPE_LAYOUT
    }
}

public open class Msg internal constructor(
    msgNextCtorArg: MutPtr,
    public var msgType: CLong,
    public var msgTs: CUshort,
    public var msgSpot: CShort,
    public var pad: UByteArray,
) {
    public var msgNext: MutPtr = msgNextCtorArg
        internal set

    public open fun clone(): Msg = Msg(msgNext, msgType, msgTs, msgSpot, pad.copyOf())

    override fun toString(): String = "msg { msg_next: $msgNext, msg_type: $msgType, msg_ts: $msgTs, msg_spot: $msgSpot, _pad: ${pad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msg",
                    fields =
                        listOf(
                            FieldSpec("msgNext", 8L, 8L),
                            FieldSpec("msgType", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgTs", 2L, 2L),
                            FieldSpec("msgSpot", 2L, 2L),
                            FieldSpec("pad", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msg(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgType")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgTs")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgSpot")),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgNext)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgType"), value.msgType)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgTs"), value.msgTs)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgSpot"), value.msgSpot)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msg> = TYPE_LAYOUT

        public operator fun invoke(
            msgNext: MutPtr,
            msgType: CLong,
            msgTs: CUshort,
            msgSpot: CShort,
            pad: UByteArray,
        ): Msg =
            Msg(
                msgNextCtorArg = msgNext,
                msgType = msgType,
                msgTs = msgTs,
                msgSpot = msgSpot,
                pad = pad,
            )
    }
}

public open class MsqidDs internal constructor(
    public var msgPerm: IpcPerm,
    msgFirstCtorArg: MutPtr,
    msgLastCtorArg: MutPtr,
    public var msgCbytes: MsglenT,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var msgStime: TimeT,
    public var msgPad1: CLong,
    public var msgRtime: TimeT,
    public var msgPad2: CLong,
    public var msgCtime: TimeT,
    public var msgPad3: CLong,
    public var msgPad4: MutableList<CLong>,
) {
    public var msgFirst: MutPtr = msgFirstCtorArg
        internal set

    public var msgLast: MutPtr = msgLastCtorArg
        internal set

    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgFirst, msgLast, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, msgStime, msgPad1, msgRtime, msgPad2, msgCtime, msgPad3, msgPad4.toMutableList())

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, msg_first: $msgFirst, msg_last: $msgLast, msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, msg_stime: $msgStime, msg_pad1: $msgPad1, msg_rtime: $msgRtime, msg_pad2: $msgPad2, msg_ctime: $msgCtime, msg_pad3: $msgPad3, msg_pad4: $msgPad4 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", 44L, 4L),
                            FieldSpec("msgFirst", 8L, 8L),
                            FieldSpec("msgLast", 8L, 8L),
                            FieldSpec("msgCbytes", 8L, 8L),
                            FieldSpec("msgQnum", 8L, 8L),
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("msgPad1", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("msgPad2", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("msgPad3", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgPad4", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 92L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad1")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad2")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad3")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad4")).toMutableList(),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.msgPerm)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.msgFirst)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.msgLast)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.msgCbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + 88L, value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + 92L, value.msgLrpid)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.msgStime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad1"), value.msgPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad2"), value.msgPad2)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad3"), value.msgPad3)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPad4"), value.msgPad4)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT

        public operator fun invoke(
            msgPerm: IpcPerm,
            msgFirst: MutPtr,
            msgLast: MutPtr,
            msgCbytes: MsglenT,
            msgQnum: MsgqnumT,
            msgQbytes: MsglenT,
            msgLspid: PidT,
            msgLrpid: PidT,
            msgStime: TimeT,
            msgPad1: CLong,
            msgRtime: TimeT,
            msgPad2: CLong,
            msgCtime: TimeT,
            msgPad3: CLong,
            msgPad4: MutableList<CLong>,
        ): MsqidDs =
            MsqidDs(
                msgPerm = msgPerm,
                msgFirstCtorArg = msgFirst,
                msgLastCtorArg = msgLast,
                msgCbytes = msgCbytes,
                msgQnum = msgQnum,
                msgQbytes = msgQbytes,
                msgLspid = msgLspid,
                msgLrpid = msgLrpid,
                msgStime = msgStime,
                msgPad1 = msgPad1,
                msgRtime = msgRtime,
                msgPad2 = msgPad2,
                msgCtime = msgCtime,
                msgPad3 = msgPad3,
                msgPad4 = msgPad4,
            )
    }
}

public open class SyncT(
    public var u: CUint,
    // union
    public var owner: CUint,
) {
    public open fun clone(): SyncT = SyncT(u, owner)

    override fun toString(): String = "sync_t { __u: $u, __owner: $owner }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SyncT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SyncT",
                    fields =
                        listOf(
                            FieldSpec("u", 4L, 4L),
                            FieldSpec("owner", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SyncT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.u)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.owner)
                },
            )

        public fun typeLayout(): StructTypeLayout<SyncT> = TYPE_LAYOUT
    }
}

public open class PthreadBarrierT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(28),
) {
    public var pad: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(pad: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(28)) : this(allocateNativeCell(pad, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadBarrierT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadBarrierT(ptr, layout) }, { it.pad })

    public open fun clone(): PthreadBarrierT = PthreadBarrierT(pad, fieldLayout)

    public companion object {
        public operator fun invoke(pad: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(28)): PthreadBarrierT = PthreadBarrierT(pad, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(28)): PthreadBarrierT = PthreadBarrierT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadBarrierT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(28), 4L), { ptr, layout -> PthreadBarrierT(ptr, layout) }, { it.pad })
    }
}

public open class PthreadRwlockT internal constructor(
    public var active: CInt,
    public var blockedwriters: CInt,
    public var blockedreaders: CInt,
    public var heavy: CInt,
    lockCtorArg: PthreadMutexT,
    rcondCtorArg: PthreadCondT,
    wcondCtorArg: PthreadCondT,
    // union
    public var owner: CUint,
    public var spare: CUint,
) {
    public var lock: PthreadMutexT = lockCtorArg
        internal set

    // union
    public var rcond: PthreadCondT = rcondCtorArg
        internal set

    // union
    public var wcond: PthreadCondT = wcondCtorArg
        internal set

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(active, blockedwriters, blockedreaders, heavy, lock, rcond, wcond, owner, spare)

    override fun toString(): String = "pthread_rwlock_t { __active: $active, __blockedwriters: $blockedwriters, __blockedreaders: $blockedreaders, __heavy: $heavy, __lock: $lock, __rcond: $rcond, __wcond: $wcond, __owner: $owner, __spare: $spare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("active", 4L, 4L),
                            FieldSpec("blockedwriters", 4L, 4L),
                            FieldSpec("blockedreaders", 4L, 4L),
                            FieldSpec("heavy", 4L, 4L),
                            FieldSpec("lock", 8L, 4L),
                            FieldSpec("rcond", 8L, 4L),
                            FieldSpec("wcond", 8L, 4L),
                            FieldSpec("owner", 4L, 4L),
                            FieldSpec("spare", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (SyncT.typeLayout()).readNative(addr + 16L),
                        (SyncT.typeLayout()).readNative(addr + 24L),
                        (SyncT.typeLayout()).readNative(addr + 32L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.active)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.blockedwriters)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.blockedreaders)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.heavy)
                    (SyncT.typeLayout()).writeNative(addr + 16L, value.lock)
                    (SyncT.typeLayout()).writeNative(addr + 24L, value.rcond)
                    (SyncT.typeLayout()).writeNative(addr + 32L, value.wcond)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 40L, value.owner)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 44L, value.spare)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT

        public operator fun invoke(
            active: CInt,
            blockedwriters: CInt,
            blockedreaders: CInt,
            heavy: CInt,
            lock: PthreadMutexT,
            rcond: PthreadCondT,
            wcond: PthreadCondT,
            owner: CUint,
            spare: CUint,
        ): PthreadRwlockT =
            PthreadRwlockT(
                active = active,
                blockedwriters = blockedwriters,
                blockedreaders = blockedreaders,
                heavy = heavy,
                lockCtorArg = lock,
                rcondCtorArg = rcond,
                wcondCtorArg = wcond,
                owner = owner,
                spare = spare,
            )
    }
}

// There is no canonical definition of cLongdouble in Rust. For both AArch64 and x8664,
// however, the size and alignment properties are that of the gcc __int128 which corresponds (at
// least on rustc 1.78+ with LLVM 18, see
// https://blog.rust-lang.org/2024/03/30/i128-layout-update/) to i128. Use this instead until we
// get native f128 support.
//
// The definition was taken from the definition of the _Maxalignt struct in the QNX SDK.
// However, on QNX7, there is a different definition of std.maxAlignT (the C++ version of
// this type). In practice, this doesn't make a difference for the _alignment_ properties of the
// type - however, it changes the size, so using in in any other form than the zero-sized array
// form would be bogus and it would potentially change the size of the data type. On QNX8, this
// got fixed and both C and C++ are using the same definition.
public open class MaxAlignT(
    public var ll: CLonglong,
    public var ld: I128,
) {
    public open fun clone(): MaxAlignT = MaxAlignT(ll, ld)

    override fun toString(): String = "max_align_t { _ll: $ll, _ld: $ld }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MaxAlignT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MaxAlignT",
                    fields =
                        listOf(
                            FieldSpec("ll", 8L, 8L),
                            FieldSpec("ld", 16L, 16L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MaxAlignT(
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.I128).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.ll)
                    (PrimitiveLayouts.I128).writeNative(addr + 16L, value.ld)
                },
            )

        public fun typeLayout(): StructTypeLayout<MaxAlignT> = TYPE_LAYOUT
    }
}
