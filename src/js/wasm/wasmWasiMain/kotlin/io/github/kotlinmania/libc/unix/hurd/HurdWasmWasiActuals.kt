@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.hurd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixHurdLutimes")
private external fun wasiLibcUnixHurdLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixHurdLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFutimes")
private external fun wasiLibcUnixHurdFutimes(p0: Int, p1: Int): Int

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixHurdFutimes(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFutimens")
private external fun wasiLibcUnixHurdFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixHurdFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdUtimensat")
private external fun wasiLibcUnixHurdUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixHurdUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMkfifoat")
private external fun wasiLibcUnixHurdMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(fd: CInt, path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixHurdMkfifoat(fd.toInt(), path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMknodat")
private external fun wasiLibcUnixHurdMknodat(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixHurdMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLibcCurrentSigrtmin")
private external fun wasiLibcUnixHurdLibcCurrentSigrtmin(): Int

public actual fun libcCurrentSigrtmin(): CInt =
    wasiLibcUnixHurdLibcCurrentSigrtmin().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLibcCurrentSigrtmax")
private external fun wasiLibcUnixHurdLibcCurrentSigrtmax(): Int

public actual fun libcCurrentSigrtmax(): CInt =
    wasiLibcUnixHurdLibcCurrentSigrtmax().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdWait4")
private external fun wasiLibcUnixHurdWait4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasiLibcUnixHurdWait4(pid.toInt(), status.rawAddress.toInt(), options.toInt(), rusage.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdWaitid")
private external fun wasiLibcUnixHurdWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixHurdWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSigwait")
private external fun wasiLibcUnixHurdSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixHurdSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSigsuspend")
private external fun wasiLibcUnixHurdSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixHurdSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSigtimedwait")
private external fun wasiLibcUnixHurdSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixHurdSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSigwaitinfo")
private external fun wasiLibcUnixHurdSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixHurdSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSigaltstack")
private external fun wasiLibcUnixHurdSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixHurdSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdIoctl")
private external fun wasiLibcUnixHurdIoctl(p0: Int, p1: Long, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasiLibcUnixHurdIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPipe2")
private external fun wasiLibcUnixHurdPipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixHurdPipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDup3")
private external fun wasiLibcUnixHurdDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasiLibcUnixHurdDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPread64")
private external fun wasiLibcUnixHurdPread64(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    wasiLibcUnixHurdPread64(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPwrite64")
private external fun wasiLibcUnixHurdPwrite64(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    wasiLibcUnixHurdPwrite64(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdReadv")
private external fun wasiLibcUnixHurdReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iovec: ConstPtr, count: CInt): SsizeT =
    wasiLibcUnixHurdReadv(fd.toInt(), iovec.rawAddress.toInt(), count.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdWritev")
private external fun wasiLibcUnixHurdWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iovec: ConstPtr, count: CInt): SsizeT =
    wasiLibcUnixHurdWritev(fd.toInt(), iovec.rawAddress.toInt(), count.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPreadv")
private external fun wasiLibcUnixHurdPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iovec: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasiLibcUnixHurdPreadv(fd.toInt(), iovec.rawAddress.toInt(), count.toInt(), offset.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPwritev")
private external fun wasiLibcUnixHurdPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iovec: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasiLibcUnixHurdPwritev(fd.toInt(), iovec.rawAddress.toInt(), count.toInt(), offset.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPreadv64")
private external fun wasiLibcUnixHurdPreadv64(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixHurdPreadv64(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPwritev64")
private external fun wasiLibcUnixHurdPwritev64(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixHurdPwritev64(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFreadUnlocked")
private external fun wasiLibcUnixHurdFreadUnlocked(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcUnixHurdFreadUnlocked(buf.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAioRead")
private external fun wasiLibcUnixHurdAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixHurdAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAioWrite")
private external fun wasiLibcUnixHurdAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixHurdAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAioFsync")
private external fun wasiLibcUnixHurdAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixHurdAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAioError")
private external fun wasiLibcUnixHurdAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixHurdAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAioReturn")
private external fun wasiLibcUnixHurdAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixHurdAioReturn(aiocbp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAioSuspend")
private external fun wasiLibcUnixHurdAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixHurdAioSuspend(aiocbList.rawAddress.toInt(), nitems.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAioCancel")
private external fun wasiLibcUnixHurdAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixHurdAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLioListio")
private external fun wasiLibcUnixHurdLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixHurdLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nitems.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqOpen")
private external fun wasiLibcUnixHurdMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasiLibcUnixHurdMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqClose")
private external fun wasiLibcUnixHurdMqClose(p0: Int): Int

public actual fun mqClose(mqd: MqdT): CInt =
    wasiLibcUnixHurdMqClose(mqd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqUnlink")
private external fun wasiLibcUnixHurdMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcUnixHurdMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqReceive")
private external fun wasiLibcUnixHurdMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcUnixHurdMqReceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqTimedreceive")
private external fun wasiLibcUnixHurdMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcUnixHurdMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqSend")
private external fun wasiLibcUnixHurdMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcUnixHurdMqSend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqTimedsend")
private external fun wasiLibcUnixHurdMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcUnixHurdMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqGetattr")
private external fun wasiLibcUnixHurdMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasiLibcUnixHurdMqGetattr(mqd.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMqSetattr")
private external fun wasiLibcUnixHurdMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasiLibcUnixHurdMqSetattr(mqd.toInt(), newattr.rawAddress.toInt(), oldattr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLseek64")
private external fun wasiLibcUnixHurdLseek64(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    wasiLibcUnixHurdLseek64(fd.toInt(), offset.toLong(), whence.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLseek")
private external fun wasiLibcUnixHurdLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasiLibcUnixHurdLseek(fd.toInt(), offset.toLong(), whence.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFgetpos64")
private external fun wasiLibcUnixHurdFgetpos64(p0: Int, p1: Int): Int

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    wasiLibcUnixHurdFgetpos64(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFseeko64")
private external fun wasiLibcUnixHurdFseeko64(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    wasiLibcUnixHurdFseeko64(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFsetpos64")
private external fun wasiLibcUnixHurdFsetpos64(p0: Int, p1: Int): Int

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    wasiLibcUnixHurdFsetpos64(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFtello64")
private external fun wasiLibcUnixHurdFtello64(p0: Int): Long

public actual fun ftello64(stream: MutPtr): Off64T =
    wasiLibcUnixHurdFtello64(stream.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdBind")
private external fun wasiLibcUnixHurdBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    wasiLibcUnixHurdBind(fd.toInt(), addr.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAccept4")
private external fun wasiLibcUnixHurdAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasiLibcUnixHurdAccept4(fd.toInt(), addr.rawAddress.toInt(), len.rawAddress.toInt(), flg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPpoll")
private external fun wasiLibcUnixHurdPpoll(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixHurdPpoll(fds.rawAddress.toInt(), nfds.toLong(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdRecvmsg")
private external fun wasiLibcUnixHurdRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, message: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixHurdRecvmsg(fd.toInt(), message.rawAddress.toInt(), flags.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSendmsg")
private external fun wasiLibcUnixHurdSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, message: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixHurdSendmsg(fd.toInt(), message.rawAddress.toInt(), flags.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdRecvfrom")
private external fun wasiLibcUnixHurdRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixHurdRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSendfile")
private external fun wasiLibcUnixHurdSendfile(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasiLibcUnixHurdSendfile(outFd.toInt(), inFd.toInt(), offset.rawAddress.toInt(), count.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSendfile64")
private external fun wasiLibcUnixHurdSendfile64(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasiLibcUnixHurdSendfile64(outFd.toInt(), inFd.toInt(), offset.rawAddress.toInt(), count.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdShutdown")
private external fun wasiLibcUnixHurdShutdown(p0: Int, p1: Int): Int

public actual fun shutdown(fd: CInt, how: CInt): CInt =
    wasiLibcUnixHurdShutdown(fd.toInt(), how.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSethostname")
private external fun wasiLibcUnixHurdSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixHurdSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetdomainname")
private external fun wasiLibcUnixHurdGetdomainname(p0: Int, p1: Long): Int

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixHurdGetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetdomainname")
private external fun wasiLibcUnixHurdSetdomainname(p0: Int, p1: Long): Int

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixHurdSetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdIfNameindex")
private external fun wasiLibcUnixHurdIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcUnixHurdIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdIfFreenameindex")
private external fun wasiLibcUnixHurdIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcUnixHurdIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetnameinfo")
private external fun wasiLibcUnixHurdGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixHurdGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetifaddrs")
private external fun wasiLibcUnixHurdGetifaddrs(p0: Int): Int

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasiLibcUnixHurdGetifaddrs(ifap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFreeifaddrs")
private external fun wasiLibcUnixHurdFreeifaddrs(p0: Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    wasiLibcUnixHurdFreeifaddrs(ifa.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdUname")
private external fun wasiLibcUnixHurdUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixHurdUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGethostid")
private external fun wasiLibcUnixHurdGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixHurdGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSethostid")
private external fun wasiLibcUnixHurdSethostid(p0: Long): Int

public actual fun sethostid(hostid: CLong): CInt =
    wasiLibcUnixHurdSethostid(hostid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetpwent")
private external fun wasiLibcUnixHurdSetpwent()

public actual fun setpwent() {
    wasiLibcUnixHurdSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdEndpwent")
private external fun wasiLibcUnixHurdEndpwent()

public actual fun endpwent() {
    wasiLibcUnixHurdEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetpwent")
private external fun wasiLibcUnixHurdGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixHurdGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetgrent")
private external fun wasiLibcUnixHurdSetgrent()

public actual fun setgrent() {
    wasiLibcUnixHurdSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdEndgrent")
private external fun wasiLibcUnixHurdEndgrent()

public actual fun endgrent() {
    wasiLibcUnixHurdEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetgrent")
private external fun wasiLibcUnixHurdGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixHurdGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetspent")
private external fun wasiLibcUnixHurdSetspent()

public actual fun setspent() {
    wasiLibcUnixHurdSetspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdEndspent")
private external fun wasiLibcUnixHurdEndspent()

public actual fun endspent() {
    wasiLibcUnixHurdEndspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetspent")
private external fun wasiLibcUnixHurdGetspent(): Int

public actual fun getspent(): MutPtr =
    MutPtr(wasiLibcUnixHurdGetspent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetspnam")
private external fun wasiLibcUnixHurdGetspnam(p0: Int): Int

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdGetspnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetpwentR")
private external fun wasiLibcUnixHurdGetpwentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdGetpwentR(pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetgrentR")
private external fun wasiLibcUnixHurdGetgrentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdGetgrentR(grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFgetpwentR")
private external fun wasiLibcUnixHurdFgetpwentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdFgetpwentR(stream.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFgetgrentR")
private external fun wasiLibcUnixHurdFgetgrentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdFgetgrentR(stream.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPutpwent")
private external fun wasiLibcUnixHurdPutpwent(p0: Int, p1: Int): Int

public actual fun putpwent(p: ConstPtr, stream: MutPtr): CInt =
    wasiLibcUnixHurdPutpwent(p.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPutgrent")
private external fun wasiLibcUnixHurdPutgrent(p0: Int, p1: Int): Int

public actual fun putgrent(grp: ConstPtr, stream: MutPtr): CInt =
    wasiLibcUnixHurdPutgrent(grp.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetpwnamR")
private external fun wasiLibcUnixHurdGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetpwuidR")
private external fun wasiLibcUnixHurdGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFgetspentR")
private external fun wasiLibcUnixHurdFgetspentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixHurdFgetspentR(fp.rawAddress.toInt(), spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSgetspentR")
private external fun wasiLibcUnixHurdSgetspentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixHurdSgetspentR(s.rawAddress.toInt(), spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetspentR")
private external fun wasiLibcUnixHurdGetspentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixHurdGetspentR(spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetspnamR")
private external fun wasiLibcUnixHurdGetspnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getspnamR(name: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixHurdGetspnamR(name.rawAddress.toInt(), spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetmntentR")
private external fun wasiLibcUnixHurdGetmntentR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasiLibcUnixHurdGetmntentR(stream.rawAddress.toInt(), mntbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdUtmpname")
private external fun wasiLibcUnixHurdUtmpname(p0: Int): Int

public actual fun utmpname(file: ConstPtr): CInt =
    wasiLibcUnixHurdUtmpname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdUtmpxname")
private external fun wasiLibcUnixHurdUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcUnixHurdUtmpxname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetutxent")
private external fun wasiLibcUnixHurdGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixHurdGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetutxid")
private external fun wasiLibcUnixHurdGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetutxline")
private external fun wasiLibcUnixHurdGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPututxline")
private external fun wasiLibcUnixHurdPututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdPututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetutxent")
private external fun wasiLibcUnixHurdSetutxent()

public actual fun setutxent() {
    wasiLibcUnixHurdSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdEndutxent")
private external fun wasiLibcUnixHurdEndutxent()

public actual fun endutxent() {
    wasiLibcUnixHurdEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetresuid")
private external fun wasiLibcUnixHurdGetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasiLibcUnixHurdGetresuid(ruid.rawAddress.toInt(), euid.rawAddress.toInt(), suid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetresgid")
private external fun wasiLibcUnixHurdGetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasiLibcUnixHurdGetresgid(rgid.rawAddress.toInt(), egid.rawAddress.toInt(), sgid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetresuid")
private external fun wasiLibcUnixHurdSetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasiLibcUnixHurdSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetresgid")
private external fun wasiLibcUnixHurdSetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasiLibcUnixHurdSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdInitgroups")
private external fun wasiLibcUnixHurdInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasiLibcUnixHurdInitgroups(user.rawAddress.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetgrgid")
private external fun wasiLibcUnixHurdGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixHurdGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetgrgidR")
private external fun wasiLibcUnixHurdGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetgrnam")
private external fun wasiLibcUnixHurdGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetgrnamR")
private external fun wasiLibcUnixHurdGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHurdGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetgrouplist")
private external fun wasiLibcUnixHurdGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixHurdGetgrouplist(user.rawAddress.toInt(), group.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetgroups")
private external fun wasiLibcUnixHurdSetgroups(p0: Long, p1: Int): Int

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    wasiLibcUnixHurdSetgroups(ngroups.toLong(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAcct")
private external fun wasiLibcUnixHurdAcct(p0: Int): Int

public actual fun acct(filename: ConstPtr): CInt =
    wasiLibcUnixHurdAcct(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetmntent")
private external fun wasiLibcUnixHurdSetmntent(p0: Int, p1: Int): Int

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdSetmntent(filename.rawAddress.toInt(), ty.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetmntent")
private external fun wasiLibcUnixHurdGetmntent(p0: Int): Int

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdGetmntent(stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAddmntent")
private external fun wasiLibcUnixHurdAddmntent(p0: Int, p1: Int): Int

public actual fun addmntent(stream: MutPtr, mnt: ConstPtr): CInt =
    wasiLibcUnixHurdAddmntent(stream.rawAddress.toInt(), mnt.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdEndmntent")
private external fun wasiLibcUnixHurdEndmntent(p0: Int): Int

public actual fun endmntent(streamp: MutPtr): CInt =
    wasiLibcUnixHurdEndmntent(streamp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdHasmntopt")
private external fun wasiLibcUnixHurdHasmntopt(p0: Int, p1: Int): Int

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdHasmntopt(mnt.rawAddress.toInt(), opt.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadCreate")
private external fun wasiLibcUnixHurdPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixHurdPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadKill")
private external fun wasiLibcUnixHurdPthreadKill(p0: Long, p1: Int): Int

public actual fun pthreadKill(threadid: PthreadT, signo: CInt): CInt =
    wasiLibcUnixHurdPthreadKill(threadid.toLong(), signo.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadCancel")
private external fun wasiLibcUnixHurdPthreadCancel(p0: Long): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcUnixHurdPthreadCancel(thread.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadEqual")
private external fun wasiLibcUnixHurdPthreadEqual(p0: Long, p1: Long): Int

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasiLibcUnixHurdPthreadEqual(t1.toLong(), t2.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadGetattrNp")
private external fun wasiLibcUnixHurdPthreadGetattrNp(p0: Long, p1: Int): Int

public actual fun pthreadGetattrNp(thr: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixHurdPthreadGetattrNp(thr.toLong(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadAttrGetguardsize")
private external fun wasiLibcUnixHurdPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixHurdPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadAttrSetguardsize")
private external fun wasiLibcUnixHurdPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcUnixHurdPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadAttrGetstack")
private external fun wasiLibcUnixHurdPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixHurdPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadMutexattrGetpshared")
private external fun wasiLibcUnixHurdPthreadMutexattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixHurdPthreadMutexattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadMutexattrSetpshared")
private external fun wasiLibcUnixHurdPthreadMutexattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixHurdPthreadMutexattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadMutexTimedlock")
private external fun wasiLibcUnixHurdPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixHurdPthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadRwlockattrGetpshared")
private external fun wasiLibcUnixHurdPthreadRwlockattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixHurdPthreadRwlockattrGetpshared(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadRwlockattrSetpshared")
private external fun wasiLibcUnixHurdPthreadRwlockattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasiLibcUnixHurdPthreadRwlockattrSetpshared(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadCondattrGetclock")
private external fun wasiLibcUnixHurdPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixHurdPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadCondattrSetclock")
private external fun wasiLibcUnixHurdPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixHurdPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadCondattrGetpshared")
private external fun wasiLibcUnixHurdPthreadCondattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixHurdPthreadCondattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadCondattrSetpshared")
private external fun wasiLibcUnixHurdPthreadCondattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixHurdPthreadCondattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadOnce")
private external fun wasiLibcUnixHurdPthreadOnce(p0: Int, p1: Int): Int

public actual fun pthreadOnce(control: MutPtr, routine: CFnPtr): CInt =
    wasiLibcUnixHurdPthreadOnce(control.rawAddress.toInt(), routine.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadBarrierattrInit")
private external fun wasiLibcUnixHurdPthreadBarrierattrInit(p0: Int): Int

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasiLibcUnixHurdPthreadBarrierattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadBarrierattrDestroy")
private external fun wasiLibcUnixHurdPthreadBarrierattrDestroy(p0: Int): Int

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixHurdPthreadBarrierattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadBarrierattrGetpshared")
private external fun wasiLibcUnixHurdPthreadBarrierattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasiLibcUnixHurdPthreadBarrierattrGetpshared(attr.rawAddress.toInt(), shared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadBarrierattrSetpshared")
private external fun wasiLibcUnixHurdPthreadBarrierattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasiLibcUnixHurdPthreadBarrierattrSetpshared(attr.rawAddress.toInt(), shared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadBarrierInit")
private external fun wasiLibcUnixHurdPthreadBarrierInit(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasiLibcUnixHurdPthreadBarrierInit(barrier.rawAddress.toInt(), attr.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadBarrierDestroy")
private external fun wasiLibcUnixHurdPthreadBarrierDestroy(p0: Int): Int

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasiLibcUnixHurdPthreadBarrierDestroy(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadBarrierWait")
private external fun wasiLibcUnixHurdPthreadBarrierWait(p0: Int): Int

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasiLibcUnixHurdPthreadBarrierWait(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadSpinInit")
private external fun wasiLibcUnixHurdPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixHurdPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadSpinDestroy")
private external fun wasiLibcUnixHurdPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixHurdPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadSpinLock")
private external fun wasiLibcUnixHurdPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixHurdPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadSpinTrylock")
private external fun wasiLibcUnixHurdPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixHurdPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadSpinUnlock")
private external fun wasiLibcUnixHurdPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixHurdPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadAtfork")
private external fun wasiLibcUnixHurdPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixHurdPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadSigmask")
private external fun wasiLibcUnixHurdPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, newmask: ConstPtr, oldmask: MutPtr): CInt =
    wasiLibcUnixHurdPthreadSigmask(how.toInt(), newmask.rawAddress.toInt(), oldmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSchedGetparam")
private external fun wasiLibcUnixHurdSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixHurdSchedGetparam(pid.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSchedSetparam")
private external fun wasiLibcUnixHurdSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixHurdSchedSetparam(pid.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSchedGetscheduler")
private external fun wasiLibcUnixHurdSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixHurdSchedGetscheduler(pid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSchedSetscheduler")
private external fun wasiLibcUnixHurdSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixHurdSchedSetscheduler(pid.toInt(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadGetschedparam")
private external fun wasiLibcUnixHurdPthreadGetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixHurdPthreadGetschedparam(native.toLong(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadSetschedparam")
private external fun wasiLibcUnixHurdPthreadSetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixHurdPthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPthreadGetcpuclockid")
private external fun wasiLibcUnixHurdPthreadGetcpuclockid(p0: Long, p1: Int): Int

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasiLibcUnixHurdPthreadGetcpuclockid(thread.toLong(), clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSemInit")
private external fun wasiLibcUnixHurdSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixHurdSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSemDestroy")
private external fun wasiLibcUnixHurdSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixHurdSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSemTimedwait")
private external fun wasiLibcUnixHurdSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixHurdSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSemGetvalue")
private external fun wasiLibcUnixHurdSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixHurdSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdClockGetres")
private external fun wasiLibcUnixHurdClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    wasiLibcUnixHurdClockGetres(clockId.toInt(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdClockGettime")
private external fun wasiLibcUnixHurdClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixHurdClockGettime(clockId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdClockSettime")
private external fun wasiLibcUnixHurdClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixHurdClockSettime(clockId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdClockGetcpuclockid")
private external fun wasiLibcUnixHurdClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasiLibcUnixHurdClockGetcpuclockid(pid.toInt(), clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdClockNanosleep")
private external fun wasiLibcUnixHurdClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixHurdClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGettimeofday")
private external fun wasiLibcUnixHurdGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixHurdGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSettimeofday")
private external fun wasiLibcUnixHurdSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixHurdSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAsctimeR")
private external fun wasiLibcUnixHurdAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdAsctimeR(tm.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdCtimeR")
private external fun wasiLibcUnixHurdCtimeR(p0: Int, p1: Int): Int

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdCtimeR(timep.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStrftime")
private external fun wasiLibcUnixHurdStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasiLibcUnixHurdStrftime(s.rawAddress.toInt(), max.toLong(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStrptime")
private external fun wasiLibcUnixHurdStrptime(p0: Int, p1: Int, p2: Int): Int

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdStrptime(s.rawAddress.toInt(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTimerCreate")
private external fun wasiLibcUnixHurdTimerCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasiLibcUnixHurdTimerCreate(clockid.toInt(), sevp.rawAddress.toInt(), timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTimerDelete")
private external fun wasiLibcUnixHurdTimerDelete(p0: Long): Int

public actual fun timerDelete(timerid: TimerT): CInt =
    wasiLibcUnixHurdTimerDelete(timerid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTimerGetoverrun")
private external fun wasiLibcUnixHurdTimerGetoverrun(p0: Long): Int

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasiLibcUnixHurdTimerGetoverrun(timerid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTimerGettime")
private external fun wasiLibcUnixHurdTimerGettime(p0: Long, p1: Int): Int

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasiLibcUnixHurdTimerGettime(timerid.toLong(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTimerSettime")
private external fun wasiLibcUnixHurdTimerSettime(p0: Long, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixHurdTimerSettime(timerid.toLong(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstat")
private external fun wasiLibcUnixHurdFstat(p0: Int, p1: Int): Int

public actual fun fstat(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixHurdFstat(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstat64")
private external fun wasiLibcUnixHurdFstat64(p0: Int, p1: Int): Int

public actual fun fstat64(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixHurdFstat64(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstatat")
private external fun wasiLibcUnixHurdFstatat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fstatat(fd: CInt, file: ConstPtr, buf: MutPtr, flag: CInt): CInt =
    wasiLibcUnixHurdFstatat(fd.toInt(), file.rawAddress.toInt(), buf.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstatat64")
private external fun wasiLibcUnixHurdFstatat64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fstatat64(fd: CInt, file: ConstPtr, buf: MutPtr, flag: CInt): CInt =
    wasiLibcUnixHurdFstatat64(fd.toInt(), file.rawAddress.toInt(), buf.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStatx")
private external fun wasiLibcUnixHurdStatx(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    wasiLibcUnixHurdStatx(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt(), mask.toInt(), statxbuf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFtruncate")
private external fun wasiLibcUnixHurdFtruncate(p0: Int, p1: Long): Int

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasiLibcUnixHurdFtruncate(fd.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFtruncate64")
private external fun wasiLibcUnixHurdFtruncate64(p0: Int, p1: Long): Int

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    wasiLibcUnixHurdFtruncate64(fd.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTruncate64")
private external fun wasiLibcUnixHurdTruncate64(p0: Int, p1: Long): Int

public actual fun truncate64(file: ConstPtr, length: Off64T): CInt =
    wasiLibcUnixHurdTruncate64(file.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLstat")
private external fun wasiLibcUnixHurdLstat(p0: Int, p1: Int): Int

public actual fun lstat(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdLstat(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLstat64")
private external fun wasiLibcUnixHurdLstat64(p0: Int, p1: Int): Int

public actual fun lstat64(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdLstat64(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStatfs")
private external fun wasiLibcUnixHurdStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStatfs64")
private external fun wasiLibcUnixHurdStatfs64(p0: Int, p1: Int): Int

public actual fun statfs64(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdStatfs64(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstatfs")
private external fun wasiLibcUnixHurdFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixHurdFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstatfs64")
private external fun wasiLibcUnixHurdFstatfs64(p0: Int, p1: Int): Int

public actual fun fstatfs64(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcUnixHurdFstatfs64(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStatvfs")
private external fun wasiLibcUnixHurdStatvfs(p0: Int, p1: Int): Int

public actual fun statvfs(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdStatvfs(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStatvfs64")
private external fun wasiLibcUnixHurdStatvfs64(p0: Int, p1: Int): Int

public actual fun statvfs64(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdStatvfs64(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstatvfs")
private external fun wasiLibcUnixHurdFstatvfs(p0: Int, p1: Int): Int

public actual fun fstatvfs(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcUnixHurdFstatvfs(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFstatvfs64")
private external fun wasiLibcUnixHurdFstatvfs64(p0: Int, p1: Int): Int

public actual fun fstatvfs64(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcUnixHurdFstatvfs64(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdOpen")
private external fun wasiLibcUnixHurdOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open(file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixHurdOpen(file.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdOpen64")
private external fun wasiLibcUnixHurdOpen64(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open64(file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixHurdOpen64(file.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdOpenat")
private external fun wasiLibcUnixHurdOpenat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun openat(fd: CInt, file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixHurdOpenat(fd.toInt(), file.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdOpenat64")
private external fun wasiLibcUnixHurdOpenat64(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun openat64(fd: CInt, file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixHurdOpenat64(fd.toInt(), file.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFopen64")
private external fun wasiLibcUnixHurdFopen64(p0: Int, p1: Int): Int

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdFopen64(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFreopen64")
private external fun wasiLibcUnixHurdFreopen64(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdFreopen64(filename.rawAddress.toInt(), mode.rawAddress.toInt(), file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdCreat64")
private external fun wasiLibcUnixHurdCreat64(p0: Int, p1: Int): Int

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixHurdCreat64(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMkostemp")
private external fun wasiLibcUnixHurdMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcUnixHurdMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMkostemps")
private external fun wasiLibcUnixHurdMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcUnixHurdMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMkstemps")
private external fun wasiLibcUnixHurdMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixHurdMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTmpfile64")
private external fun wasiLibcUnixHurdTmpfile64(): Int

public actual fun tmpfile64(): MutPtr =
    MutPtr(wasiLibcUnixHurdTmpfile64().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPopen")
private external fun wasiLibcUnixHurdPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetdtablesize")
private external fun wasiLibcUnixHurdGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixHurdGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdCloseRange")
private external fun wasiLibcUnixHurdCloseRange(p0: Int, p1: Int, p2: Int): Int

public actual fun closeRange(first: CUint, last: CUint, flags: CInt): CInt =
    wasiLibcUnixHurdCloseRange(first.toInt(), last.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdOpenpty")
private external fun wasiLibcUnixHurdOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasiLibcUnixHurdOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdForkpty")
private external fun wasiLibcUnixHurdForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasiLibcUnixHurdForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetpt")
private external fun wasiLibcUnixHurdGetpt(): Int

public actual fun getpt(): CInt =
    wasiLibcUnixHurdGetpt().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPtsnameR")
private external fun wasiLibcUnixHurdPtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixHurdPtsnameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLoginTty")
private external fun wasiLibcUnixHurdLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixHurdLoginTty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdCtermid")
private external fun wasiLibcUnixHurdCtermid(p0: Int): Int

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdCtermid(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdClearenv")
private external fun wasiLibcUnixHurdClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcUnixHurdClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdExecveat")
private external fun wasiLibcUnixHurdExecveat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixHurdExecveat(dirfd.toInt(), pathname.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdExecvpe")
private external fun wasiLibcUnixHurdExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixHurdExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFexecve")
private external fun wasiLibcUnixHurdFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixHurdFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDaemon")
private external fun wasiLibcUnixHurdDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixHurdDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawn")
private external fun wasiLibcUnixHurdPosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixHurdPosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnp")
private external fun wasiLibcUnixHurdPosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixHurdPosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrInit")
private external fun wasiLibcUnixHurdPosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrDestroy")
private external fun wasiLibcUnixHurdPosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixHurdPosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixHurdPosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrGetsigmask")
private external fun wasiLibcUnixHurdPosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrSetsigmask")
private external fun wasiLibcUnixHurdPosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrGetflags")
private external fun wasiLibcUnixHurdPosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrSetflags")
private external fun wasiLibcUnixHurdPosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixHurdPosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrGetpgroup")
private external fun wasiLibcUnixHurdPosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrSetpgroup")
private external fun wasiLibcUnixHurdPosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixHurdPosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixHurdPosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixHurdPosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixHurdPosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrGetschedparam")
private external fun wasiLibcUnixHurdPosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnattrSetschedparam")
private external fun wasiLibcUnixHurdPosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixHurdPosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsInit")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsAddchdirNp")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsAddchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsAddfchdirNp")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsAddfchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsAddclosefromNp")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsAddclosefromNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsAddclosefromNp(actions.rawAddress.toInt(), from.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp")
private external fun wasiLibcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    wasiLibcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp(actions.rawAddress.toInt(), tcfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdShmOpen")
private external fun wasiLibcUnixHurdShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixHurdShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdShmUnlink")
private external fun wasiLibcUnixHurdShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixHurdShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdEuidaccess")
private external fun wasiLibcUnixHurdEuidaccess(p0: Int, p1: Int): Int

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixHurdEuidaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdEaccess")
private external fun wasiLibcUnixHurdEaccess(p0: Int, p1: Int): Int

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixHurdEaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFaccessat")
private external fun wasiLibcUnixHurdFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixHurdFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStat")
private external fun wasiLibcUnixHurdStat(p0: Int, p1: Int): Int

public actual fun stat(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdStat(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStat64")
private external fun wasiLibcUnixHurdStat64(p0: Int, p1: Int): Int

public actual fun stat64(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixHurdStat64(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdReaddir")
private external fun wasiLibcUnixHurdReaddir(p0: Int): Int

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdReaddir(dirp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdReaddir64")
private external fun wasiLibcUnixHurdReaddir64(p0: Int): Int

public actual fun readdir64(dirp: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdReaddir64(dirp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdReaddirR")
private external fun wasiLibcUnixHurdReaddirR(p0: Int, p1: Int, p2: Int): Int

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasiLibcUnixHurdReaddirR(dirp.rawAddress.toInt(), entry.rawAddress.toInt(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdReaddir64R")
private external fun wasiLibcUnixHurdReaddir64R(p0: Int, p1: Int, p2: Int): Int

public actual fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasiLibcUnixHurdReaddir64R(dirp.rawAddress.toInt(), entry.rawAddress.toInt(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSeekdir")
private external fun wasiLibcUnixHurdSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixHurdSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdTelldir")
private external fun wasiLibcUnixHurdTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixHurdTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDirfd")
private external fun wasiLibcUnixHurdDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixHurdDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStrerrorR")
private external fun wasiLibcUnixHurdStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixHurdStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdErrnoLocation")
private external fun wasiLibcUnixHurdErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcUnixHurdErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMmap64")
private external fun wasiLibcUnixHurdMmap64(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr(wasiLibcUnixHurdMmap64(addr.rawAddress.toInt(), len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMremap")
private external fun wasiLibcUnixHurdMremap(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int, p5: Long, p6: Long, p7: Long, p8: Long): Int

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixHurdMremap(addr.rawAddress.toInt(), len.toLong(), newLen.toLong(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMprotect")
private external fun wasiLibcUnixHurdMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixHurdMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMsync")
private external fun wasiLibcUnixHurdMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixHurdMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSync")
private external fun wasiLibcUnixHurdSync()

public actual fun sync() {
    wasiLibcUnixHurdSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSyncfs")
private external fun wasiLibcUnixHurdSyncfs(p0: Int): Int

public actual fun syncfs(fd: CInt): CInt =
    wasiLibcUnixHurdSyncfs(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFdatasync")
private external fun wasiLibcUnixHurdFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixHurdFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFallocate64")
private external fun wasiLibcUnixHurdFallocate64(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    wasiLibcUnixHurdFallocate64(fd.toInt(), mode.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixFallocate")
private external fun wasiLibcUnixHurdPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixHurdPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixFallocate64")
private external fun wasiLibcUnixHurdPosixFallocate64(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasiLibcUnixHurdPosixFallocate64(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixFadvise")
private external fun wasiLibcUnixHurdPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcUnixHurdPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixFadvise64")
private external fun wasiLibcUnixHurdPosixFadvise64(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    wasiLibcUnixHurdPosixFadvise64(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMadvise")
private external fun wasiLibcUnixHurdMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixHurdMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixMadvise")
private external fun wasiLibcUnixHurdPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixHurdPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetrlimit")
private external fun wasiLibcUnixHurdGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixHurdGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetrlimit64")
private external fun wasiLibcUnixHurdGetrlimit64(p0: Int, p1: Int): Int

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixHurdGetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetrlimit")
private external fun wasiLibcUnixHurdSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixHurdSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetrlimit64")
private external fun wasiLibcUnixHurdSetrlimit64(p0: Int, p1: Int): Int

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixHurdSetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetpriority")
private external fun wasiLibcUnixHurdGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: PriorityWhich, who: IdT): CInt =
    wasiLibcUnixHurdGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetpriority")
private external fun wasiLibcUnixHurdSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: PriorityWhich, who: IdT, prio: CInt): CInt =
    wasiLibcUnixHurdSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetrandom")
private external fun wasiLibcUnixHurdGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buffer: MutPtr, length: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixHurdGetrandom(buffer.rawAddress.toInt(), length.toLong(), flags.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetentropy")
private external fun wasiLibcUnixHurdGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buffer: MutPtr, length: SizeT): CInt =
    wasiLibcUnixHurdGetentropy(buffer.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMemrchr")
private external fun wasiLibcUnixHurdMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixHurdMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMemmem")
private external fun wasiLibcUnixHurdMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixHurdMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdStrchrnul")
private external fun wasiLibcUnixHurdStrchrnul(p0: Int, p1: Int): Int

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcUnixHurdStrchrnul(s.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdAbs")
private external fun wasiLibcUnixHurdAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixHurdAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLabs")
private external fun wasiLibcUnixHurdLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixHurdLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdRand")
private external fun wasiLibcUnixHurdRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixHurdRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSrand")
private external fun wasiLibcUnixHurdSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixHurdSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDrand48")
private external fun wasiLibcUnixHurdDrand48(): Double

public actual fun drand48(): CDouble =
    wasiLibcUnixHurdDrand48().toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdErand48")
private external fun wasiLibcUnixHurdErand48(p0: Int): Double

public actual fun erand48(xseed: MutPtr): CDouble =
    wasiLibcUnixHurdErand48(xseed.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLrand48")
private external fun wasiLibcUnixHurdLrand48(): Long

public actual fun lrand48(): CLong =
    wasiLibcUnixHurdLrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdNrand48")
private external fun wasiLibcUnixHurdNrand48(p0: Int): Long

public actual fun nrand48(xseed: MutPtr): CLong =
    wasiLibcUnixHurdNrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMrand48")
private external fun wasiLibcUnixHurdMrand48(): Long

public actual fun mrand48(): CLong =
    wasiLibcUnixHurdMrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdJrand48")
private external fun wasiLibcUnixHurdJrand48(p0: Int): Long

public actual fun jrand48(xseed: MutPtr): CLong =
    wasiLibcUnixHurdJrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSrand48")
private external fun wasiLibcUnixHurdSrand48(p0: Long)

public actual fun srand48(seed: CLong) {
    wasiLibcUnixHurdSrand48(seed.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSeed48")
private external fun wasiLibcUnixHurdSeed48(p0: Int): Int

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdSeed48(xseed.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLcong48")
private external fun wasiLibcUnixHurdLcong48(p0: Int)

public actual fun lcong48(p: MutPtr) {
    wasiLibcUnixHurdLcong48(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdQsortR")
private external fun wasiLibcUnixHurdQsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasiLibcUnixHurdQsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdBrk")
private external fun wasiLibcUnixHurdBrk(p0: Int): Int

public actual fun brk(addr: MutPtr): CInt =
    wasiLibcUnixHurdBrk(addr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSbrk")
private external fun wasiLibcUnixHurdSbrk(p0: Long): Int

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasiLibcUnixHurdSbrk(increment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMemalign")
private external fun wasiLibcUnixHurdMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixHurdMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMallopt")
private external fun wasiLibcUnixHurdMallopt(p0: Int, p1: Int): Int

public actual fun mallopt(param: CInt, value: CInt): CInt =
    wasiLibcUnixHurdMallopt(param.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMallinfo")
private external fun wasiLibcUnixHurdMallinfo(p0: Int)

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixHurdMallinfo(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMallinfo2")
private external fun wasiLibcUnixHurdMallinfo2(p0: Int)

public actual fun mallinfo2(): Mallinfo2 {
    val kmRetLayout = Mallinfo2.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixHurdMallinfo2(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMallocInfo")
private external fun wasiLibcUnixHurdMallocInfo(p0: Int, p1: Int): Int

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    wasiLibcUnixHurdMallocInfo(options.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMallocUsableSize")
private external fun wasiLibcUnixHurdMallocUsableSize(p0: Int): Long

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasiLibcUnixHurdMallocUsableSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdMallocTrim")
private external fun wasiLibcUnixHurdMallocTrim(p0: Long): Int

public actual fun mallocTrim(pad: SizeT): CInt =
    wasiLibcUnixHurdMallocTrim(pad.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdIconvOpen")
private external fun wasiLibcUnixHurdIconvOpen(p0: Int, p1: Int): Int

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasiLibcUnixHurdIconvOpen(tocode.rawAddress.toInt(), fromcode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdIconv")
private external fun wasiLibcUnixHurdIconv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Long

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasiLibcUnixHurdIconv(cd.rawAddress.toInt(), inbuf.rawAddress.toInt(), inbytesleft.rawAddress.toInt(), outbuf.rawAddress.toInt(), outbytesleft.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdIconvClose")
private external fun wasiLibcUnixHurdIconvClose(p0: Int): Int

public actual fun iconvClose(cd: IconvT): CInt =
    wasiLibcUnixHurdIconvClose(cd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetoptLong")
private external fun wasiLibcUnixHurdGetoptLong(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasiLibcUnixHurdGetoptLong(argc.toInt(), argv.rawAddress.toInt(), optstring.rawAddress.toInt(), longopts.rawAddress.toInt(), longindex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdBacktrace")
private external fun wasiLibcUnixHurdBacktrace(p0: Int, p1: Int): Int

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    wasiLibcUnixHurdBacktrace(buf.rawAddress.toInt(), sz.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdReboot")
private external fun wasiLibcUnixHurdReboot(p0: Int): Int

public actual fun reboot(howTo: CInt): CInt =
    wasiLibcUnixHurdReboot(howTo.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetloadavg")
private external fun wasiLibcUnixHurdGetloadavg(p0: Int, p1: Int): Int

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixHurdGetloadavg(loadavg.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdRegexec")
private external fun wasiLibcUnixHurdRegexec(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasiLibcUnixHurdRegexec(preg.rawAddress.toInt(), input.rawAddress.toInt(), nmatch.toLong(), pmatch.rawAddress.toInt(), eflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdRegerror")
private external fun wasiLibcUnixHurdRegerror(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasiLibcUnixHurdRegerror(errcode.toInt(), preg.rawAddress.toInt(), errbuf.rawAddress.toInt(), errbufSize.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdRegfree")
private external fun wasiLibcUnixHurdRegfree(p0: Int)

public actual fun regfree(preg: MutPtr) {
    wasiLibcUnixHurdRegfree(preg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGlob")
private external fun wasiLibcUnixHurdGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixHurdGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGlobfree")
private external fun wasiLibcUnixHurdGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixHurdGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGlob64")
private external fun wasiLibcUnixHurdGlob64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixHurdGlob64(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGlobfree64")
private external fun wasiLibcUnixHurdGlobfree64(p0: Int)

public actual fun globfree64(pglob: MutPtr) {
    wasiLibcUnixHurdGlobfree64(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGetxattr")
private external fun wasiLibcUnixHurdGetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixHurdGetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLgetxattr")
private external fun wasiLibcUnixHurdLgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixHurdLgetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFgetxattr")
private external fun wasiLibcUnixHurdFgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixHurdFgetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdSetxattr")
private external fun wasiLibcUnixHurdSetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixHurdSetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLsetxattr")
private external fun wasiLibcUnixHurdLsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixHurdLsetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFsetxattr")
private external fun wasiLibcUnixHurdFsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixHurdFsetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdListxattr")
private external fun wasiLibcUnixHurdListxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixHurdListxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLlistxattr")
private external fun wasiLibcUnixHurdLlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixHurdLlistxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFlistxattr")
private external fun wasiLibcUnixHurdFlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixHurdFlistxattr(filedes.toInt(), list.rawAddress.toInt(), size.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdRemovexattr")
private external fun wasiLibcUnixHurdRemovexattr(p0: Int, p1: Int): Int

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixHurdRemovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdLremovexattr")
private external fun wasiLibcUnixHurdLremovexattr(p0: Int, p1: Int): Int

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixHurdLremovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFremovexattr")
private external fun wasiLibcUnixHurdFremovexattr(p0: Int, p1: Int): Int

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    wasiLibcUnixHurdFremovexattr(filedes.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDirname")
private external fun wasiLibcUnixHurdDirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdPosixBasename")
private external fun wasiLibcUnixHurdPosixBasename(p0: Int): Int

public actual fun posixBasename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdPosixBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGnuBasename")
private external fun wasiLibcUnixHurdGnuBasename(p0: Int): Int

public actual fun gnuBasename(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHurdGnuBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDlmopen")
private external fun wasiLibcUnixHurdDlmopen(p0: Long, p1: Int, p2: Int): Int

public actual fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasiLibcUnixHurdDlmopen(lmid.toLong(), filename.rawAddress.toInt(), flag.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDlinfo")
private external fun wasiLibcUnixHurdDlinfo(p0: Int, p1: Int, p2: Int): Int

public actual fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    wasiLibcUnixHurdDlinfo(handle.rawAddress.toInt(), request.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDladdr1")
private external fun wasiLibcUnixHurdDladdr1(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    wasiLibcUnixHurdDladdr1(addr.rawAddress.toInt(), info.rawAddress.toInt(), extraInfo.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDuplocale")
private external fun wasiLibcUnixHurdDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixHurdDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdFreelocale")
private external fun wasiLibcUnixHurdFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixHurdFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHurdNewlocale")
private external fun wasiLibcUnixHurdNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixHurdNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdUselocale")
private external fun wasiLibcUnixHurdUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixHurdUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdNlLanginfo")
private external fun wasiLibcUnixHurdNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixHurdNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdNlLanginfoL")
private external fun wasiLibcUnixHurdNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixHurdNlLanginfoL(item.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdDlIteratePhdr")
private external fun wasiLibcUnixHurdDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixHurdDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGnuGetLibcRelease")
private external fun wasiLibcUnixHurdGnuGetLibcRelease(): Int

public actual fun gnuGetLibcRelease(): ConstPtr =
    ConstPtr(wasiLibcUnixHurdGnuGetLibcRelease().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHurdGnuGetLibcVersion")
private external fun wasiLibcUnixHurdGnuGetLibcVersion(): Int

public actual fun gnuGetLibcVersion(): ConstPtr =
    ConstPtr(wasiLibcUnixHurdGnuGetLibcVersion().toUInt().toLong())
