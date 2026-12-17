@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.bioniclibc.sys.socket

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.bioniclibc.sys.socket.cinterop.libcNewBioniclibcSysSocketRecvfrom
import io.github.kotlinmania.libc.new.bioniclibc.sys.socket.cinterop.libcNewBioniclibcSysSocketRecvmmsg
import io.github.kotlinmania.libc.new.bioniclibc.sys.socket.cinterop.libcNewBioniclibcSysSocketSendmmsg
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: ConstPtr): CInt =
    libcNewBioniclibcSysSocketRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sendmmsg(sockfd: CInt, msgvec: ConstPtr, vlen: CUint, flags: CInt): CInt =
    libcNewBioniclibcSysSocketSendmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    libcNewBioniclibcSysSocketRecvfrom(socket.toInt(), buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toIsize()
