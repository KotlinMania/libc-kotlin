@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.aix.powerpc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixAixPowerpc64Getsystemcfg")
private external fun wasiLibcUnixAixPowerpc64Getsystemcfg(p0: Int): Long

public actual fun getsystemcfg(label: CInt): CUlong =
    wasiLibcUnixAixPowerpc64Getsystemcfg(label).toULong()
