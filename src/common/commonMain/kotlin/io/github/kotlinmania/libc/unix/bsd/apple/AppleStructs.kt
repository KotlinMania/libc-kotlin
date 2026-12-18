@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.apple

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
import io.github.kotlinmania.libc.unix.IFNAMSIZ
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InAddrT
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.bsd.BlkcntT
import io.github.kotlinmania.libc.unix.bsd.FsidT
import io.github.kotlinmania.libc.unix.bsd.NCCS
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.libc.unix.bsd.Sockaddr
import io.github.kotlinmania.libc.unix.bsd.SockaddrIn6
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.apple.b64.IfData
import io.github.kotlinmania.libc.unix.bsd.apple.b64.Timeval32
import io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64.BooleanT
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
import io.github.kotlinmania.rustlang.core.mem.addrOf
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.readUnaligned
import io.github.kotlinmania.rustlang.core.result.Result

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

public open class Aiocb internal constructor(
    public var aioFildes: CInt,
    public var aioOffset: OffT,
    aioBufCtorArg: MutPtr,
    public var aioNbytes: SizeT,
    public var aioReqprio: CInt,
    public var aioSigevent: Sigevent,
    public var aioLioOpcode: CInt,
) {
    public var aioBuf: MutPtr = aioBufCtorArg
        internal set

    public open fun clone(): Aiocb = Aiocb(aioFildes, aioOffset, aioBuf, aioNbytes, aioReqprio, aioSigevent.clone(), aioLioOpcode)

    override fun toString(): String = "aiocb { aio_fildes: $aioFildes, aio_offset: $aioOffset, aio_buf: $aioBuf, aio_nbytes: $aioNbytes, aio_reqprio: $aioReqprio, aio_sigevent: $aioSigevent, aio_lio_opcode: $aioLioOpcode }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Aiocb> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Aiocb",
                    fields =
                        listOf(
                            FieldSpec("aioFildes", 4L, 4L),
                            FieldSpec("aioOffset", 8L, 8L),
                            FieldSpec("aioBuf", 8L, 8L),
                            FieldSpec("aioNbytes", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("aioReqprio", 4L, 4L),
                            FieldSpec("aioSigevent", Sigevent.typeLayout().sizeBytes, Sigevent.typeLayout().alignBytes),
                            FieldSpec("aioLioOpcode", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Aiocb(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio")),
                        (Sigevent.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aioFildes)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.aioOffset)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.aioBuf)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioNbytes"), value.aioNbytes)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioReqprio"), value.aioReqprio)
                    (Sigevent.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioSigevent"), value.aioSigevent)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aioLioOpcode"), value.aioLioOpcode)
                },
            )

        public fun typeLayout(): StructTypeLayout<Aiocb> = TYPE_LAYOUT

        public operator fun invoke(
            aioFildes: CInt,
            aioOffset: OffT,
            aioBuf: MutPtr,
            aioNbytes: SizeT,
            aioReqprio: CInt,
            aioSigevent: Sigevent,
            aioLioOpcode: CInt,
        ): Aiocb =
            Aiocb(
                aioFildes = aioFildes,
                aioOffset = aioOffset,
                aioBufCtorArg = aioBuf,
                aioNbytes = aioNbytes,
                aioReqprio = aioReqprio,
                aioSigevent = aioSigevent,
                aioLioOpcode = aioLioOpcode,
            )
    }
}

public open class GlobT internal constructor(
    public var glPathc: SizeT,
    public var unused1: CInt,
    public var glOffs: SizeT,
    public var unused2: CInt,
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

    public open fun clone(): GlobT = GlobT(glPathc, unused1, glOffs, unused2, glPathv, unused3, unused4, unused5, unused6, unused7, unused8)

    override fun toString(): String = "glob_t { gl_pathc: $glPathc, __unused1: $unused1, gl_offs: $glOffs, __unused2: $unused2, gl_pathv: $glPathv, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5, __unused6: $unused6, __unused7: $unused7, __unused8: $unused8 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GlobT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GlobT",
                    fields =
                        listOf(
                            FieldSpec("glPathc", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("glOffs", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("unused2", 4L, 4L),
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
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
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
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glOffs"), value.glOffs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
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
            unused1: CInt,
            glOffs: SizeT,
            unused2: CInt,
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
                unused1 = unused1,
                glOffs = glOffs,
                unused2 = unused2,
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

public open class MachTimebaseInfo(
    public var numer: UInt,
    public var denom: UInt,
) {
    public open fun clone(): MachTimebaseInfo = MachTimebaseInfo(numer, denom)

    override fun toString(): String = "mach_timebase_info { numer: $numer, denom: $denom }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MachTimebaseInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MachTimebaseInfo",
                    fields =
                        listOf(
                            FieldSpec("numer", 4L, 4L),
                            FieldSpec("denom", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MachTimebaseInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.numer)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.denom)
                },
            )

        public fun typeLayout(): StructTypeLayout<MachTimebaseInfo> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stIno: InoT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stBirthtime: TimeT,
    public var stBirthtimeNsec: CLong,
    public var stSize: OffT,
    public var stBlocks: BlkcntT,
    public var stBlksize: BlksizeT,
    public var stFlags: UInt,
    public var stGen: UInt,
    public var stLspare: Int,
    public var stQspare: LongArray,
) {
    public open fun clone(): Stat = Stat(stDev, stMode, stNlink, stIno, stUid, stGid, stRdev, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stBirthtime, stBirthtimeNsec, stSize, stBlocks, stBlksize, stFlags, stGen, stLspare, stQspare.copyOf())

    override fun toString(): String = "stat { st_dev: $stDev, st_mode: $stMode, st_nlink: $stNlink, st_ino: $stIno, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_birthtime: $stBirthtime, st_birthtime_nsec: $stBirthtimeNsec, st_size: $stSize, st_blocks: $stBlocks, st_blksize: $stBlksize, st_flags: $stFlags, st_gen: $stGen, st_lspare: $stLspare, st_qspare: ${stQspare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stMode", 2L, 2L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBirthtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBirthtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stFlags", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stLspare", 4L, 4L),
                            FieldSpec("stQspare", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stLspare")),
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stQspare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.stMode)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.stNlink)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stGid)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.stRdev)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime"), value.stBirthtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec"), value.stBirthtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags"), value.stFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen"), value.stGen)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stLspare"), value.stLspare)
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stQspare"), value.stQspare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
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
    // Requires it to be union for tests
    // pub siValue: sigval,
    public var pad: MutableList<Usize>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, siPid, siUid, siStatus, siAddr, pad.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, si_pid: $siPid, si_uid: $siUid, si_status: $siStatus, si_addr: $siAddr, _pad: $pad }"

    public open fun siAddr(): MutPtr = this.siAddr

    public open fun siValue(): Sigval {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var siPid: PidT,
            public var siUid: UidT,
            public var siStatus: CInt,
            public var siAddr: MutPtr,
            public var siValue: Sigval,
        )
        fun localTypeLayoutL1638C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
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
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("siValue")),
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
                    (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("siValue"), value.siValue)
                },
            )
        }
        return (localTypeLayoutL1638C15()).readNative(((constPtrFromRustCast(this)).cast()).rawAddress).siValue
    }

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
                            FieldSpec("pad", ((9).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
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
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 9)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad")).toMutableList(),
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
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 9)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad"), value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    // Note(union): this field is actually a union
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saFlags: CInt,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask, saFlags)

    override fun toString(): String = "sigaction { sa_sigaction: $saSigaction, sa_mask: $saMask, sa_flags: $saFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigaction> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigaction",
                    fields =
                        listOf(
                            FieldSpec("saSigaction", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("saMask", 4L, 4L),
                            FieldSpec("saFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigaction")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saSigaction"), value.saSigaction)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask"), value.saMask)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags"), value.saFlags)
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

public open class FstoreT(
    public var fstFlags: CUint,
    public var fstPosmode: CInt,
    public var fstOffset: OffT,
    public var fstLength: OffT,
    public var fstBytesalloc: OffT,
) {
    public open fun clone(): FstoreT = FstoreT(fstFlags, fstPosmode, fstOffset, fstLength, fstBytesalloc)

    override fun toString(): String = "fstore_t { fst_flags: $fstFlags, fst_posmode: $fstPosmode, fst_offset: $fstOffset, fst_length: $fstLength, fst_bytesalloc: $fstBytesalloc }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FstoreT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FstoreT",
                    fields =
                        listOf(
                            FieldSpec("fstFlags", 4L, 4L),
                            FieldSpec("fstPosmode", 4L, 4L),
                            FieldSpec("fstOffset", 8L, 8L),
                            FieldSpec("fstLength", 8L, 8L),
                            FieldSpec("fstBytesalloc", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FstoreT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.fstFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.fstPosmode)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fstOffset)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.fstLength)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.fstBytesalloc)
                },
            )

        public fun typeLayout(): StructTypeLayout<FstoreT> = TYPE_LAYOUT
    }
}

public open class FpunchholeT(
    public var fpFlags: CUint,
    // unused
    public var reserved: CUint,
    // (to maintain 8-byte alignment)
    public var fpOffset: OffT,
    // IN: start of the region
    public var fpLength: OffT,
) {
    public open fun clone(): FpunchholeT = FpunchholeT(fpFlags, reserved, fpOffset, fpLength)

    override fun toString(): String = "fpunchhole_t { fp_flags: $fpFlags, reserved: $reserved, fp_offset: $fpOffset, fp_length: $fpLength }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FpunchholeT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FpunchholeT",
                    fields =
                        listOf(
                            FieldSpec("fpFlags", 4L, 4L),
                            FieldSpec("reserved", 4L, 4L),
                            FieldSpec("fpOffset", 8L, 8L),
                            FieldSpec("fpLength", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FpunchholeT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.fpFlags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.reserved)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fpOffset)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.fpLength)
                },
            )

        public fun typeLayout(): StructTypeLayout<FpunchholeT> = TYPE_LAYOUT
    }
}

public open class FtrimactivefileT(
    public var ftaOffset: OffT,
    public var ftaLength: OffT,
) {
    public open fun clone(): FtrimactivefileT = FtrimactivefileT(ftaOffset, ftaLength)

    override fun toString(): String = "ftrimactivefile_t { fta_offset: $ftaOffset, fta_length: $ftaLength }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FtrimactivefileT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FtrimactivefileT",
                    fields =
                        listOf(
                            FieldSpec("ftaOffset", 8L, 8L),
                            FieldSpec("ftaLength", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FtrimactivefileT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.ftaOffset)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.ftaLength)
                },
            )

        public fun typeLayout(): StructTypeLayout<FtrimactivefileT> = TYPE_LAYOUT
    }
}

public open class FspecreadT(
    public var fsrFlags: CUint,
    public var reserved: CUint,
    public var fsrOffset: OffT,
    public var fsrLength: OffT,
) {
    public open fun clone(): FspecreadT = FspecreadT(fsrFlags, reserved, fsrOffset, fsrLength)

    override fun toString(): String = "fspecread_t { fsr_flags: $fsrFlags, reserved: $reserved, fsr_offset: $fsrOffset, fsr_length: $fsrLength }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FspecreadT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FspecreadT",
                    fields =
                        listOf(
                            FieldSpec("fsrFlags", 4L, 4L),
                            FieldSpec("reserved", 4L, 4L),
                            FieldSpec("fsrOffset", 8L, 8L),
                            FieldSpec("fsrLength", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FspecreadT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.fsrFlags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.reserved)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.fsrOffset)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.fsrLength)
                },
            )

        public fun typeLayout(): StructTypeLayout<FspecreadT> = TYPE_LAYOUT
    }
}

public open class Radvisory(
    public var raOffset: OffT,
    public var raCount: CInt,
) {
    public open fun clone(): Radvisory = Radvisory(raOffset, raCount)

    override fun toString(): String = "radvisory { ra_offset: $raOffset, ra_count: $raCount }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Radvisory> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Radvisory",
                    fields =
                        listOf(
                            FieldSpec("raOffset", 8L, 8L),
                            FieldSpec("raCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Radvisory(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.raOffset)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.raCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<Radvisory> = TYPE_LAYOUT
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
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax)

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 4L, 4L),
                            FieldSpec("fBfree", 4L, 4L),
                            FieldSpec("fBavail", 4L, 4L),
                            FieldSpec("fFiles", 4L, 4L),
                            FieldSpec("fFfree", 4L, 4L),
                            FieldSpec("fFavail", 4L, 4L),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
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

public open class Kevent64S(
    public var ident: ULong,
    public var filter: Short,
    public var flags: UShort,
    public var fflags: UInt,
    public var data: Long,
    public var udata: ULong,
    public var ext: ULongArray,
) {
    public open fun clone(): Kevent64S = Kevent64S(ident, filter, flags, fflags, data, udata, ext.copyOf())

    override fun toString(): String = "kevent64_s { ident: $ident, filter: $filter, flags: $flags, fflags: $fflags, data: $data, udata: $udata, ext: ${ext.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent64S> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent64S",
                    fields =
                        listOf(
                            FieldSpec("ident", 8L, 8L),
                            FieldSpec("filter", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("fflags", 4L, 4L),
                            FieldSpec("data", 8L, 8L),
                            FieldSpec("udata", 8L, 8L),
                            FieldSpec("ext", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Kevent64S(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uLongArray(2)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ident)
                    (PrimitiveLayouts.I16).writeNative(addr + 8L, value.filter)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.fflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.data)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.udata)
                    (PrimitiveArrayLayouts.uLongArray(2)).writeNative(addr + 32L, value.ext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Kevent64S> = TYPE_LAYOUT
    }
}

public open class Dqblk(
    public var dqbBhardlimit: ULong,
    public var dqbBsoftlimit: ULong,
    public var dqbCurbytes: ULong,
    public var dqbIhardlimit: UInt,
    public var dqbIsoftlimit: UInt,
    public var dqbCurinodes: UInt,
    public var dqbBtime: UInt,
    public var dqbItime: UInt,
    public var dqbId: UInt,
    public var dqbSpare: UIntArray,
) {
    public open fun clone(): Dqblk = Dqblk(dqbBhardlimit, dqbBsoftlimit, dqbCurbytes, dqbIhardlimit, dqbIsoftlimit, dqbCurinodes, dqbBtime, dqbItime, dqbId, dqbSpare.copyOf())

    override fun toString(): String = "dqblk { dqb_bhardlimit: $dqbBhardlimit, dqb_bsoftlimit: $dqbBsoftlimit, dqb_curbytes: $dqbCurbytes, dqb_ihardlimit: $dqbIhardlimit, dqb_isoftlimit: $dqbIsoftlimit, dqb_curinodes: $dqbCurinodes, dqb_btime: $dqbBtime, dqb_itime: $dqbItime, dqb_id: $dqbId, dqb_spare: ${dqbSpare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dqblk> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dqblk",
                    fields =
                        listOf(
                            FieldSpec("dqbBhardlimit", 8L, 8L),
                            FieldSpec("dqbBsoftlimit", 8L, 8L),
                            FieldSpec("dqbCurbytes", 8L, 8L),
                            FieldSpec("dqbIhardlimit", 4L, 4L),
                            FieldSpec("dqbIsoftlimit", 4L, 4L),
                            FieldSpec("dqbCurinodes", 4L, 4L),
                            FieldSpec("dqbBtime", 4L, 4L),
                            FieldSpec("dqbItime", 4L, 4L),
                            FieldSpec("dqbId", 4L, 4L),
                            FieldSpec("dqbSpare", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dqblk(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dqbBhardlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dqbBsoftlimit)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.dqbCurbytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.dqbIhardlimit)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.dqbIsoftlimit)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.dqbCurinodes)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.dqbBtime)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.dqbItime)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.dqbId)
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr + 48L, value.dqbSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dqblk> = TYPE_LAYOUT
    }
}

public open class IfMsghdr(
    public var ifmMsglen: CUshort,
    public var ifmVersion: CUchar,
    public var ifmType: CUchar,
    public var ifmAddrs: CInt,
    public var ifmFlags: CInt,
    public var ifmIndex: CUshort,
    public var ifmData: IfData,
) {
    public open fun clone(): IfMsghdr = IfMsghdr(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmData.clone())

    override fun toString(): String = "if_msghdr { ifm_msglen: $ifmMsglen, ifm_version: $ifmVersion, ifm_type: $ifmType, ifm_addrs: $ifmAddrs, ifm_flags: $ifmFlags, ifm_index: $ifmIndex, ifm_data: $ifmData }"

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
                ),
                { addr ->
                    IfMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (IfData.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifmAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifmFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifmIndex)
                    (IfData.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData"), value.ifmData)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfMsghdr> = TYPE_LAYOUT
    }
}

public open class IfaMsghdr(
    public var ifamMsglen: CUshort,
    public var ifamVersion: CUchar,
    public var ifamType: CUchar,
    public var ifamAddrs: CInt,
    public var ifamFlags: CInt,
    public var ifamIndex: CUshort,
    public var ifamMetric: CInt,
) {
    public open fun clone(): IfaMsghdr = IfaMsghdr(ifamMsglen, ifamVersion, ifamType, ifamAddrs, ifamFlags, ifamIndex, ifamMetric)

    override fun toString(): String = "ifa_msghdr { ifam_msglen: $ifamMsglen, ifam_version: $ifamVersion, ifam_type: $ifamType, ifam_addrs: $ifamAddrs, ifam_flags: $ifamFlags, ifam_index: $ifamIndex, ifam_metric: $ifamMetric }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfaMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfaMsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifamMsglen", 2L, 2L),
                            FieldSpec("ifamVersion", 1L, 1L),
                            FieldSpec("ifamType", 1L, 1L),
                            FieldSpec("ifamAddrs", 4L, 4L),
                            FieldSpec("ifamFlags", 4L, 4L),
                            FieldSpec("ifamIndex", 2L, 2L),
                            FieldSpec("ifamMetric", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfaMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifamMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifamVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifamType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifamAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifamFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifamIndex)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.ifamMetric)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfaMsghdr> = TYPE_LAYOUT
    }
}

public open class IfmaMsghdr(
    public var ifmamMsglen: CUshort,
    public var ifmamVersion: CUchar,
    public var ifmamType: CUchar,
    public var ifmamAddrs: CInt,
    public var ifmamFlags: CInt,
    public var ifmamIndex: CUshort,
) {
    public open fun clone(): IfmaMsghdr = IfmaMsghdr(ifmamMsglen, ifmamVersion, ifmamType, ifmamAddrs, ifmamFlags, ifmamIndex)

    override fun toString(): String = "ifma_msghdr { ifmam_msglen: $ifmamMsglen, ifmam_version: $ifmamVersion, ifmam_type: $ifmamType, ifmam_addrs: $ifmamAddrs, ifmam_flags: $ifmamFlags, ifmam_index: $ifmamIndex }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfmaMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfmaMsghdr",
                    fields =
                        listOf(
                            FieldSpec("ifmamMsglen", 2L, 2L),
                            FieldSpec("ifmamVersion", 1L, 1L),
                            FieldSpec("ifmamType", 1L, 1L),
                            FieldSpec("ifmamAddrs", 4L, 4L),
                            FieldSpec("ifmamFlags", 4L, 4L),
                            FieldSpec("ifmamIndex", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfmaMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmamMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmamVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmamType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifmamAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifmamFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifmamIndex)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfmaMsghdr> = TYPE_LAYOUT
    }
}

public open class IfmaMsghdr2(
    public var ifmamMsglen: CUshort,
    public var ifmamVersion: CUchar,
    public var ifmamType: CUchar,
    public var ifmamAddrs: CInt,
    public var ifmamFlags: CInt,
    public var ifmamIndex: CUshort,
    public var ifmamRefcount: Int,
) {
    public open fun clone(): IfmaMsghdr2 = IfmaMsghdr2(ifmamMsglen, ifmamVersion, ifmamType, ifmamAddrs, ifmamFlags, ifmamIndex, ifmamRefcount)

    override fun toString(): String = "ifma_msghdr2 { ifmam_msglen: $ifmamMsglen, ifmam_version: $ifmamVersion, ifmam_type: $ifmamType, ifmam_addrs: $ifmamAddrs, ifmam_flags: $ifmamFlags, ifmam_index: $ifmamIndex, ifmam_refcount: $ifmamRefcount }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfmaMsghdr2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfmaMsghdr2",
                    fields =
                        listOf(
                            FieldSpec("ifmamMsglen", 2L, 2L),
                            FieldSpec("ifmamVersion", 1L, 1L),
                            FieldSpec("ifmamType", 1L, 1L),
                            FieldSpec("ifmamAddrs", 4L, 4L),
                            FieldSpec("ifmamFlags", 4L, 4L),
                            FieldSpec("ifmamIndex", 2L, 2L),
                            FieldSpec("ifmamRefcount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfmaMsghdr2(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmamMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmamVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmamType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifmamAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifmamFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifmamIndex)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.ifmamRefcount)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfmaMsghdr2> = TYPE_LAYOUT
    }
}

public open class RtMetrics(
    public var rmxLocks: UInt,
    public var rmxMtu: UInt,
    public var rmxHopcount: UInt,
    public var rmxExpire: Int,
    public var rmxRecvpipe: UInt,
    public var rmxSendpipe: UInt,
    public var rmxSsthresh: UInt,
    public var rmxRtt: UInt,
    public var rmxRttvar: UInt,
    public var rmxPksent: UInt,
    /**
     * This field does not exist anymore, the u32 is now part of a resized
     * `rmxFiller` array.
     */
    public var rmxState: UInt,
    public var rmxFiller: UIntArray,
) {
    public open fun clone(): RtMetrics = RtMetrics(rmxLocks, rmxMtu, rmxHopcount, rmxExpire, rmxRecvpipe, rmxSendpipe, rmxSsthresh, rmxRtt, rmxRttvar, rmxPksent, rmxState, rmxFiller.copyOf())

    override fun toString(): String = "rt_metrics { rmx_locks: $rmxLocks, rmx_mtu: $rmxMtu, rmx_hopcount: $rmxHopcount, rmx_expire: $rmxExpire, rmx_recvpipe: $rmxRecvpipe, rmx_sendpipe: $rmxSendpipe, rmx_ssthresh: $rmxSsthresh, rmx_rtt: $rmxRtt, rmx_rttvar: $rmxRttvar, rmx_pksent: $rmxPksent, rmx_state: $rmxState, rmx_filler: ${rmxFiller.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RtMetrics> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RtMetrics",
                    fields =
                        listOf(
                            FieldSpec("rmxLocks", 4L, 4L),
                            FieldSpec("rmxMtu", 4L, 4L),
                            FieldSpec("rmxHopcount", 4L, 4L),
                            FieldSpec("rmxExpire", 4L, 4L),
                            FieldSpec("rmxRecvpipe", 4L, 4L),
                            FieldSpec("rmxSendpipe", 4L, 4L),
                            FieldSpec("rmxSsthresh", 4L, 4L),
                            FieldSpec("rmxRtt", 4L, 4L),
                            FieldSpec("rmxRttvar", 4L, 4L),
                            FieldSpec("rmxPksent", 4L, 4L),
                            FieldSpec("rmxState", 4L, 4L),
                            FieldSpec("rmxFiller", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RtMetrics(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.rmxLocks)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.rmxMtu)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.rmxHopcount)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.rmxExpire)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.rmxRecvpipe)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.rmxSendpipe)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.rmxSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.rmxRtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.rmxRttvar)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.rmxPksent)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.rmxState)
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr + 44L, value.rmxFiller)
                },
            )

        public fun typeLayout(): StructTypeLayout<RtMetrics> = TYPE_LAYOUT
    }
}

