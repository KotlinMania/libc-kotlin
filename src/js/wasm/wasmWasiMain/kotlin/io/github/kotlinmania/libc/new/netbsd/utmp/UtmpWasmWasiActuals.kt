@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.netbsd.utmp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpUtmpname")
private external fun wasiLibcNewNetbsdUtmpUtmpname(p0: Int): Int

public actual fun utmpname(file: ConstPtr): CInt =
    wasiLibcNewNetbsdUtmpUtmpname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpSetutent")
private external fun wasiLibcNewNetbsdUtmpSetutent()

public actual fun setutent() {
    wasiLibcNewNetbsdUtmpSetutent()
}

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpGetutent")
private external fun wasiLibcNewNetbsdUtmpGetutent(): Int

public actual fun getutent(): MutPtr =
    MutPtr(wasiLibcNewNetbsdUtmpGetutent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpEndutent")
private external fun wasiLibcNewNetbsdUtmpEndutent()

public actual fun endutent() {
    wasiLibcNewNetbsdUtmpEndutent()
}
