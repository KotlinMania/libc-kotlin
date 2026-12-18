@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.wasi

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadWasiNapiAddon(): JsAny?

private val wasiNapiAddon: JsAny? = loadWasiNapiAddon()

@JsFun("(addon) => addon.libcWasiGetENVIRON()")
private external fun wasmLibcWasiGetENVIRON(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcWasiSetENVIRON(p0)")
private external fun wasmLibcWasiSetENVIRON(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcWasiGetCLOCKMONOTONIC1()")
private external fun wasmLibcWasiGetCLOCKMONOTONIC1(addon: JsAny?): Int

@JsFun("(addon) => addon.libcWasiGetCLOCKREALTIME1()")
private external fun wasmLibcWasiGetCLOCKREALTIME1(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcWasiExit(p0)")
private external fun wasmLibcWasiExit(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcWasiAbort()")
private external fun wasmLibcWasiAbort(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcWasiAlignedAlloc(p0, p1)")
private external fun wasmLibcWasiAlignedAlloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiCalloc(p0, p1)")
private external fun wasmLibcWasiCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWasiFree(p0)")
private external fun wasmLibcWasiFree(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcWasiGetenv(p0)")
private external fun wasmLibcWasiGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiMalloc(p0)")
private external fun wasmLibcWasiMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiMallocUsableSize(p0)")
private external fun wasmLibcWasiMallocUsableSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiSbrk(p0)")
private external fun wasmLibcWasiSbrk(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcWasiRand()")
private external fun wasmLibcWasiRand(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiRead(p0, p1, p2)")
private external fun wasmLibcWasiRead(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiRealloc(p0, p1)")
private external fun wasmLibcWasiRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiSetenv(p0, p1, p2)")
private external fun wasmLibcWasiSetenv(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcWasiUnsetenv(p0)")
private external fun wasmLibcWasiUnsetenv(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcWasiClearenv()")
private external fun wasmLibcWasiClearenv(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWrite(p0, p1, p2)")
private external fun wasmLibcWasiWrite(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiFopen(p0, p1)")
private external fun wasmLibcWasiFopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiFreopen(p0, p1, p2)")
private external fun wasmLibcWasiFreopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcWasiFclose(p0)")
private external fun wasmLibcWasiFclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiRemove(p0)")
private external fun wasmLibcWasiRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiRename(p0, p1)")
private external fun wasmLibcWasiRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiFeof(p0)")
private external fun wasmLibcWasiFeof(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiFerror(p0)")
private external fun wasmLibcWasiFerror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiFflush(p0)")
private external fun wasmLibcWasiFflush(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiClearerr(p0)")
private external fun wasmLibcWasiClearerr(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcWasiFseek(p0, p1, p2)")
private external fun wasmLibcWasiFseek(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcWasiFtell(p0)")
private external fun wasmLibcWasiFtell(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiRewind(p0)")
private external fun wasmLibcWasiRewind(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcWasiFgetpos(p0, p1)")
private external fun wasmLibcWasiFgetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFsetpos(p0, p1)")
private external fun wasmLibcWasiFsetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiFread(p0, p1, p2, p3)")
private external fun wasmLibcWasiFread(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiFwrite(p0, p1, p2, p3)")
private external fun wasmLibcWasiFwrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcWasiFgetc(p0)")
private external fun wasmLibcWasiFgetc(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiGetc(p0)")
private external fun wasmLibcWasiGetc(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcWasiGetchar()")
private external fun wasmLibcWasiGetchar(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcWasiUngetc(p0, p1)")
private external fun wasmLibcWasiUngetc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFputc(p0, p1)")
private external fun wasmLibcWasiFputc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPutc(p0, p1)")
private external fun wasmLibcWasiPutc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiPutchar(p0)")
private external fun wasmLibcWasiPutchar(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFputs(p0, p1)")
private external fun wasmLibcWasiFputs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiPuts(p0)")
private external fun wasmLibcWasiPuts(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPerror(p0)")
private external fun wasmLibcWasiPerror(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcWasiSrand(p0)")
private external fun wasmLibcWasiSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcWasiAtexit(p0)")
private external fun wasmLibcWasiAtexit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiAtQuickExit(p0)")
private external fun wasmLibcWasiAtQuickExit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiQuickExit(p0)")
private external fun wasmLibcWasiQuickExit(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcWasiPosixMemalign(p0, p1, p2)")
private external fun wasmLibcWasiPosixMemalign(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcWasiRandR(p0)")
private external fun wasmLibcWasiRandR(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcWasiRandom()")
private external fun wasmLibcWasiRandom(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcWasiSrandom(p0)")
private external fun wasmLibcWasiSrandom(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcWasiPutenv(p0)")
private external fun wasmLibcWasiPutenv(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcWasiClock()")
private external fun wasmLibcWasiClock(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcWasiTime(p0)")
private external fun wasmLibcWasiTime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiDifftime(p0, p1)")
private external fun wasmLibcWasiDifftime(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0) => addon.libcWasiMktime(p0)")
private external fun wasmLibcWasiMktime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiStrftime(p0, p1, p2, p3)")
private external fun wasmLibcWasiStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcWasiGmtime(p0)")
private external fun wasmLibcWasiGmtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiGmtimeR(p0, p1)")
private external fun wasmLibcWasiGmtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWasiLocaltime(p0)")
private external fun wasmLibcWasiLocaltime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiLocaltimeR(p0, p1)")
private external fun wasmLibcWasiLocaltimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiAsctimeR(p0, p1)")
private external fun wasmLibcWasiAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiCtimeR(p0, p1)")
private external fun wasmLibcWasiCtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiNanosleep(p0, p1)")
private external fun wasmLibcWasiNanosleep(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiClockGetres(p0, p1)")
private external fun wasmLibcWasiClockGetres(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiClockGettime(p0, p1)")
private external fun wasmLibcWasiClockGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcWasiClockNanosleep(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcWasiIsalnum(p0)")
private external fun wasmLibcWasiIsalnum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsalpha(p0)")
private external fun wasmLibcWasiIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIscntrl(p0)")
private external fun wasmLibcWasiIscntrl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsdigit(p0)")
private external fun wasmLibcWasiIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsgraph(p0)")
private external fun wasmLibcWasiIsgraph(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIslower(p0)")
private external fun wasmLibcWasiIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsprint(p0)")
private external fun wasmLibcWasiIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIspunct(p0)")
private external fun wasmLibcWasiIspunct(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsspace(p0)")
private external fun wasmLibcWasiIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsupper(p0)")
private external fun wasmLibcWasiIsupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsxdigit(p0)")
private external fun wasmLibcWasiIsxdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiIsblank(p0)")
private external fun wasmLibcWasiIsblank(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiTolower(p0)")
private external fun wasmLibcWasiTolower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiToupper(p0)")
private external fun wasmLibcWasiToupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiSetvbuf(p0, p1, p2, p3)")
private external fun wasmLibcWasiSetvbuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiSetbuf(p0, p1)")
private external fun wasmLibcWasiSetbuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcWasiFgets(p0, p1, p2)")
private external fun wasmLibcWasiFgets(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcWasiAtof(p0)")
private external fun wasmLibcWasiAtof(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0) => addon.libcWasiAtoi(p0)")
private external fun wasmLibcWasiAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiAtol(p0)")
private external fun wasmLibcWasiAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiAtoll(p0)")
private external fun wasmLibcWasiAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrtod(p0, p1)")
private external fun wasmLibcWasiStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcWasiStrtof(p0, p1)")
private external fun wasmLibcWasiStrtof(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrtol(p0, p1, p2)")
private external fun wasmLibcWasiStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrtoll(p0, p1, p2)")
private external fun wasmLibcWasiStrtoll(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrtoul(p0, p1, p2)")
private external fun wasmLibcWasiStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrtoull(p0, p1, p2)")
private external fun wasmLibcWasiStrtoull(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrcpy(p0, p1)")
private external fun wasmLibcWasiStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrncpy(p0, p1, p2)")
private external fun wasmLibcWasiStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrcat(p0, p1)")
private external fun wasmLibcWasiStrcat(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrncat(p0, p1, p2)")
private external fun wasmLibcWasiStrncat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrcmp(p0, p1)")
private external fun wasmLibcWasiStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrncmp(p0, p1, p2)")
private external fun wasmLibcWasiStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiStrcoll(p0, p1)")
private external fun wasmLibcWasiStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiStrchr(p0, p1)")
private external fun wasmLibcWasiStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrrchr(p0, p1)")
private external fun wasmLibcWasiStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrspn(p0, p1)")
private external fun wasmLibcWasiStrspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrcspn(p0, p1)")
private external fun wasmLibcWasiStrcspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWasiStrdup(p0)")
private external fun wasmLibcWasiStrdup(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrndup(p0, p1)")
private external fun wasmLibcWasiStrndup(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrpbrk(p0, p1)")
private external fun wasmLibcWasiStrpbrk(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrstr(p0, p1)")
private external fun wasmLibcWasiStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrcasecmp(p0, p1)")
private external fun wasmLibcWasiStrcasecmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrncasecmp(p0, p1, p2)")
private external fun wasmLibcWasiStrncasecmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcWasiStrlen(p0)")
private external fun wasmLibcWasiStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrnlen(p0, p1)")
private external fun wasmLibcWasiStrnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWasiStrerror(p0)")
private external fun wasmLibcWasiStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiStrtok(p0, p1)")
private external fun wasmLibcWasiStrtok(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrxfrm(p0, p1, p2)")
private external fun wasmLibcWasiStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiMemchr(p0, p1, p2)")
private external fun wasmLibcWasiMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiMemcmp(p0, p1, p2)")
private external fun wasmLibcWasiMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiMemcpy(p0, p1, p2)")
private external fun wasmLibcWasiMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiMemmove(p0, p1, p2)")
private external fun wasmLibcWasiMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiMemset(p0, p1, p2)")
private external fun wasmLibcWasiMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWasiFprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWasiFprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcWasiPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcWasiPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcWasiSnprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcWasiSnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWasiSprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWasiSprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWasiFscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWasiFscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcWasiScanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcWasiScanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWasiSscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWasiSscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcWasiGetcharUnlocked()")
private external fun wasmLibcWasiGetcharUnlocked(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcWasiPutcharUnlocked(p0)")
private external fun wasmLibcWasiPutcharUnlocked(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiShutdown(p0, p1)")
private external fun wasmLibcWasiShutdown(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFstat(p0, p1)")
private external fun wasmLibcWasiFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiMkdir(p0, p1)")
private external fun wasmLibcWasiMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiStat(p0, p1)")
private external fun wasmLibcWasiStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFdopen(p0, p1)")
private external fun wasmLibcWasiFdopen(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcWasiFileno(p0)")
private external fun wasmLibcWasiFileno(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWasiOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWasiOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiCreat(p0, p1)")
private external fun wasmLibcWasiCreat(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWasiFcntl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWasiFcntl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcWasiOpendir(p0)")
private external fun wasmLibcWasiOpendir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiFdopendir(p0)")
private external fun wasmLibcWasiFdopendir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcWasiReaddir(p0)")
private external fun wasmLibcWasiReaddir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiClosedir(p0)")
private external fun wasmLibcWasiClosedir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiRewinddir(p0)")
private external fun wasmLibcWasiRewinddir(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcWasiDirfd(p0)")
private external fun wasmLibcWasiDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiSeekdir(p0, p1)")
private external fun wasmLibcWasiSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcWasiTelldir(p0)")
private external fun wasmLibcWasiTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcWasiOpenat(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcWasiOpenat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiFstatat(p0, p1, p2, p3)")
private external fun wasmLibcWasiFstatat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcWasiLinkat(p0, p1, p2, p3, p4)")
private external fun wasmLibcWasiLinkat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiMkdirat(p0, p1, p2)")
private external fun wasmLibcWasiMkdirat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiReadlinkat(p0, p1, p2, p3)")
private external fun wasmLibcWasiReadlinkat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiRenameat(p0, p1, p2, p3)")
private external fun wasmLibcWasiRenameat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiSymlinkat(p0, p1, p2)")
private external fun wasmLibcWasiSymlinkat(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiUnlinkat(p0, p1, p2)")
private external fun wasmLibcWasiUnlinkat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiAccess(p0, p1)")
private external fun wasmLibcWasiAccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcWasiClose(p0)")
private external fun wasmLibcWasiClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFpathconf(p0, p1)")
private external fun wasmLibcWasiFpathconf(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiGetopt(p0, p1, p2)")
private external fun wasmLibcWasiGetopt(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcWasiIsatty(p0)")
private external fun wasmLibcWasiIsatty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiLink(p0, p1)")
private external fun wasmLibcWasiLink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiLseek(p0, p1, p2)")
private external fun wasmLibcWasiLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiPathconf(p0, p1)")
private external fun wasmLibcWasiPathconf(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcWasiRmdir(p0)")
private external fun wasmLibcWasiRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiSleep(p0)")
private external fun wasmLibcWasiSleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiUnlink(p0)")
private external fun wasmLibcWasiUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiPread(p0, p1, p2, p3)")
private external fun wasmLibcWasiPread(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiPwrite(p0, p1, p2, p3)")
private external fun wasmLibcWasiPwrite(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcWasiLstat(p0, p1)")
private external fun wasmLibcWasiLstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiFsync(p0)")
private external fun wasmLibcWasiFsync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiFdatasync(p0)")
private external fun wasmLibcWasiFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiSymlink(p0, p1)")
private external fun wasmLibcWasiSymlink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiTruncate(p0, p1)")
private external fun wasmLibcWasiTruncate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFtruncate(p0, p1)")
private external fun wasmLibcWasiFtruncate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiGetrusage(p0, p1)")
private external fun wasmLibcWasiGetrusage(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiGettimeofday(p0, p1)")
private external fun wasmLibcWasiGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiTimes(p0)")
private external fun wasmLibcWasiTimes(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiStrerrorR(p0, p1, p2)")
private external fun wasmLibcWasiStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcWasiUsleep(p0)")
private external fun wasmLibcWasiUsleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiSend(p0, p1, p2, p3)")
private external fun wasmLibcWasiSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiRecv(p0, p1, p2, p3)")
private external fun wasmLibcWasiRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiPoll(p0, p1, p2)")
private external fun wasmLibcWasiPoll(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiSetlocale(p0, p1)")
private external fun wasmLibcWasiSetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon) => addon.libcWasiLocaleconv()")
private external fun wasmLibcWasiLocaleconv(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiReadlink(p0, p1, p2)")
private external fun wasmLibcWasiReadlink(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcWasiTimegm(p0)")
private external fun wasmLibcWasiTimegm(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiSysconf(p0)")
private external fun wasmLibcWasiSysconf(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWasiIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWasiIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiFseeko(p0, p1, p2)")
private external fun wasmLibcWasiFseeko(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcWasiFtello(p0)")
private external fun wasmLibcWasiFtello(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiPosixFallocate(p0, p1, p2)")
private external fun wasmLibcWasiPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiStrcasestr(p0, p1)")
private external fun wasmLibcWasiStrcasestr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiGetline(p0, p1, p2)")
private external fun wasmLibcWasiGetline(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcWasiFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWritev(p0, p1, p2)")
private external fun wasmLibcWasiWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiReadv(p0, p1, p2)")
private external fun wasmLibcWasiReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiPwritev(p0, p1, p2, p3)")
private external fun wasmLibcWasiPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiPreadv(p0, p1, p2, p3)")
private external fun wasmLibcWasiPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcWasiPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFutimens(p0, p1)")
private external fun wasmLibcWasiFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcWasiUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiGetentropy(p0, p1)")
private external fun wasmLibcWasiGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiMemrchr(p0, p1, p2)")
private external fun wasmLibcWasiMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcWasiAbs(p0)")
private external fun wasmLibcWasiAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiLabs(p0)")
private external fun wasmLibcWasiLabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiDuplocale(p0)")
private external fun wasmLibcWasiDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWasiFreelocale(p0)")
private external fun wasmLibcWasiFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcWasiNewlocale(p0, p1, p2)")
private external fun wasmLibcWasiNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcWasiUselocale(p0)")
private external fun wasmLibcWasiUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcWasiSchedYield()")
private external fun wasmLibcWasiSchedYield(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcWasiGetcwd(p0, p1)")
private external fun wasmLibcWasiGetcwd(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWasiChdir(p0)")
private external fun wasmLibcWasiChdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiNlLanginfo(p0)")
private external fun wasmLibcWasiNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiNlLanginfoL(p0, p1)")
private external fun wasmLibcWasiNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcWasiSelect(p0, p1, p2, p3, p4)")
private external fun wasmLibcWasiSelect(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcRegisterPreopenedFd(p0, p1)")
private external fun wasmLibcWasiWasilibcRegisterPreopenedFd(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcFdRenumber(p0, p1)")
private external fun wasmLibcWasiWasilibcFdRenumber(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcUnlinkat(p0, p1)")
private external fun wasmLibcWasiWasilibcUnlinkat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcRmdirat(p0, p1)")
private external fun wasmLibcWasiWasilibcRmdirat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcFindRelpath(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcFindRelpath(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcWasiWasilibcTell(p0)")
private external fun wasmLibcWasiWasilibcTell(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcNocwdWasilibcUnlinkat(p0, p1)")
private external fun wasmLibcWasiWasilibcNocwdWasilibcUnlinkat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcNocwdWasilibcRmdirat(p0, p1)")
private external fun wasmLibcWasiWasilibcNocwdWasilibcRmdirat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcWasiWasilibcNocwdLinkat(p0, p1, p2, p3, p4)")
private external fun wasmLibcWasiWasilibcNocwdLinkat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcNocwdSymlinkat(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcNocwdSymlinkat(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcNocwdReadlinkat(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcNocwdReadlinkat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcNocwdFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcNocwdFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcNocwdRenameat(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcNocwdRenameat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcNocwdOpenatNomode(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcNocwdOpenatNomode(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcNocwdFstatat(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcNocwdFstatat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcNocwdMkdiratNomode(p0, p1)")
private external fun wasmLibcWasiWasilibcNocwdMkdiratNomode(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcNocwdUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcNocwdUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiWasilibcNocwdOpendirat(p0, p1)")
private external fun wasmLibcWasiWasilibcNocwdOpendirat(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcAccess(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcAccess(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcStat(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcStat(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcUtimens(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcUtimens(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcLink(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcLink(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcLinkOldat(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcLinkOldat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiWasilibcLinkNewat(p0, p1, p2, p3)")
private external fun wasmLibcWasiWasilibcLinkNewat(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcRenameOldat(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcRenameOldat(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiWasilibcRenameNewat(p0, p1, p2)")
private external fun wasmLibcWasiWasilibcRenameNewat(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcWasiArc4random()")
private external fun wasmLibcWasiArc4random(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcWasiArc4randomBuf(p0, p1)")
private external fun wasmLibcWasiArc4randomBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcWasiArc4randomUniform(p0)")
private external fun wasmLibcWasiArc4randomUniform(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcWasiErrnoLocation()")
private external fun wasmLibcWasiErrnoLocation(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcWasiChmod(p0, p1)")
private external fun wasmLibcWasiChmod(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiFchmod(p0, p1)")
private external fun wasmLibcWasiFchmod(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiRealpath(p0, p1)")
private external fun wasmLibcWasiRealpath(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon) => addon.libcWasiPthreadSelf()")
private external fun wasmLibcWasiPthreadSelf(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWasiPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcWasiPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadEqual(p0, p1)")
private external fun wasmLibcWasiPthreadEqual(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadJoin(p0, p1)")
private external fun wasmLibcWasiPthreadJoin(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadAttrInit(p0)")
private external fun wasmLibcWasiPthreadAttrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadAttrDestroy(p0)")
private external fun wasmLibcWasiPthreadAttrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadAttrGetstacksize(p0, p1)")
private external fun wasmLibcWasiPthreadAttrGetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadAttrSetstacksize(p0, p1)")
private external fun wasmLibcWasiPthreadAttrSetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadAttrSetdetachstate(p0, p1)")
private external fun wasmLibcWasiPthreadAttrSetdetachstate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadDetach(p0)")
private external fun wasmLibcWasiPthreadDetach(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadKeyCreate(p0, p1)")
private external fun wasmLibcWasiPthreadKeyCreate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadKeyDelete(p0)")
private external fun wasmLibcWasiPthreadKeyDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadGetspecific(p0)")
private external fun wasmLibcWasiPthreadGetspecific(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadSetspecific(p0, p1)")
private external fun wasmLibcWasiPthreadSetspecific(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadMutexInit(p0, p1)")
private external fun wasmLibcWasiPthreadMutexInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadMutexDestroy(p0)")
private external fun wasmLibcWasiPthreadMutexDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadMutexLock(p0)")
private external fun wasmLibcWasiPthreadMutexLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadMutexTrylock(p0)")
private external fun wasmLibcWasiPthreadMutexTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadMutexUnlock(p0)")
private external fun wasmLibcWasiPthreadMutexUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadMutexattrInit(p0)")
private external fun wasmLibcWasiPthreadMutexattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadMutexattrDestroy(p0)")
private external fun wasmLibcWasiPthreadMutexattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadMutexattrSettype(p0, p1)")
private external fun wasmLibcWasiPthreadMutexattrSettype(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadCondInit(p0, p1)")
private external fun wasmLibcWasiPthreadCondInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadCondWait(p0, p1)")
private external fun wasmLibcWasiPthreadCondWait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWasiPthreadCondTimedwait(p0, p1, p2)")
private external fun wasmLibcWasiPthreadCondTimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadCondSignal(p0)")
private external fun wasmLibcWasiPthreadCondSignal(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadCondBroadcast(p0)")
private external fun wasmLibcWasiPthreadCondBroadcast(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadCondDestroy(p0)")
private external fun wasmLibcWasiPthreadCondDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadCondattrInit(p0)")
private external fun wasmLibcWasiPthreadCondattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadCondattrDestroy(p0)")
private external fun wasmLibcWasiPthreadCondattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWasiPthreadRwlockInit(p0, p1)")
private external fun wasmLibcWasiPthreadRwlockInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockDestroy(p0)")
private external fun wasmLibcWasiPthreadRwlockDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockRdlock(p0)")
private external fun wasmLibcWasiPthreadRwlockRdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockTryrdlock(p0)")
private external fun wasmLibcWasiPthreadRwlockTryrdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockWrlock(p0)")
private external fun wasmLibcWasiPthreadRwlockWrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockTrywrlock(p0)")
private external fun wasmLibcWasiPthreadRwlockTrywrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockUnlock(p0)")
private external fun wasmLibcWasiPthreadRwlockUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockattrInit(p0)")
private external fun wasmLibcWasiPthreadRwlockattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWasiPthreadRwlockattrDestroy(p0)")
private external fun wasmLibcWasiPthreadRwlockattrDestroy(addon: JsAny?, p0: String): Int

public actual var ENVIRON: MutPtr
    get() = MutPtr(wasmLibcWasiGetENVIRON(wasiNapiAddon).toLong())
    set(value) {
        wasmLibcWasiSetENVIRON(wasiNapiAddon, value.rawAddress.toString())
    }

public actual val CLOCK_MONOTONIC1: UByte
    get() = wasmLibcWasiGetCLOCKMONOTONIC1(wasiNapiAddon).toUByte()

public actual val CLOCK_REALTIME1: UByte
    get() = wasmLibcWasiGetCLOCKREALTIME1(wasiNapiAddon).toUByte()

public actual fun exit(code: CInt): Nothing {
    wasmLibcWasiExit(wasiNapiAddon, code.toInt())
    kmAbort()
}

public actual fun abort(): Nothing {
    wasmLibcWasiAbort(wasiNapiAddon)
    kmAbort()
}

public actual fun alignedAlloc(a: SizeT, b: SizeT): MutPtr =
    MutPtr(wasmLibcWasiAlignedAlloc(wasiNapiAddon, a.toLong().toString(), b.toLong().toString()).toLong())

public actual fun calloc(amt: SizeT, amt2: SizeT): MutPtr =
    MutPtr(wasmLibcWasiCalloc(wasiNapiAddon, amt.toLong().toString(), amt2.toLong().toString()).toLong())

public actual fun free(ptr: MutPtr) {
    wasmLibcWasiFree(wasiNapiAddon, ptr.rawAddress.toString())
}

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiGetenv(wasiNapiAddon, s.rawAddress.toString()).toLong())

public actual fun malloc(amt: SizeT): MutPtr =
    MutPtr(wasmLibcWasiMalloc(wasiNapiAddon, amt.toLong().toString()).toLong())

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasmLibcWasiMallocUsableSize(wasiNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasmLibcWasiSbrk(wasiNapiAddon, increment.toLong().toString()).toLong())

public actual fun rand(): CInt =
    wasmLibcWasiRand(wasiNapiAddon).toCInt()

public actual fun read(fd: CInt, ptr: MutPtr, size: SizeT): SsizeT =
    wasmLibcWasiRead(wasiNapiAddon, fd.toInt(), ptr.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun realloc(ptr: MutPtr, amt: SizeT): MutPtr =
    MutPtr(wasmLibcWasiRealloc(wasiNapiAddon, ptr.rawAddress.toString(), amt.toLong().toString()).toLong())

public actual fun setenv(k: ConstPtr, v: ConstPtr, a: CInt): CInt =
    wasmLibcWasiSetenv(wasiNapiAddon, k.rawAddress.toString(), v.rawAddress.toString(), a.toInt()).toCInt()

public actual fun unsetenv(k: ConstPtr): CInt =
    wasmLibcWasiUnsetenv(wasiNapiAddon, k.rawAddress.toString()).toCInt()

public actual fun clearenv(): CInt =
    wasmLibcWasiClearenv(wasiNapiAddon).toCInt()

public actual fun write(fd: CInt, ptr: ConstPtr, size: SizeT): SsizeT =
    wasmLibcWasiWrite(wasiNapiAddon, fd.toInt(), ptr.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun fopen(a: ConstPtr, b: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiFopen(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString()).toLong())

public actual fun freopen(a: ConstPtr, b: ConstPtr, f: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiFreopen(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString(), f.rawAddress.toString()).toLong())

public actual fun fclose(f: MutPtr): CInt =
    wasmLibcWasiFclose(wasiNapiAddon, f.rawAddress.toString()).toCInt()

public actual fun remove(a: ConstPtr): CInt =
    wasmLibcWasiRemove(wasiNapiAddon, a.rawAddress.toString()).toCInt()

public actual fun rename(a: ConstPtr, b: ConstPtr): CInt =
    wasmLibcWasiRename(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString()).toCInt()

public actual fun feof(f: MutPtr): CInt =
    wasmLibcWasiFeof(wasiNapiAddon, f.rawAddress.toString()).toCInt()

public actual fun ferror(f: MutPtr): CInt =
    wasmLibcWasiFerror(wasiNapiAddon, f.rawAddress.toString()).toCInt()

public actual fun fflush(f: MutPtr): CInt =
    wasmLibcWasiFflush(wasiNapiAddon, f.rawAddress.toString()).toCInt()

public actual fun clearerr(f: MutPtr) {
    wasmLibcWasiClearerr(wasiNapiAddon, f.rawAddress.toString())
}

public actual fun fseek(f: MutPtr, b: CLong, c: CInt): CInt =
    wasmLibcWasiFseek(wasiNapiAddon, f.rawAddress.toString(), b.toLong().toString(), c.toInt()).toCInt()

public actual fun ftell(f: MutPtr): CLong =
    wasmLibcWasiFtell(wasiNapiAddon, f.rawAddress.toString()).toLong().toCLong()

public actual fun rewind(f: MutPtr) {
    wasmLibcWasiRewind(wasiNapiAddon, f.rawAddress.toString())
}

public actual fun fgetpos(f: MutPtr, pos: MutPtr): CInt =
    wasmLibcWasiFgetpos(wasiNapiAddon, f.rawAddress.toString(), pos.rawAddress.toString()).toCInt()

public actual fun fsetpos(f: MutPtr, pos: ConstPtr): CInt =
    wasmLibcWasiFsetpos(wasiNapiAddon, f.rawAddress.toString(), pos.rawAddress.toString()).toCInt()

public actual fun fread(buf: MutPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    wasmLibcWasiFread(wasiNapiAddon, buf.rawAddress.toString(), a.toLong().toString(), b.toLong().toString(), f.rawAddress.toString()).toULong().toUsize()

public actual fun fwrite(buf: ConstPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    wasmLibcWasiFwrite(wasiNapiAddon, buf.rawAddress.toString(), a.toLong().toString(), b.toLong().toString(), f.rawAddress.toString()).toULong().toUsize()

public actual fun fgetc(f: MutPtr): CInt =
    wasmLibcWasiFgetc(wasiNapiAddon, f.rawAddress.toString()).toCInt()

public actual fun getc(f: MutPtr): CInt =
    wasmLibcWasiGetc(wasiNapiAddon, f.rawAddress.toString()).toCInt()

public actual fun getchar(): CInt =
    wasmLibcWasiGetchar(wasiNapiAddon).toCInt()

public actual fun ungetc(a: CInt, f: MutPtr): CInt =
    wasmLibcWasiUngetc(wasiNapiAddon, a.toInt(), f.rawAddress.toString()).toCInt()

public actual fun fputc(a: CInt, f: MutPtr): CInt =
    wasmLibcWasiFputc(wasiNapiAddon, a.toInt(), f.rawAddress.toString()).toCInt()

public actual fun putc(a: CInt, f: MutPtr): CInt =
    wasmLibcWasiPutc(wasiNapiAddon, a.toInt(), f.rawAddress.toString()).toCInt()

public actual fun putchar(a: CInt): CInt =
    wasmLibcWasiPutchar(wasiNapiAddon, a.toInt()).toCInt()

public actual fun fputs(a: ConstPtr, f: MutPtr): CInt =
    wasmLibcWasiFputs(wasiNapiAddon, a.rawAddress.toString(), f.rawAddress.toString()).toCInt()

public actual fun puts(a: ConstPtr): CInt =
    wasmLibcWasiPuts(wasiNapiAddon, a.rawAddress.toString()).toCInt()

public actual fun perror(a: ConstPtr) {
    wasmLibcWasiPerror(wasiNapiAddon, a.rawAddress.toString())
}

public actual fun srand(a: CUint) {
    wasmLibcWasiSrand(wasiNapiAddon, a.toInt())
}

public actual fun atexit(a: CFnPtr): CInt =
    wasmLibcWasiAtexit(wasiNapiAddon, a.rawAddress.toString()).toCInt()

public actual fun atQuickExit(a: CFnPtr): CInt =
    wasmLibcWasiAtQuickExit(wasiNapiAddon, a.rawAddress.toString()).toCInt()

public actual fun quickExit(a: CInt): Nothing {
    wasmLibcWasiQuickExit(wasiNapiAddon, a.toInt())
    kmAbort()
}

public actual fun posixMemalign(a: MutPtr, b: SizeT, c: SizeT): CInt =
    wasmLibcWasiPosixMemalign(wasiNapiAddon, a.rawAddress.toString(), b.toLong().toString(), c.toLong().toString()).toCInt()

public actual fun randR(a: MutPtr): CInt =
    wasmLibcWasiRandR(wasiNapiAddon, a.rawAddress.toString()).toCInt()

public actual fun random(): CLong =
    wasmLibcWasiRandom(wasiNapiAddon).toLong().toCLong()

public actual fun srandom(a: CUint) {
    wasmLibcWasiSrandom(wasiNapiAddon, a.toInt())
}

public actual fun putenv(a: MutPtr): CInt =
    wasmLibcWasiPutenv(wasiNapiAddon, a.rawAddress.toString()).toCInt()

public actual fun clock(): ClockT =
    wasmLibcWasiClock(wasiNapiAddon).toLong().toCLonglong()

public actual fun time(a: MutPtr): TimeT =
    wasmLibcWasiTime(wasiNapiAddon, a.rawAddress.toString()).toLong().toCLonglong()

public actual fun difftime(a: TimeT, b: TimeT): CDouble =
    wasmLibcWasiDifftime(wasiNapiAddon, a.toLong().toString(), b.toLong().toString()).toCDouble()

public actual fun mktime(a: MutPtr): TimeT =
    wasmLibcWasiMktime(wasiNapiAddon, a.rawAddress.toString()).toLong().toCLonglong()

public actual fun strftime(a: MutPtr, b: SizeT, c: ConstPtr, d: ConstPtr): SizeT =
    wasmLibcWasiStrftime(wasiNapiAddon, a.rawAddress.toString(), b.toLong().toString(), c.rawAddress.toString(), d.rawAddress.toString()).toULong().toUsize()

public actual fun gmtime(a: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiGmtime(wasiNapiAddon, a.rawAddress.toString()).toLong())

public actual fun gmtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiGmtimeR(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString()).toLong())

public actual fun localtime(a: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiLocaltime(wasiNapiAddon, a.rawAddress.toString()).toLong())

public actual fun localtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiLocaltimeR(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString()).toLong())

public actual fun asctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiAsctimeR(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString()).toLong())

public actual fun ctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiCtimeR(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString()).toLong())

public actual fun nanosleep(a: ConstPtr, b: MutPtr): CInt =
    wasmLibcWasiNanosleep(wasiNapiAddon, a.rawAddress.toString(), b.rawAddress.toString()).toCInt()

public actual fun clockGetres(a: ClockidT, b: MutPtr): CInt =
    wasmLibcWasiClockGetres(wasiNapiAddon, a.value.rawAddress.toString(), b.rawAddress.toString()).toCInt()

public actual fun clockGettime(a: ClockidT, b: MutPtr): CInt =
    wasmLibcWasiClockGettime(wasiNapiAddon, a.value.rawAddress.toString(), b.rawAddress.toString()).toCInt()

public actual fun clockNanosleep(a: ClockidT, a2: CInt, b: ConstPtr, c: MutPtr): CInt =
    wasmLibcWasiClockNanosleep(wasiNapiAddon, a.value.rawAddress.toString(), a2.toInt(), b.rawAddress.toString(), c.rawAddress.toString()).toCInt()

public actual fun isalnum(c: CInt): CInt =
    wasmLibcWasiIsalnum(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcWasiIsalpha(wasiNapiAddon, c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    wasmLibcWasiIscntrl(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcWasiIsdigit(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    wasmLibcWasiIsgraph(wasiNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcWasiIslower(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcWasiIsprint(wasiNapiAddon, c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    wasmLibcWasiIspunct(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcWasiIsspace(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    wasmLibcWasiIsupper(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    wasmLibcWasiIsxdigit(wasiNapiAddon, c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    wasmLibcWasiIsblank(wasiNapiAddon, c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    wasmLibcWasiTolower(wasiNapiAddon, c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    wasmLibcWasiToupper(wasiNapiAddon, c.toInt()).toCInt()

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasmLibcWasiSetvbuf(wasiNapiAddon, stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasmLibcWasiSetbuf(wasiNapiAddon, stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiFgets(wasiNapiAddon, buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()).toLong())

public actual fun atof(s: ConstPtr): CDouble =
    wasmLibcWasiAtof(wasiNapiAddon, s.rawAddress.toString()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    wasmLibcWasiAtoi(wasiNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    wasmLibcWasiAtol(wasiNapiAddon, s.rawAddress.toString()).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    wasmLibcWasiAtoll(wasiNapiAddon, s.rawAddress.toString()).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasmLibcWasiStrtod(wasiNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasmLibcWasiStrtof(wasiNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasmLibcWasiStrtol(wasiNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasmLibcWasiStrtoll(wasiNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasmLibcWasiStrtoul(wasiNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasmLibcWasiStrtoull(wasiNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlonglong()

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiStrcpy(wasiNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiStrncpy(wasiNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiStrcat(wasiNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiStrncat(wasiNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcWasiStrcmp(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcWasiStrncmp(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcWasiStrcoll(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcWasiStrchr(wasiNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcWasiStrrchr(wasiNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcWasiStrspn(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcWasiStrcspn(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiStrdup(wasiNapiAddon, cs.rawAddress.toString()).toLong())

public actual fun strndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiStrndup(wasiNapiAddon, cs.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiStrpbrk(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiStrstr(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasmLibcWasiStrcasecmp(wasiNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString()).toCInt()

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasmLibcWasiStrncasecmp(wasiNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    wasmLibcWasiStrlen(wasiNapiAddon, cs.rawAddress.toString()).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasmLibcWasiStrnlen(wasiNapiAddon, cs.rawAddress.toString(), maxlen.toLong().toString()).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasmLibcWasiStrerror(wasiNapiAddon, n.toInt()).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiStrtok(wasiNapiAddon, s.rawAddress.toString(), t.rawAddress.toString()).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasmLibcWasiStrxfrm(wasiNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiMemchr(wasiNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcWasiMemcmp(wasiNapiAddon, cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiMemcpy(wasiNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiMemmove(wasiNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiMemset(wasiNapiAddon, dest.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWasiFprintf(wasiNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWasiPrintf(wasiNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWasiSnprintf(wasiNapiAddon, s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWasiSprintf(wasiNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWasiFscanf(wasiNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWasiScanf(wasiNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWasiSscanf(wasiNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getcharUnlocked(): CInt =
    wasmLibcWasiGetcharUnlocked(wasiNapiAddon).toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    wasmLibcWasiPutcharUnlocked(wasiNapiAddon, c.toInt()).toCInt()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    wasmLibcWasiShutdown(wasiNapiAddon, socket.toInt(), how.toInt()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcWasiFstat(wasiNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcWasiMkdir(wasiNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcWasiStat(wasiNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiFdopen(wasiNapiAddon, fd.toInt(), mode.rawAddress.toString()).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    wasmLibcWasiFileno(wasiNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcWasiOpen(wasiNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcWasiCreat(wasiNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcWasiFcntl(wasiNapiAddon, fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiOpendir(wasiNapiAddon, dirname.rawAddress.toString()).toLong())

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(wasmLibcWasiFdopendir(wasiNapiAddon, fd.toInt()).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiReaddir(wasiNapiAddon, dirp.rawAddress.toString()).toLong())

public actual fun closedir(dirp: MutPtr): CInt =
    wasmLibcWasiClosedir(wasiNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    wasmLibcWasiRewinddir(wasiNapiAddon, dirp.rawAddress.toString())
}

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcWasiDirfd(wasiNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcWasiSeekdir(wasiNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcWasiTelldir(wasiNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcWasiOpenat(wasiNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasmLibcWasiFstatat(wasiNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiLinkat(wasiNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcWasiMkdirat(wasiNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    wasmLibcWasiReadlinkat(wasiNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), bufsiz.toLong().toString()).toLong().toIsize()

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasmLibcWasiRenameat(wasiNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasmLibcWasiSymlinkat(wasiNapiAddon, target.rawAddress.toString(), newdirfd.toInt(), linkpath.rawAddress.toString()).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiUnlinkat(wasiNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasmLibcWasiAccess(wasiNapiAddon, path.rawAddress.toString(), amode.toInt()).toCInt()

public actual fun close(fd: CInt): CInt =
    wasmLibcWasiClose(wasiNapiAddon, fd.toInt()).toCInt()

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasmLibcWasiFpathconf(wasiNapiAddon, filedes.toInt(), name.toInt()).toLong().toCLong()

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasmLibcWasiGetopt(wasiNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstr.rawAddress.toString()).toCInt()

public actual fun isatty(fd: CInt): CInt =
    wasmLibcWasiIsatty(wasiNapiAddon, fd.toInt()).toCInt()

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasmLibcWasiLink(wasiNapiAddon, src.rawAddress.toString(), dst.rawAddress.toString()).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasmLibcWasiLseek(wasiNapiAddon, fd.toInt(), offset.toString(), whence.toInt()).toLong()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasmLibcWasiPathconf(wasiNapiAddon, path.rawAddress.toString(), name.toInt()).toLong().toCLong()

public actual fun rmdir(path: ConstPtr): CInt =
    wasmLibcWasiRmdir(wasiNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun sleep(secs: CUint): CUint =
    wasmLibcWasiSleep(wasiNapiAddon, secs.toInt()).toCUint()

public actual fun unlink(c: ConstPtr): CInt =
    wasmLibcWasiUnlink(wasiNapiAddon, c.rawAddress.toString()).toCInt()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    wasmLibcWasiPread(wasiNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    wasmLibcWasiPwrite(wasiNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcWasiLstat(wasiNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fsync(fd: CInt): CInt =
    wasmLibcWasiFsync(wasiNapiAddon, fd.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcWasiFdatasync(wasiNapiAddon, fd.toInt()).toCInt()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasmLibcWasiSymlink(wasiNapiAddon, path1.rawAddress.toString(), path2.rawAddress.toString()).toCInt()

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    wasmLibcWasiTruncate(wasiNapiAddon, path.rawAddress.toString(), length.toString()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasmLibcWasiFtruncate(wasiNapiAddon, fd.toInt(), length.toString()).toCInt()

public actual fun getrusage(resource: CInt, usage: MutPtr): CInt =
    wasmLibcWasiGetrusage(wasiNapiAddon, resource.toInt(), usage.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcWasiGettimeofday(wasiNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    wasmLibcWasiTimes(wasiNapiAddon, buf.rawAddress.toString()).toLong().toCLonglong()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcWasiStrerrorR(wasiNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun usleep(secs: CUint): CInt =
    wasmLibcWasiUsleep(wasiNapiAddon, secs.toInt()).toCInt()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasmLibcWasiSend(wasiNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    wasmLibcWasiRecv(wasiNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasmLibcWasiPoll(wasiNapiAddon, fds.rawAddress.toString(), nfds.toLong().toString(), timeout.toInt()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiSetlocale(wasiNapiAddon, category.toInt(), locale.rawAddress.toString()).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr(wasmLibcWasiLocaleconv(wasiNapiAddon).toLong())

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    wasmLibcWasiReadlink(wasiNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString(), bufsz.toLong().toString()).toLong().toIsize()

public actual fun timegm(tm: MutPtr): TimeT =
    wasmLibcWasiTimegm(wasiNapiAddon, tm.rawAddress.toString()).toLong().toCLonglong()

public actual fun sysconf(name: CInt): CLong =
    wasmLibcWasiSysconf(wasiNapiAddon, name.toInt()).toLong().toCLong()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcWasiIoctl(wasiNapiAddon, fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasmLibcWasiFseeko(wasiNapiAddon, stream.rawAddress.toString(), offset.toString(), whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    wasmLibcWasiFtello(wasiNapiAddon, stream.rawAddress.toString()).toLong()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcWasiPosixFallocate(wasiNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiStrcasestr(wasiNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    wasmLibcWasiGetline(wasiNapiAddon, lineptr.rawAddress.toString(), n.rawAddress.toString(), stream.rawAddress.toString()).toLong().toIsize()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcWasiFaccessat(wasiNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcWasiWritev(wasiNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcWasiReadv(wasiNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcWasiPwritev(wasiNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcWasiPreadv(wasiNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcWasiPosixFadvise(wasiNapiAddon, fd.toInt(), offset.toString(), len.toString(), advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcWasiFutimens(wasiNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcWasiUtimensat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcWasiGetentropy(wasiNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcWasiMemrchr(wasiNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun abs(i: CInt): CInt =
    wasmLibcWasiAbs(wasiNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcWasiLabs(wasiNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcWasiDuplocale(wasiNapiAddon, base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcWasiFreelocale(wasiNapiAddon, loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcWasiNewlocale(wasiNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcWasiUselocale(wasiNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun schedYield(): CInt =
    wasmLibcWasiSchedYield(wasiNapiAddon).toCInt()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcWasiGetcwd(wasiNapiAddon, buf.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun chdir(dir: ConstPtr): CInt =
    wasmLibcWasiChdir(wasiNapiAddon, dir.rawAddress.toString()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcWasiNlLanginfo(wasiNapiAddon, item.toInt()).toLong())

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr(wasmLibcWasiNlLanginfoL(wasiNapiAddon, item.toInt(), loc.rawAddress.toString()).toLong())

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcWasiSelect(wasiNapiAddon, nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun wasilibcRegisterPreopenedFd(fd: CInt, path: ConstPtr): CInt =
    wasmLibcWasiWasilibcRegisterPreopenedFd(wasiNapiAddon, fd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun wasilibcFdRenumber(fd: CInt, newfd: CInt): CInt =
    wasmLibcWasiWasilibcFdRenumber(wasiNapiAddon, fd.toInt(), newfd.toInt()).toCInt()

public actual fun wasilibcUnlinkat(fd: CInt, path: ConstPtr): CInt =
    wasmLibcWasiWasilibcUnlinkat(wasiNapiAddon, fd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun wasilibcRmdirat(fd: CInt, path: ConstPtr): CInt =
    wasmLibcWasiWasilibcRmdirat(wasiNapiAddon, fd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun wasilibcFindRelpath(path: ConstPtr, absPrefix: MutPtr, relativePath: MutPtr, relativePathLen: Usize): CInt =
    wasmLibcWasiWasilibcFindRelpath(wasiNapiAddon, path.rawAddress.toString(), absPrefix.rawAddress.toString(), relativePath.rawAddress.toString(), relativePathLen.toLong().toString()).toCInt()

public actual fun wasilibcTell(fd: CInt): OffT =
    wasmLibcWasiWasilibcTell(wasiNapiAddon, fd.toInt()).toLong()

public actual fun wasilibcNocwdWasilibcUnlinkat(dirfd: CInt, path: ConstPtr): CInt =
    wasmLibcWasiWasilibcNocwdWasilibcUnlinkat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun wasilibcNocwdWasilibcRmdirat(dirfd: CInt, path: ConstPtr): CInt =
    wasmLibcWasiWasilibcNocwdWasilibcRmdirat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun wasilibcNocwdLinkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcNocwdLinkat(wasiNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcNocwdSymlinkat(target: ConstPtr, dirfd: CInt, path: ConstPtr): CInt =
    wasmLibcWasiWasilibcNocwdSymlinkat(wasiNapiAddon, target.rawAddress.toString(), dirfd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun wasilibcNocwdReadlinkat(dirfd: CInt, path: ConstPtr, buf: MutPtr, bufsize: Usize): Isize =
    wasmLibcWasiWasilibcNocwdReadlinkat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString(), buf.rawAddress.toString(), bufsize.toLong().toString()).toLong().toIsize()

public actual fun wasilibcNocwdFaccessat(dirfd: CInt, path: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcWasiWasilibcNocwdFaccessat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun wasilibcNocwdRenameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasmLibcWasiWasilibcNocwdRenameat(wasiNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()).toCInt()

public actual fun wasilibcNocwdOpenatNomode(dirfd: CInt, path: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcNocwdOpenatNomode(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcNocwdFstatat(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcNocwdFstatat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcNocwdMkdiratNomode(dirfd: CInt, path: ConstPtr): CInt =
    wasmLibcWasiWasilibcNocwdMkdiratNomode(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun wasilibcNocwdUtimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcNocwdUtimensat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcNocwdOpendirat(dirfd: CInt, path: ConstPtr): MutPtr =
    MutPtr(wasmLibcWasiWasilibcNocwdOpendirat(wasiNapiAddon, dirfd.toInt(), path.rawAddress.toString()).toLong())

public actual fun wasilibcAccess(pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcWasiWasilibcAccess(wasiNapiAddon, pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun wasilibcStat(pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcStat(wasiNapiAddon, pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcUtimens(pathname: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcUtimens(wasiNapiAddon, pathname.rawAddress.toString(), times.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcLink(oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcLink(wasiNapiAddon, oldpath.rawAddress.toString(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcLinkOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcLinkOldat(wasiNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcLinkNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcWasiWasilibcLinkNewat(wasiNapiAddon, oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun wasilibcRenameOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr): CInt =
    wasmLibcWasiWasilibcRenameOldat(wasiNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newpath.rawAddress.toString()).toCInt()

public actual fun wasilibcRenameNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasmLibcWasiWasilibcRenameNewat(wasiNapiAddon, oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()).toCInt()

public actual fun arc4random(): UInt =
    wasmLibcWasiArc4random(wasiNapiAddon).toUInt()

public actual fun arc4randomBuf(a: MutPtr, b: SizeT) {
    wasmLibcWasiArc4randomBuf(wasiNapiAddon, a.rawAddress.toString(), b.toLong().toString())
}

public actual fun arc4randomUniform(a: UInt): UInt =
    wasmLibcWasiArc4randomUniform(wasiNapiAddon, a.toInt()).toUInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcWasiErrnoLocation(wasiNapiAddon).toLong())

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcWasiChmod(wasiNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    wasmLibcWasiFchmod(wasiNapiAddon, fd.toInt(), mode.toInt()).toCInt()

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(wasmLibcWasiRealpath(wasiNapiAddon, pathname.rawAddress.toString(), resolved.rawAddress.toString()).toLong())

public actual fun pthreadSelf(): PthreadT =
    MutPtr(wasmLibcWasiPthreadSelf(wasiNapiAddon).toLong())

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcWasiPthreadCreate(wasiNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasmLibcWasiPthreadEqual(wasiNapiAddon, t1.rawAddress.toString(), t2.rawAddress.toString()).toCInt()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasmLibcWasiPthreadJoin(wasiNapiAddon, native.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasmLibcWasiPthreadAttrInit(wasiNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasmLibcWasiPthreadAttrDestroy(wasiNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasmLibcWasiPthreadAttrGetstacksize(wasiNapiAddon, attr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasmLibcWasiPthreadAttrSetstacksize(wasiNapiAddon, attr.rawAddress.toString(), stackSize.toLong().toString()).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasmLibcWasiPthreadAttrSetdetachstate(wasiNapiAddon, attr.rawAddress.toString(), state.toInt()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasmLibcWasiPthreadDetach(wasiNapiAddon, thread.rawAddress.toString()).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasmLibcWasiPthreadKeyCreate(wasiNapiAddon, key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasmLibcWasiPthreadKeyDelete(wasiNapiAddon, key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasmLibcWasiPthreadGetspecific(wasiNapiAddon, key.toInt()).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasmLibcWasiPthreadSetspecific(wasiNapiAddon, key.toInt(), value.rawAddress.toString()).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasmLibcWasiPthreadMutexInit(wasiNapiAddon, lock.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasmLibcWasiPthreadMutexDestroy(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadMutexLock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadMutexTrylock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadMutexUnlock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasmLibcWasiPthreadMutexattrInit(wasiNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasmLibcWasiPthreadMutexattrDestroy(wasiNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasmLibcWasiPthreadMutexattrSettype(wasiNapiAddon, attr.rawAddress.toString(), type.toInt()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasmLibcWasiPthreadCondInit(wasiNapiAddon, cond.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasmLibcWasiPthreadCondWait(wasiNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString()).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcWasiPthreadCondTimedwait(wasiNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasmLibcWasiPthreadCondSignal(wasiNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasmLibcWasiPthreadCondBroadcast(wasiNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasmLibcWasiPthreadCondDestroy(wasiNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasmLibcWasiPthreadCondattrInit(wasiNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasmLibcWasiPthreadCondattrDestroy(wasiNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasmLibcWasiPthreadRwlockInit(wasiNapiAddon, lock.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockDestroy(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockRdlock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockTryrdlock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockWrlock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockTrywrlock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockUnlock(wasiNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockattrInit(wasiNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasmLibcWasiPthreadRwlockattrDestroy(wasiNapiAddon, attr.rawAddress.toString()).toCInt()
