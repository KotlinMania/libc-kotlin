@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.InPortT
import io.github.kotlinmania.libc.unix.newlib.InAddr
import io.github.kotlinmania.libc.unix.newlib.SaFamilyT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

public open class Sockaddr(
    public var saLen: UByte,
    public var saFamily: SaFamilyT,
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saLen, saFamily, saData)

    override fun toString(): String = "Sockaddr(saLen=$saLen, saFamily=$saFamily, saData=$saData)"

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
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.saLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.saFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.saData)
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
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Len, sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6ScopeId)

    override fun toString(): String = "SockaddrIn6(sin6Len=$sin6Len, sin6Family=$sin6Family, sin6Port=$sin6Port, sin6Flowinfo=$sin6Flowinfo, sin6Addr=$sin6Addr, sin6ScopeId=$sin6ScopeId)"

    public companion object
}

public open class SockaddrIn(
    public var sinLen: UByte,
    public var sinFamily: SaFamilyT,
    public var sinPort: InPortT,
    public var sinAddr: InAddr,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr, sinZero)

    override fun toString(): String = "SockaddrIn(sinLen=$sinLen, sinFamily=$sinFamily, sinPort=$sinPort, sinAddr=$sinAddr, sinZero=$sinZero)"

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
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinZero")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinAddr"), value.sinAddr)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sinZero"), value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}
