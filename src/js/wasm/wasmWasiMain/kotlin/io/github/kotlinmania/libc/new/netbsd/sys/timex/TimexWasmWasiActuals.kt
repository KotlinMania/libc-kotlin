@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.netbsd.sys.timex

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewNetbsdSysTimexNtpGettime")
private external fun wasiLibcNewNetbsdSysTimexNtpGettime(p0: Int): Int

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasiLibcNewNetbsdSysTimexNtpGettime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdSysTimexNtpAdjtime")
private external fun wasiLibcNewNetbsdSysTimexNtpAdjtime(p0: Int): Int

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasiLibcNewNetbsdSysTimexNtpAdjtime(buf.rawAddress.toInt()).toCInt()
