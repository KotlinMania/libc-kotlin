package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public typealias FflagsT = kotlin.UInt

public typealias VmProtT = UChar

public typealias KvaddrT = kotlin.ULong

public typealias SegszT = Isize

public typealias FixptT = kotlin.UInt

public typealias LwpidT = Int

public typealias BlksizeT = Int

public typealias KsizeT = kotlin.ULong

public typealias InpGenT = kotlin.ULong

public typealias SoGenT = kotlin.ULong

public typealias ClockidT = CInt

public typealias SemT = Sem

public typealias TimerT = MutPtr

public typealias FsblkcntT = kotlin.ULong

public typealias FsfilcntT = kotlin.ULong

public typealias IdtypeT = CUint

public typealias MsglenT = CUlong

public typealias MsgqnumT = CUlong

public typealias CpulevelT = CInt

public typealias CpuwhichT = CInt

public typealias MqdT = MutPtr

public typealias PthreadSpinlockT = MutPtr

public typealias PthreadBarrierattrT = MutPtr

public typealias PthreadBarrierT = MutPtr

public typealias UuidT = Uuid

public typealias UInt = CUint

public typealias UChar = CUchar

public typealias ULong = CUlong

public typealias UShort = CUshort

public typealias CaddrT = MutPtr

public typealias FhandleT = Fhandle

public typealias AuIdT = UidT

public typealias AuAsidT = PidT

public typealias CpusetidT = CInt

public typealias SctpAssocT = kotlin.UInt

public typealias EventfdT = kotlin.ULong

