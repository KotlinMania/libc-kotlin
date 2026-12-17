@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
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
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpAffinityT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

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

public open class IpMreqSource(
    public var imrMultiaddr: InAddr,
    public var imrSourceaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreqSource = IpMreqSource(imrMultiaddr.clone(), imrSourceaddr.clone(), imrInterface.clone())

    override fun toString(): String = "ip_mreq_source { imr_multiaddr: $imrMultiaddr, imr_sourceaddr: $imrSourceaddr, imr_interface: $imrInterface }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreqSource> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreqSource",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrSourceaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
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
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrSourceaddr)
                    (InAddr.typeLayout()).writeNative(addr + 8L, value.imrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreqSource> = TYPE_LAYOUT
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
) {
    public open fun clone(): IpcPerm = IpcPerm(uid, gid, cuid, cgid, mode, seq, key)

    override fun toString(): String = "ipc_perm { uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, seq: $seq, key: $key }"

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
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cgid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.mode)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.seq)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.key)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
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
    public var sinZero: MutableList<CChar>,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr.clone(), sinZero.toMutableList())

    override fun toString(): String = "sockaddr_in { sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: $sinZero }"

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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).writeNative(addr + 8L, value.sinZero)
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
    public var sin6SrcId: UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Family, sin6Port, sin6Flowinfo, sin6Addr.clone(), sin6ScopeId, sin6SrcId)

    override fun toString(): String = "sockaddr_in6 { sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId, __sin6_src_id: $sin6SrcId }"

    public companion object
}

public open class InPktinfo(
    public var ipiIfindex: CUint,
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
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (InAddr.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.ipiIfindex)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.ipiSpecDst)
                    (InAddr.typeLayout()).writeNative(addr + 8L, value.ipiAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InPktinfo> = TYPE_LAYOUT
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: CUint,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr.clone(), ipi6Ifindex)

    override fun toString(): String = "in6_pktinfo { ipi6_addr: $ipi6Addr, ipi6_ifindex: $ipi6Ifindex }"

    public companion object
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

public open class Ifaddrs internal constructor(
    ifaNextCtorArg: MutPtr,
    ifaNameCtorArg: MutPtr,
    public var ifaFlags: ULong,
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
                            FieldSpec("ifaFlags", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ifaNext)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ifaName)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ifaFlags)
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
            ifaFlags: ULong,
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

public open class Itimerspec(
    public var itInterval: Timespec,
    public var itValue: Timespec,
) {
    public open fun clone(): Itimerspec = Itimerspec(itInterval.clone(), itValue.clone())

    override fun toString(): String = "itimerspec { it_interval: $itInterval, it_value: $itValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerspec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerspec",
                    fields =
                        listOf(
                            FieldSpec("itInterval", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("itValue", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerspec(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval"), value.itInterval)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue"), value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerspec> = TYPE_LAYOUT
    }
}

public open class Tm(
    public var tmSec: CInt,
    public var tmMin: CInt,
    public var tmHour: CInt,
    public var tmMday: CInt,
    public var tmMon: CInt,
    public var tmYear: CInt,
    public var tmWday: CInt,
    public var tmYday: CInt,
    public var tmIsdst: CInt,
) {
    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst)

    override fun toString(): String = "tm { tm_sec: $tmSec, tm_min: $tmMin, tm_hour: $tmHour, tm_mday: $tmMday, tm_mon: $tmMon, tm_year: $tmYear, tm_wday: $tmWday, tm_yday: $tmYday, tm_isdst: $tmIsdst }"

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
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT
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
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 40L, value.msgControllen)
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
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.cmsgLevel)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT internal constructor(
    pthreadAttrpCtorArg: MutPtr,
) {
    public var pthreadAttrp: MutPtr = pthreadAttrpCtorArg
        internal set

    public open fun clone(): PthreadAttrT = PthreadAttrT(pthreadAttrp)

    override fun toString(): String = "pthread_attr_t { __pthread_attrp: $pthreadAttrp }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("pthreadAttrp", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pthreadAttrp)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT

        public operator fun invoke(
            pthreadAttrp: MutPtr,
        ): PthreadAttrT =
            PthreadAttrT(
                pthreadAttrpCtorArg = pthreadAttrp,
            )
    }
}

public open class PthreadMutexT(
    public var pthreadMutexFlag1: UShort,
    public var pthreadMutexFlag2: UByte,
    public var pthreadMutexCeiling: UByte,
    public var pthreadMutexType: UShort,
    public var pthreadMutexMagic: UShort,
    public var pthreadMutexLock: ULong,
    public var pthreadMutexData: ULong,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(pthreadMutexFlag1, pthreadMutexFlag2, pthreadMutexCeiling, pthreadMutexType, pthreadMutexMagic, pthreadMutexLock, pthreadMutexData)

    override fun toString(): String = "pthread_mutex_t { __pthread_mutex_flag1: $pthreadMutexFlag1, __pthread_mutex_flag2: $pthreadMutexFlag2, __pthread_mutex_ceiling: $pthreadMutexCeiling, __pthread_mutex_type: $pthreadMutexType, __pthread_mutex_magic: $pthreadMutexMagic, __pthread_mutex_lock: $pthreadMutexLock, __pthread_mutex_data: $pthreadMutexData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("pthreadMutexFlag1", 2L, 2L),
                            FieldSpec("pthreadMutexFlag2", 1L, 1L),
                            FieldSpec("pthreadMutexCeiling", 1L, 1L),
                            FieldSpec("pthreadMutexType", 2L, 2L),
                            FieldSpec("pthreadMutexMagic", 2L, 2L),
                            FieldSpec("pthreadMutexLock", 8L, 8L),
                            FieldSpec("pthreadMutexData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.pthreadMutexFlag1)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.pthreadMutexFlag2)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.pthreadMutexCeiling)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.pthreadMutexType)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.pthreadMutexMagic)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pthreadMutexLock)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pthreadMutexData)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT internal constructor(
    pthreadMutexattrpCtorArg: MutPtr,
) {
    public var pthreadMutexattrp: MutPtr = pthreadMutexattrpCtorArg
        internal set

    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(pthreadMutexattrp)

    override fun toString(): String = "pthread_mutexattr_t { __pthread_mutexattrp: $pthreadMutexattrp }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("pthreadMutexattrp", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pthreadMutexattrp)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT

        public operator fun invoke(
            pthreadMutexattrp: MutPtr,
        ): PthreadMutexattrT =
            PthreadMutexattrT(
                pthreadMutexattrpCtorArg = pthreadMutexattrp,
            )
    }
}

