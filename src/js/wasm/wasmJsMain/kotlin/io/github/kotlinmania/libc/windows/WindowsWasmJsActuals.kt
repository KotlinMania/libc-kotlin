@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.windows

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadWindowsNapiAddon(): JsAny?

private val windowsNapiAddon: JsAny? = loadWindowsNapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcWindowsPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcWindowsPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsFprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsFprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcWindowsIsalnum(p0)")
private external fun wasmLibcWindowsIsalnum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsalpha(p0)")
private external fun wasmLibcWindowsIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIscntrl(p0)")
private external fun wasmLibcWindowsIscntrl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsdigit(p0)")
private external fun wasmLibcWindowsIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsgraph(p0)")
private external fun wasmLibcWindowsIsgraph(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIslower(p0)")
private external fun wasmLibcWindowsIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsprint(p0)")
private external fun wasmLibcWindowsIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIspunct(p0)")
private external fun wasmLibcWindowsIspunct(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsspace(p0)")
private external fun wasmLibcWindowsIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsupper(p0)")
private external fun wasmLibcWindowsIsupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsxdigit(p0)")
private external fun wasmLibcWindowsIsxdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsIsblank(p0)")
private external fun wasmLibcWindowsIsblank(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsTolower(p0)")
private external fun wasmLibcWindowsTolower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsToupper(p0)")
private external fun wasmLibcWindowsToupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWindowsQsort(p0, p1, p2, p3)")
private external fun wasmLibcWindowsQsort(addon: JsAny?, p0: String, p1: String, p2: String, p3: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcWindowsQsortS(p0, p1, p2, p3, p4)")
private external fun wasmLibcWindowsQsortS(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(addon, p0, p1) => addon.libcWindowsFopen(p0, p1)")
private external fun wasmLibcWindowsFopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsFreopen(p0, p1, p2)")
private external fun wasmLibcWindowsFreopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcWindowsFflush(p0)")
private external fun wasmLibcWindowsFflush(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsFclose(p0)")
private external fun wasmLibcWindowsFclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsRemove(p0)")
private external fun wasmLibcWindowsRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsRename(p0, p1)")
private external fun wasmLibcWindowsRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcWindowsTmpfile()")
private external fun wasmLibcWindowsTmpfile(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWindowsSetvbuf(p0, p1, p2, p3)")
private external fun wasmLibcWindowsSetvbuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsSetbuf(p0, p1)")
private external fun wasmLibcWindowsSetbuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon) => addon.libcWindowsGetchar()")
private external fun wasmLibcWindowsGetchar(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcWindowsPutchar(p0)")
private external fun wasmLibcWindowsPutchar(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsFgetc(p0)")
private external fun wasmLibcWindowsFgetc(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsFgets(p0, p1, p2)")
private external fun wasmLibcWindowsFgets(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsFputc(p0, p1)")
private external fun wasmLibcWindowsFputc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsFputs(p0, p1)")
private external fun wasmLibcWindowsFputs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWindowsPuts(p0)")
private external fun wasmLibcWindowsPuts(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsUngetc(p0, p1)")
private external fun wasmLibcWindowsUngetc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWindowsFread(p0, p1, p2, p3)")
private external fun wasmLibcWindowsFread(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWindowsFwrite(p0, p1, p2, p3)")
private external fun wasmLibcWindowsFwrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsFseek(p0, p1, p2)")
private external fun wasmLibcWindowsFseek(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsFtell(p0)")
private external fun wasmLibcWindowsFtell(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWindowsRewind(p0)")
private external fun wasmLibcWindowsRewind(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcWindowsFgetpos(p0, p1)")
private external fun wasmLibcWindowsFgetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsFsetpos(p0, p1)")
private external fun wasmLibcWindowsFsetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWindowsFeof(p0)")
private external fun wasmLibcWindowsFeof(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsFerror(p0)")
private external fun wasmLibcWindowsFerror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsPerror(p0)")
private external fun wasmLibcWindowsPerror(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcWindowsAtof(p0)")
private external fun wasmLibcWindowsAtof(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0) => addon.libcWindowsAtoi(p0)")
private external fun wasmLibcWindowsAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsAtol(p0)")
private external fun wasmLibcWindowsAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWindowsAtoll(p0)")
private external fun wasmLibcWindowsAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrtod(p0, p1)")
private external fun wasmLibcWindowsStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcWindowsStrtof(p0, p1)")
private external fun wasmLibcWindowsStrtof(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrtol(p0, p1, p2)")
private external fun wasmLibcWindowsStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrtoll(p0, p1, p2)")
private external fun wasmLibcWindowsStrtoll(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrtoul(p0, p1, p2)")
private external fun wasmLibcWindowsStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrtoull(p0, p1, p2)")
private external fun wasmLibcWindowsStrtoull(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcWindowsCalloc(p0, p1)")
private external fun wasmLibcWindowsCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsMalloc(p0)")
private external fun wasmLibcWindowsMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcWindowsMsize(p0)")
private external fun wasmLibcWindowsMsize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsRealloc(p0, p1)")
private external fun wasmLibcWindowsRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsFree(p0)")
private external fun wasmLibcWindowsFree(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcWindowsAbort()")
private external fun wasmLibcWindowsAbort(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcWindowsExit(p0)")
private external fun wasmLibcWindowsExit(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcWindowsAtexit(p0)")
private external fun wasmLibcWindowsAtexit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsSystem(p0)")
private external fun wasmLibcWindowsSystem(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsGetenv(p0)")
private external fun wasmLibcWindowsGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrcpy(p0, p1)")
private external fun wasmLibcWindowsStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrncpy(p0, p1, p2)")
private external fun wasmLibcWindowsStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrcat(p0, p1)")
private external fun wasmLibcWindowsStrcat(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrncat(p0, p1, p2)")
private external fun wasmLibcWindowsStrncat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrcmp(p0, p1)")
private external fun wasmLibcWindowsStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrncmp(p0, p1, p2)")
private external fun wasmLibcWindowsStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsStrcoll(p0, p1)")
private external fun wasmLibcWindowsStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsStrchr(p0, p1)")
private external fun wasmLibcWindowsStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrrchr(p0, p1)")
private external fun wasmLibcWindowsStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrspn(p0, p1)")
private external fun wasmLibcWindowsStrspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrcspn(p0, p1)")
private external fun wasmLibcWindowsStrcspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsStrdup(p0)")
private external fun wasmLibcWindowsStrdup(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrpbrk(p0, p1)")
private external fun wasmLibcWindowsStrpbrk(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrstr(p0, p1)")
private external fun wasmLibcWindowsStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsStrlen(p0)")
private external fun wasmLibcWindowsStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrnlen(p0, p1)")
private external fun wasmLibcWindowsStrnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsStrerror(p0)")
private external fun wasmLibcWindowsStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcWindowsStrtok(p0, p1)")
private external fun wasmLibcWindowsStrtok(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsStrxfrm(p0, p1, p2)")
private external fun wasmLibcWindowsStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcWindowsWcslen(p0)")
private external fun wasmLibcWindowsWcslen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsWcsnlen(p0, p1)")
private external fun wasmLibcWindowsWcsnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsWcstombs(p0, p1, p2)")
private external fun wasmLibcWindowsWcstombs(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsMemchr(p0, p1, p2)")
private external fun wasmLibcWindowsMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsMemcmp(p0, p1, p2)")
private external fun wasmLibcWindowsMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsMemcpy(p0, p1, p2)")
private external fun wasmLibcWindowsMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsMemmove(p0, p1, p2)")
private external fun wasmLibcWindowsMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsMemset(p0, p1, p2)")
private external fun wasmLibcWindowsMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcWindowsAbs(p0)")
private external fun wasmLibcWindowsAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsLabs(p0)")
private external fun wasmLibcWindowsLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcWindowsRand()")
private external fun wasmLibcWindowsRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcWindowsSrand(p0)")
private external fun wasmLibcWindowsSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcWindowsSignal(p0, p1)")
private external fun wasmLibcWindowsSignal(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsRaise(p0)")
private external fun wasmLibcWindowsRaise(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcWindowsClock()")
private external fun wasmLibcWindowsClock(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcWindowsCtime(p0)")
private external fun wasmLibcWindowsCtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsDifftime(p0, p1)")
private external fun wasmLibcWindowsDifftime(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcWindowsGmtimeS(p0, p1)")
private external fun wasmLibcWindowsGmtimeS(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWindowsGetDaylight(p0)")
private external fun wasmLibcWindowsGetDaylight(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsGetDstbias(p0)")
private external fun wasmLibcWindowsGetDstbias(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsGetTimezone(p0)")
private external fun wasmLibcWindowsGetTimezone(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcWindowsGetTzname(p0, p1, p2, p3)")
private external fun wasmLibcWindowsGetTzname(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsLocaltimeS(p0, p1)")
private external fun wasmLibcWindowsLocaltimeS(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcWindowsTime(p0)")
private external fun wasmLibcWindowsTime(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcWindowsTzset()")
private external fun wasmLibcWindowsTzset(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcWindowsChmod(p0, p1)")
private external fun wasmLibcWindowsChmod(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsWchmod(p0, p1)")
private external fun wasmLibcWindowsWchmod(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsMkdir(p0)")
private external fun wasmLibcWindowsMkdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsWrmdir(p0)")
private external fun wasmLibcWindowsWrmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsFstat(p0, p1)")
private external fun wasmLibcWindowsFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsStat(p0, p1)")
private external fun wasmLibcWindowsStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsWstat(p0, p1)")
private external fun wasmLibcWindowsWstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsWutime(p0, p1)")
private external fun wasmLibcWindowsWutime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsPopen(p0, p1)")
private external fun wasmLibcWindowsPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsPclose(p0)")
private external fun wasmLibcWindowsPclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsFdopen(p0, p1)")
private external fun wasmLibcWindowsFdopen(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsFileno(p0)")
private external fun wasmLibcWindowsFileno(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsWopen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsWopen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsCreat(p0, p1)")
private external fun wasmLibcWindowsCreat(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsAccess(p0, p1)")
private external fun wasmLibcWindowsAccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsChdir(p0)")
private external fun wasmLibcWindowsChdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsClose(p0)")
private external fun wasmLibcWindowsClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsDup(p0)")
private external fun wasmLibcWindowsDup(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsDup2(p0, p1)")
private external fun wasmLibcWindowsDup2(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsExecl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsExecl(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsWexecl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsWexecl(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsExecle(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsExecle(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsWexecle(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsWexecle(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsExeclp(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsExeclp(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsWexeclp(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsWexeclp(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsExeclpe(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsExeclpe(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcWindowsWexeclpe(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcWindowsWexeclpe(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsExecv(p0, p1)")
private external fun wasmLibcWindowsExecv(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsExecve(p0, p1, p2)")
private external fun wasmLibcWindowsExecve(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsExecvp(p0, p1)")
private external fun wasmLibcWindowsExecvp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsExecvpe(p0, p1, p2)")
private external fun wasmLibcWindowsExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsWexecv(p0, p1)")
private external fun wasmLibcWindowsWexecv(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsWexecve(p0, p1, p2)")
private external fun wasmLibcWindowsWexecve(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsWexecvp(p0, p1)")
private external fun wasmLibcWindowsWexecvp(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsWexecvpe(p0, p1, p2)")
private external fun wasmLibcWindowsWexecvpe(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsGetcwd(p0, p1)")
private external fun wasmLibcWindowsGetcwd(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon) => addon.libcWindowsGetpid()")
private external fun wasmLibcWindowsGetpid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcWindowsIsatty(p0)")
private external fun wasmLibcWindowsIsatty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsLseek(p0, p1, p2)")
private external fun wasmLibcWindowsLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsLseek64(p0, p1, p2)")
private external fun wasmLibcWindowsLseek64(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsPipe(p0, p1, p2)")
private external fun wasmLibcWindowsPipe(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsRead(p0, p1, p2)")
private external fun wasmLibcWindowsRead(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsRmdir(p0)")
private external fun wasmLibcWindowsRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsUnlink(p0)")
private external fun wasmLibcWindowsUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsWrite(p0, p1, p2)")
private external fun wasmLibcWindowsWrite(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsCommit(p0)")
private external fun wasmLibcWindowsCommit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcWindowsGetOsfhandle(p0)")
private external fun wasmLibcWindowsGetOsfhandle(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcWindowsOpenOsfhandle(p0, p1)")
private external fun wasmLibcWindowsOpenOsfhandle(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsSetlocale(p0, p1)")
private external fun wasmLibcWindowsSetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsWsetlocale(p0, p1)")
private external fun wasmLibcWindowsWsetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcWindowsAlignedMalloc(p0, p1)")
private external fun wasmLibcWindowsAlignedMalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcWindowsAlignedFree(p0)")
private external fun wasmLibcWindowsAlignedFree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsAlignedRealloc(p0, p1, p2)")
private external fun wasmLibcWindowsAlignedRealloc(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcWindowsPutenv(p0)")
private external fun wasmLibcWindowsPutenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcWindowsWputenv(p0)")
private external fun wasmLibcWindowsWputenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsPutenvS(p0, p1)")
private external fun wasmLibcWindowsPutenvS(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsWputenvS(p0, p1)")
private external fun wasmLibcWindowsWputenvS(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcWindowsListen(p0, p1)")
private external fun wasmLibcWindowsListen(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsAccept(p0, p1, p2)")
private external fun wasmLibcWindowsAccept(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsBind(p0, p1, p2)")
private external fun wasmLibcWindowsBind(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsConnect(p0, p1, p2)")
private external fun wasmLibcWindowsConnect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsGetpeername(p0, p1, p2)")
private external fun wasmLibcWindowsGetpeername(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsGetsockname(p0, p1, p2)")
private external fun wasmLibcWindowsGetsockname(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcWindowsGetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcWindowsGetsockopt(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcWindowsRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcWindowsRecvfrom(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcWindowsSendto(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcWindowsSendto(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcWindowsSetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcWindowsSetsockopt(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcWindowsSocket(p0, p1, p2)")
private external fun wasmLibcWindowsSocket(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWindowsPrintf(windowsNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcWindowsFprintf(windowsNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun isalnum(c: CInt): CInt =
    wasmLibcWindowsIsalnum(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcWindowsIsalpha(windowsNapiAddon, c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    wasmLibcWindowsIscntrl(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcWindowsIsdigit(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    wasmLibcWindowsIsgraph(windowsNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcWindowsIslower(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcWindowsIsprint(windowsNapiAddon, c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    wasmLibcWindowsIspunct(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcWindowsIsspace(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    wasmLibcWindowsIsupper(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    wasmLibcWindowsIsxdigit(windowsNapiAddon, c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    wasmLibcWindowsIsblank(windowsNapiAddon, c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    wasmLibcWindowsTolower(windowsNapiAddon, c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    wasmLibcWindowsToupper(windowsNapiAddon, c.toInt()).toCInt()

public actual fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?) {
    wasmLibcWindowsQsort(windowsNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString())
}

public actual fun qsortS(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasmLibcWindowsQsortS(windowsNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsFopen(windowsNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasmLibcWindowsFreopen(windowsNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()).toLong())

public actual fun fflush(file: MutPtr): CInt =
    wasmLibcWindowsFflush(windowsNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    wasmLibcWindowsFclose(windowsNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    wasmLibcWindowsRemove(windowsNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasmLibcWindowsRename(windowsNapiAddon, oldname.rawAddress.toString(), newname.rawAddress.toString()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(wasmLibcWindowsTmpfile(windowsNapiAddon).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasmLibcWindowsSetvbuf(windowsNapiAddon, stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasmLibcWindowsSetbuf(windowsNapiAddon, stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    wasmLibcWindowsGetchar(windowsNapiAddon).toCInt()

public actual fun putchar(c: CInt): CInt =
    wasmLibcWindowsPutchar(windowsNapiAddon, c.toInt()).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    wasmLibcWindowsFgetc(windowsNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcWindowsFgets(windowsNapiAddon, buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasmLibcWindowsFputc(windowsNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasmLibcWindowsFputs(windowsNapiAddon, s.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    wasmLibcWindowsPuts(windowsNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasmLibcWindowsUngetc(windowsNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcWindowsFread(windowsNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcWindowsFwrite(windowsNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasmLibcWindowsFseek(windowsNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    wasmLibcWindowsFtell(windowsNapiAddon, stream.rawAddress.toString()).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    wasmLibcWindowsRewind(windowsNapiAddon, stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasmLibcWindowsFgetpos(windowsNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasmLibcWindowsFsetpos(windowsNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    wasmLibcWindowsFeof(windowsNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    wasmLibcWindowsFerror(windowsNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun perror(s: ConstPtr) {
    wasmLibcWindowsPerror(windowsNapiAddon, s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    wasmLibcWindowsAtof(windowsNapiAddon, s.rawAddress.toString()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    wasmLibcWindowsAtoi(windowsNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    wasmLibcWindowsAtol(windowsNapiAddon, s.rawAddress.toString()).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    wasmLibcWindowsAtoll(windowsNapiAddon, s.rawAddress.toString()).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasmLibcWindowsStrtod(windowsNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasmLibcWindowsStrtof(windowsNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasmLibcWindowsStrtol(windowsNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasmLibcWindowsStrtoll(windowsNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasmLibcWindowsStrtoul(windowsNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasmLibcWindowsStrtoull(windowsNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsCalloc(windowsNapiAddon, nobj.toLong().toString(), size.toLong().toString()).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsMalloc(windowsNapiAddon, size.toLong().toString()).toLong())

public actual fun msize(p: MutPtr): SizeT =
    wasmLibcWindowsMsize(windowsNapiAddon, p.rawAddress.toString()).toULong().toUsize()

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsRealloc(windowsNapiAddon, p.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun free(p: MutPtr) {
    wasmLibcWindowsFree(windowsNapiAddon, p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    wasmLibcWindowsAbort(windowsNapiAddon)
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    wasmLibcWindowsExit(windowsNapiAddon, status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    wasmLibcWindowsAtexit(windowsNapiAddon, cb.rawAddress.toString()).toCInt()

public actual fun system(s: ConstPtr): CInt =
    wasmLibcWindowsSystem(windowsNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsGetenv(windowsNapiAddon, s.rawAddress.toString()).toLong())

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsStrcpy(windowsNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsStrncpy(windowsNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsStrcat(windowsNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsStrncat(windowsNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcWindowsStrcmp(windowsNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcWindowsStrncmp(windowsNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcWindowsStrcoll(windowsNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcWindowsStrchr(windowsNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcWindowsStrrchr(windowsNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcWindowsStrspn(windowsNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcWindowsStrcspn(windowsNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsStrdup(windowsNapiAddon, cs.rawAddress.toString()).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsStrpbrk(windowsNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsStrstr(windowsNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strlen(cs: ConstPtr): SizeT =
    wasmLibcWindowsStrlen(windowsNapiAddon, cs.rawAddress.toString()).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasmLibcWindowsStrnlen(windowsNapiAddon, cs.rawAddress.toString(), maxlen.toLong().toString()).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasmLibcWindowsStrerror(windowsNapiAddon, n.toInt()).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsStrtok(windowsNapiAddon, s.rawAddress.toString(), t.rawAddress.toString()).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasmLibcWindowsStrxfrm(windowsNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasmLibcWindowsWcslen(windowsNapiAddon, buf.rawAddress.toString()).toULong().toUsize()

public actual fun wcsnlen(str: ConstPtr, numberOfElements: SizeT): SizeT =
    wasmLibcWindowsWcsnlen(windowsNapiAddon, str.rawAddress.toString(), numberOfElements.toLong().toString()).toULong().toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasmLibcWindowsWcstombs(windowsNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsMemchr(windowsNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcWindowsMemcmp(windowsNapiAddon, cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsMemcpy(windowsNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsMemmove(windowsNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsMemset(windowsNapiAddon, dest.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun abs(i: CInt): CInt =
    wasmLibcWindowsAbs(windowsNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcWindowsLabs(windowsNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcWindowsRand(windowsNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcWindowsSrand(windowsNapiAddon, seed.toInt())
}

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasmLibcWindowsSignal(windowsNapiAddon, signum.toInt(), handler.toLong().toString()).toULong().toUsize()

public actual fun raise(signum: CInt): CInt =
    wasmLibcWindowsRaise(windowsNapiAddon, signum.toInt()).toCInt()

public actual fun clock(): ClockT =
    wasmLibcWindowsClock(windowsNapiAddon)

public actual fun ctime(sourceTime: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsCtime(windowsNapiAddon, sourceTime.rawAddress.toString()).toLong())

public actual fun difftime(timeEnd: TimeT, timeStart: TimeT): CDouble =
    wasmLibcWindowsDifftime(windowsNapiAddon, timeEnd.toString(), timeStart.toString()).toCDouble()

public actual fun gmtimeS(destTime: MutPtr, srcTime: ConstPtr): CInt =
    wasmLibcWindowsGmtimeS(windowsNapiAddon, destTime.rawAddress.toString(), srcTime.rawAddress.toString()).toCInt()

public actual fun getDaylight(hours: MutPtr): ErrnoT =
    wasmLibcWindowsGetDaylight(windowsNapiAddon, hours.rawAddress.toString()).toCInt()

public actual fun getDstbias(seconds: MutPtr): ErrnoT =
    wasmLibcWindowsGetDstbias(windowsNapiAddon, seconds.rawAddress.toString()).toCInt()

public actual fun getTimezone(seconds: MutPtr): ErrnoT =
    wasmLibcWindowsGetTimezone(windowsNapiAddon, seconds.rawAddress.toString()).toCInt()

public actual fun getTzname(pReturnValue: MutPtr, timeZoneName: MutPtr, sizeInBytes: SizeT, index: CInt): ErrnoT =
    wasmLibcWindowsGetTzname(windowsNapiAddon, pReturnValue.rawAddress.toString(), timeZoneName.rawAddress.toString(), sizeInBytes.toLong().toString(), index.toInt()).toCInt()

public actual fun localtimeS(tmDest: MutPtr, sourceTime: ConstPtr): ErrnoT =
    wasmLibcWindowsLocaltimeS(windowsNapiAddon, tmDest.rawAddress.toString(), sourceTime.rawAddress.toString()).toCInt()

public actual fun time(destTime: MutPtr): TimeT =
    wasmLibcWindowsTime(windowsNapiAddon, destTime.rawAddress.toString()).toLong()

public actual fun tzset() {
    wasmLibcWindowsTzset(windowsNapiAddon)
}

public actual fun chmod(path: ConstPtr, mode: CInt): CInt =
    wasmLibcWindowsChmod(windowsNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun wchmod(path: ConstPtr, mode: CInt): CInt =
    wasmLibcWindowsWchmod(windowsNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mkdir(path: ConstPtr): CInt =
    wasmLibcWindowsMkdir(windowsNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun wrmdir(path: ConstPtr): CInt =
    wasmLibcWindowsWrmdir(windowsNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcWindowsFstat(windowsNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcWindowsStat(windowsNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun wstat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcWindowsWstat(windowsNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun wutime(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcWindowsWutime(windowsNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsPopen(windowsNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun pclose(stream: MutPtr): CInt =
    wasmLibcWindowsPclose(windowsNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsFdopen(windowsNapiAddon, fd.toInt(), mode.rawAddress.toString()).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    wasmLibcWindowsFileno(windowsNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcWindowsOpen(windowsNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun wopen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcWindowsWopen(windowsNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun creat(path: ConstPtr, mode: CInt): CInt =
    wasmLibcWindowsCreat(windowsNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasmLibcWindowsAccess(windowsNapiAddon, path.rawAddress.toString(), amode.toInt()).toCInt()

public actual fun chdir(dir: ConstPtr): CInt =
    wasmLibcWindowsChdir(windowsNapiAddon, dir.rawAddress.toString()).toCInt()

public actual fun close(fd: CInt): CInt =
    wasmLibcWindowsClose(windowsNapiAddon, fd.toInt()).toCInt()

public actual fun dup(fd: CInt): CInt =
    wasmLibcWindowsDup(windowsNapiAddon, fd.toInt()).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasmLibcWindowsDup2(windowsNapiAddon, src.toInt(), dst.toInt()).toCInt()

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsExecl(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun wexecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsWexecl(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsExecle(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun wexecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsWexecle(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun execlp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsExeclp(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun wexeclp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsWexeclp(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun execlpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsExeclpe(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun wexeclpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasmLibcWindowsWexeclpe(windowsNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toIsize()

public actual fun execv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    wasmLibcWindowsExecv(windowsNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString()).toLong().toIsize()

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcWindowsExecve(windowsNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    wasmLibcWindowsExecvp(windowsNapiAddon, c.rawAddress.toString(), argv.rawAddress.toString()).toCInt()

public actual fun execvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcWindowsExecvpe(windowsNapiAddon, c.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun wexecv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    wasmLibcWindowsWexecv(windowsNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString()).toLong().toIsize()

public actual fun wexecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    wasmLibcWindowsWexecve(windowsNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toLong().toIsize()

public actual fun wexecvp(c: ConstPtr, argv: ConstPtr): IntptrT =
    wasmLibcWindowsWexecvp(windowsNapiAddon, c.rawAddress.toString(), argv.rawAddress.toString()).toLong().toIsize()

public actual fun wexecvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    wasmLibcWindowsWexecvpe(windowsNapiAddon, c.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toLong().toIsize()

public actual fun getcwd(buf: MutPtr, size: CInt): MutPtr =
    MutPtr(wasmLibcWindowsGetcwd(windowsNapiAddon, buf.rawAddress.toString(), size.toInt()).toLong())

public actual fun getpid(): CInt =
    wasmLibcWindowsGetpid(windowsNapiAddon).toCInt()

public actual fun isatty(fd: CInt): CInt =
    wasmLibcWindowsIsatty(windowsNapiAddon, fd.toInt()).toCInt()

public actual fun lseek(fd: CInt, offset: CLong, origin: CInt): CLong =
    wasmLibcWindowsLseek(windowsNapiAddon, fd.toInt(), offset.toLong().toString(), origin.toInt()).toLong().toCLong()

public actual fun lseek64(fd: CInt, offset: CLonglong, origin: CInt): CLonglong =
    wasmLibcWindowsLseek64(windowsNapiAddon, fd.toInt(), offset.toLong().toString(), origin.toInt()).toLong().toCLonglong()

public actual fun pipe(fds: MutPtr, psize: CUint, textmode: CInt): CInt =
    wasmLibcWindowsPipe(windowsNapiAddon, fds.rawAddress.toString(), psize.toInt(), textmode.toInt()).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: CUint): CInt =
    wasmLibcWindowsRead(windowsNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toInt()).toCInt()

public actual fun rmdir(path: ConstPtr): CInt =
    wasmLibcWindowsRmdir(windowsNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun unlink(c: ConstPtr): CInt =
    wasmLibcWindowsUnlink(windowsNapiAddon, c.rawAddress.toString()).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: CUint): CInt =
    wasmLibcWindowsWrite(windowsNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toInt()).toCInt()

public actual fun commit(fd: CInt): CInt =
    wasmLibcWindowsCommit(windowsNapiAddon, fd.toInt()).toCInt()

public actual fun getOsfhandle(fd: CInt): IntptrT =
    wasmLibcWindowsGetOsfhandle(windowsNapiAddon, fd.toInt()).toLong().toIsize()

public actual fun openOsfhandle(osfhandle: IntptrT, flags: CInt): CInt =
    wasmLibcWindowsOpenOsfhandle(windowsNapiAddon, osfhandle.toLong().toString(), flags.toInt()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsSetlocale(windowsNapiAddon, category.toInt(), locale.rawAddress.toString()).toLong())

public actual fun wsetlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasmLibcWindowsWsetlocale(windowsNapiAddon, category.toInt(), locale.rawAddress.toString()).toLong())

public actual fun alignedMalloc(size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsAlignedMalloc(windowsNapiAddon, size.toLong().toString(), alignment.toLong().toString()).toLong())

public actual fun alignedFree(ptr: MutPtr) {
    wasmLibcWindowsAlignedFree(windowsNapiAddon, ptr.rawAddress.toString())
}

public actual fun alignedRealloc(memblock: MutPtr, size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(wasmLibcWindowsAlignedRealloc(windowsNapiAddon, memblock.rawAddress.toString(), size.toLong().toString(), alignment.toLong().toString()).toLong())

public actual fun putenv(envstring: ConstPtr): CInt =
    wasmLibcWindowsPutenv(windowsNapiAddon, envstring.rawAddress.toString()).toCInt()

public actual fun wputenv(envstring: ConstPtr): CInt =
    wasmLibcWindowsWputenv(windowsNapiAddon, envstring.rawAddress.toString()).toCInt()

public actual fun putenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    wasmLibcWindowsPutenvS(windowsNapiAddon, envstring.rawAddress.toString(), valueString.rawAddress.toString()).toCInt()

public actual fun wputenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    wasmLibcWindowsWputenvS(windowsNapiAddon, envstring.rawAddress.toString(), valueString.rawAddress.toString()).toCInt()

public actual fun listen(s: Socket, backlog: CInt): CInt =
    wasmLibcWindowsListen(windowsNapiAddon, s.toLong().toString(), backlog.toInt()).toCInt()

public actual fun accept(s: Socket, addr: MutPtr, addrlen: MutPtr): Socket =
    wasmLibcWindowsAccept(windowsNapiAddon, s.toLong().toString(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toULong().toUsize()

public actual fun bind(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    wasmLibcWindowsBind(windowsNapiAddon, s.toLong().toString(), name.rawAddress.toString(), namelen.toInt()).toCInt()

public actual fun connect(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    wasmLibcWindowsConnect(windowsNapiAddon, s.toLong().toString(), name.rawAddress.toString(), namelen.toInt()).toCInt()

public actual fun getpeername(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    wasmLibcWindowsGetpeername(windowsNapiAddon, s.toLong().toString(), name.rawAddress.toString(), nameln.rawAddress.toString()).toCInt()

public actual fun getsockname(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    wasmLibcWindowsGetsockname(windowsNapiAddon, s.toLong().toString(), name.rawAddress.toString(), nameln.rawAddress.toString()).toCInt()

public actual fun getsockopt(s: Socket, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasmLibcWindowsGetsockopt(windowsNapiAddon, s.toLong().toString(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()).toCInt()

public actual fun recvfrom(s: Socket, buf: MutPtr, len: CInt, flags: CInt, from: MutPtr, fromlen: MutPtr): CInt =
    wasmLibcWindowsRecvfrom(windowsNapiAddon, s.toLong().toString(), buf.rawAddress.toString(), len.toInt(), flags.toInt(), from.rawAddress.toString(), fromlen.rawAddress.toString()).toCInt()

public actual fun sendto(s: Socket, buf: ConstPtr, len: CInt, flags: CInt, to: ConstPtr, tolen: CInt): CInt =
    wasmLibcWindowsSendto(windowsNapiAddon, s.toLong().toString(), buf.rawAddress.toString(), len.toInt(), flags.toInt(), to.rawAddress.toString(), tolen.toInt()).toCInt()

public actual fun setsockopt(s: Socket, level: CInt, optname: CInt, optval: ConstPtr, optlen: CInt): CInt =
    wasmLibcWindowsSetsockopt(windowsNapiAddon, s.toLong().toString(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.toInt()).toCInt()

public actual fun socket(af: CInt, socketType: CInt, protocol: CInt): Socket =
    wasmLibcWindowsSocket(windowsNapiAddon, af.toInt(), socketType.toInt(), protocol.toInt()).toULong().toUsize()
