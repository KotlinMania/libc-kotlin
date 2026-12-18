@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlonglong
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
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.NCCS
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.rustlang.core.Usize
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

// link.h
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

public open class GlobT internal constructor(
    public var glPathc: SizeT,
    public var glMatchc: SizeT,
    public var glOffs: SizeT,
    public var glFlags: CInt,
    glPathvCtorArg: MutPtr,
    unused3CtorArg: MutPtr,
    unused4CtorArg: MutPtr,
    unused5CtorArg: MutPtr,
    unused6CtorArg: MutPtr,
    unused7CtorArg: MutPtr,
    unused8CtorArg: MutPtr,
) {
    public var glPathv: MutPtr = glPathvCtorArg
        internal set

    public var unused3: MutPtr = unused3CtorArg
        internal set

    public var unused4: MutPtr = unused4CtorArg
        internal set

    public var unused5: MutPtr = unused5CtorArg
        internal set

    public var unused6: MutPtr = unused6CtorArg
        internal set

    public var unused7: MutPtr = unused7CtorArg
        internal set

    public var unused8: MutPtr = unused8CtorArg
        internal set

    public open fun clone(): GlobT = GlobT(glPathc, glMatchc, glOffs, glFlags, glPathv, unused3, unused4, unused5, unused6, unused7, unused8)

    override fun toString(): String = "glob_t { gl_pathc: $glPathc, gl_matchc: $glMatchc, gl_offs: $glOffs, gl_flags: $glFlags, gl_pathv: $glPathv, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5, __unused6: $unused6, __unused7: $unused7, __unused8: $unused8 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glMatchc", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glOffs", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("glFlags", 4L, 4L),
                            FieldSpec("glPathv", 8L, 8L),
                            FieldSpec("unused3", 8L, 8L),
                            FieldSpec("unused4", 8L, 8L),
                            FieldSpec("unused5", 8L, 8L),
                            FieldSpec("unused6", 8L, 8L),
                            FieldSpec("unused7", 8L, 8L),
                            FieldSpec("unused8", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GlobT(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glMatchc")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused8")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathc"), value.glPathc)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glMatchc"), value.glMatchc)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs"), value.glOffs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glFlags"), value.glFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glPathv"), value.glPathv)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6"), value.unused6)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7"), value.unused7)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused8"), value.unused8)
                },
            )

        public fun typeLayout(): StructTypeLayout<GlobT> = TYPE_LAYOUT

        public operator fun invoke(
            glPathc: SizeT,
            glMatchc: SizeT,
            glOffs: SizeT,
            glFlags: CInt,
            glPathv: MutPtr,
            unused3: MutPtr,
            unused4: MutPtr,
            unused5: MutPtr,
            unused6: MutPtr,
            unused7: MutPtr,
            unused8: MutPtr,
        ): GlobT =
            GlobT(
                glPathc = glPathc,
                glMatchc = glMatchc,
                glOffs = glOffs,
                glFlags = glFlags,
                glPathvCtorArg = glPathv,
                unused3CtorArg = unused3,
                unused4CtorArg = unused4,
                unused5CtorArg = unused5,
                unused6CtorArg = unused6,
                unused7CtorArg = unused7,
                unused8CtorArg = unused8,
            )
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
    tmZoneCtorArg: MutPtr,
) {
    public var tmZone: MutPtr = tmZoneCtorArg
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
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone")),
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
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmZone"), value.tmZone)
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
            tmZone: MutPtr,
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

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    internal var siPid: PidT,
    internal var siUid: UidT,
    internal var siStatus: CInt,
    internal var siAddr: MutPtr,
    internal var siValue: Sigval,
    public var pad1: CLong,
    public var pad2: MutableList<CInt>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, siPid, siUid, siStatus, siAddr, siValue.clone(), pad1, pad2.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, si_pid: $siPid, si_uid: $siUid, si_status: $siStatus, si_addr: $siAddr, si_value: $siValue, _pad1: $pad1, _pad2: $pad2 }"

    public open fun siAddr(): MutPtr = this.siAddr

    public open fun siValue(): Sigval = this.siValue

    public open fun siPid(): PidT = this.siPid

    public open fun siUid(): UidT = this.siUid

    public open fun siStatus(): CInt = this.siStatus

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
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siStatus", 4L, 4L),
                            FieldSpec("siAddr", 8L, 8L),
                            FieldSpec("siValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                            FieldSpec("pad1", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad2", 28L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siValue")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 7)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.siUid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.siStatus)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.siAddr)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siValue"), value.siValue)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 7)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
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
                            FieldSpec("saMask", 16L, 4L),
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