public open class PthreadCondT(
    public var pthreadCondFlag: UByteArray,
    public var pthreadCondType: UShort,
    public var pthreadCondMagic: UShort,
    public var pthreadCondData: ULong,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(pthreadCondFlag.copyOf(), pthreadCondType, pthreadCondMagic, pthreadCondData)

    override fun toString(): String = "pthread_cond_t { __pthread_cond_flag: ${pthreadCondFlag.asList()}, __pthread_cond_type: $pthreadCondType, __pthread_cond_magic: $pthreadCondMagic, __pthread_cond_data: $pthreadCondData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("pthreadCondFlag", 4L, 1L),
                            FieldSpec("pthreadCondType", 2L, 2L),
                            FieldSpec("pthreadCondMagic", 2L, 2L),
                            FieldSpec("pthreadCondData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr, value.pthreadCondFlag)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.pthreadCondType)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.pthreadCondMagic)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pthreadCondData)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT internal constructor(
    pthreadCondattrpCtorArg: MutPtr,
) {
    public var pthreadCondattrp: MutPtr = pthreadCondattrpCtorArg
        internal set

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(pthreadCondattrp)

    override fun toString(): String = "pthread_condattr_t { __pthread_condattrp: $pthreadCondattrp }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("pthreadCondattrp", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pthreadCondattrp)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT

        public operator fun invoke(
            pthreadCondattrp: MutPtr,
        ): PthreadCondattrT =
            PthreadCondattrT(
                pthreadCondattrpCtorArg = pthreadCondattrp,
            )
    }
}

public open class PthreadRwlockT internal constructor(
    public var pthreadRwlockReaders: Int,
    public var pthreadRwlockType: UShort,
    public var pthreadRwlockMagic: UShort,
    pthreadRwlockMutexCtorArg: PthreadMutexT,
    pthreadRwlockReadercvCtorArg: PthreadCondT,
    pthreadRwlockWritercvCtorArg: PthreadCondT,
) {
    public var pthreadRwlockMutex: PthreadMutexT = pthreadRwlockMutexCtorArg
        internal set

    public var pthreadRwlockReadercv: PthreadCondT = pthreadRwlockReadercvCtorArg
        internal set

    public var pthreadRwlockWritercv: PthreadCondT = pthreadRwlockWritercvCtorArg
        internal set

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(pthreadRwlockReaders, pthreadRwlockType, pthreadRwlockMagic, pthreadRwlockMutex.clone(), pthreadRwlockReadercv.clone(), pthreadRwlockWritercv.clone())

    override fun toString(): String = "pthread_rwlock_t { __pthread_rwlock_readers: $pthreadRwlockReaders, __pthread_rwlock_type: $pthreadRwlockType, __pthread_rwlock_magic: $pthreadRwlockMagic, __pthread_rwlock_mutex: $pthreadRwlockMutex, __pthread_rwlock_readercv: $pthreadRwlockReadercv, __pthread_rwlock_writercv: $pthreadRwlockWritercv }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("pthreadRwlockReaders", 4L, 4L),
                            FieldSpec("pthreadRwlockType", 2L, 2L),
                            FieldSpec("pthreadRwlockMagic", 2L, 2L),
                            FieldSpec("pthreadRwlockMutex", 24L, 8L),
                            FieldSpec("pthreadRwlockReadercv", 16L, 8L),
                            FieldSpec("pthreadRwlockWritercv", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PthreadMutexT.typeLayout()).readNative(addr + 8L),
                        (PthreadCondT.typeLayout()).readNative(addr + 32L),
                        (PthreadCondT.typeLayout()).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pthreadRwlockReaders)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.pthreadRwlockType)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.pthreadRwlockMagic)
                    (PthreadMutexT.typeLayout()).writeNative(addr + 8L, value.pthreadRwlockMutex)
                    (PthreadCondT.typeLayout()).writeNative(addr + 32L, value.pthreadRwlockReadercv)
                    (PthreadCondT.typeLayout()).writeNative(addr + 48L, value.pthreadRwlockWritercv)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT

        public operator fun invoke(
            pthreadRwlockReaders: Int,
            pthreadRwlockType: UShort,
            pthreadRwlockMagic: UShort,
            pthreadRwlockMutex: PthreadMutexT,
            pthreadRwlockReadercv: PthreadCondT,
            pthreadRwlockWritercv: PthreadCondT,
        ): PthreadRwlockT =
            PthreadRwlockT(
                pthreadRwlockReaders = pthreadRwlockReaders,
                pthreadRwlockType = pthreadRwlockType,
                pthreadRwlockMagic = pthreadRwlockMagic,
                pthreadRwlockMutexCtorArg = pthreadRwlockMutex,
                pthreadRwlockReadercvCtorArg = pthreadRwlockReadercv,
                pthreadRwlockWritercvCtorArg = pthreadRwlockWritercv,
            )
    }
}

public open class PthreadRwlockattrT internal constructor(
    pthreadRwlockattrpCtorArg: MutPtr,
) {
    public var pthreadRwlockattrp: MutPtr = pthreadRwlockattrpCtorArg
        internal set

    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(pthreadRwlockattrp)

    override fun toString(): String = "pthread_rwlockattr_t { __pthread_rwlockattrp: $pthreadRwlockattrp }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("pthreadRwlockattrp", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pthreadRwlockattrp)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT

        public operator fun invoke(
            pthreadRwlockattrp: MutPtr,
        ): PthreadRwlockattrT =
            PthreadRwlockattrT(
                pthreadRwlockattrpCtorArg = pthreadRwlockattrp,
            )
    }
}

