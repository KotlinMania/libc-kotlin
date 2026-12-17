@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.semaphore

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtSemaphoreSemInit")
private external fun wasiLibcNewQurtSemaphoreSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcNewQurtSemaphoreSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemaphoreSemDestroy")
private external fun wasiLibcNewQurtSemaphoreSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcNewQurtSemaphoreSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemaphoreSemWait")
private external fun wasiLibcNewQurtSemaphoreSemWait(p0: Int): Int

public actual fun semWait(sem: MutPtr): CInt =
    wasiLibcNewQurtSemaphoreSemWait(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemaphoreSemTrywait")
private external fun wasiLibcNewQurtSemaphoreSemTrywait(p0: Int): Int

public actual fun semTrywait(sem: MutPtr): CInt =
    wasiLibcNewQurtSemaphoreSemTrywait(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemaphoreSemPost")
private external fun wasiLibcNewQurtSemaphoreSemPost(p0: Int): Int

public actual fun semPost(sem: MutPtr): CInt =
    wasiLibcNewQurtSemaphoreSemPost(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemaphoreSemGetvalue")
private external fun wasiLibcNewQurtSemaphoreSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcNewQurtSemaphoreSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()
