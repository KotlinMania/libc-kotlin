@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.stacknp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadStackNpPthreadStackFrameDecodeNp")
private external fun wasiLibcNewAppleLibpthreadPthreadStackNpPthreadStackFrameDecodeNp(p0: Long, p1: Int): Long

public actual fun pthreadStackFrameDecodeNp(frameAddr: UintptrT, returnAddr: MutPtr): UintptrT =
    wasiLibcNewAppleLibpthreadPthreadStackNpPthreadStackFrameDecodeNp(frameAddr.toLong(), returnAddr.rawAddress.toInt()).toULong().toUsize()
