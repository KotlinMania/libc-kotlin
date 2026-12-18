@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.MqdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeLinuxGnuNapiAddon(): JsAny?

private val unixLinuxlikeLinuxGnuNapiAddon: JsAny? = loadUnixLinuxlikeLinuxGnuNapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuFgetspentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuFgetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuSgetspentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuSgetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuGetspentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuQsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuQsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuGetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuSetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuSetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuGetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuSetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuPrlimit(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPrlimit(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuPrlimit64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPrlimit64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuUtmpname(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuUtmpname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuUtmpxname(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuUtmpxname(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGnuGetutxent()")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuGetutxid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuGetutxline(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuPututxline(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGnuSetutxent()")
private external fun wasmLibcUnixLinuxlikeLinuxGnuSetutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGnuEndutxent()")
private external fun wasmLibcUnixLinuxlikeLinuxGnuEndutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGnuGetpt()")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetpt(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuMallopt(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMallopt(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuGettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuGetentropy(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuGetauxval(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetauxval(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuAdjtimex(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuAdjtimex(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuNtpAdjtime(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuNtpAdjtime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuNtpGettime(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuNtpGettime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuClockAdjtime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuClockAdjtime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuFanotifyMark(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuFanotifyMark(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuPreadv2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPreadv2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuPwritev2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPwritev2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuPreadv64v2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPreadv64v2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuPwritev64v2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPwritev64v2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuRenameat2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuRenameat2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuExplicitBzero(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuExplicitBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuReallocarray(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuReallocarray(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuCtermid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuCtermid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuBacktrace(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuBacktrace(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuBacktraceSymbols(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuBacktraceSymbols(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(addon: JsAny?, p0: String, p1: Int, p2: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuGlob64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGlob64(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuGlobfree64(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGlobfree64(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxGnuPtrace(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuGetpriority(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuPthreadSigqueue(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPthreadSigqueue(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuMallinfo(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMallinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuMallinfo2(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMallinfo2(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGnuMallocStats()")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMallocStats(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuMallocInfo(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMallocInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuMallocUsableSize(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMallocUsableSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuGetpwentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetpwentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuGetgrentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetgrentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuFgetpwentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuFgetpwentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuFgetgrentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuFgetgrentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPutpwent(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPutpwent(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPutgrent(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPutgrent(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuSethostid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuSethostid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuMemfdCreate(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMemfdCreate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuMlock2(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMlock2(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuEuidaccess(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuEuidaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuEaccess(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuEaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuAsctimeR(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuCtimeR(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuCtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuDirname(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuDirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuPosixBasename(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPosixBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuGnuBasename(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGnuBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuDlmopen(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuDlmopen(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuDlinfo(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuDlinfo(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuDladdr1(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuDladdr1(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuDlvsym(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuDlvsym(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuMallocTrim(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMallocTrim(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGnuGnuGetLibcRelease()")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGnuGetLibcRelease(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGnuGnuGetLibcVersion()")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGnuGetLibcVersion(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGnuGetmntentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuGetmntentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuExecveat(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuExecveat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuCloseRange(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuCloseRange(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuMqNotify(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMqNotify(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGnuEpollPwait2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuEpollPwait2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuMempcpy(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuMempcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxGnuTgkill(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuTgkill(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

public actual fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuFgetspentR(unixLinuxlikeLinuxGnuNapiAddon, fp.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuSgetspentR(unixLinuxlikeLinuxGnuNapiAddon, s.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetspentR(unixLinuxlikeLinuxGnuNapiAddon, spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasmLibcUnixLinuxlikeLinuxGnuQsortR(unixLinuxlikeLinuxGnuNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuSendmmsg(unixLinuxlikeLinuxGnuNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuRecvmmsg(unixLinuxlikeLinuxGnuNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetrlimit64(unixLinuxlikeLinuxGnuNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuSetrlimit64(unixLinuxlikeLinuxGnuNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetrlimit(unixLinuxlikeLinuxGnuNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuSetrlimit(unixLinuxlikeLinuxGnuNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun prlimit(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPrlimit(unixLinuxlikeLinuxGnuNapiAddon, pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()).toCInt()

public actual fun prlimit64(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPrlimit64(unixLinuxlikeLinuxGnuNapiAddon, pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()).toCInt()

public actual fun utmpname(file: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuUtmpname(unixLinuxlikeLinuxGnuNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuUtmpxname(unixLinuxlikeLinuxGnuNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuGetutxent(unixLinuxlikeLinuxGnuNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuGetutxid(unixLinuxlikeLinuxGnuNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuGetutxline(unixLinuxlikeLinuxGnuNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuPututxline(unixLinuxlikeLinuxGnuNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun setutxent() {
    wasmLibcUnixLinuxlikeLinuxGnuSetutxent(unixLinuxlikeLinuxGnuNapiAddon)
}

public actual fun endutxent() {
    wasmLibcUnixLinuxlikeLinuxGnuEndutxent(unixLinuxlikeLinuxGnuNapiAddon)
}

public actual fun getpt(): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetpt(unixLinuxlikeLinuxGnuNapiAddon).toCInt()

public actual fun mallopt(param: CInt, value: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuMallopt(unixLinuxlikeLinuxGnuNapiAddon, param.toInt(), value.toInt()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGettimeofday(unixLinuxlikeLinuxGnuNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetentropy(unixLinuxlikeLinuxGnuNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeLinuxGnuGetrandom(unixLinuxlikeLinuxGnuNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun getauxval(type: CUlong): CUlong =
    wasmLibcUnixLinuxlikeLinuxGnuGetauxval(unixLinuxlikeLinuxGnuNapiAddon, type.toLong().toString()).toULong().toCUlong()

public actual fun adjtimex(buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuAdjtimex(unixLinuxlikeLinuxGnuNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuNtpAdjtime(unixLinuxlikeLinuxGnuNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuNtpGettime(unixLinuxlikeLinuxGnuNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuClockAdjtime(unixLinuxlikeLinuxGnuNapiAddon, clkId.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuFanotifyMark(unixLinuxlikeLinuxGnuNapiAddon, fd.toInt(), flags.toInt(), mask.toLong().toString(), dirfd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeLinuxGnuPreadv2(unixLinuxlikeLinuxGnuNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()).toLong().toIsize()

public actual fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeLinuxGnuPwritev2(unixLinuxlikeLinuxGnuNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()).toLong().toIsize()

public actual fun preadv64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeLinuxGnuPreadv64v2(unixLinuxlikeLinuxGnuNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()).toLong().toIsize()

public actual fun pwritev64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeLinuxGnuPwritev64v2(unixLinuxlikeLinuxGnuNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()).toLong().toIsize()

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuRenameat2(unixLinuxlikeLinuxGnuNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasmLibcUnixLinuxlikeLinuxGnuExplicitBzero(unixLinuxlikeLinuxGnuNapiAddon, s.rawAddress.toString(), len.toLong().toString())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuReallocarray(unixLinuxlikeLinuxGnuNapiAddon, ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuCtermid(unixLinuxlikeLinuxGnuNapiAddon, s.rawAddress.toString()).toLong())

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuBacktrace(unixLinuxlikeLinuxGnuNapiAddon, buf.rawAddress.toString(), sz.toInt()).toCInt()

public actual fun backtraceSymbols(buffer: ConstPtr, len: CInt): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuBacktraceSymbols(unixLinuxlikeLinuxGnuNapiAddon, buffer.rawAddress.toString(), len.toInt()).toLong())

public actual fun backtraceSymbolsFd(buffer: ConstPtr, len: CInt, fd: CInt) {
    wasmLibcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(unixLinuxlikeLinuxGnuNapiAddon, buffer.rawAddress.toString(), len.toInt(), fd.toInt())
}

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGlob64(unixLinuxlikeLinuxGnuNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree64(pglob: MutPtr) {
    wasmLibcUnixLinuxlikeLinuxGnuGlobfree64(unixLinuxlikeLinuxGnuNapiAddon, pglob.rawAddress.toString())
}

public actual fun ptrace(request: CUint, vararg variadicArgs: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxGnuPtrace(unixLinuxlikeLinuxGnuNapiAddon, request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toCLong()

public actual fun pthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(unixLinuxlikeLinuxGnuNapiAddon, attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(unixLinuxlikeLinuxGnuNapiAddon, attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun getpriority(which: PriorityWhichT, who: IdT): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetpriority(unixLinuxlikeLinuxGnuNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuSetpriority(unixLinuxlikeLinuxGnuNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(unixLinuxlikeLinuxGnuNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(unixLinuxlikeLinuxGnuNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasmLibcUnixLinuxlikeLinuxGnuPthreadSigqueue(unixLinuxlikeLinuxGnuNapiAddon, thread.toLong().toString(), sig.toInt(), valueAddr.toString()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(unixLinuxlikeLinuxGnuNapiAddon, thread.toLong().toString(), retval.rawAddress.toString()).toCInt()

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(unixLinuxlikeLinuxGnuNapiAddon, thread.toLong().toString(), retval.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixLinuxlikeLinuxGnuMallinfo(unixLinuxlikeLinuxGnuNapiAddon, kmRetAddr.toString())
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
        wasmLibcUnixLinuxlikeLinuxGnuMallinfo2(unixLinuxlikeLinuxGnuNapiAddon, kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocStats() {
    wasmLibcUnixLinuxlikeLinuxGnuMallocStats(unixLinuxlikeLinuxGnuNapiAddon)
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuMallocInfo(unixLinuxlikeLinuxGnuNapiAddon, options.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasmLibcUnixLinuxlikeLinuxGnuMallocUsableSize(unixLinuxlikeLinuxGnuNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetpwentR(unixLinuxlikeLinuxGnuNapiAddon, pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuGetgrentR(unixLinuxlikeLinuxGnuNapiAddon, grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuFgetpwentR(unixLinuxlikeLinuxGnuNapiAddon, stream.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuFgetgrentR(unixLinuxlikeLinuxGnuNapiAddon, stream.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun putpwent(p: ConstPtr, stream: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPutpwent(unixLinuxlikeLinuxGnuNapiAddon, p.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun putgrent(grp: ConstPtr, stream: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPutgrent(unixLinuxlikeLinuxGnuNapiAddon, grp.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun sethostid(hostid: CLong): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuSethostid(unixLinuxlikeLinuxGnuNapiAddon, hostid.toLong().toString()).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuMemfdCreate(unixLinuxlikeLinuxGnuNapiAddon, name.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuMlock2(unixLinuxlikeLinuxGnuNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuEuidaccess(unixLinuxlikeLinuxGnuNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuEaccess(unixLinuxlikeLinuxGnuNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuAsctimeR(unixLinuxlikeLinuxGnuNapiAddon, tm.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuCtimeR(unixLinuxlikeLinuxGnuNapiAddon, timep.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuDirname(unixLinuxlikeLinuxGnuNapiAddon, path.rawAddress.toString()).toLong())

public actual fun posixBasename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuPosixBasename(unixLinuxlikeLinuxGnuNapiAddon, path.rawAddress.toString()).toLong())

public actual fun gnuBasename(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuGnuBasename(unixLinuxlikeLinuxGnuNapiAddon, path.rawAddress.toString()).toLong())

public actual fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuDlmopen(unixLinuxlikeLinuxGnuNapiAddon, lmid.toLong().toString(), filename.rawAddress.toString(), flag.toInt()).toLong())

public actual fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuDlinfo(unixLinuxlikeLinuxGnuNapiAddon, handle.rawAddress.toString(), request.toInt(), info.rawAddress.toString()).toCInt()

public actual fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuDladdr1(unixLinuxlikeLinuxGnuNapiAddon, addr.rawAddress.toString(), info.rawAddress.toString(), extraInfo.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuDlvsym(unixLinuxlikeLinuxGnuNapiAddon, handle.rawAddress.toString(), symbol.rawAddress.toString(), version.rawAddress.toString()).toLong())

public actual fun mallocTrim(pad: SizeT): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuMallocTrim(unixLinuxlikeLinuxGnuNapiAddon, pad.toLong().toString()).toCInt()

public actual fun gnuGetLibcRelease(): ConstPtr =
    ConstPtr(wasmLibcUnixLinuxlikeLinuxGnuGnuGetLibcRelease(unixLinuxlikeLinuxGnuNapiAddon).toLong())

public actual fun gnuGetLibcVersion(): ConstPtr =
    ConstPtr(wasmLibcUnixLinuxlikeLinuxGnuGnuGetLibcVersion(unixLinuxlikeLinuxGnuNapiAddon).toLong())

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(unixLinuxlikeLinuxGnuNapiAddon, actions.rawAddress.toString(), path.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(unixLinuxlikeLinuxGnuNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(unixLinuxlikeLinuxGnuNapiAddon, actions.rawAddress.toString(), from.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(unixLinuxlikeLinuxGnuNapiAddon, actions.rawAddress.toString(), tcfd.toInt()).toCInt()

public actual fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuGetmntentR(unixLinuxlikeLinuxGnuNapiAddon, stream.rawAddress.toString(), mntbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()).toLong())

public actual fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuExecveat(unixLinuxlikeLinuxGnuNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun closeRange(first: CUint, last: CUint, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuCloseRange(unixLinuxlikeLinuxGnuNapiAddon, first.toInt(), last.toInt(), flags.toInt()).toCInt()

public actual fun mqNotify(mqdes: MqdT, sevp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuMqNotify(unixLinuxlikeLinuxGnuNapiAddon, mqdes.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun epollPwait2(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuEpollPwait2(unixLinuxlikeLinuxGnuNapiAddon, epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun mempcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxGnuMempcpy(unixLinuxlikeLinuxGnuNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuTgkill(unixLinuxlikeLinuxGnuNapiAddon, tgid, tid, sig.toInt()).toCInt()
