@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.sys.stat

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtSysStatStat")
private external fun wasiLibcNewQurtSysStatStat(p0: Int, p1: Int): Int

public actual fun stat(pathname: ConstPtr, statbuf: MutPtr): CInt =
    wasiLibcNewQurtSysStatStat(pathname.rawAddress.toInt(), statbuf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysStatFstat")
private external fun wasiLibcNewQurtSysStatFstat(p0: Int, p1: Int): Int

public actual fun fstat(fd: CInt, statbuf: MutPtr): CInt =
    wasiLibcNewQurtSysStatFstat(fd.toInt(), statbuf.rawAddress.toInt()).toCInt()
