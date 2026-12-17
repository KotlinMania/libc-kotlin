@file:OptIn(ExperimentalUnsignedTypes::class)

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

private val unixHurdNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdLutimes(file.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFutimes(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun mkfifoat(fd: CInt, path: ConstPtr, mode: ModeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdMkfifoat(fd.toInt(), path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixHurdNapiAddon.libcUnixHurdMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()) as Int).toCInt()

public actual fun libcCurrentSigrtmin(): CInt =
    (unixHurdNapiAddon.libcUnixHurdLibcCurrentSigrtmin() as Int).toCInt()

public actual fun libcCurrentSigrtmax(): CInt =
    (unixHurdNapiAddon.libcUnixHurdLibcCurrentSigrtmax() as Int).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    (unixHurdNapiAddon.libcUnixHurdWait4(pid.toInt(), status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString()) as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    (unixHurdNapiAddon.libcUnixHurdIoctl(fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()) as Int).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdPread64(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()) as String).toLong().toCLong()

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdPwrite64(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()) as String).toLong().toCLong()

public actual fun readv(fd: CInt, iovec: ConstPtr, count: CInt): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdReadv(fd.toInt(), iovec.rawAddress.toString(), count.toInt()) as String).toLong().toCLong()

public actual fun writev(fd: CInt, iovec: ConstPtr, count: CInt): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdWritev(fd.toInt(), iovec.rawAddress.toString(), count.toInt()) as String).toLong().toCLong()

public actual fun preadv(fd: CInt, iovec: ConstPtr, count: CInt, offset: OffT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdPreadv(fd.toInt(), iovec.rawAddress.toString(), count.toInt(), offset.toLong().toString()) as String).toLong().toCLong()

public actual fun pwritev(fd: CInt, iovec: ConstPtr, count: CInt, offset: OffT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdPwritev(fd.toInt(), iovec.rawAddress.toString(), count.toInt(), offset.toLong().toString()) as String).toLong().toCLong()

public actual fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdPreadv64(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()) as String).toLong().toCLong()

public actual fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdPwritev64(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()) as String).toLong().toCLong()

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (unixHurdNapiAddon.libcUnixHurdFreadUnlocked(buf.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAioSuspend(aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAioCancel(fd.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    (unixHurdNapiAddon.libcUnixHurdMqOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    (unixHurdNapiAddon.libcUnixHurdMqClose(mqd.toInt()) as Int).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdMqUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdMqReceive(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()) as String).toLong().toCLong()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()) as String).toLong().toCLong()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    (unixHurdNapiAddon.libcUnixHurdMqSend(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()) as Int).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()) as Int).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdMqGetattr(mqd.toInt(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdMqSetattr(mqd.toInt(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()) as Int).toCInt()

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    (unixHurdNapiAddon.libcUnixHurdLseek64(fd.toInt(), offset.toLong().toString(), whence.toInt()) as String).toLong().toCLong()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    (unixHurdNapiAddon.libcUnixHurdLseek(fd.toInt(), offset.toLong().toString(), whence.toInt()) as String).toLong().toCLong()

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFgetpos64(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdFseeko64(stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()) as Int).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFsetpos64(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    (unixHurdNapiAddon.libcUnixHurdFtello64(stream.rawAddress.toString()) as String).toLong().toCLong()

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    (unixHurdNapiAddon.libcUnixHurdBind(fd.toInt(), addr.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdAccept4(fd.toInt(), addr.rawAddress.toString(), len.rawAddress.toString(), flg.toInt()) as Int).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPpoll(fds.rawAddress.toString(), nfds.toLong().toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun recvmsg(fd: CInt, message: MutPtr, flags: CInt): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdRecvmsg(fd.toInt(), message.rawAddress.toString(), flags.toInt()) as String).toLong().toCLong()

public actual fun sendmsg(fd: CInt, message: ConstPtr, flags: CInt): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdSendmsg(fd.toInt(), message.rawAddress.toString(), flags.toInt()) as String).toLong().toCLong()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toCLong()

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdSendfile(outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()) as String).toLong().toCLong()

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdSendfile64(outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()) as String).toLong().toCLong()

public actual fun shutdown(fd: CInt, how: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdShutdown(fd.toInt(), how.toInt()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdIfNameindex() as String).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    unixHurdNapiAddon.libcUnixHurdIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetifaddrs(ifap.rawAddress.toString()) as Int).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    unixHurdNapiAddon.libcUnixHurdFreeifaddrs(ifa.rawAddress.toString())
}

