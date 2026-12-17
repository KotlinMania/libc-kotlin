@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.netbsd.utmpx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.UidT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxSetutxent")
private external fun wasiLibcNewNetbsdUtmpxSetutxent()

public actual fun setutxent() {
    wasiLibcNewNetbsdUtmpxSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxEndutxent")
private external fun wasiLibcNewNetbsdUtmpxEndutxent()

public actual fun endutxent() {
    wasiLibcNewNetbsdUtmpxEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxGetutxent")
private external fun wasiLibcNewNetbsdUtmpxGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcNewNetbsdUtmpxGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxGetutxid")
private external fun wasiLibcNewNetbsdUtmpxGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewNetbsdUtmpxGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxGetutxline")
private external fun wasiLibcNewNetbsdUtmpxGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewNetbsdUtmpxGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxPututxline")
private external fun wasiLibcNewNetbsdUtmpxPututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewNetbsdUtmpxPututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxUpdwtmpx")
private external fun wasiLibcNewNetbsdUtmpxUpdwtmpx(p0: Int, p1: Int): Int

public actual fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt =
    wasiLibcNewNetbsdUtmpxUpdwtmpx(file.rawAddress.toInt(), ut.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxGetlastlogx")
private external fun wasiLibcNewNetbsdUtmpxGetlastlogx(p0: Int, p1: Int, p2: Int): Int

public actual fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr =
    MutPtr(wasiLibcNewNetbsdUtmpxGetlastlogx(fname.rawAddress.toInt(), uid.toInt(), ll.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxUpdlastlogx")
private external fun wasiLibcNewNetbsdUtmpxUpdlastlogx(p0: Int, p1: Int, p2: Int): Int

public actual fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt =
    wasiLibcNewNetbsdUtmpxUpdlastlogx(fname.rawAddress.toInt(), uid.toInt(), ll.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxGetutmp")
private external fun wasiLibcNewNetbsdUtmpxGetutmp(p0: Int, p1: Int)

public actual fun getutmp(ux: ConstPtr, u: MutPtr) {
    wasiLibcNewNetbsdUtmpxGetutmp(ux.rawAddress.toInt(), u.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxGetutmpx")
private external fun wasiLibcNewNetbsdUtmpxGetutmpx(p0: Int, p1: Int)

public actual fun getutmpx(u: ConstPtr, ux: MutPtr) {
    wasiLibcNewNetbsdUtmpxGetutmpx(u.rawAddress.toInt(), ux.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewNetbsdUtmpxUtmpxname")
private external fun wasiLibcNewNetbsdUtmpxUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcNewNetbsdUtmpxUtmpxname(file.rawAddress.toInt()).toCInt()