public open class SockaddrIn(
    public var sinLen: UByte,
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: MutableList<CChar>,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr.clone(), sinZero.toMutableList())

    override fun toString(): String = "sockaddr_in { sin_len: $sinLen, sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: $sinZero }"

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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: MutableList<CcT>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_cc: $cCc, c_ispeed: $cIspeed, c_ospeed: $cOspeed }"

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
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lStart: OffT,
    public var lLen: OffT,
    public var lPid: PidT,
    public var lType: CShort,
    public var lWhence: CShort,
    public var lSysid: CInt,
) {
    public open fun clone(): Flock = Flock(lStart, lLen, lPid, lType, lWhence, lSysid)

    override fun toString(): String = "flock { l_start: $lStart, l_len: $lLen, l_pid: $lPid, l_type: $lType, l_whence: $lWhence, l_sysid: $lSysid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                            FieldSpec("lPid", 4L, 4L),
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lSysid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 22L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.lPid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 20L, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 22L, value.lWhence)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.lSysid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
    }
}

public open class SfHdtr internal constructor(
    headersCtorArg: MutPtr,
    public var hdrCnt: CInt,
    trailersCtorArg: MutPtr,
    public var trlCnt: CInt,
) {
    public var headers: MutPtr = headersCtorArg
        internal set

    public var trailers: MutPtr = trailersCtorArg
        internal set

    public open fun clone(): SfHdtr = SfHdtr(headers, hdrCnt, trailers, trlCnt)

    override fun toString(): String = "sf_hdtr { headers: $headers, hdr_cnt: $hdrCnt, trailers: $trailers, trl_cnt: $trlCnt }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SfHdtr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SfHdtr",
                    fields =
                        listOf(
                            FieldSpec("headers", 8L, 8L),
                            FieldSpec("hdrCnt", 4L, 4L),
                            FieldSpec("trailers", 8L, 8L),
                            FieldSpec("trlCnt", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SfHdtr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.headers)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.hdrCnt)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.trailers)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.trlCnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<SfHdtr> = TYPE_LAYOUT

        public operator fun invoke(
            headers: MutPtr,
            hdrCnt: CInt,
            trailers: MutPtr,
            trlCnt: CInt,
        ): SfHdtr =
            SfHdtr(
                headersCtorArg = headers,
                hdrCnt = hdrCnt,
                trailersCtorArg = trailers,
                trlCnt = trlCnt,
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
    public var intNCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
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

    public open fun clone(): Lconv = Lconv(decimalPoint, thousandsSep, grouping, intCurrSymbol, currencySymbol, monDecimalPoint, monThousandsSep, monGrouping, positiveSign, negativeSign, intFracDigits, fracDigits, pCsPrecedes, pSepBySpace, nCsPrecedes, nSepBySpace, pSignPosn, nSignPosn, intPCsPrecedes, intNCsPrecedes, intPSepBySpace, intNSepBySpace, intPSignPosn, intNSignPosn)

    override fun toString(): String = "lconv { decimal_point: $decimalPoint, thousands_sep: $thousandsSep, grouping: $grouping, int_curr_symbol: $intCurrSymbol, currency_symbol: $currencySymbol, mon_decimal_point: $monDecimalPoint, mon_thousands_sep: $monThousandsSep, mon_grouping: $monGrouping, positive_sign: $positiveSign, negative_sign: $negativeSign, int_frac_digits: $intFracDigits, frac_digits: $fracDigits, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, p_sign_posn: $pSignPosn, n_sign_posn: $nSignPosn, int_p_cs_precedes: $intPCsPrecedes, int_n_cs_precedes: $intNCsPrecedes, int_p_sep_by_space: $intPSepBySpace, int_n_sep_by_space: $intNSepBySpace, int_p_sign_posn: $intPSignPosn, int_n_sign_posn: $intNSignPosn }"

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
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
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
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 89L, value.intNCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 90L, value.intPSepBySpace)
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
            intNCsPrecedes: CChar,
            intPSepBySpace: CChar,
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
                intNCsPrecedes = intNCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intNSepBySpace = intNSepBySpace,
                intPSignPosn = intPSignPosn,
                intNSignPosn = intNSignPosn,
            )
    }
}

