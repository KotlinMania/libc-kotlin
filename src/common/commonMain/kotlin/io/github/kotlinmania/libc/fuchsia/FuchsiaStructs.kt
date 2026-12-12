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
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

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

    override fun toString(): String = "Group(grName=$grName, grPasswd=$grPasswd, grGid=$grGid, grMem=$grMem)"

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

    override fun toString(): String = "Utimbuf(actime=$actime, modtime=$modtime)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utimbuf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utimbuf",
                    fields =
                        listOf(
                            FieldSpec("actime", 8L, 8L),
                            FieldSpec("modtime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utimbuf(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.actime)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.modtime)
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

    override fun toString(): String = "Timeval(tvSec=$tvSec, tvUsec=$tvUsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvUsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvUsec)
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

    override fun toString(): String = "Timespec(tvSec=$tvSec, tvNsec=$tvNsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvNsec)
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

    override fun toString(): String = "Rlimit(rlimCur=$rlimCur, rlimMax=$rlimMax)"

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
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rlimMax)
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

    override fun toString(): String = "Rusage(ruUtime=$ruUtime, ruStime=$ruStime, ruMaxrss=$ruMaxrss, ruIxrss=$ruIxrss, ruIdrss=$ruIdrss, ruIsrss=$ruIsrss, ruMinflt=$ruMinflt, ruMajflt=$ruMajflt, ruNswap=$ruNswap, ruInblock=$ruInblock, ruOublock=$ruOublock, ruMsgsnd=$ruMsgsnd, ruMsgrcv=$ruMsgrcv, ruNsignals=$ruNsignals, ruNvcsw=$ruNvcsw, ruNivcsw=$ruNivcsw)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rusage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rusage",
                    fields =
                        listOf(
                            FieldSpec("ruUtime", 16L, 8L),
                            FieldSpec("ruStime", 16L, 8L),
                            FieldSpec("ruMaxrss", 8L, 8L),
                            FieldSpec("ruIxrss", 8L, 8L),
                            FieldSpec("ruIdrss", 8L, 8L),
                            FieldSpec("ruIsrss", 8L, 8L),
                            FieldSpec("ruMinflt", 8L, 8L),
                            FieldSpec("ruMajflt", 8L, 8L),
                            FieldSpec("ruNswap", 8L, 8L),
                            FieldSpec("ruInblock", 8L, 8L),
                            FieldSpec("ruOublock", 8L, 8L),
                            FieldSpec("ruMsgsnd", 8L, 8L),
                            FieldSpec("ruMsgrcv", 8L, 8L),
                            FieldSpec("ruNsignals", 8L, 8L),
                            FieldSpec("ruNvcsw", 8L, 8L),
                            FieldSpec("ruNivcsw", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rusage(
                        (Timeval.typeLayout()).readNative(addr),
                        (Timeval.typeLayout()).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr, value.ruUtime)
                    (Timeval.typeLayout()).writeNative(addr + 16L, value.ruStime)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.ruMaxrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.ruIxrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.ruIdrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.ruIsrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.ruMinflt)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.ruMajflt)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.ruNswap)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.ruInblock)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.ruOublock)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.ruMsgsnd)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.ruMsgrcv)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.ruNsignals)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.ruNvcsw)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.ruNivcsw)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rusage> = TYPE_LAYOUT
    }
}

