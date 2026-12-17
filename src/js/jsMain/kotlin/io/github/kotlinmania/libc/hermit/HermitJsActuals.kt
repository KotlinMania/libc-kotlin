@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.hermit

import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val hermitNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun alloc(size: Usize, align: Usize): MutPtr =
    MutPtr((hermitNapiAddon.libcHermitAlloc(size.toLong().toString(), align.toLong().toString()) as String).toLong())

public actual fun allocZeroed(size: Usize, align: Usize): MutPtr =
    MutPtr((hermitNapiAddon.libcHermitAllocZeroed(size.toLong().toString(), align.toLong().toString()) as String).toLong())

public actual fun realloc(ptr: MutPtr, size: Usize, align: Usize, newSize: Usize): MutPtr =
    MutPtr((hermitNapiAddon.libcHermitRealloc(ptr.rawAddress.toString(), size.toLong().toString(), align.toLong().toString(), newSize.toLong().toString()) as String).toLong())

public actual fun dealloc(ptr: MutPtr, size: Usize, align: Usize) {
    hermitNapiAddon.libcHermitDealloc(ptr.rawAddress.toString(), size.toLong().toString(), align.toLong().toString())
}

public actual fun exit(status: Int): Nothing {
    hermitNapiAddon.libcHermitExit(status)
    kmAbort()
}

public actual fun abort(): Nothing {
    hermitNapiAddon.libcHermitAbort()
    kmAbort()
}

public actual fun errno(): Int =
    (hermitNapiAddon.libcHermitErrno() as Int)

public actual fun clockGettime(clockid: ClockidT, tp: MutPtr): Int =
    (hermitNapiAddon.libcHermitClockGettime(clockid, tp.rawAddress.toString()) as Int)

public actual fun nanosleep(req: ConstPtr): Int =
    (hermitNapiAddon.libcHermitNanosleep(req.rawAddress.toString()) as Int)

public actual fun availableParallelism(): Usize =
    (hermitNapiAddon.libcHermitAvailableParallelism() as String).toULong().toUsize()

public actual fun futexWait(address: MutPtr, expected: UInt, timeout: ConstPtr, flags: UInt): Int =
    (hermitNapiAddon.libcHermitFutexWait(address.rawAddress.toString(), expected.toInt(), timeout.rawAddress.toString(), flags.toInt()) as Int)

public actual fun futexWake(address: MutPtr, count: Int): Int =
    (hermitNapiAddon.libcHermitFutexWake(address.rawAddress.toString(), count) as Int)

public actual fun stat(path: ConstPtr, stat: MutPtr): Int =
    (hermitNapiAddon.libcHermitStat(path.rawAddress.toString(), stat.rawAddress.toString()) as Int)

public actual fun fstat(fd: Int, stat: MutPtr): Int =
    (hermitNapiAddon.libcHermitFstat(fd, stat.rawAddress.toString()) as Int)

public actual fun lstat(path: ConstPtr, stat: MutPtr): Int =
    (hermitNapiAddon.libcHermitLstat(path.rawAddress.toString(), stat.rawAddress.toString()) as Int)

public actual fun open(path: ConstPtr, flags: Int, mode: ModeT): Int =
    (hermitNapiAddon.libcHermitOpen(path.rawAddress.toString(), flags, mode.toInt()) as Int)

public actual fun unlink(path: ConstPtr): Int =
    (hermitNapiAddon.libcHermitUnlink(path.rawAddress.toString()) as Int)

public actual fun mkdir(path: ConstPtr, mode: ModeT): Int =
    (hermitNapiAddon.libcHermitMkdir(path.rawAddress.toString(), mode.toInt()) as Int)

public actual fun rmdir(path: ConstPtr): Int =
    (hermitNapiAddon.libcHermitRmdir(path.rawAddress.toString()) as Int)

public actual fun read(fd: Int, buf: MutPtr, len: Usize): Isize =
    (hermitNapiAddon.libcHermitRead(fd, buf.rawAddress.toString(), len.toLong().toString()) as String).toLong().toIsize()

public actual fun write(fd: Int, buf: ConstPtr, len: Usize): Isize =
    (hermitNapiAddon.libcHermitWrite(fd, buf.rawAddress.toString(), len.toLong().toString()) as String).toLong().toIsize()

