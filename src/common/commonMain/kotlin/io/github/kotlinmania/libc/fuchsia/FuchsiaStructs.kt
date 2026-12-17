@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.fuchsia

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.fuchsia.aarch64.IpcPerm
import io.github.kotlinmania.libc.fuchsia.aarch64.U64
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
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public fun interface FnCallback {
    public operator fun invoke(arg0: Sigval)
}

public fun interface FnCallback1 {
    public operator fun invoke()
}

// PUB_STRUCT
// intentionally not public, only used for fdSet
// END_PUB_CONST
public open class Group internal constructor(
    grNameCtorArg: MutPtr,
    grPasswdCtorArg: MutPtr,
    public var grGid: GidT,
    grMemCtorArg: MutPtr,
) {
    public var grName: MutPtr = grNameCtorArg
        internal set

    public var grPasswd: MutPtr = grPasswdCtorArg
        internal set

    public var grMem: MutPtr = grMemCtorArg
        internal set

    public open fun clone(): Group = Group(grName, grPasswd, grGid, grMem)

    override fun toString(): String = "group { gr_name: $grName, gr_passwd: $grPasswd, gr_gid: $grGid, gr_mem: $grMem }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Group> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Group",
                    fields =
                        listOf(
                            FieldSpec("grName", 8L, 8L),
                            FieldSpec("grPasswd", 8L, 8L),
                            FieldSpec("grGid", 4L, 4L),
                            FieldSpec("grMem", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Group(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.grName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.grPasswd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.grGid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.grMem)
                },
            )

        public fun typeLayout(): StructTypeLayout<Group> = TYPE_LAYOUT

        public operator fun invoke(
            grName: MutPtr,
            grPasswd: MutPtr,
            grGid: GidT,
            grMem: MutPtr,
        ): Group =
            Group(
                grNameCtorArg = grName,
                grPasswdCtorArg = grPasswd,
                grGid = grGid,
                grMemCtorArg = grMem,
            )
    }
}

public open class Utimbuf(
    public var actime: TimeT,
    public var modtime: TimeT,
) {
    public open fun clone(): Utimbuf = Utimbuf(actime, modtime)

    override fun toString(): String = "utimbuf { actime: $actime, modtime: $modtime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utimbuf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utimbuf",
                    fields =
                        listOf(
                            FieldSpec("actime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("modtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utimbuf(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("actime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("modtime")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("actime"), value.actime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("modtime"), value.modtime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utimbuf> = TYPE_LAYOUT
    }
}

public open class Timeval(
    public var tvSec: TimeT,
    public var tvUsec: SusecondsT,
) {
    public open fun clone(): Timeval = Timeval(tvSec, tvUsec)

    override fun toString(): String = "timeval { tv_sec: $tvSec, tv_usec: $tvUsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tvUsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvUsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec"), value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvUsec"), value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timeval> = TYPE_LAYOUT
    }
}

public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: CLong,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec)

    override fun toString(): String = "timespec { tv_sec: $tvSec, tv_nsec: $tvNsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tvNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec"), value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec"), value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

// Note(fuchsia): the rlimit and rusage related functions and types don't exist
// within zircon. Are there reasons for keeping them around?
public open class Rlimit(
    public var rlimCur: RlimT,
    public var rlimMax: RlimT,
) {
    public open fun clone(): Rlimit = Rlimit(rlimCur, rlimMax)

    override fun toString(): String = "rlimit { rlim_cur: $rlimCur, rlim_max: $rlimMax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rlimit> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rlimit",
                    fields =
                        listOf(
                            FieldSpec("rlimCur", 8L, 8L),
                            FieldSpec("rlimMax", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rlimit(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.rlimMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rlimit> = TYPE_LAYOUT
    }
}

public open class Rusage(
    public var ruUtime: Timeval,
    public var ruStime: Timeval,
    public var ruMaxrss: CLong,
    public var ruIxrss: CLong,
    public var ruIdrss: CLong,
    public var ruIsrss: CLong,
    public var ruMinflt: CLong,
    public var ruMajflt: CLong,
    public var ruNswap: CLong,
    public var ruInblock: CLong,
    public var ruOublock: CLong,
    public var ruMsgsnd: CLong,
    public var ruMsgrcv: CLong,
    public var ruNsignals: CLong,
    public var ruNvcsw: CLong,
    public var ruNivcsw: CLong,
) {
    public open fun clone(): Rusage = Rusage(ruUtime, ruStime, ruMaxrss, ruIxrss, ruIdrss, ruIsrss, ruMinflt, ruMajflt, ruNswap, ruInblock, ruOublock, ruMsgsnd, ruMsgrcv, ruNsignals, ruNvcsw, ruNivcsw)

    override fun toString(): String = "rusage { ru_utime: $ruUtime, ru_stime: $ruStime, ru_maxrss: $ruMaxrss, ru_ixrss: $ruIxrss, ru_idrss: $ruIdrss, ru_isrss: $ruIsrss, ru_minflt: $ruMinflt, ru_majflt: $ruMajflt, ru_nswap: $ruNswap, ru_inblock: $ruInblock, ru_oublock: $ruOublock, ru_msgsnd: $ruMsgsnd, ru_msgrcv: $ruMsgrcv, ru_nsignals: $ruNsignals, ru_nvcsw: $ruNvcsw, ru_nivcsw: $ruNivcsw }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rusage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rusage",
                    fields =
                        listOf(
                            FieldSpec("ruUtime", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("ruStime", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("ruMaxrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruIxrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruIdrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruIsrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMinflt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMajflt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNswap", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruInblock", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruOublock", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMsgsnd", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMsgrcv", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNsignals", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNvcsw", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNivcsw", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rusage(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruUtime")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruStime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMaxrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIxrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIdrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIsrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMinflt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMajflt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNswap")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruInblock")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruOublock")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgsnd")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgrcv")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNsignals")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNvcsw")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNivcsw")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruUtime"), value.ruUtime)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruStime"), value.ruStime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMaxrss"), value.ruMaxrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIxrss"), value.ruIxrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIdrss"), value.ruIdrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIsrss"), value.ruIsrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMinflt"), value.ruMinflt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMajflt"), value.ruMajflt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNswap"), value.ruNswap)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruInblock"), value.ruInblock)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruOublock"), value.ruOublock)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgsnd"), value.ruMsgsnd)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgrcv"), value.ruMsgrcv)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNsignals"), value.ruNsignals)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNvcsw"), value.ruNvcsw)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNivcsw"), value.ruNivcsw)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rusage> = TYPE_LAYOUT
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

