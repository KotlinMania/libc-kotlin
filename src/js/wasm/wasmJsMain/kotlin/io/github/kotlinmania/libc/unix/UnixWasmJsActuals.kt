@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.ClockT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.WcharT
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
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNapiAddon(): JsAny?

private val unixNapiAddon: JsAny? = loadUnixNapiAddon()

@JsFun("(addon) => addon.libcUnixGetIN6ADDRLOOPBACK()")
private external fun wasmLibcUnixGetIN6ADDRLOOPBACK(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixGetIN6ADDRANY()")
private external fun wasmLibcUnixGetIN6ADDRANY(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixIsalnum(p0)")
private external fun wasmLibcUnixIsalnum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsalpha(p0)")
private external fun wasmLibcUnixIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIscntrl(p0)")
private external fun wasmLibcUnixIscntrl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsdigit(p0)")
private external fun wasmLibcUnixIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsgraph(p0)")
private external fun wasmLibcUnixIsgraph(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIslower(p0)")
private external fun wasmLibcUnixIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsprint(p0)")
private external fun wasmLibcUnixIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIspunct(p0)")
private external fun wasmLibcUnixIspunct(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsspace(p0)")
private external fun wasmLibcUnixIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsupper(p0)")
private external fun wasmLibcUnixIsupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsxdigit(p0)")
private external fun wasmLibcUnixIsxdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixIsblank(p0)")
private external fun wasmLibcUnixIsblank(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixTolower(p0)")
private external fun wasmLibcUnixTolower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixToupper(p0)")
private external fun wasmLibcUnixToupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixQsort(p0, p1, p2, p3)")
private external fun wasmLibcUnixQsort(addon: JsAny?, p0: String, p1: String, p2: String, p3: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsearch(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsearch(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixFopen(p0, p1)")
private external fun wasmLibcUnixFopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixFreopen(p0, p1, p2)")
private external fun wasmLibcUnixFreopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixFflush(p0)")
private external fun wasmLibcUnixFflush(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixFclose(p0)")
private external fun wasmLibcUnixFclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixRemove(p0)")
private external fun wasmLibcUnixRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRename(p0, p1)")
private external fun wasmLibcUnixRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixTmpfile()")
private external fun wasmLibcUnixTmpfile(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSetvbuf(p0, p1, p2, p3)")
private external fun wasmLibcUnixSetvbuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSetbuf(p0, p1)")
private external fun wasmLibcUnixSetbuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon) => addon.libcUnixGetchar()")
private external fun wasmLibcUnixGetchar(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixPutchar(p0)")
private external fun wasmLibcUnixPutchar(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixFgetc(p0)")
private external fun wasmLibcUnixFgetc(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixFgets(p0, p1, p2)")
private external fun wasmLibcUnixFgets(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixFputc(p0, p1)")
private external fun wasmLibcUnixFputc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFputs(p0, p1)")
private external fun wasmLibcUnixFputs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixPuts(p0)")
private external fun wasmLibcUnixPuts(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixUngetc(p0, p1)")
private external fun wasmLibcUnixUngetc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixFread(p0, p1, p2, p3)")
private external fun wasmLibcUnixFread(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixFwrite(p0, p1, p2, p3)")
private external fun wasmLibcUnixFwrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixFseek(p0, p1, p2)")
private external fun wasmLibcUnixFseek(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixFtell(p0)")
private external fun wasmLibcUnixFtell(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixRewind(p0)")
private external fun wasmLibcUnixRewind(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixFgetpos(p0, p1)")
private external fun wasmLibcUnixFgetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFsetpos(p0, p1)")
private external fun wasmLibcUnixFsetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixFeof(p0)")
private external fun wasmLibcUnixFeof(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixFerror(p0)")
private external fun wasmLibcUnixFerror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixClearerr(p0)")
private external fun wasmLibcUnixClearerr(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixPerror(p0)")
private external fun wasmLibcUnixPerror(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixAtof(p0)")
private external fun wasmLibcUnixAtof(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0) => addon.libcUnixAtoi(p0)")
private external fun wasmLibcUnixAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAtol(p0)")
private external fun wasmLibcUnixAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixAtoll(p0)")
private external fun wasmLibcUnixAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrtod(p0, p1)")
private external fun wasmLibcUnixStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcUnixStrtof(p0, p1)")
private external fun wasmLibcUnixStrtof(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrtol(p0, p1, p2)")
private external fun wasmLibcUnixStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrtoll(p0, p1, p2)")
private external fun wasmLibcUnixStrtoll(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrtoul(p0, p1, p2)")
private external fun wasmLibcUnixStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrtoull(p0, p1, p2)")
private external fun wasmLibcUnixStrtoull(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixCalloc(p0, p1)")
private external fun wasmLibcUnixCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixMalloc(p0)")
private external fun wasmLibcUnixMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixRealloc(p0, p1)")
private external fun wasmLibcUnixRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixFree(p0)")
private external fun wasmLibcUnixFree(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixAbort()")
private external fun wasmLibcUnixAbort(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixExit(p0)")
private external fun wasmLibcUnixExit(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcUnixSystem(p0)")
private external fun wasmLibcUnixSystem(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixGetenv(p0)")
private external fun wasmLibcUnixGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrcpy(p0, p1)")
private external fun wasmLibcUnixStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrncpy(p0, p1, p2)")
private external fun wasmLibcUnixStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStpcpy(p0, p1)")
private external fun wasmLibcUnixStpcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrcat(p0, p1)")
private external fun wasmLibcUnixStrcat(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrncat(p0, p1, p2)")
private external fun wasmLibcUnixStrncat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrcmp(p0, p1)")
private external fun wasmLibcUnixStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrncmp(p0, p1, p2)")
private external fun wasmLibcUnixStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixStrcoll(p0, p1)")
private external fun wasmLibcUnixStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixStrchr(p0, p1)")
private external fun wasmLibcUnixStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrrchr(p0, p1)")
private external fun wasmLibcUnixStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrspn(p0, p1)")
private external fun wasmLibcUnixStrspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrcspn(p0, p1)")
private external fun wasmLibcUnixStrcspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixStrdup(p0)")
private external fun wasmLibcUnixStrdup(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrndup(p0, p1)")
private external fun wasmLibcUnixStrndup(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrpbrk(p0, p1)")
private external fun wasmLibcUnixStrpbrk(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrstr(p0, p1)")
private external fun wasmLibcUnixStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrcasecmp(p0, p1)")
private external fun wasmLibcUnixStrcasecmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrncasecmp(p0, p1, p2)")
private external fun wasmLibcUnixStrncasecmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixStrlen(p0)")
private external fun wasmLibcUnixStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrnlen(p0, p1)")
private external fun wasmLibcUnixStrnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixStrerror(p0)")
private external fun wasmLibcUnixStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixStrtok(p0, p1)")
private external fun wasmLibcUnixStrtok(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrtokR(p0, p1, p2)")
private external fun wasmLibcUnixStrtokR(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStrxfrm(p0, p1, p2)")
private external fun wasmLibcUnixStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixStrsignal(p0)")
private external fun wasmLibcUnixStrsignal(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixWcslen(p0)")
private external fun wasmLibcUnixWcslen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixWcstombs(p0, p1, p2)")
private external fun wasmLibcUnixWcstombs(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixMemchr(p0, p1, p2)")
private external fun wasmLibcUnixMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixWmemchr(p0, p1, p2)")
private external fun wasmLibcUnixWmemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixMemcmp(p0, p1, p2)")
private external fun wasmLibcUnixMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixMemcpy(p0, p1, p2)")
private external fun wasmLibcUnixMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixMemmove(p0, p1, p2)")
private external fun wasmLibcUnixMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixMemset(p0, p1, p2)")
private external fun wasmLibcUnixMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixMemccpy(p0, p1, p2, p3)")
private external fun wasmLibcUnixMemccpy(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixGetpwnam(p0)")
private external fun wasmLibcUnixGetpwnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixGetpwuid(p0)")
private external fun wasmLibcUnixGetpwuid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixFprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixFprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixSnprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixSnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixSprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixSprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixFscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixFscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixScanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixScanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixSscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixSscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcUnixGetcharUnlocked()")
private external fun wasmLibcUnixGetcharUnlocked(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixPutcharUnlocked(p0)")
private external fun wasmLibcUnixPutcharUnlocked(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSocket(p0, p1, p2)")
private external fun wasmLibcUnixSocket(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixConnect(p0, p1, p2)")
private external fun wasmLibcUnixConnect(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixListen(p0, p1)")
private external fun wasmLibcUnixListen(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAccept(p0, p1, p2)")
private external fun wasmLibcUnixAccept(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixGetpeername(p0, p1, p2)")
private external fun wasmLibcUnixGetpeername(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixGetsockname(p0, p1, p2)")
private external fun wasmLibcUnixGetsockname(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSocketpair(p0, p1, p2, p3)")
private external fun wasmLibcUnixSocketpair(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixSendto(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixSendto(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixShutdown(p0, p1)")
private external fun wasmLibcUnixShutdown(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixChmod(p0, p1)")
private external fun wasmLibcUnixChmod(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFchmod(p0, p1)")
private external fun wasmLibcUnixFchmod(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFstat(p0, p1)")
private external fun wasmLibcUnixFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixMkdir(p0, p1)")
private external fun wasmLibcUnixMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixStat(p0, p1)")
private external fun wasmLibcUnixStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixPclose(p0)")
private external fun wasmLibcUnixPclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFdopen(p0, p1)")
private external fun wasmLibcUnixFdopen(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixFileno(p0)")
private external fun wasmLibcUnixFileno(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCreat(p0, p1)")
private external fun wasmLibcUnixCreat(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixFcntl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixFcntl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixOpendir(p0)")
private external fun wasmLibcUnixOpendir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixReaddir(p0)")
private external fun wasmLibcUnixReaddir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixClosedir(p0)")
private external fun wasmLibcUnixClosedir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixRewinddir(p0)")
private external fun wasmLibcUnixRewinddir(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixFchmodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixFchmodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixFchown(p0, p1, p2)")
private external fun wasmLibcUnixFchown(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixFchownat(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixFchownat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixFstatat(p0, p1, p2, p3)")
private external fun wasmLibcUnixFstatat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinkat(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinkat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRenameat(p0, p1, p2, p3)")
private external fun wasmLibcUnixRenameat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSymlinkat(p0, p1, p2)")
private external fun wasmLibcUnixSymlinkat(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixUnlinkat(p0, p1, p2)")
private external fun wasmLibcUnixUnlinkat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAccess(p0, p1)")
private external fun wasmLibcUnixAccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAlarm(p0)")
private external fun wasmLibcUnixAlarm(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixChdir(p0)")
private external fun wasmLibcUnixChdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixFchdir(p0)")
private external fun wasmLibcUnixFchdir(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixChown(p0, p1, p2)")
private external fun wasmLibcUnixChown(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLchown(p0, p1, p2)")
private external fun wasmLibcUnixLchown(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixClose(p0)")
private external fun wasmLibcUnixClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixDup(p0)")
private external fun wasmLibcUnixDup(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixDup2(p0, p1)")
private external fun wasmLibcUnixDup2(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixExecl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixExecl(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixExecle(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixExecle(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixExeclp(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixExeclp(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixExecv(p0, p1)")
private external fun wasmLibcUnixExecv(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixExecve(p0, p1, p2)")
private external fun wasmLibcUnixExecve(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixExecvp(p0, p1)")
private external fun wasmLibcUnixExecvp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixFork()")
private external fun wasmLibcUnixFork(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFpathconf(p0, p1)")
private external fun wasmLibcUnixFpathconf(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixGetcwd(p0, p1)")
private external fun wasmLibcUnixGetcwd(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon) => addon.libcUnixGetegid()")
private external fun wasmLibcUnixGetegid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixGeteuid()")
private external fun wasmLibcUnixGeteuid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixGetgid()")
private external fun wasmLibcUnixGetgid(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixGetgroups(p0, p1)")
private external fun wasmLibcUnixGetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcUnixGetlogin()")
private external fun wasmLibcUnixGetlogin(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixGetopt(p0, p1, p2)")
private external fun wasmLibcUnixGetopt(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixGetpgid(p0)")
private external fun wasmLibcUnixGetpgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcUnixGetpgrp()")
private external fun wasmLibcUnixGetpgrp(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixGetpid()")
private external fun wasmLibcUnixGetpid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixGetppid()")
private external fun wasmLibcUnixGetppid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixGetuid()")
private external fun wasmLibcUnixGetuid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixIsatty(p0)")
private external fun wasmLibcUnixIsatty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLink(p0, p1)")
private external fun wasmLibcUnixLink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLseek(p0, p1, p2)")
private external fun wasmLibcUnixLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixPathconf(p0, p1)")
private external fun wasmLibcUnixPathconf(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixPipe(p0)")
private external fun wasmLibcUnixPipe(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixPosixMemalign(p0, p1, p2)")
private external fun wasmLibcUnixPosixMemalign(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAlignedAlloc(p0, p1)")
private external fun wasmLibcUnixAlignedAlloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRead(p0, p1, p2)")
private external fun wasmLibcUnixRead(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixRmdir(p0)")
private external fun wasmLibcUnixRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSeteuid(p0)")
private external fun wasmLibcUnixSeteuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSetegid(p0)")
private external fun wasmLibcUnixSetegid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSetgid(p0)")
private external fun wasmLibcUnixSetgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSetpgid(p0, p1)")
private external fun wasmLibcUnixSetpgid(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixSetsid()")
private external fun wasmLibcUnixSetsid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixSetuid(p0)")
private external fun wasmLibcUnixSetuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSetreuid(p0, p1)")
private external fun wasmLibcUnixSetreuid(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSetregid(p0, p1)")
private external fun wasmLibcUnixSetregid(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSleep(p0)")
private external fun wasmLibcUnixSleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNanosleep(p0, p1)")
private external fun wasmLibcUnixNanosleep(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixTcgetpgrp(p0)")
private external fun wasmLibcUnixTcgetpgrp(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixTcsetpgrp(p0, p1)")
private external fun wasmLibcUnixTcsetpgrp(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixTtyname(p0)")
private external fun wasmLibcUnixTtyname(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixTtynameR(p0, p1, p2)")
private external fun wasmLibcUnixTtynameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixUnlink(p0)")
private external fun wasmLibcUnixUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixWait(p0)")
private external fun wasmLibcUnixWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixWaitpid(p0, p1, p2)")
private external fun wasmLibcUnixWaitpid(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixWrite(p0, p1, p2)")
private external fun wasmLibcUnixWrite(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixPread(p0, p1, p2, p3)")
private external fun wasmLibcUnixPread(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixPwrite(p0, p1, p2, p3)")
private external fun wasmLibcUnixPwrite(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixUmask(p0)")
private external fun wasmLibcUnixUmask(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixUtime(p0, p1)")
private external fun wasmLibcUnixUtime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixKill(p0, p1)")
private external fun wasmLibcUnixKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixKillpg(p0, p1)")
private external fun wasmLibcUnixKillpg(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixMlock(p0, p1)")
private external fun wasmLibcUnixMlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixMunlock(p0, p1)")
private external fun wasmLibcUnixMunlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixMlockall(p0)")
private external fun wasmLibcUnixMlockall(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcUnixMunlockall()")
private external fun wasmLibcUnixMunlockall(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixMmap(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixMmap(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixMunmap(p0, p1)")
private external fun wasmLibcUnixMunmap(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixIfNametoindex(p0)")
private external fun wasmLibcUnixIfNametoindex(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixIfIndextoname(p0, p1)")
private external fun wasmLibcUnixIfIndextoname(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLstat(p0, p1)")
private external fun wasmLibcUnixLstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixFsync(p0)")
private external fun wasmLibcUnixFsync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSetenv(p0, p1, p2)")
private external fun wasmLibcUnixSetenv(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixUnsetenv(p0)")
private external fun wasmLibcUnixUnsetenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSymlink(p0, p1)")
private external fun wasmLibcUnixSymlink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixTruncate(p0, p1)")
private external fun wasmLibcUnixTruncate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFtruncate(p0, p1)")
private external fun wasmLibcUnixFtruncate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSignal(p0, p1)")
private external fun wasmLibcUnixSignal(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixGetrusage(p0, p1)")
private external fun wasmLibcUnixGetrusage(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRealpath(p0, p1)")
private external fun wasmLibcUnixRealpath(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixTimes(p0)")
private external fun wasmLibcUnixTimes(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixPthreadSelf()")
private external fun wasmLibcUnixPthreadSelf(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadEqual(p0, p1)")
private external fun wasmLibcUnixPthreadEqual(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadJoin(p0, p1)")
private external fun wasmLibcUnixPthreadJoin(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadExit(p0)")
private external fun wasmLibcUnixPthreadExit(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixPthreadAttrInit(p0)")
private external fun wasmLibcUnixPthreadAttrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadAttrDestroy(p0)")
private external fun wasmLibcUnixPthreadAttrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadAttrGetstacksize(p0, p1)")
private external fun wasmLibcUnixPthreadAttrGetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadAttrSetstacksize(p0, p1)")
private external fun wasmLibcUnixPthreadAttrSetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadAttrSetdetachstate(p0, p1)")
private external fun wasmLibcUnixPthreadAttrSetdetachstate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadDetach(p0)")
private external fun wasmLibcUnixPthreadDetach(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixSchedYield()")
private external fun wasmLibcUnixSchedYield(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadKeyCreate(p0, p1)")
private external fun wasmLibcUnixPthreadKeyCreate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadKeyDelete(p0)")
private external fun wasmLibcUnixPthreadKeyDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadGetspecific(p0)")
private external fun wasmLibcUnixPthreadGetspecific(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadSetspecific(p0, p1)")
private external fun wasmLibcUnixPthreadSetspecific(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadMutexInit(p0, p1)")
private external fun wasmLibcUnixPthreadMutexInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadMutexDestroy(p0)")
private external fun wasmLibcUnixPthreadMutexDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadMutexLock(p0)")
private external fun wasmLibcUnixPthreadMutexLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadMutexTrylock(p0)")
private external fun wasmLibcUnixPthreadMutexTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadMutexUnlock(p0)")
private external fun wasmLibcUnixPthreadMutexUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadMutexattrInit(p0)")
private external fun wasmLibcUnixPthreadMutexattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadMutexattrDestroy(p0)")
private external fun wasmLibcUnixPthreadMutexattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadMutexattrSettype(p0, p1)")
private external fun wasmLibcUnixPthreadMutexattrSettype(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadCondInit(p0, p1)")
private external fun wasmLibcUnixPthreadCondInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadCondWait(p0, p1)")
private external fun wasmLibcUnixPthreadCondWait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixPthreadCondTimedwait(p0, p1, p2)")
private external fun wasmLibcUnixPthreadCondTimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadCondSignal(p0)")
private external fun wasmLibcUnixPthreadCondSignal(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadCondBroadcast(p0)")
private external fun wasmLibcUnixPthreadCondBroadcast(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadCondDestroy(p0)")
private external fun wasmLibcUnixPthreadCondDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadCondattrInit(p0)")
private external fun wasmLibcUnixPthreadCondattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadCondattrDestroy(p0)")
private external fun wasmLibcUnixPthreadCondattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixPthreadRwlockInit(p0, p1)")
private external fun wasmLibcUnixPthreadRwlockInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockDestroy(p0)")
private external fun wasmLibcUnixPthreadRwlockDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockRdlock(p0)")
private external fun wasmLibcUnixPthreadRwlockRdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockTryrdlock(p0)")
private external fun wasmLibcUnixPthreadRwlockTryrdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockWrlock(p0)")
private external fun wasmLibcUnixPthreadRwlockWrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockTrywrlock(p0)")
private external fun wasmLibcUnixPthreadRwlockTrywrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockUnlock(p0)")
private external fun wasmLibcUnixPthreadRwlockUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockattrInit(p0)")
private external fun wasmLibcUnixPthreadRwlockattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixPthreadRwlockattrDestroy(p0)")
private external fun wasmLibcUnixPthreadRwlockattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixGetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixGetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixRaise(p0)")
private external fun wasmLibcUnixRaise(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixUtimes(p0, p1)")
private external fun wasmLibcUnixUtimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixDlopen(p0, p1)")
private external fun wasmLibcUnixDlopen(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon) => addon.libcUnixDlerror()")
private external fun wasmLibcUnixDlerror(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixDlsym(p0, p1)")
private external fun wasmLibcUnixDlsym(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixDlclose(p0)")
private external fun wasmLibcUnixDlclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixGetaddrinfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixGetaddrinfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixFreeaddrinfo(p0)")
private external fun wasmLibcUnixFreeaddrinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixHstrerror(p0)")
private external fun wasmLibcUnixHstrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixGaiStrerror(p0)")
private external fun wasmLibcUnixGaiStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcUnixResInit()")
private external fun wasmLibcUnixResInit(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixGmtimeR(p0, p1)")
private external fun wasmLibcUnixGmtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLocaltimeR(p0, p1)")
private external fun wasmLibcUnixLocaltimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixMktime(p0)")
private external fun wasmLibcUnixMktime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixTime(p0)")
private external fun wasmLibcUnixTime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixGmtime(p0)")
private external fun wasmLibcUnixGmtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLocaltime(p0)")
private external fun wasmLibcUnixLocaltime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixDifftime(p0, p1)")
private external fun wasmLibcUnixDifftime(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0) => addon.libcUnixTimegm(p0)")
private external fun wasmLibcUnixTimegm(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixMknod(p0, p1, p2)")
private external fun wasmLibcUnixMknod(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixGethostname(p0, p1)")
private external fun wasmLibcUnixGethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixEndservent()")
private external fun wasmLibcUnixEndservent(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixGetservbyname(p0, p1)")
private external fun wasmLibcUnixGetservbyname(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixGetservbyport(p0, p1)")
private external fun wasmLibcUnixGetservbyport(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon) => addon.libcUnixGetservent()")
private external fun wasmLibcUnixGetservent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSetservent(p0)")
private external fun wasmLibcUnixSetservent(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcUnixGetprotobyname(p0)")
private external fun wasmLibcUnixGetprotobyname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixGetprotobynumber(p0)")
private external fun wasmLibcUnixGetprotobynumber(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixChroot(p0)")
private external fun wasmLibcUnixChroot(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixUsleep(p0)")
private external fun wasmLibcUnixUsleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRecv(p0, p1, p2, p3)")
private external fun wasmLibcUnixRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0) => addon.libcUnixPutenv(p0)")
private external fun wasmLibcUnixPutenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixPoll(p0, p1, p2)")
private external fun wasmLibcUnixPoll(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSelect(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSelect(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSetlocale(p0, p1)")
private external fun wasmLibcUnixSetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon) => addon.libcUnixLocaleconv()")
private external fun wasmLibcUnixLocaleconv(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSemWait(p0)")
private external fun wasmLibcUnixSemWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSemTrywait(p0)")
private external fun wasmLibcUnixSemTrywait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSemPost(p0)")
private external fun wasmLibcUnixSemPost(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixStatvfs(p0, p1)")
private external fun wasmLibcUnixStatvfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFstatvfs(p0, p1)")
private external fun wasmLibcUnixFstatvfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSigemptyset(p0)")
private external fun wasmLibcUnixSigemptyset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSigaddset(p0, p1)")
private external fun wasmLibcUnixSigaddset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSigfillset(p0)")
private external fun wasmLibcUnixSigfillset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSigdelset(p0, p1)")
private external fun wasmLibcUnixSigdelset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSigismember(p0, p1)")
private external fun wasmLibcUnixSigismember(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSigprocmask(p0, p1, p2)")
private external fun wasmLibcUnixSigprocmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixSigpending(p0)")
private external fun wasmLibcUnixSigpending(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSysconf(p0)")
private external fun wasmLibcUnixSysconf(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixMkfifo(p0, p1)")
private external fun wasmLibcUnixMkfifo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixFseeko(p0, p1, p2)")
private external fun wasmLibcUnixFseeko(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixFtello(p0)")
private external fun wasmLibcUnixFtello(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixTcdrain(p0)")
private external fun wasmLibcUnixTcdrain(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCfgetispeed(p0)")
private external fun wasmLibcUnixCfgetispeed(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCfgetospeed(p0)")
private external fun wasmLibcUnixCfgetospeed(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCfsetispeed(p0, p1)")
private external fun wasmLibcUnixCfsetispeed(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCfsetospeed(p0, p1)")
private external fun wasmLibcUnixCfsetospeed(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixTcgetattr(p0, p1)")
private external fun wasmLibcUnixTcgetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixTcsetattr(p0, p1, p2)")
private external fun wasmLibcUnixTcsetattr(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixTcflow(p0, p1)")
private external fun wasmLibcUnixTcflow(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixTcflush(p0, p1)")
private external fun wasmLibcUnixTcflush(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixTcgetsid(p0)")
private external fun wasmLibcUnixTcgetsid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixTcsendbreak(p0, p1)")
private external fun wasmLibcUnixTcsendbreak(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixMkstemp(p0)")
private external fun wasmLibcUnixMkstemp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixMkdtemp(p0)")
private external fun wasmLibcUnixMkdtemp(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixTmpnam(p0)")
private external fun wasmLibcUnixTmpnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixOpenlog(p0, p1, p2)")
private external fun wasmLibcUnixOpenlog(addon: JsAny?, p0: String, p1: Int, p2: Int)

@JsFun("(addon) => addon.libcUnixCloselog()")
private external fun wasmLibcUnixCloselog(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixSetlogmask(p0)")
private external fun wasmLibcUnixSetlogmask(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixSyslog(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixSyslog(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String)

@JsFun("(addon, p0) => addon.libcUnixNice(p0)")
private external fun wasmLibcUnixNice(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixGrantpt(p0)")
private external fun wasmLibcUnixGrantpt(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixPosixOpenpt(p0)")
private external fun wasmLibcUnixPosixOpenpt(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixPtsname(p0)")
private external fun wasmLibcUnixPtsname(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixUnlockpt(p0)")
private external fun wasmLibcUnixUnlockpt(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixStrcasestr(p0, p1)")
private external fun wasmLibcUnixStrcasestr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixGetline(p0, p1, p2)")
private external fun wasmLibcUnixGetline(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLockf(p0, p1, p2)")
private external fun wasmLibcUnixLockf(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAdjtime(p0, p1)")
private external fun wasmLibcUnixAdjtime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixStpncpy(p0, p1, p2)")
private external fun wasmLibcUnixStpncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSigqueue(p0, p1, p2)")
private external fun wasmLibcUnixSigqueue(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixConfstr(p0, p1, p2)")
private external fun wasmLibcUnixConfstr(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixDladdr(p0, p1)")
private external fun wasmLibcUnixDladdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixFlock(p0, p1)")
private external fun wasmLibcUnixFlock(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixOpenWmemstream(p0, p1)")
private external fun wasmLibcUnixOpenWmemstream(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixGetsid(p0)")
private external fun wasmLibcUnixGetsid(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcUnixPause()")
private external fun wasmLibcUnixPause(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixMkdirat(p0, p1, p2)")
private external fun wasmLibcUnixMkdirat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixOpenat(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixOpenat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0) => addon.libcUnixFdopendir(p0)")
private external fun wasmLibcUnixFdopendir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixReaddirR(p0, p1, p2)")
private external fun wasmLibcUnixReaddirR(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixReadlinkat(p0, p1, p2, p3)")
private external fun wasmLibcUnixReadlinkat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixFmemopen(p0, p1, p2)")
private external fun wasmLibcUnixFmemopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixOpenMemstream(p0, p1)")
private external fun wasmLibcUnixOpenMemstream(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixAtexit(p0)")
private external fun wasmLibcUnixAtexit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSigaction(p0, p1, p2)")
private external fun wasmLibcUnixSigaction(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixReadlink(p0, p1, p2)")
private external fun wasmLibcUnixReadlink(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixPselect(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixPselect(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixCfmakeraw(p0)")
private external fun wasmLibcUnixCfmakeraw(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixCfsetspeed(p0, p1)")
private external fun wasmLibcUnixCfsetspeed(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixFnmatch(p0, p1, p2)")
private external fun wasmLibcUnixFnmatch(addon: JsAny?, p0: String, p1: String, p2: Int): Int

public actual val IN6ADDR_LOOPBACK: In6Addr
    get() = In6Addr.typeLayout().readNative(wasmLibcUnixGetIN6ADDRLOOPBACK(unixNapiAddon).toLong())

public actual val IN6ADDR_ANY: In6Addr
    get() = In6Addr.typeLayout().readNative(wasmLibcUnixGetIN6ADDRANY(unixNapiAddon).toLong())

public actual fun isalnum(c: CInt): CInt =
    wasmLibcUnixIsalnum(unixNapiAddon, c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcUnixIsalpha(unixNapiAddon, c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    wasmLibcUnixIscntrl(unixNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcUnixIsdigit(unixNapiAddon, c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    wasmLibcUnixIsgraph(unixNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcUnixIslower(unixNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcUnixIsprint(unixNapiAddon, c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    wasmLibcUnixIspunct(unixNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcUnixIsspace(unixNapiAddon, c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    wasmLibcUnixIsupper(unixNapiAddon, c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    wasmLibcUnixIsxdigit(unixNapiAddon, c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    wasmLibcUnixIsblank(unixNapiAddon, c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    wasmLibcUnixTolower(unixNapiAddon, c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    wasmLibcUnixToupper(unixNapiAddon, c.toInt()).toCInt()

public actual fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?) {
    wasmLibcUnixQsort(unixNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString())
}

public actual fun bsearch(key: ConstPtr, base: ConstPtr, num: SizeT, size: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasmLibcUnixBsearch(unixNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString()).toLong())

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixFopen(unixNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixFreopen(unixNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()).toLong())

public actual fun fflush(file: MutPtr): CInt =
    wasmLibcUnixFflush(unixNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    wasmLibcUnixFclose(unixNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    wasmLibcUnixRemove(unixNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasmLibcUnixRename(unixNapiAddon, oldname.rawAddress.toString(), newname.rawAddress.toString()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(wasmLibcUnixTmpfile(unixNapiAddon).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasmLibcUnixSetvbuf(unixNapiAddon, stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasmLibcUnixSetbuf(unixNapiAddon, stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    wasmLibcUnixGetchar(unixNapiAddon).toCInt()

public actual fun putchar(c: CInt): CInt =
    wasmLibcUnixPutchar(unixNapiAddon, c.toInt()).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    wasmLibcUnixFgetc(unixNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixFgets(unixNapiAddon, buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasmLibcUnixFputc(unixNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasmLibcUnixFputs(unixNapiAddon, s.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    wasmLibcUnixPuts(unixNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasmLibcUnixUngetc(unixNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcUnixFread(unixNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcUnixFwrite(unixNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasmLibcUnixFseek(unixNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    wasmLibcUnixFtell(unixNapiAddon, stream.rawAddress.toString()).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    wasmLibcUnixRewind(unixNapiAddon, stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasmLibcUnixFgetpos(unixNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasmLibcUnixFsetpos(unixNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    wasmLibcUnixFeof(unixNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    wasmLibcUnixFerror(unixNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun clearerr(stream: MutPtr) {
    wasmLibcUnixClearerr(unixNapiAddon, stream.rawAddress.toString())
}

public actual fun perror(s: ConstPtr) {
    wasmLibcUnixPerror(unixNapiAddon, s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    wasmLibcUnixAtof(unixNapiAddon, s.rawAddress.toString()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    wasmLibcUnixAtoi(unixNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    wasmLibcUnixAtol(unixNapiAddon, s.rawAddress.toString()).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    wasmLibcUnixAtoll(unixNapiAddon, s.rawAddress.toString()).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasmLibcUnixStrtod(unixNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasmLibcUnixStrtof(unixNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasmLibcUnixStrtol(unixNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasmLibcUnixStrtoll(unixNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasmLibcUnixStrtoul(unixNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasmLibcUnixStrtoull(unixNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixCalloc(unixNapiAddon, nobj.toLong().toString(), size.toLong().toString()).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixMalloc(unixNapiAddon, size.toLong().toString()).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixRealloc(unixNapiAddon, p.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun free(p: MutPtr) {
    wasmLibcUnixFree(unixNapiAddon, p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    wasmLibcUnixAbort(unixNapiAddon)
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    wasmLibcUnixExit(unixNapiAddon, status.toInt())
    kmAbort()
}

public actual fun system(s: ConstPtr): CInt =
    wasmLibcUnixSystem(unixNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixGetenv(unixNapiAddon, s.rawAddress.toString()).toLong())

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStrcpy(unixNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixStrncpy(unixNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun stpcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStpcpy(unixNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStrcat(unixNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixStrncat(unixNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcUnixStrcmp(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcUnixStrncmp(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcUnixStrcoll(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcUnixStrchr(unixNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcUnixStrrchr(unixNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcUnixStrspn(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcUnixStrcspn(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStrdup(unixNapiAddon, cs.rawAddress.toString()).toLong())

public actual fun strndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixStrndup(unixNapiAddon, cs.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStrpbrk(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStrstr(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasmLibcUnixStrcasecmp(unixNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString()).toCInt()

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasmLibcUnixStrncasecmp(unixNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    wasmLibcUnixStrlen(unixNapiAddon, cs.rawAddress.toString()).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasmLibcUnixStrnlen(unixNapiAddon, cs.rawAddress.toString(), maxlen.toLong().toString()).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasmLibcUnixStrerror(unixNapiAddon, n.toInt()).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStrtok(unixNapiAddon, s.rawAddress.toString(), t.rawAddress.toString()).toLong())

public actual fun strtokR(s: MutPtr, t: ConstPtr, p: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixStrtokR(unixNapiAddon, s.rawAddress.toString(), t.rawAddress.toString(), p.rawAddress.toString()).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasmLibcUnixStrxfrm(unixNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun strsignal(sig: CInt): MutPtr =
    MutPtr(wasmLibcUnixStrsignal(unixNapiAddon, sig.toInt()).toLong())

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasmLibcUnixWcslen(unixNapiAddon, buf.rawAddress.toString()).toULong().toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasmLibcUnixWcstombs(unixNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixMemchr(unixNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixWmemchr(unixNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcUnixMemcmp(unixNapiAddon, cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixMemcpy(unixNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixMemmove(unixNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixMemset(unixNapiAddon, dest.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixMemccpy(unixNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun getpwnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixGetpwnam(unixNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getpwuid(uid: UidT): MutPtr =
    MutPtr(wasmLibcUnixGetpwuid(unixNapiAddon, uid.toInt()).toLong())

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixFprintf(unixNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixPrintf(unixNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixSnprintf(unixNapiAddon, s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixSprintf(unixNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixFscanf(unixNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixScanf(unixNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixSscanf(unixNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getcharUnlocked(): CInt =
    wasmLibcUnixGetcharUnlocked(unixNapiAddon).toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    wasmLibcUnixPutcharUnlocked(unixNapiAddon, c.toInt()).toCInt()

public actual fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    wasmLibcUnixSocket(unixNapiAddon, domain.toInt(), ty.toInt(), protocol.toInt()).toCInt()

public actual fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    wasmLibcUnixConnect(unixNapiAddon, socket.toInt(), address.rawAddress.toString(), len.toInt()).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    wasmLibcUnixListen(unixNapiAddon, socket.toInt(), backlog.toInt()).toCInt()

public actual fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasmLibcUnixAccept(unixNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()).toCInt()

public actual fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasmLibcUnixGetpeername(unixNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()).toCInt()

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasmLibcUnixGetsockname(unixNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()).toCInt()

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    wasmLibcUnixSetsockopt(unixNapiAddon, socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toString(), optionLen.toInt()).toCInt()

public actual fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    wasmLibcUnixSocketpair(unixNapiAddon, domain.toInt(), type.toInt(), protocol.toInt(), socketVector.rawAddress.toString()).toCInt()

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    wasmLibcUnixSendto(unixNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.toInt()).toLong().toIsize()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    wasmLibcUnixShutdown(unixNapiAddon, socket.toInt(), how.toInt()).toCInt()

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixChmod(unixNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    wasmLibcUnixFchmod(unixNapiAddon, fd.toInt(), mode.toInt()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcUnixFstat(unixNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixMkdir(unixNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixStat(unixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun pclose(stream: MutPtr): CInt =
    wasmLibcUnixPclose(unixNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixFdopen(unixNapiAddon, fd.toInt(), mode.rawAddress.toString()).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    wasmLibcUnixFileno(unixNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixOpen(unixNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixCreat(unixNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixFcntl(unixNapiAddon, fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixOpendir(unixNapiAddon, dirname.rawAddress.toString()).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixReaddir(unixNapiAddon, dirp.rawAddress.toString()).toLong())

public actual fun closedir(dirp: MutPtr): CInt =
    wasmLibcUnixClosedir(unixNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    wasmLibcUnixRewinddir(unixNapiAddon, dirp.rawAddress.toString())
}

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    wasmLibcUnixFchmodat(unixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    wasmLibcUnixFchown(unixNapiAddon, fd.toInt(), owner.toInt(), group.toInt()).toCInt()

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    wasmLibcUnixFchownat(unixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), owner.toInt(), group.toInt(), flags.toInt()).toCInt()

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasmLibcUnixFstatat(unixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixLinkat(unixNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasmLibcUnixRenameat(unixNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasmLibcUnixSymlinkat(unixNapiAddon, target.rawAddress.toString(), newdirfd.toInt(), linkpath.rawAddress.toString()).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixUnlinkat(unixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasmLibcUnixAccess(unixNapiAddon, path.rawAddress.toString(), amode.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    wasmLibcUnixAlarm(unixNapiAddon, seconds.toInt()).toCUint()

public actual fun chdir(dir: ConstPtr): CInt =
    wasmLibcUnixChdir(unixNapiAddon, dir.rawAddress.toString()).toCInt()

public actual fun fchdir(dirfd: CInt): CInt =
    wasmLibcUnixFchdir(unixNapiAddon, dirfd.toInt()).toCInt()

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasmLibcUnixChown(unixNapiAddon, path.rawAddress.toString(), uid.toInt(), gid.toInt()).toCInt()

public actual fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasmLibcUnixLchown(unixNapiAddon, path.rawAddress.toString(), uid.toInt(), gid.toInt()).toCInt()

public actual fun close(fd: CInt): CInt =
    wasmLibcUnixClose(unixNapiAddon, fd.toInt()).toCInt()

public actual fun dup(fd: CInt): CInt =
    wasmLibcUnixDup(unixNapiAddon, fd.toInt()).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasmLibcUnixDup2(unixNapiAddon, src.toInt(), dst.toInt()).toCInt()

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixExecl(unixNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixExecle(unixNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixExeclp(unixNapiAddon, file.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun execv(prog: ConstPtr, argv: ConstPtr): CInt =
    wasmLibcUnixExecv(unixNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString()).toCInt()

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixExecve(unixNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    wasmLibcUnixExecvp(unixNapiAddon, c.rawAddress.toString(), argv.rawAddress.toString()).toCInt()

public actual fun fork(): PidT =
    wasmLibcUnixFork(unixNapiAddon)

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasmLibcUnixFpathconf(unixNapiAddon, filedes.toInt(), name.toInt()).toLong().toCLong()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixGetcwd(unixNapiAddon, buf.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun getegid(): GidT =
    wasmLibcUnixGetegid(unixNapiAddon).toUInt()

public actual fun geteuid(): UidT =
    wasmLibcUnixGeteuid(unixNapiAddon).toUInt()

public actual fun getgid(): GidT =
    wasmLibcUnixGetgid(unixNapiAddon).toUInt()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    wasmLibcUnixGetgroups(unixNapiAddon, ngroupsMax.toInt(), groups.rawAddress.toString()).toCInt()

public actual fun getlogin(): MutPtr =
    MutPtr(wasmLibcUnixGetlogin(unixNapiAddon).toLong())

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasmLibcUnixGetopt(unixNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstr.rawAddress.toString()).toCInt()

public actual fun getpgid(pid: PidT): PidT =
    wasmLibcUnixGetpgid(unixNapiAddon, pid)

public actual fun getpgrp(): PidT =
    wasmLibcUnixGetpgrp(unixNapiAddon)

public actual fun getpid(): PidT =
    wasmLibcUnixGetpid(unixNapiAddon)

public actual fun getppid(): PidT =
    wasmLibcUnixGetppid(unixNapiAddon)

public actual fun getuid(): UidT =
    wasmLibcUnixGetuid(unixNapiAddon).toUInt()

public actual fun isatty(fd: CInt): CInt =
    wasmLibcUnixIsatty(unixNapiAddon, fd.toInt()).toCInt()

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasmLibcUnixLink(unixNapiAddon, src.rawAddress.toString(), dst.rawAddress.toString()).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasmLibcUnixLseek(unixNapiAddon, fd.toInt(), offset.toString(), whence.toInt()).toLong()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasmLibcUnixPathconf(unixNapiAddon, path.rawAddress.toString(), name.toInt()).toLong().toCLong()

public actual fun pipe(fds: MutPtr): CInt =
    wasmLibcUnixPipe(unixNapiAddon, fds.rawAddress.toString()).toCInt()

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasmLibcUnixPosixMemalign(unixNapiAddon, memptr.rawAddress.toString(), align.toLong().toString(), size.toLong().toString()).toCInt()

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixAlignedAlloc(unixNapiAddon, alignment.toLong().toString(), size.toLong().toString()).toLong())

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasmLibcUnixRead(unixNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun rmdir(path: ConstPtr): CInt =
    wasmLibcUnixRmdir(unixNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun seteuid(uid: UidT): CInt =
    wasmLibcUnixSeteuid(unixNapiAddon, uid.toInt()).toCInt()

public actual fun setegid(gid: GidT): CInt =
    wasmLibcUnixSetegid(unixNapiAddon, gid.toInt()).toCInt()

public actual fun setgid(gid: GidT): CInt =
    wasmLibcUnixSetgid(unixNapiAddon, gid.toInt()).toCInt()

public actual fun setpgid(pid: PidT, pgid: PidT): CInt =
    wasmLibcUnixSetpgid(unixNapiAddon, pid, pgid).toCInt()

public actual fun setsid(): PidT =
    wasmLibcUnixSetsid(unixNapiAddon)

public actual fun setuid(uid: UidT): CInt =
    wasmLibcUnixSetuid(unixNapiAddon, uid.toInt()).toCInt()

public actual fun setreuid(ruid: UidT, euid: UidT): CInt =
    wasmLibcUnixSetreuid(unixNapiAddon, ruid.toInt(), euid.toInt()).toCInt()

public actual fun setregid(rgid: GidT, egid: GidT): CInt =
    wasmLibcUnixSetregid(unixNapiAddon, rgid.toInt(), egid.toInt()).toCInt()

public actual fun sleep(secs: CUint): CUint =
    wasmLibcUnixSleep(unixNapiAddon, secs.toInt()).toCUint()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixNanosleep(unixNapiAddon, rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun tcgetpgrp(fd: CInt): PidT =
    wasmLibcUnixTcgetpgrp(unixNapiAddon, fd.toInt())

public actual fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    wasmLibcUnixTcsetpgrp(unixNapiAddon, fd.toInt(), pgrp).toCInt()

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(wasmLibcUnixTtyname(unixNapiAddon, fd.toInt()).toLong())

public actual fun ttynameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixTtynameR(unixNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun unlink(c: ConstPtr): CInt =
    wasmLibcUnixUnlink(unixNapiAddon, c.rawAddress.toString()).toCInt()

public actual fun wait(status: MutPtr): PidT =
    wasmLibcUnixWait(unixNapiAddon, status.rawAddress.toString())

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    wasmLibcUnixWaitpid(unixNapiAddon, pid, status.rawAddress.toString(), options.toInt())

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasmLibcUnixWrite(unixNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    wasmLibcUnixPread(unixNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    wasmLibcUnixPwrite(unixNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun umask(mask: ModeT): ModeT =
    wasmLibcUnixUmask(unixNapiAddon, mask.toInt()).toUInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    wasmLibcUnixUtime(unixNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    wasmLibcUnixKill(unixNapiAddon, pid, sig.toInt()).toCInt()

public actual fun killpg(pgrp: PidT, sig: CInt): CInt =
    wasmLibcUnixKillpg(unixNapiAddon, pgrp, sig.toInt()).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixMlock(unixNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixMunlock(unixNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    wasmLibcUnixMlockall(unixNapiAddon, flags.toInt()).toCInt()

public actual fun munlockall(): CInt =
    wasmLibcUnixMunlockall(unixNapiAddon).toCInt()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasmLibcUnixMmap(unixNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasmLibcUnixMunmap(unixNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun ifNametoindex(ifname: ConstPtr): CUint =
    wasmLibcUnixIfNametoindex(unixNapiAddon, ifname.rawAddress.toString()).toCUint()

public actual fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixIfIndextoname(unixNapiAddon, ifindex.toInt(), ifname.rawAddress.toString()).toLong())

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixLstat(unixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fsync(fd: CInt): CInt =
    wasmLibcUnixFsync(unixNapiAddon, fd.toInt()).toCInt()

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    wasmLibcUnixSetenv(unixNapiAddon, name.rawAddress.toString(), value.rawAddress.toString(), overwrite.toInt()).toCInt()

public actual fun unsetenv(name: ConstPtr): CInt =
    wasmLibcUnixUnsetenv(unixNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasmLibcUnixSymlink(unixNapiAddon, path1.rawAddress.toString(), path2.rawAddress.toString()).toCInt()

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    wasmLibcUnixTruncate(unixNapiAddon, path.rawAddress.toString(), length.toString()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasmLibcUnixFtruncate(unixNapiAddon, fd.toInt(), length.toString()).toCInt()

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasmLibcUnixSignal(unixNapiAddon, signum.toInt(), handler.toLong().toString()).toULong().toUsize()

public actual fun getrusage(resource: CInt, usage: MutPtr): CInt =
    wasmLibcUnixGetrusage(unixNapiAddon, resource.toInt(), usage.rawAddress.toString()).toCInt()

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixRealpath(unixNapiAddon, pathname.rawAddress.toString(), resolved.rawAddress.toString()).toLong())

public actual fun times(buf: MutPtr): ClockT =
    wasmLibcUnixTimes(unixNapiAddon, buf.rawAddress.toString()).toLong()

public actual fun pthreadSelf(): PthreadT =
    wasmLibcUnixPthreadSelf(unixNapiAddon).toULong().toCUlong()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasmLibcUnixPthreadEqual(unixNapiAddon, t1.toLong().toString(), t2.toLong().toString()).toCInt()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasmLibcUnixPthreadJoin(unixNapiAddon, native.toLong().toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasmLibcUnixPthreadExit(unixNapiAddon, value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasmLibcUnixPthreadAttrInit(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixPthreadAttrDestroy(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixPthreadAttrGetstacksize(unixNapiAddon, attr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasmLibcUnixPthreadAttrSetstacksize(unixNapiAddon, attr.rawAddress.toString(), stackSize.toLong().toString()).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasmLibcUnixPthreadAttrSetdetachstate(unixNapiAddon, attr.rawAddress.toString(), state.toInt()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasmLibcUnixPthreadDetach(unixNapiAddon, thread.toLong().toString()).toCInt()

public actual fun schedYield(): CInt =
    wasmLibcUnixSchedYield(unixNapiAddon).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasmLibcUnixPthreadKeyCreate(unixNapiAddon, key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasmLibcUnixPthreadKeyDelete(unixNapiAddon, key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasmLibcUnixPthreadGetspecific(unixNapiAddon, key.toInt()).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasmLibcUnixPthreadSetspecific(unixNapiAddon, key.toInt(), value.rawAddress.toString()).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasmLibcUnixPthreadMutexInit(unixNapiAddon, lock.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasmLibcUnixPthreadMutexDestroy(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadMutexLock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadMutexTrylock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadMutexUnlock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasmLibcUnixPthreadMutexattrInit(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixPthreadMutexattrDestroy(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasmLibcUnixPthreadMutexattrSettype(unixNapiAddon, attr.rawAddress.toString(), type.toInt()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasmLibcUnixPthreadCondInit(unixNapiAddon, cond.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasmLibcUnixPthreadCondWait(unixNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString()).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixPthreadCondTimedwait(unixNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasmLibcUnixPthreadCondSignal(unixNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasmLibcUnixPthreadCondBroadcast(unixNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasmLibcUnixPthreadCondDestroy(unixNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasmLibcUnixPthreadCondattrInit(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixPthreadCondattrDestroy(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasmLibcUnixPthreadRwlockInit(unixNapiAddon, lock.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockDestroy(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockRdlock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockTryrdlock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockWrlock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockTrywrlock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockUnlock(unixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockattrInit(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixPthreadRwlockattrDestroy(unixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasmLibcUnixGetsockopt(unixNapiAddon, sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()).toCInt()

public actual fun raise(signum: CInt): CInt =
    wasmLibcUnixRaise(unixNapiAddon, signum.toInt()).toCInt()

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixUtimes(unixNapiAddon, filename.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasmLibcUnixDlopen(unixNapiAddon, filename.rawAddress.toString(), flag.toInt()).toLong())

public actual fun dlerror(): MutPtr =
    MutPtr(wasmLibcUnixDlerror(unixNapiAddon).toLong())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixDlsym(unixNapiAddon, handle.rawAddress.toString(), symbol.rawAddress.toString()).toLong())

public actual fun dlclose(handle: MutPtr): CInt =
    wasmLibcUnixDlclose(unixNapiAddon, handle.rawAddress.toString()).toCInt()

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    wasmLibcUnixGetaddrinfo(unixNapiAddon, node.rawAddress.toString(), service.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString()).toCInt()

public actual fun freeaddrinfo(res: MutPtr) {
    wasmLibcUnixFreeaddrinfo(unixNapiAddon, res.rawAddress.toString())
}

public actual fun hstrerror(errcode: CInt): ConstPtr =
    ConstPtr(wasmLibcUnixHstrerror(unixNapiAddon, errcode.toInt()).toLong())

public actual fun gaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr(wasmLibcUnixGaiStrerror(unixNapiAddon, errcode.toInt()).toLong())

public actual fun resInit(): CInt =
    wasmLibcUnixResInit(unixNapiAddon).toCInt()

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixGmtimeR(unixNapiAddon, timeP.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLocaltimeR(unixNapiAddon, timeP.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun mktime(tm: MutPtr): TimeT =
    wasmLibcUnixMktime(unixNapiAddon, tm.rawAddress.toString()).toLong()

public actual fun time(time: MutPtr): TimeT =
    wasmLibcUnixTime(unixNapiAddon, time.rawAddress.toString()).toLong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixGmtime(unixNapiAddon, timeP.rawAddress.toString()).toLong())

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLocaltime(unixNapiAddon, timeP.rawAddress.toString()).toLong())

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    wasmLibcUnixDifftime(unixNapiAddon, time1.toString(), time0.toString()).toCDouble()

public actual fun timegm(tm: MutPtr): TimeT =
    wasmLibcUnixTimegm(unixNapiAddon, tm.rawAddress.toString()).toLong()

public actual fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixMknod(unixNapiAddon, pathname.rawAddress.toString(), mode.toInt(), dev).toCInt()

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixGethostname(unixNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun endservent() {
    wasmLibcUnixEndservent(unixNapiAddon)
}

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixGetservbyname(unixNapiAddon, name.rawAddress.toString(), proto.rawAddress.toString()).toLong())

public actual fun getservbyport(port: CInt, proto: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixGetservbyport(unixNapiAddon, port.toInt(), proto.rawAddress.toString()).toLong())

public actual fun getservent(): MutPtr =
    MutPtr(wasmLibcUnixGetservent(unixNapiAddon).toLong())

public actual fun setservent(stayopen: CInt) {
    wasmLibcUnixSetservent(unixNapiAddon, stayopen.toInt())
}

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixGetprotobyname(unixNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(wasmLibcUnixGetprotobynumber(unixNapiAddon, proto.toInt()).toLong())

public actual fun chroot(name: ConstPtr): CInt =
    wasmLibcUnixChroot(unixNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun usleep(secs: CUint): CInt =
    wasmLibcUnixUsleep(unixNapiAddon, secs.toInt()).toCInt()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasmLibcUnixSend(unixNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    wasmLibcUnixRecv(unixNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun putenv(string: MutPtr): CInt =
    wasmLibcUnixPutenv(unixNapiAddon, string.rawAddress.toString()).toCInt()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasmLibcUnixPoll(unixNapiAddon, fds.rawAddress.toString(), nfds.toLong().toString(), timeout.toInt()).toCInt()

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    wasmLibcUnixSelect(unixNapiAddon, nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSetlocale(unixNapiAddon, category.toInt(), locale.rawAddress.toString()).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr(wasmLibcUnixLocaleconv(unixNapiAddon).toLong())

public actual fun semWait(sem: MutPtr): CInt =
    wasmLibcUnixSemWait(unixNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semTrywait(sem: MutPtr): CInt =
    wasmLibcUnixSemTrywait(unixNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semPost(sem: MutPtr): CInt =
    wasmLibcUnixSemPost(unixNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun statvfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixStatvfs(unixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatvfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixFstatvfs(unixNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun sigemptyset(set: MutPtr): CInt =
    wasmLibcUnixSigemptyset(unixNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasmLibcUnixSigaddset(unixNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    wasmLibcUnixSigfillset(unixNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasmLibcUnixSigdelset(unixNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasmLibcUnixSigismember(unixNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixSigprocmask(unixNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    wasmLibcUnixSigpending(unixNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sysconf(name: CInt): CLong =
    wasmLibcUnixSysconf(unixNapiAddon, name.toInt()).toLong().toCLong()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixMkfifo(unixNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasmLibcUnixFseeko(unixNapiAddon, stream.rawAddress.toString(), offset.toString(), whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    wasmLibcUnixFtello(unixNapiAddon, stream.rawAddress.toString()).toLong()

public actual fun tcdrain(fd: CInt): CInt =
    wasmLibcUnixTcdrain(unixNapiAddon, fd.toInt()).toCInt()

public actual fun cfgetispeed(termios: ConstPtr): SpeedT =
    wasmLibcUnixCfgetispeed(unixNapiAddon, termios.rawAddress.toString()).toULong().toCUlong()

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    wasmLibcUnixCfgetospeed(unixNapiAddon, termios.rawAddress.toString()).toULong().toCUlong()

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcUnixCfsetispeed(unixNapiAddon, termios.rawAddress.toString(), speed.toLong().toString()).toCInt()

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcUnixCfsetospeed(unixNapiAddon, termios.rawAddress.toString(), speed.toLong().toString()).toCInt()

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    wasmLibcUnixTcgetattr(unixNapiAddon, fd.toInt(), termios.rawAddress.toString()).toCInt()

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    wasmLibcUnixTcsetattr(unixNapiAddon, fd.toInt(), optionalActions.toInt(), termios.rawAddress.toString()).toCInt()

public actual fun tcflow(fd: CInt, action: CInt): CInt =
    wasmLibcUnixTcflow(unixNapiAddon, fd.toInt(), action.toInt()).toCInt()

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    wasmLibcUnixTcflush(unixNapiAddon, fd.toInt(), action.toInt()).toCInt()

public actual fun tcgetsid(fd: CInt): PidT =
    wasmLibcUnixTcgetsid(unixNapiAddon, fd.toInt())

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    wasmLibcUnixTcsendbreak(unixNapiAddon, fd.toInt(), duration.toInt()).toCInt()

public actual fun mkstemp(template: MutPtr): CInt =
    wasmLibcUnixMkstemp(unixNapiAddon, template.rawAddress.toString()).toCInt()

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixMkdtemp(unixNapiAddon, template.rawAddress.toString()).toLong())

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixTmpnam(unixNapiAddon, ptr.rawAddress.toString()).toLong())

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    wasmLibcUnixOpenlog(unixNapiAddon, ident.rawAddress.toString(), logopt.toInt(), facility.toInt())
}

public actual fun closelog() {
    wasmLibcUnixCloselog(unixNapiAddon)
}

public actual fun setlogmask(maskpri: CInt): CInt =
    wasmLibcUnixSetlogmask(unixNapiAddon, maskpri.toInt()).toCInt()

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcUnixSyslog(unixNapiAddon, priority.toInt(), message.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun nice(incr: CInt): CInt =
    wasmLibcUnixNice(unixNapiAddon, incr.toInt()).toCInt()

public actual fun grantpt(fd: CInt): CInt =
    wasmLibcUnixGrantpt(unixNapiAddon, fd.toInt()).toCInt()

public actual fun posixOpenpt(flags: CInt): CInt =
    wasmLibcUnixPosixOpenpt(unixNapiAddon, flags.toInt()).toCInt()

public actual fun ptsname(fd: CInt): MutPtr =
    MutPtr(wasmLibcUnixPtsname(unixNapiAddon, fd.toInt()).toLong())

public actual fun unlockpt(fd: CInt): CInt =
    wasmLibcUnixUnlockpt(unixNapiAddon, fd.toInt()).toCInt()

public actual fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixStrcasestr(unixNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    wasmLibcUnixGetline(unixNapiAddon, lineptr.rawAddress.toString(), n.rawAddress.toString(), stream.rawAddress.toString()).toLong().toIsize()

public actual fun lockf(fd: CInt, cmd: CInt, len: OffT): CInt =
    wasmLibcUnixLockf(unixNapiAddon, fd.toInt(), cmd.toInt(), len.toString()).toCInt()

public actual fun adjtime(delta: ConstPtr, olddelta: MutPtr): CInt =
    wasmLibcUnixAdjtime(unixNapiAddon, delta.rawAddress.toString(), olddelta.rawAddress.toString()).toCInt()

public actual fun stpncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixStpncpy(unixNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun sigqueue(pid: PidT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.TYPE_LAYOUT
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasmLibcUnixSigqueue(unixNapiAddon, pid, sig.toInt(), valueAddr.toString()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    wasmLibcUnixConfstr(unixNapiAddon, name.toInt(), buf.rawAddress.toString(), len.toLong().toString()).toULong().toUsize()

public actual fun dladdr(addr: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixDladdr(unixNapiAddon, addr.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun flock(fd: CInt, operation: CInt): CInt =
    wasmLibcUnixFlock(unixNapiAddon, fd.toInt(), operation.toInt()).toCInt()

public actual fun openWmemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixOpenWmemstream(unixNapiAddon, ptr.rawAddress.toString(), sizeloc.rawAddress.toString()).toLong())

public actual fun getsid(pid: PidT): PidT =
    wasmLibcUnixGetsid(unixNapiAddon, pid)

public actual fun pause(): CInt =
    wasmLibcUnixPause(unixNapiAddon).toCInt()

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixMkdirat(unixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixOpenat(unixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(wasmLibcUnixFdopendir(unixNapiAddon, fd.toInt()).toLong())

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasmLibcUnixReaddirR(unixNapiAddon, dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()).toCInt()

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    wasmLibcUnixReadlinkat(unixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), bufsiz.toLong().toString()).toLong().toIsize()

public actual fun fmemopen(buf: MutPtr, size: SizeT, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixFmemopen(unixNapiAddon, buf.rawAddress.toString(), size.toLong().toString(), mode.rawAddress.toString()).toLong())

public actual fun openMemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixOpenMemstream(unixNapiAddon, ptr.rawAddress.toString(), sizeloc.rawAddress.toString()).toLong())

public actual fun atexit(cb: CFnPtr): CInt =
    wasmLibcUnixAtexit(unixNapiAddon, cb.rawAddress.toString()).toCInt()

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    wasmLibcUnixSigaction(unixNapiAddon, signum.toInt(), act.rawAddress.toString(), oldact.rawAddress.toString()).toCInt()

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    wasmLibcUnixReadlink(unixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString(), bufsz.toLong().toString()).toLong().toIsize()

public actual fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixPselect(unixNapiAddon, nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun cfmakeraw(termios: MutPtr) {
    wasmLibcUnixCfmakeraw(unixNapiAddon, termios.rawAddress.toString())
}

public actual fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcUnixCfsetspeed(unixNapiAddon, termios.rawAddress.toString(), speed.toLong().toString()).toCInt()

public actual fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixFnmatch(unixNapiAddon, pattern.rawAddress.toString(), name.rawAddress.toString(), flags.toInt()).toCInt()