public open class Dirent(
    public var dIno: InoT,
    public var dOff: OffT,
    public var dReclen: UShort,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOff, dReclen, dName.toMutableList())

    override fun toString(): String = "dirent { d_ino: $dIno, d_off: $dOff, d_reclen: $dReclen, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("dOff", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dName", 3L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dIno")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dOff")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dReclen")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dName")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dIno"), value.dIno)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dOff"), value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dReclen"), value.dReclen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dName"), value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class GlobT internal constructor(
    public var glPathc: SizeT,
    glPathvCtorArg: MutPtr,
    public var glOffs: SizeT,
    unused1CtorArg: MutPtr,
    public var unused2: CInt,
) {
    public var glPathv: MutPtr = glPathvCtorArg
        internal set

    public var unused1: MutPtr = unused1CtorArg
        internal set

    public open fun clone(): GlobT = GlobT(glPathc, glPathv, glOffs, unused1, unused2)

    override fun toString(): String = "glob_t { gl_pathc: $glPathc, gl_pathv: $glPathv, gl_offs: $glOffs, __unused1: $unused1, __unused2: $unused2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("glOffs", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GlobT(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc"), value.glPathc)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv"), value.glPathv)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs"), value.glOffs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<GlobT> = TYPE_LAYOUT

        public operator fun invoke(
            glPathc: SizeT,
            glPathv: MutPtr,
            glOffs: SizeT,
            unused1: MutPtr,
            unused2: CInt,
        ): GlobT =
            GlobT(
                glPathc = glPathc,
                glPathvCtorArg = glPathv,
                glOffs = glOffs,
                unused1CtorArg = unused1,
                unused2 = unused2,
            )
    }
}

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

public open class SigsetT(
    public var bits: UIntArray,
) {
    public open fun clone(): SigsetT = SigsetT(bits.copyOf())

    override fun toString(): String = "sigset_t { bits: ${bits.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("bits", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saFlags: CInt,
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
) {
    public open fun clone(): Sigaction = Sigaction(saFlags, saSigaction, saMask)

    override fun toString(): String = "sigaction { sa_flags: $saFlags, sa_sigaction: $saSigaction, sa_mask: $saMask }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigaction> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigaction",
                    fields =
                        listOf(
                            FieldSpec("saFlags", 4L, 4L),
                            FieldSpec("saSigaction", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("saMask", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigaction")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.saFlags)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigaction"), value.saSigaction)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask"), value.saMask)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigaction> = TYPE_LAYOUT
    }
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssSize: SizeT,
    public var ssFlags: CInt,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssSize, ssFlags)

    override fun toString(): String = "stack_t { ss_sp: $ssSp, ss_size: $ssSize, ss_flags: $ssFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize"), value.ssSize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags"), value.ssFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssSize: SizeT,
            ssFlags: CInt,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssSize = ssSize,
                ssFlags = ssFlags,
            )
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
    public var fFstr: MutableList<CChar>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fBasetype.toMutableList(), fFlag, fNamemax, fFstr.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_basetype: $fBasetype, f_flag: $fFlag, f_namemax: $fNamemax, f_fstr: $fFstr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBasetype", 16L, 1L),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFstr", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBasetype")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstr")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBasetype"), value.fBasetype)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstr"), value.fFstr)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class SendfilevecT(
    public var sfvFd: CInt,
    public var sfvFlag: CUint,
    public var sfvOff: OffT,
    public var sfvLen: SizeT,
) {
    public open fun clone(): SendfilevecT = SendfilevecT(sfvFd, sfvFlag, sfvOff, sfvLen)

    override fun toString(): String = "sendfilevec_t { sfv_fd: $sfvFd, sfv_flag: $sfvFlag, sfv_off: $sfvOff, sfv_len: $sfvLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SendfilevecT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SendfilevecT",
                    fields =
                        listOf(
                            FieldSpec("sfvFd", 4L, 4L),
                            FieldSpec("sfvFlag", 4L, 4L),
                            FieldSpec("sfvOff", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("sfvLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SendfilevecT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sfvOff")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sfvLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.sfvFd)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.sfvFlag)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sfvOff"), value.sfvOff)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sfvLen"), value.sfvLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<SendfilevecT> = TYPE_LAYOUT
    }
}

public open class SchedParam(
    public var schedPriority: CInt,
    public var schedPad: MutableList<CInt>,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, schedPad.toMutableList())

    override fun toString(): String = "sched_param { sched_priority: $schedPriority, sched_pad: $schedPad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("schedPad", 32L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 8)).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.schedPriority)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 8)).writeNative(addr + 4L, value.schedPad)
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

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stFstype: MutableList<CChar>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stBlksize, stBlocks, stFstype.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_blksize: $stBlksize, st_blocks: $stBlocks, st_fstype: $stFstype }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stIno", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stSize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stFstype", ((ST_FSTYPSZ.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (ST_FSTYPSZ.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFstype")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev"), value.stDev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno"), value.stIno)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode"), value.stMode)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink"), value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid"), value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid"), value.stGid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev"), value.stRdev)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (ST_FSTYPSZ.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFstype"), value.stFstype)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: MutableList<CcT>,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc.toMutableList())

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_cc: $cCc }"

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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 16L, value.cCc)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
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