public open class In6Addr(
    public var s6Addr: UByteArray,
) {
    public open fun clone(): In6Addr = In6Addr(s6Addr.copyOf())

    override fun toString(): String = "in6_addr { s6_addr: ${s6Addr.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<In6Addr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "In6Addr",
                    fields =
                        listOf(
                            FieldSpec("s6Addr", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    In6Addr(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.s6Addr)
                },
            )

        public fun typeLayout(): StructTypeLayout<In6Addr> = TYPE_LAYOUT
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

public open class IpMreqn(
    public var imrMultiaddr: InAddr,
    public var imrAddress: InAddr,
    public var imrIfindex: CInt,
) {
    public open fun clone(): IpMreqn = IpMreqn(imrMultiaddr, imrAddress, imrIfindex)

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

public open class Ipv6Mreq(
    public var ipv6mrMultiaddr: In6Addr,
    public var ipv6mrInterface: CUint,
) {
    public open fun clone(): Ipv6Mreq = Ipv6Mreq(ipv6mrMultiaddr, ipv6mrInterface)

    override fun toString(): String = "ipv6_mreq { ipv6mr_multiaddr: $ipv6mrMultiaddr, ipv6mr_interface: $ipv6mrInterface }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ipv6Mreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ipv6Mreq",
                    fields =
                        listOf(
                            FieldSpec("ipv6mrMultiaddr", 16L, 1L),
                            FieldSpec("ipv6mrInterface", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ipv6Mreq(
                        (In6Addr.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (In6Addr.typeLayout()).writeNative(addr, value.ipv6mrMultiaddr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.ipv6mrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ipv6Mreq> = TYPE_LAYOUT
    }
}

public open class Hostent internal constructor(
    hNameCtorArg: MutPtr,
    hAliasesCtorArg: MutPtr,
    public var hAddrtype: CInt,
    public var hLength: CInt,
    hAddrListCtorArg: MutPtr,
) {
    public var hName: MutPtr = hNameCtorArg
        internal set

    public var hAliases: MutPtr = hAliasesCtorArg
        internal set

    public var hAddrList: MutPtr = hAddrListCtorArg
        internal set

    public open fun clone(): Hostent = Hostent(hName, hAliases, hAddrtype, hLength, hAddrList)

    override fun toString(): String = "hostent { h_name: $hName, h_aliases: $hAliases, h_addrtype: $hAddrtype, h_length: $hLength, h_addr_list: $hAddrList }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Hostent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Hostent",
                    fields =
                        listOf(
                            FieldSpec("hName", 8L, 8L),
                            FieldSpec("hAliases", 8L, 8L),
                            FieldSpec("hAddrtype", 4L, 4L),
                            FieldSpec("hLength", 4L, 4L),
                            FieldSpec("hAddrList", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Hostent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.hName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.hAliases)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.hAddrtype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.hLength)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.hAddrList)
                },
            )

        public fun typeLayout(): StructTypeLayout<Hostent> = TYPE_LAYOUT

        public operator fun invoke(
            hName: MutPtr,
            hAliases: MutPtr,
            hAddrtype: CInt,
            hLength: CInt,
            hAddrList: MutPtr,
        ): Hostent =
            Hostent(
                hNameCtorArg = hName,
                hAliasesCtorArg = hAliases,
                hAddrtype = hAddrtype,
                hLength = hLength,
                hAddrListCtorArg = hAddrList,
            )
    }
}

public open class Iovec internal constructor(
    iovBaseCtorArg: MutPtr,
    public var iovLen: SizeT,
) {
    public var iovBase: MutPtr = iovBaseCtorArg
        internal set

    public open fun clone(): Iovec = Iovec(iovBase, iovLen)

    override fun toString(): String = "iovec { iov_base: $iovBase, iov_len: $iovLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Iovec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Iovec",
                    fields =
                        listOf(
                            FieldSpec("iovBase", 8L, 8L),
                            FieldSpec("iovLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Iovec(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.iovBase)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen"), value.iovLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Iovec> = TYPE_LAYOUT

        public operator fun invoke(
            iovBase: MutPtr,
            iovLen: SizeT,
        ): Iovec =
            Iovec(
                iovBaseCtorArg = iovBase,
                iovLen = iovLen,
            )
    }
}

public open class Pollfd(
    public var fd: CInt,
    public var events: CShort,
    public var revents: CShort,
) {
    public open fun clone(): Pollfd = Pollfd(fd, events, revents)

    override fun toString(): String = "pollfd { fd: $fd, events: $events, revents: $revents }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Pollfd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Pollfd",
                    fields =
                        listOf(
                            FieldSpec("fd", 4L, 4L),
                            FieldSpec("events", 2L, 2L),
                            FieldSpec("revents", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Pollfd(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.fd)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.events)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 6L, value.revents)
                },
            )

        public fun typeLayout(): StructTypeLayout<Pollfd> = TYPE_LAYOUT
    }
}

public open class Winsize(
    public var wsRow: CUshort,
    public var wsCol: CUshort,
    public var wsXpixel: CUshort,
    public var wsYpixel: CUshort,
) {
    public open fun clone(): Winsize = Winsize(wsRow, wsCol, wsXpixel, wsYpixel)

    override fun toString(): String = "winsize { ws_row: $wsRow, ws_col: $wsCol, ws_xpixel: $wsXpixel, ws_ypixel: $wsYpixel }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Winsize> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Winsize",
                    fields =
                        listOf(
                            FieldSpec("wsRow", 2L, 2L),
                            FieldSpec("wsCol", 2L, 2L),
                            FieldSpec("wsXpixel", 2L, 2L),
                            FieldSpec("wsYpixel", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Winsize(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.wsRow)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.wsCol)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.wsXpixel)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.wsYpixel)
                },
            )

        public fun typeLayout(): StructTypeLayout<Winsize> = TYPE_LAYOUT
    }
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

public open class Sigval internal constructor(
    sivalPtrCtorArg: MutPtr,
) {
    // Actually a union of an int and a void*
    public var sivalPtr: MutPtr = sivalPtrCtorArg
        internal set

    public open fun clone(): Sigval = Sigval(sivalPtr)

    override fun toString(): String = "sigval { sival_ptr: $sivalPtr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigval",
                    fields =
                        listOf(
                            FieldSpec("sivalPtr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigval(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.sivalPtr)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigval> = TYPE_LAYOUT

        public operator fun invoke(
            sivalPtr: MutPtr,
        ): Sigval =
            Sigval(
                sivalPtrCtorArg = sivalPtr,
            )
    }
}

// <sys/time.h>
public open class Itimerval(
    public var itInterval: Timeval,
    public var itValue: Timeval,
) {
    public open fun clone(): Itimerval = Itimerval(itInterval.clone(), itValue.clone())

    override fun toString(): String = "itimerval { it_interval: $itInterval, it_value: $itValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerval",
                    fields =
                        listOf(
                            FieldSpec("itInterval", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("itValue", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerval(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval"), value.itInterval)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue"), value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerval> = TYPE_LAYOUT
    }
}

// <sys/times.h>
public open class Tms(
    public var tmsUtime: ClockT,
    public var tmsStime: ClockT,
    public var tmsCutime: ClockT,
    public var tmsCstime: ClockT,
) {
    public open fun clone(): Tms = Tms(tmsUtime, tmsStime, tmsCutime, tmsCstime)

    override fun toString(): String = "tms { tms_utime: $tmsUtime, tms_stime: $tmsStime, tms_cutime: $tmsCutime, tms_cstime: $tmsCstime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tms> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tms",
                    fields =
                        listOf(
                            FieldSpec("tmsUtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmsStime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmsCutime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmsCstime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tms(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsUtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsStime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCutime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCstime")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsUtime"), value.tmsUtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsStime"), value.tmsStime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCutime"), value.tmsCutime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCstime"), value.tmsCstime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tms> = TYPE_LAYOUT
    }
}

public open class Servent internal constructor(
    sNameCtorArg: MutPtr,
    sAliasesCtorArg: MutPtr,
    public var sPort: CInt,
    sProtoCtorArg: MutPtr,
) {
    public var sName: MutPtr = sNameCtorArg
        internal set

    public var sAliases: MutPtr = sAliasesCtorArg
        internal set

    public var sProto: MutPtr = sProtoCtorArg
        internal set

    public open fun clone(): Servent = Servent(sName, sAliases, sPort, sProto)

    override fun toString(): String = "servent { s_name: $sName, s_aliases: $sAliases, s_port: $sPort, s_proto: $sProto }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Servent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Servent",
                    fields =
                        listOf(
                            FieldSpec("sName", 8L, 8L),
                            FieldSpec("sAliases", 8L, 8L),
                            FieldSpec("sPort", 4L, 4L),
                            FieldSpec("sProto", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Servent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.sName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.sAliases)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.sPort)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.sProto)
                },
            )

        public fun typeLayout(): StructTypeLayout<Servent> = TYPE_LAYOUT

        public operator fun invoke(
            sName: MutPtr,
            sAliases: MutPtr,
            sPort: CInt,
            sProto: MutPtr,
        ): Servent =
            Servent(
                sNameCtorArg = sName,
                sAliasesCtorArg = sAliases,
                sPort = sPort,
                sProtoCtorArg = sProto,
            )
    }
}