public open class InAddr(
    public var sAddr: InAddrT,
) {
    public open fun clone(): InAddr = InAddr(sAddr)

    override fun toString(): String = "InAddr(sAddr=$sAddr)"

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
    public open fun clone(): In6Addr = In6Addr(s6Addr)

    override fun toString(): String = "In6Addr(s6Addr=$s6Addr)"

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

    override fun toString(): String = "IpMreq(imrMultiaddr=$imrMultiaddr, imrInterface=$imrInterface)"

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

    override fun toString(): String = "IpMreqn(imrMultiaddr=$imrMultiaddr, imrAddress=$imrAddress, imrIfindex=$imrIfindex)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrAddress)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.imrIfindex)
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

    override fun toString(): String = "Ipv6Mreq(ipv6mrMultiaddr=$ipv6mrMultiaddr, ipv6mrInterface=$ipv6mrInterface)"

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
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (In6Addr.typeLayout()).writeNative(addr, value.ipv6mrMultiaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ipv6mrInterface)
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

    override fun toString(): String = "Hostent(hName=$hName, hAliases=$hAliases, hAddrtype=$hAddrtype, hLength=$hLength, hAddrList=$hAddrList)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.hName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.hAliases)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.hAddrtype)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.hLength)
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

    override fun toString(): String = "Iovec(iovBase=$iovBase, iovLen=$iovLen)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Iovec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Iovec",
                    fields =
                        listOf(
                            FieldSpec("iovBase", 8L, 8L),
                            FieldSpec("iovLen", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Iovec(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.iovBase)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.iovLen)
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

    override fun toString(): String = "Pollfd(fd=$fd, events=$events, revents=$revents)"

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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.fd)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.events)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.revents)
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

    override fun toString(): String = "Winsize(wsRow=$wsRow, wsCol=$wsCol, wsXpixel=$wsXpixel, wsYpixel=$wsYpixel)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.wsRow)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.wsCol)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.wsXpixel)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.wsYpixel)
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

    override fun toString(): String = "Linger(lOnoff=$lOnoff, lLinger=$lLinger)"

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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.lOnoff)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.lLinger)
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

    override fun toString(): String = "Sigval(sivalPtr=$sivalPtr)"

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
    public open fun clone(): Itimerval = Itimerval(itInterval, itValue)

    override fun toString(): String = "Itimerval(itInterval=$itInterval, itValue=$itValue)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerval",
                    fields =
                        listOf(
                            FieldSpec("itInterval", 16L, 8L),
                            FieldSpec("itValue", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerval(
                        (Timeval.typeLayout()).readNative(addr),
                        (Timeval.typeLayout()).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr, value.itInterval)
                    (Timeval.typeLayout()).writeNative(addr + 16L, value.itValue)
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

    override fun toString(): String = "Tms(tmsUtime=$tmsUtime, tmsStime=$tmsStime, tmsCutime=$tmsCutime, tmsCstime=$tmsCstime)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tms> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tms",
                    fields =
                        listOf(
                            FieldSpec("tmsUtime", 8L, 8L),
                            FieldSpec("tmsStime", 8L, 8L),
                            FieldSpec("tmsCutime", 8L, 8L),
                            FieldSpec("tmsCstime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tms(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tmsUtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tmsStime)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.tmsCutime)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.tmsCstime)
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

    override fun toString(): String = "Servent(sName=$sName, sAliases=$sAliases, sPort=$sPort, sProto=$sProto)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.sName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.sAliases)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.sPort)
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

    override fun toString(): String = "Protoent(pName=$pName, pAliases=$pAliases, pProto=$pProto)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pAliases)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pProto)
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
    public var lock: IntArray,
    public var err: CInt,
    public var ret: SsizeT,
    public var aioOffset: OffT,
    nextCtorArg: MutPtr,
    prevCtorArg: MutPtr,
    public var dummy4: UByteArray,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public var td: MutPtr = tdCtorArg
        internal set

    public var next: MutPtr = nextCtorArg
        internal set

    public var prev: MutPtr = prevCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioLioOpcode, aioReqprio, aioBuf, aioNbytes, aioSigevent, td, lock, err, ret, aioOffset, next, prev, dummy4)

    override fun toString(): String = "Aiocb(aioFildes=$aioFildes, aioLioOpcode=$aioLioOpcode, aioReqprio=$aioReqprio, aioBuf=$aioBuf, aioNbytes=$aioNbytes, aioSigevent=$aioSigevent, td=$td, lock=$lock, err=$err, ret=$ret, aioOffset=$aioOffset, next=$next, prev=$prev, dummy4=$dummy4)"

    public companion object {
        public operator fun invoke(
            aioFildes: CInt,
            aioLioOpcode: CInt,
            aioReqprio: CInt,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioSigevent: Sigevent,
            td: MutPtr,
            lock: IntArray,
            err: CInt,
            ret: SsizeT,
            aioOffset: OffT,
            next: MutPtr,
            prev: MutPtr,
            dummy4: UByteArray,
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
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask, saFlags, saRestorer)

    override fun toString(): String = "Sigaction(saSigaction=$saSigaction, saMask=$saMask, saFlags=$saFlags, saRestorer=$saRestorer)"

    public companion object
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: UByteArray,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc, cIspeed, cOspeed)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cLine=$cLine, cCc=$cCc, cIspeed=$cIspeed, cOspeed=$cOspeed)"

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
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U8).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uByteArray(NCCS)).readNative(addr + 17L),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.U8).writeNative(addr + 16L, value.cLine)
                    (PrimitiveArrayLayouts.uByteArray(NCCS)).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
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

    override fun toString(): String = "Flock(lType=$lType, lWhence=$lWhence, lStart=$lStart, lLen=$lLen, lPid=$lPid)"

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
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.lType)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.lWhence)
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

    override fun toString(): String = "Ucred(pid=$pid, uid=$uid, gid=$gid)"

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
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saFamily, saData)

    override fun toString(): String = "Sockaddr(saFamily=$saFamily, saData=$saData)"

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
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.saFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.saData)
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
    public open fun clone(): SockaddrIn = SockaddrIn(sinFamily, sinPort, sinAddr, sinZero)

    override fun toString(): String = "SockaddrIn(sinFamily=$sinFamily, sinPort=$sinPort, sinAddr=$sinAddr, sinZero=$sinZero)"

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
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6ScopeId)

    override fun toString(): String = "SockaddrIn6(sin6Family=$sin6Family, sin6Port=$sin6Port, sin6Flowinfo=$sin6Flowinfo, sin6Addr=$sin6Addr, sin6ScopeId=$sin6ScopeId)"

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
    public open fun clone(): SockaddrVm = SockaddrVm(svmFamily, svmReserved1, svmPort, svmCid, svmZero)

    override fun toString(): String = "SockaddrVm(svmFamily=$svmFamily, svmReserved1=$svmReserved1, svmPort=$svmPort, svmCid=$svmCid, svmZero=$svmZero)"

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
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.svmFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.svmReserved1)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.svmPort)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.svmCid)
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

    override fun toString(): String = "Addrinfo(aiFlags=$aiFlags, aiFamily=$aiFamily, aiSocktype=$aiSocktype, aiProtocol=$aiProtocol, aiAddrlen=$aiAddrlen, aiAddr=$aiAddr, aiCanonname=$aiCanonname, aiNext=$aiNext)"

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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.aiProtocol)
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
    public var sllAddr: UByteArray,
) {
    public open fun clone(): SockaddrLl = SockaddrLl(sllFamily, sllProtocol, sllIfindex, sllHatype, sllPkttype, sllHalen, sllAddr)

    override fun toString(): String = "SockaddrLl(sllFamily=$sllFamily, sllProtocol=$sllProtocol, sllIfindex=$sllIfindex, sllHatype=$sllHatype, sllPkttype=$sllPkttype, sllHalen=$sllHalen, sllAddr=$sllAddr)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + 10L),
                        (PrimitiveLayouts.U8).readNative(addr + 11L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sllFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sllProtocol)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.sllIfindex)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.sllHatype)
                    (PrimitiveLayouts.U8).writeNative(addr + 10L, value.sllPkttype)
                    (PrimitiveLayouts.U8).writeNative(addr + 11L, value.sllHalen)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 12L, value.sllAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrLl> = TYPE_LAYOUT
    }
}

