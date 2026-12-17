@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nuttx

import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private val unixNuttxNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun errno(): MutPtr =
    MutPtr((unixNuttxNapiAddon.libcUnixNuttxErrno() as String).toLong())

public actual fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    (unixNuttxNapiAddon.libcUnixNuttxBind(sockfd, addr.rawAddress.toString(), addrlen.toInt()) as Int)

public actual fun ioctl(fd: Int, request: Int, vararg variadicArgs: Long): Int =
    (unixNuttxNapiAddon.libcUnixNuttxIoctl(fd, request, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun dirfd(dirp: MutPtr): Int =
    (unixNuttxNapiAddon.libcUnixNuttxDirfd(dirp.rawAddress.toString()) as Int)

public actual fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, srcAddr: MutPtr, addrlen: MutPtr): Int =
    (unixNuttxNapiAddon.libcUnixNuttxRecvfrom(sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags, srcAddr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int)

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): Int =
    (unixNuttxNapiAddon.libcUnixNuttxPthreadCreate(thread.rawAddress.toString(), attr.rawAddress.toString(), startRoutine.rawAddress.toString(), arg.rawAddress.toString()) as Int)

public actual fun clockGettime(clockid: ClockidT, tp: MutPtr): Int =
    (unixNuttxNapiAddon.libcUnixNuttxClockGettime(clockid, tp.rawAddress.toString()) as Int)

public actual fun futimens(fd: Int, times: ConstPtr): Int =
    (unixNuttxNapiAddon.libcUnixNuttxFutimens(fd, times.rawAddress.toString()) as Int)

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): Int =
    (unixNuttxNapiAddon.libcUnixNuttxPthreadCondattrSetclock(attr.rawAddress.toString(), clockId) as Int)

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): Int =
    (unixNuttxNapiAddon.libcUnixNuttxPthreadSetnameNp(thread, name.rawAddress.toString()) as Int)

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: Usize): Int =
    (unixNuttxNapiAddon.libcUnixNuttxPthreadGetnameNp(thread, name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun getrandom(buf: MutPtr, buflen: Usize, flags: UInt): Isize =
    (unixNuttxNapiAddon.libcUnixNuttxGetrandom(buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun arc4random(): UInt =
    (unixNuttxNapiAddon.libcUnixNuttxArc4random() as Int).toUInt()

public actual fun arc4randomBuf(bytes: MutPtr, nbytes: Usize) {
    unixNuttxNapiAddon.libcUnixNuttxArc4randomBuf(bytes.rawAddress.toString(), nbytes.toLong().toString())
}
