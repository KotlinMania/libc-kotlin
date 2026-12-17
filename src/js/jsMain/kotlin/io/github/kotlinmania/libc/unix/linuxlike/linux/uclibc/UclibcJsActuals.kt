@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc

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

private val unixLinuxlikeLinuxUclibcNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp(attr.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp(attr.rawAddress.toString(), value.toInt()) as Int).toCInt()

public actual fun ptrace(request: CUint, vararg variadicArgs: Long): CLong =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toCLong()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcSendmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun sethostid(hostid: CLong): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcSethostid(hostid.toLong().toString()) as Int).toCInt()

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcFanotifyMark(fd.toInt(), flags.toInt(), mask.toLong().toString(), dirfd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcGetrlimit64(resource.toLong().toString(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcSetrlimit64(resource.toLong().toString(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcGetrlimit(resource.toLong().toString(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcSetrlimit(resource.toLong().toString(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getpriority(which: PriorityWhichT, who: IdT): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    (unixLinuxlikeLinuxUclibcNapiAddon.libcUnixLinuxlikeLinuxUclibcGetauxval(type.toLong().toString()) as String).toULong().toCUlong()
