// port-lint: source hermit.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.hermit

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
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

// Hermit C type definitions

public typealias IntmaxT = Long

public typealias UintmaxT = ULong

public typealias IntptrT = Isize

public typealias UintptrT = Usize

public typealias SizeT = Usize

public typealias SsizeT = Isize

public typealias PtrdiffT = Isize

public typealias ClockidT = Int

public typealias InAddrT = UInt

public typealias InPortT = UShort

public typealias ModeT = UInt

public typealias NfdsT = Usize

public typealias PidT = Int

public typealias SaFamilyT = UByte

public typealias SocklenT = UInt

public typealias TimeT = Long

public open class Addrinfo internal constructor(
    public var aiFlags: Int,
    public var aiFamily: Int,
    public var aiSocktype: Int,
    public var aiProtocol: Int,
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
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.aiNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: Int,
            aiFamily: Int,
            aiSocktype: Int,
            aiProtocol: Int,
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

public open class Dirent64(
    public var dIno: ULong,
    public var dOff: Long,
    public var dReclen: UShort,
    public var dType: UByte,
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
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U8).readNative(addr + 18L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 19L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.U8).writeNative(addr + 18L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent64> = TYPE_LAYOUT
    }
}

public open class In6Addr internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16),
) {
    public var s6Addr: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)) : this(allocateNativeCell(s6Addr, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(fieldLayout, { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })

    public open fun clone(): In6Addr = In6Addr(s6Addr, fieldLayout)

    public companion object {
        public operator fun invoke(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)): In6Addr = In6Addr(s6Addr, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)): In6Addr = In6Addr(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 4L), { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })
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

public open class Iovec internal constructor(
    iovBaseCtorArg: MutPtr,
    public var iovLen: Usize,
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
            iovLen: Usize,
        ): Iovec =
            Iovec(
                iovBaseCtorArg = iovBase,
                iovLen = iovLen,
            )
    }
}

public open class Pollfd(
    public var fd: Int,
    public var events: Short,
    public var revents: Short,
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
    public var sinZero: MutableList<CChar>,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr, sinZero.toMutableList())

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