public open class RtMsghdr(
    public var rtmMsglen: CUshort,
    public var rtmVersion: CUchar,
    public var rtmType: CUchar,
    public var rtmIndex: CUshort,
    public var rtmFlags: CInt,
    public var rtmAddrs: CInt,
    public var rtmPid: PidT,
    public var rtmSeq: CInt,
    public var rtmErrno: CInt,
    public var rtmUse: CInt,
    public var rtmInits: UInt,
    public var rtmRmx: RtMetrics,
) {
    public open fun clone(): RtMsghdr = RtMsghdr(rtmMsglen, rtmVersion, rtmType, rtmIndex, rtmFlags, rtmAddrs, rtmPid, rtmSeq, rtmErrno, rtmUse, rtmInits, rtmRmx.clone())

    override fun toString(): String = "rt_msghdr { rtm_msglen: $rtmMsglen, rtm_version: $rtmVersion, rtm_type: $rtmType, rtm_index: $rtmIndex, rtm_flags: $rtmFlags, rtm_addrs: $rtmAddrs, rtm_pid: $rtmPid, rtm_seq: $rtmSeq, rtm_errno: $rtmErrno, rtm_use: $rtmUse, rtm_inits: $rtmInits, rtm_rmx: $rtmRmx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RtMsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RtMsghdr",
                    fields =
                        listOf(
                            FieldSpec("rtmMsglen", 2L, 2L),
                            FieldSpec("rtmVersion", 1L, 1L),
                            FieldSpec("rtmType", 1L, 1L),
                            FieldSpec("rtmIndex", 2L, 2L),
                            FieldSpec("rtmFlags", 4L, 4L),
                            FieldSpec("rtmAddrs", 4L, 4L),
                            FieldSpec("rtmPid", 4L, 4L),
                            FieldSpec("rtmSeq", 4L, 4L),
                            FieldSpec("rtmErrno", 4L, 4L),
                            FieldSpec("rtmUse", 4L, 4L),
                            FieldSpec("rtmInits", 4L, 4L),
                            FieldSpec("rtmRmx", 56L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RtMsghdr(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (RtMetrics.typeLayout()).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.rtmMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.rtmVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.rtmType)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.rtmIndex)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.rtmFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.rtmAddrs)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.rtmPid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.rtmSeq)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.rtmErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.rtmUse)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.rtmInits)
                    (RtMetrics.typeLayout()).writeNative(addr + 36L, value.rtmRmx)
                },
            )

        public fun typeLayout(): StructTypeLayout<RtMsghdr> = TYPE_LAYOUT
    }
}

public open class RtMsghdr2(
    public var rtmMsglen: CUshort,
    public var rtmVersion: CUchar,
    public var rtmType: CUchar,
    public var rtmIndex: CUshort,
    public var rtmFlags: CInt,
    public var rtmAddrs: CInt,
    public var rtmRefcnt: Int,
    public var rtmParentflags: CInt,
    public var rtmReserved: CInt,
    public var rtmUse: CInt,
    public var rtmInits: UInt,
    public var rtmRmx: RtMetrics,
) {
    public open fun clone(): RtMsghdr2 = RtMsghdr2(rtmMsglen, rtmVersion, rtmType, rtmIndex, rtmFlags, rtmAddrs, rtmRefcnt, rtmParentflags, rtmReserved, rtmUse, rtmInits, rtmRmx.clone())

    override fun toString(): String = "rt_msghdr2 { rtm_msglen: $rtmMsglen, rtm_version: $rtmVersion, rtm_type: $rtmType, rtm_index: $rtmIndex, rtm_flags: $rtmFlags, rtm_addrs: $rtmAddrs, rtm_refcnt: $rtmRefcnt, rtm_parentflags: $rtmParentflags, rtm_reserved: $rtmReserved, rtm_use: $rtmUse, rtm_inits: $rtmInits, rtm_rmx: $rtmRmx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RtMsghdr2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RtMsghdr2",
                    fields =
                        listOf(
                            FieldSpec("rtmMsglen", 2L, 2L),
                            FieldSpec("rtmVersion", 1L, 1L),
                            FieldSpec("rtmType", 1L, 1L),
                            FieldSpec("rtmIndex", 2L, 2L),
                            FieldSpec("rtmFlags", 4L, 4L),
                            FieldSpec("rtmAddrs", 4L, 4L),
                            FieldSpec("rtmRefcnt", 4L, 4L),
                            FieldSpec("rtmParentflags", 4L, 4L),
                            FieldSpec("rtmReserved", 4L, 4L),
                            FieldSpec("rtmUse", 4L, 4L),
                            FieldSpec("rtmInits", 4L, 4L),
                            FieldSpec("rtmRmx", 56L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RtMsghdr2(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (RtMetrics.typeLayout()).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.rtmMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.rtmVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.rtmType)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.rtmIndex)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.rtmFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.rtmAddrs)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.rtmRefcnt)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.rtmParentflags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.rtmReserved)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.rtmUse)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.rtmInits)
                    (RtMetrics.typeLayout()).writeNative(addr + 36L, value.rtmRmx)
                },
            )

        public fun typeLayout(): StructTypeLayout<RtMsghdr2> = TYPE_LAYOUT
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
                            FieldSpec("cIflag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("cOflag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("cCflag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("cLflag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                            FieldSpec("cIspeed", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("cOspeed", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIflag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOflag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cCflag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cLflag")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cCc")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIflag"), value.cIflag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOflag"), value.cOflag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cCflag"), value.cCflag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cLflag"), value.cLflag)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cCc"), value.cCc)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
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
) {
    public open fun clone(): Flock = Flock(lStart, lLen, lPid, lType, lWhence)

    override fun toString(): String = "flock { l_start: $lStart, l_len: $lLen, l_pid: $lPid, l_type: $lType, l_whence: $lWhence }"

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
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.lPid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 20L, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 22L, value.lWhence)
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

public open class ProcTaskinfo(
    public var ptiVirtualSize: ULong,
    public var ptiResidentSize: ULong,
    public var ptiTotalUser: ULong,
    public var ptiTotalSystem: ULong,
    public var ptiThreadsUser: ULong,
    public var ptiThreadsSystem: ULong,
    public var ptiPolicy: Int,
    public var ptiFaults: Int,
    public var ptiPageins: Int,
    public var ptiCowFaults: Int,
    public var ptiMessagesSent: Int,
    public var ptiMessagesReceived: Int,
    public var ptiSyscallsMach: Int,
    public var ptiSyscallsUnix: Int,
    public var ptiCsw: Int,
    public var ptiThreadnum: Int,
    public var ptiNumrunning: Int,
    public var ptiPriority: Int,
) {
    public open fun clone(): ProcTaskinfo = ProcTaskinfo(ptiVirtualSize, ptiResidentSize, ptiTotalUser, ptiTotalSystem, ptiThreadsUser, ptiThreadsSystem, ptiPolicy, ptiFaults, ptiPageins, ptiCowFaults, ptiMessagesSent, ptiMessagesReceived, ptiSyscallsMach, ptiSyscallsUnix, ptiCsw, ptiThreadnum, ptiNumrunning, ptiPriority)

    override fun toString(): String = "proc_taskinfo { pti_virtual_size: $ptiVirtualSize, pti_resident_size: $ptiResidentSize, pti_total_user: $ptiTotalUser, pti_total_system: $ptiTotalSystem, pti_threads_user: $ptiThreadsUser, pti_threads_system: $ptiThreadsSystem, pti_policy: $ptiPolicy, pti_faults: $ptiFaults, pti_pageins: $ptiPageins, pti_cow_faults: $ptiCowFaults, pti_messages_sent: $ptiMessagesSent, pti_messages_received: $ptiMessagesReceived, pti_syscalls_mach: $ptiSyscallsMach, pti_syscalls_unix: $ptiSyscallsUnix, pti_csw: $ptiCsw, pti_threadnum: $ptiThreadnum, pti_numrunning: $ptiNumrunning, pti_priority: $ptiPriority }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcTaskinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcTaskinfo",
                    fields =
                        listOf(
                            FieldSpec("ptiVirtualSize", 8L, 8L),
                            FieldSpec("ptiResidentSize", 8L, 8L),
                            FieldSpec("ptiTotalUser", 8L, 8L),
                            FieldSpec("ptiTotalSystem", 8L, 8L),
                            FieldSpec("ptiThreadsUser", 8L, 8L),
                            FieldSpec("ptiThreadsSystem", 8L, 8L),
                            FieldSpec("ptiPolicy", 4L, 4L),
                            FieldSpec("ptiFaults", 4L, 4L),
                            FieldSpec("ptiPageins", 4L, 4L),
                            FieldSpec("ptiCowFaults", 4L, 4L),
                            FieldSpec("ptiMessagesSent", 4L, 4L),
                            FieldSpec("ptiMessagesReceived", 4L, 4L),
                            FieldSpec("ptiSyscallsMach", 4L, 4L),
                            FieldSpec("ptiSyscallsUnix", 4L, 4L),
                            FieldSpec("ptiCsw", 4L, 4L),
                            FieldSpec("ptiThreadnum", 4L, 4L),
                            FieldSpec("ptiNumrunning", 4L, 4L),
                            FieldSpec("ptiPriority", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcTaskinfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 52L),
                        (PrimitiveLayouts.I32).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + 60L),
                        (PrimitiveLayouts.I32).readNative(addr + 64L),
                        (PrimitiveLayouts.I32).readNative(addr + 68L),
                        (PrimitiveLayouts.I32).readNative(addr + 72L),
                        (PrimitiveLayouts.I32).readNative(addr + 76L),
                        (PrimitiveLayouts.I32).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 84L),
                        (PrimitiveLayouts.I32).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 92L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ptiVirtualSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ptiResidentSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ptiTotalUser)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ptiTotalSystem)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ptiThreadsUser)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ptiThreadsSystem)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.ptiPolicy)
                    (PrimitiveLayouts.I32).writeNative(addr + 52L, value.ptiFaults)
                    (PrimitiveLayouts.I32).writeNative(addr + 56L, value.ptiPageins)
                    (PrimitiveLayouts.I32).writeNative(addr + 60L, value.ptiCowFaults)
                    (PrimitiveLayouts.I32).writeNative(addr + 64L, value.ptiMessagesSent)
                    (PrimitiveLayouts.I32).writeNative(addr + 68L, value.ptiMessagesReceived)
                    (PrimitiveLayouts.I32).writeNative(addr + 72L, value.ptiSyscallsMach)
                    (PrimitiveLayouts.I32).writeNative(addr + 76L, value.ptiSyscallsUnix)
                    (PrimitiveLayouts.I32).writeNative(addr + 80L, value.ptiCsw)
                    (PrimitiveLayouts.I32).writeNative(addr + 84L, value.ptiThreadnum)
                    (PrimitiveLayouts.I32).writeNative(addr + 88L, value.ptiNumrunning)
                    (PrimitiveLayouts.I32).writeNative(addr + 92L, value.ptiPriority)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcTaskinfo> = TYPE_LAYOUT
    }
}

public open class ProcBsdinfo(
    public var pbiFlags: UInt,
    public var pbiStatus: UInt,
    public var pbiXstatus: UInt,
    public var pbiPid: UInt,
    public var pbiPpid: UInt,
    public var pbiUid: UidT,
    public var pbiGid: GidT,
    public var pbiRuid: UidT,
    public var pbiRgid: GidT,
    public var pbiSvuid: UidT,
    public var pbiSvgid: GidT,
    public var rfu1: UInt,
    public var pbiComm: MutableList<CChar>,
    public var pbiName: MutableList<CChar>,
    // MAXCOMLEN * 2, but macro isn't happy...
    public var pbiNfiles: UInt,
    public var pbiPgid: UInt,
    public var pbiPjobc: UInt,
    public var eTdev: UInt,
    public var eTpgid: UInt,
    public var pbiNice: Int,
    public var pbiStartTvsec: ULong,
    public var pbiStartTvusec: ULong,
) {
    public open fun clone(): ProcBsdinfo = ProcBsdinfo(pbiFlags, pbiStatus, pbiXstatus, pbiPid, pbiPpid, pbiUid, pbiGid, pbiRuid, pbiRgid, pbiSvuid, pbiSvgid, rfu1, pbiComm.toMutableList(), pbiName.toMutableList(), pbiNfiles, pbiPgid, pbiPjobc, eTdev, eTpgid, pbiNice, pbiStartTvsec, pbiStartTvusec)

    override fun toString(): String = "proc_bsdinfo { pbi_flags: $pbiFlags, pbi_status: $pbiStatus, pbi_xstatus: $pbiXstatus, pbi_pid: $pbiPid, pbi_ppid: $pbiPpid, pbi_uid: $pbiUid, pbi_gid: $pbiGid, pbi_ruid: $pbiRuid, pbi_rgid: $pbiRgid, pbi_svuid: $pbiSvuid, pbi_svgid: $pbiSvgid, rfu_1: $rfu1, pbi_comm: $pbiComm, pbi_name: $pbiName, pbi_nfiles: $pbiNfiles, pbi_pgid: $pbiPgid, pbi_pjobc: $pbiPjobc, e_tdev: $eTdev, e_tpgid: $eTpgid, pbi_nice: $pbiNice, pbi_start_tvsec: $pbiStartTvsec, pbi_start_tvusec: $pbiStartTvusec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcBsdinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcBsdinfo",
                    fields =
                        listOf(
                            FieldSpec("pbiFlags", 4L, 4L),
                            FieldSpec("pbiStatus", 4L, 4L),
                            FieldSpec("pbiXstatus", 4L, 4L),
                            FieldSpec("pbiPid", 4L, 4L),
                            FieldSpec("pbiPpid", 4L, 4L),
                            FieldSpec("pbiUid", 4L, 4L),
                            FieldSpec("pbiGid", 4L, 4L),
                            FieldSpec("pbiRuid", 4L, 4L),
                            FieldSpec("pbiRgid", 4L, 4L),
                            FieldSpec("pbiSvuid", 4L, 4L),
                            FieldSpec("pbiSvgid", 4L, 4L),
                            FieldSpec("rfu1", 4L, 4L),
                            FieldSpec("pbiComm", ((MAXCOMLEN).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("pbiName", 32L, 1L),
                            FieldSpec("pbiNfiles", 4L, 4L),
                            FieldSpec("pbiPgid", 4L, 4L),
                            FieldSpec("pbiPjobc", 4L, 4L),
                            FieldSpec("eTdev", 4L, 4L),
                            FieldSpec("eTpgid", 4L, 4L),
                            FieldSpec("pbiNice", 4L, 4L),
                            FieldSpec("pbiStartTvsec", 8L, 8L),
                            FieldSpec("pbiStartTvusec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcBsdinfo(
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
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAXCOMLEN.toIndex())).readNative(addr + 48L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiName")).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiNfiles")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiPgid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiPjobc")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eTdev")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eTpgid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiNice")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiStartTvsec")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiStartTvusec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pbiFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pbiStatus)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pbiXstatus)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.pbiPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pbiPpid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pbiUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.pbiGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.pbiRuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.pbiRgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.pbiSvuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.pbiSvgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.rfu1)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAXCOMLEN.toIndex())).writeNative(addr + 48L, value.pbiComm)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiName"), value.pbiName)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiNfiles"), value.pbiNfiles)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiPgid"), value.pbiPgid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiPjobc"), value.pbiPjobc)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eTdev"), value.eTdev)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eTpgid"), value.eTpgid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiNice"), value.pbiNice)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiStartTvsec"), value.pbiStartTvsec)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pbiStartTvusec"), value.pbiStartTvusec)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcBsdinfo> = TYPE_LAYOUT
    }
}

public open class ProcTaskallinfo(
    public var pbsd: ProcBsdinfo,
    public var ptinfo: ProcTaskinfo,
) {
    public open fun clone(): ProcTaskallinfo = ProcTaskallinfo(pbsd.clone(), ptinfo.clone())

    override fun toString(): String = "proc_taskallinfo { pbsd: $pbsd, ptinfo: $ptinfo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcTaskallinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcTaskallinfo",
                    fields =
                        listOf(
                            FieldSpec("pbsd", ProcBsdinfo.typeLayout().sizeBytes, 8L),
                            FieldSpec("ptinfo", 96L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcTaskallinfo(
                        (ProcBsdinfo.typeLayout()).readNative(addr),
                        (ProcTaskinfo.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ptinfo")),
                    )
                },
                { addr, value ->
                    (ProcBsdinfo.typeLayout()).writeNative(addr, value.pbsd)
                    (ProcTaskinfo.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ptinfo"), value.ptinfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcTaskallinfo> = TYPE_LAYOUT
    }
}

public open class XswUsage(
    public var xsuTotal: ULong,
    public var xsuAvail: ULong,
    public var xsuUsed: ULong,
    public var xsuPagesize: UInt,
    public var xsuEncrypted: BooleanT,
) {
    public open fun clone(): XswUsage = XswUsage(xsuTotal, xsuAvail, xsuUsed, xsuPagesize, xsuEncrypted)

    override fun toString(): String = "xsw_usage { xsu_total: $xsuTotal, xsu_avail: $xsuAvail, xsu_used: $xsuUsed, xsu_pagesize: $xsuPagesize, xsu_encrypted: $xsuEncrypted }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XswUsage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XswUsage",
                    fields =
                        listOf(
                            FieldSpec("xsuTotal", 8L, 8L),
                            FieldSpec("xsuAvail", 8L, 8L),
                            FieldSpec("xsuUsed", 8L, 8L),
                            FieldSpec("xsuPagesize", 4L, 4L),
                            FieldSpec("xsuEncrypted", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XswUsage(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.xsuTotal)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.xsuAvail)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.xsuUsed)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.xsuPagesize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.xsuEncrypted)
                },
            )

        public fun typeLayout(): StructTypeLayout<XswUsage> = TYPE_LAYOUT
    }
}

public open class Xucred(
    public var crVersion: CUint,
    public var crUid: UidT,
    public var crNgroups: CShort,
    public var crGroups: UIntArray,
) {
    public open fun clone(): Xucred = Xucred(crVersion, crUid, crNgroups, crGroups.copyOf())

    override fun toString(): String = "xucred { cr_version: $crVersion, cr_uid: $crUid, cr_ngroups: $crNgroups, cr_groups: ${crGroups.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Xucred> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Xucred",
                    fields =
                        listOf(
                            FieldSpec("crVersion", 4L, 4L),
                            FieldSpec("crUid", 4L, 4L),
                            FieldSpec("crNgroups", 2L, 2L),
                            FieldSpec("crGroups", 64L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Xucred(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uIntArray(16)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.crVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.crUid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 8L, value.crNgroups)
                    (PrimitiveArrayLayouts.uIntArray(16)).writeNative(addr + 12L, value.crGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<Xucred> = TYPE_LAYOUT
    }
}

public open class MachHeader(
    public var magic: UInt,
    public var cputype: CpuTypeT,
    public var cpusubtype: CpuSubtypeT,
    public var filetype: UInt,
    public var ncmds: UInt,
    public var sizeofcmds: UInt,
    public var flags: UInt,
) {
    public open fun clone(): MachHeader = MachHeader(magic, cputype, cpusubtype, filetype, ncmds, sizeofcmds, flags)

    override fun toString(): String = "mach_header { magic: $magic, cputype: $cputype, cpusubtype: $cpusubtype, filetype: $filetype, ncmds: $ncmds, sizeofcmds: $sizeofcmds, flags: $flags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MachHeader> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MachHeader",
                    fields =
                        listOf(
                            FieldSpec("magic", 4L, 4L),
                            FieldSpec("cputype", 4L, 4L),
                            FieldSpec("cpusubtype", 4L, 4L),
                            FieldSpec("filetype", 4L, 4L),
                            FieldSpec("ncmds", 4L, 4L),
                            FieldSpec("sizeofcmds", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MachHeader(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.magic)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.cputype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.cpusubtype)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.filetype)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ncmds)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.sizeofcmds)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<MachHeader> = TYPE_LAYOUT
    }
}

public open class MachHeader64(
    public var magic: UInt,
    public var cputype: CpuTypeT,
    public var cpusubtype: CpuSubtypeT,
    public var filetype: UInt,
    public var ncmds: UInt,
    public var sizeofcmds: UInt,
    public var flags: UInt,
    public var reserved: UInt,
) {
    public open fun clone(): MachHeader64 = MachHeader64(magic, cputype, cpusubtype, filetype, ncmds, sizeofcmds, flags, reserved)

    override fun toString(): String = "mach_header_64 { magic: $magic, cputype: $cputype, cpusubtype: $cpusubtype, filetype: $filetype, ncmds: $ncmds, sizeofcmds: $sizeofcmds, flags: $flags, reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MachHeader64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MachHeader64",
                    fields =
                        listOf(
                            FieldSpec("magic", 4L, 4L),
                            FieldSpec("cputype", 4L, 4L),
                            FieldSpec("cpusubtype", 4L, 4L),
                            FieldSpec("filetype", 4L, 4L),
                            FieldSpec("ncmds", 4L, 4L),
                            FieldSpec("sizeofcmds", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("reserved", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MachHeader64(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.magic)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.cputype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.cpusubtype)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.filetype)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ncmds)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.sizeofcmds)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<MachHeader64> = TYPE_LAYOUT
    }
}

public open class SegmentCommand(
    public var cmd: UInt,
    public var cmdsize: UInt,
    public var segname: MutableList<CChar>,
    public var vmaddr: UInt,
    public var vmsize: UInt,
    public var fileoff: UInt,
    public var filesize: UInt,
    public var maxprot: VmProtT,
    public var initprot: VmProtT,
    public var nsects: UInt,
    public var flags: UInt,
) {
    public open fun clone(): SegmentCommand = SegmentCommand(cmd, cmdsize, segname.toMutableList(), vmaddr, vmsize, fileoff, filesize, maxprot, initprot, nsects, flags)

    override fun toString(): String = "segment_command { cmd: $cmd, cmdsize: $cmdsize, segname: $segname, vmaddr: $vmaddr, vmsize: $vmsize, fileoff: $fileoff, filesize: $filesize, maxprot: $maxprot, initprot: $initprot, nsects: $nsects, flags: $flags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SegmentCommand> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SegmentCommand",
                    fields =
                        listOf(
                            FieldSpec("cmd", 4L, 4L),
                            FieldSpec("cmdsize", 4L, 4L),
                            FieldSpec("segname", 16L, 1L),
                            FieldSpec("vmaddr", 4L, 4L),
                            FieldSpec("vmsize", 4L, 4L),
                            FieldSpec("fileoff", 4L, 4L),
                            FieldSpec("filesize", 4L, 4L),
                            FieldSpec("maxprot", 4L, 4L),
                            FieldSpec("initprot", 4L, 4L),
                            FieldSpec("nsects", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SegmentCommand(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cmdsize)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + 8L, value.segname)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.vmaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.vmsize)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.fileoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.filesize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 40L, value.maxprot)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.initprot)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.nsects)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<SegmentCommand> = TYPE_LAYOUT
    }
}

public open class SegmentCommand64(
    public var cmd: UInt,
    public var cmdsize: UInt,
    public var segname: MutableList<CChar>,
    public var vmaddr: ULong,
    public var vmsize: ULong,
    public var fileoff: ULong,
    public var filesize: ULong,
    public var maxprot: VmProtT,
    public var initprot: VmProtT,
    public var nsects: UInt,
    public var flags: UInt,
) {
    public open fun clone(): SegmentCommand64 = SegmentCommand64(cmd, cmdsize, segname.toMutableList(), vmaddr, vmsize, fileoff, filesize, maxprot, initprot, nsects, flags)

    override fun toString(): String = "segment_command_64 { cmd: $cmd, cmdsize: $cmdsize, segname: $segname, vmaddr: $vmaddr, vmsize: $vmsize, fileoff: $fileoff, filesize: $filesize, maxprot: $maxprot, initprot: $initprot, nsects: $nsects, flags: $flags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SegmentCommand64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SegmentCommand64",
                    fields =
                        listOf(
                            FieldSpec("cmd", 4L, 4L),
                            FieldSpec("cmdsize", 4L, 4L),
                            FieldSpec("segname", 16L, 1L),
                            FieldSpec("vmaddr", 8L, 8L),
                            FieldSpec("vmsize", 8L, 8L),
                            FieldSpec("fileoff", 8L, 8L),
                            FieldSpec("filesize", 8L, 8L),
                            FieldSpec("maxprot", 4L, 4L),
                            FieldSpec("initprot", 4L, 4L),
                            FieldSpec("nsects", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SegmentCommand64(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 56L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cmdsize)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + 8L, value.segname)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.vmaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.vmsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fileoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.filesize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 56L, value.maxprot)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 60L, value.initprot)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.nsects)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<SegmentCommand64> = TYPE_LAYOUT
    }
}

