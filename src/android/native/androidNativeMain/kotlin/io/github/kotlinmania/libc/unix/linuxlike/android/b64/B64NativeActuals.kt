@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.android.b64

import io.github.kotlinmania.libc.unix.linuxlike.android.b64.cinterop.libcUnixLinuxlikeAndroidB64AndroidNativeMainExternSystemPropertyWait
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externSystemPropertyWait(pi: ConstPtr, oldSerial: UInt, newSerialPtr: MutPtr, relativeTimeout: ConstPtr): Boolean =
    libcUnixLinuxlikeAndroidB64AndroidNativeMainExternSystemPropertyWait(pi.rawAddress.toCPointer<ByteVar>(), oldSerial, newSerialPtr.rawAddress.toCPointer<ByteVar>(), relativeTimeout.rawAddress.toCPointer<ByteVar>())