public open class SemT(
    public var semCount: UInt,
    public var semType: UShort,
    public var semMagic: UShort,
    public var semPad1: ULongArray,
    public var semPad2: ULongArray,
) {
    public open fun clone(): SemT = SemT(semCount, semType, semMagic, semPad1.copyOf(), semPad2.copyOf())

    override fun toString(): String = "sem_t { sem_count: $semCount, sem_type: $semType, sem_magic: $semMagic, sem_pad1: ${semPad1.asList()}, sem_pad2: ${semPad2.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("semCount", 4L, 4L),
                            FieldSpec("semType", 2L, 2L),
                            FieldSpec("semMagic", 2L, 2L),
                            FieldSpec("semPad1", 24L, 8L),
                            FieldSpec("semPad2", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveArrayLayouts.uLongArray(3)).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uLongArray(2)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.semCount)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.semType)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.semMagic)
                    (PrimitiveArrayLayouts.uLongArray(3)).writeNative(addr + 8L, value.semPad1)
                    (PrimitiveArrayLayouts.uLongArray(2)).writeNative(addr + 32L, value.semPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lStart: OffT,
    public var lLen: OffT,
    public var lSysid: CInt,
    public var lPid: PidT,
    public var lPad: MutableList<CLong>,
) {
    public open fun clone(): Flock = Flock(lType, lWhence, lStart, lLen, lSysid, lPid, lPad.toMutableList())

    override fun toString(): String = "flock { l_type: $lType, l_whence: $lWhence, l_start: $lStart, l_len: $lLen, l_sysid: $lSysid, l_pid: $lPid, l_pad: $lPad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lStart", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("lLen", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("lSysid", 4L, 4L),
                            FieldSpec("lPid", 4L, 4L),
                            FieldSpec("lPad", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lStart")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lLen")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lSysid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPid")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPad")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lStart"), value.lStart)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lLen"), value.lLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lSysid"), value.lSysid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPid"), value.lPid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPad"), value.lPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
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

public open class MqAttr(
    public var mqFlags: CLong,
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqCurmsgs: CLong,
    public var pad: MutableList<CInt>,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs, pad.toMutableList())

    override fun toString(): String = "mq_attr { mq_flags: $mqFlags, mq_maxmsg: $mqMaxmsg, mq_msgsize: $mqMsgsize, mq_curmsgs: $mqCurmsgs, _pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqFlags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqMaxmsg", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqMsgsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqCurmsgs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad", 48L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 12)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags"), value.mqFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg"), value.mqMaxmsg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize"), value.mqMsgsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs"), value.mqCurmsgs)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 12)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class PortEvent internal constructor(
    public var portevEvents: CInt,
    public var portevSource: CUshort,
    public var portevPad: CUshort,
    public var portevObject: UintptrT,
    portevUserCtorArg: MutPtr,
) {
    public var portevUser: MutPtr = portevUserCtorArg
        internal set

    public open fun clone(): PortEvent = PortEvent(portevEvents, portevSource, portevPad, portevObject, portevUser)

    override fun toString(): String = "port_event { portev_events: $portevEvents, portev_source: $portevSource, portev_pad: $portevPad, portev_object: $portevObject, portev_user: $portevUser }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PortEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PortEvent",
                    fields =
                        listOf(
                            FieldSpec("portevEvents", 4L, 4L),
                            FieldSpec("portevSource", 2L, 2L),
                            FieldSpec("portevPad", 2L, 2L),
                            FieldSpec("portevObject", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("portevUser", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PortEvent(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("portevObject")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("portevUser")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.portevEvents)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.portevSource)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.portevPad)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("portevObject"), value.portevObject)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("portevUser"), value.portevUser)
                },
            )

        public fun typeLayout(): StructTypeLayout<PortEvent> = TYPE_LAYOUT

        public operator fun invoke(
            portevEvents: CInt,
            portevSource: CUshort,
            portevPad: CUshort,
            portevObject: UintptrT,
            portevUser: MutPtr,
        ): PortEvent =
            PortEvent(
                portevEvents = portevEvents,
                portevSource = portevSource,
                portevPad = portevPad,
                portevObject = portevObject,
                portevUserCtorArg = portevUser,
            )
    }
}

public open class PortNotify internal constructor(
    public var portnfyPort: CInt,
    portnfyUserCtorArg: MutPtr,
) {
    public var portnfyUser: MutPtr = portnfyUserCtorArg
        internal set

    public open fun clone(): PortNotify = PortNotify(portnfyPort, portnfyUser)

    override fun toString(): String = "port_notify { portnfy_port: $portnfyPort, portnfy_user: $portnfyUser }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PortNotify> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PortNotify",
                    fields =
                        listOf(
                            FieldSpec("portnfyPort", 4L, 4L),
                            FieldSpec("portnfyUser", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PortNotify(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.portnfyPort)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.portnfyUser)
                },
            )

        public fun typeLayout(): StructTypeLayout<PortNotify> = TYPE_LAYOUT

        public operator fun invoke(
            portnfyPort: CInt,
            portnfyUser: MutPtr,
        ): PortNotify =
            PortNotify(
                portnfyPort = portnfyPort,
                portnfyUserCtorArg = portnfyUser,
            )
    }
}

public open class AioResultT(
    public var aioReturn: SsizeT,
    public var aioErrno: CInt,
) {
    public open fun clone(): AioResultT = AioResultT(aioReturn, aioErrno)

    override fun toString(): String = "aio_result_t { aio_return: $aioReturn, aio_errno: $aioErrno }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AioResultT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AioResultT",
                    fields =
                        listOf(
                            FieldSpec("aioReturn", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("aioErrno", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AioResultT(
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReturn")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioErrno")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReturn"), value.aioReturn)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioErrno"), value.aioErrno)
                },
            )

        public fun typeLayout(): StructTypeLayout<AioResultT> = TYPE_LAYOUT
    }
}

public open class ExitStatus(
    public var eTermination: CShort,
    public var eExit: CShort,
) {
    public open fun clone(): ExitStatus = ExitStatus(eTermination, eExit)

    override fun toString(): String = "exit_status { e_termination: $eTermination, e_exit: $eExit }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ExitStatus> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ExitStatus",
                    fields =
                        listOf(
                            FieldSpec("eTermination", 2L, 2L),
                            FieldSpec("eExit", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ExitStatus(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.eTermination)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.eExit)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExitStatus> = TYPE_LAYOUT
    }
}

