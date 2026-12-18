@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB64Aarch64Sysctl")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Sysctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun sysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Sysctl(name.rawAddress.toInt(), namelen.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB64Aarch64Getcontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Getcontext(p0: Int): Int

public actual fun getcontext(ucp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Getcontext(ucp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB64Aarch64Setcontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Setcontext(p0: Int): Int

public actual fun setcontext(ucp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Setcontext(ucp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB64Aarch64Makecontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Makecontext(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long)

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Makecontext(ucp.rawAddress.toInt(), func.rawAddress.toInt(), argc.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB64Aarch64Swapcontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Swapcontext(p0: Int, p1: Int): Int

public actual fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuB64Aarch64Swapcontext(uocp.rawAddress.toInt(), ucp.rawAddress.toInt()).toCInt()