public actual fun uname(buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun gethostid(): CLong =
    (unixHurdNapiAddon.libcUnixHurdGethostid() as String).toLong().toCLong()

public actual fun sethostid(hostid: CLong): CInt =
    (unixHurdNapiAddon.libcUnixHurdSethostid(hostid.toLong().toString()) as Int).toCInt()

public actual fun setpwent() {
    unixHurdNapiAddon.libcUnixHurdSetpwent()
}

public actual fun endpwent() {
    unixHurdNapiAddon.libcUnixHurdEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetpwent() as String).toLong())

public actual fun setgrent() {
    unixHurdNapiAddon.libcUnixHurdSetgrent()
}

public actual fun endgrent() {
    unixHurdNapiAddon.libcUnixHurdEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetgrent() as String).toLong())

public actual fun setspent() {
    unixHurdNapiAddon.libcUnixHurdSetspent()
}

public actual fun endspent() {
    unixHurdNapiAddon.libcUnixHurdEndspent()
}

public actual fun getspent(): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetspent() as String).toLong())

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetspnam(name.rawAddress.toString()) as String).toLong())

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetpwentR(pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetgrentR(grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFgetpwentR(stream.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFgetgrentR(stream.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun putpwent(p: ConstPtr, stream: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPutpwent(p.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun putgrent(grp: ConstPtr, stream: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPutgrent(grp.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFgetspentR(fp.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()) as Int).toCInt()

public actual fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSgetspentR(s.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()) as Int).toCInt()

public actual fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetspentR(spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()) as Int).toCInt()

public actual fun getspnamR(name: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetspnamR(name.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()) as Int).toCInt()

public actual fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetmntentR(stream.rawAddress.toString(), mntbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()) as String).toLong())

public actual fun utmpname(file: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdUtmpname(file.rawAddress.toString()) as Int).toCInt()

public actual fun utmpxname(file: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdUtmpxname(file.rawAddress.toString()) as Int).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdPututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun setutxent() {
    unixHurdNapiAddon.libcUnixHurdSetutxent()
}

public actual fun endutxent() {
    unixHurdNapiAddon.libcUnixHurdEndutxent()
}

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetresuid(ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()) as Int).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetresgid(rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()) as Int).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()) as Int).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()) as Int).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    (unixHurdNapiAddon.libcUnixHurdInitgroups(user.rawAddress.toString(), group.toInt()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetgrgid(gid.toInt()) as String).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetgrouplist(user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetgroups(ngroups.toLong().toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAcct(filename.rawAddress.toString()) as Int).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdSetmntent(filename.rawAddress.toString(), ty.rawAddress.toString()) as String).toLong())

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGetmntent(stream.rawAddress.toString()) as String).toLong())

public actual fun addmntent(stream: MutPtr, mnt: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdAddmntent(stream.rawAddress.toString(), mnt.rawAddress.toString()) as Int).toCInt()

public actual fun endmntent(streamp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdEndmntent(streamp.rawAddress.toString()) as Int).toCInt()

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdHasmntopt(mnt.rawAddress.toString(), opt.rawAddress.toString()) as String).toLong())

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadKill(threadid: PthreadT, signo: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadKill(threadid.toLong().toString(), signo.toInt()) as Int).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadCancel(thread.toLong().toString()) as Int).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadEqual(t1.toLong().toString(), t2.toLong().toString()) as Int).toCInt()