public actual fun readv(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize =
    (hermitNapiAddon.libcHermitReadv(fd, iov.rawAddress.toString(), iovcnt.toLong().toString()) as String).toLong().toIsize()

public actual fun writev(fd: Int, iov: ConstPtr, iovcnt: Usize): Isize =
    (hermitNapiAddon.libcHermitWritev(fd, iov.rawAddress.toString(), iovcnt.toLong().toString()) as String).toLong().toIsize()

public actual fun close(fd: Int): Int =
    (hermitNapiAddon.libcHermitClose(fd) as Int)

public actual fun dup(fd: Int): Int =
    (hermitNapiAddon.libcHermitDup(fd) as Int)

public actual fun fcntl(fd: Int, cmd: Int, arg: Int): Int =
    (hermitNapiAddon.libcHermitFcntl(fd, cmd, arg) as Int)

public actual fun getdents64(fd: Int, dirp: MutPtr, count: Usize): Isize =
    (hermitNapiAddon.libcHermitGetdents64(fd, dirp.rawAddress.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun getaddrinfo(nodename: ConstPtr, servname: ConstPtr, hints: ConstPtr, res: MutPtr): Int =
    (hermitNapiAddon.libcHermitGetaddrinfo(nodename.rawAddress.toString(), servname.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString()) as Int)

public actual fun freeaddrinfo(ai: MutPtr) {
    hermitNapiAddon.libcHermitFreeaddrinfo(ai.rawAddress.toString())
}

public actual fun socket(domain: Int, ty: Int, protocol: Int): Int =
    (hermitNapiAddon.libcHermitSocket(domain, ty, protocol) as Int)

public actual fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    (hermitNapiAddon.libcHermitBind(sockfd, addr.rawAddress.toString(), addrlen.toInt()) as Int)

public actual fun listen(sockfd: Int, backlog: Int): Int =
    (hermitNapiAddon.libcHermitListen(sockfd, backlog) as Int)

public actual fun accept(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    (hermitNapiAddon.libcHermitAccept(sockfd, addr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int)

public actual fun connect(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    (hermitNapiAddon.libcHermitConnect(sockfd, addr.rawAddress.toString(), addrlen.toInt()) as Int)

public actual fun recv(sockfd: Int, buf: MutPtr, len: Usize, flags: Int): Isize =
    (hermitNapiAddon.libcHermitRecv(sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags) as String).toLong().toIsize()

public actual fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, addr: MutPtr, addrlen: MutPtr): Isize =
    (hermitNapiAddon.libcHermitRecvfrom(sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags, addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun send(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int): Isize =
    (hermitNapiAddon.libcHermitSend(sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags) as String).toLong().toIsize()

public actual fun sendto(sockfd: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, tolen: SocklenT): Isize =
    (hermitNapiAddon.libcHermitSendto(sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags, to.rawAddress.toString(), tolen.toInt()) as String).toLong().toIsize()

public actual fun getpeername(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    (hermitNapiAddon.libcHermitGetpeername(sockfd, addr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int)

public actual fun getsockname(sockfd: Int, addr: MutPtr, addrlen: MutPtr): Int =
    (hermitNapiAddon.libcHermitGetsockname(sockfd, addr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int)

public actual fun getsockopt(sockfd: Int, level: Int, optname: Int, optval: MutPtr, optlen: MutPtr): Int =
    (hermitNapiAddon.libcHermitGetsockopt(sockfd, level, optname, optval.rawAddress.toString(), optlen.rawAddress.toString()) as Int)

public actual fun setsockopt(sockfd: Int, level: Int, optname: Int, optval: ConstPtr, optlen: SocklenT): Int =
    (hermitNapiAddon.libcHermitSetsockopt(sockfd, level, optname, optval.rawAddress.toString(), optlen.toInt()) as Int)

public actual fun ioctl(sockfd: Int, cmd: Int, argp: MutPtr): Int =
    (hermitNapiAddon.libcHermitIoctl(sockfd, cmd, argp.rawAddress.toString()) as Int)

public actual fun shutdown(sockfd: Int, how: Int): Int =
    (hermitNapiAddon.libcHermitShutdown(sockfd, how) as Int)

public actual fun eventfd(initval: ULong, flags: Short): Int =
    (hermitNapiAddon.libcHermitEventfd(initval.toLong().toString(), flags.toInt()) as Int)

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: Int): Int =
    (hermitNapiAddon.libcHermitPoll(fds.rawAddress.toString(), nfds.toLong().toString(), timeout) as Int)
