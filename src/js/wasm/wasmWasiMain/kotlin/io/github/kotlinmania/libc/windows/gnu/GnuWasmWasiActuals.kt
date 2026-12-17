@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.windows.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.windows.SizeT
import io.github.kotlinmania.libc.windows.WcharT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcWindowsGnuStrcasecmp")
private external fun wasiLibcWindowsGnuStrcasecmp(p0: Int, p1: Int): Int

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasiLibcWindowsGnuStrcasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGnuStrncasecmp")
private external fun wasiLibcWindowsGnuStrncasecmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasiLibcWindowsGnuStrncasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGnuWmemchr")
private external fun wasiLibcWindowsGnuWmemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsGnuWmemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())
