// port-lint: source new/linux_uapi/linux/can/error.rs
package io.github.kotlinmania.libc.new.linuxuapi.linux.can.error

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint

// Header: `linux / can / error.h`

public val CAN_ERR_DLC: CInt = 8.toCInt()

public val CAN_ERR_TX_TIMEOUT: CUint = 0x00000001u.toCUint()

public val CAN_ERR_LOSTARB: CUint = 0x00000002u.toCUint()

public val CAN_ERR_CRTL: CUint = 0x00000004u.toCUint()

public val CAN_ERR_PROT: CUint = 0x00000008u.toCUint()

public val CAN_ERR_TRX: CUint = 0x00000010u.toCUint()

public val CAN_ERR_ACK: CUint = 0x00000020u.toCUint()

public val CAN_ERR_BUSOFF: CUint = 0x00000040u.toCUint()

public val CAN_ERR_BUSERROR: CUint = 0x00000080u.toCUint()

public val CAN_ERR_RESTARTED: CUint = 0x00000100u.toCUint()

public val CAN_ERR_CNT: CUint = 0x00000200u.toCUint()

public val CAN_ERR_LOSTARB_UNSPEC: CInt = 0x00.toCInt()

public val CAN_ERR_CRTL_UNSPEC: CInt = 0x00.toCInt()

public val CAN_ERR_CRTL_RX_OVERFLOW: CInt = 0x01.toCInt()

public val CAN_ERR_CRTL_TX_OVERFLOW: CInt = 0x02.toCInt()

public val CAN_ERR_CRTL_RX_WARNING: CInt = 0x04.toCInt()

public val CAN_ERR_CRTL_TX_WARNING: CInt = 0x08.toCInt()

public val CAN_ERR_CRTL_RX_PASSIVE: CInt = 0x10.toCInt()

public val CAN_ERR_CRTL_TX_PASSIVE: CInt = 0x20.toCInt()

public val CAN_ERR_CRTL_ACTIVE: CInt = 0x40.toCInt()

public val CAN_ERR_PROT_UNSPEC: CInt = 0x00.toCInt()

public val CAN_ERR_PROT_BIT: CInt = 0x01.toCInt()

public val CAN_ERR_PROT_FORM: CInt = 0x02.toCInt()

public val CAN_ERR_PROT_STUFF: CInt = 0x04.toCInt()

public val CAN_ERR_PROT_BIT0: CInt = 0x08.toCInt()

public val CAN_ERR_PROT_BIT1: CInt = 0x10.toCInt()

public val CAN_ERR_PROT_OVERLOAD: CInt = 0x20.toCInt()

public val CAN_ERR_PROT_ACTIVE: CInt = 0x40.toCInt()

public val CAN_ERR_PROT_TX: CInt = 0x80.toCInt()

public val CAN_ERR_PROT_LOC_UNSPEC: CInt = 0x00.toCInt()

public val CAN_ERR_PROT_LOC_SOF: CInt = 0x03.toCInt()

public val CAN_ERR_PROT_LOC_ID28_21: CInt = 0x02.toCInt()

public val CAN_ERR_PROT_LOC_ID20_18: CInt = 0x06.toCInt()

public val CAN_ERR_PROT_LOC_SRTR: CInt = 0x04.toCInt()

public val CAN_ERR_PROT_LOC_IDE: CInt = 0x05.toCInt()

public val CAN_ERR_PROT_LOC_ID17_13: CInt = 0x07.toCInt()

public val CAN_ERR_PROT_LOC_ID12_05: CInt = 0x0F.toCInt()

public val CAN_ERR_PROT_LOC_ID04_00: CInt = 0x0E.toCInt()

public val CAN_ERR_PROT_LOC_RTR: CInt = 0x0C.toCInt()

public val CAN_ERR_PROT_LOC_RES1: CInt = 0x0D.toCInt()

public val CAN_ERR_PROT_LOC_RES0: CInt = 0x09.toCInt()

public val CAN_ERR_PROT_LOC_DLC: CInt = 0x0B.toCInt()

public val CAN_ERR_PROT_LOC_DATA: CInt = 0x0A.toCInt()

public val CAN_ERR_PROT_LOC_CRC_SEQ: CInt = 0x08.toCInt()

public val CAN_ERR_PROT_LOC_CRC_DEL: CInt = 0x18.toCInt()

public val CAN_ERR_PROT_LOC_ACK: CInt = 0x19.toCInt()

public val CAN_ERR_PROT_LOC_ACK_DEL: CInt = 0x1B.toCInt()

public val CAN_ERR_PROT_LOC_EOF: CInt = 0x1A.toCInt()

public val CAN_ERR_PROT_LOC_INTERM: CInt = 0x12.toCInt()

public val CAN_ERR_TRX_UNSPEC: CInt = 0x00.toCInt()

public val CAN_ERR_TRX_CANH_NO_WIRE: CInt = 0x04.toCInt()

public val CAN_ERR_TRX_CANH_SHORT_TO_BAT: CInt = 0x05.toCInt()

public val CAN_ERR_TRX_CANH_SHORT_TO_VCC: CInt = 0x06.toCInt()

public val CAN_ERR_TRX_CANH_SHORT_TO_GND: CInt = 0x07.toCInt()

public val CAN_ERR_TRX_CANL_NO_WIRE: CInt = 0x40.toCInt()

public val CAN_ERR_TRX_CANL_SHORT_TO_BAT: CInt = 0x50.toCInt()

public val CAN_ERR_TRX_CANL_SHORT_TO_VCC: CInt = 0x60.toCInt()

public val CAN_ERR_TRX_CANL_SHORT_TO_GND: CInt = 0x70.toCInt()

public val CAN_ERR_TRX_CANL_SHORT_TO_CANH: CInt = 0x80.toCInt()

public val CAN_ERROR_WARNING_THRESHOLD: CInt = 96.toCInt()

public val CAN_ERROR_PASSIVE_THRESHOLD: CInt = 128.toCInt()

public val CAN_BUS_OFF_THRESHOLD: CInt = 256.toCInt()
