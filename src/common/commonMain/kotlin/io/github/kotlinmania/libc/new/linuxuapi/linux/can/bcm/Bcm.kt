// port-lint: source new/linux_uapi/linux/can/bcm.rs
package io.github.kotlinmania.libc.new.linuxuapi.linux.can.bcm

import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.new.linuxuapi.linux.can.CanFrame
import io.github.kotlinmania.libc.new.linuxuapi.linux.can.CanidT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

// Header: `linux / can / bcm.h`

public open class BcmTimeval(
    public var tvSec: CLong,
    public var tvUsec: CLong,
) {
    public open fun clone(): BcmTimeval = BcmTimeval(tvSec, tvUsec)

    override fun toString(): String = "bcm_timeval { tv_sec: $tvSec, tv_usec: $tvUsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BcmTimeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BcmTimeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tvUsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BcmTimeval(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvUsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec"), value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvUsec"), value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<BcmTimeval> = TYPE_LAYOUT
    }
}

public open class BcmMsgHead(
    public var opcode: UInt,
    public var flags: UInt,
    public var count: UInt,
    public var ival1: BcmTimeval,
    public var ival2: BcmTimeval,
    public var canId: CanidT,
    public var nframes: UInt,
    public var frames: List<CanFrame>,
) {
    public open fun clone(): BcmMsgHead = BcmMsgHead(opcode, flags, count, ival1.clone(), ival2.clone(), canId, nframes, frames)

    override fun toString(): String = "bcm_msg_head { opcode: $opcode, flags: $flags, count: $count, ival1: $ival1, ival2: $ival2, can_id: $canId, nframes: $nframes, frames: $frames }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<BcmMsgHead> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "BcmMsgHead",
                    fields =
                        listOf(
                            FieldSpec("opcode", 4L, 4L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("count", 4L, 4L),
                            FieldSpec("ival1", BcmTimeval.typeLayout().sizeBytes, BcmTimeval.typeLayout().alignBytes),
                            FieldSpec("ival2", BcmTimeval.typeLayout().sizeBytes, BcmTimeval.typeLayout().alignBytes),
                            FieldSpec("canId", 4L, 4L),
                            FieldSpec("nframes", 4L, 4L),
                            FieldSpec("frames", ((0).toLong() * (CanFrame.typeLayout()).strideBytes), CanFrame.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    BcmMsgHead(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (BcmTimeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ival1")),
                        (BcmTimeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ival2")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("canId")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nframes")),
                        (fixedListTypeLayout(CanFrame.typeLayout(), 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("frames")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.opcode)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.flags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.count)
                    (BcmTimeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ival1"), value.ival1)
                    (BcmTimeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ival2"), value.ival2)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("canId"), value.canId)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nframes"), value.nframes)
                    (fixedListTypeLayout(CanFrame.typeLayout(), 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("frames"), value.frames)
                },
            )

        public fun typeLayout(): StructTypeLayout<BcmMsgHead> = TYPE_LAYOUT
    }
}

public val TX_SETUP: UInt = 1u

public val TX_DELETE: UInt = TX_SETUP + 1u

public val TX_READ: UInt = TX_DELETE + 1u

public val TX_SEND: UInt = TX_READ + 1u

public val RX_SETUP: UInt = TX_SEND + 1u

public val RX_DELETE: UInt = RX_SETUP + 1u

public val RX_READ: UInt = RX_DELETE + 1u

public val TX_STATUS: UInt = RX_READ + 1u

public val TX_EXPIRED: UInt = TX_STATUS + 1u

public val RX_STATUS: UInt = TX_EXPIRED + 1u

public val RX_TIMEOUT: UInt = RX_STATUS + 1u

public val RX_CHANGED: UInt = RX_TIMEOUT + 1u

public val SETTIMER: UInt = 0x0001u

public val STARTTIMER: UInt = 0x0002u

public val TX_COUNTEVT: UInt = 0x0004u

public val TX_ANNOUNCE: UInt = 0x0008u

public val TX_CP_CAN_ID: UInt = 0x0010u

public val RX_FILTER_ID: UInt = 0x0020u

public val RX_CHECK_DLC: UInt = 0x0040u

public val RX_NO_AUTOTIMER: UInt = 0x0080u

public val RX_ANNOUNCE_RESUME: UInt = 0x0100u

public val TX_RESET_MULTI_IDX: UInt = 0x0200u

public val RX_RTR_FRAME: UInt = 0x0400u

public val CAN_FD_FRAME: UInt = 0x0800u