public open class Cmsgcred(
    public var cmcredPid: PidT,
    public var cmcredUid: UidT,
    public var cmcredEuid: UidT,
    public var cmcredGid: GidT,
    public var cmcredNgroups: CShort,
    public var cmcredGroups: UIntArray,
) {
    public open fun clone(): Cmsgcred = Cmsgcred(cmcredPid, cmcredUid, cmcredEuid, cmcredGid, cmcredNgroups, cmcredGroups.copyOf())

    override fun toString(): String = "cmsgcred { cmcred_pid: $cmcredPid, cmcred_uid: $cmcredUid, cmcred_euid: $cmcredEuid, cmcred_gid: $cmcredGid, cmcred_ngroups: $cmcredNgroups, cmcred_groups: ${cmcredGroups.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsgcred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsgcred",
                    fields =
                        listOf(
                            FieldSpec("cmcredPid", 4L, 4L),
                            FieldSpec("cmcredUid", 4L, 4L),
                            FieldSpec("cmcredEuid", 4L, 4L),
                            FieldSpec("cmcredGid", 4L, 4L),
                            FieldSpec("cmcredNgroups", 2L, 2L),
                            FieldSpec("cmcredGroups", ((CMGROUP_MAX).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsgcred(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 16L),
                        (PrimitiveArrayLayouts.uIntArray(CMGROUP_MAX.toIndex())).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.cmcredPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cmcredUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cmcredEuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cmcredGid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 16L, value.cmcredNgroups)
                    (PrimitiveArrayLayouts.uIntArray(CMGROUP_MAX.toIndex())).writeNative(addr + 20L, value.cmcredGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsgcred> = TYPE_LAYOUT
    }
}

public open class Rtprio(
    public var type: CUshort,
    public var prio: CUshort,
) {
    public open fun clone(): Rtprio = Rtprio(type, prio)

    override fun toString(): String = "rtprio { type_: $type, prio: $prio }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rtprio> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rtprio",
                    fields =
                        listOf(
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("prio", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rtprio(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.type)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.prio)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rtprio> = TYPE_LAYOUT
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

public open class Timex(
    public var modes: CUint,
    public var offset: CLong,
    public var freq: CLong,
    public var maxerror: CLong,
    public var esterror: CLong,
    public var status: CInt,
    public var constant: CLong,
    public var precision: CLong,
    public var tolerance: CLong,
    public var ppsfreq: CLong,
    public var jitter: CLong,
    public var shift: CInt,
    public var stabil: CLong,
    public var jitcnt: CLong,
    public var calcnt: CLong,
    public var errcnt: CLong,
    public var stbcnt: CLong,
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
                            FieldSpec("offset", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("freq", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("maxerror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("esterror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("constant", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("precision", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tolerance", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ppsfreq", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("jitter", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shift", 4L, 4L),
                            FieldSpec("stabil", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("jitcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("calcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("errcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stbcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timex(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("offset")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("constant")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("precision")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tolerance")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.modes)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("offset"), value.offset)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq"), value.freq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror"), value.maxerror)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror"), value.esterror)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status"), value.status)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("constant"), value.constant)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("precision"), value.precision)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tolerance"), value.tolerance)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq"), value.ppsfreq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter"), value.jitter)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift"), value.shift)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil"), value.stabil)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt"), value.jitcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt"), value.calcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt"), value.errcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt"), value.stbcnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timex> = TYPE_LAYOUT
    }
}

public open class Ntptimeval(
    public var time: Timespec,
    public var maxerror: CLong,
    public var esterror: CLong,
    public var tai: CLong,
    public var timeState: CInt,
) {
    public open fun clone(): Ntptimeval = Ntptimeval(time.clone(), maxerror, esterror, tai, timeState)

    override fun toString(): String = "ntptimeval { time: $time, maxerror: $maxerror, esterror: $esterror, tai: $tai, time_state: $timeState }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ntptimeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ntptimeval",
                    fields =
                        listOf(
                            FieldSpec("time", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("maxerror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("esterror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tai", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("timeState", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ntptimeval(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("timeState")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror"), value.maxerror)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror"), value.esterror)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai"), value.tai)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("timeState"), value.timeState)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ntptimeval> = TYPE_LAYOUT
    }
}

public open class AcceptFilterArg(
    public var afName: MutableList<CChar>,
    public var afArg: MutableList<CChar>,
) {
    public open fun clone(): AcceptFilterArg = AcceptFilterArg(afName.toMutableList(), afArg.toMutableList())

    override fun toString(): String = "accept_filter_arg { af_name: $afName, af_arg: $afArg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AcceptFilterArg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AcceptFilterArg",
                    fields =
                        listOf(
                            FieldSpec("afName", 16L, 1L),
                            FieldSpec("afArg", ((256u.toUsize() - 16u.toUsize()).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AcceptFilterArg(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (256u.toUsize() - 16u.toUsize()).toIndex())).readNative(addr + 16L).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr, value.afName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (256u.toUsize() - 16u.toUsize()).toIndex())).writeNative(addr + 16L, value.afArg)
                },
            )

        public fun typeLayout(): StructTypeLayout<AcceptFilterArg> = TYPE_LAYOUT
    }
}

