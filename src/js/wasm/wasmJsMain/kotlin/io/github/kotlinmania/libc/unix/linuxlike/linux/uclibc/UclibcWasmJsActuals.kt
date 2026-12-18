@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeLinuxUclibcNapiAddon(): JsAny?

private val unixLinuxlikeLinuxUclibcNapiAddon: JsAny? = loadUnixLinuxlikeLinuxUclibcNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcGettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxUclibcPtrace(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcPtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxUclibcSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxUclibcRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxUclibcOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxUclibcForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeLinuxUclibcGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxUclibcPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxUclibcPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxUclibcSethostid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcSethostid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxUclibcFanotifyMark(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcFanotifyMark(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcGetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcGetrlimit64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcSetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcSetrlimit64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcGetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcGetrlimit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcSetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcSetrlimit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUclibcGetpriority(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxUclibcSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxUclibcGetauxval(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcGetauxval(addon: JsAny?, p0: String): String

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcGettimeofday(unixLinuxlikeLinuxUclibcNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp(unixLinuxlikeLinuxUclibcNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp(unixLinuxlikeLinuxUclibcNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun ptrace(request: CUint, vararg variadicArgs: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxUclibcPtrace(unixLinuxlikeLinuxUclibcNapiAddon, request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toCLong()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcSendmmsg(unixLinuxlikeLinuxUclibcNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcRecvmmsg(unixLinuxlikeLinuxUclibcNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcOpenpty(unixLinuxlikeLinuxUclibcNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasmLibcUnixLinuxlikeLinuxUclibcForkpty(unixLinuxlikeLinuxUclibcNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcGetnameinfo(unixLinuxlikeLinuxUclibcNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikeLinuxUclibcPwritev(unixLinuxlikeLinuxUclibcNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikeLinuxUclibcPreadv(unixLinuxlikeLinuxUclibcNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun sethostid(hostid: CLong): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcSethostid(unixLinuxlikeLinuxUclibcNapiAddon, hostid.toLong().toString()).toCInt()

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcFanotifyMark(unixLinuxlikeLinuxUclibcNapiAddon, fd.toInt(), flags.toInt(), mask.toLong().toString(), dirfd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcGetrlimit64(unixLinuxlikeLinuxUclibcNapiAddon, resource.toLong().toString(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcSetrlimit64(unixLinuxlikeLinuxUclibcNapiAddon, resource.toLong().toString(), rlim.rawAddress.toString()).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcGetrlimit(unixLinuxlikeLinuxUclibcNapiAddon, resource.toLong().toString(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcSetrlimit(unixLinuxlikeLinuxUclibcNapiAddon, resource.toLong().toString(), rlim.rawAddress.toString()).toCInt()

public actual fun getpriority(which: PriorityWhichT, who: IdT): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcGetpriority(unixLinuxlikeLinuxUclibcNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcSetpriority(unixLinuxlikeLinuxUclibcNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    wasmLibcUnixLinuxlikeLinuxUclibcGetauxval(unixLinuxlikeLinuxUclibcNapiAddon, type.toLong().toString()).toULong().toCUlong()
