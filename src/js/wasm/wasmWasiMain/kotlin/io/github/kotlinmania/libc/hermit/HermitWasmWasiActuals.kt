@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.hermit

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcHermitAlloc")
private external fun wasiLibcHermitAlloc(p0: Long, p1: Long): Int

public actual fun alloc(size: Usize, align: Usize): MutPtr =
    MutPtr(wasiLibcHermitAlloc(size.toLong(), align.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcHermitAllocZeroed")
private external fun wasiLibcHermitAllocZeroed(p0: Long, p1: Long): Int

public actual fun allocZeroed(size: Usize, align: Usize): MutPtr =
    MutPtr(wasiLibcHermitAllocZeroed(size.toLong(), align.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcHermitRealloc")
private external fun wasiLibcHermitRealloc(p0: Int, p1: Long, p2: Long, p3: Long): Int

public actual fun realloc(ptr: MutPtr, size: Usize, align: Usize, newSize: Usize): MutPtr =
    MutPtr(wasiLibcHermitRealloc(ptr.rawAddress.toInt(), size.toLong(), align.toLong(), newSize.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcHermitDealloc")
private external fun wasiLibcHermitDealloc(p0: Int, p1: Long, p2: Long)

public actual fun dealloc(ptr: MutPtr, size: Usize, align: Usize) {
    wasiLibcHermitDealloc(ptr.rawAddress.toInt(), size.toLong(), align.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcHermitExit")
private external fun wasiLibcHermitExit(p0: Int)

public actual fun exit(status: Int): Nothing {
    wasiLibcHermitExit(status)
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcHermitAbort")
private external fun wasiLibcHermitAbort()

public actual fun abort(): Nothing {
    wasiLibcHermitAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcHermitErrno")
private external fun wasiLibcHermitErrno(): Int

public actual fun errno(): Int =
    wasiLibcHermitErrno()

@kotlin.wasm.WasmImport("libc", "libcHermitClockGettime")
private external fun wasiLibcHermitClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clockid: ClockidT, tp: MutPtr): Int =
    wasiLibcHermitClockGettime(clockid, tp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitNanosleep")
private external fun wasiLibcHermitNanosleep(p0: Int): Int

public actual fun nanosleep(req: ConstPtr): Int =
    wasiLibcHermitNanosleep(req.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitAvailableParallelism")
private external fun wasiLibcHermitAvailableParallelism(): Long

public actual fun availableParallelism(): Usize =
    wasiLibcHermitAvailableParallelism().toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcHermitFutexWait")
private external fun wasiLibcHermitFutexWait(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun futexWait(address: MutPtr, expected: UInt, timeout: ConstPtr, flags: UInt): Int =
    wasiLibcHermitFutexWait(address.rawAddress.toInt(), expected.toInt(), timeout.rawAddress.toInt(), flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitFutexWake")
private external fun wasiLibcHermitFutexWake(p0: Int, p1: Int): Int

public actual fun futexWake(address: MutPtr, count: Int): Int =
    wasiLibcHermitFutexWake(address.rawAddress.toInt(), count)

@kotlin.wasm.WasmImport("libc", "libcHermitStat")
private external fun wasiLibcHermitStat(p0: Int, p1: Int): Int

public actual fun stat(path: ConstPtr, stat: MutPtr): Int =
    wasiLibcHermitStat(path.rawAddress.toInt(), stat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitFstat")
private external fun wasiLibcHermitFstat(p0: Int, p1: Int): Int

public actual fun fstat(fd: Int, stat: MutPtr): Int =
    wasiLibcHermitFstat(fd, stat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitLstat")
private external fun wasiLibcHermitLstat(p0: Int, p1: Int): Int

public actual fun lstat(path: ConstPtr, stat: MutPtr): Int =
    wasiLibcHermitLstat(path.rawAddress.toInt(), stat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitOpen")
private external fun wasiLibcHermitOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun open(path: ConstPtr, flags: Int, mode: ModeT): Int =
    wasiLibcHermitOpen(path.rawAddress.toInt(), flags, mode.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitUnlink")
private external fun wasiLibcHermitUnlink(p0: Int): Int

public actual fun unlink(path: ConstPtr): Int =
    wasiLibcHermitUnlink(path.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitMkdir")
private external fun wasiLibcHermitMkdir(p0: Int, p1: Int): Int

public actual fun mkdir(path: ConstPtr, mode: ModeT): Int =
    wasiLibcHermitMkdir(path.rawAddress.toInt(), mode.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitRmdir")
private external fun wasiLibcHermitRmdir(p0: Int): Int

public actual fun rmdir(path: ConstPtr): Int =
    wasiLibcHermitRmdir(path.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitRead")
private external fun wasiLibcHermitRead(p0: Int, p1: Int, p2: Long): Long

public actual fun read(fd: Int, buf: MutPtr, len: Usize): Isize =
    wasiLibcHermitRead(fd, buf.rawAddress.toInt(), len.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitWrite")
private external fun wasiLibcHermitWrite(p0: Int, p1: Int, p2: Long): Long

public actual fun write(fd: Int, buf: ConstPtr, len: Usize): Isize =
    wasiLibcHermitWrite(fd, buf.rawAddress.toInt(), len.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitReadv")
private external fun wasiLibcHermitReadv(p0: Int, p1: Int, p2: Long): Long

public actual fun readv(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize =
    wasiLibcHermitReadv(fd, iov.rawAddress.toInt(), iovcnt.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitWritev")
private external fun wasiLibcHermitWritev(p0: Int, p1: Int, p2: Long): Long

public actual fun writev(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize =
    wasiLibcHermitWritev(fd, iov.rawAddress.toInt(), iovcnt.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitClose")
private external fun wasiLibcHermitClose(p0: Int): Int

public actual fun close(fd: Int): Int =
    wasiLibcHermitClose(fd)

@kotlin.wasm.WasmImport("libc", "libcHermitDup")
private external fun wasiLibcHermitDup(p0: Int): Int

public actual fun dup(fd: Int): Int =
    wasiLibcHermitDup(fd)

@kotlin.wasm.WasmImport("libc", "libcHermitFcntl")
private external fun wasiLibcHermitFcntl(p0: Int, p1: Int, p2: Int): Int

public actual fun fcntl(fd: Int, cmd: Int, arg: Int): Int =
    wasiLibcHermitFcntl(fd, cmd, arg)

@kotlin.wasm.WasmImport("libc", "libcHermitGetdents64")
private external fun wasiLibcHermitGetdents64(p0: Int, p1: Int, p2: Long): Long

public actual fun getdents64(fd: Int, dirp: MutPtr, count: Usize): Isize =
    wasiLibcHermitGetdents64(fd, dirp.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitGetaddrinfo")
private external fun wasiLibcHermitGetaddrinfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getaddrinfo(nodename: ConstPtr, servname: ConstPtr, hints: ConstPtr, res: MutPtr): Int =
    wasiLibcHermitGetaddrinfo(nodename.rawAddress.toInt(), servname.rawAddress.toInt(), hints.rawAddress.toInt(), res.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitFreeaddrinfo")
private external fun wasiLibcHermitFreeaddrinfo(p0: Int)

public actual fun freeaddrinfo(ai: MutPtr) {
    wasiLibcHermitFreeaddrinfo(ai.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcHermitSocket")
private external fun wasiLibcHermitSocket(p0: Int, p1: Int, p2: Int): Int

public actual fun socket(domain: Int, ty: Int, protocol: Int): Int =
    wasiLibcHermitSocket(domain, ty, protocol)

@kotlin.wasm.WasmImport("libc", "libcHermitBind")
private external fun wasiLibcHermitBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    wasiLibcHermitBind(sockfd, addr.rawAddress.toInt(), addrlen.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitListen")
private external fun wasiLibcHermitListen(p0: Int, p1: Int): Int

public actual fun listen(sockfd: Int, backlog: Int): Int =
    wasiLibcHermitListen(sockfd, backlog)

@kotlin.wasm.WasmImport("libc", "libcHermitAccept")
private external fun wasiLibcHermitAccept(p0: Int, p1: Int, p2: Int): Int

public actual fun accept(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    wasiLibcHermitAccept(sockfd, addr.rawAddress.toInt(), addrlen.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitConnect")
private external fun wasiLibcHermitConnect(p0: Int, p1: Int, p2: Int): Int

public actual fun connect(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    wasiLibcHermitConnect(sockfd, addr.rawAddress.toInt(), addrlen.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitRecv")
private external fun wasiLibcHermitRecv(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun recv(sockfd: Int, buf: MutPtr, len: Usize, flags: Int): Isize =
    wasiLibcHermitRecv(sockfd, buf.rawAddress.toInt(), len.toLong(), flags).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitRecvfrom")
private external fun wasiLibcHermitRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, addr: MutPtr, addrlen: MutPtr): Isize =
    wasiLibcHermitRecvfrom(sockfd, buf.rawAddress.toInt(), len.toLong(), flags, addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitSend")
private external fun wasiLibcHermitSend(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun send(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int): Isize =
    wasiLibcHermitSend(sockfd, buf.rawAddress.toInt(), len.toLong(), flags).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitSendto")
private external fun wasiLibcHermitSendto(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun sendto(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, tolen: SocklenT): Isize =
    wasiLibcHermitSendto(sockfd, buf.rawAddress.toInt(), len.toLong(), flags, to.rawAddress.toInt(), tolen.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcHermitGetpeername")
private external fun wasiLibcHermitGetpeername(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeername(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    wasiLibcHermitGetpeername(sockfd, addr.rawAddress.toInt(), addrlen.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitGetsockname")
private external fun wasiLibcHermitGetsockname(p0: Int, p1: Int, p2: Int): Int

public actual fun getsockname(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    wasiLibcHermitGetsockname(sockfd, addr.rawAddress.toInt(), addrlen.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitGetsockopt")
private external fun wasiLibcHermitGetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getsockopt(sockfd: Int, level: Int, optname: Int, optval: MutPtr, optlen: MutPtr): Int =
    wasiLibcHermitGetsockopt(sockfd, level, optname, optval.rawAddress.toInt(), optlen.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitSetsockopt")
private external fun wasiLibcHermitSetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun setsockopt(sockfd: Int, level: Int, optname: Int, optval: ConstPtr, optlen: SocklenT): Int =
    wasiLibcHermitSetsockopt(sockfd, level, optname, optval.rawAddress.toInt(), optlen.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitIoctl")
private external fun wasiLibcHermitIoctl(p0: Int, p1: Int, p2: Int): Int

public actual fun ioctl(sockfd: Int, cmd: Int, argp: MutPtr): Int =
    wasiLibcHermitIoctl(sockfd, cmd, argp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitShutdown")
private external fun wasiLibcHermitShutdown(p0: Int, p1: Int): Int

public actual fun shutdown(sockfd: Int, how: Int): Int =
    wasiLibcHermitShutdown(sockfd, how)

@kotlin.wasm.WasmImport("libc", "libcHermitEventfd")
private external fun wasiLibcHermitEventfd(p0: Long, p1: Int): Int

public actual fun eventfd(initval: ULong, flags: Short): Int =
    wasiLibcHermitEventfd(initval.toLong(), flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcHermitPoll")
private external fun wasiLibcHermitPoll(p0: Int, p1: Long, p2: Int): Int

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: Int): Int =
    wasiLibcHermitPoll(fds.rawAddress.toInt(), nfds.toLong(), timeout)
