@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.ClockT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.RlimT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.SusecondsT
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
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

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
    public var pad0: UInt,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec, pad0)

    override fun toString(): String = "Timespec(tvSec=$tvSec, tvNsec=$tvNsec, pad0=$pad0)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 8L, 8L),
                            FieldSpec("pad0", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pad0)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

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
    public var reserved: LongArray,
) {
    public open fun clone(): Rusage = Rusage(ruUtime, ruStime, ruMaxrss, ruIxrss, ruIdrss, ruIsrss, ruMinflt, ruMajflt, ruNswap, ruInblock, ruOublock, ruMsgsnd, ruMsgrcv, ruNsignals, ruNvcsw, ruNivcsw, reserved)

    override fun toString(): String = "Rusage(ruUtime=$ruUtime, ruStime=$ruStime, ruMaxrss=$ruMaxrss, ruIxrss=$ruIxrss, ruIdrss=$ruIdrss, ruIsrss=$ruIsrss, ruMinflt=$ruMinflt, ruMajflt=$ruMajflt, ruNswap=$ruNswap, ruInblock=$ruInblock, ruOublock=$ruOublock, ruMsgsnd=$ruMsgsnd, ruMsgrcv=$ruMsgrcv, ruNsignals=$ruNsignals, ruNvcsw=$ruNvcsw, ruNivcsw=$ruNivcsw, reserved=$reserved)"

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
                            FieldSpec("reserved", 128L, 8L),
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
                        (PrimitiveArrayLayouts.longArray(16)).readNative(addr + 144L),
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
                    (PrimitiveArrayLayouts.longArray(16)).writeNative(addr + 144L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rusage> = TYPE_LAYOUT
    }
}

public open class Ipv6Mreq(
    public var ipv6mrMultiaddr: In6Addr,
    public var ipv6mrInterface: CInt,
) {
    public open fun clone(): Ipv6Mreq = Ipv6Mreq(ipv6mrMultiaddr, ipv6mrInterface)

    override fun toString(): String = "Ipv6Mreq(ipv6mrMultiaddr=$ipv6mrMultiaddr, ipv6mrInterface=$ipv6mrInterface)"

    public companion object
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

public open class In6Addr internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var s6Addr: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(s6Addr, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(fieldLayout, { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })

    public open fun clone(): In6Addr = In6Addr(s6Addr, fieldLayout)

    public companion object {
        public operator fun invoke(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): In6Addr = In6Addr(s6Addr, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): In6Addr = In6Addr(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 4L), { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })
    }
}