public open class FdSet(
    public var fdsBits: ULongArray,
) {
    public open fun clone(): FdSet = FdSet(fdsBits)

    override fun toString(): String = "FdSet(fdsBits=$fdsBits)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FdSet> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FdSet",
                    fields =
                        listOf(
                            FieldSpec("fdsBits", ((FD_SETSIZE / ULONG_SIZE).toLong() * (PrimitiveLayouts.U64).strideBytes), 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FdSet(
                        (PrimitiveArrayLayouts.uLongArray(FD_SETSIZE / ULONG_SIZE)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(FD_SETSIZE / ULONG_SIZE)).writeNative(addr, value.fdsBits)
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

    override fun toString(): String = "Tm(tmSec=$tmSec, tmMin=$tmMin, tmHour=$tmHour, tmMday=$tmMday, tmMon=$tmMon, tmYear=$tmYear, tmWday=$tmWday, tmYday=$tmYday, tmIsdst=$tmIsdst, tmGmtoff=$tmGmtoff, tmZone=$tmZone)"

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
                            FieldSpec("tmGmtoff", 8L, 8L),
                            FieldSpec("tmZone", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tm(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tmSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tmMin)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.tmHour)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.tmMday)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.tmMon)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.tmYear)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.tmWday)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.tmYday)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.tmIsdst)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.tmGmtoff)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 48L, value.tmZone)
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
    public open fun clone(): SchedParam = SchedParam(schedPriority, schedSsLowPriority, schedSsReplPeriod, schedSsInitBudget, schedSsMaxRepl)

    override fun toString(): String = "SchedParam(schedPriority=$schedPriority, schedSsLowPriority=$schedSsLowPriority, schedSsReplPeriod=$schedSsReplPeriod, schedSsInitBudget=$schedSsInitBudget, schedSsMaxRepl=$schedSsMaxRepl)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                            FieldSpec("schedSsLowPriority", 4L, 4L),
                            FieldSpec("schedSsReplPeriod", 16L, 8L),
                            FieldSpec("schedSsInitBudget", 16L, 8L),
                            FieldSpec("schedSsMaxRepl", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (Timespec.typeLayout()).readNative(addr + 8L),
                        (Timespec.typeLayout()).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.schedPriority)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.schedSsLowPriority)
                    (Timespec.typeLayout()).writeNative(addr + 8L, value.schedSsReplPeriod)
                    (Timespec.typeLayout()).writeNative(addr + 24L, value.schedSsInitBudget)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.schedSsMaxRepl)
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

    override fun toString(): String = "DlInfo(dliFname=$dliFname, dliFbase=$dliFbase, dliSname=$dliSname, dliSaddr=$dliSaddr)"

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

    override fun toString(): String = "EpollEvent(events=$events, u64=$u64)"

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

    override fun toString(): String = "Lconv(decimalPoint=$decimalPoint, thousandsSep=$thousandsSep, grouping=$grouping, intCurrSymbol=$intCurrSymbol, currencySymbol=$currencySymbol, monDecimalPoint=$monDecimalPoint, monThousandsSep=$monThousandsSep, monGrouping=$monGrouping, positiveSign=$positiveSign, negativeSign=$negativeSign, intFracDigits=$intFracDigits, fracDigits=$fracDigits, pCsPrecedes=$pCsPrecedes, pSepBySpace=$pSepBySpace, nCsPrecedes=$nCsPrecedes, nSepBySpace=$nSepBySpace, pSignPosn=$pSignPosn, nSignPosn=$nSignPosn, intPCsPrecedes=$intPCsPrecedes, intPSepBySpace=$intPSepBySpace, intNCsPrecedes=$intNCsPrecedes, intNSepBySpace=$intNSepBySpace, intPSignPosn=$intPSignPosn, intNSignPosn=$intNSignPosn)"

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
                        (PrimitiveLayouts.U8).readNative(addr + 80L),
                        (PrimitiveLayouts.U8).readNative(addr + 81L),
                        (PrimitiveLayouts.U8).readNative(addr + 82L),
                        (PrimitiveLayouts.U8).readNative(addr + 83L),
                        (PrimitiveLayouts.U8).readNative(addr + 84L),
                        (PrimitiveLayouts.U8).readNative(addr + 85L),
                        (PrimitiveLayouts.U8).readNative(addr + 86L),
                        (PrimitiveLayouts.U8).readNative(addr + 87L),
                        (PrimitiveLayouts.U8).readNative(addr + 88L),
                        (PrimitiveLayouts.U8).readNative(addr + 89L),
                        (PrimitiveLayouts.U8).readNative(addr + 90L),
                        (PrimitiveLayouts.U8).readNative(addr + 91L),
                        (PrimitiveLayouts.U8).readNative(addr + 92L),
                        (PrimitiveLayouts.U8).readNative(addr + 93L),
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
                    (PrimitiveLayouts.U8).writeNative(addr + 80L, value.intFracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 81L, value.fracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 82L, value.pCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 83L, value.pSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 84L, value.nCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 85L, value.nSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 86L, value.pSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 87L, value.nSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 88L, value.intPCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 89L, value.intPSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 90L, value.intNCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 91L, value.intNSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 92L, value.intPSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 93L, value.intNSignPosn)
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

    override fun toString(): String = "Rlimit64(rlimCur=$rlimCur, rlimMax=$rlimMax)"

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

    override fun toString(): String = "GlobT(glPathc=$glPathc, glPathv=$glPathv, glOffs=$glOffs, glFlags=$glFlags, unused1=$unused1, unused2=$unused2, unused3=$unused3, unused4=$unused4, unused5=$unused5)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", 8L, 8L),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("glOffs", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.glPathc)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.glPathv)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.glOffs)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.glFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.unused2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.unused3)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 64L, value.unused5)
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

    override fun toString(): String = "Ifaddrs(ifaNext=$ifaNext, ifaName=$ifaName, ifaFlags=$ifaFlags, ifaAddr=$ifaAddr, ifaNetmask=$ifaNetmask, ifaIfu=$ifaIfu, ifaData=$ifaData)"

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
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ifaNext)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ifaName)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ifaFlags)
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

    override fun toString(): String = "Passwd(pwName=$pwName, pwPasswd=$pwPasswd, pwUid=$pwUid, pwGid=$pwGid, pwGecos=$pwGecos, pwDir=$pwDir, pwShell=$pwShell)"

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

    override fun toString(): String = "Spwd(spNamp=$spNamp, spPwdp=$spPwdp, spLstchg=$spLstchg, spMin=$spMin, spMax=$spMax, spWarn=$spWarn, spInact=$spInact, spExpire=$spExpire, spFlag=$spFlag)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Spwd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Spwd",
                    fields =
                        listOf(
                            FieldSpec("spNamp", 8L, 8L),
                            FieldSpec("spPwdp", 8L, 8L),
                            FieldSpec("spLstchg", 8L, 8L),
                            FieldSpec("spMin", 8L, 8L),
                            FieldSpec("spMax", 8L, 8L),
                            FieldSpec("spWarn", 8L, 8L),
                            FieldSpec("spInact", 8L, 8L),
                            FieldSpec("spExpire", 8L, 8L),
                            FieldSpec("spFlag", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Spwd(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.spNamp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.spPwdp)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.spLstchg)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.spMin)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.spMax)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.spWarn)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.spInact)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.spExpire)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.spFlag)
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
    public var fSpare: IntArray,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare)

    override fun toString(): String = "Statvfs(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", 8L, 8L),
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.U64).readNative(addr),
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
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 88L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fFavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fNamemax)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 88L, value.fSpare)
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

    override fun toString(): String = "Dqblk(dqbBhardlimit=$dqbBhardlimit, dqbBsoftlimit=$dqbBsoftlimit, dqbCurspace=$dqbCurspace, dqbIhardlimit=$dqbIhardlimit, dqbIsoftlimit=$dqbIsoftlimit, dqbCurinodes=$dqbCurinodes, dqbBtime=$dqbBtime, dqbItime=$dqbItime, dqbValid=$dqbValid)"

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
    public open fun clone(): SignalfdSiginfo = SignalfdSiginfo(ssiSigno, ssiErrno, ssiCode, ssiPid, ssiUid, ssiFd, ssiTid, ssiBand, ssiOverrun, ssiTrapno, ssiStatus, ssiInt, ssiPtr, ssiUtime, ssiStime, ssiAddr, ssiAddrLsb, pad2, ssiSyscall, ssiCallAddr, ssiArch, pad)

    override fun toString(): String = "SignalfdSiginfo(ssiSigno=$ssiSigno, ssiErrno=$ssiErrno, ssiCode=$ssiCode, ssiPid=$ssiPid, ssiUid=$ssiUid, ssiFd=$ssiFd, ssiTid=$ssiTid, ssiBand=$ssiBand, ssiOverrun=$ssiOverrun, ssiTrapno=$ssiTrapno, ssiStatus=$ssiStatus, ssiInt=$ssiInt, ssiPtr=$ssiPtr, ssiUtime=$ssiUtime, ssiStime=$ssiStime, ssiAddr=$ssiAddr, ssiAddrLsb=$ssiAddrLsb, pad2=$pad2, ssiSyscall=$ssiSyscall, ssiCallAddr=$ssiCallAddr, ssiArch=$ssiArch, pad=$pad)"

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
    public open fun clone(): Itimerspec = Itimerspec(itInterval, itValue)

    override fun toString(): String = "Itimerspec(itInterval=$itInterval, itValue=$itValue)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerspec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerspec",
                    fields =
                        listOf(
                            FieldSpec("itInterval", 16L, 8L),
                            FieldSpec("itValue", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerspec(
                        (Timespec.typeLayout()).readNative(addr),
                        (Timespec.typeLayout()).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr, value.itInterval)
                    (Timespec.typeLayout()).writeNative(addr + 16L, value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerspec> = TYPE_LAYOUT
    }
}

public open class FsidT(
    public var value: IntArray,
) {
    public open fun clone(): FsidT = FsidT(value)

    override fun toString(): String = "FsidT(value=$value)"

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
                        (PrimitiveArrayLayouts.intArray(2)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<FsidT> = TYPE_LAYOUT
    }
}

public open class CpuSetT(
    public var bits: ULongArray,
) {
    public open fun clone(): CpuSetT = CpuSetT(bits)

    override fun toString(): String = "CpuSetT(bits=$bits)"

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

    override fun toString(): String = "IfNameindex(ifIndex=$ifIndex, ifName=$ifName)"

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
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ifIndex)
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

    override fun toString(): String = "Msginfo(msgpool=$msgpool, msgmap=$msgmap, msgmax=$msgmax, msgmnb=$msgmnb, msgmni=$msgmni, msgssz=$msgssz, msgtql=$msgtql, msgseg=$msgseg)"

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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.U16).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.msgpool)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.msgmap)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.msgmax)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.msgmnb)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.msgmni)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.msgssz)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.msgtql)
                    (PrimitiveLayouts.U16).writeNative(addr + 28L, value.msgseg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msginfo> = TYPE_LAYOUT
    }
}