public open class Utmp(
    public var utUser: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utLine: MutableList<CChar>,
    public var utPid: CShort,
    public var utType: CShort,
    public var utExit: ExitStatus,
    public var utTime: TimeT,
) {
    public open fun clone(): Utmp = Utmp(utUser.toMutableList(), utId.toMutableList(), utLine.toMutableList(), utPid, utType, utExit, utTime)

    override fun toString(): String = "utmp { ut_user: $utUser, ut_id: $utId, ut_line: $utLine, ut_pid: $utPid, ut_type: $utType, ut_exit: $utExit, ut_time: $utTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmp",
                    fields =
                        listOf(
                            FieldSpec("utUser", 8L, 1L),
                            FieldSpec("utId", 4L, 1L),
                            FieldSpec("utLine", 12L, 1L),
                            FieldSpec("utPid", 2L, 2L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utExit", 4L, 2L),
                            FieldSpec("utTime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmp(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).readNative(addr + 8L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).readNative(addr + 12L).toMutableList(),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 26L),
                        (ExitStatus.typeLayout()).readNative(addr + 28L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).writeNative(addr, value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).writeNative(addr + 8L, value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).writeNative(addr + 12L, value.utLine)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 24L, value.utPid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 26L, value.utType)
                    (ExitStatus.typeLayout()).writeNative(addr + 28L, value.utExit)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTime"), value.utTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmp> = TYPE_LAYOUT
    }
}

public open class Timex(
    public var modes: UInt,
    public var offset: Int,
    public var freq: Int,
    public var maxerror: Int,
    public var esterror: Int,
    public var status: Int,
    public var constant: Int,
    public var precision: Int,
    public var tolerance: Int,
    public var ppsfreq: Int,
    public var jitter: Int,
    public var shift: Int,
    public var stabil: Int,
    public var jitcnt: Int,
    public var calcnt: Int,
    public var errcnt: Int,
    public var stbcnt: Int,
) {
    public open fun clone(): Timex = Timex(modes, offset, freq, maxerror, esterror, status, constant, precision, tolerance, ppsfreq, jitter, shift, stabil, jitcnt, calcnt, errcnt, stbcnt)

    override fun toString(): String = "timex { modes: $modes, offset: $offset, freq: $freq, maxerror: $maxerror, esterror: $esterror, status: $status, constant: $constant, precision: $precision, tolerance: $tolerance, ppsfreq: $ppsfreq, jitter: $jitter, shift: $shift, stabil: $stabil, jitcnt: $jitcnt, calcnt: $calcnt, errcnt: $errcnt, stbcnt: $stbcnt }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timex",
                    fields =
                        listOf(
                            FieldSpec("modes", 4L, 4L),
                            FieldSpec("offset", 4L, 4L),
                            FieldSpec("freq", 4L, 4L),
                            FieldSpec("maxerror", 4L, 4L),
                            FieldSpec("esterror", 4L, 4L),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("constant", 4L, 4L),
                            FieldSpec("precision", 4L, 4L),
                            FieldSpec("tolerance", 4L, 4L),
                            FieldSpec("ppsfreq", 4L, 4L),
                            FieldSpec("jitter", 4L, 4L),
                            FieldSpec("shift", 4L, 4L),
                            FieldSpec("stabil", 4L, 4L),
                            FieldSpec("jitcnt", 4L, 4L),
                            FieldSpec("calcnt", 4L, 4L),
                            FieldSpec("errcnt", 4L, 4L),
                            FieldSpec("stbcnt", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timex(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 52L),
                        (PrimitiveLayouts.I32).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + 60L),
                        (PrimitiveLayouts.I32).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.modes)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.offset)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.freq)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.maxerror)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.esterror)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.status)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.constant)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.precision)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.tolerance)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.ppsfreq)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.jitter)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.shift)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.stabil)
                    (PrimitiveLayouts.I32).writeNative(addr + 52L, value.jitcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + 56L, value.calcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + 60L, value.errcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + 64L, value.stbcnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timex> = TYPE_LAYOUT
    }
}

public open class Ntptimeval(
    public var time: Timeval,
    public var maxerror: Int,
    public var esterror: Int,
) {
    public open fun clone(): Ntptimeval = Ntptimeval(time.clone(), maxerror, esterror)

    override fun toString(): String = "ntptimeval { time: $time, maxerror: $maxerror, esterror: $esterror }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ntptimeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ntptimeval",
                    fields =
                        listOf(
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("maxerror", 4L, 4L),
                            FieldSpec("esterror", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ntptimeval(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror"), value.maxerror)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror"), value.esterror)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ntptimeval> = TYPE_LAYOUT
    }
}

public open class MmapobjResultT internal constructor(
    mrAddrCtorArg: CaddrT,
    public var mrMsize: SizeT,
    public var mrFsize: SizeT,
    public var mrOffset: SizeT,
    public var mrProt: CUint,
    public var mrFlags: CUint,
) {
    public var mrAddr: CaddrT = mrAddrCtorArg
        internal set

    public open fun clone(): MmapobjResultT = MmapobjResultT(mrAddr, mrMsize, mrFsize, mrOffset, mrProt, mrFlags)

    override fun toString(): String = "mmapobj_result_t { mr_addr: $mrAddr, mr_msize: $mrMsize, mr_fsize: $mrFsize, mr_offset: $mrOffset, mr_prot: $mrProt, mr_flags: $mrFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MmapobjResultT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MmapobjResultT",
                    fields =
                        listOf(
                            FieldSpec("mrAddr", 8L, 8L),
                            FieldSpec("mrMsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("mrFsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("mrOffset", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("mrProt", 4L, 4L),
                            FieldSpec("mrFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MmapobjResultT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrMsize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrFsize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrOffset")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrProt")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.mrAddr)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrMsize"), value.mrMsize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrFsize"), value.mrFsize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrOffset"), value.mrOffset)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrProt"), value.mrProt)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mrFlags"), value.mrFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<MmapobjResultT> = TYPE_LAYOUT

        public operator fun invoke(
            mrAddr: CaddrT,
            mrMsize: SizeT,
            mrFsize: SizeT,
            mrOffset: SizeT,
            mrProt: CUint,
            mrFlags: CUint,
        ): MmapobjResultT =
            MmapobjResultT(
                mrAddrCtorArg = mrAddr,
                mrMsize = mrMsize,
                mrFsize = mrFsize,
                mrOffset = mrOffset,
                mrProt = mrProt,
                mrFlags = mrFlags,
            )
    }
}

