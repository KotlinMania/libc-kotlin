// port-lint: source new/linux_uapi/linux/can/j1939.rs
package io.github.kotlinmania.libc.new.linuxuapi.linux.can.j1939

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.new.linuxuapi.linux.can.CAN_J1939
import io.github.kotlinmania.libc.new.linuxuapi.linux.can.SOL_CAN_BASE
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// `linux / can / j1939.h`

public val J1939_MAX_UNICAST_ADDR: CUchar = 0xfdu.toCUchar()

public val J1939_IDLE_ADDR: CUchar = 0xfeu.toCUchar()

public val J1939_NO_ADDR: CUchar = 0xffu.toCUchar()

public val J1939_NO_NAME: CUlong = 0u.toCUlong()

public val J1939_PGN_REQUEST: CUint = 0x0ea00u.toCUint()

public val J1939_PGN_ADDRESS_CLAIMED: CUint = 0x0ee00u.toCUint()

public val J1939_PGN_ADDRESS_COMMANDED: CUint = 0x0fed8u.toCUint()

public val J1939_PGN_PDU1_MAX: CUint = 0x3ff00u.toCUint()

public val J1939_PGN_MAX: CUint = 0x3ffffu.toCUint()

public val J1939_NO_PGN: CUint = 0x40000u.toCUint()

public typealias PgnT = UInt

public typealias PriorityT = UByte

public typealias NameT = ULong

public val SOL_CAN_J1939: CInt = SOL_CAN_BASE + CAN_J1939

// Note(cleanup): these could use cEnum if it can accept anonymous enums.
public val SO_J1939_FILTER: CInt = 1.toCInt()

public val SO_J1939_PROMISC: CInt = 2.toCInt()

public val SO_J1939_SEND_PRIO: CInt = 3.toCInt()

public val SO_J1939_ERRQUEUE: CInt = 4.toCInt()

public val SCM_J1939_DEST_ADDR: CInt = 1.toCInt()

public val SCM_J1939_DEST_NAME: CInt = 2.toCInt()

public val SCM_J1939_PRIO: CInt = 3.toCInt()

public val SCM_J1939_ERRQUEUE: CInt = 4.toCInt()

public val J1939_NLA_PAD: CInt = 0.toCInt()

public val J1939_NLA_BYTES_ACKED: CInt = 1.toCInt()

public val J1939_NLA_TOTAL_SIZE: CInt = 2.toCInt()

public val J1939_NLA_PGN: CInt = 3.toCInt()

public val J1939_NLA_SRC_NAME: CInt = 4.toCInt()

public val J1939_NLA_DEST_NAME: CInt = 5.toCInt()

public val J1939_NLA_SRC_ADDR: CInt = 6.toCInt()

public val J1939_NLA_DEST_ADDR: CInt = 7.toCInt()

public val J1939_EE_INFO_NONE: CInt = 0.toCInt()

public val J1939_EE_INFO_TX_ABORT: CInt = 1.toCInt()

public val J1939_EE_INFO_RX_RTS: CInt = 2.toCInt()

public val J1939_EE_INFO_RX_DPO: CInt = 3.toCInt()

public val J1939_EE_INFO_RX_ABORT: CInt = 4.toCInt()

public open class J1939Filter(
    public var name: NameT,
    public var nameMask: NameT,
    public var pgn: PgnT,
    public var pgnMask: PgnT,
    public var addr: UByte,
    public var addrMask: UByte,
) {
    public open fun clone(): J1939Filter = J1939Filter(name, nameMask, pgn, pgnMask, addr, addrMask)

    override fun toString(): String = "j1939_filter { name: $name, name_mask: $nameMask, pgn: $pgn, pgn_mask: $pgnMask, addr: $addr, addr_mask: $addrMask }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<J1939Filter> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "J1939Filter",
                    fields =
                        listOf(
                            FieldSpec("name", 8L, 8L),
                            FieldSpec("nameMask", 8L, 8L),
                            FieldSpec("pgn", 4L, 4L),
                            FieldSpec("pgnMask", 4L, 4L),
                            FieldSpec("addr", 1L, 1L),
                            FieldSpec("addrMask", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    J1939Filter(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U8).readNative(addr + 24L),
                        (PrimitiveLayouts.U8).readNative(addr + 25L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.name)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.nameMask)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pgn)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pgnMask)
                    (PrimitiveLayouts.U8).writeNative(addr + 24L, value.addr)
                    (PrimitiveLayouts.U8).writeNative(addr + 25L, value.addrMask)
                },
            )

        public fun typeLayout(): StructTypeLayout<J1939Filter> = TYPE_LAYOUT
    }
}

public val J1939_FILTER_MAX: CInt = 512.toCInt()
