@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b32.x86

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB32X86Getcontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB32X86Getcontext(p0: Int): Int

public actual fun getcontext(ucp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuB32X86Getcontext(ucp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB32X86Setcontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB32X86Setcontext(p0: Int): Int

public actual fun setcontext(ucp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuB32X86Setcontext(ucp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB32X86Makecontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB32X86Makecontext(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long)

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    wasiLibcUnixLinuxlikeLinuxGnuB32X86Makecontext(ucp.rawAddress.toInt(), func.rawAddress.toInt(), argc.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuB32X86Swapcontext")
private external fun wasiLibcUnixLinuxlikeLinuxGnuB32X86Swapcontext(p0: Int, p1: Int): Int

public actual fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuB32X86Swapcontext(uocp.rawAddress.toInt(), ucp.rawAddress.toInt()).toCInt()
