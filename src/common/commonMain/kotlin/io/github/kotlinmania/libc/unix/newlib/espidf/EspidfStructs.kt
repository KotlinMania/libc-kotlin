@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib.espidf

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.newlib.InAddr
import io.github.kotlinmania.libc.unix.newlib.SaFamilyT
import io.github.kotlinmania.libc.unix.newlib.SocklenT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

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
                            FieldSpec("sunFamily", 1L, 1L),
                            FieldSpec("sunPath", 108L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).readNative(addr + 1L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sunFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 108)).writeNative(addr + 1L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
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

public open class SockaddrIn6(
    public var sin6Len: UByte,
    public var sin6Family: SaFamilyT,
    public var sin6Port: InPortT,
    public var sin6Flowinfo: UInt,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Len, sin6Family, sin6Port, sin6Flowinfo, sin6Addr.clone(), sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_len: $sin6Len, sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId }"

    public companion object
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
                            FieldSpec("sinAddr", InAddr.typeLayout().sizeBytes, InAddr.typeLayout().alignBytes),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinAddr")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinZero")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinAddr"), value.sinAddr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinZero"), value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

public open class SockaddrStorage(
    public var s2Len: UByte,
    public var ssFamily: SaFamilyT,
    public var s2Data1: MutableList<CChar>,
    public var s2Data2: UIntArray,
    public var s2Data3: UIntArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(s2Len, ssFamily, s2Data1.toMutableList(), s2Data2.copyOf(), s2Data3.copyOf())

    override fun toString(): String = "sockaddr_storage { s2_len: $s2Len, ss_family: $ssFamily, s2_data1: $s2Data1, s2_data2: ${s2Data2.asList()}, s2_data3: ${s2Data3.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("s2Len", 1L, 1L),
                            FieldSpec("ssFamily", 1L, 1L),
                            FieldSpec("s2Data1", 2L, 1L),
                            FieldSpec("s2Data2", 12L, 4L),
                            FieldSpec("s2Data3", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 2)).readNative(addr + 2L).toMutableList(),
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uIntArray(3)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.s2Len)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 2)).writeNative(addr + 2L, value.s2Data1)
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr + 4L, value.s2Data2)
                    (PrimitiveArrayLayouts.uIntArray(3)).writeNative(addr + 16L, value.s2Data3)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}