public open class LoadCommand(
    public var cmd: UInt,
    public var cmdsize: UInt,
) {
    public open fun clone(): LoadCommand = LoadCommand(cmd, cmdsize)

    override fun toString(): String = "load_command { cmd: $cmd, cmdsize: $cmdsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LoadCommand> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LoadCommand",
                    fields =
                        listOf(
                            FieldSpec("cmd", 4L, 4L),
                            FieldSpec("cmdsize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LoadCommand(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cmdsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<LoadCommand> = TYPE_LAYOUT
    }
}

public open class SockaddrDl(
    public var sdlLen: CUchar,
    public var sdlFamily: CUchar,
    public var sdlIndex: CUshort,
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
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 6L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 7L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.sdlLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.sdlFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.sdlIndex)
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

public open class SockaddrInarp(
    public var sinLen: CUchar,
    public var sinFamily: CUchar,
    public var sinPort: CUshort,
    public var sinAddr: InAddr,
    public var sinSrcaddr: InAddr,
    public var sinTos: CUshort,
    public var sinOther: CUshort,
) {
    public open fun clone(): SockaddrInarp = SockaddrInarp(sinLen, sinFamily, sinPort, sinAddr.clone(), sinSrcaddr.clone(), sinTos, sinOther)

    override fun toString(): String = "sockaddr_inarp { sin_len: $sinLen, sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_srcaddr: $sinSrcaddr, sin_tos: $sinTos, sin_other: $sinOther }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrInarp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrInarp",
                    fields =
                        listOf(
                            FieldSpec("sinLen", 1L, 1L),
                            FieldSpec("sinFamily", 1L, 1L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinSrcaddr", 4L, 4L),
                            FieldSpec("sinTos", 2L, 2L),
                            FieldSpec("sinOther", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrInarp(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (InAddr.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 14L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (InAddr.typeLayout()).writeNative(addr + 8L, value.sinSrcaddr)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.sinTos)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 14L, value.sinOther)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrInarp> = TYPE_LAYOUT
    }
}

public open class SockaddrCtl(
    public var scLen: CUchar,
    public var scFamily: CUchar,
    public var ssSysaddr: UShort,
    public var scId: UInt,
    public var scUnit: UInt,
    public var scReserved: UIntArray,
) {
    public open fun clone(): SockaddrCtl = SockaddrCtl(scLen, scFamily, ssSysaddr, scId, scUnit, scReserved.copyOf())

    override fun toString(): String = "sockaddr_ctl { sc_len: $scLen, sc_family: $scFamily, ss_sysaddr: $ssSysaddr, sc_id: $scId, sc_unit: $scUnit, sc_reserved: ${scReserved.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrCtl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrCtl",
                    fields =
                        listOf(
                            FieldSpec("scLen", 1L, 1L),
                            FieldSpec("scFamily", 1L, 1L),
                            FieldSpec("ssSysaddr", 2L, 2L),
                            FieldSpec("scId", 4L, 4L),
                            FieldSpec("scUnit", 4L, 4L),
                            FieldSpec("scReserved", 20L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrCtl(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uIntArray(5)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.scLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.scFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.ssSysaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.scId)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.scUnit)
                    (PrimitiveArrayLayouts.uIntArray(5)).writeNative(addr + 12L, value.scReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrCtl> = TYPE_LAYOUT
    }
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

// sys/ipc.h:
public open class IpcPerm(
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var seq: CUshort,
    public var key: KeyT,
) {
    public open fun clone(): IpcPerm = IpcPerm(uid, gid, cuid, cgid, mode, seq, key)

    override fun toString(): String = "ipc_perm { uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, _seq: $seq, _key: $key }"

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
                            FieldSpec("mode", 2L, 2L),
                            FieldSpec("seq", 2L, 2L),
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
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 18L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cgid)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.mode)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 18L, value.seq)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.key)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

// sys/sem.h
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

// sys/shm.h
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

// net/ndrv.h
public open class SockaddrNdrv(
    public var sndLen: CUchar,
    public var sndFamily: CUchar,
    public var sndName: MutableList<CUchar>,
) {
    public open fun clone(): SockaddrNdrv = SockaddrNdrv(sndLen, sndFamily, sndName.toMutableList())

    override fun toString(): String = "sockaddr_ndrv { snd_len: $sndLen, snd_family: $sndFamily, snd_name: $sndName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrNdrv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrNdrv",
                    fields =
                        listOf(
                            FieldSpec("sndLen", 1L, 1L),
                            FieldSpec("sndFamily", 1L, 1L),
                            FieldSpec("sndName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrNdrv(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, IFNAMSIZ.toIndex())).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.sndLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.sndFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, IFNAMSIZ.toIndex())).writeNative(addr + 2L, value.sndName)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrNdrv> = TYPE_LAYOUT
    }
}

// sys/socket.h
public open class SaEndpointsT internal constructor(
    public var saeSrcif: CUint,
    saeSrcaddrCtorArg: ConstPtr,
    // optional source address
    public var saeSrcaddrlen: SocklenT,
    saeDstaddrCtorArg: ConstPtr,
    // destination address
    public var saeDstaddrlen: SocklenT,
) {
    // optional source interface
    public var saeSrcaddr: ConstPtr = saeSrcaddrCtorArg
        internal set

    // size of source address
    public var saeDstaddr: ConstPtr = saeDstaddrCtorArg
        internal set

    public open fun clone(): SaEndpointsT = SaEndpointsT(saeSrcif, saeSrcaddr, saeSrcaddrlen, saeDstaddr, saeDstaddrlen)

    override fun toString(): String = "sa_endpoints_t { sae_srcif: $saeSrcif, sae_srcaddr: $saeSrcaddr, sae_srcaddrlen: $saeSrcaddrlen, sae_dstaddr: $saeDstaddr, sae_dstaddrlen: $saeDstaddrlen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SaEndpointsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SaEndpointsT",
                    fields =
                        listOf(
                            FieldSpec("saeSrcif", 4L, 4L),
                            FieldSpec("saeSrcaddr", 8L, 8L),
                            FieldSpec("saeSrcaddrlen", 4L, 4L),
                            FieldSpec("saeDstaddr", 8L, 8L),
                            FieldSpec("saeDstaddrlen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SaEndpointsT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.saeSrcif)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.saeSrcaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.saeSrcaddrlen)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 24L, value.saeDstaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.saeDstaddrlen)
                },
            )

        public fun typeLayout(): StructTypeLayout<SaEndpointsT> = TYPE_LAYOUT

        public operator fun invoke(
            saeSrcif: CUint,
            saeSrcaddr: ConstPtr,
            saeSrcaddrlen: SocklenT,
            saeDstaddr: ConstPtr,
            saeDstaddrlen: SocklenT,
        ): SaEndpointsT =
            SaEndpointsT(
                saeSrcif = saeSrcif,
                saeSrcaddrCtorArg = saeSrcaddr,
                saeSrcaddrlen = saeSrcaddrlen,
                saeDstaddrCtorArg = saeDstaddr,
                saeDstaddrlen = saeDstaddrlen,
            )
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

public open class ThreadStandardPolicy(
    public var noData: NaturalT,
) {
    public open fun clone(): ThreadStandardPolicy = ThreadStandardPolicy(noData)

    override fun toString(): String = "thread_standard_policy { no_data: $noData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadStandardPolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadStandardPolicy",
                    fields =
                        listOf(
                            FieldSpec("noData", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadStandardPolicy(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.noData)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadStandardPolicy> = TYPE_LAYOUT
    }
}

public open class ThreadExtendedPolicy(
    public var timeshare: BooleanT,
) {
    public open fun clone(): ThreadExtendedPolicy = ThreadExtendedPolicy(timeshare)

    override fun toString(): String = "thread_extended_policy { timeshare: $timeshare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadExtendedPolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadExtendedPolicy",
                    fields =
                        listOf(
                            FieldSpec("timeshare", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadExtendedPolicy(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.timeshare)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadExtendedPolicy> = TYPE_LAYOUT
    }
}

public open class ThreadTimeConstraintPolicy(
    public var period: UInt,
    public var computation: UInt,
    public var constraint: UInt,
    public var preemptible: BooleanT,
) {
    public open fun clone(): ThreadTimeConstraintPolicy = ThreadTimeConstraintPolicy(period, computation, constraint, preemptible)

    override fun toString(): String = "thread_time_constraint_policy { period: $period, computation: $computation, constraint: $constraint, preemptible: $preemptible }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadTimeConstraintPolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadTimeConstraintPolicy",
                    fields =
                        listOf(
                            FieldSpec("period", 4L, 4L),
                            FieldSpec("computation", 4L, 4L),
                            FieldSpec("constraint", 4L, 4L),
                            FieldSpec("preemptible", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadTimeConstraintPolicy(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.period)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.computation)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.constraint)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.preemptible)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadTimeConstraintPolicy> = TYPE_LAYOUT
    }
}

public open class ThreadPrecedencePolicy(
    public var importance: IntegerT,
) {
    public open fun clone(): ThreadPrecedencePolicy = ThreadPrecedencePolicy(importance)

    override fun toString(): String = "thread_precedence_policy { importance: $importance }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadPrecedencePolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadPrecedencePolicy",
                    fields =
                        listOf(
                            FieldSpec("importance", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadPrecedencePolicy(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.importance)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadPrecedencePolicy> = TYPE_LAYOUT
    }
}

public open class ThreadAffinityPolicy(
    public var affinityTag: IntegerT,
) {
    public open fun clone(): ThreadAffinityPolicy = ThreadAffinityPolicy(affinityTag)

    override fun toString(): String = "thread_affinity_policy { affinity_tag: $affinityTag }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadAffinityPolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadAffinityPolicy",
                    fields =
                        listOf(
                            FieldSpec("affinityTag", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadAffinityPolicy(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.affinityTag)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadAffinityPolicy> = TYPE_LAYOUT
    }
}

public open class ThreadBackgroundPolicy(
    public var priority: IntegerT,
) {
    public open fun clone(): ThreadBackgroundPolicy = ThreadBackgroundPolicy(priority)

    override fun toString(): String = "thread_background_policy { priority: $priority }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadBackgroundPolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadBackgroundPolicy",
                    fields =
                        listOf(
                            FieldSpec("priority", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadBackgroundPolicy(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.priority)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadBackgroundPolicy> = TYPE_LAYOUT
    }
}

public open class ThreadLatencyQosPolicy(
    public var threadLatencyQosTier: ThreadLatencyQosT,
) {
    public open fun clone(): ThreadLatencyQosPolicy = ThreadLatencyQosPolicy(threadLatencyQosTier)

    override fun toString(): String = "thread_latency_qos_policy { thread_latency_qos_tier: $threadLatencyQosTier }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadLatencyQosPolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadLatencyQosPolicy",
                    fields =
                        listOf(
                            FieldSpec("threadLatencyQosTier", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadLatencyQosPolicy(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.threadLatencyQosTier)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadLatencyQosPolicy> = TYPE_LAYOUT
    }
}

public open class ThreadThroughputQosPolicy(
    public var threadThroughputQosTier: ThreadThroughputQosT,
) {
    public open fun clone(): ThreadThroughputQosPolicy = ThreadThroughputQosPolicy(threadThroughputQosTier)

    override fun toString(): String = "thread_throughput_qos_policy { thread_throughput_qos_tier: $threadThroughputQosTier }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadThroughputQosPolicy> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadThroughputQosPolicy",
                    fields =
                        listOf(
                            FieldSpec("threadThroughputQosTier", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadThroughputQosPolicy(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.threadThroughputQosTier)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadThroughputQosPolicy> = TYPE_LAYOUT
    }
}

// malloc/malloc.h
public open class MallocStatisticsT(
    public var blocksInUse: CUint,
    public var sizeInUse: SizeT,
    public var maxSizeInUse: SizeT,
    public var sizeAllocated: SizeT,
) {
    public open fun clone(): MallocStatisticsT = MallocStatisticsT(blocksInUse, sizeInUse, maxSizeInUse, sizeAllocated)

    override fun toString(): String = "malloc_statistics_t { blocks_in_use: $blocksInUse, size_in_use: $sizeInUse, max_size_in_use: $maxSizeInUse, size_allocated: $sizeAllocated }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MallocStatisticsT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MallocStatisticsT",
                    fields =
                        listOf(
                            FieldSpec("blocksInUse", 4L, 4L),
                            FieldSpec("sizeInUse", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("maxSizeInUse", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("sizeAllocated", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MallocStatisticsT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sizeInUse")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxSizeInUse")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sizeAllocated")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.blocksInUse)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sizeInUse"), value.sizeInUse)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxSizeInUse"), value.maxSizeInUse)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sizeAllocated"), value.sizeAllocated)
                },
            )

        public fun typeLayout(): StructTypeLayout<MallocStatisticsT> = TYPE_LAYOUT
    }
}

public open class Mstats(
    public var bytesTotal: SizeT,
    public var chunksUsed: SizeT,
    public var bytesUsed: SizeT,
    public var chunksFree: SizeT,
    public var bytesFree: SizeT,
) {
    public open fun clone(): Mstats = Mstats(bytesTotal, chunksUsed, bytesUsed, chunksFree, bytesFree)

    override fun toString(): String = "mstats { bytes_total: $bytesTotal, chunks_used: $chunksUsed, bytes_used: $bytesUsed, chunks_free: $chunksFree, bytes_free: $bytesFree }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mstats> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mstats",
                    fields =
                        listOf(
                            FieldSpec("bytesTotal", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("chunksUsed", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("bytesUsed", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("chunksFree", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("bytesFree", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mstats(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytesTotal")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("chunksUsed")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytesUsed")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("chunksFree")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytesFree")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytesTotal"), value.bytesTotal)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("chunksUsed"), value.chunksUsed)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytesUsed"), value.bytesUsed)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("chunksFree"), value.chunksFree)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bytesFree"), value.bytesFree)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mstats> = TYPE_LAYOUT
    }
}

public open class VmRangeT(
    public var address: VmAddressT,
    public var size: VmSizeT,
) {
    public open fun clone(): VmRangeT = VmRangeT(address, size)

    override fun toString(): String = "vm_range_t { address: $address, size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VmRangeT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VmRangeT",
                    fields =
                        listOf(
                            FieldSpec("address", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VmRangeT(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("address")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("address"), value.address)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmRangeT> = TYPE_LAYOUT
    }
}

public open class VinfoStat(
    public var vstDev: UInt,
    public var vstMode: UShort,
    public var vstNlink: UShort,
    public var vstIno: ULong,
    public var vstUid: UidT,
    public var vstGid: GidT,
    public var vstAtime: Long,
    public var vstAtimensec: Long,
    public var vstMtime: Long,
    public var vstMtimensec: Long,
    public var vstCtime: Long,
    public var vstCtimensec: Long,
    public var vstBirthtime: Long,
    public var vstBirthtimensec: Long,
    public var vstSize: OffT,
    public var vstBlocks: Long,
    public var vstBlksize: Int,
    public var vstFlags: UInt,
    public var vstGen: UInt,
    public var vstRdev: UInt,
    public var vstQspare: LongArray,
) {
    public open fun clone(): VinfoStat = VinfoStat(vstDev, vstMode, vstNlink, vstIno, vstUid, vstGid, vstAtime, vstAtimensec, vstMtime, vstMtimensec, vstCtime, vstCtimensec, vstBirthtime, vstBirthtimensec, vstSize, vstBlocks, vstBlksize, vstFlags, vstGen, vstRdev, vstQspare.copyOf())

    override fun toString(): String = "vinfo_stat { vst_dev: $vstDev, vst_mode: $vstMode, vst_nlink: $vstNlink, vst_ino: $vstIno, vst_uid: $vstUid, vst_gid: $vstGid, vst_atime: $vstAtime, vst_atimensec: $vstAtimensec, vst_mtime: $vstMtime, vst_mtimensec: $vstMtimensec, vst_ctime: $vstCtime, vst_ctimensec: $vstCtimensec, vst_birthtime: $vstBirthtime, vst_birthtimensec: $vstBirthtimensec, vst_size: $vstSize, vst_blocks: $vstBlocks, vst_blksize: $vstBlksize, vst_flags: $vstFlags, vst_gen: $vstGen, vst_rdev: $vstRdev, vst_qspare: ${vstQspare.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VinfoStat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VinfoStat",
                    fields =
                        listOf(
                            FieldSpec("vstDev", 4L, 4L),
                            FieldSpec("vstMode", 2L, 2L),
                            FieldSpec("vstNlink", 2L, 2L),
                            FieldSpec("vstIno", 8L, 8L),
                            FieldSpec("vstUid", 4L, 4L),
                            FieldSpec("vstGid", 4L, 4L),
                            FieldSpec("vstAtime", 8L, 8L),
                            FieldSpec("vstAtimensec", 8L, 8L),
                            FieldSpec("vstMtime", 8L, 8L),
                            FieldSpec("vstMtimensec", 8L, 8L),
                            FieldSpec("vstCtime", 8L, 8L),
                            FieldSpec("vstCtimensec", 8L, 8L),
                            FieldSpec("vstBirthtime", 8L, 8L),
                            FieldSpec("vstBirthtimensec", 8L, 8L),
                            FieldSpec("vstSize", 8L, 8L),
                            FieldSpec("vstBlocks", 8L, 8L),
                            FieldSpec("vstBlksize", 4L, 4L),
                            FieldSpec("vstFlags", 4L, 4L),
                            FieldSpec("vstGen", 4L, 4L),
                            FieldSpec("vstRdev", 4L, 4L),
                            FieldSpec("vstQspare", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VinfoStat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 104L),
                        (PrimitiveLayouts.U32).readNative(addr + 108L),
                        (PrimitiveLayouts.U32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.vstDev)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.vstMode)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.vstNlink)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.vstIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.vstUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.vstGid)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.vstAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.vstAtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.vstMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.vstMtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.vstCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.vstCtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.vstBirthtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.vstBirthtimensec)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.vstSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.vstBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + 104L, value.vstBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + 108L, value.vstFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 112L, value.vstGen)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.vstRdev)
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr + 120L, value.vstQspare)
                },
            )

        public fun typeLayout(): StructTypeLayout<VinfoStat> = TYPE_LAYOUT
    }
}

public open class VnodeInfo(
    public var viStat: VinfoStat,
    public var viType: CInt,
    public var viPad: CInt,
    public var viFsid: FsidT,
) {
    public open fun clone(): VnodeInfo = VnodeInfo(viStat.clone(), viType, viPad, viFsid.clone())

    override fun toString(): String = "vnode_info { vi_stat: $viStat, vi_type: $viType, vi_pad: $viPad, vi_fsid: $viFsid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VnodeInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VnodeInfo",
                    fields =
                        listOf(
                            FieldSpec("viStat", 136L, 8L),
                            FieldSpec("viType", 4L, 4L),
                            FieldSpec("viPad", 4L, 4L),
                            FieldSpec("viFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VnodeInfo(
                        (VinfoStat.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 136L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 140L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("viFsid")),
                    )
                },
                { addr, value ->
                    (VinfoStat.typeLayout()).writeNative(addr, value.viStat)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 136L, value.viType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 140L, value.viPad)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("viFsid"), value.viFsid)
                },
            )

        public fun typeLayout(): StructTypeLayout<VnodeInfo> = TYPE_LAYOUT
    }
}

public open class VnodeInfoPath(
    public var vipVi: VnodeInfo,
    // Normally it's `vipPath: [cChar; MAXPATHLEN]` but because libc supports an old rustc
    // version, we go around this limitation like this.
    public var vipPath: List<MutableList<CChar>>,
) {
    public open fun clone(): VnodeInfoPath = VnodeInfoPath(vipVi.clone(), vipPath)

    override fun toString(): String = "vnode_info_path { vip_vi: $vipVi, vip_path: $vipPath }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VnodeInfoPath> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VnodeInfoPath",
                    fields =
                        listOf(
                            FieldSpec("vipVi", VnodeInfo.typeLayout().sizeBytes, VnodeInfo.typeLayout().alignBytes),
                            FieldSpec("vipPath", 1024L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VnodeInfoPath(
                        (VnodeInfo.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vipVi")),
                        (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32), 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vipPath")).map { it.toMutableList() },
                    )
                },
                { addr, value ->
                    (VnodeInfo.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vipVi"), value.vipVi)
                    (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32), 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vipPath"), value.vipPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<VnodeInfoPath> = TYPE_LAYOUT
    }
}

public open class ProcVnodepathinfo(
    public var pviCdir: VnodeInfoPath,
    public var pviRdir: VnodeInfoPath,
) {
    public open fun clone(): ProcVnodepathinfo = ProcVnodepathinfo(pviCdir.clone(), pviRdir.clone())

    override fun toString(): String = "proc_vnodepathinfo { pvi_cdir: $pviCdir, pvi_rdir: $pviRdir }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcVnodepathinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcVnodepathinfo",
                    fields =
                        listOf(
                            FieldSpec("pviCdir", VnodeInfoPath.typeLayout().sizeBytes, VnodeInfoPath.typeLayout().alignBytes),
                            FieldSpec("pviRdir", VnodeInfoPath.typeLayout().sizeBytes, VnodeInfoPath.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcVnodepathinfo(
                        (VnodeInfoPath.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pviCdir")),
                        (VnodeInfoPath.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pviRdir")),
                    )
                },
                { addr, value ->
                    (VnodeInfoPath.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pviCdir"), value.pviCdir)
                    (VnodeInfoPath.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pviRdir"), value.pviRdir)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcVnodepathinfo> = TYPE_LAYOUT
    }
}

public open class VmStatistics(
    public var freeCount: NaturalT,
    public var activeCount: NaturalT,
    public var inactiveCount: NaturalT,
    public var wireCount: NaturalT,
    public var zeroFillCount: NaturalT,
    public var reactivations: NaturalT,
    public var pageins: NaturalT,
    public var pageouts: NaturalT,
    public var faults: NaturalT,
    public var cowFaults: NaturalT,
    public var lookups: NaturalT,
    public var hits: NaturalT,
    public var purgeableCount: NaturalT,
    public var purges: NaturalT,
    public var speculativeCount: NaturalT,
) {
    public open fun clone(): VmStatistics = VmStatistics(freeCount, activeCount, inactiveCount, wireCount, zeroFillCount, reactivations, pageins, pageouts, faults, cowFaults, lookups, hits, purgeableCount, purges, speculativeCount)

    override fun toString(): String = "vm_statistics { free_count: $freeCount, active_count: $activeCount, inactive_count: $inactiveCount, wire_count: $wireCount, zero_fill_count: $zeroFillCount, reactivations: $reactivations, pageins: $pageins, pageouts: $pageouts, faults: $faults, cow_faults: $cowFaults, lookups: $lookups, hits: $hits, purgeable_count: $purgeableCount, purges: $purges, speculative_count: $speculativeCount }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VmStatistics> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VmStatistics",
                    fields =
                        listOf(
                            FieldSpec("freeCount", 4L, 4L),
                            FieldSpec("activeCount", 4L, 4L),
                            FieldSpec("inactiveCount", 4L, 4L),
                            FieldSpec("wireCount", 4L, 4L),
                            FieldSpec("zeroFillCount", 4L, 4L),
                            FieldSpec("reactivations", 4L, 4L),
                            FieldSpec("pageins", 4L, 4L),
                            FieldSpec("pageouts", 4L, 4L),
                            FieldSpec("faults", 4L, 4L),
                            FieldSpec("cowFaults", 4L, 4L),
                            FieldSpec("lookups", 4L, 4L),
                            FieldSpec("hits", 4L, 4L),
                            FieldSpec("purgeableCount", 4L, 4L),
                            FieldSpec("purges", 4L, 4L),
                            FieldSpec("speculativeCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VmStatistics(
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
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.freeCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.activeCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.inactiveCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.wireCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.zeroFillCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.reactivations)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.pageins)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.pageouts)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.faults)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.cowFaults)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.lookups)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.hits)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.purgeableCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.purges)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.speculativeCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmStatistics> = TYPE_LAYOUT
    }
}

public open class TaskThreadTimesInfo(
    public var userTime: TimeValueT,
    public var systemTime: TimeValueT,
) {
    public open fun clone(): TaskThreadTimesInfo = TaskThreadTimesInfo(userTime.clone(), systemTime.clone())

    override fun toString(): String = "task_thread_times_info { user_time: $userTime, system_time: $systemTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TaskThreadTimesInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TaskThreadTimesInfo",
                    fields =
                        listOf(
                            FieldSpec("userTime", 8L, 4L),
                            FieldSpec("systemTime", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TaskThreadTimesInfo(
                        (TimeValueT.typeLayout()).readNative(addr),
                        (TimeValueT.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (TimeValueT.typeLayout()).writeNative(addr, value.userTime)
                    (TimeValueT.typeLayout()).writeNative(addr + 8L, value.systemTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<TaskThreadTimesInfo> = TYPE_LAYOUT
    }
}

public open class RusageInfoV0(
    public var riUuid: UByteArray,
    public var riUserTime: ULong,
    public var riSystemTime: ULong,
    public var riPkgIdleWkups: ULong,
    public var riInterruptWkups: ULong,
    public var riPageins: ULong,
    public var riWiredSize: ULong,
    public var riResidentSize: ULong,
    public var riPhysFootprint: ULong,
    public var riProcStartAbstime: ULong,
    public var riProcExitAbstime: ULong,
) {
    public open fun clone(): RusageInfoV0 = RusageInfoV0(riUuid.copyOf(), riUserTime, riSystemTime, riPkgIdleWkups, riInterruptWkups, riPageins, riWiredSize, riResidentSize, riPhysFootprint, riProcStartAbstime, riProcExitAbstime)

    override fun toString(): String = "rusage_info_v0 { ri_uuid: ${riUuid.asList()}, ri_user_time: $riUserTime, ri_system_time: $riSystemTime, ri_pkg_idle_wkups: $riPkgIdleWkups, ri_interrupt_wkups: $riInterruptWkups, ri_pageins: $riPageins, ri_wired_size: $riWiredSize, ri_resident_size: $riResidentSize, ri_phys_footprint: $riPhysFootprint, ri_proc_start_abstime: $riProcStartAbstime, ri_proc_exit_abstime: $riProcExitAbstime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RusageInfoV0> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RusageInfoV0",
                    fields =
                        listOf(
                            FieldSpec("riUuid", 16L, 1L),
                            FieldSpec("riUserTime", 8L, 8L),
                            FieldSpec("riSystemTime", 8L, 8L),
                            FieldSpec("riPkgIdleWkups", 8L, 8L),
                            FieldSpec("riInterruptWkups", 8L, 8L),
                            FieldSpec("riPageins", 8L, 8L),
                            FieldSpec("riWiredSize", 8L, 8L),
                            FieldSpec("riResidentSize", 8L, 8L),
                            FieldSpec("riPhysFootprint", 8L, 8L),
                            FieldSpec("riProcStartAbstime", 8L, 8L),
                            FieldSpec("riProcExitAbstime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RusageInfoV0(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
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
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.riUuid)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.riUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.riSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.riPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.riInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.riPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.riWiredSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.riResidentSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.riPhysFootprint)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.riProcStartAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.riProcExitAbstime)
                },
            )

        public fun typeLayout(): StructTypeLayout<RusageInfoV0> = TYPE_LAYOUT
    }
}

public open class RusageInfoV1(
    public var riUuid: UByteArray,
    public var riUserTime: ULong,
    public var riSystemTime: ULong,
    public var riPkgIdleWkups: ULong,
    public var riInterruptWkups: ULong,
    public var riPageins: ULong,
    public var riWiredSize: ULong,
    public var riResidentSize: ULong,
    public var riPhysFootprint: ULong,
    public var riProcStartAbstime: ULong,
    public var riProcExitAbstime: ULong,
    public var riChildUserTime: ULong,
    public var riChildSystemTime: ULong,
    public var riChildPkgIdleWkups: ULong,
    public var riChildInterruptWkups: ULong,
    public var riChildPageins: ULong,
    public var riChildElapsedAbstime: ULong,
) {
    public open fun clone(): RusageInfoV1 = RusageInfoV1(riUuid.copyOf(), riUserTime, riSystemTime, riPkgIdleWkups, riInterruptWkups, riPageins, riWiredSize, riResidentSize, riPhysFootprint, riProcStartAbstime, riProcExitAbstime, riChildUserTime, riChildSystemTime, riChildPkgIdleWkups, riChildInterruptWkups, riChildPageins, riChildElapsedAbstime)

    override fun toString(): String = "rusage_info_v1 { ri_uuid: ${riUuid.asList()}, ri_user_time: $riUserTime, ri_system_time: $riSystemTime, ri_pkg_idle_wkups: $riPkgIdleWkups, ri_interrupt_wkups: $riInterruptWkups, ri_pageins: $riPageins, ri_wired_size: $riWiredSize, ri_resident_size: $riResidentSize, ri_phys_footprint: $riPhysFootprint, ri_proc_start_abstime: $riProcStartAbstime, ri_proc_exit_abstime: $riProcExitAbstime, ri_child_user_time: $riChildUserTime, ri_child_system_time: $riChildSystemTime, ri_child_pkg_idle_wkups: $riChildPkgIdleWkups, ri_child_interrupt_wkups: $riChildInterruptWkups, ri_child_pageins: $riChildPageins, ri_child_elapsed_abstime: $riChildElapsedAbstime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RusageInfoV1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RusageInfoV1",
                    fields =
                        listOf(
                            FieldSpec("riUuid", 16L, 1L),
                            FieldSpec("riUserTime", 8L, 8L),
                            FieldSpec("riSystemTime", 8L, 8L),
                            FieldSpec("riPkgIdleWkups", 8L, 8L),
                            FieldSpec("riInterruptWkups", 8L, 8L),
                            FieldSpec("riPageins", 8L, 8L),
                            FieldSpec("riWiredSize", 8L, 8L),
                            FieldSpec("riResidentSize", 8L, 8L),
                            FieldSpec("riPhysFootprint", 8L, 8L),
                            FieldSpec("riProcStartAbstime", 8L, 8L),
                            FieldSpec("riProcExitAbstime", 8L, 8L),
                            FieldSpec("riChildUserTime", 8L, 8L),
                            FieldSpec("riChildSystemTime", 8L, 8L),
                            FieldSpec("riChildPkgIdleWkups", 8L, 8L),
                            FieldSpec("riChildInterruptWkups", 8L, 8L),
                            FieldSpec("riChildPageins", 8L, 8L),
                            FieldSpec("riChildElapsedAbstime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RusageInfoV1(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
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
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.riUuid)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.riUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.riSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.riPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.riInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.riPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.riWiredSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.riResidentSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.riPhysFootprint)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.riProcStartAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.riProcExitAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.riChildUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.riChildSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.riChildPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.riChildInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.riChildPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.riChildElapsedAbstime)
                },
            )

        public fun typeLayout(): StructTypeLayout<RusageInfoV1> = TYPE_LAYOUT
    }
}

