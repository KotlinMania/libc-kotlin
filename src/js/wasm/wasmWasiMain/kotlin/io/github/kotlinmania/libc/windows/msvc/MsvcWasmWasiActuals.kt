@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.windows.msvc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.windows.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcWindowsMsvcStricmp")
private external fun wasiLibcWindowsMsvcStricmp(p0: Int, p1: Int): Int

public actual fun stricmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasiLibcWindowsMsvcStricmp(s1.rawAddress.toInt(), s2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsMsvcStrnicmp")
private external fun wasiLibcWindowsMsvcStrnicmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strnicmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasiLibcWindowsMsvcStrnicmp(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsMsvcMemccpy")
private external fun wasiLibcWindowsMsvcMemccpy(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, count: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsMsvcMemccpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), c.toInt(), count.toLong()).toUInt().toLong())