public open class Protoent internal constructor(
    pNameCtorArg: MutPtr,
    pAliasesCtorArg: MutPtr,
    public var pProto: CInt,
) {
    public var pName: MutPtr = pNameCtorArg
        internal set

    public var pAliases: MutPtr = pAliasesCtorArg
        internal set

    public open fun clone(): Protoent = Protoent(pName, pAliases, pProto)

    override fun toString(): String = "protoent { p_name: $pName, p_aliases: $pAliases, p_proto: $pProto }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Protoent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Protoent",
                    fields =
                        listOf(
                            FieldSpec("pName", 8L, 8L),
                            FieldSpec("pAliases", 8L, 8L),
                            FieldSpec("pProto", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Protoent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pAliases)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.pProto)
                },
            )

        public fun typeLayout(): StructTypeLayout<Protoent> = TYPE_LAYOUT

        public operator fun invoke(
            pName: MutPtr,
            pAliases: MutPtr,
            pProto: CInt,
        ): Protoent =
            Protoent(
                pNameCtorArg = pName,
                pAliasesCtorArg = pAliases,
                pProto = pProto,
            )
    }
}

public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    public var aioLioOpcode: CInt,
    public var aioReqprio: CInt,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioSigevent: Sigevent,
    tdCtorArg: MutPtr,
    public var lock: MutableList<CInt>,
    public var err: CInt,
    public var ret: SsizeT,
    public var aioOffset: OffT,
    nextCtorArg: MutPtr,
    prevCtorArg: MutPtr,
    public var dummy4: MutableList<CChar>,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var td: MutPtr = tdCtorArg
        internal set

    public var next: MutPtr = nextCtorArg
        internal set

    public var prev: MutPtr = prevCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioLioOpcode, aioReqprio, aioBuf, aioNbytes, aioSigevent.clone(), td, lock.toMutableList(), err, ret, aioOffset, next, prev, dummy4.toMutableList())

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_lio_opcode: $aioLioOpcode, aio_reqprio: $aioReqprio, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, aio_sigevent: $aioSigevent, __td: $td, __lock: $lock, __err: $err, __ret: $ret, aio_offset: $aioOffset, __next: $next, __prev: $prev, __dummy4: $dummy4 }"

    public companion object {
        public operator fun invoke(
            aioFildes: CInt,
            aioLioOpcode: CInt,
            aioReqprio: CInt,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioSigevent: Sigevent,
            td: MutPtr,
            lock: MutableList<CInt>,
            err: CInt,
            ret: SsizeT,
            aioOffset: OffT,
            next: MutPtr,
            prev: MutPtr,
            dummy4: MutableList<CChar>,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioLioOpcode = aioLioOpcode,
                aioReqprio = aioReqprio,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioSigevent = aioSigevent,
                tdCtorArg = td,
                lock = lock,
                err = err,
                ret = ret,
                aioOffset = aioOffset,
                nextCtorArg = next,
                prevCtorArg = prev,
                dummy4 = dummy4,
            )
    }
}

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saFlags: CInt,
    public var saRestorer: CFnPtr?,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask.clone(), saFlags, saRestorer)

    override fun toString(): String = "sigaction { sa_sigaction: $saSigaction, sa_mask: $saMask, sa_flags: $saFlags, sa_restorer: ${saRestorer?.let { "Some($it)" } ?: "None"} }"

    public companion object
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: MutableList<CcT>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_line: $cLine, c_cc: $cCc, __c_ispeed: $cIspeed, __c_ospeed: $cOspeed }"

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
                            FieldSpec("cLine", 1L, 1L),
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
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
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 17L).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 16L, value.cLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lStart: OffT,
    public var lLen: OffT,
    public var lPid: PidT,
) {
    public open fun clone(): Flock = Flock(lType, lWhence, lStart, lLen, lPid)

    override fun toString(): String = "flock { l_type: $lType, l_whence: $lWhence, l_start: $lStart, l_len: $lLen, l_pid: $lPid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                            FieldSpec("lPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.lPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
    }
}

public open class Ucred(
    public var pid: PidT,
    public var uid: UidT,
    public var gid: GidT,
) {
    public open fun clone(): Ucred = Ucred(pid, uid, gid)

    override fun toString(): String = "ucred { pid: $pid, uid: $uid, gid: $gid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ucred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ucred",
                    fields =
                        listOf(
                            FieldSpec("pid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ucred(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.gid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ucred> = TYPE_LAYOUT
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

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn6> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn6",
                    fields =
                        listOf(
                            FieldSpec("sin6Family", 2L, 2L),
                            FieldSpec("sin6Port", 2L, 2L),
                            FieldSpec("sin6Flowinfo", 4L, 4L),
                            FieldSpec("sin6Addr", 16L, 1L),
                            FieldSpec("sin6ScopeId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn6(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (In6Addr.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sin6Family)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sin6Port)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.sin6Flowinfo)
                    (In6Addr.typeLayout()).writeNative(addr + 8L, value.sin6Addr)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.sin6ScopeId)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn6> = TYPE_LAYOUT
    }
}

public open class SockaddrVm(
    public var svmFamily: SaFamilyT,
    public var svmReserved1: CUshort,
    public var svmPort: InPortT,
    public var svmCid: CUint,
    public var svmZero: UByteArray,
) {
    public open fun clone(): SockaddrVm = SockaddrVm(svmFamily, svmReserved1, svmPort, svmCid, svmZero.copyOf())

    override fun toString(): String = "sockaddr_vm { svm_family: $svmFamily, svm_reserved1: $svmReserved1, svm_port: $svmPort, svm_cid: $svmCid, svm_zero: ${svmZero.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrVm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrVm",
                    fields =
                        listOf(
                            FieldSpec("svmFamily", 2L, 2L),
                            FieldSpec("svmReserved1", 2L, 2L),
                            FieldSpec("svmPort", 2L, 2L),
                            FieldSpec("svmCid", 4L, 4L),
                            FieldSpec("svmZero", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrVm(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.svmFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.svmReserved1)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.svmPort)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.svmCid)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + 12L, value.svmZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrVm> = TYPE_LAYOUT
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
    public var schedSsLowPriority: CInt,
    public var schedSsReplPeriod: Timespec,
    public var schedSsInitBudget: Timespec,
    public var schedSsMaxRepl: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, schedSsLowPriority, schedSsReplPeriod.clone(), schedSsInitBudget.clone(), schedSsMaxRepl)

    override fun toString(): String = "sched_param { sched_priority: $schedPriority, sched_ss_low_priority: $schedSsLowPriority, sched_ss_repl_period: $schedSsReplPeriod, sched_ss_init_budget: $schedSsInitBudget, sched_ss_max_repl: $schedSsMaxRepl }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("schedSsLowPriority", 4L, 4L),
                            FieldSpec("schedSsReplPeriod", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("schedSsInitBudget", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("schedSsMaxRepl", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedSsReplPeriod")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedSsInitBudget")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedSsMaxRepl")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.schedPriority)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.schedSsLowPriority)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedSsReplPeriod"), value.schedSsReplPeriod)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedSsInitBudget"), value.schedSsInitBudget)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedSsMaxRepl"), value.schedSsMaxRepl)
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

public open class EpollEvent(
    public var events: UInt,
    public var u64: ULong,
) {
    public open fun clone(): EpollEvent = EpollEvent(events, u64)

    override fun toString(): String = "epoll_event { events: $events, u64: $u64 }"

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
    glPathvCtorArg: MutPtr,
    public var glOffs: SizeT,
    public var glFlags: CInt,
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

    public open fun clone(): GlobT = GlobT(glPathc, glPathv, glOffs, glFlags, unused1, unused2, unused3, unused4, unused5)

    override fun toString(): String = "glob_t { gl_pathc: $glPathc, gl_pathv: $glPathv, gl_offs: $glOffs, gl_flags: $glFlags, __unused1: $unused1, __unused2: $unused2, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5 }"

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
                            FieldSpec("glFlags", 4L, 4L),
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                            FieldSpec("unused3", 8L, 8L),
                            FieldSpec("unused4", 8L, 8L),
                            FieldSpec("unused5", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GlobT(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc"), value.glPathc)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv"), value.glPathv)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs"), value.glOffs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags"), value.glFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                },
            )

        public fun typeLayout(): StructTypeLayout<GlobT> = TYPE_LAYOUT

        public operator fun invoke(
            glPathc: SizeT,
            glPathv: MutPtr,
            glOffs: SizeT,
            glFlags: CInt,
            unused1: MutPtr,
            unused2: MutPtr,
            unused3: MutPtr,
            unused4: MutPtr,
            unused5: MutPtr,
        ): GlobT =
            GlobT(
                glPathc = glPathc,
                glPathvCtorArg = glPathv,
                glOffs = glOffs,
                glFlags = glFlags,
                unused1CtorArg = unused1,
                unused2CtorArg = unused2,
                unused3CtorArg = unused3,
                unused4CtorArg = unused4,
                unused5CtorArg = unused5,
            )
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

