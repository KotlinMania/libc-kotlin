@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.bioniclibc.sys.socket

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewBioniclibcSysSocketRecvmmsg")
private external fun wasiLibcNewBioniclibcSysSocketRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: ConstPtr): CInt =
    wasiLibcNewBioniclibcSysSocketRecvmmsg(sockfd, msgvec.rawAddress.toInt(), vlen.toInt(), flags, timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewBioniclibcSysSocketSendmmsg")
private external fun wasiLibcNewBioniclibcSysSocketSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: ConstPtr, vlen: CUint, flags: CInt): CInt =
    wasiLibcNewBioniclibcSysSocketSendmmsg(sockfd, msgvec.rawAddress.toInt(), vlen.toInt(), flags)

@kotlin.wasm.WasmImport("libc", "libcNewBioniclibcSysSocketRecvfrom")
private external fun wasiLibcNewBioniclibcSysSocketRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcNewBioniclibcSysSocketRecvfrom(socket, buf.rawAddress.toInt(), len.toLong(), flags, addr.rawAddress.toInt(), addrlen.rawAddress.toInt())
