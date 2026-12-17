@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.emscripten

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.toIsize

private val unixLinuxlikeEmscriptenNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun abs(i: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenSrand(seed.toInt())
}

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun setpwent() {
    unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenSetpwent()
}

public actual fun endpwent() {
    unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr((unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetpwent() as String).toLong())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr((unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenErrnoLocation() as String).toLong())

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenPosixFallocate(fd.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()) as Int).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr((unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenNlLanginfoL(item.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenAccept4(fd.toInt(), addr.rawAddress.toString(), len.rawAddress.toString(), flg.toInt()) as Int).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetloadavg(loadavg.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenMremap(addr.rawAddress.toString(), len.toLong().toString(), newLen.toLong().toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGlobfree(pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenMkstemps(template.rawAddress.toString(), suffixlen.toInt()) as Int).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenNlLanginfo(item.toInt()) as String).toLong())

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenSendmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sync() {
    unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenSync()
}

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetgrgid(gid.toInt()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeEmscriptenNapiAddon.libcUnixLinuxlikeEmscriptenGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()