public open class Mmsghdr(
    public var msgHdr: Msghdr,
    public var msgLen: CUint,
) {
    public open fun clone(): Mmsghdr = Mmsghdr(msgHdr, msgLen)

    override fun toString(): String = "Mmsghdr(msgHdr=$msgHdr, msgLen=$msgLen)"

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
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (Msghdr.typeLayout()).writeNative(addr, value.msgHdr)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.msgLen)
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

    override fun toString(): String = "Sembuf(semNum=$semNum, semOp=$semOp, semFlg=$semFlg)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.semNum)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.semOp)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.semFlg)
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
    public open fun clone(): InputEvent = InputEvent(time, type, code, value)

    override fun toString(): String = "InputEvent(time=$time, type=$type, code=$code, value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputEvent",
                    fields =
                        listOf(
                            FieldSpec("time", 16L, 8L),
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputEvent(
                        (Timeval.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr, value.time)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.type)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.code)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.value)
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

    override fun toString(): String = "InputId(bustype=$bustype, vendor=$vendor, product=$product, version=$version)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.bustype)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.vendor)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.product)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.version)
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

    override fun toString(): String = "InputAbsinfo(value=$value, minimum=$minimum, maximum=$maximum, fuzz=$fuzz, flat=$flat, resolution=$resolution)"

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
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.value)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.minimum)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.maximum)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.fuzz)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.flat)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.resolution)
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
    public var scancode: UByteArray,
) {
    public open fun clone(): InputKeymapEntry = InputKeymapEntry(flags, len, index, keycode, scancode)

    override fun toString(): String = "InputKeymapEntry(flags=$flags, len=$len, index=$index, keycode=$keycode, scancode=$scancode)"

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
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.flags)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.len)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.index)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.keycode)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + 8L, value.scancode)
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

    override fun toString(): String = "InputMask(type=$type, codesSize=$codesSize, codesPtr=$codesPtr)"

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
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.type)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.codesSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.codesPtr)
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

    override fun toString(): String = "FfReplay(length=$length, delay=$delay)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.length)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.delay)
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

    override fun toString(): String = "FfTrigger(button=$button, interval=$interval)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.button)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.interval)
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

    override fun toString(): String = "FfEnvelope(attackLength=$attackLength, attackLevel=$attackLevel, fadeLength=$fadeLength, fadeLevel=$fadeLevel)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.attackLength)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.attackLevel)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.fadeLength)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.fadeLevel)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfEnvelope> = TYPE_LAYOUT
    }
}