public open class RusageInfoV2(
    public var riUuid: UByteArray,
    public var riUserTime: ULong,
    public var riSystemTime: ULong,
    public var riPkgIdleWkups: ULong,
    public var riInterruptWkups: ULong,
    public var riPageins: ULong,
    public var riWiredSize: ULong,
    public var riResidentSize: ULong,
    public var riPhysFootprint: ULong,
    public var riProcStartAbstime: ULong,
    public var riProcExitAbstime: ULong,
    public var riChildUserTime: ULong,
    public var riChildSystemTime: ULong,
    public var riChildPkgIdleWkups: ULong,
    public var riChildInterruptWkups: ULong,
    public var riChildPageins: ULong,
    public var riChildElapsedAbstime: ULong,
    public var riDiskioBytesread: ULong,
    public var riDiskioByteswritten: ULong,
) {
    public open fun clone(): RusageInfoV2 = RusageInfoV2(riUuid.copyOf(), riUserTime, riSystemTime, riPkgIdleWkups, riInterruptWkups, riPageins, riWiredSize, riResidentSize, riPhysFootprint, riProcStartAbstime, riProcExitAbstime, riChildUserTime, riChildSystemTime, riChildPkgIdleWkups, riChildInterruptWkups, riChildPageins, riChildElapsedAbstime, riDiskioBytesread, riDiskioByteswritten)

    override fun toString(): String = "rusage_info_v2 { ri_uuid: ${riUuid.asList()}, ri_user_time: $riUserTime, ri_system_time: $riSystemTime, ri_pkg_idle_wkups: $riPkgIdleWkups, ri_interrupt_wkups: $riInterruptWkups, ri_pageins: $riPageins, ri_wired_size: $riWiredSize, ri_resident_size: $riResidentSize, ri_phys_footprint: $riPhysFootprint, ri_proc_start_abstime: $riProcStartAbstime, ri_proc_exit_abstime: $riProcExitAbstime, ri_child_user_time: $riChildUserTime, ri_child_system_time: $riChildSystemTime, ri_child_pkg_idle_wkups: $riChildPkgIdleWkups, ri_child_interrupt_wkups: $riChildInterruptWkups, ri_child_pageins: $riChildPageins, ri_child_elapsed_abstime: $riChildElapsedAbstime, ri_diskio_bytesread: $riDiskioBytesread, ri_diskio_byteswritten: $riDiskioByteswritten }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RusageInfoV2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RusageInfoV2",
                    fields =
                        listOf(
                            FieldSpec("riUuid", 16L, 1L),
                            FieldSpec("riUserTime", 8L, 8L),
                            FieldSpec("riSystemTime", 8L, 8L),
                            FieldSpec("riPkgIdleWkups", 8L, 8L),
                            FieldSpec("riInterruptWkups", 8L, 8L),
                            FieldSpec("riPageins", 8L, 8L),
                            FieldSpec("riWiredSize", 8L, 8L),
                            FieldSpec("riResidentSize", 8L, 8L),
                            FieldSpec("riPhysFootprint", 8L, 8L),
                            FieldSpec("riProcStartAbstime", 8L, 8L),
                            FieldSpec("riProcExitAbstime", 8L, 8L),
                            FieldSpec("riChildUserTime", 8L, 8L),
                            FieldSpec("riChildSystemTime", 8L, 8L),
                            FieldSpec("riChildPkgIdleWkups", 8L, 8L),
                            FieldSpec("riChildInterruptWkups", 8L, 8L),
                            FieldSpec("riChildPageins", 8L, 8L),
                            FieldSpec("riChildElapsedAbstime", 8L, 8L),
                            FieldSpec("riDiskioBytesread", 8L, 8L),
                            FieldSpec("riDiskioByteswritten", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RusageInfoV2(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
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
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.riUuid)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.riUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.riSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.riPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.riInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.riPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.riWiredSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.riResidentSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.riPhysFootprint)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.riProcStartAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.riProcExitAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.riChildUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.riChildSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.riChildPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.riChildInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.riChildPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.riChildElapsedAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.riDiskioBytesread)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.riDiskioByteswritten)
                },
            )

        public fun typeLayout(): StructTypeLayout<RusageInfoV2> = TYPE_LAYOUT
    }
}

public open class RusageInfoV3(
    public var riUuid: UByteArray,
    public var riUserTime: ULong,
    public var riSystemTime: ULong,
    public var riPkgIdleWkups: ULong,
    public var riInterruptWkups: ULong,
    public var riPageins: ULong,
    public var riWiredSize: ULong,
    public var riResidentSize: ULong,
    public var riPhysFootprint: ULong,
    public var riProcStartAbstime: ULong,
    public var riProcExitAbstime: ULong,
    public var riChildUserTime: ULong,
    public var riChildSystemTime: ULong,
    public var riChildPkgIdleWkups: ULong,
    public var riChildInterruptWkups: ULong,
    public var riChildPageins: ULong,
    public var riChildElapsedAbstime: ULong,
    public var riDiskioBytesread: ULong,
    public var riDiskioByteswritten: ULong,
    public var riCpuTimeQosDefault: ULong,
    public var riCpuTimeQosMaintenance: ULong,
    public var riCpuTimeQosBackground: ULong,
    public var riCpuTimeQosUtility: ULong,
    public var riCpuTimeQosLegacy: ULong,
    public var riCpuTimeQosUserInitiated: ULong,
    public var riCpuTimeQosUserInteractive: ULong,
    public var riBilledSystemTime: ULong,
    public var riServicedSystemTime: ULong,
) {
    public open fun clone(): RusageInfoV3 = RusageInfoV3(riUuid.copyOf(), riUserTime, riSystemTime, riPkgIdleWkups, riInterruptWkups, riPageins, riWiredSize, riResidentSize, riPhysFootprint, riProcStartAbstime, riProcExitAbstime, riChildUserTime, riChildSystemTime, riChildPkgIdleWkups, riChildInterruptWkups, riChildPageins, riChildElapsedAbstime, riDiskioBytesread, riDiskioByteswritten, riCpuTimeQosDefault, riCpuTimeQosMaintenance, riCpuTimeQosBackground, riCpuTimeQosUtility, riCpuTimeQosLegacy, riCpuTimeQosUserInitiated, riCpuTimeQosUserInteractive, riBilledSystemTime, riServicedSystemTime)

    override fun toString(): String = "rusage_info_v3 { ri_uuid: ${riUuid.asList()}, ri_user_time: $riUserTime, ri_system_time: $riSystemTime, ri_pkg_idle_wkups: $riPkgIdleWkups, ri_interrupt_wkups: $riInterruptWkups, ri_pageins: $riPageins, ri_wired_size: $riWiredSize, ri_resident_size: $riResidentSize, ri_phys_footprint: $riPhysFootprint, ri_proc_start_abstime: $riProcStartAbstime, ri_proc_exit_abstime: $riProcExitAbstime, ri_child_user_time: $riChildUserTime, ri_child_system_time: $riChildSystemTime, ri_child_pkg_idle_wkups: $riChildPkgIdleWkups, ri_child_interrupt_wkups: $riChildInterruptWkups, ri_child_pageins: $riChildPageins, ri_child_elapsed_abstime: $riChildElapsedAbstime, ri_diskio_bytesread: $riDiskioBytesread, ri_diskio_byteswritten: $riDiskioByteswritten, ri_cpu_time_qos_default: $riCpuTimeQosDefault, ri_cpu_time_qos_maintenance: $riCpuTimeQosMaintenance, ri_cpu_time_qos_background: $riCpuTimeQosBackground, ri_cpu_time_qos_utility: $riCpuTimeQosUtility, ri_cpu_time_qos_legacy: $riCpuTimeQosLegacy, ri_cpu_time_qos_user_initiated: $riCpuTimeQosUserInitiated, ri_cpu_time_qos_user_interactive: $riCpuTimeQosUserInteractive, ri_billed_system_time: $riBilledSystemTime, ri_serviced_system_time: $riServicedSystemTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RusageInfoV3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RusageInfoV3",
                    fields =
                        listOf(
                            FieldSpec("riUuid", 16L, 1L),
                            FieldSpec("riUserTime", 8L, 8L),
                            FieldSpec("riSystemTime", 8L, 8L),
                            FieldSpec("riPkgIdleWkups", 8L, 8L),
                            FieldSpec("riInterruptWkups", 8L, 8L),
                            FieldSpec("riPageins", 8L, 8L),
                            FieldSpec("riWiredSize", 8L, 8L),
                            FieldSpec("riResidentSize", 8L, 8L),
                            FieldSpec("riPhysFootprint", 8L, 8L),
                            FieldSpec("riProcStartAbstime", 8L, 8L),
                            FieldSpec("riProcExitAbstime", 8L, 8L),
                            FieldSpec("riChildUserTime", 8L, 8L),
                            FieldSpec("riChildSystemTime", 8L, 8L),
                            FieldSpec("riChildPkgIdleWkups", 8L, 8L),
                            FieldSpec("riChildInterruptWkups", 8L, 8L),
                            FieldSpec("riChildPageins", 8L, 8L),
                            FieldSpec("riChildElapsedAbstime", 8L, 8L),
                            FieldSpec("riDiskioBytesread", 8L, 8L),
                            FieldSpec("riDiskioByteswritten", 8L, 8L),
                            FieldSpec("riCpuTimeQosDefault", 8L, 8L),
                            FieldSpec("riCpuTimeQosMaintenance", 8L, 8L),
                            FieldSpec("riCpuTimeQosBackground", 8L, 8L),
                            FieldSpec("riCpuTimeQosUtility", 8L, 8L),
                            FieldSpec("riCpuTimeQosLegacy", 8L, 8L),
                            FieldSpec("riCpuTimeQosUserInitiated", 8L, 8L),
                            FieldSpec("riCpuTimeQosUserInteractive", 8L, 8L),
                            FieldSpec("riBilledSystemTime", 8L, 8L),
                            FieldSpec("riServicedSystemTime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RusageInfoV3(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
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
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                        (PrimitiveLayouts.U64).readNative(addr + 192L),
                        (PrimitiveLayouts.U64).readNative(addr + 200L),
                        (PrimitiveLayouts.U64).readNative(addr + 208L),
                        (PrimitiveLayouts.U64).readNative(addr + 216L),
                        (PrimitiveLayouts.U64).readNative(addr + 224L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.riUuid)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.riUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.riSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.riPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.riInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.riPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.riWiredSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.riResidentSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.riPhysFootprint)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.riProcStartAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.riProcExitAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.riChildUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.riChildSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.riChildPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.riChildInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.riChildPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.riChildElapsedAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.riDiskioBytesread)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.riDiskioByteswritten)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.riCpuTimeQosDefault)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.riCpuTimeQosMaintenance)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.riCpuTimeQosBackground)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.riCpuTimeQosUtility)
                    (PrimitiveLayouts.U64).writeNative(addr + 192L, value.riCpuTimeQosLegacy)
                    (PrimitiveLayouts.U64).writeNative(addr + 200L, value.riCpuTimeQosUserInitiated)
                    (PrimitiveLayouts.U64).writeNative(addr + 208L, value.riCpuTimeQosUserInteractive)
                    (PrimitiveLayouts.U64).writeNative(addr + 216L, value.riBilledSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 224L, value.riServicedSystemTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<RusageInfoV3> = TYPE_LAYOUT
    }
}

public open class RusageInfoV4(
    public var riUuid: UByteArray,
    public var riUserTime: ULong,
    public var riSystemTime: ULong,
    public var riPkgIdleWkups: ULong,
    public var riInterruptWkups: ULong,
    public var riPageins: ULong,
    public var riWiredSize: ULong,
    public var riResidentSize: ULong,
    public var riPhysFootprint: ULong,
    public var riProcStartAbstime: ULong,
    public var riProcExitAbstime: ULong,
    public var riChildUserTime: ULong,
    public var riChildSystemTime: ULong,
    public var riChildPkgIdleWkups: ULong,
    public var riChildInterruptWkups: ULong,
    public var riChildPageins: ULong,
    public var riChildElapsedAbstime: ULong,
    public var riDiskioBytesread: ULong,
    public var riDiskioByteswritten: ULong,
    public var riCpuTimeQosDefault: ULong,
    public var riCpuTimeQosMaintenance: ULong,
    public var riCpuTimeQosBackground: ULong,
    public var riCpuTimeQosUtility: ULong,
    public var riCpuTimeQosLegacy: ULong,
    public var riCpuTimeQosUserInitiated: ULong,
    public var riCpuTimeQosUserInteractive: ULong,
    public var riBilledSystemTime: ULong,
    public var riServicedSystemTime: ULong,
    public var riLogicalWrites: ULong,
    public var riLifetimeMaxPhysFootprint: ULong,
    public var riInstructions: ULong,
    public var riCycles: ULong,
    public var riBilledEnergy: ULong,
    public var riServicedEnergy: ULong,
    public var riIntervalMaxPhysFootprint: ULong,
    public var riRunnableTime: ULong,
) {
    public open fun clone(): RusageInfoV4 = RusageInfoV4(riUuid.copyOf(), riUserTime, riSystemTime, riPkgIdleWkups, riInterruptWkups, riPageins, riWiredSize, riResidentSize, riPhysFootprint, riProcStartAbstime, riProcExitAbstime, riChildUserTime, riChildSystemTime, riChildPkgIdleWkups, riChildInterruptWkups, riChildPageins, riChildElapsedAbstime, riDiskioBytesread, riDiskioByteswritten, riCpuTimeQosDefault, riCpuTimeQosMaintenance, riCpuTimeQosBackground, riCpuTimeQosUtility, riCpuTimeQosLegacy, riCpuTimeQosUserInitiated, riCpuTimeQosUserInteractive, riBilledSystemTime, riServicedSystemTime, riLogicalWrites, riLifetimeMaxPhysFootprint, riInstructions, riCycles, riBilledEnergy, riServicedEnergy, riIntervalMaxPhysFootprint, riRunnableTime)

    override fun toString(): String = "rusage_info_v4 { ri_uuid: ${riUuid.asList()}, ri_user_time: $riUserTime, ri_system_time: $riSystemTime, ri_pkg_idle_wkups: $riPkgIdleWkups, ri_interrupt_wkups: $riInterruptWkups, ri_pageins: $riPageins, ri_wired_size: $riWiredSize, ri_resident_size: $riResidentSize, ri_phys_footprint: $riPhysFootprint, ri_proc_start_abstime: $riProcStartAbstime, ri_proc_exit_abstime: $riProcExitAbstime, ri_child_user_time: $riChildUserTime, ri_child_system_time: $riChildSystemTime, ri_child_pkg_idle_wkups: $riChildPkgIdleWkups, ri_child_interrupt_wkups: $riChildInterruptWkups, ri_child_pageins: $riChildPageins, ri_child_elapsed_abstime: $riChildElapsedAbstime, ri_diskio_bytesread: $riDiskioBytesread, ri_diskio_byteswritten: $riDiskioByteswritten, ri_cpu_time_qos_default: $riCpuTimeQosDefault, ri_cpu_time_qos_maintenance: $riCpuTimeQosMaintenance, ri_cpu_time_qos_background: $riCpuTimeQosBackground, ri_cpu_time_qos_utility: $riCpuTimeQosUtility, ri_cpu_time_qos_legacy: $riCpuTimeQosLegacy, ri_cpu_time_qos_user_initiated: $riCpuTimeQosUserInitiated, ri_cpu_time_qos_user_interactive: $riCpuTimeQosUserInteractive, ri_billed_system_time: $riBilledSystemTime, ri_serviced_system_time: $riServicedSystemTime, ri_logical_writes: $riLogicalWrites, ri_lifetime_max_phys_footprint: $riLifetimeMaxPhysFootprint, ri_instructions: $riInstructions, ri_cycles: $riCycles, ri_billed_energy: $riBilledEnergy, ri_serviced_energy: $riServicedEnergy, ri_interval_max_phys_footprint: $riIntervalMaxPhysFootprint, ri_runnable_time: $riRunnableTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RusageInfoV4> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RusageInfoV4",
                    fields =
                        listOf(
                            FieldSpec("riUuid", 16L, 1L),
                            FieldSpec("riUserTime", 8L, 8L),
                            FieldSpec("riSystemTime", 8L, 8L),
                            FieldSpec("riPkgIdleWkups", 8L, 8L),
                            FieldSpec("riInterruptWkups", 8L, 8L),
                            FieldSpec("riPageins", 8L, 8L),
                            FieldSpec("riWiredSize", 8L, 8L),
                            FieldSpec("riResidentSize", 8L, 8L),
                            FieldSpec("riPhysFootprint", 8L, 8L),
                            FieldSpec("riProcStartAbstime", 8L, 8L),
                            FieldSpec("riProcExitAbstime", 8L, 8L),
                            FieldSpec("riChildUserTime", 8L, 8L),
                            FieldSpec("riChildSystemTime", 8L, 8L),
                            FieldSpec("riChildPkgIdleWkups", 8L, 8L),
                            FieldSpec("riChildInterruptWkups", 8L, 8L),
                            FieldSpec("riChildPageins", 8L, 8L),
                            FieldSpec("riChildElapsedAbstime", 8L, 8L),
                            FieldSpec("riDiskioBytesread", 8L, 8L),
                            FieldSpec("riDiskioByteswritten", 8L, 8L),
                            FieldSpec("riCpuTimeQosDefault", 8L, 8L),
                            FieldSpec("riCpuTimeQosMaintenance", 8L, 8L),
                            FieldSpec("riCpuTimeQosBackground", 8L, 8L),
                            FieldSpec("riCpuTimeQosUtility", 8L, 8L),
                            FieldSpec("riCpuTimeQosLegacy", 8L, 8L),
                            FieldSpec("riCpuTimeQosUserInitiated", 8L, 8L),
                            FieldSpec("riCpuTimeQosUserInteractive", 8L, 8L),
                            FieldSpec("riBilledSystemTime", 8L, 8L),
                            FieldSpec("riServicedSystemTime", 8L, 8L),
                            FieldSpec("riLogicalWrites", 8L, 8L),
                            FieldSpec("riLifetimeMaxPhysFootprint", 8L, 8L),
                            FieldSpec("riInstructions", 8L, 8L),
                            FieldSpec("riCycles", 8L, 8L),
                            FieldSpec("riBilledEnergy", 8L, 8L),
                            FieldSpec("riServicedEnergy", 8L, 8L),
                            FieldSpec("riIntervalMaxPhysFootprint", 8L, 8L),
                            FieldSpec("riRunnableTime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RusageInfoV4(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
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
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                        (PrimitiveLayouts.U64).readNative(addr + 192L),
                        (PrimitiveLayouts.U64).readNative(addr + 200L),
                        (PrimitiveLayouts.U64).readNative(addr + 208L),
                        (PrimitiveLayouts.U64).readNative(addr + 216L),
                        (PrimitiveLayouts.U64).readNative(addr + 224L),
                        (PrimitiveLayouts.U64).readNative(addr + 232L),
                        (PrimitiveLayouts.U64).readNative(addr + 240L),
                        (PrimitiveLayouts.U64).readNative(addr + 248L),
                        (PrimitiveLayouts.U64).readNative(addr + 256L),
                        (PrimitiveLayouts.U64).readNative(addr + 264L),
                        (PrimitiveLayouts.U64).readNative(addr + 272L),
                        (PrimitiveLayouts.U64).readNative(addr + 280L),
                        (PrimitiveLayouts.U64).readNative(addr + 288L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.riUuid)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.riUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.riSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.riPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.riInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.riPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.riWiredSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.riResidentSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.riPhysFootprint)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.riProcStartAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.riProcExitAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.riChildUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.riChildSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.riChildPkgIdleWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.riChildInterruptWkups)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.riChildPageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.riChildElapsedAbstime)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.riDiskioBytesread)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.riDiskioByteswritten)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.riCpuTimeQosDefault)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.riCpuTimeQosMaintenance)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.riCpuTimeQosBackground)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.riCpuTimeQosUtility)
                    (PrimitiveLayouts.U64).writeNative(addr + 192L, value.riCpuTimeQosLegacy)
                    (PrimitiveLayouts.U64).writeNative(addr + 200L, value.riCpuTimeQosUserInitiated)
                    (PrimitiveLayouts.U64).writeNative(addr + 208L, value.riCpuTimeQosUserInteractive)
                    (PrimitiveLayouts.U64).writeNative(addr + 216L, value.riBilledSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 224L, value.riServicedSystemTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 232L, value.riLogicalWrites)
                    (PrimitiveLayouts.U64).writeNative(addr + 240L, value.riLifetimeMaxPhysFootprint)
                    (PrimitiveLayouts.U64).writeNative(addr + 248L, value.riInstructions)
                    (PrimitiveLayouts.U64).writeNative(addr + 256L, value.riCycles)
                    (PrimitiveLayouts.U64).writeNative(addr + 264L, value.riBilledEnergy)
                    (PrimitiveLayouts.U64).writeNative(addr + 272L, value.riServicedEnergy)
                    (PrimitiveLayouts.U64).writeNative(addr + 280L, value.riIntervalMaxPhysFootprint)
                    (PrimitiveLayouts.U64).writeNative(addr + 288L, value.riRunnableTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<RusageInfoV4> = TYPE_LAYOUT
    }
}

