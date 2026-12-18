@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.musl.sys.socket

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.musl.sys.socket.cinterop.libcNewMuslSysSocketRecvmmsg
import io.github.kotlinmania.libc.new.musl.sys.socket.cinterop.libcNewMuslSysSocketSendmmsg
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    libcNewMuslSysSocketSendmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toUInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    libcNewMuslSysSocketRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toUInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()