public open class FfConstantEffect(
    public var level: S16,
    public var envelope: FfEnvelope,
) {
    public open fun clone(): FfConstantEffect = FfConstantEffect(level, envelope)

    override fun toString(): String = "FfConstantEffect(level=$level, envelope=$envelope)"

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
                        (PrimitiveLayouts.I16).readNative(addr),
                        (FfEnvelope.typeLayout()).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.level)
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
    public open fun clone(): FfRampEffect = FfRampEffect(startLevel, endLevel, envelope)

    override fun toString(): String = "FfRampEffect(startLevel=$startLevel, endLevel=$endLevel, envelope=$envelope)"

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
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (FfEnvelope.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.startLevel)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.endLevel)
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

    override fun toString(): String = "FfConditionEffect(rightSaturation=$rightSaturation, leftSaturation=$leftSaturation, rightCoeff=$rightCoeff, leftCoeff=$leftCoeff, deadband=$deadband, center=$center)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.I16).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.rightSaturation)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.leftSaturation)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.rightCoeff)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.leftCoeff)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.deadband)
                    (PrimitiveLayouts.I16).writeNative(addr + 10L, value.center)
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

    public open fun clone(): FfPeriodicEffect = FfPeriodicEffect(waveform, period, magnitude, offset, phase, envelope, customLen, customData)

    override fun toString(): String = "FfPeriodicEffect(waveform=$waveform, period=$period, magnitude=$magnitude, offset=$offset, phase=$phase, envelope=$envelope, customLen=$customLen, customData=$customData)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (FfEnvelope.typeLayout()).readNative(addr + 10L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.waveform)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.period)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.magnitude)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.offset)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.phase)
                    (FfEnvelope.typeLayout()).writeNative(addr + 10L, value.envelope)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.customLen)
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

    override fun toString(): String = "FfRumbleEffect(strongMagnitude=$strongMagnitude, weakMagnitude=$weakMagnitude)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.strongMagnitude)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.weakMagnitude)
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
    public open fun clone(): FfEffect = FfEffect(type, id, direction, trigger, replay, u)

    override fun toString(): String = "FfEffect(type=$type, id=$id, direction=$direction, trigger=$trigger, replay=$replay, u=$u)"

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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (FfTrigger.typeLayout()).readNative(addr + 6L),
                        (FfReplay.typeLayout()).readNative(addr + 10L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.type)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.id)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.direction)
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

    override fun toString(): String = "DlPhdrInfo(dlpiAddr=$dlpiAddr, dlpiName=$dlpiName, dlpiPhdr=$dlpiPhdr, dlpiPhnum=$dlpiPhnum, dlpiAdds=$dlpiAdds, dlpiSubs=$dlpiSubs, dlpiTlsModid=$dlpiTlsModid, dlpiTlsData=$dlpiTlsData)"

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
                            FieldSpec("dlpiTlsModid", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.dlpiAdds)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.dlpiSubs)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.dlpiTlsModid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.dlpiTlsData)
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

    override fun toString(): String = "Elf32Phdr(pType=$pType, pOffset=$pOffset, pVaddr=$pVaddr, pPaddr=$pPaddr, pFilesz=$pFilesz, pMemsz=$pMemsz, pFlags=$pFlags, pAlign=$pAlign)"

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

    override fun toString(): String = "Elf64Phdr(pType=$pType, pFlags=$pFlags, pOffset=$pOffset, pVaddr=$pVaddr, pPaddr=$pPaddr, pFilesz=$pFilesz, pMemsz=$pMemsz, pAlign=$pAlign)"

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
    public var fSpare: ULongArray,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare)

    override fun toString(): String = "Statfs64(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fFrsize=$fFrsize, fFlags=$fFlags, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", 8L, 4L),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fSpare", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (FsidT.typeLayout()).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 88L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + 56L, value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fNamelen)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fFlags)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 88L, value.fSpare)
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
    public var fSpare: IntArray,
) {
    public open fun clone(): Statvfs64 = Statvfs64(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare)

    override fun toString(): String = "Statvfs64(fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFsid=$fFsid, fFlag=$fFlag, fNamemax=$fNamemax, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs64",
                    fields =
                        listOf(
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", 8L, 8L),
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs64(
                        (PrimitiveLayouts.U64).readNative(addr),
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
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr + 88L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fFavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fNamemax)
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr + 88L, value.fSpare)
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

    override fun toString(): String = "StackT(ssSp=$ssSp, ssFlags=$ssFlags, ssSize=$ssSize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("ssSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ssFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ssSize)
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
    public open fun clone(): PthreadAttrT = PthreadAttrT(size)

    override fun toString(): String = "PthreadAttrT(size=$size)"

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
    public var value: ULongArray,
) {
    public open fun clone(): SigsetT = SigsetT(value)

    override fun toString(): String = "SigsetT(value=$value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", 128L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uLongArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(16)).writeNative(addr, value.value)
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
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmAtime, shmDtime, shmCtime, shmCpid, shmLpid, shmNattch, pad1, pad2)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmCpid=$shmCpid, shmLpid=$shmLpid, shmNattch=$shmNattch, pad1=$pad1, pad2=$pad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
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
    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgStime, msgRtime, msgCtime, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, pad1, pad2)

    override fun toString(): String = "MsqidDs(msgPerm=$msgPerm, msgStime=$msgStime, msgRtime=$msgRtime, msgCtime=$msgCtime, msgCbytes=$msgCbytes, msgQnum=$msgQnum, msgQbytes=$msgQbytes, msgLspid=$msgLspid, msgLrpid=$msgLrpid, pad1=$pad1, pad2=$pad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("msgCbytes", 8L, 8L),
                            FieldSpec("msgQnum", 8L, 8L),
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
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
    public var fSpare: ULongArray,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid, fNamelen, fFrsize, fFlags, fSpare)

    override fun toString(): String = "Statfs(fType=$fType, fBsize=$fBsize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fFiles=$fFiles, fFfree=$fFfree, fFsid=$fFsid, fNamelen=$fNamelen, fFrsize=$fFrsize, fFlags=$fFlags, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", 8L, 4L),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fSpare", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (FsidT.typeLayout()).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 88L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + 56L, value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fNamelen)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fFlags)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 88L, value.fSpare)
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

    override fun toString(): String = "Msghdr(msgName=$msgName, msgNamelen=$msgNamelen, msgIov=$msgIov, msgIovlen=$msgIovlen, pad1=$pad1, msgControl=$msgControl, msgControllen=$msgControllen, pad2=$pad2, msgFlags=$msgFlags)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.pad1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.pad2)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.msgFlags)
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

    override fun toString(): String = "Cmsghdr(cmsgLen=$cmsgLen, pad1=$pad1, cmsgLevel=$cmsgLevel, cmsgType=$cmsgType)"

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
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.pad1)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.cmsgLevel)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