public open class Passwd internal constructor(
    pwNameCtorArg: MutPtr,
    pwPasswdCtorArg: MutPtr,
    public var pwUid: UidT,
    public var pwGid: GidT,
    pwGecosCtorArg: MutPtr,
    pwDirCtorArg: MutPtr,
    pwShellCtorArg: MutPtr,
) {
    public var pwName: MutPtr = pwNameCtorArg
        internal set

    public var pwPasswd: MutPtr = pwPasswdCtorArg
        internal set

    public var pwGecos: MutPtr = pwGecosCtorArg
        internal set

    public var pwDir: MutPtr = pwDirCtorArg
        internal set

    public var pwShell: MutPtr = pwShellCtorArg
        internal set

    public open fun clone(): Passwd = Passwd(pwName, pwPasswd, pwUid, pwGid, pwGecos, pwDir, pwShell)

    override fun toString(): String = "passwd { pw_name: $pwName, pw_passwd: $pwPasswd, pw_uid: $pwUid, pw_gid: $pwGid, pw_gecos: $pwGecos, pw_dir: $pwDir, pw_shell: $pwShell }"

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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pwName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pwPasswd)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pwUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pwGid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.pwGecos)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.pwDir)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.pwShell)
                },
            )

        public fun typeLayout(): StructTypeLayout<Passwd> = TYPE_LAYOUT

        public operator fun invoke(
            pwName: MutPtr,
            pwPasswd: MutPtr,
            pwUid: UidT,
            pwGid: GidT,
            pwGecos: MutPtr,
            pwDir: MutPtr,
            pwShell: MutPtr,
        ): Passwd =
            Passwd(
                pwNameCtorArg = pwName,
                pwPasswdCtorArg = pwPasswd,
                pwUid = pwUid,
                pwGid = pwGid,
                pwGecosCtorArg = pwGecos,
                pwDirCtorArg = pwDir,
                pwShellCtorArg = pwShell,
            )
    }
}

public open class Spwd internal constructor(
    spNampCtorArg: MutPtr,
    spPwdpCtorArg: MutPtr,
    public var spLstchg: CLong,
    public var spMin: CLong,
    public var spMax: CLong,
    public var spWarn: CLong,
    public var spInact: CLong,
    public var spExpire: CLong,
    public var spFlag: CUlong,
) {
    public var spNamp: MutPtr = spNampCtorArg
        internal set

    public var spPwdp: MutPtr = spPwdpCtorArg
        internal set

    public open fun clone(): Spwd = Spwd(spNamp, spPwdp, spLstchg, spMin, spMax, spWarn, spInact, spExpire, spFlag)

    override fun toString(): String = "spwd { sp_namp: $spNamp, sp_pwdp: $spPwdp, sp_lstchg: $spLstchg, sp_min: $spMin, sp_max: $spMax, sp_warn: $spWarn, sp_inact: $spInact, sp_expire: $spExpire, sp_flag: $spFlag }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Spwd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Spwd",
                    fields =
                        listOf(
                            FieldSpec("spNamp", 8L, 8L),
                            FieldSpec("spPwdp", 8L, 8L),
                            FieldSpec("spLstchg", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spMin", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spMax", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spWarn", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spInact", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spExpire", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("spFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Spwd(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spLstchg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMin")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMax")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spWarn")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spInact")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spExpire")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spFlag")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.spNamp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.spPwdp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spLstchg"), value.spLstchg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMin"), value.spMin)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spMax"), value.spMax)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spWarn"), value.spWarn)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spInact"), value.spInact)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spExpire"), value.spExpire)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spFlag"), value.spFlag)
                },
            )

        public fun typeLayout(): StructTypeLayout<Spwd> = TYPE_LAYOUT

        public operator fun invoke(
            spNamp: MutPtr,
            spPwdp: MutPtr,
            spLstchg: CLong,
            spMin: CLong,
            spMax: CLong,
            spWarn: CLong,
            spInact: CLong,
            spExpire: CLong,
            spFlag: CUlong,
        ): Spwd =
            Spwd(
                spNampCtorArg = spNamp,
                spPwdpCtorArg = spPwdp,
                spLstchg = spLstchg,
                spMin = spMin,
                spMax = spMax,
                spWarn = spWarn,
                spInact = spInact,
                spExpire = spExpire,
                spFlag = spFlag,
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
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: MutableList<CInt>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_spare: $fSpare }"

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
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class Dqblk(
    public var dqbBhardlimit: ULong,
    public var dqbBsoftlimit: ULong,
    public var dqbCurspace: ULong,
    public var dqbIhardlimit: ULong,
    public var dqbIsoftlimit: ULong,
    public var dqbCurinodes: ULong,
    public var dqbBtime: ULong,
    public var dqbItime: ULong,
    public var dqbValid: UInt,
) {
    public open fun clone(): Dqblk = Dqblk(dqbBhardlimit, dqbBsoftlimit, dqbCurspace, dqbIhardlimit, dqbIsoftlimit, dqbCurinodes, dqbBtime, dqbItime, dqbValid)

    override fun toString(): String = "dqblk { dqb_bhardlimit: $dqbBhardlimit, dqb_bsoftlimit: $dqbBsoftlimit, dqb_curspace: $dqbCurspace, dqb_ihardlimit: $dqbIhardlimit, dqb_isoftlimit: $dqbIsoftlimit, dqb_curinodes: $dqbCurinodes, dqb_btime: $dqbBtime, dqb_itime: $dqbItime, dqb_valid: $dqbValid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dqblk> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dqblk",
                    fields =
                        listOf(
                            FieldSpec("dqbBhardlimit", 8L, 8L),
                            FieldSpec("dqbBsoftlimit", 8L, 8L),
                            FieldSpec("dqbCurspace", 8L, 8L),
                            FieldSpec("dqbIhardlimit", 8L, 8L),
                            FieldSpec("dqbIsoftlimit", 8L, 8L),
                            FieldSpec("dqbCurinodes", 8L, 8L),
                            FieldSpec("dqbBtime", 8L, 8L),
                            FieldSpec("dqbItime", 8L, 8L),
                            FieldSpec("dqbValid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dqblk(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dqbBhardlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dqbBsoftlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.dqbCurspace)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.dqbIhardlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.dqbIsoftlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.dqbCurinodes)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.dqbBtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.dqbItime)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.dqbValid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dqblk> = TYPE_LAYOUT
    }
}

public open class SignalfdSiginfo(
    public var ssiSigno: UInt,
    public var ssiErrno: Int,
    public var ssiCode: Int,
    public var ssiPid: UInt,
    public var ssiUid: UInt,
    public var ssiFd: Int,
    public var ssiTid: UInt,
    public var ssiBand: UInt,
    public var ssiOverrun: UInt,
    public var ssiTrapno: UInt,
    public var ssiStatus: Int,
    public var ssiInt: Int,
    public var ssiPtr: ULong,
    public var ssiUtime: ULong,
    public var ssiStime: ULong,
    public var ssiAddr: ULong,
    public var ssiAddrLsb: UShort,
    public var pad2: UShort,
    public var ssiSyscall: Int,
    public var ssiCallAddr: ULong,
    public var ssiArch: UInt,
    public var pad: UByteArray,
) {
    public open fun clone(): SignalfdSiginfo = SignalfdSiginfo(ssiSigno, ssiErrno, ssiCode, ssiPid, ssiUid, ssiFd, ssiTid, ssiBand, ssiOverrun, ssiTrapno, ssiStatus, ssiInt, ssiPtr, ssiUtime, ssiStime, ssiAddr, ssiAddrLsb, pad2, ssiSyscall, ssiCallAddr, ssiArch, pad.copyOf())

    override fun toString(): String = "signalfd_siginfo { ssi_signo: $ssiSigno, ssi_errno: $ssiErrno, ssi_code: $ssiCode, ssi_pid: $ssiPid, ssi_uid: $ssiUid, ssi_fd: $ssiFd, ssi_tid: $ssiTid, ssi_band: $ssiBand, ssi_overrun: $ssiOverrun, ssi_trapno: $ssiTrapno, ssi_status: $ssiStatus, ssi_int: $ssiInt, ssi_ptr: $ssiPtr, ssi_utime: $ssiUtime, ssi_stime: $ssiStime, ssi_addr: $ssiAddr, ssi_addr_lsb: $ssiAddrLsb, _pad2: $pad2, ssi_syscall: $ssiSyscall, ssi_call_addr: $ssiCallAddr, ssi_arch: $ssiArch, _pad: ${pad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SignalfdSiginfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SignalfdSiginfo",
                    fields =
                        listOf(
                            FieldSpec("ssiSigno", 4L, 4L),
                            FieldSpec("ssiErrno", 4L, 4L),
                            FieldSpec("ssiCode", 4L, 4L),
                            FieldSpec("ssiPid", 4L, 4L),
                            FieldSpec("ssiUid", 4L, 4L),
                            FieldSpec("ssiFd", 4L, 4L),
                            FieldSpec("ssiTid", 4L, 4L),
                            FieldSpec("ssiBand", 4L, 4L),
                            FieldSpec("ssiOverrun", 4L, 4L),
                            FieldSpec("ssiTrapno", 4L, 4L),
                            FieldSpec("ssiStatus", 4L, 4L),
                            FieldSpec("ssiInt", 4L, 4L),
                            FieldSpec("ssiPtr", 8L, 8L),
                            FieldSpec("ssiUtime", 8L, 8L),
                            FieldSpec("ssiStime", 8L, 8L),
                            FieldSpec("ssiAddr", 8L, 8L),
                            FieldSpec("ssiAddrLsb", 2L, 2L),
                            FieldSpec("pad2", 2L, 2L),
                            FieldSpec("ssiSyscall", 4L, 4L),
                            FieldSpec("ssiCallAddr", 8L, 8L),
                            FieldSpec("ssiArch", 4L, 4L),
                            FieldSpec("pad", 28L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SignalfdSiginfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U16).readNative(addr + 80L),
                        (PrimitiveLayouts.U16).readNative(addr + 82L),
                        (PrimitiveLayouts.I32).readNative(addr + 84L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveArrayLayouts.uByteArray(28)).readNative(addr + 100L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ssiSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ssiErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ssiCode)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.ssiPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ssiUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.ssiFd)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.ssiTid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ssiBand)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.ssiOverrun)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.ssiTrapno)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.ssiStatus)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.ssiInt)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ssiPtr)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ssiUtime)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ssiStime)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ssiAddr)
                    (PrimitiveLayouts.U16).writeNative(addr + 80L, value.ssiAddrLsb)
                    (PrimitiveLayouts.U16).writeNative(addr + 82L, value.pad2)
                    (PrimitiveLayouts.I32).writeNative(addr + 84L, value.ssiSyscall)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ssiCallAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.ssiArch)
                    (PrimitiveArrayLayouts.uByteArray(28)).writeNative(addr + 100L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SignalfdSiginfo> = TYPE_LAYOUT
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

public open class FsidT(
    public var value: MutableList<CInt>,
) {
    public open fun clone(): FsidT = FsidT(value.toMutableList())

    override fun toString(): String = "fsid_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FsidT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FsidT",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FsidT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<FsidT> = TYPE_LAYOUT
    }
}

