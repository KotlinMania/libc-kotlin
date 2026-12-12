@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.android.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidB64SystemPropertyWait")
private external fun wasiLibcUnixLinuxlikeAndroidB64SystemPropertyWait(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun systemPropertyWait(pi: ConstPtr, oldSerial: UInt, newSerialPtr: MutPtr, relativeTimeout: ConstPtr): Boolean =
    (wasiLibcUnixLinuxlikeAndroidB64SystemPropertyWait(pi.rawAddress.toInt(), oldSerial.toInt(), newSerialPtr.rawAddress.toInt(), relativeTimeout.rawAddress.toInt()) != 0)