public open class SemT(
    public var value: IntArray,
) {
    public open fun clone(): SemT = SemT(value)

    override fun toString(): String = "SemT(value=$value)"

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
                        (PrimitiveArrayLayouts.intArray(8)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(8)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: IntArray,
    public var align: IntArray,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad, align)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siErrno=$siErrno, siCode=$siCode, pad=$pad, align=$align)"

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
                            FieldSpec("align", 0L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.intArray(29)).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.intArray(0)).readNative(addr + 128L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                    (PrimitiveArrayLayouts.intArray(29)).writeNative(addr + 12L, value.pad)
                    (PrimitiveArrayLayouts.intArray(0)).writeNative(addr + 128L, value.align)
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
    public var cCc: UByteArray,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios2 = Termios2(cIflag, cOflag, cCflag, cLflag, cLine, cCc, cIspeed, cOspeed)

    override fun toString(): String = "Termios2(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cLine=$cLine, cCc=$cCc, cIspeed=$cIspeed, cOspeed=$cOspeed)"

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
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U8).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uByteArray(19)).readNative(addr + 17L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.U8).writeNative(addr + 16L, value.cLine)
                    (PrimitiveArrayLayouts.uByteArray(19)).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.cIspeed)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios2> = TYPE_LAYOUT
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: CUint,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr, ipi6Ifindex)

    override fun toString(): String = "In6Pktinfo(ipi6Addr=$ipi6Addr, ipi6Ifindex=$ipi6Ifindex)"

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
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (In6Addr.typeLayout()).writeNative(addr, value.ipi6Addr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ipi6Ifindex)
                },
            )

        public fun typeLayout(): StructTypeLayout<In6Pktinfo> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(size)

    override fun toString(): String = "PthreadMutexattrT(size=$size)"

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
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEXATTR_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockattrT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(size)

    override fun toString(): String = "PthreadRwlockattrT(size=$size)"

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
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCKATTR_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var size: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(size, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })

    public open fun clone(): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

    public companion object {
        public operator fun invoke(size: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondattrT = PthreadCondattrT(size, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): PthreadCondattrT = PthreadCondattrT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<PthreadCondattrT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_CONDATTR_T), 4L), { ptr, layout -> PthreadCondattrT(ptr, layout) }, { it.size })
    }
}