public open class LgrpAffinityArgsT(
    public var idtype: IdtypeT,
    public var id: IdT,
    public var lgrp: LgrpIdT,
    public var aff: LgrpAffinityT,
) {
    public open fun clone(): LgrpAffinityArgsT = LgrpAffinityArgsT(idtype, id, lgrp, aff)

    override fun toString(): String = "lgrp_affinity_args_t { idtype: $idtype, id: $id, lgrp: $lgrp, aff: $aff }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LgrpAffinityArgsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LgrpAffinityArgsT",
                    fields =
                        listOf(
                            FieldSpec("idtype", 4L, 4L),
                            FieldSpec("id", 4L, 4L),
                            FieldSpec("lgrp", 4L, 4L),
                            FieldSpec("aff", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LgrpAffinityArgsT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.idtype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.id)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.lgrp)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.aff)
                },
            )

        public fun typeLayout(): StructTypeLayout<LgrpAffinityArgsT> = TYPE_LAYOUT
    }
}

public open class ProcessorInfoT(
    public var piState: CInt,
    public var piProcessorType: MutableList<CChar>,
    public var piFputypes: MutableList<CChar>,
    public var piClock: CInt,
) {
    public open fun clone(): ProcessorInfoT = ProcessorInfoT(piState, piProcessorType.toMutableList(), piFputypes.toMutableList(), piClock)

    override fun toString(): String = "processor_info_t { pi_state: $piState, pi_processor_type: $piProcessorType, pi_fputypes: $piFputypes, pi_clock: $piClock }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcessorInfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcessorInfoT",
                    fields =
                        listOf(
                            FieldSpec("piState", 4L, 4L),
                            FieldSpec("piProcessorType", ((PI_TYPELEN.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("piFputypes", ((PI_FPUTYPE.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("piClock", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcessorInfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PI_TYPELEN.toUsize()).toIndex())).readNative(addr + 4L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PI_FPUTYPE.toUsize()).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("piFputypes")).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("piClock")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.piState)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PI_TYPELEN.toUsize()).toIndex())).writeNative(addr + 4L, value.piProcessorType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PI_FPUTYPE.toUsize()).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("piFputypes"), value.piFputypes)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("piClock"), value.piClock)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcessorInfoT> = TYPE_LAYOUT
    }
}

public open class Option internal constructor(
    nameCtorArg: ConstPtr,
    public var hasArg: CInt,
    flagCtorArg: MutPtr,
    public var value: CInt,
) {
    public var name: ConstPtr = nameCtorArg
        internal set

    public var flag: MutPtr = flagCtorArg
        internal set

    public open fun clone(): Option = Option(name, hasArg, flag, value)

    override fun toString(): String = "option { name: $name, has_arg: $hasArg, flag: $flag, val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Option> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Option",
                    fields =
                        listOf(
                            FieldSpec("name", 8L, 8L),
                            FieldSpec("hasArg", 4L, 4L),
                            FieldSpec("flag", 8L, 8L),
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Option(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.name)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.hasArg)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.flag)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<Option> = TYPE_LAYOUT

        public operator fun invoke(
            name: ConstPtr,
            hasArg: CInt,
            flag: MutPtr,
            value: CInt,
        ): Option =
            Option(
                nameCtorArg = name,
                hasArg = hasArg,
                flagCtorArg = flag,
                value = value,
            )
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
                            FieldSpec("sysname", 257L, 1L),
                            FieldSpec("nodename", 257L, 1L),
                            FieldSpec("release", 257L, 1L),
                            FieldSpec("version", 257L, 1L),
                            FieldSpec("machine", 257L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).readNative(addr + 257L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).readNative(addr + 514L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).readNative(addr + 771L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).readNative(addr + 1028L).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).writeNative(addr, value.sysname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).writeNative(addr + 257L, value.nodename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).writeNative(addr + 514L, value.release)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).writeNative(addr + 771L, value.version)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 257)).writeNative(addr + 1028L, value.machine)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var fdsBits: LongArray,
) {
    public open fun clone(): FdSet = FdSet(fdsBits.copyOf())

    override fun toString(): String = "fd_set { fds_bits: ${fdsBits.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("fdsBits", ((FD_SETSIZE / 64u).toLong() * (PrimitiveLayouts.I64).strideBytes), 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (PrimitiveArrayLayouts.longArray((FD_SETSIZE / 64u).toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray((FD_SETSIZE / 64u).toIndex())).writeNative(addr, value.fdsBits)
                },
            )

        public fun typeLayout(): StructTypeLayout<FdSet> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssAlign: Long,
    public var ssPad2: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssPad1.copyOf(), ssAlign, ssPad2.copyOf())

    override fun toString(): String = "sockaddr_storage { ss_family: $ssFamily, __ss_pad1: ${ssPad1.asList()}, __ss_align: $ssAlign, __ss_pad2: ${ssPad2.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssPad1", 6L, 1L),
                            FieldSpec("ssAlign", 8L, 8L),
                            FieldSpec("ssPad2", 240L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(240)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssAlign)
                    (PrimitiveArrayLayouts.uByteArray(240)).writeNative(addr + 16L, value.ssPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class SockaddrDl(
    public var sdlFamily: CUshort,
    public var sdlIndex: CUshort,
    public var sdlType: CUchar,
    public var sdlNlen: CUchar,
    public var sdlAlen: CUchar,
    public var sdlSlen: CUchar,
    public var sdlData: MutableList<CChar>,
) {
    public open fun clone(): SockaddrDl = SockaddrDl(sdlFamily, sdlIndex, sdlType, sdlNlen, sdlAlen, sdlSlen, sdlData.toMutableList())

    override fun toString(): String = "sockaddr_dl { sdl_family: $sdlFamily, sdl_index: $sdlIndex, sdl_type: $sdlType, sdl_nlen: $sdlNlen, sdl_alen: $sdlAlen, sdl_slen: $sdlSlen, sdl_data: $sdlData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrDl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrDl",
                    fields =
                        listOf(
                            FieldSpec("sdlFamily", 2L, 2L),
                            FieldSpec("sdlIndex", 2L, 2L),
                            FieldSpec("sdlType", 1L, 1L),
                            FieldSpec("sdlNlen", 1L, 1L),
                            FieldSpec("sdlAlen", 1L, 1L),
                            FieldSpec("sdlSlen", 1L, 1L),
                            FieldSpec("sdlData", 244L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrDl(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 6L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 7L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 244)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.sdlFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.sdlIndex)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.sdlType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.sdlNlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 6L, value.sdlAlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 7L, value.sdlSlen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 244)).writeNative(addr + 8L, value.sdlData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrDl> = TYPE_LAYOUT
    }
}