public open class CpuSetT(
    public var bits: ULongArray,
) {
    public open fun clone(): CpuSetT = CpuSetT(bits.copyOf())

    override fun toString(): String = "cpu_set_t { bits: ${bits.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuSetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuSetT",
                    fields =
                        listOf(
                            FieldSpec("bits", 128L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuSetT(
                        (PrimitiveArrayLayouts.uLongArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(16)).writeNative(addr, value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuSetT> = TYPE_LAYOUT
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

// System V IPC
public open class Msginfo(
    public var msgpool: CInt,
    public var msgmap: CInt,
    public var msgmax: CInt,
    public var msgmnb: CInt,
    public var msgmni: CInt,
    public var msgssz: CInt,
    public var msgtql: CInt,
    public var msgseg: CUshort,
) {
    public open fun clone(): Msginfo = Msginfo(msgpool, msgmap, msgmax, msgmnb, msgmni, msgssz, msgtql, msgseg)

    override fun toString(): String = "msginfo { msgpool: $msgpool, msgmap: $msgmap, msgmax: $msgmax, msgmnb: $msgmnb, msgmni: $msgmni, msgssz: $msgssz, msgtql: $msgtql, msgseg: $msgseg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msginfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msginfo",
                    fields =
                        listOf(
                            FieldSpec("msgpool", 4L, 4L),
                            FieldSpec("msgmap", 4L, 4L),
                            FieldSpec("msgmax", 4L, 4L),
                            FieldSpec("msgmnb", 4L, 4L),
                            FieldSpec("msgmni", 4L, 4L),
                            FieldSpec("msgssz", 4L, 4L),
                            FieldSpec("msgtql", 4L, 4L),
                            FieldSpec("msgseg", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msginfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.msgpool)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.msgmap)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.msgmax)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.msgmnb)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.msgmni)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.msgssz)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.msgtql)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 28L, value.msgseg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msginfo> = TYPE_LAYOUT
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
                            FieldSpec("msgHdr", 56L, 8L),
                            FieldSpec("msgLen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mmsghdr(
                        (Msghdr.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (Msghdr.typeLayout()).writeNative(addr, value.msgHdr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 56L, value.msgLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mmsghdr> = TYPE_LAYOUT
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

public open class InputEvent(
    public var time: Timeval,
    public var type: U16,
    public var code: U16,
    public var value: S32,
) {
    public open fun clone(): InputEvent = InputEvent(time.clone(), type, code, value)

    override fun toString(): String = "input_event { time: $time, type_: $type, code: $code, value: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputEvent",
                    fields =
                        listOf(
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputEvent(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type"), value.type)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code"), value.code)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputEvent> = TYPE_LAYOUT
    }
}

public open class InputId(
    public var bustype: U16,
    public var vendor: U16,
    public var product: U16,
    public var version: U16,
) {
    public open fun clone(): InputId = InputId(bustype, vendor, product, version)

    override fun toString(): String = "input_id { bustype: $bustype, vendor: $vendor, product: $product, version: $version }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputId> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputId",
                    fields =
                        listOf(
                            FieldSpec("bustype", 2L, 2L),
                            FieldSpec("vendor", 2L, 2L),
                            FieldSpec("product", 2L, 2L),
                            FieldSpec("version", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputId(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.bustype)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.vendor)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.product)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.version)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputId> = TYPE_LAYOUT
    }
}

public open class InputAbsinfo(
    public var value: S32,
    public var minimum: S32,
    public var maximum: S32,
    public var fuzz: S32,
    public var flat: S32,
    public var resolution: S32,
) {
    public open fun clone(): InputAbsinfo = InputAbsinfo(value, minimum, maximum, fuzz, flat, resolution)

    override fun toString(): String = "input_absinfo { value: $value, minimum: $minimum, maximum: $maximum, fuzz: $fuzz, flat: $flat, resolution: $resolution }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputAbsinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputAbsinfo",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                            FieldSpec("minimum", 4L, 4L),
                            FieldSpec("maximum", 4L, 4L),
                            FieldSpec("fuzz", 4L, 4L),
                            FieldSpec("flat", 4L, 4L),
                            FieldSpec("resolution", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputAbsinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.value)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.minimum)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.maximum)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.fuzz)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.flat)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.resolution)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputAbsinfo> = TYPE_LAYOUT
    }
}

public open class InputKeymapEntry(
    public var flags: U8,
    public var len: U8,
    public var index: U16,
    public var keycode: U32,
    public var scancode: MutableList<U8>,
) {
    public open fun clone(): InputKeymapEntry = InputKeymapEntry(flags, len, index, keycode, scancode.toMutableList())

    override fun toString(): String = "input_keymap_entry { flags: $flags, len: $len, index: $index, keycode: $keycode, scancode: $scancode }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputKeymapEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputKeymapEntry",
                    fields =
                        listOf(
                            FieldSpec("flags", 1L, 1L),
                            FieldSpec("len", 1L, 1L),
                            FieldSpec("index", 2L, 2L),
                            FieldSpec("keycode", 4L, 4L),
                            FieldSpec("scancode", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputKeymapEntry(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 32)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.flags)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.len)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.index)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.keycode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 32)).writeNative(addr + 8L, value.scancode)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputKeymapEntry> = TYPE_LAYOUT
    }
}

