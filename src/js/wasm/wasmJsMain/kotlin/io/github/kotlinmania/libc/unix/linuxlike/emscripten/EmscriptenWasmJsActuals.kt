@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.emscripten

import io.github.kotlinmania.libc.*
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

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeEmscriptenNapiAddon(): JsAny?

private val unixLinuxlikeEmscriptenNapiAddon: JsAny? = loadUnixLinuxlikeEmscriptenNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenGetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenSetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenAbs(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenLabs(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixLinuxlikeEmscriptenRand()")
private external fun wasmLibcUnixLinuxlikeEmscriptenRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenSrand(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenGettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeEmscriptenSetpwent()")
private external fun wasmLibcUnixLinuxlikeEmscriptenSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeEmscriptenEndpwent()")
private external fun wasmLibcUnixLinuxlikeEmscriptenEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeEmscriptenGetpwent()")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetpwent(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenMprotect(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeEmscriptenErrnoLocation()")
private external fun wasmLibcUnixLinuxlikeEmscriptenErrnoLocation(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeEmscriptenPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeEmscriptenPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeEmscriptenPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeEmscriptenPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenDup3(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenNlLanginfoL(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeEmscriptenAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeEmscriptenAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeEmscriptenGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenGetloadavg(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetloadavg(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcUnixLinuxlikeEmscriptenMremap(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcUnixLinuxlikeEmscriptenMremap(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: Int, p5: String, p6: String, p7: String, p8: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeEmscriptenGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenGlobfree(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenShmUnlink(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenSeekdir(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenTelldir(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenMadvise(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenMsync(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeEmscriptenRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeEmscriptenRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenMkstemps(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenNlLanginfo(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeEmscriptenSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeEmscriptenSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeEmscriptenRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeEmscriptenRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeEmscriptenSync()")
private external fun wasmLibcUnixLinuxlikeEmscriptenSync(addon: JsAny?)

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeEmscriptenIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeEmscriptenIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenGetpriority(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeEmscriptenSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeEmscriptenSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeEmscriptenGetentropy(p0, p1)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenGetgrgid(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeEmscriptenGetgrnam(p0)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeEmscriptenGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeEmscriptenGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeEmscriptenGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGetrlimit(unixLinuxlikeEmscriptenNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenSetrlimit(unixLinuxlikeEmscriptenNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixLinuxlikeEmscriptenStrerrorR(unixLinuxlikeEmscriptenNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenAbs(unixLinuxlikeEmscriptenNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixLinuxlikeEmscriptenLabs(unixLinuxlikeEmscriptenNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixLinuxlikeEmscriptenRand(unixLinuxlikeEmscriptenNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixLinuxlikeEmscriptenSrand(unixLinuxlikeEmscriptenNapiAddon, seed.toInt())
}

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGettimeofday(unixLinuxlikeEmscriptenNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun setpwent() {
    wasmLibcUnixLinuxlikeEmscriptenSetpwent(unixLinuxlikeEmscriptenNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixLinuxlikeEmscriptenEndpwent(unixLinuxlikeEmscriptenNapiAddon)
}

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeEmscriptenGetpwent(unixLinuxlikeEmscriptenNapiAddon).toLong())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixLinuxlikeEmscriptenShmOpen(unixLinuxlikeEmscriptenNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenMprotect(unixLinuxlikeEmscriptenNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeEmscriptenErrnoLocation(unixLinuxlikeEmscriptenNapiAddon).toLong())

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixLinuxlikeEmscriptenPosixFallocate(unixLinuxlikeEmscriptenNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixLinuxlikeEmscriptenPwritev(unixLinuxlikeEmscriptenNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixLinuxlikeEmscriptenPreadv(unixLinuxlikeEmscriptenNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenDup3(unixLinuxlikeEmscriptenNapiAddon, oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeEmscriptenNlLanginfoL(unixLinuxlikeEmscriptenNapiAddon, item.toInt(), locale.rawAddress.toString()).toLong())

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenAccept4(unixLinuxlikeEmscriptenNapiAddon, fd.toInt(), addr.rawAddress.toString(), len.rawAddress.toString(), flg.toInt()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGetnameinfo(unixLinuxlikeEmscriptenNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGetloadavg(unixLinuxlikeEmscriptenNapiAddon, loadavg.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixLinuxlikeEmscriptenMkfifoat(unixLinuxlikeEmscriptenNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeEmscriptenMremap(unixLinuxlikeEmscriptenNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), newLen.toLong().toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGlob(unixLinuxlikeEmscriptenNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixLinuxlikeEmscriptenGlobfree(unixLinuxlikeEmscriptenNapiAddon, pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenPosixMadvise(unixLinuxlikeEmscriptenNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenShmUnlink(unixLinuxlikeEmscriptenNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixLinuxlikeEmscriptenSeekdir(unixLinuxlikeEmscriptenNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixLinuxlikeEmscriptenTelldir(unixLinuxlikeEmscriptenNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenMadvise(unixLinuxlikeEmscriptenNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenMsync(unixLinuxlikeEmscriptenNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixLinuxlikeEmscriptenRecvfrom(unixLinuxlikeEmscriptenNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenMkstemps(unixLinuxlikeEmscriptenNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeEmscriptenNlLanginfo(unixLinuxlikeEmscriptenNapiAddon, item.toInt()).toLong())

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeEmscriptenSendmmsg(unixLinuxlikeEmscriptenNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenRecvmmsg(unixLinuxlikeEmscriptenNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun sync() {
    wasmLibcUnixLinuxlikeEmscriptenSync(unixLinuxlikeEmscriptenNapiAddon)
}

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeEmscriptenIoctl(unixLinuxlikeEmscriptenNapiAddon, fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGetpriority(unixLinuxlikeEmscriptenNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixLinuxlikeEmscriptenSetpriority(unixLinuxlikeEmscriptenNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGetentropy(unixLinuxlikeEmscriptenNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeEmscriptenGetgrgid(unixLinuxlikeEmscriptenNapiAddon, gid.toInt()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeEmscriptenGetgrnam(unixLinuxlikeEmscriptenNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGetgrnamR(unixLinuxlikeEmscriptenNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeEmscriptenGetgrgidR(unixLinuxlikeEmscriptenNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()
