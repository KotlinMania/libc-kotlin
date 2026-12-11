@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.cinterop.libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternGetcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.cinterop.libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternMakecontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.cinterop.libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternSetcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.cinterop.libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternSwapcontext
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.cinterop.libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternSysctl
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externSysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternSysctl(name.rawAddress.toCPointer<ByteVar>(), namelen, oldp.rawAddress.toCPointer<ByteVar>(), oldlenp.rawAddress.toCPointer<ByteVar>(), newp.rawAddress.toCPointer<ByteVar>(), newlen)

internal fun externGetcontext(ucp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternGetcontext(ucp.rawAddress.toCPointer<ByteVar>())

internal fun externSetcontext(ucp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternSetcontext(ucp.rawAddress.toCPointer<ByteVar>())

internal fun externMakecontext(ucp: MutPtr, func: SigactionSaRestorerCallback, argc: CInt, vararg variadicArgs: Long) {
    libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternMakecontext(ucp.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), argc, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

internal fun externSwapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuB64Aarch64LinuxArm64mainExternSwapcontext(uocp.rawAddress.toCPointer<ByteVar>(), ucp.rawAddress.toCPointer<ByteVar>())