public open class ImageOffset(
    public var uuid: UuidT,
    public var offset: UInt,
) {
    public open fun clone(): ImageOffset = ImageOffset(uuid.copyOf(), offset)

    override fun toString(): String = "image_offset { uuid: $uuid, offset: $offset }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ImageOffset> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ImageOffset",
                    fields =
                        listOf(
                            FieldSpec("uuid", 16L, 1L),
                            FieldSpec("offset", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ImageOffset(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.uuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.offset)
                },
            )

        public fun typeLayout(): StructTypeLayout<ImageOffset> = TYPE_LAYOUT
    }
}

public open class Attrlist(
    public var bitmapcount: CUshort,
    public var reserved: UShort,
    public var commonattr: AttrgroupT,
    public var volattr: AttrgroupT,
    public var dirattr: AttrgroupT,
    public var fileattr: AttrgroupT,
    public var forkattr: AttrgroupT,
) {
    public open fun clone(): Attrlist = Attrlist(bitmapcount, reserved, commonattr, volattr, dirattr, fileattr, forkattr)

    override fun toString(): String = "attrlist { bitmapcount: $bitmapcount, reserved: $reserved, commonattr: $commonattr, volattr: $volattr, dirattr: $dirattr, fileattr: $fileattr, forkattr: $forkattr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Attrlist> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Attrlist",
                    fields =
                        listOf(
                            FieldSpec("bitmapcount", 2L, 2L),
                            FieldSpec("reserved", 2L, 2L),
                            FieldSpec("commonattr", 4L, 4L),
                            FieldSpec("volattr", 4L, 4L),
                            FieldSpec("dirattr", 4L, 4L),
                            FieldSpec("fileattr", 4L, 4L),
                            FieldSpec("forkattr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Attrlist(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.bitmapcount)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.reserved)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.commonattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.volattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.dirattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.fileattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.forkattr)
                },
            )

        public fun typeLayout(): StructTypeLayout<Attrlist> = TYPE_LAYOUT
    }
}

public open class AttrreferenceT(
    public var attrDataoffset: Int,
    public var attrLength: UInt,
) {
    public open fun clone(): AttrreferenceT = AttrreferenceT(attrDataoffset, attrLength)

    override fun toString(): String = "attrreference_t { attr_dataoffset: $attrDataoffset, attr_length: $attrLength }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AttrreferenceT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AttrreferenceT",
                    fields =
                        listOf(
                            FieldSpec("attrDataoffset", 4L, 4L),
                            FieldSpec("attrLength", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AttrreferenceT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.attrDataoffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.attrLength)
                },
            )

        public fun typeLayout(): StructTypeLayout<AttrreferenceT> = TYPE_LAYOUT
    }
}

public open class VolCapabilitiesAttrT(
    public var capabilities: VolCapabilitiesSetT,
    public var valid: VolCapabilitiesSetT,
) {
    public open fun clone(): VolCapabilitiesAttrT = VolCapabilitiesAttrT(capabilities.copyOf(), valid.copyOf())

    override fun toString(): String = "vol_capabilities_attr_t { capabilities: $capabilities, valid: $valid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VolCapabilitiesAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VolCapabilitiesAttrT",
                    fields =
                        listOf(
                            FieldSpec("capabilities", 16L, 4L),
                            FieldSpec("valid", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VolCapabilitiesAttrT(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.capabilities)
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr + 16L, value.valid)
                },
            )

        public fun typeLayout(): StructTypeLayout<VolCapabilitiesAttrT> = TYPE_LAYOUT
    }
}

public open class AttributeSetT(
    public var commonattr: AttrgroupT,
    public var volattr: AttrgroupT,
    public var dirattr: AttrgroupT,
    public var fileattr: AttrgroupT,
    public var forkattr: AttrgroupT,
) {
    public open fun clone(): AttributeSetT = AttributeSetT(commonattr, volattr, dirattr, fileattr, forkattr)

    override fun toString(): String = "attribute_set_t { commonattr: $commonattr, volattr: $volattr, dirattr: $dirattr, fileattr: $fileattr, forkattr: $forkattr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AttributeSetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AttributeSetT",
                    fields =
                        listOf(
                            FieldSpec("commonattr", 4L, 4L),
                            FieldSpec("volattr", 4L, 4L),
                            FieldSpec("dirattr", 4L, 4L),
                            FieldSpec("fileattr", 4L, 4L),
                            FieldSpec("forkattr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AttributeSetT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.commonattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.volattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.dirattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.fileattr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.forkattr)
                },
            )

        public fun typeLayout(): StructTypeLayout<AttributeSetT> = TYPE_LAYOUT
    }
}

public open class VolAttributesAttrT(
    public var validattr: AttributeSetT,
    public var nativeattr: AttributeSetT,
) {
    public open fun clone(): VolAttributesAttrT = VolAttributesAttrT(validattr.clone(), nativeattr.clone())

    override fun toString(): String = "vol_attributes_attr_t { validattr: $validattr, nativeattr: $nativeattr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VolAttributesAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VolAttributesAttrT",
                    fields =
                        listOf(
                            FieldSpec("validattr", 20L, 4L),
                            FieldSpec("nativeattr", 20L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    VolAttributesAttrT(
                        (AttributeSetT.typeLayout()).readNative(addr),
                        (AttributeSetT.typeLayout()).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (AttributeSetT.typeLayout()).writeNative(addr, value.validattr)
                    (AttributeSetT.typeLayout()).writeNative(addr + 20L, value.nativeattr)
                },
            )

        public fun typeLayout(): StructTypeLayout<VolAttributesAttrT> = TYPE_LAYOUT
    }
}

public open class TcpConnectionInfo(
    public var tcpiState: UByte,
    public var tcpiSndWscale: UByte,
    public var tcpiRcvWscale: UByte,
    public var pad1: UByte,
    public var tcpiOptions: UInt,
    public var tcpiFlags: UInt,
    public var tcpiRto: UInt,
    public var tcpiMaxseg: UInt,
    public var tcpiSndSsthresh: UInt,
    public var tcpiSndCwnd: UInt,
    public var tcpiSndWnd: UInt,
    public var tcpiSndSbbytes: UInt,
    public var tcpiRcvWnd: UInt,
    public var tcpiRttcur: UInt,
    public var tcpiSrtt: UInt,
    public var tcpiRttvar: UInt,
    public var tcpiTfoCookieReq: UInt,
    public var tcpiTfoCookieRcv: UInt,
    public var tcpiTfoSynLoss: UInt,
    public var tcpiTfoSynDataSent: UInt,
    public var tcpiTfoSynDataAcked: UInt,
    public var tcpiTfoSynDataRcv: UInt,
    public var tcpiTfoCookieReqRcv: UInt,
    public var tcpiTfoCookieSent: UInt,
    public var tcpiTfoCookieInvalid: UInt,
    public var tcpiTfoCookieWrong: UInt,
    public var tcpiTfoNoCookieRcv: UInt,
    public var tcpiTfoHeuristicsDisable: UInt,
    public var tcpiTfoSendBlackhole: UInt,
    public var tcpiTfoRecvBlackhole: UInt,
    public var tcpiTfoOnebyteProxy: UInt,
    public var pad2: UInt,
    public var tcpiTxpackets: ULong,
    public var tcpiTxbytes: ULong,
    public var tcpiTxretransmitbytes: ULong,
    public var tcpiRxpackets: ULong,
    public var tcpiRxbytes: ULong,
    public var tcpiRxoutoforderbytes: ULong,
    public var tcpiRxretransmitpackets: ULong,
) {
    public open fun clone(): TcpConnectionInfo = TcpConnectionInfo(tcpiState, tcpiSndWscale, tcpiRcvWscale, pad1, tcpiOptions, tcpiFlags, tcpiRto, tcpiMaxseg, tcpiSndSsthresh, tcpiSndCwnd, tcpiSndWnd, tcpiSndSbbytes, tcpiRcvWnd, tcpiRttcur, tcpiSrtt, tcpiRttvar, tcpiTfoCookieReq, tcpiTfoCookieRcv, tcpiTfoSynLoss, tcpiTfoSynDataSent, tcpiTfoSynDataAcked, tcpiTfoSynDataRcv, tcpiTfoCookieReqRcv, tcpiTfoCookieSent, tcpiTfoCookieInvalid, tcpiTfoCookieWrong, tcpiTfoNoCookieRcv, tcpiTfoHeuristicsDisable, tcpiTfoSendBlackhole, tcpiTfoRecvBlackhole, tcpiTfoOnebyteProxy, pad2, tcpiTxpackets, tcpiTxbytes, tcpiTxretransmitbytes, tcpiRxpackets, tcpiRxbytes, tcpiRxoutoforderbytes, tcpiRxretransmitpackets)

    override fun toString(): String = "tcp_connection_info { tcpi_state: $tcpiState, tcpi_snd_wscale: $tcpiSndWscale, tcpi_rcv_wscale: $tcpiRcvWscale, __pad1: $pad1, tcpi_options: $tcpiOptions, tcpi_flags: $tcpiFlags, tcpi_rto: $tcpiRto, tcpi_maxseg: $tcpiMaxseg, tcpi_snd_ssthresh: $tcpiSndSsthresh, tcpi_snd_cwnd: $tcpiSndCwnd, tcpi_snd_wnd: $tcpiSndWnd, tcpi_snd_sbbytes: $tcpiSndSbbytes, tcpi_rcv_wnd: $tcpiRcvWnd, tcpi_rttcur: $tcpiRttcur, tcpi_srtt: $tcpiSrtt, tcpi_rttvar: $tcpiRttvar, tcpi_tfo_cookie_req: $tcpiTfoCookieReq, tcpi_tfo_cookie_rcv: $tcpiTfoCookieRcv, tcpi_tfo_syn_loss: $tcpiTfoSynLoss, tcpi_tfo_syn_data_sent: $tcpiTfoSynDataSent, tcpi_tfo_syn_data_acked: $tcpiTfoSynDataAcked, tcpi_tfo_syn_data_rcv: $tcpiTfoSynDataRcv, tcpi_tfo_cookie_req_rcv: $tcpiTfoCookieReqRcv, tcpi_tfo_cookie_sent: $tcpiTfoCookieSent, tcpi_tfo_cookie_invalid: $tcpiTfoCookieInvalid, tcpi_tfo_cookie_wrong: $tcpiTfoCookieWrong, tcpi_tfo_no_cookie_rcv: $tcpiTfoNoCookieRcv, tcpi_tfo_heuristics_disable: $tcpiTfoHeuristicsDisable, tcpi_tfo_send_blackhole: $tcpiTfoSendBlackhole, tcpi_tfo_recv_blackhole: $tcpiTfoRecvBlackhole, tcpi_tfo_onebyte_proxy: $tcpiTfoOnebyteProxy, __pad2: $pad2, tcpi_txpackets: $tcpiTxpackets, tcpi_txbytes: $tcpiTxbytes, tcpi_txretransmitbytes: $tcpiTxretransmitbytes, tcpi_rxpackets: $tcpiRxpackets, tcpi_rxbytes: $tcpiRxbytes, tcpi_rxoutoforderbytes: $tcpiRxoutoforderbytes, tcpi_rxretransmitpackets: $tcpiRxretransmitpackets }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TcpConnectionInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TcpConnectionInfo",
                    fields =
                        listOf(
                            FieldSpec("tcpiState", 1L, 1L),
                            FieldSpec("tcpiSndWscale", 1L, 1L),
                            FieldSpec("tcpiRcvWscale", 1L, 1L),
                            FieldSpec("pad1", 1L, 1L),
                            FieldSpec("tcpiOptions", 4L, 4L),
                            FieldSpec("tcpiFlags", 4L, 4L),
                            FieldSpec("tcpiRto", 4L, 4L),
                            FieldSpec("tcpiMaxseg", 4L, 4L),
                            FieldSpec("tcpiSndSsthresh", 4L, 4L),
                            FieldSpec("tcpiSndCwnd", 4L, 4L),
                            FieldSpec("tcpiSndWnd", 4L, 4L),
                            FieldSpec("tcpiSndSbbytes", 4L, 4L),
                            FieldSpec("tcpiRcvWnd", 4L, 4L),
                            FieldSpec("tcpiRttcur", 4L, 4L),
                            FieldSpec("tcpiSrtt", 4L, 4L),
                            FieldSpec("tcpiRttvar", 4L, 4L),
                            FieldSpec("tcpiTfoCookieReq", 4L, 4L),
                            FieldSpec("tcpiTfoCookieRcv", 4L, 4L),
                            FieldSpec("tcpiTfoSynLoss", 4L, 4L),
                            FieldSpec("tcpiTfoSynDataSent", 4L, 4L),
                            FieldSpec("tcpiTfoSynDataAcked", 4L, 4L),
                            FieldSpec("tcpiTfoSynDataRcv", 4L, 4L),
                            FieldSpec("tcpiTfoCookieReqRcv", 4L, 4L),
                            FieldSpec("tcpiTfoCookieSent", 4L, 4L),
                            FieldSpec("tcpiTfoCookieInvalid", 4L, 4L),
                            FieldSpec("tcpiTfoCookieWrong", 4L, 4L),
                            FieldSpec("tcpiTfoNoCookieRcv", 4L, 4L),
                            FieldSpec("tcpiTfoHeuristicsDisable", 4L, 4L),
                            FieldSpec("tcpiTfoSendBlackhole", 4L, 4L),
                            FieldSpec("tcpiTfoRecvBlackhole", 4L, 4L),
                            FieldSpec("tcpiTfoOnebyteProxy", 4L, 4L),
                            FieldSpec("pad2", 4L, 4L),
                            FieldSpec("tcpiTxpackets", 8L, 8L),
                            FieldSpec("tcpiTxbytes", 8L, 8L),
                            FieldSpec("tcpiTxretransmitbytes", 8L, 8L),
                            FieldSpec("tcpiRxpackets", 8L, 8L),
                            FieldSpec("tcpiRxbytes", 8L, 8L),
                            FieldSpec("tcpiRxoutoforderbytes", 8L, 8L),
                            FieldSpec("tcpiRxretransmitpackets", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    TcpConnectionInfo(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U8).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 3L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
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
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U32).readNative(addr + 72L),
                        (PrimitiveLayouts.U32).readNative(addr + 76L),
                        (PrimitiveLayouts.U32).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 84L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveLayouts.U32).readNative(addr + 108L),
                        (PrimitiveLayouts.U32).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.tcpiState)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.tcpiSndWscale)
                    (PrimitiveLayouts.U8).writeNative(addr + 2L, value.tcpiRcvWscale)
                    (PrimitiveLayouts.U8).writeNative(addr + 3L, value.pad1)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.tcpiOptions)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.tcpiFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tcpiRto)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.tcpiMaxseg)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.tcpiSndSsthresh)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.tcpiSndCwnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.tcpiSndWnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.tcpiSndSbbytes)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.tcpiRcvWnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.tcpiRttcur)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.tcpiSrtt)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.tcpiRttvar)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.tcpiTfoCookieReq)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.tcpiTfoCookieRcv)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.tcpiTfoSynLoss)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.tcpiTfoSynDataSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.tcpiTfoSynDataAcked)
                    (PrimitiveLayouts.U32).writeNative(addr + 72L, value.tcpiTfoSynDataRcv)
                    (PrimitiveLayouts.U32).writeNative(addr + 76L, value.tcpiTfoCookieReqRcv)
                    (PrimitiveLayouts.U32).writeNative(addr + 80L, value.tcpiTfoCookieSent)
                    (PrimitiveLayouts.U32).writeNative(addr + 84L, value.tcpiTfoCookieInvalid)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.tcpiTfoCookieWrong)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.tcpiTfoNoCookieRcv)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.tcpiTfoHeuristicsDisable)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.tcpiTfoSendBlackhole)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.tcpiTfoRecvBlackhole)
                    (PrimitiveLayouts.U32).writeNative(addr + 108L, value.tcpiTfoOnebyteProxy)
                    (PrimitiveLayouts.U32).writeNative(addr + 112L, value.pad2)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.tcpiTxpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.tcpiTxbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.tcpiTxretransmitbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.tcpiRxpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.tcpiRxbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.tcpiRxoutoforderbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.tcpiRxretransmitpackets)
                },
            )

        public fun typeLayout(): StructTypeLayout<TcpConnectionInfo> = TYPE_LAYOUT
    }
}

public open class In6Addrlifetime(
    public var ia6tExpire: TimeT,
    public var ia6tPreferred: TimeT,
    public var ia6tVltime: UInt,
    public var ia6tPltime: UInt,
) {
    public open fun clone(): In6Addrlifetime = In6Addrlifetime(ia6tExpire, ia6tPreferred, ia6tVltime, ia6tPltime)

    override fun toString(): String = "in6_addrlifetime { ia6t_expire: $ia6tExpire, ia6t_preferred: $ia6tPreferred, ia6t_vltime: $ia6tVltime, ia6t_pltime: $ia6tPltime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<In6Addrlifetime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "In6Addrlifetime",
                    fields =
                        listOf(
                            FieldSpec("ia6tExpire", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ia6tPreferred", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ia6tVltime", 4L, 4L),
                            FieldSpec("ia6tPltime", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    In6Addrlifetime(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tExpire")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tPreferred")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tVltime")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tPltime")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tExpire"), value.ia6tExpire)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tPreferred"), value.ia6tPreferred)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tVltime"), value.ia6tVltime)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ia6tPltime"), value.ia6tPltime)
                },
            )

        public fun typeLayout(): StructTypeLayout<In6Addrlifetime> = TYPE_LAYOUT
    }
}

public open class In6Ifstat(
    public var ifs6InReceive: UQuadT,
    public var ifs6InHdrerr: UQuadT,
    public var ifs6InToobig: UQuadT,
    public var ifs6InNoroute: UQuadT,
    public var ifs6InAddrerr: UQuadT,
    public var ifs6InProtounknown: UQuadT,
    public var ifs6InTruncated: UQuadT,
    public var ifs6InDiscard: UQuadT,
    public var ifs6InDeliver: UQuadT,
    public var ifs6OutForward: UQuadT,
    public var ifs6OutRequest: UQuadT,
    public var ifs6OutDiscard: UQuadT,
    public var ifs6OutFragok: UQuadT,
    public var ifs6OutFragfail: UQuadT,
    public var ifs6OutFragcreat: UQuadT,
    public var ifs6ReassReqd: UQuadT,
    public var ifs6ReassOk: UQuadT,
    public var ifs6AtmfragRcvd: UQuadT,
    public var ifs6ReassFail: UQuadT,
    public var ifs6InMcast: UQuadT,
    public var ifs6OutMcast: UQuadT,
    public var ifs6CantfowardIcmp6: UQuadT,
    public var ifs6AddrExpiryCnt: UQuadT,
    public var ifs6PfxExpiryCnt: UQuadT,
    public var ifs6DefrtrExpiryCnt: UQuadT,
) {
    public open fun clone(): In6Ifstat = In6Ifstat(ifs6InReceive, ifs6InHdrerr, ifs6InToobig, ifs6InNoroute, ifs6InAddrerr, ifs6InProtounknown, ifs6InTruncated, ifs6InDiscard, ifs6InDeliver, ifs6OutForward, ifs6OutRequest, ifs6OutDiscard, ifs6OutFragok, ifs6OutFragfail, ifs6OutFragcreat, ifs6ReassReqd, ifs6ReassOk, ifs6AtmfragRcvd, ifs6ReassFail, ifs6InMcast, ifs6OutMcast, ifs6CantfowardIcmp6, ifs6AddrExpiryCnt, ifs6PfxExpiryCnt, ifs6DefrtrExpiryCnt)

    override fun toString(): String = "in6_ifstat { ifs6_in_receive: $ifs6InReceive, ifs6_in_hdrerr: $ifs6InHdrerr, ifs6_in_toobig: $ifs6InToobig, ifs6_in_noroute: $ifs6InNoroute, ifs6_in_addrerr: $ifs6InAddrerr, ifs6_in_protounknown: $ifs6InProtounknown, ifs6_in_truncated: $ifs6InTruncated, ifs6_in_discard: $ifs6InDiscard, ifs6_in_deliver: $ifs6InDeliver, ifs6_out_forward: $ifs6OutForward, ifs6_out_request: $ifs6OutRequest, ifs6_out_discard: $ifs6OutDiscard, ifs6_out_fragok: $ifs6OutFragok, ifs6_out_fragfail: $ifs6OutFragfail, ifs6_out_fragcreat: $ifs6OutFragcreat, ifs6_reass_reqd: $ifs6ReassReqd, ifs6_reass_ok: $ifs6ReassOk, ifs6_atmfrag_rcvd: $ifs6AtmfragRcvd, ifs6_reass_fail: $ifs6ReassFail, ifs6_in_mcast: $ifs6InMcast, ifs6_out_mcast: $ifs6OutMcast, ifs6_cantfoward_icmp6: $ifs6CantfowardIcmp6, ifs6_addr_expiry_cnt: $ifs6AddrExpiryCnt, ifs6_pfx_expiry_cnt: $ifs6PfxExpiryCnt, ifs6_defrtr_expiry_cnt: $ifs6DefrtrExpiryCnt }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<In6Ifstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "In6Ifstat",
                    fields =
                        listOf(
                            FieldSpec("ifs6InReceive", 8L, 8L),
                            FieldSpec("ifs6InHdrerr", 8L, 8L),
                            FieldSpec("ifs6InToobig", 8L, 8L),
                            FieldSpec("ifs6InNoroute", 8L, 8L),
                            FieldSpec("ifs6InAddrerr", 8L, 8L),
                            FieldSpec("ifs6InProtounknown", 8L, 8L),
                            FieldSpec("ifs6InTruncated", 8L, 8L),
                            FieldSpec("ifs6InDiscard", 8L, 8L),
                            FieldSpec("ifs6InDeliver", 8L, 8L),
                            FieldSpec("ifs6OutForward", 8L, 8L),
                            FieldSpec("ifs6OutRequest", 8L, 8L),
                            FieldSpec("ifs6OutDiscard", 8L, 8L),
                            FieldSpec("ifs6OutFragok", 8L, 8L),
                            FieldSpec("ifs6OutFragfail", 8L, 8L),
                            FieldSpec("ifs6OutFragcreat", 8L, 8L),
                            FieldSpec("ifs6ReassReqd", 8L, 8L),
                            FieldSpec("ifs6ReassOk", 8L, 8L),
                            FieldSpec("ifs6AtmfragRcvd", 8L, 8L),
                            FieldSpec("ifs6ReassFail", 8L, 8L),
                            FieldSpec("ifs6InMcast", 8L, 8L),
                            FieldSpec("ifs6OutMcast", 8L, 8L),
                            FieldSpec("ifs6CantfowardIcmp6", 8L, 8L),
                            FieldSpec("ifs6AddrExpiryCnt", 8L, 8L),
                            FieldSpec("ifs6PfxExpiryCnt", 8L, 8L),
                            FieldSpec("ifs6DefrtrExpiryCnt", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    In6Ifstat(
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
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                        (PrimitiveLayouts.U64).readNative(addr + 192L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ifs6InReceive)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ifs6InHdrerr)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ifs6InToobig)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ifs6InNoroute)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ifs6InAddrerr)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ifs6InProtounknown)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ifs6InTruncated)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ifs6InDiscard)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ifs6InDeliver)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ifs6OutForward)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.ifs6OutRequest)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ifs6OutDiscard)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.ifs6OutFragok)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.ifs6OutFragfail)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.ifs6OutFragcreat)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.ifs6ReassReqd)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.ifs6ReassOk)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.ifs6AtmfragRcvd)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.ifs6ReassFail)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.ifs6InMcast)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.ifs6OutMcast)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.ifs6CantfowardIcmp6)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.ifs6AddrExpiryCnt)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.ifs6PfxExpiryCnt)
                    (PrimitiveLayouts.U64).writeNative(addr + 192L, value.ifs6DefrtrExpiryCnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<In6Ifstat> = TYPE_LAYOUT
    }
}