public open class InputMask(
    public var type: U32,
    public var codesSize: U32,
    public var codesPtr: U64,
) {
    public open fun clone(): InputMask = InputMask(type, codesSize, codesPtr)

    override fun toString(): String = "input_mask { type_: $type, codes_size: $codesSize, codes_ptr: $codesPtr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputMask> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputMask",
                    fields =
                        listOf(
                            FieldSpec("type", 4L, 4L),
                            FieldSpec("codesSize", 4L, 4L),
                            FieldSpec("codesPtr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputMask(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.type)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.codesSize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.codesPtr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputMask> = TYPE_LAYOUT
    }
}

public open class FfReplay(
    public var length: U16,
    public var delay: U16,
) {
    public open fun clone(): FfReplay = FfReplay(length, delay)

    override fun toString(): String = "ff_replay { length: $length, delay: $delay }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfReplay> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfReplay",
                    fields =
                        listOf(
                            FieldSpec("length", 2L, 2L),
                            FieldSpec("delay", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfReplay(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.length)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.delay)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfReplay> = TYPE_LAYOUT
    }
}

public open class FfTrigger(
    public var button: U16,
    public var interval: U16,
) {
    public open fun clone(): FfTrigger = FfTrigger(button, interval)

    override fun toString(): String = "ff_trigger { button: $button, interval: $interval }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfTrigger> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfTrigger",
                    fields =
                        listOf(
                            FieldSpec("button", 2L, 2L),
                            FieldSpec("interval", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfTrigger(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.button)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.interval)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfTrigger> = TYPE_LAYOUT
    }
}

public open class FfEnvelope(
    public var attackLength: U16,
    public var attackLevel: U16,
    public var fadeLength: U16,
    public var fadeLevel: U16,
) {
    public open fun clone(): FfEnvelope = FfEnvelope(attackLength, attackLevel, fadeLength, fadeLevel)

    override fun toString(): String = "ff_envelope { attack_length: $attackLength, attack_level: $attackLevel, fade_length: $fadeLength, fade_level: $fadeLevel }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfEnvelope> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfEnvelope",
                    fields =
                        listOf(
                            FieldSpec("attackLength", 2L, 2L),
                            FieldSpec("attackLevel", 2L, 2L),
                            FieldSpec("fadeLength", 2L, 2L),
                            FieldSpec("fadeLevel", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfEnvelope(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.attackLength)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.attackLevel)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.fadeLength)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.fadeLevel)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfEnvelope> = TYPE_LAYOUT
    }
}

public open class FfConstantEffect(
    public var level: S16,
    public var envelope: FfEnvelope,
) {
    public open fun clone(): FfConstantEffect = FfConstantEffect(level, envelope.clone())

    override fun toString(): String = "ff_constant_effect { level: $level, envelope: $envelope }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfConstantEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfConstantEffect",
                    fields =
                        listOf(
                            FieldSpec("level", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfConstantEffect(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (FfEnvelope.typeLayout()).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.level)
                    (FfEnvelope.typeLayout()).writeNative(addr + 2L, value.envelope)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfConstantEffect> = TYPE_LAYOUT
    }
}

public open class FfRampEffect(
    public var startLevel: S16,
    public var endLevel: S16,
    public var envelope: FfEnvelope,
) {
    public open fun clone(): FfRampEffect = FfRampEffect(startLevel, endLevel, envelope.clone())

    override fun toString(): String = "ff_ramp_effect { start_level: $startLevel, end_level: $endLevel, envelope: $envelope }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfRampEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfRampEffect",
                    fields =
                        listOf(
                            FieldSpec("startLevel", 2L, 2L),
                            FieldSpec("endLevel", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfRampEffect(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (FfEnvelope.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.startLevel)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.endLevel)
                    (FfEnvelope.typeLayout()).writeNative(addr + 4L, value.envelope)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfRampEffect> = TYPE_LAYOUT
    }
}

public open class FfConditionEffect(
    public var rightSaturation: U16,
    public var leftSaturation: U16,
    public var rightCoeff: S16,
    public var leftCoeff: S16,
    public var deadband: U16,
    public var center: S16,
) {
    public open fun clone(): FfConditionEffect = FfConditionEffect(rightSaturation, leftSaturation, rightCoeff, leftCoeff, deadband, center)

    override fun toString(): String = "ff_condition_effect { right_saturation: $rightSaturation, left_saturation: $leftSaturation, right_coeff: $rightCoeff, left_coeff: $leftCoeff, deadband: $deadband, center: $center }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfConditionEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfConditionEffect",
                    fields =
                        listOf(
                            FieldSpec("rightSaturation", 2L, 2L),
                            FieldSpec("leftSaturation", 2L, 2L),
                            FieldSpec("rightCoeff", 2L, 2L),
                            FieldSpec("leftCoeff", 2L, 2L),
                            FieldSpec("deadband", 2L, 2L),
                            FieldSpec("center", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfConditionEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.rightSaturation)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.leftSaturation)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.rightCoeff)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 6L, value.leftCoeff)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 8L, value.deadband)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 10L, value.center)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfConditionEffect> = TYPE_LAYOUT
    }
}

public open class FfPeriodicEffect internal constructor(
    public var waveform: U16,
    public var period: U16,
    public var magnitude: S16,
    public var offset: S16,
    public var phase: U16,
    public var envelope: FfEnvelope,
    public var customLen: U32,
    customDataCtorArg: MutPtr,
) {
    public var customData: MutPtr = customDataCtorArg
        internal set

    public open fun clone(): FfPeriodicEffect = FfPeriodicEffect(waveform, period, magnitude, offset, phase, envelope.clone(), customLen, customData)

    override fun toString(): String = "ff_periodic_effect { waveform: $waveform, period: $period, magnitude: $magnitude, offset: $offset, phase: $phase, envelope: $envelope, custom_len: $customLen, custom_data: $customData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfPeriodicEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfPeriodicEffect",
                    fields =
                        listOf(
                            FieldSpec("waveform", 2L, 2L),
                            FieldSpec("period", 2L, 2L),
                            FieldSpec("magnitude", 2L, 2L),
                            FieldSpec("offset", 2L, 2L),
                            FieldSpec("phase", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                            FieldSpec("customLen", 4L, 4L),
                            FieldSpec("customData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfPeriodicEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 8L),
                        (FfEnvelope.typeLayout()).readNative(addr + 10L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.waveform)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.period)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.magnitude)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 6L, value.offset)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 8L, value.phase)
                    (FfEnvelope.typeLayout()).writeNative(addr + 10L, value.envelope)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.customLen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.customData)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfPeriodicEffect> = TYPE_LAYOUT

        public operator fun invoke(
            waveform: U16,
            period: U16,
            magnitude: S16,
            offset: S16,
            phase: U16,
            envelope: FfEnvelope,
            customLen: U32,
            customData: MutPtr,
        ): FfPeriodicEffect =
            FfPeriodicEffect(
                waveform = waveform,
                period = period,
                magnitude = magnitude,
                offset = offset,
                phase = phase,
                envelope = envelope,
                customLen = customLen,
                customDataCtorArg = customData,
            )
    }
}

public open class FfRumbleEffect(
    public var strongMagnitude: U16,
    public var weakMagnitude: U16,
) {
    public open fun clone(): FfRumbleEffect = FfRumbleEffect(strongMagnitude, weakMagnitude)

    override fun toString(): String = "ff_rumble_effect { strong_magnitude: $strongMagnitude, weak_magnitude: $weakMagnitude }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfRumbleEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfRumbleEffect",
                    fields =
                        listOf(
                            FieldSpec("strongMagnitude", 2L, 2L),
                            FieldSpec("weakMagnitude", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfRumbleEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.strongMagnitude)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.weakMagnitude)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfRumbleEffect> = TYPE_LAYOUT
    }
}

