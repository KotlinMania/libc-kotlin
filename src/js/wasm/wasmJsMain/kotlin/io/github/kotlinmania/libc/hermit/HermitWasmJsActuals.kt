@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.hermit

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadHermitNapiAddon(): JsAny?

private val hermitNapiAddon: JsAny? = loadHermitNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcHermitAlloc(p0, p1)")
private external fun wasmLibcHermitAlloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcHermitAllocZeroed(p0, p1)")
private external fun wasmLibcHermitAllocZeroed(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcHermitRealloc(p0, p1, p2, p3)")
private external fun wasmLibcHermitRealloc(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcHermitDealloc(p0, p1, p2)")
private external fun wasmLibcHermitDealloc(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0) => addon.libcHermitExit(p0)")
private external fun wasmLibcHermitExit(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcHermitAbort()")
private external fun wasmLibcHermitAbort(addon: JsAny?)

@JsFun("(addon) => addon.libcHermitErrno()")
private external fun wasmLibcHermitErrno(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcHermitClockGettime(p0, p1)")
private external fun wasmLibcHermitClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcHermitNanosleep(p0)")
private external fun wasmLibcHermitNanosleep(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcHermitAvailableParallelism()")
private external fun wasmLibcHermitAvailableParallelism(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcHermitFutexWait(p0, p1, p2, p3)")
private external fun wasmLibcHermitFutexWait(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcHermitFutexWake(p0, p1)")
private external fun wasmLibcHermitFutexWake(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcHermitStat(p0, p1)")
private external fun wasmLibcHermitStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcHermitFstat(p0, p1)")
private external fun wasmLibcHermitFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcHermitLstat(p0, p1)")
private external fun wasmLibcHermitLstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitOpen(p0, p1, p2)")
private external fun wasmLibcHermitOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcHermitUnlink(p0)")
private external fun wasmLibcHermitUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcHermitMkdir(p0, p1)")
private external fun wasmLibcHermitMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcHermitRmdir(p0)")
private external fun wasmLibcHermitRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitRead(p0, p1, p2)")
private external fun wasmLibcHermitRead(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcHermitWrite(p0, p1, p2)")
private external fun wasmLibcHermitWrite(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcHermitReadv(p0, p1, p2)")
private external fun wasmLibcHermitReadv(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcHermitWritev(p0, p1, p2)")
private external fun wasmLibcHermitWritev(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcHermitClose(p0)")
private external fun wasmLibcHermitClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcHermitDup(p0)")
private external fun wasmLibcHermitDup(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitFcntl(p0, p1, p2)")
private external fun wasmLibcHermitFcntl(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitGetdents64(p0, p1, p2)")
private external fun wasmLibcHermitGetdents64(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcHermitGetaddrinfo(p0, p1, p2, p3)")
private external fun wasmLibcHermitGetaddrinfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcHermitFreeaddrinfo(p0)")
private external fun wasmLibcHermitFreeaddrinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcHermitSocket(p0, p1, p2)")
private external fun wasmLibcHermitSocket(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitBind(p0, p1, p2)")
private external fun wasmLibcHermitBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcHermitListen(p0, p1)")
private external fun wasmLibcHermitListen(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitAccept(p0, p1, p2)")
private external fun wasmLibcHermitAccept(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitConnect(p0, p1, p2)")
private external fun wasmLibcHermitConnect(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcHermitRecv(p0, p1, p2, p3)")
private external fun wasmLibcHermitRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcHermitRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcHermitRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcHermitSend(p0, p1, p2, p3)")
private external fun wasmLibcHermitSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcHermitSendto(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcHermitSendto(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcHermitGetpeername(p0, p1, p2)")
private external fun wasmLibcHermitGetpeername(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitGetsockname(p0, p1, p2)")
private external fun wasmLibcHermitGetsockname(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcHermitGetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcHermitGetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcHermitSetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcHermitSetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitIoctl(p0, p1, p2)")
private external fun wasmLibcHermitIoctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcHermitShutdown(p0, p1)")
private external fun wasmLibcHermitShutdown(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcHermitEventfd(p0, p1)")
private external fun wasmLibcHermitEventfd(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcHermitPoll(p0, p1, p2)")
private external fun wasmLibcHermitPoll(addon: JsAny?, p0: String, p1: String, p2: Int): Int

public actual fun alloc(size: Usize, align: Usize): MutPtr =
    MutPtr(wasmLibcHermitAlloc(hermitNapiAddon, size.toLong().toString(), align.toLong().toString()).toLong())

public actual fun allocZeroed(size: Usize, align: Usize): MutPtr =
    MutPtr(wasmLibcHermitAllocZeroed(hermitNapiAddon, size.toLong().toString(), align.toLong().toString()).toLong())

public actual fun realloc(ptr: MutPtr, size: Usize, align: Usize, newSize: Usize): MutPtr =
    MutPtr(wasmLibcHermitRealloc(hermitNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), align.toLong().toString(), newSize.toLong().toString()).toLong())

public actual fun dealloc(ptr: MutPtr, size: Usize, align: Usize) {
    wasmLibcHermitDealloc(hermitNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), align.toLong().toString())
}

public actual fun exit(status: Int): Nothing {
    wasmLibcHermitExit(hermitNapiAddon, status)
    kmAbort()
}

public actual fun abort(): Nothing {
    wasmLibcHermitAbort(hermitNapiAddon)
    kmAbort()
}

public actual fun errno(): Int =
    wasmLibcHermitErrno(hermitNapiAddon)

public actual fun clockGettime(clockid: ClockidT, tp: MutPtr): Int =
    wasmLibcHermitClockGettime(hermitNapiAddon, clockid, tp.rawAddress.toString())

public actual fun nanosleep(req: ConstPtr): Int =
    wasmLibcHermitNanosleep(hermitNapiAddon, req.rawAddress.toString())

public actual fun availableParallelism(): Usize =
    wasmLibcHermitAvailableParallelism(hermitNapiAddon).toULong().toUsize()

public actual fun futexWait(address: MutPtr, expected: UInt, timeout: ConstPtr, flags: UInt): Int =
    wasmLibcHermitFutexWait(hermitNapiAddon, address.rawAddress.toString(), expected.toInt(), timeout.rawAddress.toString(), flags.toInt())

public actual fun futexWake(address: MutPtr, count: Int): Int =
    wasmLibcHermitFutexWake(hermitNapiAddon, address.rawAddress.toString(), count)

public actual fun stat(path: ConstPtr, stat: MutPtr): Int =
    wasmLibcHermitStat(hermitNapiAddon, path.rawAddress.toString(), stat.rawAddress.toString())

public actual fun fstat(fd: Int, stat: MutPtr): Int =
    wasmLibcHermitFstat(hermitNapiAddon, fd, stat.rawAddress.toString())

public actual fun lstat(path: ConstPtr, stat: MutPtr): Int =
    wasmLibcHermitLstat(hermitNapiAddon, path.rawAddress.toString(), stat.rawAddress.toString())

public actual fun open(path: ConstPtr, flags: Int, mode: ModeT): Int =
    wasmLibcHermitOpen(hermitNapiAddon, path.rawAddress.toString(), flags, mode.toInt())

public actual fun unlink(path: ConstPtr): Int =
    wasmLibcHermitUnlink(hermitNapiAddon, path.rawAddress.toString())

public actual fun mkdir(path: ConstPtr, mode: ModeT): Int =
    wasmLibcHermitMkdir(hermitNapiAddon, path.rawAddress.toString(), mode.toInt())

public actual fun rmdir(path: ConstPtr): Int =
    wasmLibcHermitRmdir(hermitNapiAddon, path.rawAddress.toString())

public actual fun read(fd: Int, buf: MutPtr, len: Usize): Isize =
    wasmLibcHermitRead(hermitNapiAddon, fd, buf.rawAddress.toString(), len.toLong().toString()).toLong().toIsize()

public actual fun write(fd: Int, buf: ConstPtr, len: Usize): Isize =
    wasmLibcHermitWrite(hermitNapiAddon, fd, buf.rawAddress.toString(), len.toLong().toString()).toLong().toIsize()

public actual fun readv(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize =
    wasmLibcHermitReadv(hermitNapiAddon, fd, iov.rawAddress.toString(), iovcnt.toLong().toString()).toLong().toIsize()

public actual fun writev(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize =
    wasmLibcHermitWritev(hermitNapiAddon, fd, iov.rawAddress.toString(), iovcnt.toLong().toString()).toLong().toIsize()

public actual fun close(fd: Int): Int =
    wasmLibcHermitClose(hermitNapiAddon, fd)

public actual fun dup(fd: Int): Int =
    wasmLibcHermitDup(hermitNapiAddon, fd)

public actual fun fcntl(fd: Int, cmd: Int, arg: Int): Int =
    wasmLibcHermitFcntl(hermitNapiAddon, fd, cmd, arg)

public actual fun getdents64(fd: Int, dirp: MutPtr, count: Usize): Isize =
    wasmLibcHermitGetdents64(hermitNapiAddon, fd, dirp.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun getaddrinfo(nodename: ConstPtr, servname: ConstPtr, hints: ConstPtr, res: MutPtr): Int =
    wasmLibcHermitGetaddrinfo(hermitNapiAddon, nodename.rawAddress.toString(), servname.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString())

public actual fun freeaddrinfo(ai: MutPtr) {
    wasmLibcHermitFreeaddrinfo(hermitNapiAddon, ai.rawAddress.toString())
}

public actual fun socket(domain: Int, ty: Int, protocol: Int): Int =
    wasmLibcHermitSocket(hermitNapiAddon, domain, ty, protocol)

public actual fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    wasmLibcHermitBind(hermitNapiAddon, sockfd, addr.rawAddress.toString(), addrlen.toInt())

public actual fun listen(sockfd: Int, backlog: Int): Int =
    wasmLibcHermitListen(hermitNapiAddon, sockfd, backlog)

public actual fun accept(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    wasmLibcHermitAccept(hermitNapiAddon, sockfd, addr.rawAddress.toString(), addrlen.rawAddress.toString())

public actual fun connect(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    wasmLibcHermitConnect(hermitNapiAddon, sockfd, addr.rawAddress.toString(), addrlen.toInt())

public actual fun recv(sockfd: Int, buf: MutPtr, len: Usize, flags: Int): Isize =
    wasmLibcHermitRecv(hermitNapiAddon, sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags).toLong().toIsize()

public actual fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, addr: MutPtr, addrlen: MutPtr): Isize =
    wasmLibcHermitRecvfrom(hermitNapiAddon, sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags, addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun send(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int): Isize =
    wasmLibcHermitSend(hermitNapiAddon, sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags).toLong().toIsize()

public actual fun sendto(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, tolen: SocklenT): Isize =
    wasmLibcHermitSendto(hermitNapiAddon, sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags, to.rawAddress.toString(), tolen.toInt()).toLong().toIsize()

public actual fun getpeername(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    wasmLibcHermitGetpeername(hermitNapiAddon, sockfd, addr.rawAddress.toString(), addrlen.rawAddress.toString())

public actual fun getsockname(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    wasmLibcHermitGetsockname(hermitNapiAddon, sockfd, addr.rawAddress.toString(), addrlen.rawAddress.toString())

public actual fun getsockopt(sockfd: Int, level: Int, optname: Int, optval: MutPtr, optlen: MutPtr): Int =
    wasmLibcHermitGetsockopt(hermitNapiAddon, sockfd, level, optname, optval.rawAddress.toString(), optlen.rawAddress.toString())

public actual fun setsockopt(sockfd: Int, level: Int, optname: Int, optval: ConstPtr, optlen: SocklenT): Int =
    wasmLibcHermitSetsockopt(hermitNapiAddon, sockfd, level, optname, optval.rawAddress.toString(), optlen.toInt())

public actual fun ioctl(sockfd: Int, cmd: Int, argp: MutPtr): Int =
    wasmLibcHermitIoctl(hermitNapiAddon, sockfd, cmd, argp.rawAddress.toString())

public actual fun shutdown(sockfd: Int, how: Int): Int =
    wasmLibcHermitShutdown(hermitNapiAddon, sockfd, how)

public actual fun eventfd(initval: ULong, flags: Short): Int =
    wasmLibcHermitEventfd(hermitNapiAddon, initval.toLong().toString(), flags.toInt())

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: Int): Int =
    wasmLibcHermitPoll(hermitNapiAddon, fds.rawAddress.toString(), nfds.toLong().toString(), timeout)