public open class Icmp6Ifstat(
    public var ifs6InMsg: UQuadT,
    public var ifs6InError: UQuadT,
    public var ifs6InDstunreach: UQuadT,
    public var ifs6InAdminprohib: UQuadT,
    public var ifs6InTimeexceed: UQuadT,
    public var ifs6InParamprob: UQuadT,
    public var ifs6InPkttoobig: UQuadT,
    public var ifs6InEcho: UQuadT,
    public var ifs6InEchoreply: UQuadT,
    public var ifs6InRoutersolicit: UQuadT,
    public var ifs6InRouteradvert: UQuadT,
    public var ifs6InNeighborsolicit: UQuadT,
    public var ifs6InNeighboradvert: UQuadT,
    public var ifs6InRedirect: UQuadT,
    public var ifs6InMldquery: UQuadT,
    public var ifs6InMldreport: UQuadT,
    public var ifs6InMlddone: UQuadT,
    public var ifs6OutMsg: UQuadT,
    public var ifs6OutError: UQuadT,
    public var ifs6OutDstunreach: UQuadT,
    public var ifs6OutAdminprohib: UQuadT,
    public var ifs6OutTimeexceed: UQuadT,
    public var ifs6OutParamprob: UQuadT,
    public var ifs6OutPkttoobig: UQuadT,
    public var ifs6OutEcho: UQuadT,
    public var ifs6OutEchoreply: UQuadT,
    public var ifs6OutRoutersolicit: UQuadT,
    public var ifs6OutRouteradvert: UQuadT,
    public var ifs6OutNeighborsolicit: UQuadT,
    public var ifs6OutNeighboradvert: UQuadT,
    public var ifs6OutRedirect: UQuadT,
    public var ifs6OutMldquery: UQuadT,
    public var ifs6OutMldreport: UQuadT,
    public var ifs6OutMlddone: UQuadT,
) {
    public open fun clone(): Icmp6Ifstat = Icmp6Ifstat(ifs6InMsg, ifs6InError, ifs6InDstunreach, ifs6InAdminprohib, ifs6InTimeexceed, ifs6InParamprob, ifs6InPkttoobig, ifs6InEcho, ifs6InEchoreply, ifs6InRoutersolicit, ifs6InRouteradvert, ifs6InNeighborsolicit, ifs6InNeighboradvert, ifs6InRedirect, ifs6InMldquery, ifs6InMldreport, ifs6InMlddone, ifs6OutMsg, ifs6OutError, ifs6OutDstunreach, ifs6OutAdminprohib, ifs6OutTimeexceed, ifs6OutParamprob, ifs6OutPkttoobig, ifs6OutEcho, ifs6OutEchoreply, ifs6OutRoutersolicit, ifs6OutRouteradvert, ifs6OutNeighborsolicit, ifs6OutNeighboradvert, ifs6OutRedirect, ifs6OutMldquery, ifs6OutMldreport, ifs6OutMlddone)

    override fun toString(): String = "icmp6_ifstat { ifs6_in_msg: $ifs6InMsg, ifs6_in_error: $ifs6InError, ifs6_in_dstunreach: $ifs6InDstunreach, ifs6_in_adminprohib: $ifs6InAdminprohib, ifs6_in_timeexceed: $ifs6InTimeexceed, ifs6_in_paramprob: $ifs6InParamprob, ifs6_in_pkttoobig: $ifs6InPkttoobig, ifs6_in_echo: $ifs6InEcho, ifs6_in_echoreply: $ifs6InEchoreply, ifs6_in_routersolicit: $ifs6InRoutersolicit, ifs6_in_routeradvert: $ifs6InRouteradvert, ifs6_in_neighborsolicit: $ifs6InNeighborsolicit, ifs6_in_neighboradvert: $ifs6InNeighboradvert, ifs6_in_redirect: $ifs6InRedirect, ifs6_in_mldquery: $ifs6InMldquery, ifs6_in_mldreport: $ifs6InMldreport, ifs6_in_mlddone: $ifs6InMlddone, ifs6_out_msg: $ifs6OutMsg, ifs6_out_error: $ifs6OutError, ifs6_out_dstunreach: $ifs6OutDstunreach, ifs6_out_adminprohib: $ifs6OutAdminprohib, ifs6_out_timeexceed: $ifs6OutTimeexceed, ifs6_out_paramprob: $ifs6OutParamprob, ifs6_out_pkttoobig: $ifs6OutPkttoobig, ifs6_out_echo: $ifs6OutEcho, ifs6_out_echoreply: $ifs6OutEchoreply, ifs6_out_routersolicit: $ifs6OutRoutersolicit, ifs6_out_routeradvert: $ifs6OutRouteradvert, ifs6_out_neighborsolicit: $ifs6OutNeighborsolicit, ifs6_out_neighboradvert: $ifs6OutNeighboradvert, ifs6_out_redirect: $ifs6OutRedirect, ifs6_out_mldquery: $ifs6OutMldquery, ifs6_out_mldreport: $ifs6OutMldreport, ifs6_out_mlddone: $ifs6OutMlddone }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Icmp6Ifstat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Icmp6Ifstat",
                    fields =
                        listOf(
                            FieldSpec("ifs6InMsg", 8L, 8L),
                            FieldSpec("ifs6InError", 8L, 8L),
                            FieldSpec("ifs6InDstunreach", 8L, 8L),
                            FieldSpec("ifs6InAdminprohib", 8L, 8L),
                            FieldSpec("ifs6InTimeexceed", 8L, 8L),
                            FieldSpec("ifs6InParamprob", 8L, 8L),
                            FieldSpec("ifs6InPkttoobig", 8L, 8L),
                            FieldSpec("ifs6InEcho", 8L, 8L),
                            FieldSpec("ifs6InEchoreply", 8L, 8L),
                            FieldSpec("ifs6InRoutersolicit", 8L, 8L),
                            FieldSpec("ifs6InRouteradvert", 8L, 8L),
                            FieldSpec("ifs6InNeighborsolicit", 8L, 8L),
                            FieldSpec("ifs6InNeighboradvert", 8L, 8L),
                            FieldSpec("ifs6InRedirect", 8L, 8L),
                            FieldSpec("ifs6InMldquery", 8L, 8L),
                            FieldSpec("ifs6InMldreport", 8L, 8L),
                            FieldSpec("ifs6InMlddone", 8L, 8L),
                            FieldSpec("ifs6OutMsg", 8L, 8L),
                            FieldSpec("ifs6OutError", 8L, 8L),
                            FieldSpec("ifs6OutDstunreach", 8L, 8L),
                            FieldSpec("ifs6OutAdminprohib", 8L, 8L),
                            FieldSpec("ifs6OutTimeexceed", 8L, 8L),
                            FieldSpec("ifs6OutParamprob", 8L, 8L),
                            FieldSpec("ifs6OutPkttoobig", 8L, 8L),
                            FieldSpec("ifs6OutEcho", 8L, 8L),
                            FieldSpec("ifs6OutEchoreply", 8L, 8L),
                            FieldSpec("ifs6OutRoutersolicit", 8L, 8L),
                            FieldSpec("ifs6OutRouteradvert", 8L, 8L),
                            FieldSpec("ifs6OutNeighborsolicit", 8L, 8L),
                            FieldSpec("ifs6OutNeighboradvert", 8L, 8L),
                            FieldSpec("ifs6OutRedirect", 8L, 8L),
                            FieldSpec("ifs6OutMldquery", 8L, 8L),
                            FieldSpec("ifs6OutMldreport", 8L, 8L),
                            FieldSpec("ifs6OutMlddone", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Icmp6Ifstat(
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
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                        (PrimitiveLayouts.U64).readNative(addr + 192L),
                        (PrimitiveLayouts.U64).readNative(addr + 200L),
                        (PrimitiveLayouts.U64).readNative(addr + 208L),
                        (PrimitiveLayouts.U64).readNative(addr + 216L),
                        (PrimitiveLayouts.U64).readNative(addr + 224L),
                        (PrimitiveLayouts.U64).readNative(addr + 232L),
                        (PrimitiveLayouts.U64).readNative(addr + 240L),
                        (PrimitiveLayouts.U64).readNative(addr + 248L),
                        (PrimitiveLayouts.U64).readNative(addr + 256L),
                        (PrimitiveLayouts.U64).readNative(addr + 264L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ifs6InMsg)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ifs6InError)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ifs6InDstunreach)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ifs6InAdminprohib)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ifs6InTimeexceed)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ifs6InParamprob)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ifs6InPkttoobig)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ifs6InEcho)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ifs6InEchoreply)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ifs6InRoutersolicit)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.ifs6InRouteradvert)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ifs6InNeighborsolicit)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.ifs6InNeighboradvert)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.ifs6InRedirect)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.ifs6InMldquery)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.ifs6InMldreport)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.ifs6InMlddone)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.ifs6OutMsg)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.ifs6OutError)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.ifs6OutDstunreach)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.ifs6OutAdminprohib)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.ifs6OutTimeexceed)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.ifs6OutParamprob)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.ifs6OutPkttoobig)
                    (PrimitiveLayouts.U64).writeNative(addr + 192L, value.ifs6OutEcho)
                    (PrimitiveLayouts.U64).writeNative(addr + 200L, value.ifs6OutEchoreply)
                    (PrimitiveLayouts.U64).writeNative(addr + 208L, value.ifs6OutRoutersolicit)
                    (PrimitiveLayouts.U64).writeNative(addr + 216L, value.ifs6OutRouteradvert)
                    (PrimitiveLayouts.U64).writeNative(addr + 224L, value.ifs6OutNeighborsolicit)
                    (PrimitiveLayouts.U64).writeNative(addr + 232L, value.ifs6OutNeighboradvert)
                    (PrimitiveLayouts.U64).writeNative(addr + 240L, value.ifs6OutRedirect)
                    (PrimitiveLayouts.U64).writeNative(addr + 248L, value.ifs6OutMldquery)
                    (PrimitiveLayouts.U64).writeNative(addr + 256L, value.ifs6OutMldreport)
                    (PrimitiveLayouts.U64).writeNative(addr + 264L, value.ifs6OutMlddone)
                },
            )

        public fun typeLayout(): StructTypeLayout<Icmp6Ifstat> = TYPE_LAYOUT
    }
}

// mach/hostInfo.h
public open class HostCpuLoadInfo(
    public var cpuTicks: UIntArray,
) {
    public open fun clone(): HostCpuLoadInfo = HostCpuLoadInfo(cpuTicks.copyOf())

    override fun toString(): String = "host_cpu_load_info { cpu_ticks: ${cpuTicks.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<HostCpuLoadInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "HostCpuLoadInfo",
                    fields =
                        listOf(
                            FieldSpec("cpuTicks", ((CPU_STATE_MAX.toUsize()).toLong() * (PrimitiveLayouts.U32).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    HostCpuLoadInfo(
                        (PrimitiveArrayLayouts.uIntArray((CPU_STATE_MAX.toUsize()).toIndex())).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray((CPU_STATE_MAX.toUsize()).toIndex())).writeNative(addr, value.cpuTicks)
                },
            )

        public fun typeLayout(): StructTypeLayout<HostCpuLoadInfo> = TYPE_LAYOUT
    }
}

// net/ifMib.h
public open class Ifmibdata(
    /**
     * Name of interface
     */
    public var ifmdName: MutableList<CChar>,
    /**
     * Number of promiscuous listeners
     */
    public var ifmdPcount: CUint,
    /**
     * Interface flags
     */
    public var ifmdFlags: CUint,
    /**
     * Instantaneous length of send queue
     */
    public var ifmdSndLen: CUint,
    /**
     * Maximum length of send queue
     */
    public var ifmdSndMaxlen: CUint,
    /**
     * Number of drops in send queue
     */
    public var ifmdSndDrops: CUint,
    /**
     * For future expansion
     */
    public var ifmdFiller: MutableList<CUint>,
    /**
     * Generic information and statistics
     */
    public var ifmdData: IfData64,
) {
    public open fun clone(): Ifmibdata = Ifmibdata(ifmdName.toMutableList(), ifmdPcount, ifmdFlags, ifmdSndLen, ifmdSndMaxlen, ifmdSndDrops, ifmdFiller.toMutableList(), ifmdData.clone())

    override fun toString(): String = "ifmibdata { ifmd_name: $ifmdName, ifmd_pcount: $ifmdPcount, ifmd_flags: $ifmdFlags, ifmd_snd_len: $ifmdSndLen, ifmd_snd_maxlen: $ifmdSndMaxlen, ifmd_snd_drops: $ifmdSndDrops, ifmd_filler: $ifmdFiller, ifmd_data: $ifmdData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifmibdata> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifmibdata",
                    fields =
                        listOf(
                            FieldSpec("ifmdName", ((IFNAMSIZ).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ifmdPcount", 4L, 4L),
                            FieldSpec("ifmdFlags", 4L, 4L),
                            FieldSpec("ifmdSndLen", 4L, 4L),
                            FieldSpec("ifmdSndMaxlen", 4L, 4L),
                            FieldSpec("ifmdSndDrops", 4L, 4L),
                            FieldSpec("ifmdFiller", 16L, 4L),
                            FieldSpec("ifmdData", IfData64.typeLayout().sizeBytes, IfData64.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifmibdata(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdPcount")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdFlags")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdSndLen")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdSndMaxlen")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdSndDrops")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdFiller")).toMutableList(),
                        (IfData64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdData")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).writeNative(addr, value.ifmdName)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdPcount"), value.ifmdPcount)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdFlags"), value.ifmdFlags)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdSndLen"), value.ifmdSndLen)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdSndMaxlen"), value.ifmdSndMaxlen)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdSndDrops"), value.ifmdSndDrops)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdFiller"), value.ifmdFiller)
                    (IfData64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmdData"), value.ifmdData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifmibdata> = TYPE_LAYOUT
    }
}

public open class IfsIso88023(
    public var dot3StatsAlignmentErrors: UInt,
    public var dot3StatsFCSErrors: UInt,
    public var dot3StatsSingleCollisionFrames: UInt,
    public var dot3StatsMultipleCollisionFrames: UInt,
    public var dot3StatsSQETestErrors: UInt,
    public var dot3StatsDeferredTransmissions: UInt,
    public var dot3StatsLateCollisions: UInt,
    public var dot3StatsExcessiveCollisions: UInt,
    public var dot3StatsInternalMacTransmitErrors: UInt,
    public var dot3StatsCarrierSenseErrors: UInt,
    public var dot3StatsFrameTooLongs: UInt,
    public var dot3StatsInternalMacReceiveErrors: UInt,
    public var dot3StatsEtherChipSet: UInt,
    public var dot3StatsMissedFrames: UInt,
    public var dot3StatsCollFrequencies: UIntArray,
    public var dot3Compliance: UInt,
) {
    public open fun clone(): IfsIso88023 = IfsIso88023(dot3StatsAlignmentErrors, dot3StatsFCSErrors, dot3StatsSingleCollisionFrames, dot3StatsMultipleCollisionFrames, dot3StatsSQETestErrors, dot3StatsDeferredTransmissions, dot3StatsLateCollisions, dot3StatsExcessiveCollisions, dot3StatsInternalMacTransmitErrors, dot3StatsCarrierSenseErrors, dot3StatsFrameTooLongs, dot3StatsInternalMacReceiveErrors, dot3StatsEtherChipSet, dot3StatsMissedFrames, dot3StatsCollFrequencies.copyOf(), dot3Compliance)

    override fun toString(): String = "ifs_iso_8802_3 { dot3StatsAlignmentErrors: $dot3StatsAlignmentErrors, dot3StatsFCSErrors: $dot3StatsFCSErrors, dot3StatsSingleCollisionFrames: $dot3StatsSingleCollisionFrames, dot3StatsMultipleCollisionFrames: $dot3StatsMultipleCollisionFrames, dot3StatsSQETestErrors: $dot3StatsSQETestErrors, dot3StatsDeferredTransmissions: $dot3StatsDeferredTransmissions, dot3StatsLateCollisions: $dot3StatsLateCollisions, dot3StatsExcessiveCollisions: $dot3StatsExcessiveCollisions, dot3StatsInternalMacTransmitErrors: $dot3StatsInternalMacTransmitErrors, dot3StatsCarrierSenseErrors: $dot3StatsCarrierSenseErrors, dot3StatsFrameTooLongs: $dot3StatsFrameTooLongs, dot3StatsInternalMacReceiveErrors: $dot3StatsInternalMacReceiveErrors, dot3StatsEtherChipSet: $dot3StatsEtherChipSet, dot3StatsMissedFrames: $dot3StatsMissedFrames, dot3StatsCollFrequencies: ${dot3StatsCollFrequencies.asList()}, dot3Compliance: $dot3Compliance }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfsIso88023> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfsIso88023",
                    fields =
                        listOf(
                            FieldSpec("dot3StatsAlignmentErrors", 4L, 4L),
                            FieldSpec("dot3StatsFCSErrors", 4L, 4L),
                            FieldSpec("dot3StatsSingleCollisionFrames", 4L, 4L),
                            FieldSpec("dot3StatsMultipleCollisionFrames", 4L, 4L),
                            FieldSpec("dot3StatsSQETestErrors", 4L, 4L),
                            FieldSpec("dot3StatsDeferredTransmissions", 4L, 4L),
                            FieldSpec("dot3StatsLateCollisions", 4L, 4L),
                            FieldSpec("dot3StatsExcessiveCollisions", 4L, 4L),
                            FieldSpec("dot3StatsInternalMacTransmitErrors", 4L, 4L),
                            FieldSpec("dot3StatsCarrierSenseErrors", 4L, 4L),
                            FieldSpec("dot3StatsFrameTooLongs", 4L, 4L),
                            FieldSpec("dot3StatsInternalMacReceiveErrors", 4L, 4L),
                            FieldSpec("dot3StatsEtherChipSet", 4L, 4L),
                            FieldSpec("dot3StatsMissedFrames", 4L, 4L),
                            FieldSpec("dot3StatsCollFrequencies", 64L, 4L),
                            FieldSpec("dot3Compliance", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfsIso88023(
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
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveArrayLayouts.uIntArray(16)).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.dot3StatsAlignmentErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.dot3StatsFCSErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.dot3StatsSingleCollisionFrames)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.dot3StatsMultipleCollisionFrames)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.dot3StatsSQETestErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.dot3StatsDeferredTransmissions)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.dot3StatsLateCollisions)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.dot3StatsExcessiveCollisions)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.dot3StatsInternalMacTransmitErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.dot3StatsCarrierSenseErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.dot3StatsFrameTooLongs)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.dot3StatsInternalMacReceiveErrors)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.dot3StatsEtherChipSet)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.dot3StatsMissedFrames)
                    (PrimitiveArrayLayouts.uIntArray(16)).writeNative(addr + 56L, value.dot3StatsCollFrequencies)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.dot3Compliance)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfsIso88023> = TYPE_LAYOUT
    }
}

// kernControl.h
public open class CtlInfo(
    public var ctlId: UInt,
    public var ctlName: MutableList<CChar>,
) {
    public open fun clone(): CtlInfo = CtlInfo(ctlId, ctlName.toMutableList())

    override fun toString(): String = "ctl_info { ctl_id: $ctlId, ctl_name: $ctlName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CtlInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CtlInfo",
                    fields =
                        listOf(
                            FieldSpec("ctlId", 4L, 4L),
                            FieldSpec("ctlName", ((MAX_KCTL_NAME).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CtlInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAX_KCTL_NAME.toIndex())).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ctlId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAX_KCTL_NAME.toIndex())).writeNative(addr + 4L, value.ctlName)
                },
            )

        public fun typeLayout(): StructTypeLayout<CtlInfo> = TYPE_LAYOUT
    }
}

// sys/procInfo.h
public open class ProcFdinfo(
    public var procFd: Int,
    public var procFdtype: UInt,
) {
    public open fun clone(): ProcFdinfo = ProcFdinfo(procFd, procFdtype)

    override fun toString(): String = "proc_fdinfo { proc_fd: $procFd, proc_fdtype: $procFdtype }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcFdinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcFdinfo",
                    fields =
                        listOf(
                            FieldSpec("procFd", 4L, 4L),
                            FieldSpec("procFdtype", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcFdinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.procFd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.procFdtype)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcFdinfo> = TYPE_LAYOUT
    }
}

public open class Kevent internal constructor(
    public var ident: UintptrT,
    public var filter: Short,
    public var flags: UShort,
    public var fflags: UInt,
    public var data: IntptrT,
    udataCtorArg: MutPtr,
) {
    public var udata: MutPtr = udataCtorArg
        internal set

    public open fun clone(): Kevent = Kevent(ident, filter, flags, fflags, data, udata)

    override fun toString(): String = "kevent { ident: $ident, filter: $filter, flags: $flags, fflags: $fflags, data: $data, udata: $udata }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Kevent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Kevent",
                    fields =
                        listOf(
                            FieldSpec("ident", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("filter", 2L, 2L),
                            FieldSpec("flags", 2L, 2L),
                            FieldSpec("fflags", 4L, 4L),
                            FieldSpec("data", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("udata", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 4L,
                ),
                { addr ->
                    Kevent(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident")),
                        (PrimitiveLayouts.I16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ident"), value.ident)
                    (PrimitiveLayouts.I16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("filter"), value.filter)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags"), value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fflags"), value.fflags)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("data"), value.data)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("udata"), value.udata)
                },
            )

        public fun typeLayout(): StructTypeLayout<Kevent> = TYPE_LAYOUT

        public operator fun invoke(
            ident: UintptrT,
            filter: Short,
            flags: UShort,
            fflags: UInt,
            data: IntptrT,
            udata: MutPtr,
        ): Kevent =
            Kevent(
                ident = ident,
                filter = filter,
                flags = flags,
                fflags = fflags,
                data = data,
                udataCtorArg = udata,
            )
    }
}

