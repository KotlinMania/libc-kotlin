@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.errno

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtErrnoErrnoLocation")
private external fun wasiLibcNewQurtErrnoErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcNewQurtErrnoErrnoLocation().toUInt().toLong())
