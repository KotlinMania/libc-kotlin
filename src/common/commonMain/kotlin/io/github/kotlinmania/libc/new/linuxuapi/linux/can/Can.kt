// port-lint: source new/linux_uapi/linux/can.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.linuxuapi.linux.can

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.sizeOf

// Header: `uapi / linux / can.h`

public val CAN_EFF_FLAG: CanidT = 0x80000000u

public val CAN_RTR_FLAG: CanidT = 0x40000000u

public val CAN_ERR_FLAG: CanidT = 0x20000000u

public val CAN_SFF_MASK: CanidT = 0x000007FFu

public val CAN_EFF_MASK: CanidT = 0x1FFFFFFFu

public val CAN_ERR_MASK: CanidT = 0x1FFFFFFFu

public val CANXL_PRIO_MASK: CanidT = CAN_SFF_MASK

public typealias CanidT = UInt

public val CAN_SFF_ID_BITS: CInt = 11

public val CAN_EFF_ID_BITS: CInt = 29

public val CANXL_PRIO_BITS: CInt = CAN_SFF_ID_BITS

public typealias CanErrMaskT = UInt

public val CAN_MAX_DLC: CInt = 8

public val CAN_MAX_DLEN: Int = 8

public val CANFD_MAX_DLC: CInt = 15

public val CANFD_MAX_DLEN: Int = 64

public val CANXL_MIN_DLC: CInt = 0

public val CANXL_MAX_DLC: CInt = 2047

public val CANXL_MAX_DLC_MASK: CInt = 0x07FF

public val CANXL_MIN_DLEN: Int = 1

public val CANXL_MAX_DLEN: Int = 2048

public open class CanFrame(
    public var canId: CanidT,
    // Note(1.0): this field was renamed to `len` in Linux 5.11
    public var canDlc: UByte,
    public var pad: UByte,
    public var res0: UByte,
    public var len8Dlc: UByte,
    public var data: UByteArray,
) {
    public open fun clone(): CanFrame = CanFrame(canId, canDlc, pad, res0, len8Dlc, data)

    override fun toString(): String = "CanFrame(canId=$canId, canDlc=$canDlc, pad=$pad, res0=$res0, len8Dlc=$len8Dlc, data=$data)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CanFrame> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CanFrame",
                    fields =
                        listOf(
                            FieldSpec("canId", 4L, 4L),
                            FieldSpec("canDlc", 1L, 1L),
                            FieldSpec("pad", 1L, 1L),
                            FieldSpec("res0", 1L, 1L),
                            FieldSpec("len8Dlc", 1L, 1L),
                            FieldSpec("data", ((CAN_MAX_DLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    CanFrame(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveArrayLayouts.uByteArray(CAN_MAX_DLEN)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.canId)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.canDlc)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.pad)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.res0)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.len8Dlc)
                    (PrimitiveArrayLayouts.uByteArray(CAN_MAX_DLEN)).writeNative(addr + 8L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<CanFrame> = TYPE_LAYOUT
    }
}

public val CANFD_BRS: CInt = 0x01

public val CANFD_ESI: CInt = 0x02

public val CANFD_FDF: CInt = 0x04

public open class CanfdFrame(
    public var canId: CanidT,
    public var len: UByte,
    public var flags: UByte,
    public var res0: UByte,
    public var res1: UByte,
    public var data: UByteArray,
) {
    public open fun clone(): CanfdFrame = CanfdFrame(canId, len, flags, res0, res1, data)

    override fun toString(): String = "CanfdFrame(canId=$canId, len=$len, flags=$flags, res0=$res0, res1=$res1, data=$data)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CanfdFrame> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CanfdFrame",
                    fields =
                        listOf(
                            FieldSpec("canId", 4L, 4L),
                            FieldSpec("len", 1L, 1L),
                            FieldSpec("flags", 1L, 1L),
                            FieldSpec("res0", 1L, 1L),
                            FieldSpec("res1", 1L, 1L),
                            FieldSpec("data", ((CANFD_MAX_DLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    CanfdFrame(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveArrayLayouts.uByteArray(CANFD_MAX_DLEN)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.canId)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.len)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.flags)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.res0)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.res1)
                    (PrimitiveArrayLayouts.uByteArray(CANFD_MAX_DLEN)).writeNative(addr + 8L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<CanfdFrame> = TYPE_LAYOUT
    }
}

public val CANXL_XLF: CInt = 0x80

public val CANXL_SEC: CInt = 0x01

public open class CanxlFrame(
    public var prio: CanidT,
    public var flags: UByte,
    public var sdt: UByte,
    public var len: UShort,
    public var af: UInt,
    public var data: UByteArray,
) {
    public open fun clone(): CanxlFrame = CanxlFrame(prio, flags, sdt, len, af, data)

    override fun toString(): String = "CanxlFrame(prio=$prio, flags=$flags, sdt=$sdt, len=$len, af=$af, data=$data)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CanxlFrame> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CanxlFrame",
                    fields =
                        listOf(
                            FieldSpec("prio", 4L, 4L),
                            FieldSpec("flags", 1L, 1L),
                            FieldSpec("sdt", 1L, 1L),
                            FieldSpec("len", 2L, 2L),
                            FieldSpec("af", 4L, 4L),
                            FieldSpec("data", ((CANXL_MAX_DLEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CanxlFrame(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(CANXL_MAX_DLEN)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.prio)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.flags)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.sdt)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.len)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.af)
                    (PrimitiveArrayLayouts.uByteArray(CANXL_MAX_DLEN)).writeNative(addr + 12L, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<CanxlFrame> = TYPE_LAYOUT
    }
}

