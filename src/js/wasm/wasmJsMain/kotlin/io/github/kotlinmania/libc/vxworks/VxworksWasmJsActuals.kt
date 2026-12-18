@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.vxworks

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.vxworks.aarch64.WcharT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadVxworksNapiAddon(): JsAny?

private val vxworksNapiAddon: JsAny? = loadVxworksNapiAddon()

@JsFun("(addon, p0) => addon.libcVxworksIsalnum(p0)")
private external fun wasmLibcVxworksIsalnum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsalpha(p0)")
private external fun wasmLibcVxworksIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIscntrl(p0)")
private external fun wasmLibcVxworksIscntrl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsdigit(p0)")
private external fun wasmLibcVxworksIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsgraph(p0)")
private external fun wasmLibcVxworksIsgraph(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIslower(p0)")
private external fun wasmLibcVxworksIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsprint(p0)")
private external fun wasmLibcVxworksIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIspunct(p0)")
private external fun wasmLibcVxworksIspunct(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsspace(p0)")
private external fun wasmLibcVxworksIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsupper(p0)")
private external fun wasmLibcVxworksIsupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsxdigit(p0)")
private external fun wasmLibcVxworksIsxdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksIsblank(p0)")
private external fun wasmLibcVxworksIsblank(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksTolower(p0)")
private external fun wasmLibcVxworksTolower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksToupper(p0)")
private external fun wasmLibcVxworksToupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFopen(p0, p1)")
private external fun wasmLibcVxworksFopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksFreopen(p0, p1, p2)")
private external fun wasmLibcVxworksFreopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcVxworksFflush(p0)")
private external fun wasmLibcVxworksFflush(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksFclose(p0)")
private external fun wasmLibcVxworksFclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksRemove(p0)")
private external fun wasmLibcVxworksRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksRename(p0, p1)")
private external fun wasmLibcVxworksRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcVxworksTmpfile()")
private external fun wasmLibcVxworksTmpfile(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksSetvbuf(p0, p1, p2, p3)")
private external fun wasmLibcVxworksSetvbuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSetbuf(p0, p1)")
private external fun wasmLibcVxworksSetbuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon) => addon.libcVxworksGetchar()")
private external fun wasmLibcVxworksGetchar(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksPutchar(p0)")
private external fun wasmLibcVxworksPutchar(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksFgetc(p0)")
private external fun wasmLibcVxworksFgetc(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksFgets(p0, p1, p2)")
private external fun wasmLibcVxworksFgets(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksFputc(p0, p1)")
private external fun wasmLibcVxworksFputc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFputs(p0, p1)")
private external fun wasmLibcVxworksFputs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPuts(p0)")
private external fun wasmLibcVxworksPuts(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksUngetc(p0, p1)")
private external fun wasmLibcVxworksUngetc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksFread(p0, p1, p2, p3)")
private external fun wasmLibcVxworksFread(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksFwrite(p0, p1, p2, p3)")
private external fun wasmLibcVxworksFwrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksFseek(p0, p1, p2)")
private external fun wasmLibcVxworksFseek(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksFtell(p0)")
private external fun wasmLibcVxworksFtell(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksRewind(p0)")
private external fun wasmLibcVxworksRewind(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcVxworksFgetpos(p0, p1)")
private external fun wasmLibcVxworksFgetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFsetpos(p0, p1)")
private external fun wasmLibcVxworksFsetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksFeof(p0)")
private external fun wasmLibcVxworksFeof(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksFerror(p0)")
private external fun wasmLibcVxworksFerror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPerror(p0)")
private external fun wasmLibcVxworksPerror(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcVxworksAtof(p0)")
private external fun wasmLibcVxworksAtof(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0) => addon.libcVxworksAtoi(p0)")
private external fun wasmLibcVxworksAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksAtol(p0)")
private external fun wasmLibcVxworksAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksAtoll(p0)")
private external fun wasmLibcVxworksAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrtod(p0, p1)")
private external fun wasmLibcVxworksStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcVxworksStrtof(p0, p1)")
private external fun wasmLibcVxworksStrtof(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrtol(p0, p1, p2)")
private external fun wasmLibcVxworksStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrtoll(p0, p1, p2)")
private external fun wasmLibcVxworksStrtoll(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrtoul(p0, p1, p2)")
private external fun wasmLibcVxworksStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrtoull(p0, p1, p2)")
private external fun wasmLibcVxworksStrtoull(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcVxworksCalloc(p0, p1)")
private external fun wasmLibcVxworksCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksMalloc(p0)")
private external fun wasmLibcVxworksMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksRealloc(p0, p1)")
private external fun wasmLibcVxworksRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksFree(p0)")
private external fun wasmLibcVxworksFree(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcVxworksAbort()")
private external fun wasmLibcVxworksAbort(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcVxworksExit(p0)")
private external fun wasmLibcVxworksExit(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcVxworksAtexit(p0)")
private external fun wasmLibcVxworksAtexit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksSystem(p0)")
private external fun wasmLibcVxworksSystem(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksGetenv(p0)")
private external fun wasmLibcVxworksGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksCfgetospeed(p0)")
private external fun wasmLibcVxworksCfgetospeed(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksCfmakeraw(p0)")
private external fun wasmLibcVxworksCfmakeraw(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksCfsetispeed(p0, p1)")
private external fun wasmLibcVxworksCfsetispeed(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksCfsetospeed(p0, p1)")
private external fun wasmLibcVxworksCfsetospeed(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksStrcpy(p0, p1)")
private external fun wasmLibcVxworksStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrncpy(p0, p1, p2)")
private external fun wasmLibcVxworksStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrcat(p0, p1)")
private external fun wasmLibcVxworksStrcat(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrncat(p0, p1, p2)")
private external fun wasmLibcVxworksStrncat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrcmp(p0, p1)")
private external fun wasmLibcVxworksStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrncmp(p0, p1, p2)")
private external fun wasmLibcVxworksStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksStrcoll(p0, p1)")
private external fun wasmLibcVxworksStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksStrchr(p0, p1)")
private external fun wasmLibcVxworksStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrrchr(p0, p1)")
private external fun wasmLibcVxworksStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrspn(p0, p1)")
private external fun wasmLibcVxworksStrspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrcspn(p0, p1)")
private external fun wasmLibcVxworksStrcspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksStrdup(p0)")
private external fun wasmLibcVxworksStrdup(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrpbrk(p0, p1)")
private external fun wasmLibcVxworksStrpbrk(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrstr(p0, p1)")
private external fun wasmLibcVxworksStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrcasecmp(p0, p1)")
private external fun wasmLibcVxworksStrcasecmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrncasecmp(p0, p1, p2)")
private external fun wasmLibcVxworksStrncasecmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcVxworksStrlen(p0)")
private external fun wasmLibcVxworksStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrnlen(p0, p1)")
private external fun wasmLibcVxworksStrnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksStrerror(p0)")
private external fun wasmLibcVxworksStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcVxworksStrtok(p0, p1)")
private external fun wasmLibcVxworksStrtok(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrxfrm(p0, p1, p2)")
private external fun wasmLibcVxworksStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcVxworksWcslen(p0)")
private external fun wasmLibcVxworksWcslen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksWcstombs(p0, p1, p2)")
private external fun wasmLibcVxworksWcstombs(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMemchr(p0, p1, p2)")
private external fun wasmLibcVxworksMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksWmemchr(p0, p1, p2)")
private external fun wasmLibcVxworksWmemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMemcmp(p0, p1, p2)")
private external fun wasmLibcVxworksMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMemcpy(p0, p1, p2)")
private external fun wasmLibcVxworksMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksMemccpy(p0, p1, p2, p3)")
private external fun wasmLibcVxworksMemccpy(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMemmove(p0, p1, p2)")
private external fun wasmLibcVxworksMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMemset(p0, p1, p2)")
private external fun wasmLibcVxworksMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksAlignedAlloc(p0, p1)")
private external fun wasmLibcVxworksAlignedAlloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksUname(p0)")
private external fun wasmLibcVxworksUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksTimes(p0)")
private external fun wasmLibcVxworksTimes(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksTcflush(p0, p1)")
private external fun wasmLibcVxworksTcflush(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksPclose(p0)")
private external fun wasmLibcVxworksPclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksMkdtemp(p0)")
private external fun wasmLibcVxworksMkdtemp(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcVxworksLinkat(p0, p1, p2, p3, p4)")
private external fun wasmLibcVxworksLinkat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksUnlinkat(p0, p1, p2)")
private external fun wasmLibcVxworksUnlinkat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksGetprotobyname(p0)")
private external fun wasmLibcVxworksGetprotobyname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksGetprotobynumber(p0)")
private external fun wasmLibcVxworksGetprotobynumber(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcVxworksGetservbyname(p0, p1)")
private external fun wasmLibcVxworksGetservbyname(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcVxworksFchownat(p0, p1, p2, p3, p4)")
private external fun wasmLibcVxworksFchownat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksFprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksFprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcVxworksPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcVxworksPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcVxworksSnprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcVxworksSnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksSprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksSprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksFscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksFscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcVxworksScanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcVxworksScanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksSscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksSscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcVxworksGetcharUnlocked()")
private external fun wasmLibcVxworksGetcharUnlocked(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksPutcharUnlocked(p0)")
private external fun wasmLibcVxworksPutcharUnlocked(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksStat(p0, p1)")
private external fun wasmLibcVxworksStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFdopen(p0, p1)")
private external fun wasmLibcVxworksFdopen(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksFileno(p0)")
private external fun wasmLibcVxworksFileno(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksCreat(p0, p1)")
private external fun wasmLibcVxworksCreat(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksRewinddir(p0)")
private external fun wasmLibcVxworksRewinddir(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksFchown(p0, p1, p2)")
private external fun wasmLibcVxworksFchown(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksAccess(p0, p1)")
private external fun wasmLibcVxworksAccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksAlarm(p0)")
private external fun wasmLibcVxworksAlarm(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksFchdir(p0)")
private external fun wasmLibcVxworksFchdir(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksChown(p0, p1, p2)")
private external fun wasmLibcVxworksChown(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFpathconf(p0, p1)")
private external fun wasmLibcVxworksFpathconf(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon) => addon.libcVxworksGetegid()")
private external fun wasmLibcVxworksGetegid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcVxworksGeteuid()")
private external fun wasmLibcVxworksGeteuid(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksGetgroups(p0, p1)")
private external fun wasmLibcVxworksGetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcVxworksGetlogin()")
private external fun wasmLibcVxworksGetlogin(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksGetopt(p0, p1, p2)")
private external fun wasmLibcVxworksGetopt(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPathconf(p0, p1)")
private external fun wasmLibcVxworksPathconf(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon) => addon.libcVxworksPause()")
private external fun wasmLibcVxworksPause(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksSeteuid(p0)")
private external fun wasmLibcVxworksSeteuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksSetegid(p0)")
private external fun wasmLibcVxworksSetegid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksSleep(p0)")
private external fun wasmLibcVxworksSleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksTtyname(p0)")
private external fun wasmLibcVxworksTtyname(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcVxworksWait(p0)")
private external fun wasmLibcVxworksWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksUmask(p0)")
private external fun wasmLibcVxworksUmask(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksMlock(p0, p1)")
private external fun wasmLibcVxworksMlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksMlockall(p0)")
private external fun wasmLibcVxworksMlockall(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksMunlock(p0, p1)")
private external fun wasmLibcVxworksMunlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcVxworksMunlockall()")
private external fun wasmLibcVxworksMunlockall(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcVxworksMmap(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcVxworksMmap(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksMunmap(p0, p1)")
private external fun wasmLibcVxworksMunmap(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMprotect(p0, p1, p2)")
private external fun wasmLibcVxworksMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMsync(p0, p1, p2)")
private external fun wasmLibcVxworksMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksTruncate(p0, p1)")
private external fun wasmLibcVxworksTruncate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksShmOpen(p0, p1, p2)")
private external fun wasmLibcVxworksShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksShmUnlink(p0)")
private external fun wasmLibcVxworksShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksGettimeofday(p0, p1)")
private external fun wasmLibcVxworksGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadExit(p0)")
private external fun wasmLibcVxworksPthreadExit(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadAttrSetdetachstate(p0, p1)")
private external fun wasmLibcVxworksPthreadAttrSetdetachstate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadEqual(p0, p1)")
private external fun wasmLibcVxworksPthreadEqual(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksStrerrorR(p0, p1, p2)")
private external fun wasmLibcVxworksStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSigaddset(p0, p1)")
private external fun wasmLibcVxworksSigaddset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSigaction(p0, p1, p2)")
private external fun wasmLibcVxworksSigaction(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksUtimes(p0, p1)")
private external fun wasmLibcVxworksUtimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFutimens(p0, p1)")
private external fun wasmLibcVxworksFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcVxworksUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksDlopen(p0, p1)")
private external fun wasmLibcVxworksDlopen(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon) => addon.libcVxworksDlerror()")
private external fun wasmLibcVxworksDlerror(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcVxworksDlsym(p0, p1)")
private external fun wasmLibcVxworksDlsym(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksDlclose(p0)")
private external fun wasmLibcVxworksDlclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksDladdr(p0, p1)")
private external fun wasmLibcVxworksDladdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksGmtimeR(p0, p1)")
private external fun wasmLibcVxworksGmtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksLocaltimeR(p0, p1)")
private external fun wasmLibcVxworksLocaltimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksMktime(p0)")
private external fun wasmLibcVxworksMktime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksTime(p0)")
private external fun wasmLibcVxworksTime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksGmtime(p0)")
private external fun wasmLibcVxworksGmtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksLocaltime(p0)")
private external fun wasmLibcVxworksLocaltime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksTimegm(p0)")
private external fun wasmLibcVxworksTimegm(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksDifftime(p0, p1)")
private external fun wasmLibcVxworksDifftime(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcVxworksGethostname(p0, p1)")
private external fun wasmLibcVxworksGethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksUsleep(p0)")
private external fun wasmLibcVxworksUsleep(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPutenv(p0)")
private external fun wasmLibcVxworksPutenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSetlocale(p0, p1)")
private external fun wasmLibcVxworksSetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon) => addon.libcVxworksLocaleconv()")
private external fun wasmLibcVxworksLocaleconv(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSigprocmask(p0, p1, p2)")
private external fun wasmLibcVxworksSigprocmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcVxworksSigpending(p0)")
private external fun wasmLibcVxworksSigpending(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksMkfifo(p0, p1)")
private external fun wasmLibcVxworksMkfifo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksFseeko(p0, p1, p2)")
private external fun wasmLibcVxworksFseeko(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksFtello(p0)")
private external fun wasmLibcVxworksFtello(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksMkstemp(p0)")
private external fun wasmLibcVxworksMkstemp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksTmpnam(p0)")
private external fun wasmLibcVxworksTmpnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksOpenlog(p0, p1, p2)")
private external fun wasmLibcVxworksOpenlog(addon: JsAny?, p0: String, p1: Int, p2: Int)

@JsFun("(addon) => addon.libcVxworksCloselog()")
private external fun wasmLibcVxworksCloselog(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcVxworksSetlogmask(p0)")
private external fun wasmLibcVxworksSetlogmask(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksSyslog(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksSyslog(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String)

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksGetline(p0, p1, p2)")
private external fun wasmLibcVxworksGetline(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksTcsetattr(p0, p1, p2)")
private external fun wasmLibcVxworksTcsetattr(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksTcgetattr(p0, p1)")
private external fun wasmLibcVxworksTcgetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksTcsendbreak(p0, p1)")
private external fun wasmLibcVxworksTcsendbreak(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksConfstr(p0, p1, p2)")
private external fun wasmLibcVxworksConfstr(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksFnmatch(p0, p1, p2)")
private external fun wasmLibcVxworksFnmatch(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSymlinkat(p0, p1, p2)")
private external fun wasmLibcVxworksSymlinkat(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksFchmodat(p0, p1, p2, p3)")
private external fun wasmLibcVxworksFchmodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksUtime(p0, p1)")
private external fun wasmLibcVxworksUtime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksMemalign(p0, p1)")
private external fun wasmLibcVxworksMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksGetcwd(p0, p1)")
private external fun wasmLibcVxworksGetcwd(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcVxworksChdir(p0)")
private external fun wasmLibcVxworksChdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadMutexattrInit(p0)")
private external fun wasmLibcVxworksPthreadMutexattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadMutexattrDestroy(p0)")
private external fun wasmLibcVxworksPthreadMutexattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadMutexattrSettype(p0, p1)")
private external fun wasmLibcVxworksPthreadMutexattrSettype(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadMutexInit(p0, p1)")
private external fun wasmLibcVxworksPthreadMutexInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadMutexDestroy(p0)")
private external fun wasmLibcVxworksPthreadMutexDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadMutexLock(p0)")
private external fun wasmLibcVxworksPthreadMutexLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadMutexTrylock(p0)")
private external fun wasmLibcVxworksPthreadMutexTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcVxworksPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadMutexUnlock(p0)")
private external fun wasmLibcVxworksPthreadMutexUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadAttrSetname(p0, p1)")
private external fun wasmLibcVxworksPthreadAttrSetname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadAttrSetstacksize(p0, p1)")
private external fun wasmLibcVxworksPthreadAttrSetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadAttrGetstacksize(p0, p1)")
private external fun wasmLibcVxworksPthreadAttrGetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadAttrInit(p0)")
private external fun wasmLibcVxworksPthreadAttrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcVxworksPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcVxworksPthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcVxworksPthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadAttrSetinheritsched(p0, p1)")
private external fun wasmLibcVxworksPthreadAttrSetinheritsched(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadAttrSetschedpolicy(p0, p1)")
private external fun wasmLibcVxworksPthreadAttrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadAttrDestroy(p0)")
private external fun wasmLibcVxworksPthreadAttrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadDetach(p0)")
private external fun wasmLibcVxworksPthreadDetach(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcVxworksPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFstat(p0, p1)")
private external fun wasmLibcVxworksFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksLstat(p0, p1)")
private external fun wasmLibcVxworksLstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFtruncate(p0, p1)")
private external fun wasmLibcVxworksFtruncate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksReaddirR(p0, p1, p2)")
private external fun wasmLibcVxworksReaddirR(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcVxworksReaddir(p0)")
private external fun wasmLibcVxworksReaddir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksPoll(p0, p1, p2)")
private external fun wasmLibcVxworksPoll(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadCondattrInit(p0)")
private external fun wasmLibcVxworksPthreadCondattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadCondattrDestroy(p0)")
private external fun wasmLibcVxworksPthreadCondattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcVxworksPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcVxworksPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadCondInit(p0, p1)")
private external fun wasmLibcVxworksPthreadCondInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadCondDestroy(p0)")
private external fun wasmLibcVxworksPthreadCondDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadCondSignal(p0)")
private external fun wasmLibcVxworksPthreadCondSignal(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadCondBroadcast(p0)")
private external fun wasmLibcVxworksPthreadCondBroadcast(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadCondWait(p0, p1)")
private external fun wasmLibcVxworksPthreadCondWait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockattrInit(p0)")
private external fun wasmLibcVxworksPthreadRwlockattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockattrDestroy(p0)")
private external fun wasmLibcVxworksPthreadRwlockattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadRwlockattrSetmaxreaders(p0, p1)")
private external fun wasmLibcVxworksPthreadRwlockattrSetmaxreaders(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadRwlockInit(p0, p1)")
private external fun wasmLibcVxworksPthreadRwlockInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockDestroy(p0)")
private external fun wasmLibcVxworksPthreadRwlockDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockRdlock(p0)")
private external fun wasmLibcVxworksPthreadRwlockRdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockTryrdlock(p0)")
private external fun wasmLibcVxworksPthreadRwlockTryrdlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadRwlockTimedrdlock(p0, p1)")
private external fun wasmLibcVxworksPthreadRwlockTimedrdlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockWrlock(p0)")
private external fun wasmLibcVxworksPthreadRwlockWrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockTrywrlock(p0)")
private external fun wasmLibcVxworksPthreadRwlockTrywrlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadRwlockTimedwrlock(p0, p1)")
private external fun wasmLibcVxworksPthreadRwlockTimedwrlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadRwlockUnlock(p0)")
private external fun wasmLibcVxworksPthreadRwlockUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadKeyCreate(p0, p1)")
private external fun wasmLibcVxworksPthreadKeyCreate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadKeyDelete(p0)")
private external fun wasmLibcVxworksPthreadKeyDelete(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadSetspecific(p0, p1)")
private external fun wasmLibcVxworksPthreadSetspecific(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksPthreadGetspecific(p0)")
private external fun wasmLibcVxworksPthreadGetspecific(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksPthreadCondTimedwait(p0, p1, p2)")
private external fun wasmLibcVxworksPthreadCondTimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadAttrGetname(p0, p1)")
private external fun wasmLibcVxworksPthreadAttrGetname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPthreadJoin(p0, p1)")
private external fun wasmLibcVxworksPthreadJoin(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcVxworksPthreadSelf()")
private external fun wasmLibcVxworksPthreadSelf(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcVxworksClockGettime(p0, p1)")
private external fun wasmLibcVxworksClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksClockSettime(p0, p1)")
private external fun wasmLibcVxworksClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksClockGetres(p0, p1)")
private external fun wasmLibcVxworksClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcVxworksClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksNanosleep(p0, p1)")
private external fun wasmLibcVxworksNanosleep(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksAccept(p0, p1, p2)")
private external fun wasmLibcVxworksAccept(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksBind(p0, p1, p2)")
private external fun wasmLibcVxworksBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksConnect(p0, p1, p2)")
private external fun wasmLibcVxworksConnect(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksGetpeername(p0, p1, p2)")
private external fun wasmLibcVxworksGetpeername(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksGetsockname(p0, p1, p2)")
private external fun wasmLibcVxworksGetsockname(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcVxworksGetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcVxworksGetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksListen(p0, p1)")
private external fun wasmLibcVxworksListen(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksRecv(p0, p1, p2, p3)")
private external fun wasmLibcVxworksRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcVxworksRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcVxworksRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksRecvmsg(p0, p1, p2)")
private external fun wasmLibcVxworksRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksSend(p0, p1, p2, p3)")
private external fun wasmLibcVxworksSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSendmsg(p0, p1, p2)")
private external fun wasmLibcVxworksSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcVxworksSendto(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcVxworksSendto(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcVxworksSetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcVxworksSetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksShutdown(p0, p1)")
private external fun wasmLibcVxworksShutdown(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSocket(p0, p1, p2)")
private external fun wasmLibcVxworksSocket(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksFcntl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksFcntl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcVxworksGaiStrerror(p0)")
private external fun wasmLibcVxworksGaiStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcVxworksClose(p0)")
private external fun wasmLibcVxworksClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksRead(p0, p1, p2)")
private external fun wasmLibcVxworksRead(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksWrite(p0, p1, p2)")
private external fun wasmLibcVxworksWrite(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcVxworksIsatty(p0)")
private external fun wasmLibcVxworksIsatty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksDup(p0)")
private external fun wasmLibcVxworksDup(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksDup2(p0, p1)")
private external fun wasmLibcVxworksDup2(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksPipe(p0)")
private external fun wasmLibcVxworksPipe(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksUnlink(p0)")
private external fun wasmLibcVxworksUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksLseek(p0, p1, p2)")
private external fun wasmLibcVxworksLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksGetaddrinfo(p0, p1, p2, p3)")
private external fun wasmLibcVxworksGetaddrinfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcVxworksFreeaddrinfo(p0)")
private external fun wasmLibcVxworksFreeaddrinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcVxworksSignal(p0, p1)")
private external fun wasmLibcVxworksSignal(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon) => addon.libcVxworksGetpid()")
private external fun wasmLibcVxworksGetpid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcVxworksGetppid()")
private external fun wasmLibcVxworksGetppid(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSetpgid(p0, p1)")
private external fun wasmLibcVxworksSetpgid(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksWaitpid(p0, p1, p2)")
private external fun wasmLibcVxworksWaitpid(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksSysconf(p0)")
private external fun wasmLibcVxworksSysconf(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSetenv(p0, p1, p2)")
private external fun wasmLibcVxworksSetenv(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksUnsetenv(p0)")
private external fun wasmLibcVxworksUnsetenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksRealpath(p0, p1)")
private external fun wasmLibcVxworksRealpath(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksLink(p0, p1)")
private external fun wasmLibcVxworksLink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksReadlink(p0, p1, p2)")
private external fun wasmLibcVxworksReadlink(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcVxworksSymlink(p0, p1)")
private external fun wasmLibcVxworksSymlink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcVxworksOpendir(p0)")
private external fun wasmLibcVxworksOpendir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcVxworksRmdir(p0)")
private external fun wasmLibcVxworksRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksMkdir(p0, p1)")
private external fun wasmLibcVxworksMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksChmod(p0, p1)")
private external fun wasmLibcVxworksChmod(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksFchmod(p0, p1)")
private external fun wasmLibcVxworksFchmod(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksFsync(p0)")
private external fun wasmLibcVxworksFsync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksClosedir(p0)")
private external fun wasmLibcVxworksClosedir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksSchedGetPriorityMax(p0)")
private external fun wasmLibcVxworksSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksSchedGetPriorityMin(p0)")
private external fun wasmLibcVxworksSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSchedSetparam(p0, p1)")
private external fun wasmLibcVxworksSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSchedGetparam(p0, p1)")
private external fun wasmLibcVxworksSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcVxworksSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcVxworksSchedGetscheduler(p0)")
private external fun wasmLibcVxworksSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSchedRrGetInterval(p0, p1)")
private external fun wasmLibcVxworksSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcVxworksSchedYield()")
private external fun wasmLibcVxworksSchedYield(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksErrnoSet(p0)")
private external fun wasmLibcVxworksErrnoSet(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcVxworksErrnoGet()")
private external fun wasmLibcVxworksErrnoGet(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksSetgid(p0)")
private external fun wasmLibcVxworksSetgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcVxworksGetgid()")
private external fun wasmLibcVxworksGetgid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksSetuid(p0)")
private external fun wasmLibcVxworksSetuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcVxworksGetuid()")
private external fun wasmLibcVxworksGetuid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksSigemptyset(p0)")
private external fun wasmLibcVxworksSigemptyset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcVxworksSigfillset(p0)")
private external fun wasmLibcVxworksSigfillset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSigdelset(p0, p1)")
private external fun wasmLibcVxworksSigdelset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksSigismember(p0, p1)")
private external fun wasmLibcVxworksSigismember(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcVxworksPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksKill(p0, p1)")
private external fun wasmLibcVxworksKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksSigqueue(p0, p1, p2)")
private external fun wasmLibcVxworksSigqueue(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksTaskKill(p0, p1)")
private external fun wasmLibcVxworksTaskKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksRaise(p0)")
private external fun wasmLibcVxworksRaise(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcVxworksTaskIdSelf()")
private external fun wasmLibcVxworksTaskIdSelf(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcVxworksTaskDelay(p0)")
private external fun wasmLibcVxworksTaskDelay(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksTaskNameSet(p0, p1)")
private external fun wasmLibcVxworksTaskNameSet(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksTaskNameGet(p0, p1, p2)")
private external fun wasmLibcVxworksTaskNameGet(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksRtpInfoGet(p0, p1)")
private external fun wasmLibcVxworksRtpInfoGet(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksRtpSpawn(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksRtpSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksPathIsAbsolute(p0, p1)")
private external fun wasmLibcVxworksPathIsAbsolute(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksWritev(p0, p1, p2)")
private external fun wasmLibcVxworksWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksReadv(p0, p1, p2)")
private external fun wasmLibcVxworksReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcVxworksRandBytes(p0, p1)")
private external fun wasmLibcVxworksRandBytes(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksRandABytes(p0, p1)")
private external fun wasmLibcVxworksRandABytes(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksRandUBytes(p0, p1)")
private external fun wasmLibcVxworksRandUBytes(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcVxworksRandSecure()")
private external fun wasmLibcVxworksRandSecure(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcVxworksMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcVxworksMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcVxworksMqClose(p0)")
private external fun wasmLibcVxworksMqClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcVxworksMqUnlink(p0)")
private external fun wasmLibcVxworksMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcVxworksMqReceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcVxworksMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcVxworksMqTimedreceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcVxworksMqSend(p0, p1, p2, p3)")
private external fun wasmLibcVxworksMqSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcVxworksMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcVxworksMqTimedsend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcVxworksMqGetattr(p0, p1)")
private external fun wasmLibcVxworksMqGetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcVxworksMqSetattr(p0, p1, p2)")
private external fun wasmLibcVxworksMqSetattr(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcVxworksVxCpuEnabledGet()")
private external fun wasmLibcVxworksVxCpuEnabledGet(addon: JsAny?): Int

@JsFun("(addon) => addon.libcVxworksVxCpuConfiguredGet()")
private external fun wasmLibcVxworksVxCpuConfiguredGet(addon: JsAny?): Int

public actual fun isalnum(c: CInt): CInt =
    wasmLibcVxworksIsalnum(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcVxworksIsalpha(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    wasmLibcVxworksIscntrl(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcVxworksIsdigit(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    wasmLibcVxworksIsgraph(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcVxworksIslower(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcVxworksIsprint(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    wasmLibcVxworksIspunct(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcVxworksIsspace(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    wasmLibcVxworksIsupper(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    wasmLibcVxworksIsxdigit(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    wasmLibcVxworksIsblank(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    wasmLibcVxworksTolower(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    wasmLibcVxworksToupper(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksFopen(vxworksNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksFreopen(vxworksNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()).toLong())

public actual fun fflush(file: MutPtr): CInt =
    wasmLibcVxworksFflush(vxworksNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    wasmLibcVxworksFclose(vxworksNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    wasmLibcVxworksRemove(vxworksNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasmLibcVxworksRename(vxworksNapiAddon, oldname.rawAddress.toString(), newname.rawAddress.toString()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(wasmLibcVxworksTmpfile(vxworksNapiAddon).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasmLibcVxworksSetvbuf(vxworksNapiAddon, stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasmLibcVxworksSetbuf(vxworksNapiAddon, stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    wasmLibcVxworksGetchar(vxworksNapiAddon).toCInt()

public actual fun putchar(c: CInt): CInt =
    wasmLibcVxworksPutchar(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    wasmLibcVxworksFgetc(vxworksNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksFgets(vxworksNapiAddon, buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasmLibcVxworksFputc(vxworksNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasmLibcVxworksFputs(vxworksNapiAddon, s.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    wasmLibcVxworksPuts(vxworksNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasmLibcVxworksUngetc(vxworksNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcVxworksFread(vxworksNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcVxworksFwrite(vxworksNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasmLibcVxworksFseek(vxworksNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    wasmLibcVxworksFtell(vxworksNapiAddon, stream.rawAddress.toString()).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    wasmLibcVxworksRewind(vxworksNapiAddon, stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasmLibcVxworksFgetpos(vxworksNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasmLibcVxworksFsetpos(vxworksNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    wasmLibcVxworksFeof(vxworksNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    wasmLibcVxworksFerror(vxworksNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun perror(s: ConstPtr) {
    wasmLibcVxworksPerror(vxworksNapiAddon, s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    wasmLibcVxworksAtof(vxworksNapiAddon, s.rawAddress.toString()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    wasmLibcVxworksAtoi(vxworksNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    wasmLibcVxworksAtol(vxworksNapiAddon, s.rawAddress.toString()).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    wasmLibcVxworksAtoll(vxworksNapiAddon, s.rawAddress.toString()).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasmLibcVxworksStrtod(vxworksNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasmLibcVxworksStrtof(vxworksNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString()).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasmLibcVxworksStrtol(vxworksNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasmLibcVxworksStrtoll(vxworksNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasmLibcVxworksStrtoul(vxworksNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasmLibcVxworksStrtoull(vxworksNapiAddon, s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()).toULong().toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksCalloc(vxworksNapiAddon, nobj.toLong().toString(), size.toLong().toString()).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksMalloc(vxworksNapiAddon, size.toLong().toString()).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksRealloc(vxworksNapiAddon, p.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun free(p: MutPtr) {
    wasmLibcVxworksFree(vxworksNapiAddon, p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    wasmLibcVxworksAbort(vxworksNapiAddon)
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    wasmLibcVxworksExit(vxworksNapiAddon, status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    wasmLibcVxworksAtexit(vxworksNapiAddon, cb.rawAddress.toString()).toCInt()

public actual fun system(s: ConstPtr): CInt =
    wasmLibcVxworksSystem(vxworksNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksGetenv(vxworksNapiAddon, s.rawAddress.toString()).toLong())

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    wasmLibcVxworksCfgetospeed(vxworksNapiAddon, termios.rawAddress.toString()).toCUint()

public actual fun cfmakeraw(termios: MutPtr): CInt =
    wasmLibcVxworksCfmakeraw(vxworksNapiAddon, termios.rawAddress.toString()).toCInt()

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcVxworksCfsetispeed(vxworksNapiAddon, termios.rawAddress.toString(), speed.toInt()).toCInt()

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    wasmLibcVxworksCfsetospeed(vxworksNapiAddon, termios.rawAddress.toString(), speed.toInt()).toCInt()

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksStrcpy(vxworksNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksStrncpy(vxworksNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksStrcat(vxworksNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksStrncat(vxworksNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcVxworksStrcmp(vxworksNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcVxworksStrncmp(vxworksNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasmLibcVxworksStrcoll(vxworksNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcVxworksStrchr(vxworksNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcVxworksStrrchr(vxworksNapiAddon, cs.rawAddress.toString(), c.toInt()).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcVxworksStrspn(vxworksNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasmLibcVxworksStrcspn(vxworksNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksStrdup(vxworksNapiAddon, cs.rawAddress.toString()).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksStrpbrk(vxworksNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksStrstr(vxworksNapiAddon, cs.rawAddress.toString(), ct.rawAddress.toString()).toLong())

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasmLibcVxworksStrcasecmp(vxworksNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString()).toCInt()

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasmLibcVxworksStrncasecmp(vxworksNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    wasmLibcVxworksStrlen(vxworksNapiAddon, cs.rawAddress.toString()).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    wasmLibcVxworksStrnlen(vxworksNapiAddon, cs.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasmLibcVxworksStrerror(vxworksNapiAddon, n.toInt()).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksStrtok(vxworksNapiAddon, s.rawAddress.toString(), t.rawAddress.toString()).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasmLibcVxworksStrxfrm(vxworksNapiAddon, s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasmLibcVxworksWcslen(vxworksNapiAddon, buf.rawAddress.toString()).toULong().toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasmLibcVxworksWcstombs(vxworksNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksMemchr(vxworksNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksWmemchr(vxworksNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasmLibcVxworksMemcmp(vxworksNapiAddon, cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksMemcpy(vxworksNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksMemccpy(vxworksNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksMemmove(vxworksNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksMemset(vxworksNapiAddon, dest.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksAlignedAlloc(vxworksNapiAddon, alignment.toLong().toString(), size.toLong().toString()).toLong())

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcVxworksUname(vxworksNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    wasmLibcVxworksTimes(vxworksNapiAddon, buf.rawAddress.toString()).toLong().toCLong()

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    wasmLibcVxworksTcflush(vxworksNapiAddon, fd.toInt(), action.toInt()).toCInt()

public actual fun pclose(stream: MutPtr): CInt =
    wasmLibcVxworksPclose(vxworksNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksMkdtemp(vxworksNapiAddon, template.rawAddress.toString()).toLong())

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasmLibcVxworksLinkat(vxworksNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasmLibcVxworksUnlinkat(vxworksNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksGetprotobyname(vxworksNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(wasmLibcVxworksGetprotobynumber(vxworksNapiAddon, proto.toInt()).toLong())

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksGetservbyname(vxworksNapiAddon, name.rawAddress.toString(), proto.rawAddress.toString()).toLong())

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    wasmLibcVxworksFchownat(vxworksNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), owner.toInt(), group.toInt(), flags.toInt()).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksFprintf(vxworksNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksPrintf(vxworksNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksSnprintf(vxworksNapiAddon, s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksSprintf(vxworksNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksFscanf(vxworksNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksScanf(vxworksNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksSscanf(vxworksNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getcharUnlocked(): CInt =
    wasmLibcVxworksGetcharUnlocked(vxworksNapiAddon).toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    wasmLibcVxworksPutcharUnlocked(vxworksNapiAddon, c.toInt()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcVxworksStat(vxworksNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksFdopen(vxworksNapiAddon, fd.toInt(), mode.rawAddress.toString()).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    wasmLibcVxworksFileno(vxworksNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcVxworksCreat(vxworksNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    wasmLibcVxworksRewinddir(vxworksNapiAddon, dirp.rawAddress.toString())
}

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    wasmLibcVxworksFchown(vxworksNapiAddon, fd.toInt(), owner.toInt(), group.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasmLibcVxworksAccess(vxworksNapiAddon, path.rawAddress.toString(), amode.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    wasmLibcVxworksAlarm(vxworksNapiAddon, seconds.toInt()).toCUint()

public actual fun fchdir(dirfd: CInt): CInt =
    wasmLibcVxworksFchdir(vxworksNapiAddon, dirfd.toInt()).toCInt()

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasmLibcVxworksChown(vxworksNapiAddon, path.rawAddress.toString(), uid.toInt(), gid.toInt()).toCInt()

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasmLibcVxworksFpathconf(vxworksNapiAddon, filedes.toInt(), name.toInt()).toLong().toCLong()

public actual fun getegid(): GidT =
    wasmLibcVxworksGetegid(vxworksNapiAddon).toCUshort()

public actual fun geteuid(): UidT =
    wasmLibcVxworksGeteuid(vxworksNapiAddon).toCUshort()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    wasmLibcVxworksGetgroups(vxworksNapiAddon, ngroupsMax.toInt(), groups.rawAddress.toString()).toCInt()

public actual fun getlogin(): MutPtr =
    MutPtr(wasmLibcVxworksGetlogin(vxworksNapiAddon).toLong())

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasmLibcVxworksGetopt(vxworksNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstr.rawAddress.toString()).toCInt()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasmLibcVxworksPathconf(vxworksNapiAddon, path.rawAddress.toString(), name.toInt()).toLong().toCLong()

public actual fun pause(): CInt =
    wasmLibcVxworksPause(vxworksNapiAddon).toCInt()

public actual fun seteuid(uid: UidT): CInt =
    wasmLibcVxworksSeteuid(vxworksNapiAddon, uid.toInt()).toCInt()

public actual fun setegid(gid: GidT): CInt =
    wasmLibcVxworksSetegid(vxworksNapiAddon, gid.toInt()).toCInt()

public actual fun sleep(secs: CUint): CUint =
    wasmLibcVxworksSleep(vxworksNapiAddon, secs.toInt()).toCUint()

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(wasmLibcVxworksTtyname(vxworksNapiAddon, fd.toInt()).toLong())

public actual fun wait(status: MutPtr): PidT =
    wasmLibcVxworksWait(vxworksNapiAddon, status.rawAddress.toString()).toCInt()

public actual fun umask(mask: ModeT): ModeT =
    wasmLibcVxworksUmask(vxworksNapiAddon, mask.toInt()).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcVxworksMlock(vxworksNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    wasmLibcVxworksMlockall(vxworksNapiAddon, flags.toInt()).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcVxworksMunlock(vxworksNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun munlockall(): CInt =
    wasmLibcVxworksMunlockall(vxworksNapiAddon).toCInt()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasmLibcVxworksMmap(vxworksNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong().toString()).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasmLibcVxworksMunmap(vxworksNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcVxworksMprotect(vxworksNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcVxworksMsync(vxworksNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    wasmLibcVxworksTruncate(vxworksNapiAddon, path.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcVxworksShmOpen(vxworksNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcVxworksShmUnlink(vxworksNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcVxworksGettimeofday(vxworksNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasmLibcVxworksPthreadExit(vxworksNapiAddon, value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasmLibcVxworksPthreadAttrSetdetachstate(vxworksNapiAddon, attr.rawAddress.toString(), state.toInt()).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasmLibcVxworksPthreadEqual(vxworksNapiAddon, t1.toLong().toString(), t2.toLong().toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcVxworksStrerrorR(vxworksNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasmLibcVxworksSigaddset(vxworksNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    wasmLibcVxworksSigaction(vxworksNapiAddon, signum.toInt(), act.rawAddress.toString(), oldact.rawAddress.toString()).toCInt()

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    wasmLibcVxworksUtimes(vxworksNapiAddon, filename.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcVxworksFutimens(vxworksNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcVxworksUtimensat(vxworksNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasmLibcVxworksDlopen(vxworksNapiAddon, filename.rawAddress.toString(), flag.toInt()).toLong())

public actual fun dlerror(): MutPtr =
    MutPtr(wasmLibcVxworksDlerror(vxworksNapiAddon).toLong())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksDlsym(vxworksNapiAddon, handle.rawAddress.toString(), symbol.rawAddress.toString()).toLong())

public actual fun dlclose(handle: MutPtr): CInt =
    wasmLibcVxworksDlclose(vxworksNapiAddon, handle.rawAddress.toString()).toCInt()

public actual fun dladdr(addr: MutPtr, info: MutPtr): CInt =
    wasmLibcVxworksDladdr(vxworksNapiAddon, addr.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksGmtimeR(vxworksNapiAddon, timeP.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksLocaltimeR(vxworksNapiAddon, timeP.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun mktime(tm: MutPtr): TimeT =
    wasmLibcVxworksMktime(vxworksNapiAddon, tm.rawAddress.toString()).toLong().toCLonglong()

public actual fun time(time: MutPtr): TimeT =
    wasmLibcVxworksTime(vxworksNapiAddon, time.rawAddress.toString()).toLong().toCLonglong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksGmtime(vxworksNapiAddon, timeP.rawAddress.toString()).toLong())

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksLocaltime(vxworksNapiAddon, timeP.rawAddress.toString()).toLong())

public actual fun timegm(tm: MutPtr): TimeT =
    wasmLibcVxworksTimegm(vxworksNapiAddon, tm.rawAddress.toString()).toLong().toCLonglong()

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    wasmLibcVxworksDifftime(vxworksNapiAddon, time1.toLong().toString(), time0.toLong().toString()).toCDouble()

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    wasmLibcVxworksGethostname(vxworksNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun usleep(secs: UsecondsT): CInt =
    wasmLibcVxworksUsleep(vxworksNapiAddon, secs.toLong().toString()).toCInt()

public actual fun putenv(string: MutPtr): CInt =
    wasmLibcVxworksPutenv(vxworksNapiAddon, string.rawAddress.toString()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksSetlocale(vxworksNapiAddon, category.toInt(), locale.rawAddress.toString()).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr(wasmLibcVxworksLocaleconv(vxworksNapiAddon).toLong())

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcVxworksSigprocmask(vxworksNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    wasmLibcVxworksSigpending(vxworksNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcVxworksMkfifo(vxworksNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasmLibcVxworksFseeko(vxworksNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    wasmLibcVxworksFtello(vxworksNapiAddon, stream.rawAddress.toString()).toLong().toCLonglong()

public actual fun mkstemp(template: MutPtr): CInt =
    wasmLibcVxworksMkstemp(vxworksNapiAddon, template.rawAddress.toString()).toCInt()

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksTmpnam(vxworksNapiAddon, ptr.rawAddress.toString()).toLong())

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    wasmLibcVxworksOpenlog(vxworksNapiAddon, ident.rawAddress.toString(), logopt.toInt(), facility.toInt())
}

public actual fun closelog() {
    wasmLibcVxworksCloselog(vxworksNapiAddon)
}

public actual fun setlogmask(maskpri: CInt): CInt =
    wasmLibcVxworksSetlogmask(vxworksNapiAddon, maskpri.toInt()).toCInt()

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcVxworksSyslog(vxworksNapiAddon, priority.toInt(), message.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    wasmLibcVxworksGetline(vxworksNapiAddon, lineptr.rawAddress.toString(), n.rawAddress.toString(), stream.rawAddress.toString()).toLong().toIsize()

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    wasmLibcVxworksTcsetattr(vxworksNapiAddon, fd.toInt(), optionalActions.toInt(), termios.rawAddress.toString()).toCInt()

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    wasmLibcVxworksTcgetattr(vxworksNapiAddon, fd.toInt(), termios.rawAddress.toString()).toCInt()

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    wasmLibcVxworksTcsendbreak(vxworksNapiAddon, fd.toInt(), duration.toInt()).toCInt()

public actual fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    wasmLibcVxworksConfstr(vxworksNapiAddon, name.toInt(), buf.rawAddress.toString(), len.toLong().toString()).toULong().toUsize()

public actual fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    wasmLibcVxworksFnmatch(vxworksNapiAddon, pattern.rawAddress.toString(), name.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasmLibcVxworksSymlinkat(vxworksNapiAddon, target.rawAddress.toString(), newdirfd.toInt(), linkpath.rawAddress.toString()).toCInt()

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    wasmLibcVxworksFchmodat(vxworksNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    wasmLibcVxworksUtime(vxworksNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun memalign(blockSize: SizeT, sizeArg: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksMemalign(vxworksNapiAddon, blockSize.toLong().toString(), sizeArg.toLong().toString()).toLong())

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcVxworksGetcwd(vxworksNapiAddon, buf.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun chdir(attr: ConstPtr): CInt =
    wasmLibcVxworksChdir(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadMutexattrInit(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadMutexattrDestroy(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSettype(pAttr: MutPtr, pType: CInt): CInt =
    wasmLibcVxworksPthreadMutexattrSettype(vxworksNapiAddon, pAttr.rawAddress.toString(), pType.toInt()).toCInt()

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    wasmLibcVxworksPthreadMutexInit(vxworksNapiAddon, mutex.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    wasmLibcVxworksPthreadMutexDestroy(vxworksNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    wasmLibcVxworksPthreadMutexLock(vxworksNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    wasmLibcVxworksPthreadMutexTrylock(vxworksNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTimedlock(attr: MutPtr, spec: ConstPtr): CInt =
    wasmLibcVxworksPthreadMutexTimedlock(vxworksNapiAddon, attr.rawAddress.toString(), spec.rawAddress.toString()).toCInt()

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    wasmLibcVxworksPthreadMutexUnlock(vxworksNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetname(pAttr: MutPtr, name: MutPtr): CInt =
    wasmLibcVxworksPthreadAttrSetname(vxworksNapiAddon, pAttr.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    wasmLibcVxworksPthreadAttrSetstacksize(vxworksNapiAddon, attr.rawAddress.toString(), stacksize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    wasmLibcVxworksPthreadAttrGetstacksize(vxworksNapiAddon, attr.rawAddress.toString(), size.rawAddress.toString()).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadAttrInit(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCreate(pThread: MutPtr, pAttr: ConstPtr, startRoutine: CFnPtr, value: MutPtr): CInt =
    wasmLibcVxworksPthreadCreate(vxworksNapiAddon, pThread.rawAddress.toString(), pAttr.rawAddress.toString(), startRoutine.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcVxworksPthreadSetschedparam(vxworksNapiAddon, native.toLong().toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcVxworksPthreadGetschedparam(vxworksNapiAddon, native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    wasmLibcVxworksPthreadAttrSetinheritsched(vxworksNapiAddon, attr.rawAddress.toString(), inheritsched.toInt()).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasmLibcVxworksPthreadAttrSetschedpolicy(vxworksNapiAddon, attr.rawAddress.toString(), policy.toInt()).toCInt()

public actual fun pthreadAttrDestroy(thread: MutPtr): CInt =
    wasmLibcVxworksPthreadAttrDestroy(vxworksNapiAddon, thread.rawAddress.toString()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasmLibcVxworksPthreadDetach(vxworksNapiAddon, thread.toLong().toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcVxworksPthreadAtfork(vxworksNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcVxworksFstat(vxworksNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcVxworksLstat(vxworksNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasmLibcVxworksFtruncate(vxworksNapiAddon, fd.toInt(), length.toLong().toString()).toCInt()

public actual fun readdirR(pDir: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasmLibcVxworksReaddirR(vxworksNapiAddon, pDir.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()).toCInt()

public actual fun readdir(pDir: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksReaddir(vxworksNapiAddon, pDir.rawAddress.toString()).toLong())

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksOpen(vxworksNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasmLibcVxworksPoll(vxworksNapiAddon, fds.rawAddress.toString(), nfds.toInt(), timeout.toInt()).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadCondattrInit(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadCondattrDestroy(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetclock(pAttr: ConstPtr, pClockId: MutPtr): CInt =
    wasmLibcVxworksPthreadCondattrGetclock(vxworksNapiAddon, pAttr.rawAddress.toString(), pClockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(pAttr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcVxworksPthreadCondattrSetclock(vxworksNapiAddon, pAttr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasmLibcVxworksPthreadCondInit(vxworksNapiAddon, cond.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasmLibcVxworksPthreadCondDestroy(vxworksNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasmLibcVxworksPthreadCondSignal(vxworksNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasmLibcVxworksPthreadCondBroadcast(vxworksNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    wasmLibcVxworksPthreadCondWait(vxworksNapiAddon, cond.rawAddress.toString(), mutex.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockattrInit(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockattrDestroy(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetmaxreaders(attr: MutPtr, attr2: CUint): CInt =
    wasmLibcVxworksPthreadRwlockattrSetmaxreaders(vxworksNapiAddon, attr.rawAddress.toString(), attr2.toInt()).toCInt()

public actual fun pthreadRwlockInit(attr: MutPtr, host: ConstPtr): CInt =
    wasmLibcVxworksPthreadRwlockInit(vxworksNapiAddon, attr.rawAddress.toString(), host.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockDestroy(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockDestroy(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockRdlock(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockRdlock(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTryrdlock(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockTryrdlock(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTimedrdlock(attr: MutPtr, host: ConstPtr): CInt =
    wasmLibcVxworksPthreadRwlockTimedrdlock(vxworksNapiAddon, attr.rawAddress.toString(), host.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockWrlock(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockWrlock(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTrywrlock(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockTrywrlock(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTimedwrlock(attr: MutPtr, host: ConstPtr): CInt =
    wasmLibcVxworksPthreadRwlockTimedwrlock(vxworksNapiAddon, attr.rawAddress.toString(), host.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockUnlock(attr: MutPtr): CInt =
    wasmLibcVxworksPthreadRwlockUnlock(vxworksNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasmLibcVxworksPthreadKeyCreate(vxworksNapiAddon, key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasmLibcVxworksPthreadKeyDelete(vxworksNapiAddon, key.toLong().toString()).toCInt()

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasmLibcVxworksPthreadSetspecific(vxworksNapiAddon, key.toLong().toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasmLibcVxworksPthreadGetspecific(vxworksNapiAddon, key.toLong().toString()).toLong())

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcVxworksPthreadCondTimedwait(vxworksNapiAddon, cond.rawAddress.toString(), mutex.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetname(attr: MutPtr, name: MutPtr): CInt =
    wasmLibcVxworksPthreadAttrGetname(vxworksNapiAddon, attr.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun pthreadJoin(thread: PthreadT, status: MutPtr): CInt =
    wasmLibcVxworksPthreadJoin(vxworksNapiAddon, thread.toLong().toString(), status.rawAddress.toString()).toCInt()

public actual fun pthreadSelf(): PthreadT =
    wasmLibcVxworksPthreadSelf(vxworksNapiAddon).toULong().toCUlong()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasmLibcVxworksClockGettime(vxworksNapiAddon, clockId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcVxworksClockSettime(vxworksNapiAddon, clockId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    wasmLibcVxworksClockGetres(vxworksNapiAddon, clockId.toInt(), res.rawAddress.toString()).toCInt()

public actual fun clockNanosleep(clockId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcVxworksClockNanosleep(vxworksNapiAddon, clockId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcVxworksNanosleep(vxworksNapiAddon, rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun accept(s: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    wasmLibcVxworksAccept(vxworksNapiAddon, s.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toCInt()

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    wasmLibcVxworksBind(vxworksNapiAddon, fd.toInt(), addr.rawAddress.toString(), len.toInt()).toCInt()

public actual fun connect(s: CInt, name: ConstPtr, namelen: SocklenT): CInt =
    wasmLibcVxworksConnect(vxworksNapiAddon, s.toInt(), name.rawAddress.toString(), namelen.toInt()).toCInt()

public actual fun getpeername(s: CInt, name: MutPtr, namelen: MutPtr): CInt =
    wasmLibcVxworksGetpeername(vxworksNapiAddon, s.toInt(), name.rawAddress.toString(), namelen.rawAddress.toString()).toCInt()

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasmLibcVxworksGetsockname(vxworksNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()).toCInt()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasmLibcVxworksGetsockopt(vxworksNapiAddon, sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    wasmLibcVxworksListen(vxworksNapiAddon, socket.toInt(), backlog.toInt()).toCInt()

public actual fun recv(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt): SsizeT =
    wasmLibcVxworksRecv(vxworksNapiAddon, s.toInt(), buf.rawAddress.toString(), bufLen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun recvfrom(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt, from: MutPtr, pFromLen: MutPtr): SsizeT =
    wasmLibcVxworksRecvfrom(vxworksNapiAddon, s.toInt(), buf.rawAddress.toString(), bufLen.toLong().toString(), flags.toInt(), from.rawAddress.toString(), pFromLen.rawAddress.toString()).toLong().toIsize()

public actual fun recvmsg(socket: CInt, mp: MutPtr, flags: CInt): SsizeT =
    wasmLibcVxworksRecvmsg(vxworksNapiAddon, socket.toInt(), mp.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasmLibcVxworksSend(vxworksNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun sendmsg(socket: CInt, mp: ConstPtr, flags: CInt): SsizeT =
    wasmLibcVxworksSendmsg(vxworksNapiAddon, socket.toInt(), mp.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    wasmLibcVxworksSendto(vxworksNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.toInt()).toLong().toIsize()

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    wasmLibcVxworksSetsockopt(vxworksNapiAddon, socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toString(), optionLen.toInt()).toCInt()

public actual fun shutdown(s: CInt, how: CInt): CInt =
    wasmLibcVxworksShutdown(vxworksNapiAddon, s.toInt(), how.toInt()).toCInt()

public actual fun socket(domain: CInt, type: CInt, protocol: CInt): CInt =
    wasmLibcVxworksSocket(vxworksNapiAddon, domain.toInt(), type.toInt(), protocol.toInt()).toCInt()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksIoctl(vxworksNapiAddon, fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcVxworksFcntl(vxworksNapiAddon, fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun gaiStrerror(errcode: CInt): MutPtr =
    MutPtr(wasmLibcVxworksGaiStrerror(vxworksNapiAddon, errcode.toInt()).toLong())

public actual fun close(fd: CInt): CInt =
    wasmLibcVxworksClose(vxworksNapiAddon, fd.toInt()).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasmLibcVxworksRead(vxworksNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasmLibcVxworksWrite(vxworksNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun isatty(fd: CInt): CInt =
    wasmLibcVxworksIsatty(vxworksNapiAddon, fd.toInt()).toCInt()

public actual fun dup(src: CInt): CInt =
    wasmLibcVxworksDup(vxworksNapiAddon, src.toInt()).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasmLibcVxworksDup2(vxworksNapiAddon, src.toInt(), dst.toInt()).toCInt()

public actual fun pipe(fds: MutPtr): CInt =
    wasmLibcVxworksPipe(vxworksNapiAddon, fds.rawAddress.toString()).toCInt()

public actual fun unlink(pathname: ConstPtr): CInt =
    wasmLibcVxworksUnlink(vxworksNapiAddon, pathname.rawAddress.toString()).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasmLibcVxworksLseek(vxworksNapiAddon, fd.toInt(), offset.toLong().toString(), whence.toInt()).toLong().toCLonglong()

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    wasmLibcVxworksGetaddrinfo(vxworksNapiAddon, node.rawAddress.toString(), service.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString()).toCInt()

public actual fun freeaddrinfo(res: MutPtr) {
    wasmLibcVxworksFreeaddrinfo(vxworksNapiAddon, res.rawAddress.toString())
}

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasmLibcVxworksSignal(vxworksNapiAddon, signum.toInt(), handler.toLong().toString()).toULong().toUsize()

public actual fun getpid(): PidT =
    wasmLibcVxworksGetpid(vxworksNapiAddon).toCInt()

public actual fun getppid(): PidT =
    wasmLibcVxworksGetppid(vxworksNapiAddon).toCInt()

public actual fun setpgid(pid: PidT, pgid: PidT): PidT =
    wasmLibcVxworksSetpgid(vxworksNapiAddon, pid.toInt(), pgid.toInt()).toCInt()

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    wasmLibcVxworksWaitpid(vxworksNapiAddon, pid.toInt(), status.rawAddress.toString(), options.toInt()).toCInt()

public actual fun sysconf(attr: CInt): CLong =
    wasmLibcVxworksSysconf(vxworksNapiAddon, attr.toInt()).toLong().toCLong()

public actual fun setenv(envVarName: ConstPtr, envVarValue: ConstPtr, overwrite: CInt): CInt =
    wasmLibcVxworksSetenv(vxworksNapiAddon, envVarName.rawAddress.toString(), envVarValue.rawAddress.toString(), overwrite.toInt()).toCInt()

public actual fun unsetenv(envVarName: ConstPtr): CInt =
    wasmLibcVxworksUnsetenv(vxworksNapiAddon, envVarName.rawAddress.toString()).toCInt()

public actual fun realpath(fileName: ConstPtr, resolvedName: MutPtr): MutPtr =
    MutPtr(wasmLibcVxworksRealpath(vxworksNapiAddon, fileName.rawAddress.toString(), resolvedName.rawAddress.toString()).toLong())

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasmLibcVxworksLink(vxworksNapiAddon, src.rawAddress.toString(), dst.rawAddress.toString()).toCInt()

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsize: SizeT): SsizeT =
    wasmLibcVxworksReadlink(vxworksNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString(), bufsize.toLong().toString()).toLong().toIsize()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasmLibcVxworksSymlink(vxworksNapiAddon, path1.rawAddress.toString(), path2.rawAddress.toString()).toCInt()

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcVxworksOpendir(vxworksNapiAddon, name.rawAddress.toString()).toLong())

public actual fun rmdir(path: ConstPtr): CInt =
    wasmLibcVxworksRmdir(vxworksNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun mkdir(dirName: ConstPtr, mode: ModeT): CInt =
    wasmLibcVxworksMkdir(vxworksNapiAddon, dirName.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcVxworksChmod(vxworksNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fchmod(attr1: CInt, attr2: ModeT): CInt =
    wasmLibcVxworksFchmod(vxworksNapiAddon, attr1.toInt(), attr2.toInt()).toCInt()

public actual fun fsync(fd: CInt): CInt =
    wasmLibcVxworksFsync(vxworksNapiAddon, fd.toInt()).toCInt()

public actual fun closedir(ptr: MutPtr): CInt =
    wasmLibcVxworksClosedir(vxworksNapiAddon, ptr.rawAddress.toString()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcVxworksSchedGetPriorityMax(vxworksNapiAddon, policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcVxworksSchedGetPriorityMin(vxworksNapiAddon, policy.toInt()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcVxworksSchedSetparam(vxworksNapiAddon, pid.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcVxworksSchedGetparam(vxworksNapiAddon, pid.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcVxworksSchedSetscheduler(vxworksNapiAddon, pid.toInt(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcVxworksSchedGetscheduler(vxworksNapiAddon, pid.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasmLibcVxworksSchedRrGetInterval(vxworksNapiAddon, pid.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun schedYield(): CInt =
    wasmLibcVxworksSchedYield(vxworksNapiAddon).toCInt()

public actual fun errnoSet(err: CInt): CInt =
    wasmLibcVxworksErrnoSet(vxworksNapiAddon, err.toInt()).toCInt()

public actual fun errnoGet(): CInt =
    wasmLibcVxworksErrnoGet(vxworksNapiAddon).toCInt()

public actual fun setgid(gid: GidT): CInt =
    wasmLibcVxworksSetgid(vxworksNapiAddon, gid.toInt()).toCInt()

public actual fun getgid(): GidT =
    wasmLibcVxworksGetgid(vxworksNapiAddon).toCUshort()

public actual fun setuid(uid: UidT): CInt =
    wasmLibcVxworksSetuid(vxworksNapiAddon, uid.toInt()).toCInt()

public actual fun getuid(): UidT =
    wasmLibcVxworksGetuid(vxworksNapiAddon).toCUshort()

public actual fun sigemptyset(set: MutPtr): CInt =
    wasmLibcVxworksSigemptyset(vxworksNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    wasmLibcVxworksSigfillset(vxworksNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasmLibcVxworksSigdelset(vxworksNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasmLibcVxworksSigismember(vxworksNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    wasmLibcVxworksPthreadSigmask(vxworksNapiAddon, how.toInt(), set.rawAddress.toString(), oset.rawAddress.toString()).toCInt()

public actual fun kill(pid: PidT, signo: CInt): CInt =
    wasmLibcVxworksKill(vxworksNapiAddon, pid.toInt(), signo.toInt()).toCInt()

public actual fun sigqueue(pid: PidT, signo: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasmLibcVxworksSigqueue(vxworksNapiAddon, pid.toInt(), signo.toInt(), valueAddr.toString()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun taskKill(taskId: TaskId, signo: CInt): CInt =
    wasmLibcVxworksTaskKill(vxworksNapiAddon, taskId.toInt(), signo.toInt()).toCInt()

public actual fun raise(signo: CInt): CInt =
    wasmLibcVxworksRaise(vxworksNapiAddon, signo.toInt()).toCInt()

public actual fun taskIdSelf(): TaskId =
    wasmLibcVxworksTaskIdSelf(vxworksNapiAddon).toCInt()

public actual fun taskDelay(ticks: VxTicksT): CInt =
    wasmLibcVxworksTaskDelay(vxworksNapiAddon, ticks.toInt()).toCInt()

public actual fun taskNameSet(taskId: TaskId, taskName: MutPtr): CInt =
    wasmLibcVxworksTaskNameSet(vxworksNapiAddon, taskId.toInt(), taskName.rawAddress.toString()).toCInt()

public actual fun taskNameGet(taskId: TaskId, bufName: MutPtr, bufsize: SizeT): CInt =
    wasmLibcVxworksTaskNameGet(vxworksNapiAddon, taskId.toInt(), bufName.rawAddress.toString(), bufsize.toLong().toString()).toCInt()

public actual fun rtpInfoGet(rtpId: RtpId, rtpStruct: MutPtr): CInt =
    wasmLibcVxworksRtpInfoGet(vxworksNapiAddon, rtpId.toInt(), rtpStruct.rawAddress.toString()).toCInt()

public actual fun rtpSpawn(pubrtpFileName: ConstPtr, argv: MutPtr, envp: MutPtr, priority: CInt, uStackSize: SizeT, options: CInt, taskOptions: CInt): RtpId =
    wasmLibcVxworksRtpSpawn(vxworksNapiAddon, pubrtpFileName.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString(), priority.toInt(), uStackSize.toLong().toString(), options.toInt(), taskOptions.toInt()).toCInt()

public actual fun pathIsAbsolute(filepath: ConstPtr, pNameTail: MutPtr): Bool =
    wasmLibcVxworksPathIsAbsolute(vxworksNapiAddon, filepath.rawAddress.toString(), pNameTail.rawAddress.toString()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcVxworksWritev(vxworksNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcVxworksReadv(vxworksNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun randBytes(buf: MutPtr, length: CInt): CInt =
    wasmLibcVxworksRandBytes(vxworksNapiAddon, buf.rawAddress.toString(), length.toInt()).toCInt()

public actual fun randABytes(buf: MutPtr, length: CInt): CInt =
    wasmLibcVxworksRandABytes(vxworksNapiAddon, buf.rawAddress.toString(), length.toInt()).toCInt()

public actual fun randUBytes(buf: MutPtr, length: CInt): CInt =
    wasmLibcVxworksRandUBytes(vxworksNapiAddon, buf.rawAddress.toString(), length.toInt()).toCInt()

public actual fun randSecure(): CInt =
    wasmLibcVxworksRandSecure(vxworksNapiAddon).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasmLibcVxworksMqOpen(vxworksNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    wasmLibcVxworksMqClose(vxworksNapiAddon, mqd.toInt()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcVxworksMqUnlink(vxworksNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcVxworksMqReceive(vxworksNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toIsize()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcVxworksMqTimedreceive(vxworksNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcVxworksMqSend(vxworksNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcVxworksMqTimedsend(vxworksNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasmLibcVxworksMqGetattr(vxworksNapiAddon, mqd.toInt(), attr.rawAddress.toString()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasmLibcVxworksMqSetattr(vxworksNapiAddon, mqd.toInt(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()).toCInt()

public actual fun vxCpuEnabledGet(): CpusetT =
    wasmLibcVxworksVxCpuEnabledGet(vxworksNapiAddon).toUInt()

public actual fun vxCpuConfiguredGet(): CpusetT =
    wasmLibcVxworksVxCpuConfiguredGet(vxworksNapiAddon).toUInt()