public open class Stat(
    public var stDev: ULong,
    public var stIno: ULong,
    public var stNlink: ULong,
    public var stMode: ModeT,
    public var stUid: UInt,
    public var stGid: UInt,
    public var stRdev: ULong,
    public var stSize: Long,
    public var stBlksize: Long,
    public var stBlocks: Long,
    public var stAtim: Timespec,
    public var stMtim: Timespec,
    public var stCtim: Timespec,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, stRdev, stSize, stBlksize, stBlocks, stAtim, stMtim, stCtim)

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atim: $stAtim, st_mtim: $stMtim, st_ctim: $stCtim }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stNlink", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtim", 16L, 8L),
                            FieldSpec("stMtim", 16L, 8L),
                            FieldSpec("stCtim", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (Timespec.typeLayout()).readNative(addr + 72L),
                        (Timespec.typeLayout()).readNative(addr + 88L),
                        (Timespec.typeLayout()).readNative(addr + 104L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlocks)
                    (Timespec.typeLayout()).writeNative(addr + 72L, value.stAtim)
                    (Timespec.typeLayout()).writeNative(addr + 88L, value.stMtim)
                    (Timespec.typeLayout()).writeNative(addr + 104L, value.stCtim)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: Int,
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
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

public val AF_UNSPEC: Int = 0

public val AF_INET: Int = 3

public val AF_INET6: Int = 1

public val AF_VSOCK: Int = 2

public val CLOCK_REALTIME: ClockidT = 1

public val CLOCK_MONOTONIC: ClockidT = 4

public val DT_UNKNOWN: UByte = 0u.toUByte()

public val DT_FIFO: UByte = 1u.toUByte()

public val DT_CHR: UByte = 2u.toUByte()

public val DT_DIR: UByte = 4u.toUByte()

public val DT_BLK: UByte = 6u.toUByte()

public val DT_REG: UByte = 8u.toUByte()

public val DT_LNK: UByte = 10u.toUByte()

public val DT_SOCK: UByte = 12u.toUByte()

public val DT_WHT: UByte = 14u.toUByte()

public val EAI_AGAIN: Int = 2

public val EAI_BADFLAGS: Int = 3

public val EAI_FAIL: Int = 4

public val EAI_FAMILY: Int = 5

public val EAI_MEMORY: Int = 6

public val EAI_NODATA: Int = 7

public val EAI_NONAME: Int = 8

public val EAI_SERVICE: Int = 9

public val EAI_SOCKTYPE: Int = 10

public val EAI_SYSTEM: Int = 11

public val EAI_OVERFLOW: Int = 14

public val EFD_SEMAPHORE: Short = 1

public val EFD_NONBLOCK: Short = 2048

public val EFD_CLOEXEC: Short = 16384

public val F_DUPFD: Int = 0

public val F_GETFD: Int = 1

public val F_SETFD: Int = 2

public val F_GETFL: Int = 3

public val F_SETFL: Int = 4

public val FD_CLOEXEC: Int = 1

public val FIONBIO: Int = 0x8008667e.toInt()

public val FUTEX_RELATIVE_TIMEOUT: UInt = 1u

public val IP_TOS: Int = 1

public val IP_TTL: Int = 2

public val IP_ADD_MEMBERSHIP: Int = 3

public val IP_DROP_MEMBERSHIP: Int = 4

public val IP_MULTICAST_TTL: Int = 5

public val IP_MULTICAST_LOOP: Int = 7

public val IPPROTO_IP: Int = 0

public val IPPROTO_TCP: Int = 6

public val IPPROTO_UDP: Int = 17

public val IPPROTO_IPV6: Int = 41

public val IPV6_ADD_MEMBERSHIP: Int = 12

public val IPV6_DROP_MEMBERSHIP: Int = 13

public val IPV6_MULTICAST_LOOP: Int = 19

public val IPV6_V6ONLY: Int = 27

public val MSG_PEEK: Int = 1

public val O_RDONLY: Int = 0

public val O_WRONLY: Int = 1

public val O_RDWR: Int = 2

public val O_CREAT: Int = 64

public val O_EXCL: Int = 128

public val O_TRUNC: Int = 512

public val O_APPEND: Int = 1024

public val O_NONBLOCK: Int = 2048

public val O_DIRECTORY: Int = 65536

public val POLLIN: Short = 0x1

public val POLLPRI: Short = 0x2

public val POLLOUT: Short = 0x4

public val POLLERR: Short = 0x8

public val POLLHUP: Short = 0x10

public val POLLNVAL: Short = 0x20

public val POLLRDNORM: Short = 0x040

public val POLLRDBAND: Short = 0x080

public val POLLWRNORM: Short = 0x0100

public val POLLWRBAND: Short = 0x0200

public val POLLRDHUP: Short = 0x2000

public val S_IRWXU: ModeT = 448u

public val S_IRUSR: ModeT = 256u

public val S_IWUSR: ModeT = 128u

public val S_IXUSR: ModeT = 64u

public val S_IRWXG: ModeT = 56u

public val S_IRGRP: ModeT = 32u

public val S_IWGRP: ModeT = 16u

public val S_IXGRP: ModeT = 8u

public val S_IRWXO: ModeT = 7u

public val S_IROTH: ModeT = 4u

public val S_IWOTH: ModeT = 2u

public val S_IXOTH: ModeT = 1u

public val S_IFMT: ModeT = 61440u

public val S_IFSOCK: ModeT = 49152u

public val S_IFLNK: ModeT = 40960u

public val S_IFREG: ModeT = 32768u

public val S_IFBLK: ModeT = 24576u

public val S_IFDIR: ModeT = 16384u

public val S_IFCHR: ModeT = 8192u

public val S_IFIFO: ModeT = 4096u

public val SHUT_RD: Int = 0

public val SHUT_WR: Int = 1

public val SHUT_RDWR: Int = 2

public val SO_REUSEADDR: Int = 0x0004

public val SO_KEEPALIVE: Int = 0x0008

public val SO_BROADCAST: Int = 0x0020

public val SO_LINGER: Int = 0x0080

public val SO_SNDBUF: Int = 0x1001

public val SO_RCVBUF: Int = 0x1002

public val SO_SNDTIMEO: Int = 0x1005

public val SO_RCVTIMEO: Int = 0x1006

public val SO_ERROR: Int = 0x1007

public val SOCK_STREAM: Int = 1

public val SOCK_DGRAM: Int = 2

public val SOCK_NONBLOCK: Int = 2048

public val SOCK_CLOEXEC: Int = 16384

public val SOL_SOCKET: Int = 4095

public val STDIN_FILENO: CInt = 0.toCInt()

public val STDOUT_FILENO: CInt = 1.toCInt()

public val STDERR_FILENO: CInt = 2.toCInt()

public val TCP_NODELAY: Int = 1

public val EPERM: Int = 1

public val ENOENT: Int = 2

public val ESRCH: Int = 3

public val EINTR: Int = 4

public val EIO: Int = 5

public val ENXIO: Int = 6

public val E2BIG: Int = 7

public val ENOEXEC: Int = 8

public val EBADF: Int = 9

public val ECHILD: Int = 10

public val EAGAIN: Int = 11

public val ENOMEM: Int = 12

public val EACCES: Int = 13

public val EFAULT: Int = 14

public val ENOTBLK: Int = 15

public val EBUSY: Int = 16

public val EEXIST: Int = 17

public val EXDEV: Int = 18

public val ENODEV: Int = 19

public val ENOTDIR: Int = 20

public val EISDIR: Int = 21

public val EINVAL: Int = 22

public val ENFILE: Int = 23

public val EMFILE: Int = 24

public val ENOTTY: Int = 25

public val ETXTBSY: Int = 26

public val EFBIG: Int = 27

public val ENOSPC: Int = 28

public val ESPIPE: Int = 29

public val EROFS: Int = 30

public val EMLINK: Int = 31

public val EPIPE: Int = 32

public val EDOM: Int = 33

public val ERANGE: Int = 34

public val EDEADLK: Int = 35

public val ENAMETOOLONG: Int = 36

public val ENOLCK: Int = 37

public val ENOSYS: Int = 38

public val ENOTEMPTY: Int = 39

public val ELOOP: Int = 40

public val EWOULDBLOCK: Int = EAGAIN

public val ENOMSG: Int = 42

public val EIDRM: Int = 43

public val ECHRNG: Int = 44

public val EL2NSYNC: Int = 45

public val EL3HLT: Int = 46

public val EL3RST: Int = 47

public val ELNRNG: Int = 48

public val EUNATCH: Int = 49

public val ENOCSI: Int = 50

public val EL2HLT: Int = 51

public val EBADE: Int = 52

public val EBADR: Int = 53

public val EXFULL: Int = 54

public val ENOANO: Int = 55

public val EBADRQC: Int = 56

public val EBADSLT: Int = 57

public val EDEADLOCK: Int = EDEADLK

public val EBFONT: Int = 59

public val ENOSTR: Int = 60

public val ENODATA: Int = 61

public val ETIME: Int = 62

public val ENOSR: Int = 63

public val ENONET: Int = 64

public val ENOPKG: Int = 65

public val EREMOTE: Int = 66

public val ENOLINK: Int = 67

public val EADV: Int = 68

public val ESRMNT: Int = 69

public val ECOMM: Int = 70

public val EPROTO: Int = 71

public val EMULTIHOP: Int = 72

public val EDOTDOT: Int = 73

public val EBADMSG: Int = 74

public val EOVERFLOW: Int = 75

public val ENOTUNIQ: Int = 76

public val EBADFD: Int = 77

public val EREMCHG: Int = 78

public val ELIBACC: Int = 79

public val ELIBBAD: Int = 80

public val ELIBSCN: Int = 81

public val ELIBMAX: Int = 82

public val ELIBEXEC: Int = 83

public val EILSEQ: Int = 84

public val ERESTART: Int = 85

public val ESTRPIPE: Int = 86

public val EUSERS: Int = 87

public val ENOTSOCK: Int = 88

public val EDESTADDRREQ: Int = 89

public val EMSGSIZE: Int = 90

public val EPROTOTYPE: Int = 91

public val ENOPROTOOPT: Int = 92

public val EPROTONOSUPPORT: Int = 93

public val ESOCKTNOSUPPORT: Int = 94

public val EOPNOTSUPP: Int = 95

public val EPFNOSUPPORT: Int = 96

public val EAFNOSUPPORT: Int = 97

public val EADDRINUSE: Int = 98

public val EADDRNOTAVAIL: Int = 99

public val ENETDOWN: Int = 100

public val ENETUNREACH: Int = 101

public val ENETRESET: Int = 102

public val ECONNABORTED: Int = 103

public val ECONNRESET: Int = 104

public val ENOBUFS: Int = 105

public val EISCONN: Int = 106

public val ENOTCONN: Int = 107

public val ESHUTDOWN: Int = 108

public val ETOOMANYREFS: Int = 109

public val ETIMEDOUT: Int = 110

public val ECONNREFUSED: Int = 111

public val EHOSTDOWN: Int = 112

public val EHOSTUNREACH: Int = 113

public val EALREADY: Int = 114

public val EINPROGRESS: Int = 115

public val ESTALE: Int = 116

public val EUCLEAN: Int = 117

public val ENOTNAM: Int = 118

public val ENAVAIL: Int = 119

public val EISNAM: Int = 120

public val EREMOTEIO: Int = 121

public val EDQUOT: Int = 122

public val ENOMEDIUM: Int = 123

public val EMEDIUMTYPE: Int = 124

public val ECANCELED: Int = 125

public val ENOKEY: Int = 126

public val EKEYEXPIRED: Int = 127

public val EKEYREVOKED: Int = 128

public val EKEYREJECTED: Int = 129

public val EOWNERDEAD: Int = 130

public val ENOTRECOVERABLE: Int = 131

public val ERFKILL: Int = 132

public val EHWPOISON: Int = 133

public expect fun alloc(size: Usize, align: Usize): MutPtr

public expect fun allocZeroed(size: Usize, align: Usize): MutPtr

public expect fun realloc(ptr: MutPtr, size: Usize, align: Usize, newSize: Usize): MutPtr

public expect fun dealloc(ptr: MutPtr, size: Usize, align: Usize)

public expect fun exit(status: Int): Nothing

public expect fun abort(): Nothing

public expect fun errno(): Int

public expect fun clockGettime(clockid: ClockidT, tp: MutPtr): Int

public expect fun nanosleep(req: ConstPtr): Int

public expect fun availableParallelism(): Usize

public expect fun futexWait(address: MutPtr, expected: UInt, timeout: ConstPtr, flags: UInt): Int

public expect fun futexWake(address: MutPtr, count: Int): Int

public expect fun stat(path: ConstPtr, stat: MutPtr): Int

public expect fun fstat(fd: Int, stat: MutPtr): Int

public expect fun lstat(path: ConstPtr, stat: MutPtr): Int

public expect fun open(path: ConstPtr, flags: Int, mode: ModeT): Int

public expect fun unlink(path: ConstPtr): Int

public expect fun mkdir(path: ConstPtr, mode: ModeT): Int

public expect fun rmdir(path: ConstPtr): Int

public expect fun read(fd: Int, buf: MutPtr, len: Usize): Isize

public expect fun write(fd: Int, buf: ConstPtr, len: Usize): Isize

public expect fun readv(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize

public expect fun writev(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize

public expect fun close(fd: Int): Int

public expect fun dup(fd: Int): Int

public expect fun fcntl(fd: Int, cmd: Int, arg: Int): Int

public expect fun getdents64(fd: Int, dirp: MutPtr, count: Usize): Isize

public expect fun getaddrinfo(nodename: ConstPtr, servname: ConstPtr, hints: ConstPtr, res: MutPtr): Int

public expect fun freeaddrinfo(ai: MutPtr)

public expect fun socket(domain: Int, ty: Int, protocol: Int): Int

public expect fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int

public expect fun listen(sockfd: Int, backlog: Int): Int

public expect fun accept(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int

public expect fun connect(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int

public expect fun recv(sockfd: Int, buf: MutPtr, len: Usize, flags: Int): Isize

public expect fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, addr: MutPtr, addrlen: MutPtr): Isize

public expect fun send(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int): Isize

public expect fun sendto(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, tolen: SocklenT): Isize

public expect fun getpeername(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int

public expect fun getsockname(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int

public expect fun getsockopt(sockfd: Int, level: Int, optname: Int, optval: MutPtr, optlen: MutPtr): Int

public expect fun setsockopt(sockfd: Int, level: Int, optname: Int, optval: ConstPtr, optlen: SocklenT): Int

public expect fun ioctl(sockfd: Int, cmd: Int, argp: MutPtr): Int

public expect fun shutdown(sockfd: Int, how: Int): Int

public expect fun eventfd(initval: ULong, flags: Short): Int

public expect fun poll(fds: MutPtr, nfds: NfdsT, timeout: Int): Int