public open class PtraceIoDesc internal constructor(
    public var piodOp: CInt,
    piodOffsCtorArg: MutPtr,
    piodAddrCtorArg: MutPtr,
    public var piodLen: SizeT,
) {
    public var piodOffs: MutPtr = piodOffsCtorArg
        internal set

    public var piodAddr: MutPtr = piodAddrCtorArg
        internal set

    public open fun clone(): PtraceIoDesc = PtraceIoDesc(piodOp, piodOffs, piodAddr, piodLen)

    override fun toString(): String = "ptrace_io_desc { piod_op: $piodOp, piod_offs: $piodOffs, piod_addr: $piodAddr, piod_len: $piodLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceIoDesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceIoDesc",
                    fields =
                        listOf(
                            FieldSpec("piodOp", 4L, 4L),
                            FieldSpec("piodOffs", 8L, 8L),
                            FieldSpec("piodAddr", 8L, 8L),
                            FieldSpec("piodLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceIoDesc(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("piodLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.piodOp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.piodOffs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.piodAddr)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("piodLen"), value.piodLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceIoDesc> = TYPE_LAYOUT

        public operator fun invoke(
            piodOp: CInt,
            piodOffs: MutPtr,
            piodAddr: MutPtr,
            piodLen: SizeT,
        ): PtraceIoDesc =
            PtraceIoDesc(
                piodOp = piodOp,
                piodOffsCtorArg = piodOffs,
                piodAddrCtorArg = piodAddr,
                piodLen = piodLen,
            )
    }
}

// bpf.h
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
    public var bsRecv: CUint,
    public var bsDrop: CUint,
) {
    public open fun clone(): BpfStat = BpfStat(bsRecv, bsDrop)

    override fun toString(): String = "bpf_stat { bs_recv: $bsRecv, bs_drop: $bsDrop }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BpfStat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BpfStat",
                    fields =
                        listOf(
                            FieldSpec("bsRecv", 4L, 4L),
                            FieldSpec("bsDrop", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BpfStat(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.bsRecv)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.bsDrop)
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
    public var bhHdrlen: CUshort,
) {
    public open fun clone(): BpfHdr = BpfHdr(bhTstamp.clone(), bhCaplen, bhDatalen, bhHdrlen)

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
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhHdrlen")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhTstamp"), value.bhTstamp)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhCaplen"), value.bhCaplen)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhDatalen"), value.bhDatalen)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bhHdrlen"), value.bhHdrlen)
                },
            )

        public fun typeLayout(): StructTypeLayout<BpfHdr> = TYPE_LAYOUT
    }
}

public open class BpfInsn(
    public var code: CUshort,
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
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.code)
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

// elf.h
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

// link.h
public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: ElfAddr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: ElfHalf,
    public var dlpiAdds: CUlonglong,
    public var dlpiSubs: CUlonglong,
    public var dlpiTlsModid: Usize,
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
            dlpiAddr: ElfAddr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: ElfHalf,
            dlpiAdds: CUlonglong,
            dlpiSubs: CUlonglong,
            dlpiTlsModid: Usize,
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

public open class IpcPerm(
    public var cuid: UidT,
    public var cgid: GidT,
    public var uid: UidT,
    public var gid: GidT,
    public var mode: ModeT,
    public var seq: CUshort,
    public var key: KeyT,
) {
    public open fun clone(): IpcPerm = IpcPerm(cuid, cgid, uid, gid, mode, seq, key)

    override fun toString(): String = "ipc_perm { cuid: $cuid, cgid: $cgid, uid: $uid, gid: $gid, mode: $mode, seq: $seq, key: $key }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("mode", 2L, 2L),
                            FieldSpec("seq", 2L, 2L),
                            FieldSpec("key", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 18L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.gid)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.mode)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 18L, value.seq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class Eui64(
    public var octet: UByteArray,
) {
    public open fun clone(): Eui64 = Eui64(octet.copyOf())

    override fun toString(): String = "eui64 { octet: ${octet.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Eui64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Eui64",
                    fields =
                        listOf(
                            FieldSpec("octet", ((EUI64_LEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Eui64(
                        (PrimitiveArrayLayouts.uByteArray(EUI64_LEN.toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(EUI64_LEN.toIndex())).writeNative(addr, value.octet)
                },
            )

        public fun typeLayout(): StructTypeLayout<Eui64> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var ssLen: UByte,
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssAlign: Long,
    public var ssPad2: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1.copyOf(), ssAlign, ssPad2.copyOf())

    override fun toString(): String = "sockaddr_storage { ss_len: $ssLen, ss_family: $ssFamily, __ss_pad1: ${ssPad1.asList()}, __ss_align: $ssAlign, __ss_pad2: ${ssPad2.asList()} }"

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
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 2L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(112)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ssAlign)
                    (PrimitiveArrayLayouts.uByteArray(112)).writeNative(addr + 16L, value.ssPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}
