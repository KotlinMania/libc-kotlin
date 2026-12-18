@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.nuttx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNuttxErrno")
private external fun wasiLibcUnixNuttxErrno(): Int

public actual fun errno(): MutPtr =
    MutPtr(wasiLibcUnixNuttxErrno().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxBind")
private external fun wasiLibcUnixNuttxBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    wasiLibcUnixNuttxBind(sockfd, addr.rawAddress.toInt(), addrlen.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxIoctl")
private external fun wasiLibcUnixNuttxIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: Int, request: Int, vararg variadicArgs: Long): Int =
    wasiLibcUnixNuttxIoctl(fd, request, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxDirfd")
private external fun wasiLibcUnixNuttxDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): Int =
    wasiLibcUnixNuttxDirfd(dirp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxRecvfrom")
private external fun wasiLibcUnixNuttxRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Int

public actual fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, srcAddr: MutPtr, addrlen: MutPtr): Int =
    wasiLibcUnixNuttxRecvfrom(sockfd, buf.rawAddress.toInt(), len.toLong(), flags, srcAddr.rawAddress.toInt(), addrlen.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxPthreadCreate")
private external fun wasiLibcUnixNuttxPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): Int =
    wasiLibcUnixNuttxPthreadCreate(thread.rawAddress.toInt(), attr.rawAddress.toInt(), startRoutine.rawAddress.toInt(), arg.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxClockGettime")
private external fun wasiLibcUnixNuttxClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clockid: ClockidT, tp: MutPtr): Int =
    wasiLibcUnixNuttxClockGettime(clockid, tp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxFutimens")
private external fun wasiLibcUnixNuttxFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: Int, times: ConstPtr): Int =
    wasiLibcUnixNuttxFutimens(fd, times.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxPthreadCondattrSetclock")
private external fun wasiLibcUnixNuttxPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): Int =
    wasiLibcUnixNuttxPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId)

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxPthreadSetnameNp")
private external fun wasiLibcUnixNuttxPthreadSetnameNp(p0: Int, p1: Int): Int

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): Int =
    wasiLibcUnixNuttxPthreadSetnameNp(thread, name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxPthreadGetnameNp")
private external fun wasiLibcUnixNuttxPthreadGetnameNp(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: Usize): Int =
    wasiLibcUnixNuttxPthreadGetnameNp(thread, name.rawAddress.toInt(), len.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxGetrandom")
private external fun wasiLibcUnixNuttxGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: Usize, flags: UInt): Isize =
    wasiLibcUnixNuttxGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxArc4random")
private external fun wasiLibcUnixNuttxArc4random(): Int

public actual fun arc4random(): UInt =
    wasiLibcUnixNuttxArc4random().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNuttxArc4randomBuf")
private external fun wasiLibcUnixNuttxArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(bytes: MutPtr, nbytes: Usize) {
    wasiLibcUnixNuttxArc4randomBuf(bytes.rawAddress.toInt(), nbytes.toLong())
}