public open class SemidDs(
    // Note the manpage shows different types than the system header.
    public var semPerm: IpcPerm,
    public var semBase: Int,
    public var semNsems: CUshort,
    public var semOtime: TimeT,
    public var semPad1: Int,
    public var semCtime: TimeT,
    public var semPad2: Int,
    public var semPad3: IntArray,
) {
    public open fun clone(): SemidDs = SemidDs(semPerm.clone(), semBase, semNsems, semOtime, semPad1, semCtime, semPad2, semPad3.copyOf())

    override fun toString(): String = "semid_ds { sem_perm: $semPerm, sem_base: $semBase, sem_nsems: $semNsems, sem_otime: $semOtime, sem_pad1: $semPad1, sem_ctime: $semCtime, sem_pad2: $semPad2, sem_pad3: ${semPad3.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemidDs",
                    fields =
                        listOf(
                            FieldSpec("semPerm", 24L, 4L),
                            FieldSpec("semBase", 4L, 4L),
                            FieldSpec("semNsems", 2L, 2L),
                            FieldSpec("semOtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("semPad1", 4L, 4L),
                            FieldSpec("semCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("semPad2", 4L, 4L),
                            FieldSpec("semPad3", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 4L,
                ),
                { addr ->
                    SemidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPad1")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPad2")),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPad3")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.semPerm)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.semBase)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 28L, value.semNsems)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime"), value.semOtime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPad1"), value.semPad1)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime"), value.semCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPad2"), value.semPad2)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPad3"), value.semPad3)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemidDs> = TYPE_LAYOUT
    }
}

public open class ShmidDs internal constructor(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmLpid: PidT,
    public var shmCpid: PidT,
    public var shmNattch: ShmattT,
    public var shmAtime: TimeT,
    // Note(macos): 64-bit wrong align => wrong offset
    public var shmDtime: TimeT,
    // Note(macos): 64-bit wrong align => wrong offset
    public var shmCtime: TimeT,
    shmInternalCtorArg: MutPtr,
) {
    // Note(macos): 64-bit wrong align => wrong offset
    // Note: 64-bit wrong align => wrong offset:
    public var shmInternal: MutPtr = shmInternalCtorArg
        internal set

    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmLpid, shmCpid, shmNattch, shmAtime, shmDtime, shmCtime, shmInternal)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_lpid: $shmLpid, shm_cpid: $shmCpid, shm_nattch: $shmNattch, shm_atime: $shmAtime, shm_dtime: $shmDtime, shm_ctime: $shmCtime, shm_internal: $shmInternal }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 24L, 4L),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmNattch", 2L, 2L),
                            FieldSpec("shmAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmDtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shmInternal", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 4L,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmInternal"), value.shmInternal)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT

        public operator fun invoke(
            shmPerm: IpcPerm,
            shmSegsz: SizeT,
            shmLpid: PidT,
            shmCpid: PidT,
            shmNattch: ShmattT,
            shmAtime: TimeT,
            shmDtime: TimeT,
            shmCtime: TimeT,
            shmInternal: MutPtr,
        ): ShmidDs =
            ShmidDs(
                shmPerm = shmPerm,
                shmSegsz = shmSegsz,
                shmLpid = shmLpid,
                shmCpid = shmCpid,
                shmNattch = shmNattch,
                shmAtime = shmAtime,
                shmDtime = shmDtime,
                shmCtime = shmCtime,
                shmInternalCtorArg = shmInternal,
            )
    }
}

public open class ProcThreadinfo(
    public var pthUserTime: ULong,
    public var pthSystemTime: ULong,
    public var pthCpuUsage: Int,
    public var pthPolicy: Int,
    public var pthRunState: Int,
    public var pthFlags: Int,
    public var pthSleepTime: Int,
    public var pthCurpri: Int,
    public var pthPriority: Int,
    public var pthMaxpriority: Int,
    public var pthName: MutableList<CChar>,
) {
    public open fun clone(): ProcThreadinfo = ProcThreadinfo(pthUserTime, pthSystemTime, pthCpuUsage, pthPolicy, pthRunState, pthFlags, pthSleepTime, pthCurpri, pthPriority, pthMaxpriority, pthName.toMutableList())

    override fun toString(): String = "proc_threadinfo { pth_user_time: $pthUserTime, pth_system_time: $pthSystemTime, pth_cpu_usage: $pthCpuUsage, pth_policy: $pthPolicy, pth_run_state: $pthRunState, pth_flags: $pthFlags, pth_sleep_time: $pthSleepTime, pth_curpri: $pthCurpri, pth_priority: $pthPriority, pth_maxpriority: $pthMaxpriority, pth_name: $pthName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcThreadinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcThreadinfo",
                    fields =
                        listOf(
                            FieldSpec("pthUserTime", 8L, 8L),
                            FieldSpec("pthSystemTime", 8L, 8L),
                            FieldSpec("pthCpuUsage", 4L, 4L),
                            FieldSpec("pthPolicy", 4L, 4L),
                            FieldSpec("pthRunState", 4L, 4L),
                            FieldSpec("pthFlags", 4L, 4L),
                            FieldSpec("pthSleepTime", 4L, 4L),
                            FieldSpec("pthCurpri", 4L, 4L),
                            FieldSpec("pthPriority", 4L, 4L),
                            FieldSpec("pthMaxpriority", 4L, 4L),
                            FieldSpec("pthName", ((MAXTHREADNAMESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcThreadinfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAXTHREADNAMESIZE.toIndex())).readNative(addr + 48L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.pthUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pthSystemTime)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pthCpuUsage)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.pthPolicy)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.pthRunState)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.pthFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.pthSleepTime)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.pthCurpri)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.pthPriority)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.pthMaxpriority)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAXTHREADNAMESIZE.toIndex())).writeNative(addr + 48L, value.pthName)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcThreadinfo> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fBsize: UInt,
    public var fIosize: Int,
    public var fBlocks: ULong,
    public var fBfree: ULong,
    public var fBavail: ULong,
    public var fFiles: ULong,
    public var fFfree: ULong,
    public var fFsid: FsidT,
    public var fOwner: UidT,
    public var fType: UInt,
    public var fFlags: UInt,
    public var fFssubtype: UInt,
    public var fFstypename: MutableList<CChar>,
    public var fMntonname: MutableList<CChar>,
    public var fMntfromname: MutableList<CChar>,
    public var fFlagsExt: UInt,
    public var fReserved: UIntArray,
) {
    public open fun clone(): Statfs = Statfs(fBsize, fIosize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFsid.clone(), fOwner, fType, fFlags, fFssubtype, fFstypename.toMutableList(), fMntonname.toMutableList(), fMntfromname.toMutableList(), fFlagsExt, fReserved.copyOf())

    override fun toString(): String = "statfs { f_bsize: $fBsize, f_iosize: $fIosize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_fsid: $fFsid, f_owner: $fOwner, f_type: $fType, f_flags: $fFlags, f_fssubtype: $fFssubtype, f_fstypename: $fFstypename, f_mntonname: $fMntonname, f_mntfromname: $fMntfromname, f_flags_ext: $fFlagsExt, f_reserved: ${fReserved.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", 4L, 4L),
                            FieldSpec("fIosize", 4L, 4L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fOwner", 4L, 4L),
                            FieldSpec("fType", 4L, 4L),
                            FieldSpec("fFlags", 4L, 4L),
                            FieldSpec("fFssubtype", 4L, 4L),
                            FieldSpec("fFstypename", 16L, 1L),
                            FieldSpec("fMntonname", 1024L, 1L),
                            FieldSpec("fMntfromname", 1024L, 1L),
                            FieldSpec("fFlagsExt", 4L, 4L),
                            FieldSpec("fReserved", 28L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFssubtype")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname")).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlagsExt")),
                        (PrimitiveArrayLayouts.uIntArray(7)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.fBsize)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.fIosize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFfree)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner"), value.fOwner)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fType"), value.fType)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFssubtype"), value.fFssubtype)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename"), value.fFstypename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname"), value.fMntonname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname"), value.fMntfromname)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlagsExt"), value.fFlagsExt)
                    (PrimitiveArrayLayouts.uIntArray(7)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved"), value.fReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dIno: ULong,
    public var dSeekoff: ULong,
    public var dReclen: UShort,
    public var dNamlen: UShort,
    public var dType: UByte,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dIno, dSeekoff, dReclen, dNamlen, dType, dName.toMutableList())

    override fun toString(): String = "dirent { d_ino: $dIno, d_seekoff: $dSeekoff, d_reclen: $dReclen, d_namlen: $dNamlen, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dSeekoff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dNamlen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 1024L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U8).readNative(addr + 20L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).readNative(addr + 21L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.dSeekoff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.dNamlen)
                    (PrimitiveLayouts.U8).writeNative(addr + 20L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 1024)).writeNative(addr + 21L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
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

public open class Utmpx(
    public var utUser: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utLine: MutableList<CChar>,
    public var utPid: PidT,
    public var utType: CShort,
    public var utTv: Timeval,
    public var utHost: MutableList<CChar>,
    public var utPad: UIntArray,
) {
    public open fun clone(): Utmpx = Utmpx(utUser.toMutableList(), utId.toMutableList(), utLine.toMutableList(), utPid, utType, utTv.clone(), utHost.toMutableList(), utPad.copyOf())

    override fun toString(): String = "utmpx { ut_user: $utUser, ut_id: $utId, ut_line: $utLine, ut_pid: $utPid, ut_type: $utType, ut_tv: $utTv, ut_host: $utHost, ut_pad: ${utPad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmpx> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmpx",
                    fields =
                        listOf(
                            FieldSpec("utUser", ((UTX_USERSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utId", ((UTX_IDSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utLine", ((UTX_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utHost", ((UTX_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utPad", 64L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmpx(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_USERSIZE.toIndex())).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_IDSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine")).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid")),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                        (PrimitiveArrayLayouts.uIntArray(16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad")),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_USERSIZE.toIndex())).writeNative(addr, value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_IDSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_LINESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utLine"), value.utLine)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPid"), value.utPid)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utType"), value.utType)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UTX_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (PrimitiveArrayLayouts.uIntArray(16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utPad"), value.utPad)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmpx> = TYPE_LAYOUT
    }
}

public open class Sigevent internal constructor(
    public var sigevNotify: CInt,
    public var sigevSigno: CInt,
    public var sigevValue: Sigval,
    unused1CtorArg: MutPtr,
    sigevNotifyAttributesCtorArg: MutPtr,
) {
    public var unused1: MutPtr = unused1CtorArg
        internal set

    // actually a function pointer
    public var sigevNotifyAttributes: MutPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevNotify, sigevSigno, sigevValue.clone(), unused1, sigevNotifyAttributes)

    override fun toString(): String = "sigevent { sigev_notify: $sigevNotify, sigev_signo: $sigevSigno, sigev_value: $sigevValue, __unused1: $unused1, sigev_notify_attributes: $sigevNotifyAttributes }"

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
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("sigevNotifyAttributes", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigevent(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (Sigval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyAttributes")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.sigevNotify)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.sigevSigno)
                    (Sigval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevValue"), value.sigevValue)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sigevNotifyAttributes"), value.sigevNotifyAttributes)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigevent> = TYPE_LAYOUT

        public operator fun invoke(
            sigevNotify: CInt,
            sigevSigno: CInt,
            sigevValue: Sigval,
            unused1: MutPtr,
            sigevNotifyAttributes: MutPtr,
        ): Sigevent =
            Sigevent(
                sigevNotify = sigevNotify,
                sigevSigno = sigevSigno,
                sigevValue = sigevValue,
                unused1CtorArg = unused1,
                sigevNotifyAttributesCtorArg = sigevNotifyAttributes,
            )
    }
}

public open class ProcessorCpuLoadInfo(
    public var cpuTicks: MutableList<CUint>,
) {
    public open fun clone(): ProcessorCpuLoadInfo = ProcessorCpuLoadInfo(cpuTicks.toMutableList())

    override fun toString(): String = "processor_cpu_load_info { cpu_ticks: $cpuTicks }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcessorCpuLoadInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcessorCpuLoadInfo",
                    fields =
                        listOf(
                            FieldSpec("cpuTicks", ((CPU_STATE_MAX.toUsize()).toLong() * (PrimitiveLayouts.C_UINT).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcessorCpuLoadInfo(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, (CPU_STATE_MAX.toUsize()).toIndex())).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, (CPU_STATE_MAX.toUsize()).toIndex())).writeNative(addr, value.cpuTicks)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcessorCpuLoadInfo> = TYPE_LAYOUT
    }
}

public open class ProcessorBasicInfo(
    public var cpuType: CpuTypeT,
    public var cpuSubtype: CpuSubtypeT,
    public var running: BooleanT,
    public var slotNum: CInt,
    public var isMaster: BooleanT,
) {
    public open fun clone(): ProcessorBasicInfo = ProcessorBasicInfo(cpuType, cpuSubtype, running, slotNum, isMaster)

    override fun toString(): String = "processor_basic_info { cpu_type: $cpuType, cpu_subtype: $cpuSubtype, running: $running, slot_num: $slotNum, is_master: $isMaster }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcessorBasicInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcessorBasicInfo",
                    fields =
                        listOf(
                            FieldSpec("cpuType", 4L, 4L),
                            FieldSpec("cpuSubtype", 4L, 4L),
                            FieldSpec("running", 4L, 4L),
                            FieldSpec("slotNum", 4L, 4L),
                            FieldSpec("isMaster", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcessorBasicInfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.cpuType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.cpuSubtype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.running)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.slotNum)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.isMaster)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcessorBasicInfo> = TYPE_LAYOUT
    }
}

public open class ProcessorSetBasicInfo(
    public var processorCount: CInt,
    public var defaultPolicy: CInt,
) {
    public open fun clone(): ProcessorSetBasicInfo = ProcessorSetBasicInfo(processorCount, defaultPolicy)

    override fun toString(): String = "processor_set_basic_info { processor_count: $processorCount, default_policy: $defaultPolicy }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcessorSetBasicInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcessorSetBasicInfo",
                    fields =
                        listOf(
                            FieldSpec("processorCount", 4L, 4L),
                            FieldSpec("defaultPolicy", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcessorSetBasicInfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.processorCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.defaultPolicy)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcessorSetBasicInfo> = TYPE_LAYOUT
    }
}

public open class ProcessorSetLoadInfo(
    public var taskCount: CInt,
    public var threadCount: CInt,
    public var loadAverage: IntegerT,
    public var machFactor: IntegerT,
) {
    public open fun clone(): ProcessorSetLoadInfo = ProcessorSetLoadInfo(taskCount, threadCount, loadAverage, machFactor)

    override fun toString(): String = "processor_set_load_info { task_count: $taskCount, thread_count: $threadCount, load_average: $loadAverage, mach_factor: $machFactor }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ProcessorSetLoadInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ProcessorSetLoadInfo",
                    fields =
                        listOf(
                            FieldSpec("taskCount", 4L, 4L),
                            FieldSpec("threadCount", 4L, 4L),
                            FieldSpec("loadAverage", 4L, 4L),
                            FieldSpec("machFactor", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ProcessorSetLoadInfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.taskCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.threadCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.loadAverage)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.machFactor)
                },
            )

        public fun typeLayout(): StructTypeLayout<ProcessorSetLoadInfo> = TYPE_LAYOUT
    }
}

public open class TimeValueT(
    public var seconds: IntegerT,
    public var microseconds: IntegerT,
) {
    public open fun clone(): TimeValueT = TimeValueT(seconds, microseconds)

    override fun toString(): String = "time_value_t { seconds: $seconds, microseconds: $microseconds }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TimeValueT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TimeValueT",
                    fields =
                        listOf(
                            FieldSpec("seconds", 4L, 4L),
                            FieldSpec("microseconds", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TimeValueT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.seconds)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.microseconds)
                },
            )

        public fun typeLayout(): StructTypeLayout<TimeValueT> = TYPE_LAYOUT
    }
}

public open class ThreadBasicInfo(
    public var userTime: TimeValueT,
    public var systemTime: TimeValueT,
    public var cpuUsage: IntegerT,
    public var policy: PolicyT,
    public var runState: IntegerT,
    public var flags: IntegerT,
    public var suspendCount: IntegerT,
    public var sleepTime: IntegerT,
) {
    public open fun clone(): ThreadBasicInfo = ThreadBasicInfo(userTime.clone(), systemTime.clone(), cpuUsage, policy, runState, flags, suspendCount, sleepTime)

    override fun toString(): String = "thread_basic_info { user_time: $userTime, system_time: $systemTime, cpu_usage: $cpuUsage, policy: $policy, run_state: $runState, flags: $flags, suspend_count: $suspendCount, sleep_time: $sleepTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadBasicInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadBasicInfo",
                    fields =
                        listOf(
                            FieldSpec("userTime", 8L, 4L),
                            FieldSpec("systemTime", 8L, 4L),
                            FieldSpec("cpuUsage", 4L, 4L),
                            FieldSpec("policy", 4L, 4L),
                            FieldSpec("runState", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("suspendCount", 4L, 4L),
                            FieldSpec("sleepTime", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadBasicInfo(
                        (TimeValueT.typeLayout()).readNative(addr),
                        (TimeValueT.typeLayout()).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (TimeValueT.typeLayout()).writeNative(addr, value.userTime)
                    (TimeValueT.typeLayout()).writeNative(addr + 8L, value.systemTime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.cpuUsage)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.policy)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.runState)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.flags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.suspendCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 36L, value.sleepTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadBasicInfo> = TYPE_LAYOUT
    }
}

public open class ThreadIdentifierInfo(
    public var threadId: ULong,
    public var threadHandle: ULong,
    public var dispatchQaddr: ULong,
) {
    public open fun clone(): ThreadIdentifierInfo = ThreadIdentifierInfo(threadId, threadHandle, dispatchQaddr)

    override fun toString(): String = "thread_identifier_info { thread_id: $threadId, thread_handle: $threadHandle, dispatch_qaddr: $dispatchQaddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadIdentifierInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadIdentifierInfo",
                    fields =
                        listOf(
                            FieldSpec("threadId", 8L, 8L),
                            FieldSpec("threadHandle", 8L, 8L),
                            FieldSpec("dispatchQaddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadIdentifierInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.threadId)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.threadHandle)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.dispatchQaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadIdentifierInfo> = TYPE_LAYOUT
    }
}

public open class ThreadExtendedInfo(
    public var pthUserTime: ULong,
    public var pthSystemTime: ULong,
    public var pthCpuUsage: Int,
    public var pthPolicy: Int,
    public var pthRunState: Int,
    public var pthFlags: Int,
    public var pthSleepTime: Int,
    public var pthCurpri: Int,
    public var pthPriority: Int,
    public var pthMaxpriority: Int,
    public var pthName: MutableList<CChar>,
) {
    public open fun clone(): ThreadExtendedInfo = ThreadExtendedInfo(pthUserTime, pthSystemTime, pthCpuUsage, pthPolicy, pthRunState, pthFlags, pthSleepTime, pthCurpri, pthPriority, pthMaxpriority, pthName.toMutableList())

    override fun toString(): String = "thread_extended_info { pth_user_time: $pthUserTime, pth_system_time: $pthSystemTime, pth_cpu_usage: $pthCpuUsage, pth_policy: $pthPolicy, pth_run_state: $pthRunState, pth_flags: $pthFlags, pth_sleep_time: $pthSleepTime, pth_curpri: $pthCurpri, pth_priority: $pthPriority, pth_maxpriority: $pthMaxpriority, pth_name: $pthName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadExtendedInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadExtendedInfo",
                    fields =
                        listOf(
                            FieldSpec("pthUserTime", 8L, 8L),
                            FieldSpec("pthSystemTime", 8L, 8L),
                            FieldSpec("pthCpuUsage", 4L, 4L),
                            FieldSpec("pthPolicy", 4L, 4L),
                            FieldSpec("pthRunState", 4L, 4L),
                            FieldSpec("pthFlags", 4L, 4L),
                            FieldSpec("pthSleepTime", 4L, 4L),
                            FieldSpec("pthCurpri", 4L, 4L),
                            FieldSpec("pthPriority", 4L, 4L),
                            FieldSpec("pthMaxpriority", 4L, 4L),
                            FieldSpec("pthName", ((MAXTHREADNAMESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadExtendedInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAXTHREADNAMESIZE.toIndex())).readNative(addr + 48L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.pthUserTime)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pthSystemTime)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pthCpuUsage)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.pthPolicy)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.pthRunState)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.pthFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.pthSleepTime)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.pthCurpri)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.pthPriority)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.pthMaxpriority)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, MAXTHREADNAMESIZE.toIndex())).writeNative(addr + 48L, value.pthName)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadExtendedInfo> = TYPE_LAYOUT
    }
}

public open class IfData64(
    public var ifiType: CUchar,
    public var ifiTypelen: CUchar,
    public var ifiPhysical: CUchar,
    public var ifiAddrlen: CUchar,
    public var ifiHdrlen: CUchar,
    public var ifiRecvquota: CUchar,
    public var ifiXmitquota: CUchar,
    public var ifiUnused1: CUchar,
    public var ifiMtu: UInt,
    public var ifiMetric: UInt,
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
    public var ifiRecvtiming: UInt,
    public var ifiXmittiming: UInt,
    public var ifiLastchange: Timeval32,
) {
    public open fun clone(): IfData64 = IfData64(ifiType, ifiTypelen, ifiPhysical, ifiAddrlen, ifiHdrlen, ifiRecvquota, ifiXmitquota, ifiUnused1, ifiMtu, ifiMetric, ifiBaudrate, ifiIpackets, ifiIerrors, ifiOpackets, ifiOerrors, ifiCollisions, ifiIbytes, ifiObytes, ifiImcasts, ifiOmcasts, ifiIqdrops, ifiNoproto, ifiRecvtiming, ifiXmittiming, ifiLastchange.clone())

    override fun toString(): String = "if_data64 { ifi_type: $ifiType, ifi_typelen: $ifiTypelen, ifi_physical: $ifiPhysical, ifi_addrlen: $ifiAddrlen, ifi_hdrlen: $ifiHdrlen, ifi_recvquota: $ifiRecvquota, ifi_xmitquota: $ifiXmitquota, ifi_unused1: $ifiUnused1, ifi_mtu: $ifiMtu, ifi_metric: $ifiMetric, ifi_baudrate: $ifiBaudrate, ifi_ipackets: $ifiIpackets, ifi_ierrors: $ifiIerrors, ifi_opackets: $ifiOpackets, ifi_oerrors: $ifiOerrors, ifi_collisions: $ifiCollisions, ifi_ibytes: $ifiIbytes, ifi_obytes: $ifiObytes, ifi_imcasts: $ifiImcasts, ifi_omcasts: $ifiOmcasts, ifi_iqdrops: $ifiIqdrops, ifi_noproto: $ifiNoproto, ifi_recvtiming: $ifiRecvtiming, ifi_xmittiming: $ifiXmittiming, ifi_lastchange: $ifiLastchange }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfData64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfData64",
                    fields =
                        listOf(
                            FieldSpec("ifiType", 1L, 1L),
                            FieldSpec("ifiTypelen", 1L, 1L),
                            FieldSpec("ifiPhysical", 1L, 1L),
                            FieldSpec("ifiAddrlen", 1L, 1L),
                            FieldSpec("ifiHdrlen", 1L, 1L),
                            FieldSpec("ifiRecvquota", 1L, 1L),
                            FieldSpec("ifiXmitquota", 1L, 1L),
                            FieldSpec("ifiUnused1", 1L, 1L),
                            FieldSpec("ifiMtu", 4L, 4L),
                            FieldSpec("ifiMetric", 4L, 4L),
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
                            FieldSpec("ifiRecvtiming", 4L, 4L),
                            FieldSpec("ifiXmittiming", 4L, 4L),
                            FieldSpec("ifiLastchange", Timeval32.typeLayout().sizeBytes, Timeval32.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 4L,
                ),
                { addr ->
                    IfData64(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 6L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 7L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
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
                        (PrimitiveLayouts.U32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (Timeval32.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.ifiType)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.ifiTypelen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifiPhysical)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifiAddrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.ifiHdrlen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.ifiRecvquota)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 6L, value.ifiXmitquota)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 7L, value.ifiUnused1)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.ifiMtu)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.ifiMetric)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ifiBaudrate)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ifiIpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ifiIerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.ifiOpackets)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ifiOerrors)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.ifiCollisions)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.ifiIbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.ifiObytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.ifiImcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ifiOmcasts)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.ifiIqdrops)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.ifiNoproto)
                    (PrimitiveLayouts.U32).writeNative(addr + 112L, value.ifiRecvtiming)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.ifiXmittiming)
                    (Timeval32.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifiLastchange"), value.ifiLastchange)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfData64> = TYPE_LAYOUT
    }
}