public open class FfEffect(
    public var type: U16,
    public var id: S16,
    public var direction: U16,
    public var trigger: FfTrigger,
    public var replay: FfReplay,
    // Note(1.0): this is actually a union
    public var u: ULongArray,
) {
    public open fun clone(): FfEffect = FfEffect(type, id, direction, trigger.clone(), replay.clone(), u.copyOf())

    override fun toString(): String = "ff_effect { type_: $type, id: $id, direction: $direction, trigger: $trigger, replay: $replay, u: ${u.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfEffect",
                    fields =
                        listOf(
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("id", 2L, 2L),
                            FieldSpec("direction", 2L, 2L),
                            FieldSpec("trigger", 4L, 2L),
                            FieldSpec("replay", 4L, 2L),
                            FieldSpec("u", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (FfTrigger.typeLayout()).readNative(addr + 6L),
                        (FfReplay.typeLayout()).readNative(addr + 10L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.type)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.id)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.direction)
                    (FfTrigger.typeLayout()).writeNative(addr + 6L, value.trigger)
                    (FfReplay.typeLayout()).writeNative(addr + 10L, value.replay)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 16L, value.u)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfEffect> = TYPE_LAYOUT
    }
}

public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: Elf64Addr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: Elf64Half,
    public var dlpiAdds: CUlonglong,
    public var dlpiSubs: CUlonglong,
    public var dlpiTlsModid: SizeT,
    dlpiTlsDataCtorArg: MutPtr,
) {
    public var dlpiName: ConstPtr = dlpiNameCtorArg
        internal set

    public var dlpiPhdr: ConstPtr = dlpiPhdrCtorArg
        internal set

    public var dlpiTlsData: MutPtr = dlpiTlsDataCtorArg
        internal set

    public open fun clone(): DlPhdrInfo = DlPhdrInfo(dlpiAddr, dlpiName, dlpiPhdr, dlpiPhnum, dlpiAdds, dlpiSubs, dlpiTlsModid, dlpiTlsData)

    override fun toString(): String = "dl_phdr_info { dlpi_addr: $dlpiAddr, dlpi_name: $dlpiName, dlpi_phdr: $dlpiPhdr, dlpi_phnum: $dlpiPhnum, dlpi_adds: $dlpiAdds, dlpi_subs: $dlpiSubs, dlpi_tls_modid: $dlpiTlsModid, dlpi_tls_data: $dlpiTlsData }"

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
                            FieldSpec("dlpiAdds", 8L, 8L),
                            FieldSpec("dlpiSubs", 8L, 8L),
                            FieldSpec("dlpiTlsModid", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("dlpiTlsData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlPhdrInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 40L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsModid")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.dlpiAdds)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 40L, value.dlpiSubs)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsModid"), value.dlpiTlsModid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsData"), value.dlpiTlsData)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlPhdrInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dlpiAddr: Elf64Addr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: Elf64Half,
            dlpiAdds: CUlonglong,
            dlpiSubs: CUlonglong,
            dlpiTlsModid: SizeT,
            dlpiTlsData: MutPtr,
        ): DlPhdrInfo =
            DlPhdrInfo(
                dlpiAddr = dlpiAddr,
                dlpiNameCtorArg = dlpiName,
                dlpiPhdrCtorArg = dlpiPhdr,
                dlpiPhnum = dlpiPhnum,
                dlpiAdds = dlpiAdds,
                dlpiSubs = dlpiSubs,
                dlpiTlsModid = dlpiTlsModid,
                dlpiTlsDataCtorArg = dlpiTlsData,
            )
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

public open class Statfs64(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFrsize: CUlong,
    public var fFlags: CUlong,
    public var fSpare: MutableList<CUlong>,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.toMutableList())

    override fun toString(): String = "statfs64 { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", 8L, 4L),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", ((4).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
    }
}

public open class Statvfs64(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: ULong,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFavail: ULong,
    public var fFsid: CUlong,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: MutableList<CInt>,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare.toMutableList())

    override fun toString(): String = "statvfs64 { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs64",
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
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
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
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs64> = TYPE_LAYOUT
    }
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssFlags: CInt,
    public var ssSize: SizeT,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssFlags, ssSize)

    override fun toString(): String = "stack_t { ss_sp: $ssSp, ss_flags: $ssFlags, ss_size: $ssSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("ssSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ssFlags)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize"), value.ssSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssFlags: CInt,
            ssSize: SizeT,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssFlags = ssFlags,
                ssSize = ssSize,
            )
    }
}

public open class PthreadAttrT(
    public var size: ULongArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(size.copyOf())

    override fun toString(): String = "pthread_attr_t { __size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("size", 56L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveArrayLayouts.uLongArray(7)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(7)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class SigsetT(
    public var value: MutableList<CUlong>,
) {
    public open fun clone(): SigsetT = SigsetT(value.toMutableList())

    override fun toString(): String = "sigset_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", ((16).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: CUlong,
    public var pad1: CUlong,
    public var pad2: CUlong,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmAtime, shmDtime, shmCtime, shmCpid, shmLpid, shmNattch, pad1, pad2)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime, shm_cpid: $shmCpid, shm_lpid: $shmLpid, shm_nattch: $shmNattch, __pad1: $pad1, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmDtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pad1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pad2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class MsqidDs(
    public var msgPerm: IpcPerm,
    public var msgStime: TimeT,
    public var msgRtime: TimeT,
    public var msgCtime: TimeT,
    public var msgCbytes: CUlong,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var pad1: CUlong,
    public var pad2: CUlong,
) {
    public open fun clone(): MsqidDs = MsqidDs(msgPerm.clone(), msgStime, msgRtime, msgCtime, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, pad1, pad2)

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, msg_stime: $msgStime, msg_rtime: $msgRtime, msg_ctime: $msgCtime, __msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, __pad1: $pad1, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("msgStime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgRtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("msgCbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQnum", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("pad1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pad2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFrsize: CUlong,
    public var fFlags: CUlong,
    public var fSpare: MutableList<CUlong>,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fNamelen, fFrsize, fFlags, fSpare.toMutableList())

    override fun toString(): String = "statfs { f_type: $fType, f_bsize: $fBsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_namelen: $fNamelen, f_frsize: $fFrsize, f_flags: $fFlags, f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", 8L, 4L),
                            FieldSpec("fNamelen", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", ((4).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: CInt,
    public var pad1: CInt,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SocklenT,
    public var pad2: SocklenT,
    public var msgFlags: CInt,
) {
    public var msgName: MutPtr = msgNameCtorArg
        internal set

    public var msgIov: MutPtr = msgIovCtorArg
        internal set

    public var msgControl: MutPtr = msgControlCtorArg
        internal set

    public open fun clone(): Msghdr = Msghdr(msgName, msgNamelen, msgIov, msgIovlen, pad1, msgControl, msgControllen, pad2, msgFlags)

    override fun toString(): String = "msghdr { msg_name: $msgName, msg_namelen: $msgNamelen, msg_iov: $msgIov, msg_iovlen: $msgIovlen, __pad1: $pad1, msg_control: $msgControl, msg_controllen: $msgControllen, __pad2: $pad2, msg_flags: $msgFlags }"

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
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 4L, 4L),
                            FieldSpec("pad2", 4L, 4L),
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
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.pad1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.pad2)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 48L, value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: CInt,
            pad1: CInt,
            msgControl: MutPtr,
            msgControllen: SocklenT,
            pad2: SocklenT,
            msgFlags: CInt,
        ): Msghdr =
            Msghdr(
                msgNameCtorArg = msgName,
                msgNamelen = msgNamelen,
                msgIovCtorArg = msgIov,
                msgIovlen = msgIovlen,
                pad1 = pad1,
                msgControlCtorArg = msgControl,
                msgControllen = msgControllen,
                pad2 = pad2,
                msgFlags = msgFlags,
            )
    }
}

