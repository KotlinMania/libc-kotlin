@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.apple.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleB32Exchangedata")
private external fun wasiLibcUnixBsdAppleB32Exchangedata(p0: Int, p1: Int, p2: Long): Int

public actual fun exchangedata(path1: ConstPtr, path2: ConstPtr, options: CUlong): CInt =
    wasiLibcUnixBsdAppleB32Exchangedata(path1.rawAddress.toInt(), path2.rawAddress.toInt(), options.toLong()).toCInt()
