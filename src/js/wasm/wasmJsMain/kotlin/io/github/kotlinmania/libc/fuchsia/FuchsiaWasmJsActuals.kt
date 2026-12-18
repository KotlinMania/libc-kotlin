@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.fuchsia

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.fuchsia.aarch64.WcharT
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
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadFuchsiaNapiAddon(): JsAny?

private val fuchsiaNapiAddon: JsAny? = loadFuchsiaNapiAddon()

@JsFun("(addon, p0) => addon.libcFuchsiaIsalnum(p0)")
private external fun wasmLibcFuchsiaIsalnum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsalpha(p0)")
private external fun wasmLibcFuchsiaIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIscntrl(p0)")
private external fun wasmLibcFuchsiaIscntrl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsdigit(p0)")
private external fun wasmLibcFuchsiaIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsgraph(p0)")
private external fun wasmLibcFuchsiaIsgraph(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIslower(p0)")
private external fun wasmLibcFuchsiaIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsprint(p0)")
private external fun wasmLibcFuchsiaIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIspunct(p0)")
private external fun wasmLibcFuchsiaIspunct(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsspace(p0)")
private external fun wasmLibcFuchsiaIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsupper(p0)")
private external fun wasmLibcFuchsiaIsupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsxdigit(p0)")
private external fun wasmLibcFuchsiaIsxdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsblank(p0)")
private external fun wasmLibcFuchsiaIsblank(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaTolower(p0)")
private external fun wasmLibcFuchsiaTolower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaToupper(p0)")
private external fun wasmLibcFuchsiaToupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFopen(p0, p1)")
private external fun wasmLibcFuchsiaFopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaFreopen(p0, p1, p2)")
private external fun wasmLibcFuchsiaFreopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaFflush(p0)")
private external fun wasmLibcFuchsiaFflush(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFclose(p0)")
private external fun wasmLibcFuchsiaFclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaRemove(p0)")
private external fun wasmLibcFuchsiaRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaRename(p0, p1)")
private external fun wasmLibcFuchsiaRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcFuchsiaTmpfile()")
private external fun wasmLibcFuchsiaTmpfile(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaSetvbuf(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaSetvbuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSetbuf(p0, p1)")
private external fun wasmLibcFuchsiaSetbuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon) => addon.libcFuchsiaGetchar()")
private external fun wasmLibcFuchsiaGetchar(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPutchar(p0)")
private external fun wasmLibcFuchsiaPutchar(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFgetc(p0)")
private external fun wasmLibcFuchsiaFgetc(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaFgets(p0, p1, p2)")
private external fun wasmLibcFuchsiaFgets(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFputc(p0, p1)")
private external fun wasmLibcFuchsiaFputc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFputs(p0, p1)")
private external fun wasmLibcFuchsiaFputs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPuts(p0)")
private external fun wasmLibcFuchsiaPuts(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaUngetc(p0, p1)")
private external fun wasmLibcFuchsiaUngetc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaFread(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaFread(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaFwrite(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaFwrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaFseek(p0, p1, p2)")
private external fun wasmLibcFuchsiaFseek(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFtell(p0)")
private external fun wasmLibcFuchsiaFtell(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaRewind(p0)")
private external fun wasmLibcFuchsiaRewind(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFgetpos(p0, p1)")
private external fun wasmLibcFuchsiaFgetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFsetpos(p0, p1)")
private external fun wasmLibcFuchsiaFsetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFeof(p0)")
private external fun wasmLibcFuchsiaFeof(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFerror(p0)")
private external fun wasmLibcFuchsiaFerror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPerror(p0)")
private external fun wasmLibcFuchsiaPerror(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcFuchsiaAtof(p0)")
private external fun wasmLibcFuchsiaAtof(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0) => addon.libcFuchsiaAtoi(p0)")
private external fun wasmLibcFuchsiaAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaAtol(p0)")
private external fun wasmLibcFuchsiaAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaAtoll(p0)")
private external fun wasmLibcFuchsiaAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrtod(p0, p1)")
private external fun wasmLibcFuchsiaStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrtof(p0, p1)")
private external fun wasmLibcFuchsiaStrtof(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrtol(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrtoll(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrtoll(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrtoul(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrtoull(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrtoull(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaCalloc(p0, p1)")
private external fun wasmLibcFuchsiaCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaMalloc(p0)")
private external fun wasmLibcFuchsiaMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaRealloc(p0, p1)")
private external fun wasmLibcFuchsiaRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaFree(p0)")
private external fun wasmLibcFuchsiaFree(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcFuchsiaAbort()")
private external fun wasmLibcFuchsiaAbort(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcFuchsiaExit(p0)")
private external fun wasmLibcFuchsiaExit(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcFuchsiaAtexit(p0)")
private external fun wasmLibcFuchsiaAtexit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSystem(p0)")
private external fun wasmLibcFuchsiaSystem(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaGetenv(p0)")
private external fun wasmLibcFuchsiaGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrcpy(p0, p1)")
private external fun wasmLibcFuchsiaStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrncpy(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrcat(p0, p1)")
private external fun wasmLibcFuchsiaStrcat(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrncat(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrncat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrcmp(p0, p1)")
private external fun wasmLibcFuchsiaStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrncmp(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrcoll(p0, p1)")
private external fun wasmLibcFuchsiaStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrchr(p0, p1)")
private external fun wasmLibcFuchsiaStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrrchr(p0, p1)")
private external fun wasmLibcFuchsiaStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrspn(p0, p1)")
private external fun wasmLibcFuchsiaStrspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrcspn(p0, p1)")
private external fun wasmLibcFuchsiaStrcspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaStrdup(p0)")
private external fun wasmLibcFuchsiaStrdup(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrpbrk(p0, p1)")
private external fun wasmLibcFuchsiaStrpbrk(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrstr(p0, p1)")
private external fun wasmLibcFuchsiaStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaStrlen(p0)")
private external fun wasmLibcFuchsiaStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrnlen(p0, p1)")
private external fun wasmLibcFuchsiaStrnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaStrerror(p0)")
private external fun wasmLibcFuchsiaStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStrtok(p0, p1)")
private external fun wasmLibcFuchsiaStrtok(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrxfrm(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaWcslen(p0)")
private external fun wasmLibcFuchsiaWcslen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaWcstombs(p0, p1, p2)")
private external fun wasmLibcFuchsiaWcstombs(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMemchr(p0, p1, p2)")
private external fun wasmLibcFuchsiaMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaWmemchr(p0, p1, p2)")
private external fun wasmLibcFuchsiaWmemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMemcmp(p0, p1, p2)")
private external fun wasmLibcFuchsiaMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMemcpy(p0, p1, p2)")
private external fun wasmLibcFuchsiaMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMemmove(p0, p1, p2)")
private external fun wasmLibcFuchsiaMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMemset(p0, p1, p2)")
private external fun wasmLibcFuchsiaMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaAbs(p0)")
private external fun wasmLibcFuchsiaAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaLabs(p0)")
private external fun wasmLibcFuchsiaLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcFuchsiaRand()")
private external fun wasmLibcFuchsiaRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSrand(p0)")
private external fun wasmLibcFuchsiaSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcFuchsiaGetpwnam(p0)")
private external fun wasmLibcFuchsiaGetpwnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaGetpwuid(p0)")
private external fun wasmLibcFuchsiaGetpwuid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaFprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaFprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcFuchsiaSnprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcFuchsiaSnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaSprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaSprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaFscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaFscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaScanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaScanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaSscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaSscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcFuchsiaGetcharUnlocked()")
private external fun wasmLibcFuchsiaGetcharUnlocked(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPutcharUnlocked(p0)")
private external fun wasmLibcFuchsiaPutcharUnlocked(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSocket(p0, p1, p2)")
private external fun wasmLibcFuchsiaSocket(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaConnect(p0, p1, p2)")
private external fun wasmLibcFuchsiaConnect(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaListen(p0, p1)")
private external fun wasmLibcFuchsiaListen(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaAccept(p0, p1, p2)")
private external fun wasmLibcFuchsiaAccept(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaGetpeername(p0, p1, p2)")
private external fun wasmLibcFuchsiaGetpeername(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaGetsockname(p0, p1, p2)")
private external fun wasmLibcFuchsiaGetsockname(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaSetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaSetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaSocketpair(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaSocketpair(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaSendto(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaSendto(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaShutdown(p0, p1)")
private external fun wasmLibcFuchsiaShutdown(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaChmod(p0, p1)")
private external fun wasmLibcFuchsiaChmod(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFchmod(p0, p1)")
private external fun wasmLibcFuchsiaFchmod(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFstat(p0, p1)")
private external fun wasmLibcFuchsiaFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMkdir(p0, p1)")
private external fun wasmLibcFuchsiaMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStat(p0, p1)")
private external fun wasmLibcFuchsiaStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPclose(p0)")
private external fun wasmLibcFuchsiaPclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFdopen(p0, p1)")
private external fun wasmLibcFuchsiaFdopen(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaFileno(p0)")
private external fun wasmLibcFuchsiaFileno(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaCreat(p0, p1)")
private external fun wasmLibcFuchsiaCreat(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaFcntl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaFcntl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaOpendir(p0)")
private external fun wasmLibcFuchsiaOpendir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaReaddir(p0)")
private external fun wasmLibcFuchsiaReaddir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaReaddirR(p0, p1, p2)")
private external fun wasmLibcFuchsiaReaddirR(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaClosedir(p0)")
private external fun wasmLibcFuchsiaClosedir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaRewinddir(p0)")
private external fun wasmLibcFuchsiaRewinddir(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcFuchsiaOpenat(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcFuchsiaOpenat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaFchmodat(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaFchmodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaFchown(p0, p1, p2)")
private external fun wasmLibcFuchsiaFchown(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaFchownat(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaFchownat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaFstatat(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaFstatat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaLinkat(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaLinkat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMkdirat(p0, p1, p2)")
private external fun wasmLibcFuchsiaMkdirat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaReadlinkat(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaReadlinkat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaRenameat(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaRenameat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSymlinkat(p0, p1, p2)")
private external fun wasmLibcFuchsiaSymlinkat(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaUnlinkat(p0, p1, p2)")
private external fun wasmLibcFuchsiaUnlinkat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaAccess(p0, p1)")
private external fun wasmLibcFuchsiaAccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaAlarm(p0)")
private external fun wasmLibcFuchsiaAlarm(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaChdir(p0)")
private external fun wasmLibcFuchsiaChdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaChown(p0, p1, p2)")
private external fun wasmLibcFuchsiaChown(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaLchown(p0, p1, p2)")
private external fun wasmLibcFuchsiaLchown(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaClose(p0)")
private external fun wasmLibcFuchsiaClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaDup(p0)")
private external fun wasmLibcFuchsiaDup(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaDup2(p0, p1)")
private external fun wasmLibcFuchsiaDup2(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaExecl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaExecl(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaExecle(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaExecle(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaExeclp(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaExeclp(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaExecv(p0, p1)")
private external fun wasmLibcFuchsiaExecv(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaExecve(p0, p1, p2)")
private external fun wasmLibcFuchsiaExecve(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaExecvp(p0, p1)")
private external fun wasmLibcFuchsiaExecvp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcFuchsiaFork()")
private external fun wasmLibcFuchsiaFork(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFpathconf(p0, p1)")
private external fun wasmLibcFuchsiaFpathconf(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaGetcwd(p0, p1)")
private external fun wasmLibcFuchsiaGetcwd(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon) => addon.libcFuchsiaGetegid()")
private external fun wasmLibcFuchsiaGetegid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcFuchsiaGeteuid()")
private external fun wasmLibcFuchsiaGeteuid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcFuchsiaGetgid()")
private external fun wasmLibcFuchsiaGetgid(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaGetgroups(p0, p1)")
private external fun wasmLibcFuchsiaGetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcFuchsiaGetlogin()")
private external fun wasmLibcFuchsiaGetlogin(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaGetopt(p0, p1, p2)")
private external fun wasmLibcFuchsiaGetopt(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaGetpgid(p0)")
private external fun wasmLibcFuchsiaGetpgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcFuchsiaGetpgrp()")
private external fun wasmLibcFuchsiaGetpgrp(addon: JsAny?): Int

@JsFun("(addon) => addon.libcFuchsiaGetpid()")
private external fun wasmLibcFuchsiaGetpid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcFuchsiaGetppid()")
private external fun wasmLibcFuchsiaGetppid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcFuchsiaGetuid()")
private external fun wasmLibcFuchsiaGetuid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIsatty(p0)")
private external fun wasmLibcFuchsiaIsatty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaLink(p0, p1)")
private external fun wasmLibcFuchsiaLink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaLseek(p0, p1, p2)")
private external fun wasmLibcFuchsiaLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPathconf(p0, p1)")
private external fun wasmLibcFuchsiaPathconf(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon) => addon.libcFuchsiaPause()")
private external fun wasmLibcFuchsiaPause(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPipe(p0)")
private external fun wasmLibcFuchsiaPipe(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPosixMemalign(p0, p1, p2)")
private external fun wasmLibcFuchsiaPosixMemalign(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaRead(p0, p1, p2)")
private external fun wasmLibcFuchsiaRead(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaRmdir(p0)")
private external fun wasmLibcFuchsiaRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSeteuid(p0)")
private external fun wasmLibcFuchsiaSeteuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSetegid(p0)")
private external fun wasmLibcFuchsiaSetegid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSetgid(p0)")
private external fun wasmLibcFuchsiaSetgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSetpgid(p0, p1)")
private external fun wasmLibcFuchsiaSetpgid(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcFuchsiaSetsid()")
private external fun wasmLibcFuchsiaSetsid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSetuid(p0)")
private external fun wasmLibcFuchsiaSetuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSleep(p0)")
private external fun wasmLibcFuchsiaSleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaNanosleep(p0, p1)")
private external fun wasmLibcFuchsiaNanosleep(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaTcgetpgrp(p0)")
private external fun wasmLibcFuchsiaTcgetpgrp(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaTcsetpgrp(p0, p1)")
private external fun wasmLibcFuchsiaTcsetpgrp(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaTtyname(p0)")
private external fun wasmLibcFuchsiaTtyname(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcFuchsiaUnlink(p0)")
private external fun wasmLibcFuchsiaUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaWait(p0)")
private external fun wasmLibcFuchsiaWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaWaitpid(p0, p1, p2)")
private external fun wasmLibcFuchsiaWaitpid(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaWrite(p0, p1, p2)")
private external fun wasmLibcFuchsiaWrite(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaPread(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaPread(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaPwrite(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaPwrite(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaUmask(p0)")
private external fun wasmLibcFuchsiaUmask(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaUtime(p0, p1)")
private external fun wasmLibcFuchsiaUtime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaKill(p0, p1)")
private external fun wasmLibcFuchsiaKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMlock(p0, p1)")
private external fun wasmLibcFuchsiaMlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMunlock(p0, p1)")
private external fun wasmLibcFuchsiaMunlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaMlockall(p0)")
private external fun wasmLibcFuchsiaMlockall(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcFuchsiaMunlockall()")
private external fun wasmLibcFuchsiaMunlockall(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaMmap(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaMmap(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMunmap(p0, p1)")
private external fun wasmLibcFuchsiaMunmap(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaIfNametoindex(p0)")
private external fun wasmLibcFuchsiaIfNametoindex(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaIfIndextoname(p0, p1)")
private external fun wasmLibcFuchsiaIfIndextoname(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaLstat(p0, p1)")
private external fun wasmLibcFuchsiaLstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFsync(p0)")
private external fun wasmLibcFuchsiaFsync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSetenv(p0, p1, p2)")
private external fun wasmLibcFuchsiaSetenv(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaUnsetenv(p0)")
private external fun wasmLibcFuchsiaUnsetenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSymlink(p0, p1)")
private external fun wasmLibcFuchsiaSymlink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFtruncate(p0, p1)")
private external fun wasmLibcFuchsiaFtruncate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSignal(p0, p1)")
private external fun wasmLibcFuchsiaSignal(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaRealpath(p0, p1)")
private external fun wasmLibcFuchsiaRealpath(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFlock(p0, p1)")
private external fun wasmLibcFuchsiaFlock(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaGettimeofday(p0, p1)")
private external fun wasmLibcFuchsiaGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaTimes(p0)")
private external fun wasmLibcFuchsiaTimes(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcFuchsiaPthreadSelf()")
private external fun wasmLibcFuchsiaPthreadSelf(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadJoin(p0, p1)")
private external fun wasmLibcFuchsiaPthreadJoin(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadExit(p0)")
private external fun wasmLibcFuchsiaPthreadExit(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadAttrInit(p0)")
private external fun wasmLibcFuchsiaPthreadAttrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadAttrDestroy(p0)")
private external fun wasmLibcFuchsiaPthreadAttrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadAttrGetstacksize(p0, p1)")
private external fun wasmLibcFuchsiaPthreadAttrGetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadAttrSetstacksize(p0, p1)")
private external fun wasmLibcFuchsiaPthreadAttrSetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadAttrSetdetachstate(p0, p1)")
private external fun wasmLibcFuchsiaPthreadAttrSetdetachstate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadDetach(p0)")
private external fun wasmLibcFuchsiaPthreadDetach(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcFuchsiaSchedYield()")
private external fun wasmLibcFuchsiaSchedYield(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadKeyCreate(p0, p1)")
private external fun wasmLibcFuchsiaPthreadKeyCreate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadKeyDelete(p0)")
private external fun wasmLibcFuchsiaPthreadKeyDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadGetspecific(p0)")
private external fun wasmLibcFuchsiaPthreadGetspecific(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadSetspecific(p0, p1)")
private external fun wasmLibcFuchsiaPthreadSetspecific(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadMutexInit(p0, p1)")
private external fun wasmLibcFuchsiaPthreadMutexInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadMutexDestroy(p0)")
private external fun wasmLibcFuchsiaPthreadMutexDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadMutexLock(p0)")
private external fun wasmLibcFuchsiaPthreadMutexLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadMutexTrylock(p0)")
private external fun wasmLibcFuchsiaPthreadMutexTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadMutexUnlock(p0)")
private external fun wasmLibcFuchsiaPthreadMutexUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadMutexattrInit(p0)")
private external fun wasmLibcFuchsiaPthreadMutexattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadMutexattrDestroy(p0)")
private external fun wasmLibcFuchsiaPthreadMutexattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadMutexattrSettype(p0, p1)")
private external fun wasmLibcFuchsiaPthreadMutexattrSettype(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadCondInit(p0, p1)")
private external fun wasmLibcFuchsiaPthreadCondInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadCondWait(p0, p1)")
private external fun wasmLibcFuchsiaPthreadCondWait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPthreadCondTimedwait(p0, p1, p2)")
private external fun wasmLibcFuchsiaPthreadCondTimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadCondSignal(p0)")
private external fun wasmLibcFuchsiaPthreadCondSignal(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadCondBroadcast(p0)")
private external fun wasmLibcFuchsiaPthreadCondBroadcast(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadCondDestroy(p0)")
private external fun wasmLibcFuchsiaPthreadCondDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadCondattrInit(p0)")
private external fun wasmLibcFuchsiaPthreadCondattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadCondattrDestroy(p0)")
private external fun wasmLibcFuchsiaPthreadCondattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadRwlockInit(p0, p1)")
private external fun wasmLibcFuchsiaPthreadRwlockInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockDestroy(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockRdlock(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockRdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockTryrdlock(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockTryrdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockWrlock(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockWrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockTrywrlock(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockTrywrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockUnlock(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockattrInit(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadRwlockattrDestroy(p0)")
private external fun wasmLibcFuchsiaPthreadRwlockattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcFuchsiaPthreadGetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadSetnameNp(p0, p1)")
private external fun wasmLibcFuchsiaPthreadSetnameNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaStrerrorR(p0, p1, p2)")
private external fun wasmLibcFuchsiaStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaGetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaGetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaRaise(p0)")
private external fun wasmLibcFuchsiaRaise(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSigaction(p0, p1, p2)")
private external fun wasmLibcFuchsiaSigaction(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaUtimes(p0, p1)")
private external fun wasmLibcFuchsiaUtimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaDlopen(p0, p1)")
private external fun wasmLibcFuchsiaDlopen(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon) => addon.libcFuchsiaDlerror()")
private external fun wasmLibcFuchsiaDlerror(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaDlsym(p0, p1)")
private external fun wasmLibcFuchsiaDlsym(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaDlclose(p0)")
private external fun wasmLibcFuchsiaDlclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaDladdr(p0, p1)")
private external fun wasmLibcFuchsiaDladdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaGetaddrinfo(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaGetaddrinfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFreeaddrinfo(p0)")
private external fun wasmLibcFuchsiaFreeaddrinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcFuchsiaGaiStrerror(p0)")
private external fun wasmLibcFuchsiaGaiStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcFuchsiaResInit()")
private external fun wasmLibcFuchsiaResInit(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaGmtimeR(p0, p1)")
private external fun wasmLibcFuchsiaGmtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaLocaltimeR(p0, p1)")
private external fun wasmLibcFuchsiaLocaltimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaMktime(p0)")
private external fun wasmLibcFuchsiaMktime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaTime(p0)")
private external fun wasmLibcFuchsiaTime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaGmtime(p0)")
private external fun wasmLibcFuchsiaGmtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaLocaltime(p0)")
private external fun wasmLibcFuchsiaLocaltime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMknod(p0, p1, p2)")
private external fun wasmLibcFuchsiaMknod(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaUname(p0)")
private external fun wasmLibcFuchsiaUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaGethostname(p0, p1)")
private external fun wasmLibcFuchsiaGethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaGetservbyname(p0, p1)")
private external fun wasmLibcFuchsiaGetservbyname(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaGetprotobyname(p0)")
private external fun wasmLibcFuchsiaGetprotobyname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaGetprotobynumber(p0)")
private external fun wasmLibcFuchsiaGetprotobynumber(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcFuchsiaUsleep(p0)")
private external fun wasmLibcFuchsiaUsleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaSend(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaRecv(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0) => addon.libcFuchsiaPutenv(p0)")
private external fun wasmLibcFuchsiaPutenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPoll(p0, p1, p2)")
private external fun wasmLibcFuchsiaPoll(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaSelect(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaSelect(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSetlocale(p0, p1)")
private external fun wasmLibcFuchsiaSetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon) => addon.libcFuchsiaLocaleconv()")
private external fun wasmLibcFuchsiaLocaleconv(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcFuchsiaSemDestroy(p0)")
private external fun wasmLibcFuchsiaSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSemWait(p0)")
private external fun wasmLibcFuchsiaSemWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSemTrywait(p0)")
private external fun wasmLibcFuchsiaSemTrywait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSemPost(p0)")
private external fun wasmLibcFuchsiaSemPost(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSemInit(p0, p1, p2)")
private external fun wasmLibcFuchsiaSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStatvfs(p0, p1)")
private external fun wasmLibcFuchsiaStatvfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFstatvfs(p0, p1)")
private external fun wasmLibcFuchsiaFstatvfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaReadlink(p0, p1, p2)")
private external fun wasmLibcFuchsiaReadlink(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaSigemptyset(p0)")
private external fun wasmLibcFuchsiaSigemptyset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSigaddset(p0, p1)")
private external fun wasmLibcFuchsiaSigaddset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSigfillset(p0)")
private external fun wasmLibcFuchsiaSigfillset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSigdelset(p0, p1)")
private external fun wasmLibcFuchsiaSigdelset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSigismember(p0, p1)")
private external fun wasmLibcFuchsiaSigismember(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSigprocmask(p0, p1, p2)")
private external fun wasmLibcFuchsiaSigprocmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSigpending(p0)")
private external fun wasmLibcFuchsiaSigpending(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaTimegm(p0)")
private external fun wasmLibcFuchsiaTimegm(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaGetsid(p0)")
private external fun wasmLibcFuchsiaGetsid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSysconf(p0)")
private external fun wasmLibcFuchsiaSysconf(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMkfifo(p0, p1)")
private external fun wasmLibcFuchsiaMkfifo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaPselect(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaPselect(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaFseeko(p0, p1, p2)")
private external fun wasmLibcFuchsiaFseeko(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFtello(p0)")
private external fun wasmLibcFuchsiaFtello(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaTcdrain(p0)")
private external fun wasmLibcFuchsiaTcdrain(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaCfgetispeed(p0)")
private external fun wasmLibcFuchsiaCfgetispeed(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaCfgetospeed(p0)")
private external fun wasmLibcFuchsiaCfgetospeed(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaCfmakeraw(p0)")
private external fun wasmLibcFuchsiaCfmakeraw(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcFuchsiaCfsetispeed(p0, p1)")
private external fun wasmLibcFuchsiaCfsetispeed(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaCfsetospeed(p0, p1)")
private external fun wasmLibcFuchsiaCfsetospeed(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaCfsetspeed(p0, p1)")
private external fun wasmLibcFuchsiaCfsetspeed(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaTcgetattr(p0, p1)")
private external fun wasmLibcFuchsiaTcgetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaTcsetattr(p0, p1, p2)")
private external fun wasmLibcFuchsiaTcsetattr(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaTcflow(p0, p1)")
private external fun wasmLibcFuchsiaTcflow(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaTcflush(p0, p1)")
private external fun wasmLibcFuchsiaTcflush(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaTcgetsid(p0)")
private external fun wasmLibcFuchsiaTcgetsid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaTcsendbreak(p0, p1)")
private external fun wasmLibcFuchsiaTcsendbreak(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaMkstemp(p0)")
private external fun wasmLibcFuchsiaMkstemp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaMkdtemp(p0)")
private external fun wasmLibcFuchsiaMkdtemp(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaTmpnam(p0)")
private external fun wasmLibcFuchsiaTmpnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaOpenlog(p0, p1, p2)")
private external fun wasmLibcFuchsiaOpenlog(addon: JsAny?, p0: String, p1: Int, p2: Int)

@JsFun("(addon) => addon.libcFuchsiaCloselog()")
private external fun wasmLibcFuchsiaCloselog(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcFuchsiaSetlogmask(p0)")
private external fun wasmLibcFuchsiaSetlogmask(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaSyslog(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaSyslog(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String)

@JsFun("(addon, p0) => addon.libcFuchsiaGrantpt(p0)")
private external fun wasmLibcFuchsiaGrantpt(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPosixOpenpt(p0)")
private external fun wasmLibcFuchsiaPosixOpenpt(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPtsname(p0)")
private external fun wasmLibcFuchsiaPtsname(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcFuchsiaUnlockpt(p0)")
private external fun wasmLibcFuchsiaUnlockpt(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFdatasync(p0)")
private external fun wasmLibcFuchsiaFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaClockGetres(p0, p1)")
private external fun wasmLibcFuchsiaClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaClockGettime(p0, p1)")
private external fun wasmLibcFuchsiaClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaClockSettime(p0, p1)")
private external fun wasmLibcFuchsiaClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaDirfd(p0)")
private external fun wasmLibcFuchsiaDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadGetattrNp(p0, p1)")
private external fun wasmLibcFuchsiaPthreadGetattrNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcFuchsiaPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMemalign(p0, p1)")
private external fun wasmLibcFuchsiaMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSetgroups(p0, p1)")
private external fun wasmLibcFuchsiaSetgroups(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPipe2(p0, p1)")
private external fun wasmLibcFuchsiaPipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaStatfs(p0, p1)")
private external fun wasmLibcFuchsiaStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFstatfs(p0, p1)")
private external fun wasmLibcFuchsiaFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMemrchr(p0, p1, p2)")
private external fun wasmLibcFuchsiaMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFutimens(p0, p1)")
private external fun wasmLibcFuchsiaFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaDuplocale(p0)")
private external fun wasmLibcFuchsiaDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaFreelocale(p0)")
private external fun wasmLibcFuchsiaFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaNewlocale(p0, p1, p2)")
private external fun wasmLibcFuchsiaNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaUselocale(p0)")
private external fun wasmLibcFuchsiaUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaFdopendir(p0)")
private external fun wasmLibcFuchsiaFdopendir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaMknodat(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcFuchsiaPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcFuchsiaPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaAccept4(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPtsnameR(p0, p1, p2)")
private external fun wasmLibcFuchsiaPtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcFuchsiaClearenv()")
private external fun wasmLibcFuchsiaClearenv(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaWaitid(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSetreuid(p0, p1)")
private external fun wasmLibcFuchsiaSetreuid(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSetregid(p0, p1)")
private external fun wasmLibcFuchsiaSetregid(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaGetresuid(p0, p1, p2)")
private external fun wasmLibcFuchsiaGetresuid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaGetresgid(p0, p1, p2)")
private external fun wasmLibcFuchsiaGetresgid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaAcct(p0)")
private external fun wasmLibcFuchsiaAcct(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaBrk(p0)")
private external fun wasmLibcFuchsiaBrk(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSetresgid(p0, p1, p2)")
private external fun wasmLibcFuchsiaSetresgid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSetresuid(p0, p1, p2)")
private external fun wasmLibcFuchsiaSetresuid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaExecvpe(p0, p1, p2)")
private external fun wasmLibcFuchsiaExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaFexecve(p0, p1, p2)")
private external fun wasmLibcFuchsiaFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaLutimes(p0, p1)")
private external fun wasmLibcFuchsiaLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcFuchsiaSetpwent()")
private external fun wasmLibcFuchsiaSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcFuchsiaEndpwent()")
private external fun wasmLibcFuchsiaEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcFuchsiaGetpwent()")
private external fun wasmLibcFuchsiaGetpwent(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaShmOpen(p0, p1, p2)")
private external fun wasmLibcFuchsiaShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaShmget(p0, p1, p2)")
private external fun wasmLibcFuchsiaShmget(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaShmat(p0, p1, p2)")
private external fun wasmLibcFuchsiaShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcFuchsiaShmdt(p0)")
private external fun wasmLibcFuchsiaShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaShmctl(p0, p1, p2)")
private external fun wasmLibcFuchsiaShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFtok(p0, p1)")
private external fun wasmLibcFuchsiaFtok(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSemget(p0, p1, p2)")
private external fun wasmLibcFuchsiaSemget(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSemop(p0, p1, p2)")
private external fun wasmLibcFuchsiaSemop(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcFuchsiaSemctl(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcFuchsiaSemctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMsgctl(p0, p1, p2)")
private external fun wasmLibcFuchsiaMsgctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMsgget(p0, p1)")
private external fun wasmLibcFuchsiaMsgget(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaMsgrcv(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaMsgrcv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaMsgsnd(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaMsgsnd(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMprotect(p0, p1, p2)")
private external fun wasmLibcFuchsiaMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcFuchsiaErrnoLocation()")
private external fun wasmLibcFuchsiaErrnoLocation(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaFallocate(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaFallocate(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPosixFallocate(p0, p1, p2)")
private external fun wasmLibcFuchsiaPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaReadahead(p0, p1, p2)")
private external fun wasmLibcFuchsiaReadahead(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSignalfd(p0, p1, p2)")
private external fun wasmLibcFuchsiaSignalfd(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaTimerfdCreate(p0, p1)")
private external fun wasmLibcFuchsiaTimerfdCreate(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaTimerfdGettime(p0, p1)")
private external fun wasmLibcFuchsiaTimerfdGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaTimerfdSettime(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaTimerfdSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaPwritev(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaPreadv(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaQuotactl(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaQuotactl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaDup3(p0, p1, p2)")
private external fun wasmLibcFuchsiaDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMkostemp(p0, p1)")
private external fun wasmLibcFuchsiaMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMkostemps(p0, p1, p2)")
private external fun wasmLibcFuchsiaMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSigtimedwait(p0, p1, p2)")
private external fun wasmLibcFuchsiaSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSigwaitinfo(p0, p1)")
private external fun wasmLibcFuchsiaSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaNlLanginfoL(p0, p1)")
private external fun wasmLibcFuchsiaNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaReboot(p0)")
private external fun wasmLibcFuchsiaReboot(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSetfsgid(p0)")
private external fun wasmLibcFuchsiaSetfsgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSetfsuid(p0)")
private external fun wasmLibcFuchsiaSetfsuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMkfifoat(p0, p1, p2)")
private external fun wasmLibcFuchsiaMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcFuchsiaIfNameindex()")
private external fun wasmLibcFuchsiaIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcFuchsiaIfFreenameindex(p0)")
private external fun wasmLibcFuchsiaIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaSyncFileRange(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaSyncFileRange(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaGetifaddrs(p0)")
private external fun wasmLibcFuchsiaGetifaddrs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaFreeifaddrs(p0)")
private external fun wasmLibcFuchsiaFreeifaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaGlob(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaGlobfree(p0)")
private external fun wasmLibcFuchsiaGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPosixMadvise(p0, p1, p2)")
private external fun wasmLibcFuchsiaPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaShmUnlink(p0)")
private external fun wasmLibcFuchsiaShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSeekdir(p0, p1)")
private external fun wasmLibcFuchsiaSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcFuchsiaTelldir(p0)")
private external fun wasmLibcFuchsiaTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMadvise(p0, p1, p2)")
private external fun wasmLibcFuchsiaMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaMsync(p0, p1, p2)")
private external fun wasmLibcFuchsiaMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaMkstemps(p0, p1)")
private external fun wasmLibcFuchsiaMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaFutimes(p0, p1)")
private external fun wasmLibcFuchsiaFutimes(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaNlLanginfo(p0)")
private external fun wasmLibcFuchsiaNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaBind(p0, p1, p2)")
private external fun wasmLibcFuchsiaBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaWritev(p0, p1, p2)")
private external fun wasmLibcFuchsiaWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaReadv(p0, p1, p2)")
private external fun wasmLibcFuchsiaReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSendmsg(p0, p1, p2)")
private external fun wasmLibcFuchsiaSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaRecvmsg(p0, p1, p2)")
private external fun wasmLibcFuchsiaRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaGetdomainname(p0, p1)")
private external fun wasmLibcFuchsiaGetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSetdomainname(p0, p1)")
private external fun wasmLibcFuchsiaSetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcFuchsiaVhangup()")
private external fun wasmLibcFuchsiaVhangup(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon) => addon.libcFuchsiaSync()")
private external fun wasmLibcFuchsiaSync(addon: JsAny?)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaSyscall(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaSyscall(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcFuchsiaSchedGetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSchedSetaffinity(p0, p1, p2)")
private external fun wasmLibcFuchsiaSchedSetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaUmount(p0)")
private external fun wasmLibcFuchsiaUmount(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSchedGetPriorityMax(p0)")
private external fun wasmLibcFuchsiaSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaTee(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaTee(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSettimeofday(p0, p1)")
private external fun wasmLibcFuchsiaSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcFuchsiaSplice(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcFuchsiaSplice(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: Int): String

@JsFun("(addon, p0, p1) => addon.libcFuchsiaEventfd(p0, p1)")
private external fun wasmLibcFuchsiaEventfd(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSchedRrGetInterval(p0, p1)")
private external fun wasmLibcFuchsiaSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSemTimedwait(p0, p1)")
private external fun wasmLibcFuchsiaSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSemGetvalue(p0, p1)")
private external fun wasmLibcFuchsiaSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSchedSetparam(p0, p1)")
private external fun wasmLibcFuchsiaSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSwapoff(p0)")
private external fun wasmLibcFuchsiaSwapoff(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaVmsplice(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaVmsplice(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaMount(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaMount(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaPersonality(p0)")
private external fun wasmLibcFuchsiaPersonality(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSchedGetparam(p0, p1)")
private external fun wasmLibcFuchsiaSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaPpoll(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaPpoll(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcFuchsiaPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcFuchsiaClone(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcFuchsiaClone(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: Int, p5: String, p6: String, p7: String, p8: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSchedGetscheduler(p0)")
private external fun wasmLibcFuchsiaSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcFuchsiaPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcFuchsiaPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSethostname(p0, p1)")
private external fun wasmLibcFuchsiaSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSchedGetPriorityMin(p0)")
private external fun wasmLibcFuchsiaSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaUmount2(p0, p1)")
private external fun wasmLibcFuchsiaUmount2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSwapon(p0, p1)")
private external fun wasmLibcFuchsiaSwapon(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcFuchsiaSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSigsuspend(p0)")
private external fun wasmLibcFuchsiaSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSigaltstack(p0, p1)")
private external fun wasmLibcFuchsiaSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSemClose(p0)")
private external fun wasmLibcFuchsiaSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcFuchsiaGetdtablesize()")
private external fun wasmLibcFuchsiaGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaInitgroups(p0, p1)")
private external fun wasmLibcFuchsiaInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcFuchsiaPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcFuchsiaSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcFuchsiaSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaGetgrnam(p0)")
private external fun wasmLibcFuchsiaGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcFuchsiaPthreadCancel(p0)")
private external fun wasmLibcFuchsiaPthreadCancel(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPthreadKill(p0, p1)")
private external fun wasmLibcFuchsiaPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcFuchsiaSemUnlink(p0)")
private external fun wasmLibcFuchsiaSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaDaemon(p0, p1)")
private external fun wasmLibcFuchsiaDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcFuchsiaGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcFuchsiaGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaSigwait(p0, p1)")
private external fun wasmLibcFuchsiaSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcFuchsiaPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcFuchsiaPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcFuchsiaGetgrgid(p0)")
private external fun wasmLibcFuchsiaGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcFuchsiaSetgrent()")
private external fun wasmLibcFuchsiaSetgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcFuchsiaEndgrent()")
private external fun wasmLibcFuchsiaEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcFuchsiaGetgrent()")
private external fun wasmLibcFuchsiaGetgrent(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaPopen(p0, p1)")
private external fun wasmLibcFuchsiaPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcFuchsiaPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcFuchsiaPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcFuchsiaDlIteratePhdr(p0, p1)")
private external fun wasmLibcFuchsiaDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

public actual fun isalnum(c: CInt): CInt =
    wasmLibcFuchsiaIsalnum(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcFuchsiaIsalpha(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    wasmLibcFuchsiaIscntrl(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcFuchsiaIsdigit(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    wasmLibcFuchsiaIsgraph(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcFuchsiaIslower(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcFuchsiaIsprint(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    wasmLibcFuchsiaIspunct(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcFuchsiaIsspace(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    wasmLibcFuchsiaIsupper(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    wasmLibcFuchsiaIsxdigit(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    wasmLibcFuchsiaIsblank(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    wasmLibcFuchsiaTolower(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    wasmLibcFuchsiaToupper(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaFopen(fuchsiaNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaFreopen(fuchsiaNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()).toLong())

public actual fun fflush(file: MutPtr): CInt =
    wasmLibcFuchsiaFflush(fuchsiaNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    wasmLibcFuchsiaFclose(fuchsiaNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    wasmLibcFuchsiaRemove(fuchsiaNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasmLibcFuchsiaRename(fuchsiaNapiAddon, oldname.rawAddress.toString(), newname.rawAddress.toString()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(wasmLibcFuchsiaTmpfile(fuchsiaNapiAddon).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasmLibcFuchsiaSetvbuf(fuchsiaNapiAddon, stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasmLibcFuchsiaSetbuf(fuchsiaNapiAddon, stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    wasmLibcFuchsiaGetchar(fuchsiaNapiAddon).toCInt()

public actual fun putchar(c: CInt): CInt =
    wasmLibcFuchsiaPutchar(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    wasmLibcFuchsiaFgetc(fuchsiaNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaFgets(fuchsiaNapiAddon, buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasmLibcFuchsiaFputc(fuchsiaNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasmLibcFuchsiaFputs(fuchsiaNapiAddon, s.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    wasmLibcFuchsiaPuts(fuchsiaNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasmLibcFuchsiaUngetc(fuchsiaNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcFuchsiaFread(fuchsiaNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcFuchsiaFwrite(fuchsiaNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasmLibcFuchsiaFseek(fuchsiaNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    wasmLibcFuchsiaFtell(fuchsiaNapiAddon, stream.rawAddress.toString()).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    wasmLibcFuchsiaRewind(fuchsiaNapiAddon, stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasmLibcFuchsiaFgetpos(fuchsiaNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasmLibcFuchsiaFsetpos(fuchsiaNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    wasmLibcFuchsiaFeof(fuchsiaNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    wasmLibcFuchsiaFerror(fuchsiaNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun perror(s: ConstPtr) {
    wasmLibcFuchsiaPerror(fuchsiaNapiAddon, s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    wasmLibcFuchsiaAtof(fuchsiaNapiAddon, s.rawAddress.toString()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    wasmLibcFuchsiaAtoi(fuchsiaNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    wasmLibcFuchsiaAtol(fuchsiaNapiAddon, s.rawAddress.toString()).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    wasmLibcFuchsiaAtoll(fuchsiaNapiAddon, s.rawAddress.toString()).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasmLibcFuchsiaStrtod(fuchsiaNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasmLibcFuchsiaStrtof(fuchsiaNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasmLibcFuchsiaStrtol(fuchsiaNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasmLibcFuchsiaStrtoll(fuchsiaNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasmLibcFuchsiaStrtoul(fuchsiaNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasmLibcFuchsiaStrtoull(fuchsiaNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaCalloc(fuchsiaNapiAddon, nobj.toLong().toString(), size.toLong().toString()).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaMalloc(fuchsiaNapiAddon, size.toLong().toString()).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaRealloc(fuchsiaNapiAddon, p.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun free(p: MutPtr) {
    wasmLibcFuchsiaFree(fuchsiaNapiAddon, p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    wasmLibcFuchsiaAbort(fuchsiaNapiAddon)
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    wasmLibcFuchsiaExit(fuchsiaNapiAddon, status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    wasmLibcFuchsiaAtexit(fuchsiaNapiAddon, cb.rawAddress.toString()).toCInt()

public actual fun system(s: ConstPtr): CInt =
    wasmLibcFuchsiaSystem(fuchsiaNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaGetenv(fuchsiaNapiAddon, s.rawAddress.toString()).toLong())

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaStrcpy(fuchsiaNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaStrncpy(fuchsiaNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaStrcat(fuchsiaNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaStrncat(fuchsiaNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcFuchsiaStrcmp(fuchsiaNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcFuchsiaStrncmp(fuchsiaNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcFuchsiaStrcoll(fuchsiaNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaStrchr(fuchsiaNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaStrrchr(fuchsiaNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcFuchsiaStrspn(fuchsiaNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcFuchsiaStrcspn(fuchsiaNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaStrdup(fuchsiaNapiAddon, cs.rawAddress.toString()).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaStrpbrk(fuchsiaNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaStrstr(fuchsiaNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strlen(cs: ConstPtr): SizeT =
    wasmLibcFuchsiaStrlen(fuchsiaNapiAddon, cs.rawAddress.toString()).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasmLibcFuchsiaStrnlen(fuchsiaNapiAddon, cs.rawAddress.toString(), maxlen.toLong().toString()).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaStrerror(fuchsiaNapiAddon, n.toInt()).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaStrtok(fuchsiaNapiAddon, s.rawAddress.toString(), t.rawAddress.toString()).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasmLibcFuchsiaStrxfrm(fuchsiaNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasmLibcFuchsiaWcslen(fuchsiaNapiAddon, buf.rawAddress.toString()).toULong().toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasmLibcFuchsiaWcstombs(fuchsiaNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaMemchr(fuchsiaNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaWmemchr(fuchsiaNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcFuchsiaMemcmp(fuchsiaNapiAddon, cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaMemcpy(fuchsiaNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaMemmove(fuchsiaNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaMemset(fuchsiaNapiAddon, dest.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun abs(i: CInt): CInt =
    wasmLibcFuchsiaAbs(fuchsiaNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcFuchsiaLabs(fuchsiaNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcFuchsiaRand(fuchsiaNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcFuchsiaSrand(fuchsiaNapiAddon, seed.toInt())
}

public actual fun getpwnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaGetpwnam(fuchsiaNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getpwuid(uid: UidT): MutPtr =
    MutPtr(wasmLibcFuchsiaGetpwuid(fuchsiaNapiAddon, uid.toInt()).toLong())

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaFprintf(fuchsiaNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaPrintf(fuchsiaNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaSnprintf(fuchsiaNapiAddon, s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaSprintf(fuchsiaNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaFscanf(fuchsiaNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaScanf(fuchsiaNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaSscanf(fuchsiaNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getcharUnlocked(): CInt =
    wasmLibcFuchsiaGetcharUnlocked(fuchsiaNapiAddon).toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    wasmLibcFuchsiaPutcharUnlocked(fuchsiaNapiAddon, c.toInt()).toCInt()

public actual fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    wasmLibcFuchsiaSocket(fuchsiaNapiAddon, domain.toInt(), ty.toInt(), protocol.toInt()).toCInt()

public actual fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    wasmLibcFuchsiaConnect(fuchsiaNapiAddon, socket.toInt(), address.rawAddress.toString(), len.toInt()).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    wasmLibcFuchsiaListen(fuchsiaNapiAddon, socket.toInt(), backlog.toInt()).toCInt()

public actual fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasmLibcFuchsiaAccept(fuchsiaNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()).toCInt()

public actual fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasmLibcFuchsiaGetpeername(fuchsiaNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()).toCInt()

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasmLibcFuchsiaGetsockname(fuchsiaNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()).toCInt()

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    wasmLibcFuchsiaSetsockopt(fuchsiaNapiAddon, socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toString(), optionLen.toInt()).toCInt()

public actual fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    wasmLibcFuchsiaSocketpair(fuchsiaNapiAddon, domain.toInt(), type.toInt(), protocol.toInt(), socketVector.rawAddress.toString()).toCInt()

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    wasmLibcFuchsiaSendto(fuchsiaNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.toInt()).toLong().toIsize()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    wasmLibcFuchsiaShutdown(fuchsiaNapiAddon, socket.toInt(), how.toInt()).toCInt()

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcFuchsiaChmod(fuchsiaNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    wasmLibcFuchsiaFchmod(fuchsiaNapiAddon, fd.toInt(), mode.toInt()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcFuchsiaFstat(fuchsiaNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcFuchsiaMkdir(fuchsiaNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcFuchsiaStat(fuchsiaNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun pclose(stream: MutPtr): CInt =
    wasmLibcFuchsiaPclose(fuchsiaNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaFdopen(fuchsiaNapiAddon, fd.toInt(), mode.rawAddress.toString()).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    wasmLibcFuchsiaFileno(fuchsiaNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaOpen(fuchsiaNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcFuchsiaCreat(fuchsiaNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaFcntl(fuchsiaNapiAddon, fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaOpendir(fuchsiaNapiAddon, dirname.rawAddress.toString()).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaReaddir(fuchsiaNapiAddon, dirp.rawAddress.toString()).toLong())

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasmLibcFuchsiaReaddirR(fuchsiaNapiAddon, dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()).toCInt()

public actual fun closedir(dirp: MutPtr): CInt =
    wasmLibcFuchsiaClosedir(fuchsiaNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    wasmLibcFuchsiaRewinddir(fuchsiaNapiAddon, dirp.rawAddress.toString())
}

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaOpenat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    wasmLibcFuchsiaFchmodat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    wasmLibcFuchsiaFchown(fuchsiaNapiAddon, fd.toInt(), owner.toInt(), group.toInt()).toCInt()

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    wasmLibcFuchsiaFchownat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), owner.toInt(), group.toInt(), flags.toInt()).toCInt()

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasmLibcFuchsiaFstatat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcFuchsiaLinkat(fuchsiaNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcFuchsiaMkdirat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    wasmLibcFuchsiaReadlinkat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), bufsiz.toLong().toString()).toLong().toIsize()

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasmLibcFuchsiaRenameat(fuchsiaNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasmLibcFuchsiaSymlinkat(fuchsiaNapiAddon, target.rawAddress.toString(), newdirfd.toInt(), linkpath.rawAddress.toString()).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasmLibcFuchsiaUnlinkat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasmLibcFuchsiaAccess(fuchsiaNapiAddon, path.rawAddress.toString(), amode.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    wasmLibcFuchsiaAlarm(fuchsiaNapiAddon, seconds.toInt()).toCUint()

public actual fun chdir(dir: ConstPtr): CInt =
    wasmLibcFuchsiaChdir(fuchsiaNapiAddon, dir.rawAddress.toString()).toCInt()

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasmLibcFuchsiaChown(fuchsiaNapiAddon, path.rawAddress.toString(), uid.toInt(), gid.toInt()).toCInt()

public actual fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasmLibcFuchsiaLchown(fuchsiaNapiAddon, path.rawAddress.toString(), uid.toInt(), gid.toInt()).toCInt()

public actual fun close(fd: CInt): CInt =
    wasmLibcFuchsiaClose(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun dup(fd: CInt): CInt =
    wasmLibcFuchsiaDup(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasmLibcFuchsiaDup2(fuchsiaNapiAddon, src.toInt(), dst.toInt()).toCInt()

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaExecl(fuchsiaNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaExecle(fuchsiaNapiAddon, path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaExeclp(fuchsiaNapiAddon, file.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun execv(prog: ConstPtr, argv: ConstPtr): CInt =
    wasmLibcFuchsiaExecv(fuchsiaNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString()).toCInt()

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcFuchsiaExecve(fuchsiaNapiAddon, prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    wasmLibcFuchsiaExecvp(fuchsiaNapiAddon, c.rawAddress.toString(), argv.rawAddress.toString()).toCInt()

public actual fun fork(): PidT =
    wasmLibcFuchsiaFork(fuchsiaNapiAddon)

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasmLibcFuchsiaFpathconf(fuchsiaNapiAddon, filedes.toInt(), name.toInt()).toLong().toCLong()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaGetcwd(fuchsiaNapiAddon, buf.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun getegid(): GidT =
    wasmLibcFuchsiaGetegid(fuchsiaNapiAddon).toUInt()

public actual fun geteuid(): UidT =
    wasmLibcFuchsiaGeteuid(fuchsiaNapiAddon).toUInt()

public actual fun getgid(): GidT =
    wasmLibcFuchsiaGetgid(fuchsiaNapiAddon).toUInt()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    wasmLibcFuchsiaGetgroups(fuchsiaNapiAddon, ngroupsMax.toInt(), groups.rawAddress.toString()).toCInt()

public actual fun getlogin(): MutPtr =
    MutPtr(wasmLibcFuchsiaGetlogin(fuchsiaNapiAddon).toLong())

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasmLibcFuchsiaGetopt(fuchsiaNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstr.rawAddress.toString()).toCInt()

public actual fun getpgid(pid: PidT): PidT =
    wasmLibcFuchsiaGetpgid(fuchsiaNapiAddon, pid)

public actual fun getpgrp(): PidT =
    wasmLibcFuchsiaGetpgrp(fuchsiaNapiAddon)

public actual fun getpid(): PidT =
    wasmLibcFuchsiaGetpid(fuchsiaNapiAddon)

public actual fun getppid(): PidT =
    wasmLibcFuchsiaGetppid(fuchsiaNapiAddon)

public actual fun getuid(): UidT =
    wasmLibcFuchsiaGetuid(fuchsiaNapiAddon).toUInt()

public actual fun isatty(fd: CInt): CInt =
    wasmLibcFuchsiaIsatty(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasmLibcFuchsiaLink(fuchsiaNapiAddon, src.rawAddress.toString(), dst.rawAddress.toString()).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasmLibcFuchsiaLseek(fuchsiaNapiAddon, fd.toInt(), offset.toString(), whence.toInt()).toLong()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasmLibcFuchsiaPathconf(fuchsiaNapiAddon, path.rawAddress.toString(), name.toInt()).toLong().toCLong()

public actual fun pause(): CInt =
    wasmLibcFuchsiaPause(fuchsiaNapiAddon).toCInt()

public actual fun pipe(fds: MutPtr): CInt =
    wasmLibcFuchsiaPipe(fuchsiaNapiAddon, fds.rawAddress.toString()).toCInt()

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasmLibcFuchsiaPosixMemalign(fuchsiaNapiAddon, memptr.rawAddress.toString(), align.toLong().toString(), size.toLong().toString()).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasmLibcFuchsiaRead(fuchsiaNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun rmdir(path: ConstPtr): CInt =
    wasmLibcFuchsiaRmdir(fuchsiaNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun seteuid(uid: UidT): CInt =
    wasmLibcFuchsiaSeteuid(fuchsiaNapiAddon, uid.toInt()).toCInt()

public actual fun setegid(gid: GidT): CInt =
    wasmLibcFuchsiaSetegid(fuchsiaNapiAddon, gid.toInt()).toCInt()

public actual fun setgid(gid: GidT): CInt =
    wasmLibcFuchsiaSetgid(fuchsiaNapiAddon, gid.toInt()).toCInt()

public actual fun setpgid(pid: PidT, pgid: PidT): CInt =
    wasmLibcFuchsiaSetpgid(fuchsiaNapiAddon, pid, pgid).toCInt()

public actual fun setsid(): PidT =
    wasmLibcFuchsiaSetsid(fuchsiaNapiAddon)

public actual fun setuid(uid: UidT): CInt =
    wasmLibcFuchsiaSetuid(fuchsiaNapiAddon, uid.toInt()).toCInt()

public actual fun sleep(secs: CUint): CUint =
    wasmLibcFuchsiaSleep(fuchsiaNapiAddon, secs.toInt()).toCUint()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcFuchsiaNanosleep(fuchsiaNapiAddon, rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun tcgetpgrp(fd: CInt): PidT =
    wasmLibcFuchsiaTcgetpgrp(fuchsiaNapiAddon, fd.toInt())

public actual fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    wasmLibcFuchsiaTcsetpgrp(fuchsiaNapiAddon, fd.toInt(), pgrp).toCInt()

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaTtyname(fuchsiaNapiAddon, fd.toInt()).toLong())

public actual fun unlink(c: ConstPtr): CInt =
    wasmLibcFuchsiaUnlink(fuchsiaNapiAddon, c.rawAddress.toString()).toCInt()

public actual fun wait(status: MutPtr): PidT =
    wasmLibcFuchsiaWait(fuchsiaNapiAddon, status.rawAddress.toString())

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    wasmLibcFuchsiaWaitpid(fuchsiaNapiAddon, pid, status.rawAddress.toString(), options.toInt())

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasmLibcFuchsiaWrite(fuchsiaNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    wasmLibcFuchsiaPread(fuchsiaNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    wasmLibcFuchsiaPwrite(fuchsiaNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun umask(mask: ModeT): ModeT =
    wasmLibcFuchsiaUmask(fuchsiaNapiAddon, mask.toInt()).toUInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    wasmLibcFuchsiaUtime(fuchsiaNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    wasmLibcFuchsiaKill(fuchsiaNapiAddon, pid, sig.toInt()).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcFuchsiaMlock(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcFuchsiaMunlock(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    wasmLibcFuchsiaMlockall(fuchsiaNapiAddon, flags.toInt()).toCInt()

public actual fun munlockall(): CInt =
    wasmLibcFuchsiaMunlockall(fuchsiaNapiAddon).toCInt()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasmLibcFuchsiaMmap(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasmLibcFuchsiaMunmap(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun ifNametoindex(ifname: ConstPtr): CUint =
    wasmLibcFuchsiaIfNametoindex(fuchsiaNapiAddon, ifname.rawAddress.toString()).toCUint()

public actual fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaIfIndextoname(fuchsiaNapiAddon, ifindex.toInt(), ifname.rawAddress.toString()).toLong())

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcFuchsiaLstat(fuchsiaNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fsync(fd: CInt): CInt =
    wasmLibcFuchsiaFsync(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    wasmLibcFuchsiaSetenv(fuchsiaNapiAddon, name.rawAddress.toString(), value.rawAddress.toString(), overwrite.toInt()).toCInt()

public actual fun unsetenv(name: ConstPtr): CInt =
    wasmLibcFuchsiaUnsetenv(fuchsiaNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasmLibcFuchsiaSymlink(fuchsiaNapiAddon, path1.rawAddress.toString(), path2.rawAddress.toString()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasmLibcFuchsiaFtruncate(fuchsiaNapiAddon, fd.toInt(), length.toString()).toCInt()

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasmLibcFuchsiaSignal(fuchsiaNapiAddon, signum.toInt(), handler.toLong().toString()).toULong().toUsize()

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaRealpath(fuchsiaNapiAddon, pathname.rawAddress.toString(), resolved.rawAddress.toString()).toLong())

public actual fun flock(fd: CInt, operation: CInt): CInt =
    wasmLibcFuchsiaFlock(fuchsiaNapiAddon, fd.toInt(), operation.toInt()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcFuchsiaGettimeofday(fuchsiaNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    wasmLibcFuchsiaTimes(fuchsiaNapiAddon, buf.rawAddress.toString()).toLong().toCLong()

public actual fun pthreadSelf(): PthreadT =
    wasmLibcFuchsiaPthreadSelf(fuchsiaNapiAddon).toULong().toCUlong()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasmLibcFuchsiaPthreadJoin(fuchsiaNapiAddon, native.toLong().toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasmLibcFuchsiaPthreadExit(fuchsiaNapiAddon, value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadAttrInit(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadAttrDestroy(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasmLibcFuchsiaPthreadAttrGetstacksize(fuchsiaNapiAddon, attr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasmLibcFuchsiaPthreadAttrSetstacksize(fuchsiaNapiAddon, attr.rawAddress.toString(), stackSize.toLong().toString()).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasmLibcFuchsiaPthreadAttrSetdetachstate(fuchsiaNapiAddon, attr.rawAddress.toString(), state.toInt()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasmLibcFuchsiaPthreadDetach(fuchsiaNapiAddon, thread.toLong().toString()).toCInt()

public actual fun schedYield(): CInt =
    wasmLibcFuchsiaSchedYield(fuchsiaNapiAddon).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasmLibcFuchsiaPthreadKeyCreate(fuchsiaNapiAddon, key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasmLibcFuchsiaPthreadKeyDelete(fuchsiaNapiAddon, key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasmLibcFuchsiaPthreadGetspecific(fuchsiaNapiAddon, key.toInt()).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasmLibcFuchsiaPthreadSetspecific(fuchsiaNapiAddon, key.toInt(), value.rawAddress.toString()).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasmLibcFuchsiaPthreadMutexInit(fuchsiaNapiAddon, lock.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadMutexDestroy(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadMutexLock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadMutexTrylock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadMutexUnlock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadMutexattrInit(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadMutexattrDestroy(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasmLibcFuchsiaPthreadMutexattrSettype(fuchsiaNapiAddon, attr.rawAddress.toString(), type.toInt()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasmLibcFuchsiaPthreadCondInit(fuchsiaNapiAddon, cond.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCondWait(fuchsiaNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString()).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcFuchsiaPthreadCondTimedwait(fuchsiaNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCondSignal(fuchsiaNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCondBroadcast(fuchsiaNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCondDestroy(fuchsiaNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCondattrInit(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCondattrDestroy(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockInit(fuchsiaNapiAddon, lock.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockDestroy(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockRdlock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockTryrdlock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockWrlock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockTrywrlock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockUnlock(fuchsiaNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockattrInit(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadRwlockattrDestroy(fuchsiaNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasmLibcFuchsiaPthreadGetnameNp(fuchsiaNapiAddon, thread.toLong().toString(), name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasmLibcFuchsiaPthreadSetnameNp(fuchsiaNapiAddon, thread.toLong().toString(), name.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcFuchsiaStrerrorR(fuchsiaNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasmLibcFuchsiaGetsockopt(fuchsiaNapiAddon, sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()).toCInt()

public actual fun raise(signum: CInt): CInt =
    wasmLibcFuchsiaRaise(fuchsiaNapiAddon, signum.toInt()).toCInt()

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    wasmLibcFuchsiaSigaction(fuchsiaNapiAddon, signum.toInt(), act.rawAddress.toString(), oldact.rawAddress.toString()).toCInt()

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    wasmLibcFuchsiaUtimes(fuchsiaNapiAddon, filename.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaDlopen(fuchsiaNapiAddon, filename.rawAddress.toString(), flag.toInt()).toLong())

public actual fun dlerror(): MutPtr =
    MutPtr(wasmLibcFuchsiaDlerror(fuchsiaNapiAddon).toLong())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaDlsym(fuchsiaNapiAddon, handle.rawAddress.toString(), symbol.rawAddress.toString()).toLong())

public actual fun dlclose(handle: MutPtr): CInt =
    wasmLibcFuchsiaDlclose(fuchsiaNapiAddon, handle.rawAddress.toString()).toCInt()

public actual fun dladdr(addr: ConstPtr, info: MutPtr): CInt =
    wasmLibcFuchsiaDladdr(fuchsiaNapiAddon, addr.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    wasmLibcFuchsiaGetaddrinfo(fuchsiaNapiAddon, node.rawAddress.toString(), service.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString()).toCInt()

public actual fun freeaddrinfo(res: MutPtr) {
    wasmLibcFuchsiaFreeaddrinfo(fuchsiaNapiAddon, res.rawAddress.toString())
}

public actual fun gaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr(wasmLibcFuchsiaGaiStrerror(fuchsiaNapiAddon, errcode.toInt()).toLong())

public actual fun resInit(): CInt =
    wasmLibcFuchsiaResInit(fuchsiaNapiAddon).toCInt()

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaGmtimeR(fuchsiaNapiAddon, timeP.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaLocaltimeR(fuchsiaNapiAddon, timeP.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun mktime(tm: MutPtr): TimeT =
    wasmLibcFuchsiaMktime(fuchsiaNapiAddon, tm.rawAddress.toString()).toLong().toCLong()

public actual fun time(time: MutPtr): TimeT =
    wasmLibcFuchsiaTime(fuchsiaNapiAddon, time.rawAddress.toString()).toLong().toCLong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaGmtime(fuchsiaNapiAddon, timeP.rawAddress.toString()).toLong())

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaLocaltime(fuchsiaNapiAddon, timeP.rawAddress.toString()).toLong())

public actual fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcFuchsiaMknod(fuchsiaNapiAddon, pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcFuchsiaUname(fuchsiaNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    wasmLibcFuchsiaGethostname(fuchsiaNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaGetservbyname(fuchsiaNapiAddon, name.rawAddress.toString(), proto.rawAddress.toString()).toLong())

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaGetprotobyname(fuchsiaNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaGetprotobynumber(fuchsiaNapiAddon, proto.toInt()).toLong())

public actual fun usleep(secs: CUint): CInt =
    wasmLibcFuchsiaUsleep(fuchsiaNapiAddon, secs.toInt()).toCInt()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasmLibcFuchsiaSend(fuchsiaNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    wasmLibcFuchsiaRecv(fuchsiaNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun putenv(string: MutPtr): CInt =
    wasmLibcFuchsiaPutenv(fuchsiaNapiAddon, string.rawAddress.toString()).toCInt()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasmLibcFuchsiaPoll(fuchsiaNapiAddon, fds.rawAddress.toString(), nfds.toLong().toString(), timeout.toInt()).toCInt()

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    wasmLibcFuchsiaSelect(fuchsiaNapiAddon, nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaSetlocale(fuchsiaNapiAddon, category.toInt(), locale.rawAddress.toString()).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr(wasmLibcFuchsiaLocaleconv(fuchsiaNapiAddon).toLong())

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcFuchsiaSemDestroy(fuchsiaNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semWait(sem: MutPtr): CInt =
    wasmLibcFuchsiaSemWait(fuchsiaNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semTrywait(sem: MutPtr): CInt =
    wasmLibcFuchsiaSemTrywait(fuchsiaNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semPost(sem: MutPtr): CInt =
    wasmLibcFuchsiaSemPost(fuchsiaNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcFuchsiaSemInit(fuchsiaNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun statvfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcFuchsiaStatvfs(fuchsiaNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatvfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcFuchsiaFstatvfs(fuchsiaNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    wasmLibcFuchsiaReadlink(fuchsiaNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString(), bufsz.toLong().toString()).toLong().toIsize()

public actual fun sigemptyset(set: MutPtr): CInt =
    wasmLibcFuchsiaSigemptyset(fuchsiaNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasmLibcFuchsiaSigaddset(fuchsiaNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    wasmLibcFuchsiaSigfillset(fuchsiaNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasmLibcFuchsiaSigdelset(fuchsiaNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasmLibcFuchsiaSigismember(fuchsiaNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcFuchsiaSigprocmask(fuchsiaNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    wasmLibcFuchsiaSigpending(fuchsiaNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun timegm(tm: MutPtr): TimeT =
    wasmLibcFuchsiaTimegm(fuchsiaNapiAddon, tm.rawAddress.toString()).toLong().toCLong()

public actual fun getsid(pid: PidT): PidT =
    wasmLibcFuchsiaGetsid(fuchsiaNapiAddon, pid)

public actual fun sysconf(name: CInt): CLong =
    wasmLibcFuchsiaSysconf(fuchsiaNapiAddon, name.toInt()).toLong().toCLong()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcFuchsiaMkfifo(fuchsiaNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcFuchsiaPselect(fuchsiaNapiAddon, nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasmLibcFuchsiaFseeko(fuchsiaNapiAddon, stream.rawAddress.toString(), offset.toString(), whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    wasmLibcFuchsiaFtello(fuchsiaNapiAddon, stream.rawAddress.toString()).toLong()

public actual fun tcdrain(fd: CInt): CInt =
    wasmLibcFuchsiaTcdrain(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun cfgetispeed(termios: ConstPtr): SpeedT =
    wasmLibcFuchsiaCfgetispeed(fuchsiaNapiAddon, termios.rawAddress.toString()).toCUint()

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    wasmLibcFuchsiaCfgetospeed(fuchsiaNapiAddon, termios.rawAddress.toString()).toCUint()

public actual fun cfmakeraw(termios: MutPtr) {
    wasmLibcFuchsiaCfmakeraw(fuchsiaNapiAddon, termios.rawAddress.toString())
}

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcFuchsiaCfsetispeed(fuchsiaNapiAddon, termios.rawAddress.toString(), speed.toInt()).toCInt()

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcFuchsiaCfsetospeed(fuchsiaNapiAddon, termios.rawAddress.toString(), speed.toInt()).toCInt()

public actual fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcFuchsiaCfsetspeed(fuchsiaNapiAddon, termios.rawAddress.toString(), speed.toInt()).toCInt()

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    wasmLibcFuchsiaTcgetattr(fuchsiaNapiAddon, fd.toInt(), termios.rawAddress.toString()).toCInt()

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    wasmLibcFuchsiaTcsetattr(fuchsiaNapiAddon, fd.toInt(), optionalActions.toInt(), termios.rawAddress.toString()).toCInt()

public actual fun tcflow(fd: CInt, action: CInt): CInt =
    wasmLibcFuchsiaTcflow(fuchsiaNapiAddon, fd.toInt(), action.toInt()).toCInt()

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    wasmLibcFuchsiaTcflush(fuchsiaNapiAddon, fd.toInt(), action.toInt()).toCInt()

public actual fun tcgetsid(fd: CInt): PidT =
    wasmLibcFuchsiaTcgetsid(fuchsiaNapiAddon, fd.toInt())

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    wasmLibcFuchsiaTcsendbreak(fuchsiaNapiAddon, fd.toInt(), duration.toInt()).toCInt()

public actual fun mkstemp(template: MutPtr): CInt =
    wasmLibcFuchsiaMkstemp(fuchsiaNapiAddon, template.rawAddress.toString()).toCInt()

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaMkdtemp(fuchsiaNapiAddon, template.rawAddress.toString()).toLong())

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaTmpnam(fuchsiaNapiAddon, ptr.rawAddress.toString()).toLong())

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    wasmLibcFuchsiaOpenlog(fuchsiaNapiAddon, ident.rawAddress.toString(), logopt.toInt(), facility.toInt())
}

public actual fun closelog() {
    wasmLibcFuchsiaCloselog(fuchsiaNapiAddon)
}

public actual fun setlogmask(maskpri: CInt): CInt =
    wasmLibcFuchsiaSetlogmask(fuchsiaNapiAddon, maskpri.toInt()).toCInt()

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcFuchsiaSyslog(fuchsiaNapiAddon, priority.toInt(), message.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun grantpt(fd: CInt): CInt =
    wasmLibcFuchsiaGrantpt(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun posixOpenpt(flags: CInt): CInt =
    wasmLibcFuchsiaPosixOpenpt(fuchsiaNapiAddon, flags.toInt()).toCInt()

public actual fun ptsname(fd: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaPtsname(fuchsiaNapiAddon, fd.toInt()).toLong())

public actual fun unlockpt(fd: CInt): CInt =
    wasmLibcFuchsiaUnlockpt(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcFuchsiaFdatasync(fuchsiaNapiAddon, fd.toInt()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcFuchsiaClockGetres(fuchsiaNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcFuchsiaClockGettime(fuchsiaNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcFuchsiaClockSettime(fuchsiaNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcFuchsiaDirfd(fuchsiaNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasmLibcFuchsiaPthreadGetattrNp(fuchsiaNapiAddon, native.toLong().toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcFuchsiaPthreadAttrGetstack(fuchsiaNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaMemalign(fuchsiaNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    wasmLibcFuchsiaSetgroups(fuchsiaNapiAddon, ngroups.toLong().toString(), ptr.rawAddress.toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcFuchsiaPipe2(fuchsiaNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcFuchsiaStatfs(fuchsiaNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcFuchsiaFstatfs(fuchsiaNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcFuchsiaMemrchr(fuchsiaNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcFuchsiaPosixFadvise(fuchsiaNapiAddon, fd.toInt(), offset.toString(), len.toString(), advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcFuchsiaFutimens(fuchsiaNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcFuchsiaUtimensat(fuchsiaNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcFuchsiaDuplocale(fuchsiaNapiAddon, base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcFuchsiaFreelocale(fuchsiaNapiAddon, loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcFuchsiaNewlocale(fuchsiaNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcFuchsiaUselocale(fuchsiaNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaFdopendir(fuchsiaNapiAddon, fd.toInt()).toLong())

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcFuchsiaMknodat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCondattrGetclock(fuchsiaNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcFuchsiaPthreadCondattrSetclock(fuchsiaNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasmLibcFuchsiaAccept4(fuchsiaNapiAddon, fd.toInt(), addr.rawAddress.toString(), len.rawAddress.toString(), flg.toInt()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcFuchsiaPtsnameR(fuchsiaNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun clearenv(): CInt =
    wasmLibcFuchsiaClearenv(fuchsiaNapiAddon).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcFuchsiaWaitid(fuchsiaNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun setreuid(ruid: UidT, euid: UidT): CInt =
    wasmLibcFuchsiaSetreuid(fuchsiaNapiAddon, ruid.toInt(), euid.toInt()).toCInt()

public actual fun setregid(rgid: GidT, egid: GidT): CInt =
    wasmLibcFuchsiaSetregid(fuchsiaNapiAddon, rgid.toInt(), egid.toInt()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasmLibcFuchsiaGetresuid(fuchsiaNapiAddon, ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasmLibcFuchsiaGetresgid(fuchsiaNapiAddon, rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    wasmLibcFuchsiaAcct(fuchsiaNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    wasmLibcFuchsiaBrk(fuchsiaNapiAddon, addr.rawAddress.toString()).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasmLibcFuchsiaSetresgid(fuchsiaNapiAddon, rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasmLibcFuchsiaSetresuid(fuchsiaNapiAddon, ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasmLibcFuchsiaOpenpty(fuchsiaNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcFuchsiaExecvpe(fuchsiaNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcFuchsiaFexecve(fuchsiaNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaIoctl(fuchsiaNapiAddon, fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcFuchsiaLutimes(fuchsiaNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun setpwent() {
    wasmLibcFuchsiaSetpwent(fuchsiaNapiAddon)
}

public actual fun endpwent() {
    wasmLibcFuchsiaEndpwent(fuchsiaNapiAddon)
}

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcFuchsiaGetpwent(fuchsiaNapiAddon).toLong())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcFuchsiaShmOpen(fuchsiaNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcFuchsiaShmget(fuchsiaNapiAddon, key.toInt(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcFuchsiaShmat(fuchsiaNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcFuchsiaShmdt(fuchsiaNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcFuchsiaShmctl(fuchsiaNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasmLibcFuchsiaFtok(fuchsiaNapiAddon, pathname.rawAddress.toString(), projId.toInt()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    wasmLibcFuchsiaSemget(fuchsiaNapiAddon, key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasmLibcFuchsiaSemop(fuchsiaNapiAddon, semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaSemctl(fuchsiaNapiAddon, semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcFuchsiaMsgctl(fuchsiaNapiAddon, msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasmLibcFuchsiaMsgget(fuchsiaNapiAddon, key.toInt(), msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasmLibcFuchsiaMsgrcv(fuchsiaNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()).toLong().toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasmLibcFuchsiaMsgsnd(fuchsiaNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcFuchsiaMprotect(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcFuchsiaErrnoLocation(fuchsiaNapiAddon).toLong())

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcFuchsiaFallocate(fuchsiaNapiAddon, fd.toInt(), mode.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcFuchsiaPosixFallocate(fuchsiaNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun readahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT =
    wasmLibcFuchsiaReadahead(fuchsiaNapiAddon, fd.toInt(), offset.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    wasmLibcFuchsiaSignalfd(fuchsiaNapiAddon, fd.toInt(), mask.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    wasmLibcFuchsiaTimerfdCreate(fuchsiaNapiAddon, clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasmLibcFuchsiaTimerfdGettime(fuchsiaNapiAddon, fd.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcFuchsiaTimerfdSettime(fuchsiaNapiAddon, fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcFuchsiaPwritev(fuchsiaNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcFuchsiaPreadv(fuchsiaNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun quotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt =
    wasmLibcFuchsiaQuotactl(fuchsiaNapiAddon, cmd.toInt(), special.rawAddress.toString(), id.toInt(), data.rawAddress.toString()).toCInt()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasmLibcFuchsiaDup3(fuchsiaNapiAddon, oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcFuchsiaMkostemp(fuchsiaNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcFuchsiaMkostemps(fuchsiaNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcFuchsiaSigtimedwait(fuchsiaNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcFuchsiaSigwaitinfo(fuchsiaNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasmLibcFuchsiaNlLanginfoL(fuchsiaNapiAddon, item.toInt(), locale.rawAddress.toString()).toLong())

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcFuchsiaGetnameinfo(fuchsiaNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun reboot(howTo: CInt): CInt =
    wasmLibcFuchsiaReboot(fuchsiaNapiAddon, howTo.toInt()).toCInt()

public actual fun setfsgid(gid: GidT): CInt =
    wasmLibcFuchsiaSetfsgid(fuchsiaNapiAddon, gid.toInt()).toCInt()

public actual fun setfsuid(uid: UidT): CInt =
    wasmLibcFuchsiaSetfsuid(fuchsiaNapiAddon, uid.toInt()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcFuchsiaMkfifoat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcFuchsiaIfNameindex(fuchsiaNapiAddon).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcFuchsiaIfFreenameindex(fuchsiaNapiAddon, ptr.rawAddress.toString())
}

public actual fun syncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt =
    wasmLibcFuchsiaSyncFileRange(fuchsiaNapiAddon, fd.toInt(), offset.toString(), nbytes.toString(), flags.toInt()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasmLibcFuchsiaGetifaddrs(fuchsiaNapiAddon, ifap.rawAddress.toString()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    wasmLibcFuchsiaFreeifaddrs(fuchsiaNapiAddon, ifa.rawAddress.toString())
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcFuchsiaGlob(fuchsiaNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcFuchsiaGlobfree(fuchsiaNapiAddon, pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcFuchsiaPosixMadvise(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcFuchsiaShmUnlink(fuchsiaNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcFuchsiaSeekdir(fuchsiaNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcFuchsiaTelldir(fuchsiaNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcFuchsiaMadvise(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcFuchsiaMsync(fuchsiaNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcFuchsiaRecvfrom(fuchsiaNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcFuchsiaMkstemps(fuchsiaNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasmLibcFuchsiaFutimes(fuchsiaNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcFuchsiaNlLanginfo(fuchsiaNapiAddon, item.toInt()).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcFuchsiaBind(fuchsiaNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcFuchsiaWritev(fuchsiaNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcFuchsiaReadv(fuchsiaNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcFuchsiaSendmsg(fuchsiaNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcFuchsiaRecvmsg(fuchsiaNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasmLibcFuchsiaGetdomainname(fuchsiaNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcFuchsiaSetdomainname(fuchsiaNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun vhangup(): CInt =
    wasmLibcFuchsiaVhangup(fuchsiaNapiAddon).toCInt()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasmLibcFuchsiaSendmmsg(fuchsiaNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasmLibcFuchsiaRecvmmsg(fuchsiaNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun sync() {
    wasmLibcFuchsiaSync(fuchsiaNapiAddon)
}

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    wasmLibcFuchsiaSyscall(fuchsiaNapiAddon, num.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toCLong()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcFuchsiaSchedGetaffinity(fuchsiaNapiAddon, pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcFuchsiaSchedSetaffinity(fuchsiaNapiAddon, pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    wasmLibcFuchsiaUmount(fuchsiaNapiAddon, target.rawAddress.toString()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcFuchsiaSchedGetPriorityMax(fuchsiaNapiAddon, policy.toInt()).toCInt()

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    wasmLibcFuchsiaTee(fuchsiaNapiAddon, fdIn.toInt(), fdOut.toInt(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcFuchsiaSettimeofday(fuchsiaNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasmLibcFuchsiaSplice(fuchsiaNapiAddon, fdIn.toInt(), offIn.rawAddress.toString(), fdOut.toInt(), offOut.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasmLibcFuchsiaEventfd(fuchsiaNapiAddon, initval.toInt(), flags.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasmLibcFuchsiaSchedRrGetInterval(fuchsiaNapiAddon, pid, tp.rawAddress.toString()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcFuchsiaSemTimedwait(fuchsiaNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcFuchsiaSemGetvalue(fuchsiaNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcFuchsiaSchedSetparam(fuchsiaNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun swapoff(puath: ConstPtr): CInt =
    wasmLibcFuchsiaSwapoff(fuchsiaNapiAddon, puath.rawAddress.toString()).toCInt()

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    wasmLibcFuchsiaVmsplice(fuchsiaNapiAddon, fd.toInt(), iov.rawAddress.toString(), nrSegs.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    wasmLibcFuchsiaMount(fuchsiaNapiAddon, src.rawAddress.toString(), target.rawAddress.toString(), fstype.rawAddress.toString(), flags.toLong().toString(), data.rawAddress.toString()).toCInt()

public actual fun personality(persona: CUlong): CInt =
    wasmLibcFuchsiaPersonality(fuchsiaNapiAddon, persona.toLong().toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcFuchsiaSchedGetparam(fuchsiaNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcFuchsiaPpoll(fuchsiaNapiAddon, fds.rawAddress.toString(), nfds.toLong().toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcFuchsiaPthreadMutexTimedlock(fuchsiaNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    wasmLibcFuchsiaClone(fuchsiaNapiAddon, cb.rawAddress.toString(), childStack.rawAddress.toString(), flags.toInt(), arg.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcFuchsiaSchedGetscheduler(fuchsiaNapiAddon, pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcFuchsiaClockNanosleep(fuchsiaNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcFuchsiaPthreadAttrGetguardsize(fuchsiaNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcFuchsiaPthreadAttrSetguardsize(fuchsiaNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcFuchsiaSethostname(fuchsiaNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcFuchsiaSchedGetPriorityMin(fuchsiaNapiAddon, policy.toInt()).toCInt()

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    wasmLibcFuchsiaUmount2(fuchsiaNapiAddon, target.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    wasmLibcFuchsiaSwapon(fuchsiaNapiAddon, path.rawAddress.toString(), swapflags.toInt()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcFuchsiaSchedSetscheduler(fuchsiaNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcFuchsiaSigsuspend(fuchsiaNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcFuchsiaGetgrgidR(fuchsiaNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcFuchsiaSigaltstack(fuchsiaNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcFuchsiaSemClose(fuchsiaNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcFuchsiaGetdtablesize(fuchsiaNapiAddon).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcFuchsiaGetgrnamR(fuchsiaNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasmLibcFuchsiaInitgroups(fuchsiaNapiAddon, user.rawAddress.toString(), group.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcFuchsiaPthreadSigmask(fuchsiaNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcFuchsiaSemOpen(fuchsiaNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaGetgrnam(fuchsiaNapiAddon, name.rawAddress.toString()).toLong())

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcFuchsiaPthreadCancel(fuchsiaNapiAddon, thread.toLong().toString()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcFuchsiaPthreadKill(fuchsiaNapiAddon, thread.toLong().toString(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcFuchsiaSemUnlink(fuchsiaNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcFuchsiaDaemon(fuchsiaNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcFuchsiaGetpwnamR(fuchsiaNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcFuchsiaGetpwuidR(fuchsiaNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcFuchsiaSigwait(fuchsiaNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcFuchsiaPthreadAtfork(fuchsiaNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcFuchsiaGetgrgid(fuchsiaNapiAddon, gid.toInt()).toLong())

public actual fun setgrent() {
    wasmLibcFuchsiaSetgrent(fuchsiaNapiAddon)
}

public actual fun endgrent() {
    wasmLibcFuchsiaEndgrent(fuchsiaNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcFuchsiaGetgrent(fuchsiaNapiAddon).toLong())

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcFuchsiaGetgrouplist(fuchsiaNapiAddon, user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcFuchsiaPopen(fuchsiaNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcFuchsiaFaccessat(fuchsiaNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcFuchsiaPthreadCreate(fuchsiaNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcFuchsiaDlIteratePhdr(fuchsiaNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()
