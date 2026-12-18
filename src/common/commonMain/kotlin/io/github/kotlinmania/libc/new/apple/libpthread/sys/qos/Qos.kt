// port-lint: source new/apple/libpthread/sys/qos.rs
package io.github.kotlinmania.libc.new.apple.libpthread.sys.qos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// Header: `sys / qos.h`
//
// <https://github.com/apple-oss-distributions/libpthread/blob/main/include/sys/qos.h>

public sealed class QosClassT(
    public val value: UInt,
) {
    public data object QosClassUserInteractive : QosClassT(0x21u)
    public data object QosClassUserInitiated : QosClassT(0x19u)
    public data object QosClassDefault : QosClassT(0x15u)
    public data object QosClassUtility : QosClassT(0x11u)
    public data object QosClassBackground : QosClassT(0x09u)
    public data object QosClassUnspecified : QosClassT(0x00u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            QosClassUserInteractive -> "QOS_CLASS_USER_INTERACTIVE"
            QosClassUserInitiated -> "QOS_CLASS_USER_INITIATED"
            QosClassDefault -> "QOS_CLASS_DEFAULT"
            QosClassUtility -> "QOS_CLASS_UTILITY"
            QosClassBackground -> "QOS_CLASS_BACKGROUND"
            QosClassUnspecified -> "QOS_CLASS_UNSPECIFIED"
        }

    public open fun clone(): QosClassT = this

    public companion object {
        public fun fromValue(value: UInt): QosClassT =
            when (value) {
                QosClassT.QosClassUserInteractive.value -> QosClassT.QosClassUserInteractive
                QosClassT.QosClassUserInitiated.value -> QosClassT.QosClassUserInitiated
                QosClassT.QosClassDefault.value -> QosClassT.QosClassDefault
                QosClassT.QosClassUtility.value -> QosClassT.QosClassUtility
                QosClassT.QosClassBackground.value -> QosClassT.QosClassBackground
                QosClassT.QosClassUnspecified.value -> QosClassT.QosClassUnspecified
                else -> throw IllegalArgumentException("Invalid QosClassT discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<QosClassT> =
            TransparentTypeLayout<QosClassT, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}
