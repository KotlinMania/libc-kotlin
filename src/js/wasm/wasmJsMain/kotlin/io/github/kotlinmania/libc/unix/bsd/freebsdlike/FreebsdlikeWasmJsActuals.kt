@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.ClockidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.MqdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.DevT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdFreebsdlikeNapiAddon(): JsAny?

private val unixBsdFreebsdlikeNapiAddon: JsAny? = loadUnixBsdFreebsdlikeNapiAddon()

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeSemDestroy(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeSemInit(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDaemon(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeGettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeChflags(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeChflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeChflagsat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeChflagsat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeClockGetres(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeClockGettime(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeClockSettime(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeClockGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadGetcpuclockid(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDirfd(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDuplocale(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeEndutxent()")
private external fun wasmLibcUnixBsdFreebsdlikeEndutxent(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFchflags(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFchflags(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFexecve(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFutimens(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeGetdomainname(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeGetdomainname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeGetgrentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeGetgrentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeGetpwentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeGetpwentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdFreebsdlikeGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdFreebsdlikeGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeGetpriority(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeGetresgid(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeGetresgid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeGetresuid(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeGetresuid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeGetutxent()")
private external fun wasmLibcUnixBsdFreebsdlikeGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeGetutxid(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeGetutxline(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeInitgroups(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeKevent(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeKevent(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeLchflags(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeLchflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeLutimes(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeMemrchr(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeMallocUsableSize(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeMallocUsableSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeMincore(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeMincore(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeNlLanginfoL(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePipe2(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikePosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikePosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikePpoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikePpoll(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikePreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikePreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadAttrGetNp(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadAttrGetNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadCondattrGetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadCondattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadCondattrSetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadCondattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikePthreadMainNp()")
private external fun wasmLibcUnixBsdFreebsdlikePthreadMainNp(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadMutexattrGetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadMutexattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadMutexattrSetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadMutexattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePthreadBarrierattrInit(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadBarrierattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePthreadBarrierattrDestroy(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadBarrierattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePthreadBarrierInit(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadBarrierInit(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePthreadBarrierDestroy(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadBarrierDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePthreadBarrierWait(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadBarrierWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePthreadGetNameNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadGetNameNp(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadSetNameNp(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadSetNameNp(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadGetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePthreadSetnameNp(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadSetnameNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikePtrace(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikePtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeUtrace(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeUtrace(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePututxline(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePututxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikePwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikePwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeQuerylocale(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeQuerylocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeRtprio(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeRtprio(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSchedRrGetInterval(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSchedGetparam(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSchedSetparam(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeSchedGetscheduler(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSemGetvalue(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSemTimedwait(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdFreebsdlikeSendfile(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdFreebsdlikeSendfile(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSetdomainname(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSetdomainname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSethostname(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSethostname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeSetresgid(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeSetresgid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeSetresuid(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeSetresuid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeSetutxent()")
private external fun wasmLibcUnixBsdFreebsdlikeSetutxent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeSysctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeSysctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeSysctlbyname(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeSysctlbyname(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeSysctlnametomib(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeSysctlnametomib(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeUselocale(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeNtpAdjtime(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeNtpAdjtime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeNtpGettime(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeNtpGettime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeIconvOpen(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeIconvOpen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeIconv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeIconv(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeIconvClose(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeIconvClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeExplicitBzero(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeExplicitBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeMemsetS(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeMemsetS(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeGethostid()")
private external fun wasmLibcUnixBsdFreebsdlikeGethostid(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeSethostid(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeSethostid(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeEui64Aton(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeEui64Aton(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeEui64Ntoa(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeEui64Ntoa(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeEui64Ntohost(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeEui64Ntohost(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeEui64Hostton(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeEui64Hostton(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeEaccess(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeEaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeKenv(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeKenv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeReboot(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeReboot(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeExect(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeExect(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeExecvP(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeExecvP(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeMkostemp(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeMkostemps(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikePosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikePosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePosixSpawnattrInit(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeMqClose(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeMqClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeMqGetattr(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeMqGetattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeMqNotify(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeMqNotify(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdFreebsdlikeMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdFreebsdlikeMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeMqReceive(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeMqSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeMqSend(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeMqSetattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeMqSetattr(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeMqTimedreceive(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeMqTimedsend(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeMqUnlink(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeGetentropy(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeLoginTty(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeLoginTty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFparseln(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFparseln(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeBacktrace(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeBacktrace(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeBacktraceSymbols(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeBacktraceSymbols(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeBacktraceSymbolsFd(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeBacktraceSymbolsFd(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeKvmOpen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeKvmOpen(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeKvmClose(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeKvmClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeKvmGetprocs(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeKvmGetprocs(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeKvmGetloadavg(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeKvmGetloadavg(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeKvmOpenfiles(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeKvmOpenfiles(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeKvmRead(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeKvmRead(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeKvmWrite(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeKvmWrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSemDestroy(unixBsdFreebsdlikeNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixBsdFreebsdlikeSemInit(unixBsdFreebsdlikeNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDaemon(unixBsdFreebsdlikeNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeGettimeofday(unixBsdFreebsdlikeNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeAccept4(unixBsdFreebsdlikeNapiAddon, s.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUlong): CInt =
    wasmLibcUnixBsdFreebsdlikeChflags(unixBsdFreebsdlikeNapiAddon, path.rawAddress.toString(), flags.toLong().toString()).toCInt()

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUlong, atflag: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeChflagsat(unixBsdFreebsdlikeNapiAddon, fd.toInt(), path.rawAddress.toString(), flags.toLong().toString(), atflag.toInt()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeClockNanosleep(unixBsdFreebsdlikeNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeClockGetres(unixBsdFreebsdlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeClockGettime(unixBsdFreebsdlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeClockSettime(unixBsdFreebsdlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeClockGetcpuclockid(unixBsdFreebsdlikeNapiAddon, pid, clkId.rawAddress.toString()).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadGetcpuclockid(unixBsdFreebsdlikeNapiAddon, thread.toLong().toString(), clkId.rawAddress.toString()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDirfd(unixBsdFreebsdlikeNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDuplocale(unixBsdFreebsdlikeNapiAddon, base.rawAddress.toString()).toLong())

public actual fun endutxent() {
    wasmLibcUnixBsdFreebsdlikeEndutxent(unixBsdFreebsdlikeNapiAddon)
}

public actual fun fchflags(fd: CInt, flags: CUlong): CInt =
    wasmLibcUnixBsdFreebsdlikeFchflags(unixBsdFreebsdlikeNapiAddon, fd.toInt(), flags.toLong().toString()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFexecve(unixBsdFreebsdlikeNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFutimens(unixBsdFreebsdlikeNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeGetdomainname(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeGetgrentR(unixBsdFreebsdlikeNapiAddon, grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeGetpwentR(unixBsdFreebsdlikeNapiAddon, pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeGetgrouplist(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeGetnameinfo(unixBsdFreebsdlikeNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeGetpriority(unixBsdFreebsdlikeNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeGetresgid(unixBsdFreebsdlikeNapiAddon, rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeGetresuid(unixBsdFreebsdlikeNapiAddon, ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeGetutxent(unixBsdFreebsdlikeNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeGetutxid(unixBsdFreebsdlikeNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeGetutxline(unixBsdFreebsdlikeNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasmLibcUnixBsdFreebsdlikeInitgroups(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), basegid.toInt()).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeKevent(unixBsdFreebsdlikeNapiAddon, kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun lchflags(path: ConstPtr, flags: CUlong): CInt =
    wasmLibcUnixBsdFreebsdlikeLchflags(unixBsdFreebsdlikeNapiAddon, path.rawAddress.toString(), flags.toLong().toString()).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeLutimes(unixBsdFreebsdlikeNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeMemrchr(unixBsdFreebsdlikeNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixBsdFreebsdlikeMkfifoat(unixBsdFreebsdlikeNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixBsdFreebsdlikeMknodat(unixBsdFreebsdlikeNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toInt()).toCInt()

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    wasmLibcUnixBsdFreebsdlikeMallocUsableSize(unixBsdFreebsdlikeNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeMincore(unixBsdFreebsdlikeNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdFreebsdlikeNewlocale(unixBsdFreebsdlikeNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeNlLanginfoL(unixBsdFreebsdlikeNapiAddon, item.toInt(), locale.rawAddress.toString()).toLong())

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePipe2(unixBsdFreebsdlikeNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixBsdFreebsdlikePosixFallocate(unixBsdFreebsdlikeNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePosixFadvise(unixBsdFreebsdlikeNapiAddon, fd.toInt(), offset.toString(), len.toString(), advise.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePpoll(unixBsdFreebsdlikeNapiAddon, fds.rawAddress.toString(), nfds.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixBsdFreebsdlikePreadv(unixBsdFreebsdlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun pthreadAttrGetNp(tid: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadAttrGetNp(unixBsdFreebsdlikeNapiAddon, tid.toLong().toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadAttrGetguardsize(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadAttrSetguardsize(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadAttrGetstack(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadCondattrGetclock(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadCondattrGetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadCondattrSetclock(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadCondattrSetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadMainNp(): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadMainNp(unixBsdFreebsdlikeNapiAddon).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadMutexTimedlock(unixBsdFreebsdlikeNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadMutexattrGetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadMutexattrSetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadBarrierattrInit(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadBarrierattrDestroy(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), shared.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), shared.toInt()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadBarrierInit(unixBsdFreebsdlikeNapiAddon, barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadBarrierDestroy(unixBsdFreebsdlikeNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadBarrierWait(unixBsdFreebsdlikeNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    wasmLibcUnixBsdFreebsdlikePthreadGetNameNp(unixBsdFreebsdlikeNapiAddon, tid.toLong().toString(), name.rawAddress.toString(), len.toLong().toString())
}

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    wasmLibcUnixBsdFreebsdlikePthreadSetNameNp(unixBsdFreebsdlikeNapiAddon, tid.toLong().toString(), name.rawAddress.toString())
}

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadGetnameNp(unixBsdFreebsdlikeNapiAddon, thread.toLong().toString(), buffer.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadSetnameNp(unixBsdFreebsdlikeNapiAddon, thread.toLong().toString(), name.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadSetschedparam(unixBsdFreebsdlikeNapiAddon, native.toLong().toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePthreadGetschedparam(unixBsdFreebsdlikeNapiAddon, native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePtrace(unixBsdFreebsdlikeNapiAddon, request.toInt(), pid, addr.rawAddress.toString(), data.toInt()).toCInt()

public actual fun utrace(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeUtrace(unixBsdFreebsdlikeNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikePututxline(unixBsdFreebsdlikeNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixBsdFreebsdlikePwritev(unixBsdFreebsdlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun querylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr(wasmLibcUnixBsdFreebsdlikeQuerylocale(unixBsdFreebsdlikeNapiAddon, mask.toInt(), loc.rawAddress.toString()).toLong())

public actual fun rtprio(function: CInt, pid: PidT, rtp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeRtprio(unixBsdFreebsdlikeNapiAddon, function.toInt(), pid, rtp.rawAddress.toString()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSchedRrGetInterval(unixBsdFreebsdlikeNapiAddon, pid, t.rawAddress.toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSchedGetparam(unixBsdFreebsdlikeNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSchedSetparam(unixBsdFreebsdlikeNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixBsdFreebsdlikeSchedGetscheduler(unixBsdFreebsdlikeNapiAddon, pid).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSchedSetscheduler(unixBsdFreebsdlikeNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSemGetvalue(unixBsdFreebsdlikeNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSemTimedwait(unixBsdFreebsdlikeNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun sendfile(fd: CInt, s: CInt, offset: OffT, nbytes: SizeT, hdtr: MutPtr, sbytes: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeSendfile(unixBsdFreebsdlikeNapiAddon, fd.toInt(), s.toInt(), offset.toString(), nbytes.toLong().toString(), hdtr.rawAddress.toString(), sbytes.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeSetdomainname(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeSethostname(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeSetpriority(unixBsdFreebsdlikeNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasmLibcUnixBsdFreebsdlikeSetresgid(unixBsdFreebsdlikeNapiAddon, rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasmLibcUnixBsdFreebsdlikeSetresuid(unixBsdFreebsdlikeNapiAddon, ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSettimeofday(unixBsdFreebsdlikeNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun setutxent() {
    wasmLibcUnixBsdFreebsdlikeSetutxent(unixBsdFreebsdlikeNapiAddon)
}

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixBsdFreebsdlikeShmOpen(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSigtimedwait(unixBsdFreebsdlikeNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSigwaitinfo(unixBsdFreebsdlikeNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeSysctl(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeSysctlbyname(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeSysctlnametomib(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), mibp.rawAddress.toString(), sizep.rawAddress.toString()).toCInt()

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdFreebsdlikeUselocale(unixBsdFreebsdlikeNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeUtimensat(unixBsdFreebsdlikeNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeNtpAdjtime(unixBsdFreebsdlikeNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeNtpGettime(unixBsdFreebsdlikeNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDlIteratePhdr(unixBsdFreebsdlikeNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasmLibcUnixBsdFreebsdlikeIconvOpen(unixBsdFreebsdlikeNapiAddon, tocode.rawAddress.toString(), fromcode.rawAddress.toString()).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasmLibcUnixBsdFreebsdlikeIconv(unixBsdFreebsdlikeNapiAddon, cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    wasmLibcUnixBsdFreebsdlikeIconvClose(unixBsdFreebsdlikeNapiAddon, cd.rawAddress.toString()).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasmLibcUnixBsdFreebsdlikeExplicitBzero(unixBsdFreebsdlikeNapiAddon, s.rawAddress.toString(), len.toLong().toString())
}

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeMemsetS(unixBsdFreebsdlikeNapiAddon, s.rawAddress.toString(), smax.toLong().toString(), c.toInt(), n.toLong().toString()).toCInt()

public actual fun gethostid(): CLong =
    wasmLibcUnixBsdFreebsdlikeGethostid(unixBsdFreebsdlikeNapiAddon).toLong().toCLong()

public actual fun sethostid(hostid: CLong) {
    wasmLibcUnixBsdFreebsdlikeSethostid(unixBsdFreebsdlikeNapiAddon, hostid.toLong().toString())
}

public actual fun eui64Aton(a: ConstPtr, e: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeEui64Aton(unixBsdFreebsdlikeNapiAddon, a.rawAddress.toString(), e.rawAddress.toString()).toCInt()

public actual fun eui64Ntoa(id: ConstPtr, a: MutPtr, len: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeEui64Ntoa(unixBsdFreebsdlikeNapiAddon, id.rawAddress.toString(), a.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun eui64Ntohost(hostname: MutPtr, len: SizeT, id: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeEui64Ntohost(unixBsdFreebsdlikeNapiAddon, hostname.rawAddress.toString(), len.toLong().toString(), id.rawAddress.toString()).toCInt()

public actual fun eui64Hostton(hostname: ConstPtr, id: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeEui64Hostton(unixBsdFreebsdlikeNapiAddon, hostname.rawAddress.toString(), id.rawAddress.toString()).toCInt()

public actual fun eaccess(path: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeEaccess(unixBsdFreebsdlikeNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun kenv(action: CInt, name: ConstPtr, value: MutPtr, len: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeKenv(unixBsdFreebsdlikeNapiAddon, action.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), len.toInt()).toCInt()

public actual fun reboot(howto: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeReboot(unixBsdFreebsdlikeNapiAddon, howto.toInt()).toCInt()

public actual fun exect(path: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeExect(unixBsdFreebsdlikeNapiAddon, path.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeExecvP(unixBsdFreebsdlikeNapiAddon, file.rawAddress.toString(), searchPath.rawAddress.toString(), argv.rawAddress.toString()).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeMkostemp(unixBsdFreebsdlikeNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeMkostemps(unixBsdFreebsdlikeNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawn(unixBsdFreebsdlikeNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnp(unixBsdFreebsdlikeNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrInit(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrDestroy(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetflags(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetflags(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(unixBsdFreebsdlikeNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsInit(unixBsdFreebsdlikeNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(unixBsdFreebsdlikeNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(unixBsdFreebsdlikeNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(unixBsdFreebsdlikeNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(unixBsdFreebsdlikeNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    wasmLibcUnixBsdFreebsdlikeMqClose(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeMqGetattr(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeMqNotify(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString(), notification.rawAddress.toString()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(wasmLibcUnixBsdFreebsdlikeMqOpen(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcUnixBsdFreebsdlikeMqReceive(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcUnixBsdFreebsdlikeMqSend(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeMqSetattr(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcUnixBsdFreebsdlikeMqTimedreceive(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeMqTimedsend(unixBsdFreebsdlikeNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeMqUnlink(unixBsdFreebsdlikeNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixBsdFreebsdlikeGetrandom(unixBsdFreebsdlikeNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeGetentropy(unixBsdFreebsdlikeNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeOpenpty(unixBsdFreebsdlikeNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasmLibcUnixBsdFreebsdlikeForkpty(unixBsdFreebsdlikeNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeLoginTty(unixBsdFreebsdlikeNapiAddon, fd.toInt()).toCInt()

public actual fun fparseln(stream: MutPtr, len: MutPtr, lineno: MutPtr, delim: ConstPtr, flags: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFparseln(unixBsdFreebsdlikeNapiAddon, stream.rawAddress.toString(), len.rawAddress.toString(), lineno.rawAddress.toString(), delim.rawAddress.toString(), flags.toInt()).toLong())

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    wasmLibcUnixBsdFreebsdlikeBacktrace(unixBsdFreebsdlikeNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString()).toULong().toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeBacktraceSymbols(unixBsdFreebsdlikeNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString()).toLong())

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeBacktraceSymbolsFd(unixBsdFreebsdlikeNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt()).toCInt()

public actual fun kvmOpen(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errstr: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeKvmOpen(unixBsdFreebsdlikeNapiAddon, execfile.rawAddress.toString(), corefile.rawAddress.toString(), swapfile.rawAddress.toString(), flags.toInt(), errstr.rawAddress.toString()).toLong())

public actual fun kvmClose(kd: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeKvmClose(unixBsdFreebsdlikeNapiAddon, kd.rawAddress.toString()).toCInt()

public actual fun kvmGetprocs(kd: MutPtr, op: CInt, arg: CInt, cnt: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeKvmGetprocs(unixBsdFreebsdlikeNapiAddon, kd.rawAddress.toString(), op.toInt(), arg.toInt(), cnt.rawAddress.toString()).toLong())

public actual fun kvmGetloadavg(kd: MutPtr, loadavg: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeKvmGetloadavg(unixBsdFreebsdlikeNapiAddon, kd.rawAddress.toString(), loadavg.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun kvmOpenfiles(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errbuf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeKvmOpenfiles(unixBsdFreebsdlikeNapiAddon, execfile.rawAddress.toString(), corefile.rawAddress.toString(), swapfile.rawAddress.toString(), flags.toInt(), errbuf.rawAddress.toString()).toLong())

public actual fun kvmRead(kd: MutPtr, addr: CUlong, buf: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeKvmRead(unixBsdFreebsdlikeNapiAddon, kd.rawAddress.toString(), addr.toLong().toString(), buf.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun kvmWrite(kd: MutPtr, addr: CUlong, buf: ConstPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeKvmWrite(unixBsdFreebsdlikeNapiAddon, kd.rawAddress.toString(), addr.toLong().toString(), buf.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()
