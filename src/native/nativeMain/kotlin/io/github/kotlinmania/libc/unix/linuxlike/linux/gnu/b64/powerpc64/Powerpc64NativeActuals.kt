@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.powerpc64

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.powerpc64.cinterop.libcUnixLinuxlikeLinuxGnuB64Powerpc64Getcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.powerpc64.cinterop.libcUnixLinuxlikeLinuxGnuB64Powerpc64Makecontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.powerpc64.cinterop.libcUnixLinuxlikeLinuxGnuB64Powerpc64Setcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.powerpc64.cinterop.libcUnixLinuxlikeLinuxGnuB64Powerpc64Swapcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.powerpc64.cinterop.libcUnixLinuxlikeLinuxGnuB64Powerpc64Sysctl
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun sysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    libcUnixLinuxlikeLinuxGnuB64Powerpc64Sysctl(name.rawAddress.toCPointer<ByteVar>(), namelen.toInt(), oldp.rawAddress.toCPointer<ByteVar>(), oldlenp.rawAddress.toCPointer<ByteVar>(), newp.rawAddress.toCPointer<ByteVar>(), newlen.toULong()).toCInt()

public actual fun getcontext(ucp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64Powerpc64Getcontext(ucp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setcontext(ucp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64Powerpc64Setcontext(ucp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun swapcontext(oucp: MutPtr, ucp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64Powerpc64Swapcontext(oucp.rawAddress.toCPointer<ByteVar>(), ucp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    libcUnixLinuxlikeLinuxGnuB64Powerpc64Makecontext(ucp.rawAddress.toCPointer<ByteVar>(), func.rawAddress.toCPointer<ByteVar>(), argc.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}
