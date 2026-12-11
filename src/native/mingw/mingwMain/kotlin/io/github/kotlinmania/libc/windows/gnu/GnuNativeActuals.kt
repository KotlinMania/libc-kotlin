@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.windows.gnu

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.windows.SizeT
import io.github.kotlinmania.libc.windows.WcharT
import io.github.kotlinmania.libc.windows.gnu.cinterop.libcWindowsGnuMingwMainExternStrcasecmp
import io.github.kotlinmania.libc.windows.gnu.cinterop.libcWindowsGnuMingwMainExternStrncasecmp
import io.github.kotlinmania.libc.windows.gnu.cinterop.libcWindowsGnuMingwMainExternWmemchr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externStrcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    libcWindowsGnuMingwMainExternStrcasecmp(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>())

internal fun externStrncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    libcWindowsGnuMingwMainExternStrncasecmp(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>(), n)

internal fun externWmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(libcWindowsGnuMingwMainExternWmemchr(cx.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)