public open class IfMsghdr2(
    public var ifmMsglen: CUshort,
    public var ifmVersion: CUchar,
    public var ifmType: CUchar,
    public var ifmAddrs: CInt,
    public var ifmFlags: CInt,
    public var ifmIndex: CUshort,
    public var ifmSndLen: CInt,
    public var ifmSndMaxlen: CInt,
    public var ifmSndDrops: CInt,
    public var ifmTimer: CInt,
    public var ifmData: IfData64,
) {
    public open fun clone(): IfMsghdr2 = IfMsghdr2(ifmMsglen, ifmVersion, ifmType, ifmAddrs, ifmFlags, ifmIndex, ifmSndLen, ifmSndMaxlen, ifmSndDrops, ifmTimer, ifmData.clone())

    override fun toString(): String = "if_msghdr2 { ifm_msglen: $ifmMsglen, ifm_version: $ifmVersion, ifm_type: $ifmType, ifm_addrs: $ifmAddrs, ifm_flags: $ifmFlags, ifm_index: $ifmIndex, ifm_snd_len: $ifmSndLen, ifm_snd_maxlen: $ifmSndMaxlen, ifm_snd_drops: $ifmSndDrops, ifm_timer: $ifmTimer, ifm_data: $ifmData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfMsghdr2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfMsghdr2",
                    fields =
                        listOf(
                            FieldSpec("ifmMsglen", 2L, 2L),
                            FieldSpec("ifmVersion", 1L, 1L),
                            FieldSpec("ifmType", 1L, 1L),
                            FieldSpec("ifmAddrs", 4L, 4L),
                            FieldSpec("ifmFlags", 4L, 4L),
                            FieldSpec("ifmIndex", 2L, 2L),
                            FieldSpec("ifmSndLen", 4L, 4L),
                            FieldSpec("ifmSndMaxlen", 4L, 4L),
                            FieldSpec("ifmSndDrops", 4L, 4L),
                            FieldSpec("ifmTimer", 4L, 4L),
                            FieldSpec("ifmData", IfData64.typeLayout().sizeBytes, IfData64.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 4L,
                ),
                { addr ->
                    IfMsghdr2(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 3L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (IfData64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.ifmMsglen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 2L, value.ifmVersion)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 3L, value.ifmType)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifmAddrs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifmFlags)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.ifmIndex)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.ifmSndLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.ifmSndMaxlen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.ifmSndDrops)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.ifmTimer)
                    (IfData64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ifmData"), value.ifmData)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfMsghdr2> = TYPE_LAYOUT
    }
}

public open class VmStatistics64(
    public var freeCount: NaturalT,
    public var activeCount: NaturalT,
    public var inactiveCount: NaturalT,
    public var wireCount: NaturalT,
    public var zeroFillCount: ULong,
    public var reactivations: ULong,
    public var pageins: ULong,
    public var pageouts: ULong,
    public var faults: ULong,
    public var cowFaults: ULong,
    public var lookups: ULong,
    public var hits: ULong,
    public var purges: ULong,
    public var purgeableCount: NaturalT,
    public var speculativeCount: NaturalT,
    public var decompressions: ULong,
    public var compressions: ULong,
    public var swapins: ULong,
    public var swapouts: ULong,
    public var compressorPageCount: NaturalT,
    public var throttledCount: NaturalT,
    public var externalPageCount: NaturalT,
    public var internalPageCount: NaturalT,
    public var totalUncompressedPagesInCompressor: ULong,
) {
    public open fun clone(): VmStatistics64 = VmStatistics64(freeCount, activeCount, inactiveCount, wireCount, zeroFillCount, reactivations, pageins, pageouts, faults, cowFaults, lookups, hits, purges, purgeableCount, speculativeCount, decompressions, compressions, swapins, swapouts, compressorPageCount, throttledCount, externalPageCount, internalPageCount, totalUncompressedPagesInCompressor)

    override fun toString(): String = "vm_statistics64 { free_count: $freeCount, active_count: $activeCount, inactive_count: $inactiveCount, wire_count: $wireCount, zero_fill_count: $zeroFillCount, reactivations: $reactivations, pageins: $pageins, pageouts: $pageouts, faults: $faults, cow_faults: $cowFaults, lookups: $lookups, hits: $hits, purges: $purges, purgeable_count: $purgeableCount, speculative_count: $speculativeCount, decompressions: $decompressions, compressions: $compressions, swapins: $swapins, swapouts: $swapouts, compressor_page_count: $compressorPageCount, throttled_count: $throttledCount, external_page_count: $externalPageCount, internal_page_count: $internalPageCount, total_uncompressed_pages_in_compressor: $totalUncompressedPagesInCompressor }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<VmStatistics64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "VmStatistics64",
                    fields =
                        listOf(
                            FieldSpec("freeCount", 4L, 4L),
                            FieldSpec("activeCount", 4L, 4L),
                            FieldSpec("inactiveCount", 4L, 4L),
                            FieldSpec("wireCount", 4L, 4L),
                            FieldSpec("zeroFillCount", 8L, 8L),
                            FieldSpec("reactivations", 8L, 8L),
                            FieldSpec("pageins", 8L, 8L),
                            FieldSpec("pageouts", 8L, 8L),
                            FieldSpec("faults", 8L, 8L),
                            FieldSpec("cowFaults", 8L, 8L),
                            FieldSpec("lookups", 8L, 8L),
                            FieldSpec("hits", 8L, 8L),
                            FieldSpec("purges", 8L, 8L),
                            FieldSpec("purgeableCount", 4L, 4L),
                            FieldSpec("speculativeCount", 4L, 4L),
                            FieldSpec("decompressions", 8L, 8L),
                            FieldSpec("compressions", 8L, 8L),
                            FieldSpec("swapins", 8L, 8L),
                            FieldSpec("swapouts", 8L, 8L),
                            FieldSpec("compressorPageCount", 4L, 4L),
                            FieldSpec("throttledCount", 4L, 4L),
                            FieldSpec("externalPageCount", 4L, 4L),
                            FieldSpec("internalPageCount", 4L, 4L),
                            FieldSpec("totalUncompressedPagesInCompressor", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 8L,
                ),
                { addr ->
                    VmStatistics64(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U32).readNative(addr + 128L),
                        (PrimitiveLayouts.U32).readNative(addr + 132L),
                        (PrimitiveLayouts.U32).readNative(addr + 136L),
                        (PrimitiveLayouts.U32).readNative(addr + 140L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.freeCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.activeCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.inactiveCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.wireCount)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.zeroFillCount)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.reactivations)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.pageins)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pageouts)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.faults)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.cowFaults)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.lookups)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.hits)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.purges)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.purgeableCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.speculativeCount)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.decompressions)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.compressions)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.swapins)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.swapouts)
                    (PrimitiveLayouts.U32).writeNative(addr + 128L, value.compressorPageCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 132L, value.throttledCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 136L, value.externalPageCount)
                    (PrimitiveLayouts.U32).writeNative(addr + 140L, value.internalPageCount)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.totalUncompressedPagesInCompressor)
                },
            )

        public fun typeLayout(): StructTypeLayout<VmStatistics64> = TYPE_LAYOUT
    }
}

public open class MachTaskBasicInfo(
    public var virtualSize: MachVmSizeT,
    public var residentSize: MachVmSizeT,
    public var residentSizeMax: MachVmSizeT,
    public var userTime: TimeValueT,
    public var systemTime: TimeValueT,
    public var policy: PolicyT,
    public var suspendCount: IntegerT,
) {
    public open fun clone(): MachTaskBasicInfo = MachTaskBasicInfo(virtualSize, residentSize, residentSizeMax, userTime.clone(), systemTime.clone(), policy, suspendCount)

    override fun toString(): String = "mach_task_basic_info { virtual_size: $virtualSize, resident_size: $residentSize, resident_size_max: $residentSizeMax, user_time: $userTime, system_time: $systemTime, policy: $policy, suspend_count: $suspendCount }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MachTaskBasicInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MachTaskBasicInfo",
                    fields =
                        listOf(
                            FieldSpec("virtualSize", 8L, 8L),
                            FieldSpec("residentSize", 8L, 8L),
                            FieldSpec("residentSizeMax", 8L, 8L),
                            FieldSpec("userTime", 8L, 4L),
                            FieldSpec("systemTime", 8L, 4L),
                            FieldSpec("policy", 4L, 4L),
                            FieldSpec("suspendCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 4L,
                ),
                { addr ->
                    MachTaskBasicInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (TimeValueT.typeLayout()).readNative(addr + 24L),
                        (TimeValueT.typeLayout()).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.virtualSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.residentSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.residentSizeMax)
                    (TimeValueT.typeLayout()).writeNative(addr + 24L, value.userTime)
                    (TimeValueT.typeLayout()).writeNative(addr + 32L, value.systemTime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 40L, value.policy)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.suspendCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<MachTaskBasicInfo> = TYPE_LAYOUT
    }
}

public open class Log2phys(
    public var l2pFlags: CUint,
    public var l2pContigbytes: OffT,
    public var l2pDevoffset: OffT,
) {
    public open fun clone(): Log2phys = Log2phys(l2pFlags, l2pContigbytes, l2pDevoffset)

    override fun toString(): String = "log2phys { l2p_flags: $l2pFlags, l2p_contigbytes: $l2pContigbytes, l2p_devoffset: $l2pDevoffset }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Log2phys> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Log2phys",
                    fields =
                        listOf(
                            FieldSpec("l2pFlags", 4L, 4L),
                            FieldSpec("l2pContigbytes", 8L, 8L),
                            FieldSpec("l2pDevoffset", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 4L,
                ),
                { addr ->
                    Log2phys(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.l2pFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 4L, value.l2pContigbytes)
                    (PrimitiveLayouts.I64).writeNative(addr + 12L, value.l2pDevoffset)
                },
            )

        public fun typeLayout(): StructTypeLayout<Log2phys> = TYPE_LAYOUT
    }
}

public open class OsUnfairLockS(
    public var osUnfairLockOpaque: UInt,
) {
    public open fun clone(): OsUnfairLockS = OsUnfairLockS(osUnfairLockOpaque)

    override fun toString(): String = "os_unfair_lock_s { _os_unfair_lock_opaque: $osUnfairLockOpaque }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<OsUnfairLockS> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "OsUnfairLockS",
                    fields =
                        listOf(
                            FieldSpec("osUnfairLockOpaque", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    OsUnfairLockS(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.osUnfairLockOpaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<OsUnfairLockS> = TYPE_LAYOUT
    }
}

public open class SockaddrVm(
    public var svmLen: CUchar,
    public var svmFamily: SaFamilyT,
    public var svmReserved1: CUshort,
    public var svmPort: CUint,
    public var svmCid: CUint,
) {
    public open fun clone(): SockaddrVm = SockaddrVm(svmLen, svmFamily, svmReserved1, svmPort, svmCid)

    override fun toString(): String = "sockaddr_vm { svm_len: $svmLen, svm_family: $svmFamily, svm_reserved1: $svmReserved1, svm_port: $svmPort, svm_cid: $svmCid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrVm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrVm",
                    fields =
                        listOf(
                            FieldSpec("svmLen", 1L, 1L),
                            FieldSpec("svmFamily", 1L, 1L),
                            FieldSpec("svmReserved1", 2L, 2L),
                            FieldSpec("svmPort", 4L, 4L),
                            FieldSpec("svmCid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    SockaddrVm(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.svmLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.svmFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.svmReserved1)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.svmPort)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.svmCid)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrVm> = TYPE_LAYOUT
    }
}

public open class Ifdevmtu(
    public var ifdmCurrent: CInt,
    public var ifdmMin: CInt,
    public var ifdmMax: CInt,
) {
    public open fun clone(): Ifdevmtu = Ifdevmtu(ifdmCurrent, ifdmMin, ifdmMax)

    override fun toString(): String = "ifdevmtu { ifdm_current: $ifdmCurrent, ifdm_min: $ifdmMin, ifdm_max: $ifdmMax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ifdevmtu> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ifdevmtu",
                    fields =
                        listOf(
                            FieldSpec("ifdmCurrent", 4L, 4L),
                            FieldSpec("ifdmMin", 4L, 4L),
                            FieldSpec("ifdmMax", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ifdevmtu(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.ifdmCurrent)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ifdmMin)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ifdmMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ifdevmtu> = TYPE_LAYOUT
    }
}

public open class Ifkpi(
    public var ifkModuleId: CUint,
    public var ifkType: CUint,
    public var ifkData: CAnonymousIfkData,
) {
    public open fun clone(): Ifkpi = Ifkpi(ifkModuleId, ifkType, ifkData)

    override fun toString(): String = "ifkpi { ifk_module_id: $ifkModuleId, ifk_type: $ifkType, ifk_data: $ifkData }"

    public companion object
}

public open class Ifreq(
    public var ifrName: MutableList<CChar>,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName.toMutableList(), ifrIfru)

    override fun toString(): String = "ifreq { ifr_name: $ifrName, ifr_ifru: $ifrIfru }"

    public companion object
}

public open class In6Ifreq(
    public var ifrName: MutableList<CChar>,
    public var ifrIfru: CAnonymousIfrIfru6,
) {
    public open fun clone(): In6Ifreq = In6Ifreq(ifrName.toMutableList(), ifrIfru)

    override fun toString(): String = "in6_ifreq { ifr_name: $ifrName, ifr_ifru: $ifrIfru }"

    public companion object
}

public open class Ifconf(
    public var ifcLen: CInt,
    public var ifcIfcu: CAnonymousIfcIfcu,
) {
    public open fun clone(): Ifconf = Ifconf(ifcLen, ifcIfcu)

    override fun toString(): String = "ifconf { ifc_len: $ifcLen, ifc_ifcu: $ifcIfcu }"

    public open fun eq(other: Ifconf): Boolean {
        val lenPtr1 = addrOf(this.ifcLen)
        val lenPtr2 = addrOf(other.ifcLen)
        val ifcuPtr1 = addrOf(this.ifcIfcu)
        val ifcuPtr2 = addrOf(other.ifcIfcu)
        // SAFETY: `ifconf` implements `Copy` so the reads are valid
        val len1 = lenPtr1.readUnaligned(PrimitiveLayouts.C_INT)
        val len2 = lenPtr2.readUnaligned(PrimitiveLayouts.C_INT)
        val ifcu1 = ifcuPtr1.readUnaligned(NativeHandleTypeLayout<CAnonymousIfcIfcu>())
        val ifcu2 = ifcuPtr2.readUnaligned(NativeHandleTypeLayout<CAnonymousIfcIfcu>())
        return len1 == len2 && ifcu1 == ifcu2
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Ifconf -> this.eq(other)
            else -> false
        }

    public companion object
}

public class CAnonymousIfkData internal constructor(
    ifkPtrCtorArg: MutPtr?,
    public var ifkValue: CInt?,
) {
    public var ifkPtr: MutPtr? = ifkPtrCtorArg
        internal set

    public constructor() : this(
        ifkPtrCtorArg = null,
        ifkValue = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifk_data").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousIfkData): Boolean = (((this.ifkPtr)?.rawAddress ?: 0L).toULong() == ((other.ifkPtr)?.rawAddress ?: 0L).toULong()) && this.ifkValue == other.ifkValue

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.ifkPtr!!).hashCode()
            state = 31 * state + (this.ifkValue!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfkData -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            ifkPtr: MutPtr? = null,
            ifkValue: CInt? = null,
        ): CAnonymousIfkData =
            CAnonymousIfkData(
                ifkPtrCtorArg = ifkPtr,
                ifkValue = ifkValue,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfkData> =
            object : TypeLayout<CAnonymousIfkData> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.C_INT).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfkData =
                    CAnonymousIfkData((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfkData) {
                    value.ifkPtr?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifkValue?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                }
            }
    }
}

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var ifruFlags: CShort?,
    public var ifruMetrics: CInt?,
    public var ifruMtu: CInt?,
    public var ifruPhys: CInt?,
    public var ifruMedia: CInt?,
    public var ifruIntval: CInt?,
    ifruDataCtorArg: MutPtr?,
    public var ifruDevmtu: Ifdevmtu?,
    public var ifruKpi: Ifkpi?,
    public var ifruWakeFlags: UInt?,
    public var ifruRouteRefcnt: UInt?,
    public var ifruCap: MutableList<CInt>?,
    public var ifruFunctionalType: UInt?,
) {
    public var ifruData: MutPtr? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruDstaddr = null,
        ifruBroadaddr = null,
        ifruFlags = null,
        ifruMetrics = null,
        ifruMtu = null,
        ifruPhys = null,
        ifruMedia = null,
        ifruIntval = null,
        ifruDataCtorArg = null,
        ifruDevmtu = null,
        ifruKpi = null,
        ifruWakeFlags = null,
        ifruRouteRefcnt = null,
        ifruCap = null,
        ifruFunctionalType = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifr_ifru").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousIfrIfru): Boolean = this.ifruAddr == other.ifruAddr && this.ifruDstaddr == other.ifruDstaddr && this.ifruBroadaddr == other.ifruBroadaddr && this.ifruFlags == other.ifruFlags && this.ifruMetrics == other.ifruMetrics && this.ifruMtu == other.ifruMtu && this.ifruPhys == other.ifruPhys && this.ifruMedia == other.ifruMedia && this.ifruIntval == other.ifruIntval && (((this.ifruData)?.rawAddress ?: 0L).toULong() == ((other.ifruData)?.rawAddress ?: 0L).toULong()) && this.ifruDevmtu == other.ifruDevmtu && this.ifruKpi == other.ifruKpi && this.ifruWakeFlags == other.ifruWakeFlags && this.ifruRouteRefcnt == other.ifruRouteRefcnt && (this.ifruCap!!.zip(other.ifruCap!!)).all({ (a, b) -> a == b }) && this.ifruFunctionalType == other.ifruFunctionalType

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.ifruAddr!!).hashCode()
            state = 31 * state + (this.ifruDstaddr!!).hashCode()
            state = 31 * state + (this.ifruBroadaddr!!).hashCode()
            state = 31 * state + (this.ifruFlags!!).hashCode()
            state = 31 * state + (this.ifruMetrics!!).hashCode()
            state = 31 * state + (this.ifruMtu!!).hashCode()
            state = 31 * state + (this.ifruPhys!!).hashCode()
            state = 31 * state + (this.ifruMedia!!).hashCode()
            state = 31 * state + (this.ifruIntval!!).hashCode()
            state = 31 * state + (this.ifruData!!).hashCode()
            state = 31 * state + (this.ifruDevmtu!!).hashCode()
            state = 31 * state + (this.ifruKpi!!).hashCode()
            state = 31 * state + (this.ifruWakeFlags!!).hashCode()
            state = 31 * state + (this.ifruRouteRefcnt!!).hashCode()
            state = 31 * state + (this.ifruCap!!).hashCode()
            state = 31 * state + (this.ifruFunctionalType!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfrIfru -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            ifruAddr: Sockaddr? = null,
            ifruDstaddr: Sockaddr? = null,
            ifruBroadaddr: Sockaddr? = null,
            ifruFlags: CShort? = null,
            ifruMetrics: CInt? = null,
            ifruMtu: CInt? = null,
            ifruPhys: CInt? = null,
            ifruMedia: CInt? = null,
            ifruIntval: CInt? = null,
            ifruData: MutPtr? = null,
            ifruDevmtu: Ifdevmtu? = null,
            ifruKpi: Ifkpi? = null,
            ifruWakeFlags: UInt? = null,
            ifruRouteRefcnt: UInt? = null,
            ifruCap: MutableList<CInt>? = null,
            ifruFunctionalType: UInt? = null,
        ): CAnonymousIfrIfru =
            CAnonymousIfrIfru(
                ifruAddr = ifruAddr,
                ifruDstaddr = ifruDstaddr,
                ifruBroadaddr = ifruBroadaddr,
                ifruFlags = ifruFlags,
                ifruMetrics = ifruMetrics,
                ifruMtu = ifruMtu,
                ifruPhys = ifruPhys,
                ifruMedia = ifruMedia,
                ifruIntval = ifruIntval,
                ifruDataCtorArg = ifruData,
                ifruDevmtu = ifruDevmtu,
                ifruKpi = ifruKpi,
                ifruWakeFlags = ifruWakeFlags,
                ifruRouteRefcnt = ifruRouteRefcnt,
                ifruCap = ifruCap,
                ifruFunctionalType = ifruFunctionalType,
            )
    }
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

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifc_ifcu").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousIfcIfcu): Boolean = (((this.ifcuBuf)?.rawAddress ?: 0L).toULong() == ((other.ifcuBuf)?.rawAddress ?: 0L).toULong()) && (((this.ifcuReq)?.rawAddress ?: 0L).toULong() == ((other.ifcuReq)?.rawAddress ?: 0L).toULong())

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.ifcuBuf!!).hashCode()
        state = 31 * state + (this.ifcuReq!!).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfcIfcu -> this.eq(other)
            else -> false
        }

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

public class CAnonymousIfrIfru6 internal constructor(
    public var ifruAddr: SockaddrIn6?,
    public var ifruDstaddr: SockaddrIn6?,
    public var ifruFlags: CInt?,
    public var ifruFlags6: CInt?,
    public var ifruMetrics: CInt?,
    public var ifruIntval: CInt?,
    ifruDataCtorArg: MutPtr?,
    public var ifruLifetime: In6Addrlifetime?,
    public var ifruStat: In6Ifstat?,
    public var ifruIcmp6stat: Icmp6Ifstat?,
    public var ifruScopeId: UIntArray?,
) {
    public var ifruData: MutPtr? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruDstaddr = null,
        ifruFlags = null,
        ifruFlags6 = null,
        ifruMetrics = null,
        ifruIntval = null,
        ifruDataCtorArg = null,
        ifruLifetime = null,
        ifruStat = null,
        ifruIcmp6stat = null,
        ifruScopeId = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifr_ifru6").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: CAnonymousIfrIfru6): Boolean = this.ifruAddr == other.ifruAddr && this.ifruDstaddr == other.ifruDstaddr && this.ifruFlags == other.ifruFlags && this.ifruFlags6 == other.ifruFlags6 && this.ifruMetrics == other.ifruMetrics && this.ifruIntval == other.ifruIntval && (((this.ifruData)?.rawAddress ?: 0L).toULong() == ((other.ifruData)?.rawAddress ?: 0L).toULong()) && (this.ifruScopeId!!.zip(other.ifruScopeId!!)).all({ (a, b) -> a == b })

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.ifruAddr!!).hashCode()
            state = 31 * state + (this.ifruDstaddr!!).hashCode()
            state = 31 * state + (this.ifruFlags!!).hashCode()
            state = 31 * state + (this.ifruFlags6!!).hashCode()
            state = 31 * state + (this.ifruMetrics!!).hashCode()
            state = 31 * state + (this.ifruIntval!!).hashCode()
            state = 31 * state + (this.ifruData!!).hashCode()
            state = 31 * state + (this.ifruScopeId!!).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousIfrIfru6 -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            ifruAddr: SockaddrIn6? = null,
            ifruDstaddr: SockaddrIn6? = null,
            ifruFlags: CInt? = null,
            ifruFlags6: CInt? = null,
            ifruMetrics: CInt? = null,
            ifruIntval: CInt? = null,
            ifruData: MutPtr? = null,
            ifruLifetime: In6Addrlifetime? = null,
            ifruStat: In6Ifstat? = null,
            ifruIcmp6stat: Icmp6Ifstat? = null,
            ifruScopeId: UIntArray? = null,
        ): CAnonymousIfrIfru6 =
            CAnonymousIfrIfru6(
                ifruAddr = ifruAddr,
                ifruDstaddr = ifruDstaddr,
                ifruFlags = ifruFlags,
                ifruFlags6 = ifruFlags6,
                ifruMetrics = ifruMetrics,
                ifruIntval = ifruIntval,
                ifruDataCtorArg = ifruData,
                ifruLifetime = ifruLifetime,
                ifruStat = ifruStat,
                ifruIcmp6stat = ifruIcmp6stat,
                ifruScopeId = ifruScopeId,
            )
    }
}

public class Semun internal constructor(
    public var value: CInt?,
    bufCtorArg: MutPtr?,
    arrayCtorArg: MutPtr?,
) {
    public var buf: MutPtr? = bufCtorArg
        internal set

    public var array: MutPtr? = arrayCtorArg
        internal set

    public constructor() : this(
        value = null,
        bufCtorArg = null,
        arrayCtorArg = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "semun").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: Semun): Boolean = this.value == other.value

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.value!!).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Semun -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            value: CInt? = null,
            buf: MutPtr? = null,
            array: MutPtr? = null,
        ): Semun =
            Semun(
                value = value,
                bufCtorArg = buf,
                arrayCtorArg = array,
            )

        public fun typeLayout(): TypeLayout<Semun> =
            object : TypeLayout<Semun> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Semun =
                    Semun((PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: Semun) {
                    value.value?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.buf?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.array?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}