public actual fun pthreadGetattrNp(thr: PthreadT, attr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadGetattrNp(thr.toLong().toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadMutexattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadMutexattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadRwlockattrGetpshared(attr.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadRwlockattrSetpshared(attr.rawAddress.toString(), value.toInt()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadCondattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadCondattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadOnce(control: MutPtr, routine: CFnPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadOnce(control.rawAddress.toString(), routine.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadBarrierattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadBarrierattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadBarrierattrGetpshared(attr.rawAddress.toString(), shared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadBarrierattrSetpshared(attr.rawAddress.toString(), shared.toInt()) as Int).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadBarrierInit(barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadBarrierDestroy(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadBarrierWait(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, newmask: ConstPtr, oldmask: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadSigmask(how.toInt(), newmask.rawAddress.toString(), oldmask.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSchedGetparam(pid.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSchedSetparam(pid.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixHurdNapiAddon.libcUnixHurdSchedGetscheduler(pid.toInt()) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSchedSetscheduler(pid.toInt(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadGetschedparam(native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadSetschedparam(native.toLong().toString(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPthreadGetcpuclockid(thread.toLong().toString(), clkId.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixHurdNapiAddon.libcUnixHurdSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdClockGetres(clockId.toInt(), res.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdClockGettime(clockId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdClockSettime(clockId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdClockGetcpuclockid(pid.toInt(), clkId.rawAddress.toString()) as Int).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdAsctimeR(tm.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdCtimeR(timep.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    (unixHurdNapiAddon.libcUnixHurdStrftime(s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdStrptime(s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toLong())

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdTimerCreate(clockid.toInt(), sevp.rawAddress.toString(), timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    (unixHurdNapiAddon.libcUnixHurdTimerDelete(timerid.toLong().toString()) as Int).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    (unixHurdNapiAddon.libcUnixHurdTimerGetoverrun(timerid.toLong().toString()) as Int).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdTimerGettime(timerid.toLong().toString(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdTimerSettime(timerid.toLong().toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun fstat(fd: CInt, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstat(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstat64(fd: CInt, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstat64(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatat(fd: CInt, file: ConstPtr, buf: MutPtr, flag: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstatat(fd.toInt(), file.rawAddress.toString(), buf.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun fstatat64(fd: CInt, file: ConstPtr, buf: MutPtr, flag: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstatat64(fd.toInt(), file.rawAddress.toString(), buf.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdStatx(dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), mask.toInt(), statxbuf.rawAddress.toString()) as Int).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    (unixHurdNapiAddon.libcUnixHurdFtruncate(fd.toInt(), length.toLong().toString()) as Int).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    (unixHurdNapiAddon.libcUnixHurdFtruncate64(fd.toInt(), length.toLong().toString()) as Int).toCInt()

public actual fun truncate64(file: ConstPtr, length: Off64T): CInt =
    (unixHurdNapiAddon.libcUnixHurdTruncate64(file.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun lstat(file: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdLstat(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun lstat64(file: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdLstat64(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statfs64(file: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdStatfs64(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs64(fildes: CInt, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstatfs64(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statvfs(file: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdStatvfs(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statvfs64(file: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdStatvfs64(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatvfs(fildes: CInt, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstatvfs(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatvfs64(fildes: CInt, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFstatvfs64(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun open(file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixHurdNapiAddon.libcUnixHurdOpen(file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun open64(file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixHurdNapiAddon.libcUnixHurdOpen64(file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun openat(fd: CInt, file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixHurdNapiAddon.libcUnixHurdOpenat(fd.toInt(), file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun openat64(fd: CInt, file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixHurdNapiAddon.libcUnixHurdOpenat64(fd.toInt(), file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdFopen64(filename.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdFreopen64(filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()) as String).toLong())

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdCreat64(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdMkostemp(template.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdMkostemps(template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdMkstemps(template.rawAddress.toString(), suffixlen.toInt()) as Int).toCInt()

public actual fun tmpfile64(): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdTmpfile64() as String).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun getdtablesize(): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetdtablesize() as Int).toCInt()

public actual fun closeRange(first: CUint, last: CUint, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdCloseRange(first.toInt(), last.toInt(), flags.toInt()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    (unixHurdNapiAddon.libcUnixHurdForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun getpt(): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetpt() as Int).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPtsnameR(fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdLoginTty(fd.toInt()) as Int).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdCtermid(s.rawAddress.toString()) as String).toLong())

public actual fun clearenv(): CInt =
    (unixHurdNapiAddon.libcUnixHurdClearenv() as Int).toCInt()

public actual fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdExecveat(dirfd.toInt(), pathname.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFexecve(fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrGetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrSetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrGetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrSetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrGetpgroup(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrSetpgroup(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrGetschedpolicy(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrSetschedpolicy(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnattrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsInit(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsDestroy(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsAddopen(actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsAddclose(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsAdddup2(actions.rawAddress.toString(), fd.toInt(), newfd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toString(), path.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsAddclosefromNp(actions.rawAddress.toString(), from.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp(actions.rawAddress.toString(), tcfd.toInt()) as Int).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdEuidaccess(pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdEaccess(pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun stat(file: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdStat(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun stat64(file: ConstPtr, buf: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdStat64(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdReaddir(dirp.rawAddress.toString()) as String).toLong())

public actual fun readdir64(dirp: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdReaddir64(dirp.rawAddress.toString()) as String).toLong())

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdReaddirR(dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdReaddir64R(dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixHurdNapiAddon.libcUnixHurdSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixHurdNapiAddon.libcUnixHurdTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdErrnoLocation() as String).toLong())

public actual fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdMmap64(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong().toString()) as String).toLong())

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdMremap(addr.rawAddress.toString(), len.toLong().toString(), newLen.toLong().toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun sync() {
    unixHurdNapiAddon.libcUnixHurdSync()
}

public actual fun syncfs(fd: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdSyncfs(fd.toInt()) as Int).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdFdatasync(fd.toInt()) as Int).toCInt()

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    (unixHurdNapiAddon.libcUnixHurdFallocate64(fd.toInt(), mode.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixFallocate(fd.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixFallocate64(fd.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixFadvise(fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()) as Int).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixFadvise64(fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()) as Int).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getpriority(which: PriorityWhich, who: IdT): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: PriorityWhich, who: IdT, prio: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun getrandom(buffer: MutPtr, length: SizeT, flags: CUint): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdGetrandom(buffer.rawAddress.toString(), length.toLong().toString(), flags.toInt()) as String).toLong().toCLong()

public actual fun getentropy(buffer: MutPtr, length: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetentropy(buffer.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdMemrchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdStrchrnul(s.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun abs(i: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (unixHurdNapiAddon.libcUnixHurdLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (unixHurdNapiAddon.libcUnixHurdRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixHurdNapiAddon.libcUnixHurdSrand(seed.toInt())
}

public actual fun drand48(): CDouble =
    (unixHurdNapiAddon.libcUnixHurdDrand48() as Double).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    (unixHurdNapiAddon.libcUnixHurdErand48(xseed.rawAddress.toString()) as Double).toCDouble()

public actual fun lrand48(): CLong =
    (unixHurdNapiAddon.libcUnixHurdLrand48() as String).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    (unixHurdNapiAddon.libcUnixHurdNrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun mrand48(): CLong =
    (unixHurdNapiAddon.libcUnixHurdMrand48() as String).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    (unixHurdNapiAddon.libcUnixHurdJrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    unixHurdNapiAddon.libcUnixHurdSrand48(seed.toLong().toString())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdSeed48(xseed.rawAddress.toString()) as String).toLong())

public actual fun lcong48(p: MutPtr) {
    unixHurdNapiAddon.libcUnixHurdLcong48(p.rawAddress.toString())
}

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    unixHurdNapiAddon.libcUnixHurdQsortR(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun brk(addr: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdBrk(addr.rawAddress.toString()) as Int).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdSbrk(increment.toLong().toString()) as String).toLong())

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun mallopt(param: CInt, value: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdMallopt(param.toInt(), value.toInt()) as Int).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixHurdNapiAddon.libcUnixHurdMallinfo(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallinfo2(): Mallinfo2 {
    val kmRetLayout = Mallinfo2.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixHurdNapiAddon.libcUnixHurdMallinfo2(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdMallocInfo(options.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    (unixHurdNapiAddon.libcUnixHurdMallocUsableSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun mallocTrim(pad: SizeT): CInt =
    (unixHurdNapiAddon.libcUnixHurdMallocTrim(pad.toLong().toString()) as Int).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr((unixHurdNapiAddon.libcUnixHurdIconvOpen(tocode.rawAddress.toString(), fromcode.rawAddress.toString()) as String).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    (unixHurdNapiAddon.libcUnixHurdIconv(cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()) as String).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    (unixHurdNapiAddon.libcUnixHurdIconvClose(cd.rawAddress.toString()) as Int).toCInt()

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetoptLong(argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()) as Int).toCInt()

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdBacktrace(buf.rawAddress.toString(), sz.toInt()) as Int).toCInt()

public actual fun reboot(howTo: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdReboot(howTo.toInt()) as Int).toCInt()

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdGetloadavg(loadavg.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdRegexec(preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()) as Int).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    (unixHurdNapiAddon.libcUnixHurdRegerror(errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()) as String).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    unixHurdNapiAddon.libcUnixHurdRegfree(preg.rawAddress.toString())
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    unixHurdNapiAddon.libcUnixHurdGlobfree(pglob.rawAddress.toString())
}

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdGlob64(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree64(pglob: MutPtr) {
    unixHurdNapiAddon.libcUnixHurdGlobfree64(pglob.rawAddress.toString())
}

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdGetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toCLong()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdLgetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toCLong()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdFgetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toCLong()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdSetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdLsetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdFsetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdListxattr(path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toCLong()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdLlistxattr(path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toCLong()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    (unixHurdNapiAddon.libcUnixHurdFlistxattr(filedes.toInt(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toCLong()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdRemovexattr(path.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdLremovexattr(path.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdFremovexattr(filedes.toInt(), name.rawAddress.toString()) as Int).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdDirname(path.rawAddress.toString()) as String).toLong())

public actual fun posixBasename(path: MutPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdPosixBasename(path.rawAddress.toString()) as String).toLong())

public actual fun gnuBasename(path: ConstPtr): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdGnuBasename(path.rawAddress.toString()) as String).toLong())

public actual fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdDlmopen(lmid.toLong().toString(), filename.rawAddress.toString(), flag.toInt()) as String).toLong())

public actual fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdDlinfo(handle.rawAddress.toString(), request.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    (unixHurdNapiAddon.libcUnixHurdDladdr1(addr.rawAddress.toString(), info.rawAddress.toString(), extraInfo.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixHurdNapiAddon.libcUnixHurdDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    unixHurdNapiAddon.libcUnixHurdFreelocale(loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixHurdNapiAddon.libcUnixHurdNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixHurdNapiAddon.libcUnixHurdUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdNlLanginfo(item.toInt()) as String).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr((unixHurdNapiAddon.libcUnixHurdNlLanginfoL(item.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixHurdNapiAddon.libcUnixHurdDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun gnuGetLibcRelease(): ConstPtr =
    ConstPtr((unixHurdNapiAddon.libcUnixHurdGnuGetLibcRelease() as String).toLong())

public actual fun gnuGetLibcVersion(): ConstPtr =
    ConstPtr((unixHurdNapiAddon.libcUnixHurdGnuGetLibcVersion() as String).toLong())
