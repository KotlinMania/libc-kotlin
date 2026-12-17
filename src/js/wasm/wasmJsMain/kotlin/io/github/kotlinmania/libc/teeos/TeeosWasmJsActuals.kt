@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.teeos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadTeeosNapiAddon(): JsAny?

private val teeosNapiAddon: JsAny? = loadTeeosNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcTeeosCalloc(p0, p1)")
private external fun wasmLibcTeeosCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcTeeosMalloc(p0)")
private external fun wasmLibcTeeosMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosRealloc(p0, p1)")
private external fun wasmLibcTeeosRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosAlignedAlloc(p0, p1)")
private external fun wasmLibcTeeosAlignedAlloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcTeeosFree(p0)")
private external fun wasmLibcTeeosFree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosPosixMemalign(p0, p1, p2)")
private external fun wasmLibcTeeosPosixMemalign(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosMemchr(p0, p1, p2)")
private external fun wasmLibcTeeosMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosWmemchr(p0, p1, p2)")
private external fun wasmLibcTeeosWmemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosMemcmp(p0, p1, p2)")
private external fun wasmLibcTeeosMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosMemcpy(p0, p1, p2)")
private external fun wasmLibcTeeosMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosMemmove(p0, p1, p2)")
private external fun wasmLibcTeeosMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosMemset(p0, p1, p2)")
private external fun wasmLibcTeeosMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon) => addon.libcTeeosPthreadSelf()")
private external fun wasmLibcTeeosPthreadSelf(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadJoin(p0, p1)")
private external fun wasmLibcTeeosPthreadJoin(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadExit(p0)")
private external fun wasmLibcTeeosPthreadExit(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcTeeosPthreadAttrInit(p0)")
private external fun wasmLibcTeeosPthreadAttrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadAttrDestroy(p0)")
private external fun wasmLibcTeeosPthreadAttrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcTeeosPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadAttrSetstacksize(p0, p1)")
private external fun wasmLibcTeeosPthreadAttrSetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadAttrGetstacksize(p0, p1)")
private external fun wasmLibcTeeosPthreadAttrGetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcTeeosPthreadAttrSettee(p0, p1, p2, p3)")
private external fun wasmLibcTeeosPthreadAttrSettee(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon) => addon.libcTeeosSchedYield()")
private external fun wasmLibcTeeosSchedYield(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadKeyCreate(p0, p1)")
private external fun wasmLibcTeeosPthreadKeyCreate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadKeyDelete(p0)")
private external fun wasmLibcTeeosPthreadKeyDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadGetspecific(p0)")
private external fun wasmLibcTeeosPthreadGetspecific(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadSetspecific(p0, p1)")
private external fun wasmLibcTeeosPthreadSetspecific(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadMutexDestroy(p0)")
private external fun wasmLibcTeeosPthreadMutexDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadMutexInit(p0, p1)")
private external fun wasmLibcTeeosPthreadMutexInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadMutexLock(p0)")
private external fun wasmLibcTeeosPthreadMutexLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadMutexTrylock(p0)")
private external fun wasmLibcTeeosPthreadMutexTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadMutexUnlock(p0)")
private external fun wasmLibcTeeosPthreadMutexUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadMutexattrDestroy(p0)")
private external fun wasmLibcTeeosPthreadMutexattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadMutexattrInit(p0)")
private external fun wasmLibcTeeosPthreadMutexattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadMutexattrSettype(p0, p1)")
private external fun wasmLibcTeeosPthreadMutexattrSettype(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadMutexattrSetpshared(p0, p1)")
private external fun wasmLibcTeeosPthreadMutexattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadCondBroadcast(p0)")
private external fun wasmLibcTeeosPthreadCondBroadcast(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadCondDestroy(p0)")
private external fun wasmLibcTeeosPthreadCondDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadCondInit(p0, p1)")
private external fun wasmLibcTeeosPthreadCondInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadCondSignal(p0)")
private external fun wasmLibcTeeosPthreadCondSignal(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadCondWait(p0, p1)")
private external fun wasmLibcTeeosPthreadCondWait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosPthreadCondTimedwait(p0, p1, p2)")
private external fun wasmLibcTeeosPthreadCondTimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadMutexattrSetrobust(p0, p1)")
private external fun wasmLibcTeeosPthreadMutexattrSetrobust(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcTeeosPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcTeeosPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadSpinInit(p0, p1)")
private external fun wasmLibcTeeosPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadSpinDestroy(p0)")
private external fun wasmLibcTeeosPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadSpinLock(p0)")
private external fun wasmLibcTeeosPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadSpinTrylock(p0)")
private external fun wasmLibcTeeosPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosPthreadSpinUnlock(p0)")
private external fun wasmLibcTeeosPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadSetschedprio(p0, p1)")
private external fun wasmLibcTeeosPthreadSetschedprio(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadOnce(p0, p1)")
private external fun wasmLibcTeeosPthreadOnce(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadEqual(p0, p1)")
private external fun wasmLibcTeeosPthreadEqual(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosPthreadMutexattrSetprotocol(p0, p1)")
private external fun wasmLibcTeeosPthreadMutexattrSetprotocol(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosPthreadAttrSetstack(p0, p1, p2)")
private external fun wasmLibcTeeosPthreadAttrSetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosPthreadSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcTeeosPthreadSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosPthreadGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcTeeosPthreadGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcTeeosPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcTeeosPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcTeeosScanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcTeeosScanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcTeeosSnprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcTeeosSnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcTeeosSprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcTeeosSprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcTeeosVsnprintf(p0, p1, p2, p3)")
private external fun wasmLibcTeeosVsnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosVsprintf(p0, p1, p2)")
private external fun wasmLibcTeeosVsprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcTeeosAbort()")
private external fun wasmLibcTeeosAbort(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosSchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcTeeosSchedGetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosSchedSetaffinity(p0, p1, p2)")
private external fun wasmLibcTeeosSchedSetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcTeeosSysconf(p0)")
private external fun wasmLibcTeeosSysconf(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcTeeosMmap(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcTeeosMmap(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosMunmap(p0, p1)")
private external fun wasmLibcTeeosMunmap(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcTeeosErrnoLocation()")
private external fun wasmLibcTeeosErrnoLocation(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcTeeosStrerror(p0)")
private external fun wasmLibcTeeosStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcTeeosClockGettime(p0, p1)")
private external fun wasmLibcTeeosClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcTeeosGetpid()")
private external fun wasmLibcTeeosGetpid(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosGettimeofday(p0, p1)")
private external fun wasmLibcTeeosGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcTeeosStrftime(p0, p1, p2, p3)")
private external fun wasmLibcTeeosStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcTeeosTime(p0)")
private external fun wasmLibcTeeosTime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcTeeosSemClose(p0)")
private external fun wasmLibcTeeosSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosSemDestroy(p0)")
private external fun wasmLibcTeeosSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosSemGetvalue(p0, p1)")
private external fun wasmLibcTeeosSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosSemInit(p0, p1, p2)")
private external fun wasmLibcTeeosSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcTeeosSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcTeeosSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcTeeosSemPost(p0)")
private external fun wasmLibcTeeosSemPost(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosSemUnlink(p0)")
private external fun wasmLibcTeeosSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosSemWait(p0)")
private external fun wasmLibcTeeosSemWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosSetlocale(p0, p1)")
private external fun wasmLibcTeeosSetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosStrcoll(p0, p1)")
private external fun wasmLibcTeeosStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosStrxfrm(p0, p1, p2)")
private external fun wasmLibcTeeosStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosStrtod(p0, p1)")
private external fun wasmLibcTeeosStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1, p2, p3) => addon.libcTeeosMbrtowc(p0, p1, p2, p3)")
private external fun wasmLibcTeeosMbrtowc(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosWcrtomb(p0, p1, p2)")
private external fun wasmLibcTeeosWcrtomb(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcTeeosWctob(p0)")
private external fun wasmLibcTeeosWctob(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosSrandom(p0)")
private external fun wasmLibcTeeosSrandom(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosInitstate(p0, p1, p2)")
private external fun wasmLibcTeeosInitstate(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcTeeosSetstate(p0)")
private external fun wasmLibcTeeosSetstate(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcTeeosRandom()")
private external fun wasmLibcTeeosRandom(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcTeeosStrchr(p0, p1)")
private external fun wasmLibcTeeosStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcTeeosStrlen(p0)")
private external fun wasmLibcTeeosStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosStrcmp(p0, p1)")
private external fun wasmLibcTeeosStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosStrcpy(p0, p1)")
private external fun wasmLibcTeeosStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosStrncmp(p0, p1, p2)")
private external fun wasmLibcTeeosStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosStrncpy(p0, p1, p2)")
private external fun wasmLibcTeeosStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosStrnlen(p0, p1)")
private external fun wasmLibcTeeosStrnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosStrrchr(p0, p1)")
private external fun wasmLibcTeeosStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcTeeosStrstr(p0, p1)")
private external fun wasmLibcTeeosStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcTeeosWcschr(p0, p1)")
private external fun wasmLibcTeeosWcschr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcTeeosWcslen(p0)")
private external fun wasmLibcTeeosWcslen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcTeeosIsalpha(p0)")
private external fun wasmLibcTeeosIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIsascii(p0)")
private external fun wasmLibcTeeosIsascii(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIsdigit(p0)")
private external fun wasmLibcTeeosIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIslower(p0)")
private external fun wasmLibcTeeosIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIsprint(p0)")
private external fun wasmLibcTeeosIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIsspace(p0)")
private external fun wasmLibcTeeosIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcTeeosIswctype(p0, p1)")
private external fun wasmLibcTeeosIswctype(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcTeeosIswdigit(p0)")
private external fun wasmLibcTeeosIswdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIswlower(p0)")
private external fun wasmLibcTeeosIswlower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIswspace(p0)")
private external fun wasmLibcTeeosIswspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosIswupper(p0)")
private external fun wasmLibcTeeosIswupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosTowupper(p0)")
private external fun wasmLibcTeeosTowupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosTowlower(p0)")
private external fun wasmLibcTeeosTowlower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosAtan(p0)")
private external fun wasmLibcTeeosAtan(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosCeil(p0)")
private external fun wasmLibcTeeosCeil(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosCeilf(p0)")
private external fun wasmLibcTeeosCeilf(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosExp(p0)")
private external fun wasmLibcTeeosExp(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosFabs(p0)")
private external fun wasmLibcTeeosFabs(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosFloor(p0)")
private external fun wasmLibcTeeosFloor(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0, p1) => addon.libcTeeosFrexp(p0, p1)")
private external fun wasmLibcTeeosFrexp(addon: JsAny?, p0: Double, p1: String): Double

@JsFun("(addon, p0) => addon.libcTeeosLog(p0)")
private external fun wasmLibcTeeosLog(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosLog2(p0)")
private external fun wasmLibcTeeosLog2(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0, p1) => addon.libcTeeosPow(p0, p1)")
private external fun wasmLibcTeeosPow(addon: JsAny?, p0: Double, p1: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosRoundf(p0)")
private external fun wasmLibcTeeosRoundf(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0, p1) => addon.libcTeeosScalbn(p0, p1)")
private external fun wasmLibcTeeosScalbn(addon: JsAny?, p0: Double, p1: Int): Double

@JsFun("(addon, p0) => addon.libcTeeosSqrt(p0)")
private external fun wasmLibcTeeosSqrt(addon: JsAny?, p0: Double): Double

@JsFun("(addon, p0) => addon.libcTeeosAbs(p0)")
private external fun wasmLibcTeeosAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTeeosAtof(p0)")
private external fun wasmLibcTeeosAtof(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0) => addon.libcTeeosAtoi(p0)")
private external fun wasmLibcTeeosAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcTeeosAtol(p0)")
private external fun wasmLibcTeeosAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcTeeosAtoll(p0)")
private external fun wasmLibcTeeosAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcTeeosBsearch(p0, p1, p2, p3, p4)")
private external fun wasmLibcTeeosBsearch(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosDiv(p0, p1, p2)")
private external fun wasmLibcTeeosDiv(addon: JsAny?, p0: Int, p1: Int, p2: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcTeeosEcvt(p0, p1, p2, p3)")
private external fun wasmLibcTeeosEcvt(addon: JsAny?, p0: Double, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcTeeosImaxabs(p0)")
private external fun wasmLibcTeeosImaxabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcTeeosLlabs(p0)")
private external fun wasmLibcTeeosLlabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcTeeosQsort(p0, p1, p2, p3)")
private external fun wasmLibcTeeosQsort(addon: JsAny?, p0: String, p1: String, p2: String, p3: String)

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosStrtoul(p0, p1, p2)")
private external fun wasmLibcTeeosStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcTeeosStrtol(p0, p1, p2)")
private external fun wasmLibcTeeosStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcTeeosWcstod(p0, p1)")
private external fun wasmLibcTeeosWcstod(addon: JsAny?, p0: String, p1: String): Double

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosCalloc(teeosNapiAddon, nobj.toLong().toString(), size.toLong().toString()).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosMalloc(teeosNapiAddon, size.toLong().toString()).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosRealloc(teeosNapiAddon, p.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun alignedAlloc(align: SizeT, len: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosAlignedAlloc(teeosNapiAddon, align.toLong().toString(), len.toLong().toString()).toLong())

public actual fun free(p: MutPtr) {
    wasmLibcTeeosFree(teeosNapiAddon, p.rawAddress.toString())
}

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasmLibcTeeosPosixMemalign(teeosNapiAddon, memptr.rawAddress.toString(), align.toLong().toString(), size.toLong().toString()).toCInt()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosMemchr(teeosNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosWmemchr(teeosNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcTeeosMemcmp(teeosNapiAddon, cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosMemcpy(teeosNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosMemmove(teeosNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosMemset(teeosNapiAddon, dest.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun pthreadSelf(): PthreadT =
    wasmLibcTeeosPthreadSelf(teeosNapiAddon).toULong().toCUlong()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasmLibcTeeosPthreadJoin(teeosNapiAddon, native.toLong().toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasmLibcTeeosPthreadExit(teeosNapiAddon, value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasmLibcTeeosPthreadAttrInit(teeosNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasmLibcTeeosPthreadAttrDestroy(teeosNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcTeeosPthreadAttrGetstack(teeosNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasmLibcTeeosPthreadAttrSetstacksize(teeosNapiAddon, attr.rawAddress.toString(), stackSize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    wasmLibcTeeosPthreadAttrGetstacksize(teeosNapiAddon, attr.rawAddress.toString(), size.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSettee(attr: MutPtr, ca: CInt, taskId: CInt, shadow: CInt): CInt =
    wasmLibcTeeosPthreadAttrSettee(teeosNapiAddon, attr.rawAddress.toString(), ca.toInt(), taskId.toInt(), shadow.toInt()).toCInt()

public actual fun schedYield(): CInt =
    wasmLibcTeeosSchedYield(teeosNapiAddon).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasmLibcTeeosPthreadKeyCreate(teeosNapiAddon, key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasmLibcTeeosPthreadKeyDelete(teeosNapiAddon, key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasmLibcTeeosPthreadGetspecific(teeosNapiAddon, key.toInt()).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasmLibcTeeosPthreadSetspecific(teeosNapiAddon, key.toInt(), value.rawAddress.toString()).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadMutexDestroy(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasmLibcTeeosPthreadMutexInit(teeosNapiAddon, lock.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadMutexLock(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadMutexTrylock(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadMutexUnlock(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasmLibcTeeosPthreadMutexattrDestroy(teeosNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasmLibcTeeosPthreadMutexattrInit(teeosNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasmLibcTeeosPthreadMutexattrSettype(teeosNapiAddon, attr.rawAddress.toString(), type.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcTeeosPthreadMutexattrSetpshared(teeosNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasmLibcTeeosPthreadCondBroadcast(teeosNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasmLibcTeeosPthreadCondDestroy(teeosNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasmLibcTeeosPthreadCondInit(teeosNapiAddon, cond.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasmLibcTeeosPthreadCondSignal(teeosNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasmLibcTeeosPthreadCondWait(teeosNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString()).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcTeeosPthreadCondTimedwait(teeosNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    wasmLibcTeeosPthreadMutexattrSetrobust(teeosNapiAddon, attr.rawAddress.toString(), robustness.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcTeeosPthreadCreate(teeosNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcTeeosPthreadSpinInit(teeosNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadSpinDestroy(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadSpinLock(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadSpinTrylock(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcTeeosPthreadSpinUnlock(teeosNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasmLibcTeeosPthreadSetschedprio(teeosNapiAddon, native.toLong().toString(), priority.toInt()).toCInt()

public actual fun pthreadOnce(pot: MutPtr, f: CFnPtr?): CInt =
    wasmLibcTeeosPthreadOnce(teeosNapiAddon, pot.rawAddress.toString(), (f?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadEqual(p1: PthreadT, p2: PthreadT): CInt =
    wasmLibcTeeosPthreadEqual(teeosNapiAddon, p1.toLong().toString(), p2.toLong().toString()).toCInt()

public actual fun pthreadMutexattrSetprotocol(a: MutPtr, protocol: CInt): CInt =
    wasmLibcTeeosPthreadMutexattrSetprotocol(teeosNapiAddon, a.rawAddress.toString(), protocol.toInt()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stack: MutPtr, size: SizeT): CInt =
    wasmLibcTeeosPthreadAttrSetstack(teeosNapiAddon, attr.rawAddress.toString(), stack.rawAddress.toString(), size.toLong().toString()).toCInt()

public actual fun pthreadSetaffinityNp(td: PthreadT, size: SizeT, set: ConstPtr): CInt =
    wasmLibcTeeosPthreadSetaffinityNp(teeosNapiAddon, td.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun pthreadGetaffinityNp(td: PthreadT, size: SizeT, set: MutPtr): CInt =
    wasmLibcTeeosPthreadGetaffinityNp(teeosNapiAddon, td.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun printf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcTeeosPrintf(teeosNapiAddon, fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun scanf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcTeeosScanf(teeosNapiAddon, fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcTeeosSnprintf(teeosNapiAddon, s.rawAddress.toString(), n.toLong().toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sprintf(s: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcTeeosSprintf(teeosNapiAddon, s.rawAddress.toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun vsnprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, ap: VaList): CInt =
    wasmLibcTeeosVsnprintf(teeosNapiAddon, s.rawAddress.toString(), n.toLong().toString(), fmt.rawAddress.toString(), ap.rawAddress.toString()).toCInt()

public actual fun vsprintf(s: MutPtr, fmt: ConstPtr, ap: VaList): CInt =
    wasmLibcTeeosVsprintf(teeosNapiAddon, s.rawAddress.toString(), fmt.rawAddress.toString(), ap.rawAddress.toString()).toCInt()

public actual fun abort(): Nothing {
    wasmLibcTeeosAbort(teeosNapiAddon)
    kmAbort()
}

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcTeeosSchedGetaffinity(teeosNapiAddon, pid.toInt(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcTeeosSchedSetaffinity(teeosNapiAddon, pid.toInt(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun sysconf(name: CInt): CLong =
    wasmLibcTeeosSysconf(teeosNapiAddon, name.toInt()).toLong().toCLong()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasmLibcTeeosMmap(teeosNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasmLibcTeeosMunmap(teeosNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcTeeosErrnoLocation(teeosNapiAddon).toLong())

public actual fun strerror(e: CInt): MutPtr =
    MutPtr(wasmLibcTeeosStrerror(teeosNapiAddon, e.toInt()).toLong())

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasmLibcTeeosClockGettime(teeosNapiAddon, clockId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun getpid(): PidT =
    wasmLibcTeeosGetpid(teeosNapiAddon).toCInt()

public actual fun gettimeofday(tv: MutPtr, tz: MutPtr): CInt =
    wasmLibcTeeosGettimeofday(teeosNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun strftime(restrict: MutPtr, sz: SizeT, restrict1: ConstPtr, restrict2: ConstPtr): SizeT =
    wasmLibcTeeosStrftime(teeosNapiAddon, restrict.rawAddress.toString(), sz.toLong().toString(), restrict1.rawAddress.toString(), restrict2.rawAddress.toString()).toULong().toUsize()

public actual fun time(t: MutPtr): TimeT =
    wasmLibcTeeosTime(teeosNapiAddon, t.rawAddress.toString()).toLong().toCLong()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcTeeosSemClose(teeosNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcTeeosSemDestroy(teeosNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, valp: MutPtr): CInt =
    wasmLibcTeeosSemGetvalue(teeosNapiAddon, sem.rawAddress.toString(), valp.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcTeeosSemInit(teeosNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun semOpen(name: ConstPtr, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcTeeosSemOpen(teeosNapiAddon, name.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun semPost(sem: MutPtr): CInt =
    wasmLibcTeeosSemPost(teeosNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcTeeosSemUnlink(teeosNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun semWait(sem: MutPtr): CInt =
    wasmLibcTeeosSemWait(teeosNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun setlocale(cat: CInt, name: ConstPtr): MutPtr =
    MutPtr(wasmLibcTeeosSetlocale(teeosNapiAddon, cat.toInt(), name.rawAddress.toString()).toLong())

public actual fun strcoll(l: ConstPtr, r: ConstPtr): CInt =
    wasmLibcTeeosStrcoll(teeosNapiAddon, l.rawAddress.toString(), r.rawAddress.toString()).toCInt()

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasmLibcTeeosStrxfrm(teeosNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun strtod(s: ConstPtr, p: MutPtr): CDouble =
    wasmLibcTeeosStrtod(teeosNapiAddon, s.rawAddress.toString(), p.rawAddress.toString()).toCDouble()

public actual fun mbrtowc(wc: MutPtr, src: ConstPtr, n: SizeT, st: MutPtr): SizeT =
    wasmLibcTeeosMbrtowc(teeosNapiAddon, wc.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString(), st.rawAddress.toString()).toULong().toUsize()

public actual fun wcrtomb(s: MutPtr, wc: WcharT, st: MutPtr): SizeT =
    wasmLibcTeeosWcrtomb(teeosNapiAddon, s.rawAddress.toString(), wc.toInt(), st.rawAddress.toString()).toULong().toUsize()

public actual fun wctob(c: WintT): CInt =
    wasmLibcTeeosWctob(teeosNapiAddon, c.toInt()).toCInt()

public actual fun srandom(seed: CUint) {
    wasmLibcTeeosSrandom(teeosNapiAddon, seed.toInt())
}

public actual fun initstate(seed: CUint, state: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosInitstate(teeosNapiAddon, seed.toInt(), state.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun setstate(state: MutPtr): MutPtr =
    MutPtr(wasmLibcTeeosSetstate(teeosNapiAddon, state.rawAddress.toString()).toLong())

public actual fun random(): CLong =
    wasmLibcTeeosRandom(teeosNapiAddon).toLong().toCLong()

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcTeeosStrchr(teeosNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun strlen(cs: ConstPtr): SizeT =
    wasmLibcTeeosStrlen(teeosNapiAddon, cs.rawAddress.toString()).toULong().toUsize()

public actual fun strcmp(l: ConstPtr, r: ConstPtr): CInt =
    wasmLibcTeeosStrcmp(teeosNapiAddon, l.rawAddress.toString(), r.rawAddress.toString()).toCInt()

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcTeeosStrcpy(teeosNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncmp(l: ConstPtr, r: ConstPtr, n: SizeT): CInt =
    wasmLibcTeeosStrncmp(teeosNapiAddon, l.rawAddress.toString(), r.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcTeeosStrncpy(teeosNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    wasmLibcTeeosStrnlen(teeosNapiAddon, cs.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcTeeosStrrchr(teeosNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun strstr(h: ConstPtr, n: ConstPtr): MutPtr =
    MutPtr(wasmLibcTeeosStrstr(teeosNapiAddon, h.rawAddress.toString(), n.rawAddress.toString()).toLong())

public actual fun wcschr(s: ConstPtr, c: WcharT): MutPtr =
    MutPtr(wasmLibcTeeosWcschr(teeosNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun wcslen(s: ConstPtr): SizeT =
    wasmLibcTeeosWcslen(teeosNapiAddon, s.rawAddress.toString()).toULong().toUsize()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcTeeosIsalpha(teeosNapiAddon, c.toInt()).toCInt()

public actual fun isascii(c: CInt): CInt =
    wasmLibcTeeosIsascii(teeosNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcTeeosIsdigit(teeosNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcTeeosIslower(teeosNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcTeeosIsprint(teeosNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcTeeosIsspace(teeosNapiAddon, c.toInt()).toCInt()

public actual fun iswctype(wc: WintT, ttype: WctypeT): CInt =
    wasmLibcTeeosIswctype(teeosNapiAddon, wc.toInt(), ttype.toLong().toString()).toCInt()

public actual fun iswdigit(wc: WintT): CInt =
    wasmLibcTeeosIswdigit(teeosNapiAddon, wc.toInt()).toCInt()

public actual fun iswlower(wc: WintT): CInt =
    wasmLibcTeeosIswlower(teeosNapiAddon, wc.toInt()).toCInt()

public actual fun iswspace(wc: WintT): CInt =
    wasmLibcTeeosIswspace(teeosNapiAddon, wc.toInt()).toCInt()

public actual fun iswupper(wc: WintT): CInt =
    wasmLibcTeeosIswupper(teeosNapiAddon, wc.toInt()).toCInt()

public actual fun towupper(wc: WintT): WintT =
    wasmLibcTeeosTowupper(teeosNapiAddon, wc.toInt()).toCUint()

public actual fun towlower(wc: WintT): WintT =
    wasmLibcTeeosTowlower(teeosNapiAddon, wc.toInt()).toCUint()

public actual fun atan(x: CDouble): CDouble =
    wasmLibcTeeosAtan(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun ceil(x: CDouble): CDouble =
    wasmLibcTeeosCeil(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun ceilf(x: CFloat): CFloat =
    wasmLibcTeeosCeilf(teeosNapiAddon, x.toDouble()).toFloat().toCFloat()

public actual fun exp(x: CDouble): CDouble =
    wasmLibcTeeosExp(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun fabs(x: CDouble): CDouble =
    wasmLibcTeeosFabs(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun floor(x: CDouble): CDouble =
    wasmLibcTeeosFloor(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun frexp(x: CDouble, e: MutPtr): CDouble =
    wasmLibcTeeosFrexp(teeosNapiAddon, x.toDouble(), e.rawAddress.toString()).toCDouble()

public actual fun log(x: CDouble): CDouble =
    wasmLibcTeeosLog(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun log2(x: CDouble): CDouble =
    wasmLibcTeeosLog2(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun pow(x: CDouble, y: CDouble): CDouble =
    wasmLibcTeeosPow(teeosNapiAddon, x.toDouble(), y.toDouble()).toCDouble()

public actual fun roundf(x: CFloat): CFloat =
    wasmLibcTeeosRoundf(teeosNapiAddon, x.toDouble()).toFloat().toCFloat()

public actual fun scalbn(x: CDouble, n: CInt): CDouble =
    wasmLibcTeeosScalbn(teeosNapiAddon, x.toDouble(), n.toInt()).toCDouble()

public actual fun sqrt(x: CDouble): CDouble =
    wasmLibcTeeosSqrt(teeosNapiAddon, x.toDouble()).toCDouble()

public actual fun abs(x: CInt): CInt =
    wasmLibcTeeosAbs(teeosNapiAddon, x.toInt()).toCInt()

public actual fun atof(s: ConstPtr): CDouble =
    wasmLibcTeeosAtof(teeosNapiAddon, s.rawAddress.toString()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    wasmLibcTeeosAtoi(teeosNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    wasmLibcTeeosAtol(teeosNapiAddon, s.rawAddress.toString()).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    wasmLibcTeeosAtoll(teeosNapiAddon, s.rawAddress.toString()).toLong().toCLonglong()

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nel: SizeT, width: SizeT, cmp: CFnPtr): MutPtr =
    MutPtr(wasmLibcTeeosBsearch(teeosNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nel.toLong().toString(), width.toLong().toString(), cmp.rawAddress.toString()).toLong())

public actual fun div(num: CInt, den: CInt): DivT {
    val kmRetLayout = DivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcTeeosDiv(teeosNapiAddon, num.toInt(), den.toInt(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun ecvt(x: CDouble, n: CInt, dp: MutPtr, sign: MutPtr): MutPtr =
    MutPtr(wasmLibcTeeosEcvt(teeosNapiAddon, x.toDouble(), n.toInt(), dp.rawAddress.toString(), sign.rawAddress.toString()).toLong())

public actual fun imaxabs(a: IntmaxT): IntmaxT =
    wasmLibcTeeosImaxabs(teeosNapiAddon, a.toString()).toLong()

public actual fun llabs(a: CLonglong): CLonglong =
    wasmLibcTeeosLlabs(teeosNapiAddon, a.toLong().toString()).toLong().toCLonglong()

public actual fun qsort(base: MutPtr, nel: SizeT, width: SizeT, cmp: CFnPtr) {
    wasmLibcTeeosQsort(teeosNapiAddon, base.rawAddress.toString(), nel.toLong().toString(), width.toLong().toString(), cmp.rawAddress.toString())
}

public actual fun strtoul(s: ConstPtr, p: MutPtr, base: CInt): CUlong =
    wasmLibcTeeosStrtoul(teeosNapiAddon, s.rawAddress.toString(), p.rawAddress.toString(), base.toInt()).toULong().toCUlong()

public actual fun strtol(s: ConstPtr, p: MutPtr, base: CInt): CLong =
    wasmLibcTeeosStrtol(teeosNapiAddon, s.rawAddress.toString(), p.rawAddress.toString(), base.toInt()).toLong().toCLong()

public actual fun wcstod(s: ConstPtr, p: MutPtr): CDouble =
    wasmLibcTeeosWcstod(teeosNapiAddon, s.rawAddress.toString(), p.rawAddress.toString()).toCDouble()