public open class Sigevent internal constructor(
    public var sigevNotify: CInt,
    public var sigevSigno: CInt,
    public var sigevValue: Sigval,
    ssSpCtorArg: MutPtr,
    sigevNotifyAttributesCtorArg: ConstPtr,
    public var sigevPad2: CInt,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public var sigevNotifyAttributes: ConstPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevNotify, sigevSigno, sigevValue.clone(), ssSp, sigevNotifyAttributes, sigevPad2)

    override fun toString(): String = "sigevent { sigev_notify: $sigevNotify, sigev_signo: $sigevSigno, sigev_value: $sigevValue, ss_sp: $ssSp, sigev_notify_attributes: $sigevNotifyAttributes, __sigev_pad2: $sigevPad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigevent",
                    fields =
                        listOf(
                            FieldSpec("sigevNotify", 4L, 4L),
                            FieldSpec("sigevSigno", 4L, 4L),
                            FieldSpec("sigevValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("sigevNotifyAttributes", 8L, 8L),
                            FieldSpec("sigevPad2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigevent(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSp")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyAttributes")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevPad2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.sigevNotify)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.sigevSigno)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue"), value.sigevValue)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSp"), value.ssSp)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyAttributes"), value.sigevNotifyAttributes)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevPad2"), value.sigevPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigevent> = TYPE_LAYOUT

        public operator fun invoke(
            sigevNotify: CInt,
            sigevSigno: CInt,
            sigevValue: Sigval,
            ssSp: MutPtr,
            sigevNotifyAttributes: ConstPtr,
            sigevPad2: CInt,
        ): Sigevent =
            Sigevent(
                sigevNotify = sigevNotify,
                sigevSigno = sigevSigno,
                sigevValue = sigevValue,
                ssSpCtorArg = ssSp,
                sigevNotifyAttributesCtorArg = sigevNotifyAttributes,
                sigevPad2 = sigevPad2,
            )
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siCode: CInt,
    public var siErrno: CInt,
    public var siPad: CInt,
    public var dataPad: MutableList<CInt>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siCode, siErrno, siPad, dataPad.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_code: $siCode, si_errno: $siErrno, si_pad: $siPad, __data_pad: $dataPad }"

    /**
     * The siginfoT will have differing contents based on the delivered signal.  Based on
     * `siSigno`, this determines how many of the `cInt` pad fields contain valid data
     * exposed by the C unions.
     *
     * It is not yet exhausitive for the OS-defined types, and defaults to assuming the
     * entire data pad area is "valid" for otherwise unrecognized signal numbers.
     */
    public open fun dataFieldCount(): Usize =
        when (this.siSigno) {
            SIGSEGV, SIGBUS, SIGILL, SIGTRAP, SIGFPE -> {
                sizeOf<SiginfoFault>(typeLayoutT = SiginfoFault.typeLayout()) / sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.C_INT)
            }
            SIGCLD -> sizeOf<SiginfoSigcld>(typeLayoutT = SiginfoSigcld.typeLayout()) / sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.C_INT)
            SIGHUP, SIGINT, SIGQUIT, SIGABRT, SIGSYS, SIGPIPE, SIGALRM, SIGTERM, SIGUSR1, SIGUSR2, SIGPWR, SIGWINCH, SIGURG -> sizeOf<SiginfoKill>(typeLayoutT = SiginfoKill.typeLayout()) / sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.C_INT)
            else -> SIGINFO_DATA_SIZE
        }

    public open fun eq(other: SiginfoT): Boolean =
        if (this.siSigno == other.siSigno && this.siCode == other.siCode && this.siErrno == other.siErrno) {
            // Note(solarish): The `siPad` field in the 64-bit version of the struct is ignored
            // (for now) when doing comparisons.
            val fieldCount = this.dataFieldCount()
            (((this.dataPad).subList(0, fieldCount.toIndex())).zip(((other.dataPad).subList(0, fieldCount.toIndex())))).all({ (a, b) -> a == b })
        } else {
            false
        }

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.siSigno).hashCode()
        state = 31 * state + (this.siCode).hashCode()
        state = 31 * state + (this.siErrno).hashCode()
        // Note(solarish): The `siPad` field in the 64-bit version of the struct is ignored
        // (for now) when doing hashing.
        val fieldCount = this.dataFieldCount()
        state = 31 * state + (((this.dataPad).subList(0, fieldCount.toIndex()))).hashCode()
        return state
    }

    public open fun <T> sidata(typeLayoutT: TypeLayout<T> = NativeHandleTypeLayout()): T = (typeLayoutT).readNative((((constPtrFromRustCast((this.dataPad))).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun siAddr(): MutPtr {
        val sifault: SiginfoFault = this.sidata()
        return sifault.addr
    }

    public open fun siUid(): UidT {
        val kill: SiginfoKill = this.sidata()
        return kill.value.uid
    }

    public open fun siValue(): Sigval {
        val kill: SiginfoKill = this.sidata()
        return kill.value.value
    }

    public open fun siPid(): PidT {
        val sigcld: SiginfoSigcld = this.sidata()
        return sigcld.pid
    }

    public open fun siStatus(): CInt {
        val sigcld: SiginfoSigcld = this.sidata()
        return sigcld.value.status
    }

    public open fun siUtime(): CLong {
        val sigcld: SiginfoSigcld = this.sidata()
        return sigcld.value.utime
    }

    public open fun siStime(): CLong {
        val sigcld: SiginfoSigcld = this.sidata()
        return sigcld.value.stime
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is SiginfoT -> this.eq(other)
            else -> false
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
                            FieldSpec("siPad", 4L, 4L),
                            FieldSpec("dataPad", ((SIGINFO_DATA_SIZE).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, SIGINFO_DATA_SIZE.toIndex())).readNative(addr + 16L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.siPad)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, SIGINFO_DATA_SIZE.toIndex())).writeNative(addr + 16L, value.dataPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Pad128T(
    // pub _q in this structure would be a "long double", of 16 bytes
    public var l: IntArray? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "pad128_t").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: Pad128T): Boolean = this.l.contentEquals(other.l)

    public override fun hashCode(): Int {
        var state = 0
        run {
            // Note(solarish): state.writeI64(self._q as i64);
            state = 31 * state + (this.l!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Pad128T -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<Pad128T> =
            object : TypeLayout<Pad128T> {
                override val alignBytes: Long = listOf((PrimitiveArrayLayouts.intArray(4)).alignBytes, 16L).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveArrayLayouts.intArray(4)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Pad128T =
                    Pad128T(l = (PrimitiveArrayLayouts.intArray(4)).readNative(addr))
                override fun writeNative(addr: Long, value: Pad128T) {
                    value.l?.let { (PrimitiveArrayLayouts.intArray(4)).writeNative(addr, it) }
                }
            }
    }
}

public open class Upad128T(
    // pub _q in this structure would be a "long double", of 16 bytes
    public var l: UIntArray? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "upad128_t").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: Upad128T): Boolean = this.l.contentEquals(other.l)

    public override fun hashCode(): Int {
        var state = 0
        run {
            // Note(solarish): state.writeI64(self._q as i64);
            state = 31 * state + (this.l!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Upad128T -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<Upad128T> =
            object : TypeLayout<Upad128T> {
                override val alignBytes: Long = listOf((PrimitiveArrayLayouts.uIntArray(4)).alignBytes, 16L).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveArrayLayouts.uIntArray(4)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Upad128T =
                    Upad128T(l = (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr))
                override fun writeNative(addr: Long, value: Upad128T) {
                    value.l?.let { (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, it) }
                }
            }
    }
}

public open class SiginfoFault internal constructor(
    addrCtorArg: MutPtr,
    public var trapno: CInt,
    pcCtorArg: MutPtr,
) {
    public var addr: MutPtr = addrCtorArg
        internal set

    public var pc: MutPtr = pcCtorArg
        internal set

    public open fun clone(): SiginfoFault = SiginfoFault(addr, trapno, pc)

    override fun toString(): String = "siginfo_fault { addr: $addr, trapno: $trapno, pc: $pc }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoFault> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoFault",
                    fields =
                        listOf(
                            FieldSpec("addr", 8L, 8L),
                            FieldSpec("trapno", 4L, 4L),
                            FieldSpec("pc", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoFault(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.addr)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.trapno)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.pc)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoFault> = TYPE_LAYOUT

        public operator fun invoke(
            addr: MutPtr,
            trapno: CInt,
            pc: MutPtr,
        ): SiginfoFault =
            SiginfoFault(
                addrCtorArg = addr,
                trapno = trapno,
                pcCtorArg = pc,
            )
    }
}

public open class SiginfoCldval(
    public var utime: ClockT,
    public var status: CInt,
    public var stime: ClockT,
) {
    public open fun clone(): SiginfoCldval = SiginfoCldval(utime, status, stime)

    override fun toString(): String = "siginfo_cldval { utime: $utime, status: $status, stime: $stime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoCldval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoCldval",
                    fields =
                        listOf(
                            FieldSpec("utime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("stime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoCldval(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stime")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utime"), value.utime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status"), value.status)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stime"), value.stime)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoCldval> = TYPE_LAYOUT
    }
}

public open class SiginfoKillval internal constructor(
    public var uid: UidT,
    public var value: Sigval,
    padCtorArg: MutPtr,
) {
    // Pad out to match the SIGCLD value size
    public var pad: MutPtr = padCtorArg
        internal set

    public open fun clone(): SiginfoKillval = SiginfoKillval(uid, value.clone(), pad)

    override fun toString(): String = "siginfo_killval { uid: $uid, value: $value, _pad: $pad }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoKillval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoKillval",
                    fields =
                        listOf(
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("value", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("pad", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoKillval(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.uid)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoKillval> = TYPE_LAYOUT

        public operator fun invoke(
            uid: UidT,
            value: Sigval,
            pad: MutPtr,
        ): SiginfoKillval =
            SiginfoKillval(
                uid = uid,
                value = value,
                padCtorArg = pad,
            )
    }
}

public open class SiginfoSigcld(
    public var pid: PidT,
    public var value: SiginfoCldval,
    public var ctid: CtidT,
    public var zoneid: ZoneidT,
) {
    public open fun clone(): SiginfoSigcld = SiginfoSigcld(pid, value, ctid, zoneid)

    override fun toString(): String = "siginfo_sigcld { pid: $pid, val: $value, ctid: $ctid, zoneid: $zoneid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoSigcld> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoSigcld",
                    fields =
                        listOf(
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("value", SiginfoCldval.typeLayout().sizeBytes, SiginfoCldval.typeLayout().alignBytes),
                            FieldSpec("ctid", 4L, 4L),
                            FieldSpec("zoneid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoSigcld(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (SiginfoCldval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ctid")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("zoneid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pid)
                    (SiginfoCldval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ctid"), value.ctid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("zoneid"), value.zoneid)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoSigcld> = TYPE_LAYOUT
    }
}

public open class SiginfoKill(
    public var pid: PidT,
    public var value: SiginfoKillval,
    public var ctid: CtidT,
    public var zoneid: ZoneidT,
) {
    public open fun clone(): SiginfoKill = SiginfoKill(pid, value, ctid, zoneid)

    override fun toString(): String = "siginfo_kill { pid: $pid, val: $value, ctid: $ctid, zoneid: $zoneid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoKill> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoKill",
                    fields =
                        listOf(
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("value", SiginfoKillval.typeLayout().sizeBytes, SiginfoKillval.typeLayout().alignBytes),
                            FieldSpec("ctid", 4L, 4L),
                            FieldSpec("zoneid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoKill(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (SiginfoKillval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ctid")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("zoneid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pid)
                    (SiginfoKillval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ctid"), value.ctid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("zoneid"), value.zoneid)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoKill> = TYPE_LAYOUT
    }
}
