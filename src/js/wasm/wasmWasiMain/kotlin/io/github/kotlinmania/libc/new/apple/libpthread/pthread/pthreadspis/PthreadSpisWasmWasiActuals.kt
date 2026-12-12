@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.pthreadspis

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadPthreadSpisPthreadCreateFromMachThread")
private external fun wasiLibcNewAppleLibpthreadPthreadPthreadSpisPthreadCreateFromMachThread(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreateFromMachThread(thread: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcNewAppleLibpthreadPthreadPthreadSpisPthreadCreateFromMachThread(thread.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt())