// Note(offsetOf): use `core.mem.offsetOf` once that is available
// https://github.com/rust-lang/rfcs/pull/3308
// pub const CANXL_HDR_SIZE: Int = core.mem.offsetOf(canxlFrame, data);
public val CANXL_HDR_SIZE: Int = 12

public val CANXL_MIN_MTU: Int = CANXL_HDR_SIZE + 64

public val CANXL_MTU: Int = sizeOf<CanxlFrame>(typeLayoutT = CanxlFrame.typeLayout())

public val CANXL_MAX_MTU: Int = CANXL_MTU

public val CAN_RAW: CInt = 1

public val CAN_BCM: CInt = 2

public val CAN_TP16: CInt = 3

public val CAN_TP20: CInt = 4

public val CAN_MCNET: CInt = 5

public val CAN_ISOTP: CInt = 6

public val CAN_J1939: CInt = 7

public val CAN_NPROTO: CInt = 8

public val SOL_CAN_BASE: CInt = 100

public val CAN_INV_FILTER: CanidT = 0x20000000u

public val CAN_MTU: Int = sizeOf<CanFrame>(typeLayoutT = CanFrame.typeLayout())

public open class SockaddrCan(
    public var canFamily: SaFamilyT,
    public var canIfindex: CInt,
    public var canAddr: CAnonymousSockaddrCanCanAddr,
) {
    public open fun clone(): SockaddrCan = SockaddrCan(canFamily, canIfindex, canAddr)

    override fun toString(): String = "SockaddrCan(canFamily=$canFamily, canIfindex=$canIfindex, canAddr=$canAddr)"

    public companion object
}

public open class CAnonymousSockaddrCanCanAddr(
    public var tp: CAnonymousSockaddrCanTp? = null,
    public var j1939: CAnonymousSockaddrCanJ1939? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousSockaddrCanCanAddr> =
            object : TypeLayout<CAnonymousSockaddrCanCanAddr> {
                override val alignBytes: Long = listOf((CAnonymousSockaddrCanTp.typeLayout()).alignBytes, (CAnonymousSockaddrCanJ1939.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((CAnonymousSockaddrCanTp.typeLayout()).sizeBytes, (CAnonymousSockaddrCanJ1939.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousSockaddrCanCanAddr =
                    CAnonymousSockaddrCanCanAddr(tp = (CAnonymousSockaddrCanTp.typeLayout()).readNative(addr), j1939 = (CAnonymousSockaddrCanJ1939.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousSockaddrCanCanAddr) {
                    value.tp?.let { (CAnonymousSockaddrCanTp.typeLayout()).writeNative(addr, it) }
                    value.j1939?.let { (CAnonymousSockaddrCanJ1939.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class CAnonymousSockaddrCanTp(
    public var rxId: CanidT,
    public var txId: CanidT,
) {
    public open fun clone(): CAnonymousSockaddrCanTp = CAnonymousSockaddrCanTp(rxId, txId)

    override fun toString(): String = "CAnonymousSockaddrCanTp(rxId=$rxId, txId=$txId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousSockaddrCanTp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousSockaddrCanTp",
                    fields =
                        listOf(
                            FieldSpec("rxId", 4L, 4L),
                            FieldSpec("txId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousSockaddrCanTp(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.rxId)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.txId)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousSockaddrCanTp> = TYPE_LAYOUT
    }
}

public open class CAnonymousSockaddrCanJ1939(
    public var name: ULong,
    public var pgn: UInt,
    public var addr: UByte,
) {
    public open fun clone(): CAnonymousSockaddrCanJ1939 = CAnonymousSockaddrCanJ1939(name, pgn, addr)

    override fun toString(): String = "CAnonymousSockaddrCanJ1939(name=$name, pgn=$pgn, addr=$addr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousSockaddrCanJ1939> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousSockaddrCanJ1939",
                    fields =
                        listOf(
                            FieldSpec("name", 8L, 8L),
                            FieldSpec("pgn", 4L, 4L),
                            FieldSpec("addr", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousSockaddrCanJ1939(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pgn)
                    (PrimitiveLayouts.U8).writeNative(addr + 12L, value.addr)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousSockaddrCanJ1939> = TYPE_LAYOUT
    }
}

public open class CanFilter(
    public var canId: CanidT,
    public var canMask: CanidT,
) {
    public open fun clone(): CanFilter = CanFilter(canId, canMask)

    override fun toString(): String = "CanFilter(canId=$canId, canMask=$canMask)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CanFilter> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CanFilter",
                    fields =
                        listOf(
                            FieldSpec("canId", 4L, 4L),
                            FieldSpec("canMask", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CanFilter(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.canId)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.canMask)
                },
            )

        public fun typeLayout(): StructTypeLayout<CanFilter> = TYPE_LAYOUT
    }
}

public val CANFD_MTU: Int = sizeOf<CanfdFrame>(typeLayoutT = CanfdFrame.typeLayout())
