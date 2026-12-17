@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.musl.sys.socket

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewMuslSysSocketSendmmsg")
private external fun wasiLibcNewMuslSysSocketSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    wasiLibcNewMuslSysSocketSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewMuslSysSocketRecvmmsg")
private external fun wasiLibcNewMuslSysSocketRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    wasiLibcNewMuslSysSocketRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()
