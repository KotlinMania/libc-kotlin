@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.dlfcn

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtDlfcnDlopen")
private external fun wasiLibcNewQurtDlfcnDlopen(p0: Int, p1: Int): Int

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasiLibcNewQurtDlfcnDlopen(filename.rawAddress.toInt(), flag.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtDlfcnDlclose")
private external fun wasiLibcNewQurtDlfcnDlclose(p0: Int): Int

public actual fun dlclose(handle: MutPtr): CInt =
    wasiLibcNewQurtDlfcnDlclose(handle.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtDlfcnDlsym")
private external fun wasiLibcNewQurtDlfcnDlsym(p0: Int, p1: Int): Int

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtDlfcnDlsym(handle.rawAddress.toInt(), symbol.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtDlfcnDlerror")
private external fun wasiLibcNewQurtDlfcnDlerror(): Int

public actual fun dlerror(): MutPtr =
    MutPtr(wasiLibcNewQurtDlfcnDlerror().toUInt().toLong())