public open class Sysinfo(
    public var uptime: CUlong,
    public var loads: ULongArray,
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
    public var reserved: UByteArray,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads, totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, reserved)

    override fun toString(): String = "Sysinfo(uptime=$uptime, loads=$loads, totalram=$totalram, freeram=$freeram, sharedram=$sharedram, bufferram=$bufferram, totalswap=$totalswap, freeswap=$freeswap, procs=$procs, pad=$pad, totalhigh=$totalhigh, freehigh=$freehigh, memUnit=$memUnit, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysinfo",
                    fields =
                        listOf(
                            FieldSpec("uptime", 8L, 8L),
                            FieldSpec("loads", 24L, 8L),
                            FieldSpec("totalram", 8L, 8L),
                            FieldSpec("freeram", 8L, 8L),
                            FieldSpec("sharedram", 8L, 8L),
                            FieldSpec("bufferram", 8L, 8L),
                            FieldSpec("totalswap", 8L, 8L),
                            FieldSpec("freeswap", 8L, 8L),
                            FieldSpec("procs", 2L, 2L),
                            FieldSpec("pad", 2L, 2L),
                            FieldSpec("totalhigh", 8L, 8L),
                            FieldSpec("freehigh", 8L, 8L),
                            FieldSpec("memUnit", 4L, 4L),
                            FieldSpec("reserved", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveArrayLayouts.uLongArray(3)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U16).readNative(addr + 80L),
                        (PrimitiveLayouts.U16).readNative(addr + 82L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 108L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.uptime)
                    (PrimitiveArrayLayouts.uLongArray(3)).writeNative(addr + 8L, value.loads)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.totalram)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.freeram)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.sharedram)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.bufferram)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.totalswap)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.freeswap)
                    (PrimitiveLayouts.U16).writeNative(addr + 80L, value.procs)
                    (PrimitiveLayouts.U16).writeNative(addr + 82L, value.pad)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.totalhigh)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.freehigh)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.memUnit)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 108L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunFamily: SaFamilyT,
    public var sunPath: UByteArray,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunFamily, sunPath)

    override fun toString(): String = "SockaddrUn(sunFamily=$sunFamily, sunPath=$sunPath)"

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
                        (PrimitiveArrayLayouts.uByteArray(108)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.sunFamily)
                    (PrimitiveArrayLayouts.uByteArray(108)).writeNative(addr + 2L, value.sunPath)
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
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssFamily, ssPad2, ssAlign)

    override fun toString(): String = "SockaddrStorage(ssFamily=$ssFamily, ssPad2=$ssPad2, ssAlign=$ssAlign)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssFamily", 2L, 2L),
                            FieldSpec("ssPad2", ((128 - 2 - 8).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("ssAlign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray((128 - 2 - 8).toInt())).readNative(addr + 2L),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray((128 - 2 - 8).toInt())).writeNative(addr + 2L, value.ssPad2)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign"), value.ssAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class Utsname(
    public var sysname: UByteArray,
    public var nodename: UByteArray,
    public var release: UByteArray,
    public var version: UByteArray,
    public var machine: UByteArray,
    public var domainname: UByteArray,
) {
    public open fun clone(): Utsname = Utsname(sysname, nodename, release, version, machine, domainname)

    override fun toString(): String = "Utsname(sysname=$sysname, nodename=$nodename, release=$release, version=$version, machine=$machine, domainname=$domainname)"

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
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 65L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 130L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 195L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 260L),
                        (PrimitiveArrayLayouts.uByteArray(65)).readNative(addr + 325L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr, value.sysname)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 65L, value.nodename)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 130L, value.release)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 195L, value.version)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 260L, value.machine)
                    (PrimitiveArrayLayouts.uByteArray(65)).writeNative(addr + 325L, value.domainname)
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
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOff, dReclen, dType, dName)

    override fun toString(): String = "Dirent(dIno=$dIno, dOff=$dOff, dReclen=$dReclen, dType=$dType, dName=$dName)"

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
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U8).readNative(addr + 18L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 19L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U8).writeNative(addr + 18L, value.dType)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 19L, value.dName)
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
    public var dName: UByteArray,
) {
    public open fun clone(): Dirent64 = Dirent64(dIno, dOff, dReclen, dType, dName)

    override fun toString(): String = "Dirent64(dIno=$dIno, dOff=$dOff, dReclen=$dReclen, dType=$dType, dName=$dName)"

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
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U8).readNative(addr + 18L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 19L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U8).writeNative(addr + 18L, value.dType)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 19L, value.dName)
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
    public var pad: LongArray,
) {
    public open fun clone(): MqAttr = MqAttr(mqFlags, mqMaxmsg, mqMsgsize, mqCurmsgs, pad)

    override fun toString(): String = "MqAttr(mqFlags=$mqFlags, mqMaxmsg=$mqMaxmsg, mqMsgsize=$mqMsgsize, mqCurmsgs=$mqCurmsgs, pad=$pad)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqFlags", 8L, 8L),
                            FieldSpec("mqMaxmsg", 8L, 8L),
                            FieldSpec("mqMsgsize", 8L, 8L),
                            FieldSpec("mqCurmsgs", 8L, 8L),
                            FieldSpec("pad", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.longArray(4)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mqFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mqMaxmsg)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mqMsgsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mqCurmsgs)
                    (PrimitiveArrayLayouts.longArray(4)).writeNative(addr + 32L, value.pad)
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

    override fun toString(): String = "SockaddrNl(nlFamily=$nlFamily, nlPad=$nlPad, nlPid=$nlPid, nlGroups=$nlGroups)"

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
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.nlFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.nlPad)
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
    public var pad: UByteArray,
) {
    public var sigevNotifyAttributes: MutPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevValue, sigevSigno, sigevNotify, sigevNotifyFunction, sigevNotifyAttributes, pad)

    override fun toString(): String = "Sigevent(sigevValue=$sigevValue, sigevSigno=$sigevSigno, sigevNotify=$sigevNotify, sigevNotifyFunction=$sigevNotifyFunction, sigevNotifyAttributes=$sigevNotifyAttributes, pad=$pad)"

    public companion object {
        public operator fun invoke(
            sigevValue: Sigval,
            sigevSigno: CInt,
            sigevNotify: CInt,
            sigevNotifyFunction: FnCallback,
            sigevNotifyAttributes: MutPtr,
            pad: UByteArray,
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
    public open fun clone(): PthreadMutexT = PthreadMutexT(size)

    override fun toString(): String = "PthreadMutexT(size=$size)"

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
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(size)

    override fun toString(): String = "PthreadRwlockT(size=$size)"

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
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var size: UByteArray,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(size)

    override fun toString(): String = "PthreadCondT(size=$size)"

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
                        (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T)).writeNative(addr, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}
