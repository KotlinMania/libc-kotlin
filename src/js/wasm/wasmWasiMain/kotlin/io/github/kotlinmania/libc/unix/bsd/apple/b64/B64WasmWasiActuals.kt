@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.apple.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleB64Exchangedata")
private external fun wasiLibcUnixBsdAppleB64Exchangedata(p0: Int, p1: Int, p2: Int): Int

public actual fun exchangedata(path1: ConstPtr, path2: ConstPtr, options: CUint): CInt =
    wasiLibcUnixBsdAppleB64Exchangedata(path1.rawAddress.toInt(), path2.rawAddress.toInt(), options.toInt()).toCInt()
