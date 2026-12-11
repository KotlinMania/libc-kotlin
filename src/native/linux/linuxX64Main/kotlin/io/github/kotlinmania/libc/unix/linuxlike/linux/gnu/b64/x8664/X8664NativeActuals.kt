@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.cinterop.libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternGetcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.cinterop.libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternMakecontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.cinterop.libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternSetcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.cinterop.libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternSwapcontext
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externGetcontext(ucp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternGetcontext(ucp.rawAddress.toCPointer<ByteVar>())

internal fun externSetcontext(ucp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternSetcontext(ucp.rawAddress.toCPointer<ByteVar>())

internal fun externMakecontext(ucp: MutPtr, func: SigactionSaRestorerCallback, argc: CInt, vararg variadicArgs: Long) {
    libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternMakecontext(ucp.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), argc, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

internal fun externSwapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64X8664LinuxX64mainExternSwapcontext(uocp.rawAddress.toCPointer<ByteVar>(), ucp.rawAddress.toCPointer<ByteVar>())