public sealed class DevstatSupportFlags(
    public val value: kotlin.UInt,
) {
    public data object DevstatAllSupported : DevstatSupportFlags(0x00u)
    public data object DevstatNoBlocksize : DevstatSupportFlags(0x01u)
    public data object DevstatNoOrderedTags : DevstatSupportFlags(0x02u)
    public data object DevstatBsUnavailable : DevstatSupportFlags(0x04u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DevstatAllSupported -> "DEVSTAT_ALL_SUPPORTED"
            DevstatNoBlocksize -> "DEVSTAT_NO_BLOCKSIZE"
            DevstatNoOrderedTags -> "DEVSTAT_NO_ORDERED_TAGS"
            DevstatBsUnavailable -> "DEVSTAT_BS_UNAVAILABLE"
        }

    public open fun clone(): DevstatSupportFlags = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatSupportFlags =
            when (value) {
                DevstatSupportFlags.DevstatAllSupported.value -> DevstatSupportFlags.DevstatAllSupported
                DevstatSupportFlags.DevstatNoBlocksize.value -> DevstatSupportFlags.DevstatNoBlocksize
                DevstatSupportFlags.DevstatNoOrderedTags.value -> DevstatSupportFlags.DevstatNoOrderedTags
                DevstatSupportFlags.DevstatBsUnavailable.value -> DevstatSupportFlags.DevstatBsUnavailable
                else -> throw IllegalArgumentException("Invalid DevstatSupportFlags discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatSupportFlags> =
            TransparentTypeLayout<DevstatSupportFlags, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DevstatTransFlags(
    public val value: kotlin.UInt,
) {
    public data object DevstatNoData : DevstatTransFlags(0x00u)
    public data object DevstatRead : DevstatTransFlags(0x01u)
    public data object DevstatWrite : DevstatTransFlags(0x02u)
    public data object DevstatFree : DevstatTransFlags(0x03u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DevstatNoData -> "DEVSTAT_NO_DATA"
            DevstatRead -> "DEVSTAT_READ"
            DevstatWrite -> "DEVSTAT_WRITE"
            DevstatFree -> "DEVSTAT_FREE"
        }

    public open fun clone(): DevstatTransFlags = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatTransFlags =
            when (value) {
                DevstatTransFlags.DevstatNoData.value -> DevstatTransFlags.DevstatNoData
                DevstatTransFlags.DevstatRead.value -> DevstatTransFlags.DevstatRead
                DevstatTransFlags.DevstatWrite.value -> DevstatTransFlags.DevstatWrite
                DevstatTransFlags.DevstatFree.value -> DevstatTransFlags.DevstatFree
                else -> throw IllegalArgumentException("Invalid DevstatTransFlags discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatTransFlags> =
            TransparentTypeLayout<DevstatTransFlags, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DevstatTagType(
    public val value: kotlin.UInt,
) {
    public data object DevstatTagSimple : DevstatTagType(0x00u)
    public data object DevstatTagHead : DevstatTagType(0x01u)
    public data object DevstatTagOrdered : DevstatTagType(0x02u)
    public data object DevstatTagNone : DevstatTagType(0x03u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DevstatTagSimple -> "DEVSTAT_TAG_SIMPLE"
            DevstatTagHead -> "DEVSTAT_TAG_HEAD"
            DevstatTagOrdered -> "DEVSTAT_TAG_ORDERED"
            DevstatTagNone -> "DEVSTAT_TAG_NONE"
        }

    public open fun clone(): DevstatTagType = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatTagType =
            when (value) {
                DevstatTagType.DevstatTagSimple.value -> DevstatTagType.DevstatTagSimple
                DevstatTagType.DevstatTagHead.value -> DevstatTagType.DevstatTagHead
                DevstatTagType.DevstatTagOrdered.value -> DevstatTagType.DevstatTagOrdered
                DevstatTagType.DevstatTagNone.value -> DevstatTagType.DevstatTagNone
                else -> throw IllegalArgumentException("Invalid DevstatTagType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatTagType> =
            TransparentTypeLayout<DevstatTagType, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DevstatMatchFlags(
    public val value: kotlin.UInt,
) {
    public data object DevstatMatchNone : DevstatMatchFlags(0x00u)
    public data object DevstatMatchType : DevstatMatchFlags(0x01u)
    public data object DevstatMatchIf : DevstatMatchFlags(0x02u)
    public data object DevstatMatchPass : DevstatMatchFlags(0x04u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DevstatMatchNone -> "DEVSTAT_MATCH_NONE"
            DevstatMatchType -> "DEVSTAT_MATCH_TYPE"
            DevstatMatchIf -> "DEVSTAT_MATCH_IF"
            DevstatMatchPass -> "DEVSTAT_MATCH_PASS"
        }

    public open fun clone(): DevstatMatchFlags = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatMatchFlags =
            when (value) {
                DevstatMatchFlags.DevstatMatchNone.value -> DevstatMatchFlags.DevstatMatchNone
                DevstatMatchFlags.DevstatMatchType.value -> DevstatMatchFlags.DevstatMatchType
                DevstatMatchFlags.DevstatMatchIf.value -> DevstatMatchFlags.DevstatMatchIf
                DevstatMatchFlags.DevstatMatchPass.value -> DevstatMatchFlags.DevstatMatchPass
                else -> throw IllegalArgumentException("Invalid DevstatMatchFlags discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatMatchFlags> =
            TransparentTypeLayout<DevstatMatchFlags, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DevstatPriority(
    public val value: kotlin.UInt,
) {
    public data object DevstatPriorityMin : DevstatPriority(0x000u)
    public data object DevstatPriorityOther : DevstatPriority(0x020u)
    public data object DevstatPriorityPass : DevstatPriority(0x030u)
    public data object DevstatPriorityFd : DevstatPriority(0x040u)
    public data object DevstatPriorityWfd : DevstatPriority(0x050u)
    public data object DevstatPriorityTape : DevstatPriority(0x060u)
    public data object DevstatPriorityCd : DevstatPriority(0x090u)
    public data object DevstatPriorityDisk : DevstatPriority(0x110u)
    public data object DevstatPriorityArray : DevstatPriority(0x120u)
    public data object DevstatPriorityMax : DevstatPriority(0xfffu)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DevstatPriorityMin -> "DEVSTAT_PRIORITY_MIN"
            DevstatPriorityOther -> "DEVSTAT_PRIORITY_OTHER"
            DevstatPriorityPass -> "DEVSTAT_PRIORITY_PASS"
            DevstatPriorityFd -> "DEVSTAT_PRIORITY_FD"
            DevstatPriorityWfd -> "DEVSTAT_PRIORITY_WFD"
            DevstatPriorityTape -> "DEVSTAT_PRIORITY_TAPE"
            DevstatPriorityCd -> "DEVSTAT_PRIORITY_CD"
            DevstatPriorityDisk -> "DEVSTAT_PRIORITY_DISK"
            DevstatPriorityArray -> "DEVSTAT_PRIORITY_ARRAY"
            DevstatPriorityMax -> "DEVSTAT_PRIORITY_MAX"
        }

    public open fun clone(): DevstatPriority = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatPriority =
            when (value) {
                DevstatPriority.DevstatPriorityMin.value -> DevstatPriority.DevstatPriorityMin
                DevstatPriority.DevstatPriorityOther.value -> DevstatPriority.DevstatPriorityOther
                DevstatPriority.DevstatPriorityPass.value -> DevstatPriority.DevstatPriorityPass
                DevstatPriority.DevstatPriorityFd.value -> DevstatPriority.DevstatPriorityFd
                DevstatPriority.DevstatPriorityWfd.value -> DevstatPriority.DevstatPriorityWfd
                DevstatPriority.DevstatPriorityTape.value -> DevstatPriority.DevstatPriorityTape
                DevstatPriority.DevstatPriorityCd.value -> DevstatPriority.DevstatPriorityCd
                DevstatPriority.DevstatPriorityDisk.value -> DevstatPriority.DevstatPriorityDisk
                DevstatPriority.DevstatPriorityArray.value -> DevstatPriority.DevstatPriorityArray
                DevstatPriority.DevstatPriorityMax.value -> DevstatPriority.DevstatPriorityMax
                else -> throw IllegalArgumentException("Invalid DevstatPriority discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatPriority> =
            TransparentTypeLayout<DevstatPriority, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DevstatTypeFlags(
    public val value: kotlin.UInt,
) {
    public data object DevstatTypeDirect : DevstatTypeFlags(0x000u)
    public data object DevstatTypeSequential : DevstatTypeFlags(0x001u)
    public data object DevstatTypePrinter : DevstatTypeFlags(0x002u)
    public data object DevstatTypeProcessor : DevstatTypeFlags(0x003u)
    public data object DevstatTypeWorm : DevstatTypeFlags(0x004u)
    public data object DevstatTypeCdrom : DevstatTypeFlags(0x005u)
    public data object DevstatTypeScanner : DevstatTypeFlags(0x006u)
    public data object DevstatTypeOptical : DevstatTypeFlags(0x007u)
    public data object DevstatTypeChanger : DevstatTypeFlags(0x008u)
    public data object DevstatTypeComm : DevstatTypeFlags(0x009u)
    public data object DevstatTypeAsc0 : DevstatTypeFlags(0x00au)
    public data object DevstatTypeAsc1 : DevstatTypeFlags(0x00bu)
    public data object DevstatTypeStorarray : DevstatTypeFlags(0x00cu)
    public data object DevstatTypeEnclosure : DevstatTypeFlags(0x00du)
    public data object DevstatTypeFloppy : DevstatTypeFlags(0x00eu)
    public data object DevstatTypeMask : DevstatTypeFlags(0x00fu)
    public data object DevstatTypeIfScsi : DevstatTypeFlags(0x010u)
    public data object DevstatTypeIfIde : DevstatTypeFlags(0x020u)
    public data object DevstatTypeIfOther : DevstatTypeFlags(0x030u)
    public data object DevstatTypeIfMask : DevstatTypeFlags(0x0f0u)
    public data object DevstatTypePass : DevstatTypeFlags(0x100u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DevstatTypeDirect -> "DEVSTAT_TYPE_DIRECT"
            DevstatTypeSequential -> "DEVSTAT_TYPE_SEQUENTIAL"
            DevstatTypePrinter -> "DEVSTAT_TYPE_PRINTER"
            DevstatTypeProcessor -> "DEVSTAT_TYPE_PROCESSOR"
            DevstatTypeWorm -> "DEVSTAT_TYPE_WORM"
            DevstatTypeCdrom -> "DEVSTAT_TYPE_CDROM"
            DevstatTypeScanner -> "DEVSTAT_TYPE_SCANNER"
            DevstatTypeOptical -> "DEVSTAT_TYPE_OPTICAL"
            DevstatTypeChanger -> "DEVSTAT_TYPE_CHANGER"
            DevstatTypeComm -> "DEVSTAT_TYPE_COMM"
            DevstatTypeAsc0 -> "DEVSTAT_TYPE_ASC0"
            DevstatTypeAsc1 -> "DEVSTAT_TYPE_ASC1"
            DevstatTypeStorarray -> "DEVSTAT_TYPE_STORARRAY"
            DevstatTypeEnclosure -> "DEVSTAT_TYPE_ENCLOSURE"
            DevstatTypeFloppy -> "DEVSTAT_TYPE_FLOPPY"
            DevstatTypeMask -> "DEVSTAT_TYPE_MASK"
            DevstatTypeIfScsi -> "DEVSTAT_TYPE_IF_SCSI"
            DevstatTypeIfIde -> "DEVSTAT_TYPE_IF_IDE"
            DevstatTypeIfOther -> "DEVSTAT_TYPE_IF_OTHER"
            DevstatTypeIfMask -> "DEVSTAT_TYPE_IF_MASK"
            DevstatTypePass -> "DEVSTAT_TYPE_PASS"
        }

    public open fun clone(): DevstatTypeFlags = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatTypeFlags =
            when (value) {
                DevstatTypeFlags.DevstatTypeDirect.value -> DevstatTypeFlags.DevstatTypeDirect
                DevstatTypeFlags.DevstatTypeSequential.value -> DevstatTypeFlags.DevstatTypeSequential
                DevstatTypeFlags.DevstatTypePrinter.value -> DevstatTypeFlags.DevstatTypePrinter
                DevstatTypeFlags.DevstatTypeProcessor.value -> DevstatTypeFlags.DevstatTypeProcessor
                DevstatTypeFlags.DevstatTypeWorm.value -> DevstatTypeFlags.DevstatTypeWorm
                DevstatTypeFlags.DevstatTypeCdrom.value -> DevstatTypeFlags.DevstatTypeCdrom
                DevstatTypeFlags.DevstatTypeScanner.value -> DevstatTypeFlags.DevstatTypeScanner
                DevstatTypeFlags.DevstatTypeOptical.value -> DevstatTypeFlags.DevstatTypeOptical
                DevstatTypeFlags.DevstatTypeChanger.value -> DevstatTypeFlags.DevstatTypeChanger
                DevstatTypeFlags.DevstatTypeComm.value -> DevstatTypeFlags.DevstatTypeComm
                DevstatTypeFlags.DevstatTypeAsc0.value -> DevstatTypeFlags.DevstatTypeAsc0
                DevstatTypeFlags.DevstatTypeAsc1.value -> DevstatTypeFlags.DevstatTypeAsc1
                DevstatTypeFlags.DevstatTypeStorarray.value -> DevstatTypeFlags.DevstatTypeStorarray
                DevstatTypeFlags.DevstatTypeEnclosure.value -> DevstatTypeFlags.DevstatTypeEnclosure
                DevstatTypeFlags.DevstatTypeFloppy.value -> DevstatTypeFlags.DevstatTypeFloppy
                DevstatTypeFlags.DevstatTypeMask.value -> DevstatTypeFlags.DevstatTypeMask
                DevstatTypeFlags.DevstatTypeIfScsi.value -> DevstatTypeFlags.DevstatTypeIfScsi
                DevstatTypeFlags.DevstatTypeIfIde.value -> DevstatTypeFlags.DevstatTypeIfIde
                DevstatTypeFlags.DevstatTypeIfOther.value -> DevstatTypeFlags.DevstatTypeIfOther
                DevstatTypeFlags.DevstatTypeIfMask.value -> DevstatTypeFlags.DevstatTypeIfMask
                DevstatTypeFlags.DevstatTypePass.value -> DevstatTypeFlags.DevstatTypePass
                else -> throw IllegalArgumentException("Invalid DevstatTypeFlags discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatTypeFlags> =
            TransparentTypeLayout<DevstatTypeFlags, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DevstatMetric(
    public val value: kotlin.UInt,
) {
    public data object DsmNone : DevstatMetric(0u)
    public data object DsmTotalBytes : DevstatMetric(DsmNone.value + 1u)
    public data object DsmTotalBytesRead : DevstatMetric(DsmTotalBytes.value + 1u)
    public data object DsmTotalBytesWrite : DevstatMetric(DsmTotalBytesRead.value + 1u)
    public data object DsmTotalTransfers : DevstatMetric(DsmTotalBytesWrite.value + 1u)
    public data object DsmTotalTransfersRead : DevstatMetric(DsmTotalTransfers.value + 1u)
    public data object DsmTotalTransfersWrite : DevstatMetric(DsmTotalTransfersRead.value + 1u)
    public data object DsmTotalTransfersOther : DevstatMetric(DsmTotalTransfersWrite.value + 1u)
    public data object DsmTotalBlocks : DevstatMetric(DsmTotalTransfersOther.value + 1u)
    public data object DsmTotalBlocksRead : DevstatMetric(DsmTotalBlocks.value + 1u)
    public data object DsmTotalBlocksWrite : DevstatMetric(DsmTotalBlocksRead.value + 1u)
    public data object DsmKbPerTransfer : DevstatMetric(DsmTotalBlocksWrite.value + 1u)
    public data object DsmKbPerTransferRead : DevstatMetric(DsmKbPerTransfer.value + 1u)
    public data object DsmKbPerTransferWrite : DevstatMetric(DsmKbPerTransferRead.value + 1u)
    public data object DsmTransfersPerSecond : DevstatMetric(DsmKbPerTransferWrite.value + 1u)
    public data object DsmTransfersPerSecondRead : DevstatMetric(DsmTransfersPerSecond.value + 1u)
    public data object DsmTransfersPerSecondWrite : DevstatMetric(DsmTransfersPerSecondRead.value + 1u)
    public data object DsmTransfersPerSecondOther : DevstatMetric(DsmTransfersPerSecondWrite.value + 1u)
    public data object DsmMbPerSecond : DevstatMetric(DsmTransfersPerSecondOther.value + 1u)
    public data object DsmMbPerSecondRead : DevstatMetric(DsmMbPerSecond.value + 1u)
    public data object DsmMbPerSecondWrite : DevstatMetric(DsmMbPerSecondRead.value + 1u)
    public data object DsmBlocksPerSecond : DevstatMetric(DsmMbPerSecondWrite.value + 1u)
    public data object DsmBlocksPerSecondRead : DevstatMetric(DsmBlocksPerSecond.value + 1u)
    public data object DsmBlocksPerSecondWrite : DevstatMetric(DsmBlocksPerSecondRead.value + 1u)
    public data object DsmMsPerTransaction : DevstatMetric(DsmBlocksPerSecondWrite.value + 1u)
    public data object DsmMsPerTransactionRead : DevstatMetric(DsmMsPerTransaction.value + 1u)
    public data object DsmMsPerTransactionWrite : DevstatMetric(DsmMsPerTransactionRead.value + 1u)
    public data object DsmSkip : DevstatMetric(DsmMsPerTransactionWrite.value + 1u)
    public data object DsmTotalBytesFree : DevstatMetric(DsmSkip.value + 1u)
    public data object DsmTotalTransfersFree : DevstatMetric(DsmTotalBytesFree.value + 1u)
    public data object DsmTotalBlocksFree : DevstatMetric(DsmTotalTransfersFree.value + 1u)
    public data object DsmKbPerTransferFree : DevstatMetric(DsmTotalBlocksFree.value + 1u)
    public data object DsmMbPerSecondFree : DevstatMetric(DsmKbPerTransferFree.value + 1u)
    public data object DsmTransfersPerSecondFree : DevstatMetric(DsmMbPerSecondFree.value + 1u)
    public data object DsmBlocksPerSecondFree : DevstatMetric(DsmTransfersPerSecondFree.value + 1u)
    public data object DsmMsPerTransactionOther : DevstatMetric(DsmBlocksPerSecondFree.value + 1u)
    public data object DsmMsPerTransactionFree : DevstatMetric(DsmMsPerTransactionOther.value + 1u)
    public data object DsmBusyPct : DevstatMetric(DsmMsPerTransactionFree.value + 1u)
    public data object DsmQueueLength : DevstatMetric(DsmBusyPct.value + 1u)
    public data object DsmTotalDuration : DevstatMetric(DsmQueueLength.value + 1u)
    public data object DsmTotalDurationRead : DevstatMetric(DsmTotalDuration.value + 1u)
    public data object DsmTotalDurationWrite : DevstatMetric(DsmTotalDurationRead.value + 1u)
    public data object DsmTotalDurationFree : DevstatMetric(DsmTotalDurationWrite.value + 1u)
    public data object DsmTotalDurationOther : DevstatMetric(DsmTotalDurationFree.value + 1u)
    public data object DsmTotalBusyTime : DevstatMetric(DsmTotalDurationOther.value + 1u)
    public data object DsmMax : DevstatMetric(DsmTotalBusyTime.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DsmNone -> "DSM_NONE"
            DsmTotalBytes -> "DSM_TOTAL_BYTES"
            DsmTotalBytesRead -> "DSM_TOTAL_BYTES_READ"
            DsmTotalBytesWrite -> "DSM_TOTAL_BYTES_WRITE"
            DsmTotalTransfers -> "DSM_TOTAL_TRANSFERS"
            DsmTotalTransfersRead -> "DSM_TOTAL_TRANSFERS_READ"
            DsmTotalTransfersWrite -> "DSM_TOTAL_TRANSFERS_WRITE"
            DsmTotalTransfersOther -> "DSM_TOTAL_TRANSFERS_OTHER"
            DsmTotalBlocks -> "DSM_TOTAL_BLOCKS"
            DsmTotalBlocksRead -> "DSM_TOTAL_BLOCKS_READ"
            DsmTotalBlocksWrite -> "DSM_TOTAL_BLOCKS_WRITE"
            DsmKbPerTransfer -> "DSM_KB_PER_TRANSFER"
            DsmKbPerTransferRead -> "DSM_KB_PER_TRANSFER_READ"
            DsmKbPerTransferWrite -> "DSM_KB_PER_TRANSFER_WRITE"
            DsmTransfersPerSecond -> "DSM_TRANSFERS_PER_SECOND"
            DsmTransfersPerSecondRead -> "DSM_TRANSFERS_PER_SECOND_READ"
            DsmTransfersPerSecondWrite -> "DSM_TRANSFERS_PER_SECOND_WRITE"
            DsmTransfersPerSecondOther -> "DSM_TRANSFERS_PER_SECOND_OTHER"
            DsmMbPerSecond -> "DSM_MB_PER_SECOND"
            DsmMbPerSecondRead -> "DSM_MB_PER_SECOND_READ"
            DsmMbPerSecondWrite -> "DSM_MB_PER_SECOND_WRITE"
            DsmBlocksPerSecond -> "DSM_BLOCKS_PER_SECOND"
            DsmBlocksPerSecondRead -> "DSM_BLOCKS_PER_SECOND_READ"
            DsmBlocksPerSecondWrite -> "DSM_BLOCKS_PER_SECOND_WRITE"
            DsmMsPerTransaction -> "DSM_MS_PER_TRANSACTION"
            DsmMsPerTransactionRead -> "DSM_MS_PER_TRANSACTION_READ"
            DsmMsPerTransactionWrite -> "DSM_MS_PER_TRANSACTION_WRITE"
            DsmSkip -> "DSM_SKIP"
            DsmTotalBytesFree -> "DSM_TOTAL_BYTES_FREE"
            DsmTotalTransfersFree -> "DSM_TOTAL_TRANSFERS_FREE"
            DsmTotalBlocksFree -> "DSM_TOTAL_BLOCKS_FREE"
            DsmKbPerTransferFree -> "DSM_KB_PER_TRANSFER_FREE"
            DsmMbPerSecondFree -> "DSM_MB_PER_SECOND_FREE"
            DsmTransfersPerSecondFree -> "DSM_TRANSFERS_PER_SECOND_FREE"
            DsmBlocksPerSecondFree -> "DSM_BLOCKS_PER_SECOND_FREE"
            DsmMsPerTransactionOther -> "DSM_MS_PER_TRANSACTION_OTHER"
            DsmMsPerTransactionFree -> "DSM_MS_PER_TRANSACTION_FREE"
            DsmBusyPct -> "DSM_BUSY_PCT"
            DsmQueueLength -> "DSM_QUEUE_LENGTH"
            DsmTotalDuration -> "DSM_TOTAL_DURATION"
            DsmTotalDurationRead -> "DSM_TOTAL_DURATION_READ"
            DsmTotalDurationWrite -> "DSM_TOTAL_DURATION_WRITE"
            DsmTotalDurationFree -> "DSM_TOTAL_DURATION_FREE"
            DsmTotalDurationOther -> "DSM_TOTAL_DURATION_OTHER"
            DsmTotalBusyTime -> "DSM_TOTAL_BUSY_TIME"
            DsmMax -> "DSM_MAX"
        }

    public open fun clone(): DevstatMetric = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatMetric =
            when (value) {
                DevstatMetric.DsmNone.value -> DevstatMetric.DsmNone
                DevstatMetric.DsmTotalBytes.value -> DevstatMetric.DsmTotalBytes
                DevstatMetric.DsmTotalBytesRead.value -> DevstatMetric.DsmTotalBytesRead
                DevstatMetric.DsmTotalBytesWrite.value -> DevstatMetric.DsmTotalBytesWrite
                DevstatMetric.DsmTotalTransfers.value -> DevstatMetric.DsmTotalTransfers
                DevstatMetric.DsmTotalTransfersRead.value -> DevstatMetric.DsmTotalTransfersRead
                DevstatMetric.DsmTotalTransfersWrite.value -> DevstatMetric.DsmTotalTransfersWrite
                DevstatMetric.DsmTotalTransfersOther.value -> DevstatMetric.DsmTotalTransfersOther
                DevstatMetric.DsmTotalBlocks.value -> DevstatMetric.DsmTotalBlocks
                DevstatMetric.DsmTotalBlocksRead.value -> DevstatMetric.DsmTotalBlocksRead
                DevstatMetric.DsmTotalBlocksWrite.value -> DevstatMetric.DsmTotalBlocksWrite
                DevstatMetric.DsmKbPerTransfer.value -> DevstatMetric.DsmKbPerTransfer
                DevstatMetric.DsmKbPerTransferRead.value -> DevstatMetric.DsmKbPerTransferRead
                DevstatMetric.DsmKbPerTransferWrite.value -> DevstatMetric.DsmKbPerTransferWrite
                DevstatMetric.DsmTransfersPerSecond.value -> DevstatMetric.DsmTransfersPerSecond
                DevstatMetric.DsmTransfersPerSecondRead.value -> DevstatMetric.DsmTransfersPerSecondRead
                DevstatMetric.DsmTransfersPerSecondWrite.value -> DevstatMetric.DsmTransfersPerSecondWrite
                DevstatMetric.DsmTransfersPerSecondOther.value -> DevstatMetric.DsmTransfersPerSecondOther
                DevstatMetric.DsmMbPerSecond.value -> DevstatMetric.DsmMbPerSecond
                DevstatMetric.DsmMbPerSecondRead.value -> DevstatMetric.DsmMbPerSecondRead
                DevstatMetric.DsmMbPerSecondWrite.value -> DevstatMetric.DsmMbPerSecondWrite
                DevstatMetric.DsmBlocksPerSecond.value -> DevstatMetric.DsmBlocksPerSecond
                DevstatMetric.DsmBlocksPerSecondRead.value -> DevstatMetric.DsmBlocksPerSecondRead
                DevstatMetric.DsmBlocksPerSecondWrite.value -> DevstatMetric.DsmBlocksPerSecondWrite
                DevstatMetric.DsmMsPerTransaction.value -> DevstatMetric.DsmMsPerTransaction
                DevstatMetric.DsmMsPerTransactionRead.value -> DevstatMetric.DsmMsPerTransactionRead
                DevstatMetric.DsmMsPerTransactionWrite.value -> DevstatMetric.DsmMsPerTransactionWrite
                DevstatMetric.DsmSkip.value -> DevstatMetric.DsmSkip
                DevstatMetric.DsmTotalBytesFree.value -> DevstatMetric.DsmTotalBytesFree
                DevstatMetric.DsmTotalTransfersFree.value -> DevstatMetric.DsmTotalTransfersFree
                DevstatMetric.DsmTotalBlocksFree.value -> DevstatMetric.DsmTotalBlocksFree
                DevstatMetric.DsmKbPerTransferFree.value -> DevstatMetric.DsmKbPerTransferFree
                DevstatMetric.DsmMbPerSecondFree.value -> DevstatMetric.DsmMbPerSecondFree
                DevstatMetric.DsmTransfersPerSecondFree.value -> DevstatMetric.DsmTransfersPerSecondFree
                DevstatMetric.DsmBlocksPerSecondFree.value -> DevstatMetric.DsmBlocksPerSecondFree
                DevstatMetric.DsmMsPerTransactionOther.value -> DevstatMetric.DsmMsPerTransactionOther
                DevstatMetric.DsmMsPerTransactionFree.value -> DevstatMetric.DsmMsPerTransactionFree
                DevstatMetric.DsmBusyPct.value -> DevstatMetric.DsmBusyPct
                DevstatMetric.DsmQueueLength.value -> DevstatMetric.DsmQueueLength
                DevstatMetric.DsmTotalDuration.value -> DevstatMetric.DsmTotalDuration
                DevstatMetric.DsmTotalDurationRead.value -> DevstatMetric.DsmTotalDurationRead
                DevstatMetric.DsmTotalDurationWrite.value -> DevstatMetric.DsmTotalDurationWrite
                DevstatMetric.DsmTotalDurationFree.value -> DevstatMetric.DsmTotalDurationFree
                DevstatMetric.DsmTotalDurationOther.value -> DevstatMetric.DsmTotalDurationOther
                DevstatMetric.DsmTotalBusyTime.value -> DevstatMetric.DsmTotalBusyTime
                DevstatMetric.DsmMax.value -> DevstatMetric.DsmMax
                else -> throw IllegalArgumentException("Invalid DevstatMetric discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatMetric> =
            TransparentTypeLayout<DevstatMetric, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DevstatSelectMode(
    public val value: kotlin.UInt,
) {
    public data object DsSelectAdd : DevstatSelectMode(0u)
    public data object DsSelectOnly : DevstatSelectMode(DsSelectAdd.value + 1u)
    public data object DsSelectRemove : DevstatSelectMode(DsSelectOnly.value + 1u)
    public data object DsSelectAddonly : DevstatSelectMode(DsSelectRemove.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            DsSelectAdd -> "DS_SELECT_ADD"
            DsSelectOnly -> "DS_SELECT_ONLY"
            DsSelectRemove -> "DS_SELECT_REMOVE"
            DsSelectAddonly -> "DS_SELECT_ADDONLY"
        }

    public open fun clone(): DevstatSelectMode = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): DevstatSelectMode =
            when (value) {
                DevstatSelectMode.DsSelectAdd.value -> DevstatSelectMode.DsSelectAdd
                DevstatSelectMode.DsSelectOnly.value -> DevstatSelectMode.DsSelectOnly
                DevstatSelectMode.DsSelectRemove.value -> DevstatSelectMode.DsSelectRemove
                DevstatSelectMode.DsSelectAddonly.value -> DevstatSelectMode.DsSelectAddonly
                else -> throw IllegalArgumentException("Invalid DevstatSelectMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DevstatSelectMode> =
            TransparentTypeLayout<DevstatSelectMode, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class Dot3Vendors(
    public val value: kotlin.UInt,
) {
    public data object Dot3VendorAmd : Dot3Vendors(1u)
    public data object Dot3VendorIntel : Dot3Vendors(2u)
    public data object Dot3VendorNational : Dot3Vendors(4u)
    public data object Dot3VendorFujitsu : Dot3Vendors(5u)
    public data object Dot3VendorDigital : Dot3Vendors(6u)
    public data object Dot3VendorWesternDigital : Dot3Vendors(7u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): kotlin.UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): kotlin.UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): kotlin.ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Dot3VendorAmd -> "dot3VendorAMD"
            Dot3VendorIntel -> "dot3VendorIntel"
            Dot3VendorNational -> "dot3VendorNational"
            Dot3VendorFujitsu -> "dot3VendorFujitsu"
            Dot3VendorDigital -> "dot3VendorDigital"
            Dot3VendorWesternDigital -> "dot3VendorWesternDigital"
        }

    public open fun clone(): Dot3Vendors = this

    public companion object {
        public fun fromValue(value: kotlin.UInt): Dot3Vendors =
            when (value) {
                Dot3Vendors.Dot3VendorAmd.value -> Dot3Vendors.Dot3VendorAmd
                Dot3Vendors.Dot3VendorIntel.value -> Dot3Vendors.Dot3VendorIntel
                Dot3Vendors.Dot3VendorNational.value -> Dot3Vendors.Dot3VendorNational
                Dot3Vendors.Dot3VendorFujitsu.value -> Dot3Vendors.Dot3VendorFujitsu
                Dot3Vendors.Dot3VendorDigital.value -> Dot3Vendors.Dot3VendorDigital
                Dot3Vendors.Dot3VendorWesternDigital.value -> Dot3Vendors.Dot3VendorWesternDigital
                else -> throw IllegalArgumentException("Invalid Dot3Vendors discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<Dot3Vendors> =
            TransparentTypeLayout<Dot3Vendors, kotlin.UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}
