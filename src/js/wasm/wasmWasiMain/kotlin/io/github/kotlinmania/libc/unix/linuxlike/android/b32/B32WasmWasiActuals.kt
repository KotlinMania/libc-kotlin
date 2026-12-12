@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.android.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidB32Timegm64")
private external fun wasiLibcUnixLinuxlikeAndroidB32Timegm64(p0: Int): Long

public actual fun timegm64(tm: ConstPtr): Time64T =
    wasiLibcUnixLinuxlikeAndroidB32Timegm64(tm.rawAddress.toInt())