public open class Cmsghdr(
    public var cmsgLen: SocklenT,
    public var pad1: CInt,
    public var cmsgLevel: CInt,
    public var cmsgType: CInt,
) {
    public open fun clone(): Cmsghdr = Cmsghdr(cmsgLen, pad1, cmsgLevel, cmsgType)

    override fun toString(): String = "cmsghdr { cmsg_len: $cmsgLen, __pad1: $pad1, cmsg_level: $cmsgLevel, cmsg_type: $cmsgType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmsgLen", 4L, 4L),
                            FieldSpec("pad1", 4L, 4L),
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
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.pad1)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.cmsgLevel)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class SemT(
    public var value: MutableList<CInt>,
) {
    public open fun clone(): SemT = SemT(value.toMutableList())

    override fun toString(): String = "sem_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("value", 32L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 8)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 8)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: MutableList<CInt>,
    public var align: MutableList<Usize>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad.toMutableList(), align.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, _pad: $pad, _align: $align }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoT",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("pad", 116L, 4L),
                            FieldSpec("align", ((0).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).readNative(addr + 12L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).writeNative(addr + 12L, value.pad)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align"), value.align)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Termios2(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: MutableList<CcT>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios2 = Termios2(cIflag, cOflag, cCflag, cLflag, cLine, cCc.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios2 { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_line: $cLine, c_cc: $cCc, c_ispeed: $cIspeed, c_ospeed: $cOspeed }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Termios2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Termios2",
                    fields =
                        listOf(
                            FieldSpec("cIflag", 4L, 4L),
                            FieldSpec("cOflag", 4L, 4L),
                            FieldSpec("cCflag", 4L, 4L),
                            FieldSpec("cLflag", 4L, 4L),
                            FieldSpec("cLine", 1L, 1L),
                            FieldSpec("cCc", 19L, 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios2(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 19)).readNative(addr + 17L).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 36L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 16L, value.cLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 19)).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 36L, value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 40L, value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios2> = TYPE_LAYOUT
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: CUint,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr.clone(), ipi6Ifindex)

    override fun toString(): String = "in6_pktinfo { ipi6_addr: $ipi6Addr, ipi6_ifindex: $ipi6Ifindex }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<In6Pktinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "In6Pktinfo",
                    fields =
                        listOf(
                            FieldSpec("ipi6Addr", 16L, 1L),
                            FieldSpec("ipi6Ifindex", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    In6Pktinfo(
                        (In6Addr.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (In6Addr.typeLayout()).writeNative(addr, value.ipi6Addr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.ipi6Ifindex)
                },
            )

        public fun typeLayout(): StructTypeLayout<In6Pktinfo> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(size.copyOf())

    override fun toString(): String = "pthread_mutexattr_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_MUTEXATTR_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockattrT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(size.copyOf())

    override fun toString(): String = "pthread_rwlockattr_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_RWLOCKATTR_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex()),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex())) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex())): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex())): PthreadCondattrT = PthreadCondattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T.toIndex()), 4L), { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })
    }
}

public open class Sysinfo(
    public var uptime: CUlong,
    public var loads: MutableList<CUlong>,
    public var totalram: CUlong,
    public var freeram: CUlong,
    public var sharedram: CUlong,
    public var bufferram: CUlong,
    public var totalswap: CUlong,
    public var freeswap: CUlong,
    public var procs: CUshort,
    public var pad: CUshort,
    public var totalhigh: CUlong,
    public var freehigh: CUlong,
    public var memUnit: CUint,
    public var reserved: MutableList<CChar>,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads.toMutableList(), totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, reserved.toMutableList())

    override fun toString(): String = "sysinfo { uptime: $uptime, loads: $loads, totalram: $totalram, freeram: $freeram, sharedram: $sharedram, bufferram: $bufferram, totalswap: $totalswap, freeswap: $freeswap, procs: $procs, pad: $pad, totalhigh: $totalhigh, freehigh: $freehigh, mem_unit: $memUnit, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysinfo",
                    fields =
                        listOf(
                            FieldSpec("uptime", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("loads", ((3).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("totalram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freeram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("sharedram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("bufferram", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("totalswap", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freeswap", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("procs", 2L, 2L),
                            FieldSpec("pad", 2L, 2L),
                            FieldSpec("totalhigh", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("freehigh", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("memUnit", 4L, 4L),
                            FieldSpec("reserved", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("loads")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sharedram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufferram")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalswap")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeswap")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("procs")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalhigh")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freehigh")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memUnit")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uptime"), value.uptime)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("loads"), value.loads)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalram"), value.totalram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeram"), value.freeram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sharedram"), value.sharedram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufferram"), value.bufferram)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalswap"), value.totalswap)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeswap"), value.freeswap)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("procs"), value.procs)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalhigh"), value.totalhigh)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freehigh"), value.freehigh)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memUnit"), value.memUnit)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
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

public open class Dirent(
    public var dIno: InoT,
    public var dOff: OffT,
    public var dReclen: CUshort,
    public var dType: CUchar,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOff, dReclen, dType, dName.toMutableList())

    override fun toString(): String = "dirent { d_ino: $dIno, d_off: $dOff, d_reclen: $dReclen, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dOff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 18L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 19L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 18L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class Dirent64(
    public var dIno: Ino64T,
    public var dOff: Off64T,
    public var dReclen: CUshort,
    public var dType: CUchar,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent64 = Dirent64(dIno, dOff, dReclen, dType, dName.toMutableList())

    override fun toString(): String = "dirent64 { d_ino: $dIno, d_off: $dOff, d_reclen: $dReclen, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent64",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dOff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 18L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 19L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 18L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent64> = TYPE_LAYOUT
    }
}

// x32 compatibility
// See https://sourceware.org/bugzilla/showBug.cgi?id=21279
public open class MqAttr(
    public var mqFlags: CLong,
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqCurmsgs: CLong,
    public var pad: MutableList<CLong>,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs, pad.toMutableList())

    override fun toString(): String = "mq_attr { mq_flags: $mqFlags, mq_maxmsg: $mqMaxmsg, mq_msgsize: $mqMsgsize, mq_curmsgs: $mqCurmsgs, pad: $pad }"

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
                            FieldSpec("pad", ((4).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags"), value.mqFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg"), value.mqMaxmsg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize"), value.mqMsgsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs"), value.mqCurmsgs)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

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
                            FieldSpec("nlFamily", 2L, 2L),
                            FieldSpec("nlPad", 2L, 2L),
                            FieldSpec("nlPid", 4L, 4L),
                            FieldSpec("nlGroups", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrNl(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.nlFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.nlPad)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.nlPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nlGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrNl> = TYPE_LAYOUT
    }
}

public open class Sigevent internal constructor(
    public var sigevValue: Sigval,
    public var sigevSigno: CInt,
    public var sigevNotify: CInt,
    public var sigevNotifyFunction: FnCallback,
    sigevNotifyAttributesCtorArg: MutPtr,
    public var pad: MutableList<CChar>,
) {
    public var sigevNotifyAttributes: MutPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevValue.clone(), sigevSigno, sigevNotify, sigevNotifyFunction, sigevNotifyAttributes, pad.toMutableList())

    override fun toString(): String = "sigevent { sigev_value: $sigevValue, sigev_signo: $sigevSigno, sigev_notify: $sigevNotify, sigev_notify_function: $sigevNotifyFunction, sigev_notify_attributes: $sigevNotifyAttributes, __pad: $pad }"

    public companion object {
        public operator fun invoke(
            sigevValue: Sigval,
            sigevSigno: CInt,
            sigevNotify: CInt,
            sigevNotifyFunction: FnCallback,
            sigevNotifyAttributes: MutPtr,
            pad: MutableList<CChar>,
        ): Sigevent =
            Sigevent(
                sigevValue = sigevValue,
                sigevSigno = sigevSigno,
                sigevNotify = sigevNotify,
                sigevNotifyFunction = sigevNotifyFunction,
                sigevNotifyAttributesCtorArg = sigevNotifyAttributes,
                pad = pad,
            )
    }
}

public open class PthreadMutexT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(size.copyOf())

    override fun toString(): String = "pthread_mutex_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_MUTEX_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(size.copyOf())

    override fun toString(): String = "pthread_rwlock_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_RWLOCK_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(size.copyOf())

    override fun toString(): String = "pthread_cond_t { size: ${size.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("size", ((SIZEOF_PTHREAD_COND_T).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex())).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}
