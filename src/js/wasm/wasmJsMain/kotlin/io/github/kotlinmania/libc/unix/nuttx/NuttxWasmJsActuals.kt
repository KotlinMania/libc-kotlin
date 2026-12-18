@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.nuttx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNuttxNapiAddon(): JsAny?

private val unixNuttxNapiAddon: JsAny? = loadUnixNuttxNapiAddon()

@JsFun("(addon) => addon.libcUnixNuttxErrno()")
private external fun wasmLibcUnixNuttxErrno(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNuttxBind(p0, p1, p2)")
private external fun wasmLibcUnixNuttxBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNuttxIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNuttxIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixNuttxDirfd(p0)")
private external fun wasmLibcUnixNuttxDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNuttxRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNuttxRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNuttxPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixNuttxPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNuttxClockGettime(p0, p1)")
private external fun wasmLibcUnixNuttxClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNuttxFutimens(p0, p1)")
private external fun wasmLibcUnixNuttxFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNuttxPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixNuttxPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNuttxPthreadSetnameNp(p0, p1)")
private external fun wasmLibcUnixNuttxPthreadSetnameNp(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNuttxPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixNuttxPthreadGetnameNp(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNuttxGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixNuttxGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon) => addon.libcUnixNuttxArc4random()")
private external fun wasmLibcUnixNuttxArc4random(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNuttxArc4randomBuf(p0, p1)")
private external fun wasmLibcUnixNuttxArc4randomBuf(addon: JsAny?, p0: String, p1: String)

public actual fun errno(): MutPtr =
    MutPtr(wasmLibcUnixNuttxErrno(unixNuttxNapiAddon).toLong())

public actual fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    wasmLibcUnixNuttxBind(unixNuttxNapiAddon, sockfd, addr.rawAddress.toString(), addrlen.toInt())

public actual fun ioctl(fd: Int, request: Int, vararg variadicArgs: Long): Int =
    wasmLibcUnixNuttxIoctl(unixNuttxNapiAddon, fd, request, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())

public actual fun dirfd(dirp: MutPtr): Int =
    wasmLibcUnixNuttxDirfd(unixNuttxNapiAddon, dirp.rawAddress.toString())

public actual fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, srcAddr: MutPtr, addrlen: MutPtr): Int =
    wasmLibcUnixNuttxRecvfrom(unixNuttxNapiAddon, sockfd, buf.rawAddress.toString(), len.toLong().toString(), flags, srcAddr.rawAddress.toString(), addrlen.rawAddress.toString())

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): Int =
    wasmLibcUnixNuttxPthreadCreate(unixNuttxNapiAddon, thread.rawAddress.toString(), attr.rawAddress.toString(), startRoutine.rawAddress.toString(), arg.rawAddress.toString())

public actual fun clockGettime(clockid: ClockidT, tp: MutPtr): Int =
    wasmLibcUnixNuttxClockGettime(unixNuttxNapiAddon, clockid, tp.rawAddress.toString())

public actual fun futimens(fd: Int, times: ConstPtr): Int =
    wasmLibcUnixNuttxFutimens(unixNuttxNapiAddon, fd, times.rawAddress.toString())

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): Int =
    wasmLibcUnixNuttxPthreadCondattrSetclock(unixNuttxNapiAddon, attr.rawAddress.toString(), clockId)

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): Int =
    wasmLibcUnixNuttxPthreadSetnameNp(unixNuttxNapiAddon, thread, name.rawAddress.toString())

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: Usize): Int =
    wasmLibcUnixNuttxPthreadGetnameNp(unixNuttxNapiAddon, thread, name.rawAddress.toString(), len.toLong().toString())

public actual fun getrandom(buf: MutPtr, buflen: Usize, flags: UInt): Isize =
    wasmLibcUnixNuttxGetrandom(unixNuttxNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun arc4random(): UInt =
    wasmLibcUnixNuttxArc4random(unixNuttxNapiAddon).toUInt()

public actual fun arc4randomBuf(bytes: MutPtr, nbytes: Usize) {
    wasmLibcUnixNuttxArc4randomBuf(unixNuttxNapiAddon, bytes.rawAddress.toString(), nbytes.toLong().toString())
}
