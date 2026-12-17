@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.solid

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.solid.aarch64.WcharT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadSolidNapiAddon(): JsAny?

private val solidNapiAddon: JsAny? = loadSolidNapiAddon()

@JsFun("(addon) => addon.libcSolidGetOPTARG()")
private external fun wasmLibcSolidGetOPTARG(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcSolidSetOPTARG(p0)")
private external fun wasmLibcSolidSetOPTARG(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcSolidGetOPTERR()")
private external fun wasmLibcSolidGetOPTERR(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcSolidSetOPTERR(p0)")
private external fun wasmLibcSolidSetOPTERR(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcSolidGetOPTIND()")
private external fun wasmLibcSolidGetOPTIND(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcSolidSetOPTIND(p0)")
private external fun wasmLibcSolidSetOPTIND(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcSolidGetOPTOPT()")
private external fun wasmLibcSolidGetOPTOPT(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcSolidSetOPTOPT(p0)")
private external fun wasmLibcSolidSetOPTOPT(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcSolidGetOPTRESET()")
private external fun wasmLibcSolidGetOPTRESET(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcSolidSetOPTRESET(p0)")
private external fun wasmLibcSolidSetOPTRESET(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcSolidGetSUBOPTARG()")
private external fun wasmLibcSolidGetSUBOPTARG(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcSolidSetSUBOPTARG(p0)")
private external fun wasmLibcSolidSetSUBOPTARG(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidIsalnum(p0)")
private external fun wasmLibcSolidIsalnum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsalpha(p0)")
private external fun wasmLibcSolidIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIscntrl(p0)")
private external fun wasmLibcSolidIscntrl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsdigit(p0)")
private external fun wasmLibcSolidIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsgraph(p0)")
private external fun wasmLibcSolidIsgraph(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIslower(p0)")
private external fun wasmLibcSolidIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsprint(p0)")
private external fun wasmLibcSolidIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIspunct(p0)")
private external fun wasmLibcSolidIspunct(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsspace(p0)")
private external fun wasmLibcSolidIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsupper(p0)")
private external fun wasmLibcSolidIsupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsxdigit(p0)")
private external fun wasmLibcSolidIsxdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidIsblank(p0)")
private external fun wasmLibcSolidIsblank(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidTolower(p0)")
private external fun wasmLibcSolidTolower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidToupper(p0)")
private external fun wasmLibcSolidToupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidGetStdioFile(p0)")
private external fun wasmLibcSolidGetStdioFile(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcSolidClearerr(p0)")
private external fun wasmLibcSolidClearerr(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidFclose(p0)")
private external fun wasmLibcSolidFclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidFeof(p0)")
private external fun wasmLibcSolidFeof(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidFerror(p0)")
private external fun wasmLibcSolidFerror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidFflush(p0)")
private external fun wasmLibcSolidFflush(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidFgetc(p0)")
private external fun wasmLibcSolidFgetc(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidFgets(p0, p1, p2)")
private external fun wasmLibcSolidFgets(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidFopen(p0, p1)")
private external fun wasmLibcSolidFopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidFprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidFprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidFputc(p0, p1)")
private external fun wasmLibcSolidFputc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidFputs(p0, p1)")
private external fun wasmLibcSolidFputs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidFread(p0, p1, p2, p3)")
private external fun wasmLibcSolidFread(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidFreopen(p0, p1, p2)")
private external fun wasmLibcSolidFreopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidFscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidFscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidFseek(p0, p1, p2)")
private external fun wasmLibcSolidFseek(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcSolidFtell(p0)")
private external fun wasmLibcSolidFtell(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidFwrite(p0, p1, p2, p3)")
private external fun wasmLibcSolidFwrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcSolidGetc(p0)")
private external fun wasmLibcSolidGetc(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcSolidGetchar()")
private external fun wasmLibcSolidGetchar(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcSolidPerror(p0)")
private external fun wasmLibcSolidPerror(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcSolidPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcSolidPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidPutc(p0, p1)")
private external fun wasmLibcSolidPutc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcSolidPutchar(p0)")
private external fun wasmLibcSolidPutchar(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidPuts(p0)")
private external fun wasmLibcSolidPuts(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidRemove(p0)")
private external fun wasmLibcSolidRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidRewind(p0)")
private external fun wasmLibcSolidRewind(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcSolidScanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcSolidScanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidSetbuf(p0, p1)")
private external fun wasmLibcSolidSetbuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidSetvbuf(p0, p1, p2, p3)")
private external fun wasmLibcSolidSetvbuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidSscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidSscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcSolidTmpfile()")
private external fun wasmLibcSolidTmpfile(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcSolidUngetc(p0, p1)")
private external fun wasmLibcSolidUngetc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVfprintf(p0, p1, p2)")
private external fun wasmLibcSolidVfprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidVprintf(p0, p1)")
private external fun wasmLibcSolidVprintf(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcSolidGets(p0)")
private external fun wasmLibcSolidGets(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidSprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidSprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcSolidTmpnam(p0)")
private external fun wasmLibcSolidTmpnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVsprintf(p0, p1, p2)")
private external fun wasmLibcSolidVsprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidRename(p0, p1)")
private external fun wasmLibcSolidRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidAsiprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidAsiprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidFiprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidFiprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidFiscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidFiscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcSolidIprintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcSolidIprintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcSolidIscanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcSolidIscanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidSiprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidSiprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidSiscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidSiscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcSolidSniprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcSolidSniprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVasiprintf(p0, p1, p2)")
private external fun wasmLibcSolidVasiprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVfiprintf(p0, p1, p2)")
private external fun wasmLibcSolidVfiprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVfiscanf(p0, p1, p2)")
private external fun wasmLibcSolidVfiscanf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidViprintf(p0, p1)")
private external fun wasmLibcSolidViprintf(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidViscanf(p0, p1)")
private external fun wasmLibcSolidViscanf(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVsiprintf(p0, p1, p2)")
private external fun wasmLibcSolidVsiprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVsiscanf(p0, p1, p2)")
private external fun wasmLibcSolidVsiscanf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidVsniprintf(p0, p1, p2, p3)")
private external fun wasmLibcSolidVsniprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidVdiprintf(p0, p1, p2)")
private external fun wasmLibcSolidVdiprintf(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidDiprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidDiprintf(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidFgetpos(p0, p1)")
private external fun wasmLibcSolidFgetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidFsetpos(p0, p1)")
private external fun wasmLibcSolidFsetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidFdopen(p0, p1)")
private external fun wasmLibcSolidFdopen(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcSolidFileno(p0)")
private external fun wasmLibcSolidFileno(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidFlockfile(p0)")
private external fun wasmLibcSolidFlockfile(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidFtrylockfile(p0)")
private external fun wasmLibcSolidFtrylockfile(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidFunlockfile(p0)")
private external fun wasmLibcSolidFunlockfile(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidGetcUnlocked(p0)")
private external fun wasmLibcSolidGetcUnlocked(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcSolidGetcharUnlocked()")
private external fun wasmLibcSolidGetcharUnlocked(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcSolidPutcUnlocked(p0, p1)")
private external fun wasmLibcSolidPutcUnlocked(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcSolidPutcharUnlocked(p0)")
private external fun wasmLibcSolidPutcharUnlocked(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcSolidSnprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcSolidSnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidVsnprintf(p0, p1, p2, p3)")
private external fun wasmLibcSolidVsnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcSolidGetw(p0)")
private external fun wasmLibcSolidGetw(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidPutw(p0, p1)")
private external fun wasmLibcSolidPutw(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidTempnam(p0, p1)")
private external fun wasmLibcSolidTempnam(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidFseeko(p0, p1, p2)")
private external fun wasmLibcSolidFseeko(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcSolidFtello(p0)")
private external fun wasmLibcSolidFtello(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidAtof(p0)")
private external fun wasmLibcSolidAtof(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0, p1) => addon.libcSolidStrtod(p0, p1)")
private external fun wasmLibcSolidStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon) => addon.libcSolidDrand48()")
private external fun wasmLibcSolidDrand48(addon: JsAny?): Double

@JsFun("(addon, p0) => addon.libcSolidErand48(p0)")
private external fun wasmLibcSolidErand48(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0, p1) => addon.libcSolidStrtof(p0, p1)")
private external fun wasmLibcSolidStrtof(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcSolidStrtold(p0, p1)")
private external fun wasmLibcSolidStrtold(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtodL(p0, p1, p2)")
private external fun wasmLibcSolidStrtodL(addon: JsAny?, p0: String, p1: String, p2: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtofL(p0, p1, p2)")
private external fun wasmLibcSolidStrtofL(addon: JsAny?, p0: String, p1: String, p2: String): Double

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtoldL(p0, p1, p2)")
private external fun wasmLibcSolidStrtoldL(addon: JsAny?, p0: String, p1: String, p2: String): Double

@JsFun("(addon, p0) => addon.libcSolidExit(p0)")
private external fun wasmLibcSolidExit(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcSolidAbort()")
private external fun wasmLibcSolidAbort(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcSolidAbs(p0)")
private external fun wasmLibcSolidAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidAtexit(p0)")
private external fun wasmLibcSolidAtexit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidAtoi(p0)")
private external fun wasmLibcSolidAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidAtol(p0)")
private external fun wasmLibcSolidAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidItoa(p0, p1, p2)")
private external fun wasmLibcSolidItoa(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidLtoa(p0, p1, p2)")
private external fun wasmLibcSolidLtoa(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidUltoa(p0, p1, p2)")
private external fun wasmLibcSolidUltoa(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcSolidBsearch(p0, p1, p2, p3, p4)")
private external fun wasmLibcSolidBsearch(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidCalloc(p0, p1)")
private external fun wasmLibcSolidCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidDiv(p0, p1, p2)")
private external fun wasmLibcSolidDiv(addon: JsAny?, p0: Int, p1: Int, p2: String)

@JsFun("(addon, p0) => addon.libcSolidFree(p0)")
private external fun wasmLibcSolidFree(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidGetenv(p0)")
private external fun wasmLibcSolidGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidLabs(p0)")
private external fun wasmLibcSolidLabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidLdiv(p0, p1, p2)")
private external fun wasmLibcSolidLdiv(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0) => addon.libcSolidMalloc(p0)")
private external fun wasmLibcSolidMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidQsort(p0, p1, p2, p3)")
private external fun wasmLibcSolidQsort(addon: JsAny?, p0: String, p1: String, p2: String, p3: String)

@JsFun("(addon) => addon.libcSolidRand()")
private external fun wasmLibcSolidRand(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcSolidRealloc(p0, p1)")
private external fun wasmLibcSolidRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcSolidSrand(p0)")
private external fun wasmLibcSolidSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtol(p0, p1, p2)")
private external fun wasmLibcSolidStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtoul(p0, p1, p2)")
private external fun wasmLibcSolidStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcSolidMblen(p0, p1)")
private external fun wasmLibcSolidMblen(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMbstowcs(p0, p1, p2)")
private external fun wasmLibcSolidMbstowcs(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidWctomb(p0, p1)")
private external fun wasmLibcSolidWctomb(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMbtowc(p0, p1, p2)")
private external fun wasmLibcSolidMbtowc(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidWcstombs(p0, p1, p2)")
private external fun wasmLibcSolidWcstombs(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcSolidRandR(p0)")
private external fun wasmLibcSolidRandR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidJrand48(p0)")
private external fun wasmLibcSolidJrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidLcong48(p0)")
private external fun wasmLibcSolidLcong48(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcSolidLrand48()")
private external fun wasmLibcSolidLrand48(addon: JsAny?): String

@JsFun("(addon) => addon.libcSolidMrand48()")
private external fun wasmLibcSolidMrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcSolidNrand48(p0)")
private external fun wasmLibcSolidNrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidSeed48(p0)")
private external fun wasmLibcSolidSeed48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidSrand48(p0)")
private external fun wasmLibcSolidSrand48(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidPutenv(p0)")
private external fun wasmLibcSolidPutenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidA64l(p0)")
private external fun wasmLibcSolidA64l(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidL64a(p0)")
private external fun wasmLibcSolidL64a(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcSolidRandom()")
private external fun wasmLibcSolidRandom(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcSolidSetstate(p0)")
private external fun wasmLibcSolidSetstate(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidInitstate(p0, p1, p2)")
private external fun wasmLibcSolidInitstate(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcSolidSrandom(p0)")
private external fun wasmLibcSolidSrandom(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcSolidMkostemp(p0, p1)")
private external fun wasmLibcSolidMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMkostemps(p0, p1, p2)")
private external fun wasmLibcSolidMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcSolidMkdtemp(p0)")
private external fun wasmLibcSolidMkdtemp(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidMkstemp(p0)")
private external fun wasmLibcSolidMkstemp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidMktemp(p0)")
private external fun wasmLibcSolidMktemp(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidAtoll(p0)")
private external fun wasmLibcSolidAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidLlabs(p0)")
private external fun wasmLibcSolidLlabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidLldiv(p0, p1, p2)")
private external fun wasmLibcSolidLldiv(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtoll(p0, p1, p2)")
private external fun wasmLibcSolidStrtoll(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtoull(p0, p1, p2)")
private external fun wasmLibcSolidStrtoull(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcSolidAlignedAlloc(p0, p1)")
private external fun wasmLibcSolidAlignedAlloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcSolidAtQuickExit(p0)")
private external fun wasmLibcSolidAtQuickExit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidQuickExit(p0)")
private external fun wasmLibcSolidQuickExit(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcSolidSetenv(p0, p1, p2)")
private external fun wasmLibcSolidSetenv(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcSolidUnsetenv(p0)")
private external fun wasmLibcSolidUnsetenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcSolidHumanizeNumber(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcSolidHumanizeNumber(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1) => addon.libcSolidDehumanizeNumber(p0, p1)")
private external fun wasmLibcSolidDehumanizeNumber(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidGetenvR(p0, p1, p2)")
private external fun wasmLibcSolidGetenvR(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidHeapsort(p0, p1, p2, p3)")
private external fun wasmLibcSolidHeapsort(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidMergesort(p0, p1, p2, p3)")
private external fun wasmLibcSolidMergesort(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidRadixsort(p0, p1, p2, p3)")
private external fun wasmLibcSolidRadixsort(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidSradixsort(p0, p1, p2, p3)")
private external fun wasmLibcSolidSradixsort(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon) => addon.libcSolidGetprogname()")
private external fun wasmLibcSolidGetprogname(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcSolidSetprogname(p0)")
private external fun wasmLibcSolidSetprogname(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidQabs(p0)")
private external fun wasmLibcSolidQabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtoq(p0, p1, p2)")
private external fun wasmLibcSolidStrtoq(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtouq(p0, p1, p2)")
private external fun wasmLibcSolidStrtouq(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrsuftoll(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrsuftoll(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcSolidStrsuftollx(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcSolidStrsuftollx(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidL64aR(p0, p1, p2)")
private external fun wasmLibcSolidL64aR(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidQdiv(p0, p1, p2)")
private external fun wasmLibcSolidQdiv(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrtolL(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrtolL(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrtoulL(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrtoulL(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrtollL(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrtollL(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrtoullL(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrtoullL(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrtoqL(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrtoqL(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrtouqL(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrtouqL(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0) => addon.libcSolidMbCurMaxL(p0)")
private external fun wasmLibcSolidMbCurMaxL(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMblenL(p0, p1, p2)")
private external fun wasmLibcSolidMblenL(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidMbstowcsL(p0, p1, p2, p3)")
private external fun wasmLibcSolidMbstowcsL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidWctombL(p0, p1, p2)")
private external fun wasmLibcSolidWctombL(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidMbtowcL(p0, p1, p2, p3)")
private external fun wasmLibcSolidMbtowcL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidWcstombsL(p0, p1, p2, p3)")
private external fun wasmLibcSolidWcstombsL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMemchr(p0, p1, p2)")
private external fun wasmLibcSolidMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMemcmp(p0, p1, p2)")
private external fun wasmLibcSolidMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMemcpy(p0, p1, p2)")
private external fun wasmLibcSolidMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMemmove(p0, p1, p2)")
private external fun wasmLibcSolidMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMemset(p0, p1, p2)")
private external fun wasmLibcSolidMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrcat(p0, p1)")
private external fun wasmLibcSolidStrcat(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrchr(p0, p1)")
private external fun wasmLibcSolidStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrcmp(p0, p1)")
private external fun wasmLibcSolidStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidStrcoll(p0, p1)")
private external fun wasmLibcSolidStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidStrcpy(p0, p1)")
private external fun wasmLibcSolidStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrcspn(p0, p1)")
private external fun wasmLibcSolidStrcspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcSolidStrerror(p0)")
private external fun wasmLibcSolidStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcSolidStrlen(p0)")
private external fun wasmLibcSolidStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrncat(p0, p1, p2)")
private external fun wasmLibcSolidStrncat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrncmp(p0, p1, p2)")
private external fun wasmLibcSolidStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrncpy(p0, p1, p2)")
private external fun wasmLibcSolidStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrpbrk(p0, p1)")
private external fun wasmLibcSolidStrpbrk(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrrchr(p0, p1)")
private external fun wasmLibcSolidStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrspn(p0, p1)")
private external fun wasmLibcSolidStrspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrstr(p0, p1)")
private external fun wasmLibcSolidStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrtok(p0, p1)")
private external fun wasmLibcSolidStrtok(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrtokR(p0, p1, p2)")
private external fun wasmLibcSolidStrtokR(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrerrorR(p0, p1, p2)")
private external fun wasmLibcSolidStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrxfrm(p0, p1, p2)")
private external fun wasmLibcSolidStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidMemccpy(p0, p1, p2, p3)")
private external fun wasmLibcSolidMemccpy(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0) => addon.libcSolidStrdup(p0)")
private external fun wasmLibcSolidStrdup(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStpcpy(p0, p1)")
private external fun wasmLibcSolidStpcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStpncpy(p0, p1, p2)")
private external fun wasmLibcSolidStpncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrnlen(p0, p1)")
private external fun wasmLibcSolidStrnlen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidMemmem(p0, p1, p2, p3)")
private external fun wasmLibcSolidMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrcasestr(p0, p1)")
private external fun wasmLibcSolidStrcasestr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrlcat(p0, p1, p2)")
private external fun wasmLibcSolidStrlcat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrlcpy(p0, p1, p2)")
private external fun wasmLibcSolidStrlcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrsep(p0, p1)")
private external fun wasmLibcSolidStrsep(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStresep(p0, p1, p2)")
private external fun wasmLibcSolidStresep(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrndup(p0, p1)")
private external fun wasmLibcSolidStrndup(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidMemrchr(p0, p1, p2)")
private external fun wasmLibcSolidMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidExplicitMemset(p0, p1, p2)")
private external fun wasmLibcSolidExplicitMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidConsttimeMemequal(p0, p1, p2)")
private external fun wasmLibcSolidConsttimeMemequal(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrcollL(p0, p1, p2)")
private external fun wasmLibcSolidStrcollL(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrxfrmL(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrxfrmL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrerrorL(p0, p1)")
private external fun wasmLibcSolidStrerrorL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidBcmp(p0, p1, p2)")
private external fun wasmLibcSolidBcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidBcopy(p0, p1, p2)")
private external fun wasmLibcSolidBcopy(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1) => addon.libcSolidBzero(p0, p1)")
private external fun wasmLibcSolidBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcSolidFfs(p0)")
private external fun wasmLibcSolidFfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidPopcount(p0)")
private external fun wasmLibcSolidPopcount(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidPopcountl(p0)")
private external fun wasmLibcSolidPopcountl(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidPopcountll(p0)")
private external fun wasmLibcSolidPopcountll(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidPopcount32(p0)")
private external fun wasmLibcSolidPopcount32(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidPopcount64(p0)")
private external fun wasmLibcSolidPopcount64(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidRindex(p0, p1)")
private external fun wasmLibcSolidRindex(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcSolidStrcasecmp(p0, p1)")
private external fun wasmLibcSolidStrcasecmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidStrncasecmp(p0, p1, p2)")
private external fun wasmLibcSolidStrncasecmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidSignal(p0, p1)")
private external fun wasmLibcSolidSignal(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcSolidRaise(p0)")
private external fun wasmLibcSolidRaise(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidAsctime(p0)")
private external fun wasmLibcSolidAsctime(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcSolidClock()")
private external fun wasmLibcSolidClock(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcSolidCtime(p0)")
private external fun wasmLibcSolidCtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidDifftime(p0, p1)")
private external fun wasmLibcSolidDifftime(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0) => addon.libcSolidGmtime(p0)")
private external fun wasmLibcSolidGmtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidLocaltime(p0)")
private external fun wasmLibcSolidLocaltime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidTime(p0)")
private external fun wasmLibcSolidTime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidMktime(p0)")
private external fun wasmLibcSolidMktime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcSolidStrftime(p0, p1, p2, p3)")
private external fun wasmLibcSolidStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidUtime(p0, p1)")
private external fun wasmLibcSolidUtime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidAsctimeR(p0, p1)")
private external fun wasmLibcSolidAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidCtimeR(p0, p1)")
private external fun wasmLibcSolidCtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidGmtimeR(p0, p1)")
private external fun wasmLibcSolidGmtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidLocaltimeR(p0, p1)")
private external fun wasmLibcSolidLocaltimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidStat(p0, p1)")
private external fun wasmLibcSolidStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidLstat(p0, p1)")
private external fun wasmLibcSolidLstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidFstat(p0, p1)")
private external fun wasmLibcSolidFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidChmod(p0, p1)")
private external fun wasmLibcSolidChmod(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcSolidMkdir(p0, p1)")
private external fun wasmLibcSolidMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcSolidCreat(p0, p1)")
private external fun wasmLibcSolidCreat(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcSolidClose(p0)")
private external fun wasmLibcSolidClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidRead(p0, p1, p2)")
private external fun wasmLibcSolidRead(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidWrite(p0, p1, p2)")
private external fun wasmLibcSolidWrite(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcSolidUnlink(p0)")
private external fun wasmLibcSolidUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidTell(p0)")
private external fun wasmLibcSolidTell(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcSolidDup(p0)")
private external fun wasmLibcSolidDup(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcSolidDup2(p0, p1)")
private external fun wasmLibcSolidDup2(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcSolidAccess(p0, p1)")
private external fun wasmLibcSolidAccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcSolidRmdir(p0)")
private external fun wasmLibcSolidRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidChdir(p0)")
private external fun wasmLibcSolidChdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcSolidGetwd(p0)")
private external fun wasmLibcSolidGetwd(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidGetcwd(p0, p1)")
private external fun wasmLibcSolidGetcwd(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidGetopt(p0, p1, p2)")
private external fun wasmLibcSolidGetopt(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcSolidGetsubopt(p0, p1, p2)")
private external fun wasmLibcSolidGetsubopt(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcSolidFcntl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcSolidFcntl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcSolidGetpid()")
private external fun wasmLibcSolidGetpid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcSolidSleep(p0)")
private external fun wasmLibcSolidSleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcSolidUsleep(p0)")
private external fun wasmLibcSolidUsleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcSolidLocaleconv()")
private external fun wasmLibcSolidLocaleconv(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcSolidSetlocale(p0, p1)")
private external fun wasmLibcSolidSetlocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcSolidDuplocale(p0)")
private external fun wasmLibcSolidDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcSolidFreelocale(p0)")
private external fun wasmLibcSolidFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcSolidLocaleconvL(p0)")
private external fun wasmLibcSolidLocaleconvL(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidNewlocale(p0, p1, p2)")
private external fun wasmLibcSolidNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcSolidNlLanginfo(p0)")
private external fun wasmLibcSolidNlLanginfo(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidNlLanginfoL(p0, p1)")
private external fun wasmLibcSolidNlLanginfoL(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcSolidMemalign(p0, p1)")
private external fun wasmLibcSolidMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcSolidLseek(p0, p1, p2)")
private external fun wasmLibcSolidLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

public actual var OPTARG: MutPtr
    get() = MutPtr(wasmLibcSolidGetOPTARG(solidNapiAddon).toLong())
    set(value) {
        wasmLibcSolidSetOPTARG(solidNapiAddon, value.rawAddress.toString())
    }

public actual var OPTERR: CInt
    get() = wasmLibcSolidGetOPTERR(solidNapiAddon).toCInt()
    set(value) {
        wasmLibcSolidSetOPTERR(solidNapiAddon, value.toInt())
    }

public actual var OPTIND: CInt
    get() = wasmLibcSolidGetOPTIND(solidNapiAddon).toCInt()
    set(value) {
        wasmLibcSolidSetOPTIND(solidNapiAddon, value.toInt())
    }

public actual var OPTOPT: CInt
    get() = wasmLibcSolidGetOPTOPT(solidNapiAddon).toCInt()
    set(value) {
        wasmLibcSolidSetOPTOPT(solidNapiAddon, value.toInt())
    }

public actual var OPTRESET: CInt
    get() = wasmLibcSolidGetOPTRESET(solidNapiAddon).toCInt()
    set(value) {
        wasmLibcSolidSetOPTRESET(solidNapiAddon, value.toInt())
    }

public actual var SUBOPTARG: MutPtr
    get() = MutPtr(wasmLibcSolidGetSUBOPTARG(solidNapiAddon).toLong())
    set(value) {
        wasmLibcSolidSetSUBOPTARG(solidNapiAddon, value.rawAddress.toString())
    }

public actual fun isalnum(c: CInt): CInt =
    wasmLibcSolidIsalnum(solidNapiAddon, c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcSolidIsalpha(solidNapiAddon, c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    wasmLibcSolidIscntrl(solidNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcSolidIsdigit(solidNapiAddon, c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    wasmLibcSolidIsgraph(solidNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcSolidIslower(solidNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcSolidIsprint(solidNapiAddon, c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    wasmLibcSolidIspunct(solidNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcSolidIsspace(solidNapiAddon, c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    wasmLibcSolidIsupper(solidNapiAddon, c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    wasmLibcSolidIsxdigit(solidNapiAddon, c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    wasmLibcSolidIsblank(solidNapiAddon, c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    wasmLibcSolidTolower(solidNapiAddon, c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    wasmLibcSolidToupper(solidNapiAddon, c.toInt()).toCInt()

public actual fun getStdioFile(fileno: CInt): MutPtr =
    MutPtr(wasmLibcSolidGetStdioFile(solidNapiAddon, fileno.toInt()).toLong())

public actual fun clearerr(arg1: MutPtr) {
    wasmLibcSolidClearerr(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun fclose(arg1: MutPtr): CInt =
    wasmLibcSolidFclose(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun feof(arg1: MutPtr): CInt =
    wasmLibcSolidFeof(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun ferror(arg1: MutPtr): CInt =
    wasmLibcSolidFerror(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun fflush(arg1: MutPtr): CInt =
    wasmLibcSolidFflush(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun fgetc(arg1: MutPtr): CInt =
    wasmLibcSolidFgetc(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun fgets(arg1: MutPtr, arg2: CInt, arg3: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidFgets(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.rawAddress.toString()).toLong())

public actual fun fopen(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidFopen(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun fprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidFprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fputc(arg1: CInt, arg2: MutPtr): CInt =
    wasmLibcSolidFputc(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toCInt()

public actual fun fputs(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasmLibcSolidFputs(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun fread(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: MutPtr): SizeT =
    wasmLibcSolidFread(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), arg4.rawAddress.toString()).toULong().toUsize()

public actual fun freopen(arg1: ConstPtr, arg2: ConstPtr, arg3: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidFreopen(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toLong())

public actual fun fscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidFscanf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fseek(arg1: MutPtr, arg2: CLong, arg3: CInt): CInt =
    wasmLibcSolidFseek(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toInt()).toCInt()

public actual fun ftell(arg1: MutPtr): CLong =
    wasmLibcSolidFtell(solidNapiAddon, arg1.rawAddress.toString()).toLong().toCLong()

public actual fun fwrite(arg1: ConstPtr, arg2: SizeT, arg3: SizeT, arg4: MutPtr): SizeT =
    wasmLibcSolidFwrite(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), arg4.rawAddress.toString()).toULong().toUsize()

public actual fun getc(arg1: MutPtr): CInt =
    wasmLibcSolidGetc(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun getchar(): CInt =
    wasmLibcSolidGetchar(solidNapiAddon).toCInt()

public actual fun perror(arg1: ConstPtr) {
    wasmLibcSolidPerror(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun printf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidPrintf(solidNapiAddon, arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun putc(arg1: CInt, arg2: MutPtr): CInt =
    wasmLibcSolidPutc(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toCInt()

public actual fun putchar(arg1: CInt): CInt =
    wasmLibcSolidPutchar(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun puts(arg1: ConstPtr): CInt =
    wasmLibcSolidPuts(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun remove(arg1: ConstPtr): CInt =
    wasmLibcSolidRemove(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun rewind(arg1: MutPtr) {
    wasmLibcSolidRewind(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun scanf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidScanf(solidNapiAddon, arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun setbuf(arg1: MutPtr, arg2: MutPtr) {
    wasmLibcSolidSetbuf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString())
}

public actual fun setvbuf(arg1: MutPtr, arg2: MutPtr, arg3: CInt, arg4: SizeT): CInt =
    wasmLibcSolidSetvbuf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toCInt()

public actual fun sscanf(arg1: ConstPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidSscanf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(wasmLibcSolidTmpfile(solidNapiAddon).toLong())

public actual fun ungetc(arg1: CInt, arg2: MutPtr): CInt =
    wasmLibcSolidUngetc(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toCInt()

public actual fun vfprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVfprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun vprintf(arg1: ConstPtr, arg2: VaList): CInt =
    wasmLibcSolidVprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun gets(arg1: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidGets(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun sprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidSprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun tmpnam(arg1: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidTmpnam(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun vsprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVsprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun rename(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasmLibcSolidRename(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun asiprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidAsiprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fiprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidFiprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fiscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidFiscanf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun iprintf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidIprintf(solidNapiAddon, arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun iscanf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidIscanf(solidNapiAddon, arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun siprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidSiprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun siscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidSiscanf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sniprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidSniprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun vasiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVasiprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun vfiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVfiprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun vfiscanf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVfiscanf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun viprintf(arg1: ConstPtr, arg2: VaList): CInt =
    wasmLibcSolidViprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun viscanf(arg1: ConstPtr, arg2: VaList): CInt =
    wasmLibcSolidViscanf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun vsiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVsiprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun vsiscanf(arg1: ConstPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVsiscanf(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun vsniprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: VaList): CInt =
    wasmLibcSolidVsniprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()).toCInt()

public actual fun vdiprintf(arg1: CInt, arg2: ConstPtr, arg3: VaList): CInt =
    wasmLibcSolidVdiprintf(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun diprintf(arg1: CInt, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidDiprintf(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fgetpos(arg1: MutPtr, arg2: MutPtr): CInt =
    wasmLibcSolidFgetpos(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun fsetpos(arg1: MutPtr, arg2: ConstPtr): CInt =
    wasmLibcSolidFsetpos(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun fdopen(arg1: CInt, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidFdopen(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toLong())

public actual fun fileno(arg1: MutPtr): CInt =
    wasmLibcSolidFileno(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun flockfile(arg1: MutPtr) {
    wasmLibcSolidFlockfile(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun ftrylockfile(arg1: MutPtr): CInt =
    wasmLibcSolidFtrylockfile(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun funlockfile(arg1: MutPtr) {
    wasmLibcSolidFunlockfile(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun getcUnlocked(arg1: MutPtr): CInt =
    wasmLibcSolidGetcUnlocked(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun getcharUnlocked(): CInt =
    wasmLibcSolidGetcharUnlocked(solidNapiAddon).toCInt()

public actual fun putcUnlocked(arg1: CInt, arg2: MutPtr): CInt =
    wasmLibcSolidPutcUnlocked(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toCInt()

public actual fun putcharUnlocked(arg1: CInt): CInt =
    wasmLibcSolidPutcharUnlocked(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun snprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcSolidSnprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun vsnprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: VaList): CInt =
    wasmLibcSolidVsnprintf(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()).toCInt()

public actual fun getw(arg1: MutPtr): CInt =
    wasmLibcSolidGetw(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun putw(arg1: CInt, arg2: MutPtr): CInt =
    wasmLibcSolidPutw(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toCInt()

public actual fun tempnam(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidTempnam(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasmLibcSolidFseeko(solidNapiAddon, stream.rawAddress.toString(), offset.toString(), whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    wasmLibcSolidFtello(solidNapiAddon, stream.rawAddress.toString()).toLong()

public actual fun atof(arg1: ConstPtr): Double =
    wasmLibcSolidAtof(solidNapiAddon, arg1.rawAddress.toString())

public actual fun strtod(arg1: ConstPtr, arg2: MutPtr): Double =
    wasmLibcSolidStrtod(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString())

public actual fun drand48(): Double =
    wasmLibcSolidDrand48(solidNapiAddon)

public actual fun erand48(arg1: MutPtr): Double =
    wasmLibcSolidErand48(solidNapiAddon, arg1.rawAddress.toString())

public actual fun strtof(arg1: ConstPtr, arg2: MutPtr): Float =
    wasmLibcSolidStrtof(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toFloat()

public actual fun strtold(arg1: ConstPtr, arg2: MutPtr): Double =
    wasmLibcSolidStrtold(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString())

public actual fun strtodL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Double =
    wasmLibcSolidStrtodL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString())

public actual fun strtofL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Float =
    wasmLibcSolidStrtofL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toFloat()

public actual fun strtoldL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Double =
    wasmLibcSolidStrtoldL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString())

public actual fun exit(arg1: CInt): Nothing {
    wasmLibcSolidExit(solidNapiAddon, arg1.toInt())
    kmAbort()
}

public actual fun abort(): Nothing {
    wasmLibcSolidAbort(solidNapiAddon)
    kmAbort()
}

public actual fun abs(arg1: CInt): CInt =
    wasmLibcSolidAbs(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun atexit(arg1: CFnPtr?): CInt =
    wasmLibcSolidAtexit(solidNapiAddon, (arg1?.rawAddress ?: 0L).toString()).toCInt()

public actual fun atoi(arg1: ConstPtr): CInt =
    wasmLibcSolidAtoi(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun atol(arg1: ConstPtr): CLong =
    wasmLibcSolidAtol(solidNapiAddon, arg1.rawAddress.toString()).toLong().toCLong()

public actual fun itoa(arg1: CInt, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr(wasmLibcSolidItoa(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.toInt()).toLong())

public actual fun ltoa(arg1: CLong, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr(wasmLibcSolidLtoa(solidNapiAddon, arg1.toLong().toString(), arg2.rawAddress.toString(), arg3.toInt()).toLong())

public actual fun ultoa(arg1: CUlong, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr(wasmLibcSolidUltoa(solidNapiAddon, arg1.toLong().toString(), arg2.rawAddress.toString(), arg3.toInt()).toLong())

public actual fun bsearch(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT, arg4: SizeT, arg5: CFnPtr?): MutPtr =
    MutPtr(wasmLibcSolidBsearch(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString(), (arg5?.rawAddress ?: 0L).toString()).toLong())

public actual fun calloc(arg1: SizeT, arg2: SizeT): MutPtr =
    MutPtr(wasmLibcSolidCalloc(solidNapiAddon, arg1.toLong().toString(), arg2.toLong().toString()).toLong())

public actual fun div(arg1: CInt, arg2: CInt): DivT {
    val kmRetLayout = DivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcSolidDiv(solidNapiAddon, arg1.toInt(), arg2.toInt(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun free(arg1: MutPtr) {
    wasmLibcSolidFree(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun getenv(arg1: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidGetenv(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun labs(arg1: CLong): CLong =
    wasmLibcSolidLabs(solidNapiAddon, arg1.toLong().toString()).toLong().toCLong()

public actual fun ldiv(arg1: CLong, arg2: CLong): LdivT {
    val kmRetLayout = LdivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcSolidLdiv(solidNapiAddon, arg1.toLong().toString(), arg2.toLong().toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun malloc(arg1: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMalloc(solidNapiAddon, arg1.toLong().toString()).toLong())

public actual fun qsort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?) {
    wasmLibcSolidQsort(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), (arg4?.rawAddress ?: 0L).toString())
}

public actual fun rand(): CInt =
    wasmLibcSolidRand(solidNapiAddon).toCInt()

public actual fun realloc(arg1: MutPtr, arg2: SizeT): MutPtr =
    MutPtr(wasmLibcSolidRealloc(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString()).toLong())

public actual fun srand(arg1: CUint) {
    wasmLibcSolidSrand(solidNapiAddon, arg1.toInt())
}

public actual fun strtol(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CLong =
    wasmLibcSolidStrtol(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toLong().toCLong()

public actual fun strtoul(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CUlong =
    wasmLibcSolidStrtoul(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toULong().toCUlong()

public actual fun mblen(arg1: ConstPtr, arg2: SizeT): CInt =
    wasmLibcSolidMblen(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString()).toCInt()

public actual fun mbstowcs(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasmLibcSolidMbstowcs(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toULong().toUsize()

public actual fun wctomb(arg1: MutPtr, arg2: WcharT): CInt =
    wasmLibcSolidWctomb(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toCInt()

public actual fun mbtowc(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasmLibcSolidMbtowc(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun wcstombs(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasmLibcSolidWcstombs(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toULong().toUsize()

public actual fun randR(arg1: MutPtr): CInt =
    wasmLibcSolidRandR(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun jrand48(arg1: MutPtr): CLong =
    wasmLibcSolidJrand48(solidNapiAddon, arg1.rawAddress.toString()).toLong().toCLong()

public actual fun lcong48(arg1: MutPtr) {
    wasmLibcSolidLcong48(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun lrand48(): CLong =
    wasmLibcSolidLrand48(solidNapiAddon).toLong().toCLong()

public actual fun mrand48(): CLong =
    wasmLibcSolidMrand48(solidNapiAddon).toLong().toCLong()

public actual fun nrand48(arg1: MutPtr): CLong =
    wasmLibcSolidNrand48(solidNapiAddon, arg1.rawAddress.toString()).toLong().toCLong()

public actual fun seed48(arg1: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidSeed48(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun srand48(arg1: CLong) {
    wasmLibcSolidSrand48(solidNapiAddon, arg1.toLong().toString())
}

public actual fun putenv(arg1: MutPtr): CInt =
    wasmLibcSolidPutenv(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun a64l(arg1: ConstPtr): CLong =
    wasmLibcSolidA64l(solidNapiAddon, arg1.rawAddress.toString()).toLong().toCLong()

public actual fun l64a(arg1: CLong): MutPtr =
    MutPtr(wasmLibcSolidL64a(solidNapiAddon, arg1.toLong().toString()).toLong())

public actual fun random(): CLong =
    wasmLibcSolidRandom(solidNapiAddon).toLong().toCLong()

public actual fun setstate(arg1: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidSetstate(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun initstate(arg1: CUint, arg2: MutPtr, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidInitstate(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.toLong().toString()).toLong())

public actual fun srandom(arg1: CUint) {
    wasmLibcSolidSrandom(solidNapiAddon, arg1.toInt())
}

public actual fun mkostemp(arg1: MutPtr, arg2: CInt): CInt =
    wasmLibcSolidMkostemp(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toCInt()

public actual fun mkostemps(arg1: MutPtr, arg2: CInt, arg3: CInt): CInt =
    wasmLibcSolidMkostemps(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.toInt()).toCInt()

public actual fun mkdtemp(arg1: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidMkdtemp(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun mkstemp(arg1: MutPtr): CInt =
    wasmLibcSolidMkstemp(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun mktemp(arg1: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidMktemp(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun atoll(arg1: ConstPtr): CLonglong =
    wasmLibcSolidAtoll(solidNapiAddon, arg1.rawAddress.toString()).toLong().toCLonglong()

public actual fun llabs(arg1: CLonglong): CLonglong =
    wasmLibcSolidLlabs(solidNapiAddon, arg1.toLong().toString()).toLong().toCLonglong()

public actual fun lldiv(arg1: CLonglong, arg2: CLonglong): LldivT {
    val kmRetLayout = LldivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcSolidLldiv(solidNapiAddon, arg1.toLong().toString(), arg2.toLong().toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun strtoll(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CLonglong =
    wasmLibcSolidStrtoll(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toLong().toCLonglong()

public actual fun strtoull(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CUlonglong =
    wasmLibcSolidStrtoull(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toULong().toCUlonglong()

public actual fun alignedAlloc(arg1: SizeT, arg2: SizeT): MutPtr =
    MutPtr(wasmLibcSolidAlignedAlloc(solidNapiAddon, arg1.toLong().toString(), arg2.toLong().toString()).toLong())

public actual fun atQuickExit(arg1: CFnPtr?): CInt =
    wasmLibcSolidAtQuickExit(solidNapiAddon, (arg1?.rawAddress ?: 0L).toString()).toCInt()

public actual fun quickExit(arg1: CInt) {
    wasmLibcSolidQuickExit(solidNapiAddon, arg1.toInt())
}

public actual fun setenv(arg1: ConstPtr, arg2: ConstPtr, arg3: CInt): CInt =
    wasmLibcSolidSetenv(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toCInt()

public actual fun unsetenv(arg1: ConstPtr): CInt =
    wasmLibcSolidUnsetenv(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun humanizeNumber(arg1: MutPtr, arg2: SizeT, arg3: Long, arg4: ConstPtr, arg5: CInt, arg6: CInt): CInt =
    wasmLibcSolidHumanizeNumber(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toString(), arg4.rawAddress.toString(), arg5.toInt(), arg6.toInt()).toCInt()

public actual fun dehumanizeNumber(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasmLibcSolidDehumanizeNumber(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun getenvR(arg1: ConstPtr, arg2: MutPtr, arg3: SizeT): CInt =
    wasmLibcSolidGetenvR(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun heapsort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?): CInt =
    wasmLibcSolidHeapsort(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), (arg4?.rawAddress ?: 0L).toString()).toCInt()

public actual fun mergesort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?): CInt =
    wasmLibcSolidMergesort(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), (arg4?.rawAddress ?: 0L).toString()).toCInt()

public actual fun radixsort(arg1: MutPtr, arg2: CInt, arg3: ConstPtr, arg4: CUint): CInt =
    wasmLibcSolidRadixsort(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.rawAddress.toString(), arg4.toInt()).toCInt()

public actual fun sradixsort(arg1: MutPtr, arg2: CInt, arg3: ConstPtr, arg4: CUint): CInt =
    wasmLibcSolidSradixsort(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.rawAddress.toString(), arg4.toInt()).toCInt()

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasmLibcSolidGetprogname(solidNapiAddon).toLong())

public actual fun setprogname(arg1: ConstPtr) {
    wasmLibcSolidSetprogname(solidNapiAddon, arg1.rawAddress.toString())
}

public actual fun qabs(arg1: QuadT): QuadT =
    wasmLibcSolidQabs(solidNapiAddon, arg1.toString()).toLong()

public actual fun strtoq(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): QuadT =
    wasmLibcSolidStrtoq(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toLong()

public actual fun strtouq(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): UQuadT =
    wasmLibcSolidStrtouq(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toULong()

public actual fun strsuftoll(arg1: ConstPtr, arg2: ConstPtr, arg3: CLonglong, arg4: CLonglong): CLonglong =
    wasmLibcSolidStrsuftoll(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()).toLong().toCLonglong()

public actual fun strsuftollx(arg1: ConstPtr, arg2: ConstPtr, arg3: CLonglong, arg4: CLonglong, arg5: MutPtr, arg6: SizeT): CLonglong =
    wasmLibcSolidStrsuftollx(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString(), arg5.rawAddress.toString(), arg6.toLong().toString()).toLong().toCLonglong()

public actual fun l64aR(arg1: CLong, arg2: MutPtr, arg3: CInt): CInt =
    wasmLibcSolidL64aR(solidNapiAddon, arg1.toLong().toString(), arg2.rawAddress.toString(), arg3.toInt()).toCInt()

public actual fun qdiv(arg1: QuadT, arg2: QuadT): QdivT {
    val kmRetLayout = QdivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcSolidQdiv(solidNapiAddon, arg1.toString(), arg2.toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun strtolL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CLong =
    wasmLibcSolidStrtolL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toLong().toCLong()

public actual fun strtoulL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CUlong =
    wasmLibcSolidStrtoulL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toULong().toCUlong()

public actual fun strtollL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CLonglong =
    wasmLibcSolidStrtollL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toLong().toCLonglong()

public actual fun strtoullL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CUlonglong =
    wasmLibcSolidStrtoullL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toULong().toCUlonglong()

public actual fun strtoqL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): QuadT =
    wasmLibcSolidStrtoqL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toLong()

public actual fun strtouqL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): UQuadT =
    wasmLibcSolidStrtouqL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toULong()

public actual fun mbCurMaxL(arg1: LocaleT): SizeT =
    wasmLibcSolidMbCurMaxL(solidNapiAddon, arg1.toLong().toString()).toULong().toUsize()

public actual fun mblenL(arg1: ConstPtr, arg2: SizeT, arg3: LocaleT): CInt =
    wasmLibcSolidMblenL(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString()).toCInt()

public actual fun mbstowcsL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    wasmLibcSolidMbstowcsL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()).toULong().toUsize()

public actual fun wctombL(arg1: MutPtr, arg2: WcharT, arg3: LocaleT): CInt =
    wasmLibcSolidWctombL(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()).toCInt()

public actual fun mbtowcL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): CInt =
    wasmLibcSolidMbtowcL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()).toCInt()

public actual fun wcstombsL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    wasmLibcSolidWcstombsL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()).toULong().toUsize()

public actual fun memchr(arg1: ConstPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemchr(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()).toLong())

public actual fun memcmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasmLibcSolidMemcmp(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun memcpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemcpy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toLong())

public actual fun memmove(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemmove(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toLong())

public actual fun memset(arg1: MutPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemset(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()).toLong())

public actual fun strcat(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrcat(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun strchr(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr(wasmLibcSolidStrchr(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toLong())

public actual fun strcmp(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasmLibcSolidStrcmp(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun strcoll(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasmLibcSolidStrcoll(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun strcpy(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrcpy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun strcspn(arg1: ConstPtr, arg2: ConstPtr): SizeT =
    wasmLibcSolidStrcspn(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toULong().toUsize()

public actual fun strerror(arg1: CInt): MutPtr =
    MutPtr(wasmLibcSolidStrerror(solidNapiAddon, arg1.toInt()).toLong())

public actual fun strlen(arg1: ConstPtr): SizeT =
    wasmLibcSolidStrlen(solidNapiAddon, arg1.rawAddress.toString()).toULong().toUsize()

public actual fun strncat(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidStrncat(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toLong())

public actual fun strncmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasmLibcSolidStrncmp(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun strncpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidStrncpy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toLong())

public actual fun strpbrk(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrpbrk(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun strrchr(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr(wasmLibcSolidStrrchr(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toLong())

public actual fun strspn(arg1: ConstPtr, arg2: ConstPtr): SizeT =
    wasmLibcSolidStrspn(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toULong().toUsize()

public actual fun strstr(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrstr(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun strtok(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrtok(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun strtokR(arg1: MutPtr, arg2: ConstPtr, arg3: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidStrtokR(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toLong())

public actual fun strerrorR(arg1: CInt, arg2: MutPtr, arg3: SizeT): CInt =
    wasmLibcSolidStrerrorR(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun strxfrm(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasmLibcSolidStrxfrm(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toULong().toUsize()

public actual fun memccpy(arg1: MutPtr, arg2: ConstPtr, arg3: CInt, arg4: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemccpy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()).toLong())

public actual fun strdup(arg1: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrdup(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun stpcpy(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStpcpy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun stpncpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidStpncpy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toLong())

public actual fun strnlen(arg1: ConstPtr, arg2: SizeT): SizeT =
    wasmLibcSolidStrnlen(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString()).toULong().toUsize()

public actual fun memmem(arg1: ConstPtr, arg2: SizeT, arg3: ConstPtr, arg4: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemmem(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.toLong().toString()).toLong())

public actual fun strcasestr(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrcasestr(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun strlcat(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasmLibcSolidStrlcat(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toULong().toUsize()

public actual fun strlcpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasmLibcSolidStrlcpy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toULong().toUsize()

public actual fun strsep(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidStrsep(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun stresep(arg1: MutPtr, arg2: ConstPtr, arg3: CInt): MutPtr =
    MutPtr(wasmLibcSolidStresep(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()).toLong())

public actual fun strndup(arg1: ConstPtr, arg2: SizeT): MutPtr =
    MutPtr(wasmLibcSolidStrndup(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString()).toLong())

public actual fun memrchr(arg1: ConstPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemrchr(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()).toLong())

public actual fun explicitMemset(arg1: MutPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasmLibcSolidExplicitMemset(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()).toLong())

public actual fun consttimeMemequal(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasmLibcSolidConsttimeMemequal(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun strcollL(arg1: ConstPtr, arg2: ConstPtr, arg3: LocaleT): CInt =
    wasmLibcSolidStrcollL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun strxfrmL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    wasmLibcSolidStrxfrmL(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()).toULong().toUsize()

public actual fun strerrorL(arg1: CInt, arg2: LocaleT): MutPtr =
    MutPtr(wasmLibcSolidStrerrorL(solidNapiAddon, arg1.toInt(), arg2.toLong().toString()).toLong())

public actual fun bcmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasmLibcSolidBcmp(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun bcopy(arg1: ConstPtr, arg2: MutPtr, arg3: SizeT) {
    wasmLibcSolidBcopy(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString())
}

public actual fun bzero(arg1: MutPtr, arg2: SizeT) {
    wasmLibcSolidBzero(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString())
}

public actual fun ffs(arg1: CInt): CInt =
    wasmLibcSolidFfs(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun popcount(arg1: CUint): CUint =
    wasmLibcSolidPopcount(solidNapiAddon, arg1.toInt()).toCUint()

public actual fun popcountl(arg1: CUlong): CUint =
    wasmLibcSolidPopcountl(solidNapiAddon, arg1.toLong().toString()).toCUint()

public actual fun popcountll(arg1: CUlonglong): CUint =
    wasmLibcSolidPopcountll(solidNapiAddon, arg1.toLong().toString()).toCUint()

public actual fun popcount32(arg1: kotlin.UInt): CUint =
    wasmLibcSolidPopcount32(solidNapiAddon, arg1.toInt()).toCUint()

public actual fun popcount64(arg1: kotlin.ULong): CUint =
    wasmLibcSolidPopcount64(solidNapiAddon, arg1.toLong().toString()).toCUint()

public actual fun rindex(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr(wasmLibcSolidRindex(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toLong())

public actual fun strcasecmp(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasmLibcSolidStrcasecmp(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun strncasecmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasmLibcSolidStrncasecmp(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()).toCInt()

public actual fun signal(arg1: CInt, arg2: SighandlerT): SighandlerT =
    wasmLibcSolidSignal(solidNapiAddon, arg1.toInt(), arg2.toLong().toString()).toULong().toUsize()

public actual fun raise(arg1: CInt): CInt =
    wasmLibcSolidRaise(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun asctime(arg1: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidAsctime(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun clock(): ClockT =
    wasmLibcSolidClock(solidNapiAddon).toCUint()

public actual fun ctime(arg1: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidCtime(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun difftime(arg1: TimeT, arg2: TimeT): Double =
    wasmLibcSolidDifftime(solidNapiAddon, arg1.toString(), arg2.toString())

public actual fun gmtime(arg1: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidGmtime(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun localtime(arg1: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidLocaltime(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun time(arg1: MutPtr): TimeT =
    wasmLibcSolidTime(solidNapiAddon, arg1.rawAddress.toString()).toLong()

public actual fun mktime(arg1: MutPtr): TimeT =
    wasmLibcSolidMktime(solidNapiAddon, arg1.rawAddress.toString()).toLong()

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    wasmLibcSolidStrftime(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()).toULong().toUsize()

public actual fun utime(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasmLibcSolidUtime(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun asctimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidAsctimeR(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun ctimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidCtimeR(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun gmtimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidGmtimeR(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun localtimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidLocaltimeR(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toLong())

public actual fun stat(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasmLibcSolidStat(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun lstat(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasmLibcSolidLstat(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString()).toCInt()

public actual fun fstat(arg1: CInt, arg2: MutPtr): CInt =
    wasmLibcSolidFstat(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toCInt()

public actual fun chmod(arg1: ConstPtr, arg2: ModeT): CInt =
    wasmLibcSolidChmod(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toCInt()

public actual fun mkdir(arg1: ConstPtr, arg2: ModeT): CInt =
    wasmLibcSolidMkdir(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toCInt()

public actual fun open(arg1: ConstPtr, arg2: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcSolidOpen(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun creat(arg1: ConstPtr, arg2: CInt): CInt =
    wasmLibcSolidCreat(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toCInt()

public actual fun close(arg1: CInt): CInt =
    wasmLibcSolidClose(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun read(arg1: CInt, arg2: MutPtr, arg3: CInt): CInt =
    wasmLibcSolidRead(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.toInt()).toCInt()

public actual fun write(arg1: CInt, arg2: ConstPtr, arg3: CInt): CInt =
    wasmLibcSolidWrite(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.toInt()).toCInt()

public actual fun unlink(arg1: ConstPtr): CInt =
    wasmLibcSolidUnlink(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun tell(arg1: CInt): CLong =
    wasmLibcSolidTell(solidNapiAddon, arg1.toInt()).toLong().toCLong()

public actual fun dup(arg1: CInt): CInt =
    wasmLibcSolidDup(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun dup2(arg1: CInt, arg2: CInt): CInt =
    wasmLibcSolidDup2(solidNapiAddon, arg1.toInt(), arg2.toInt()).toCInt()

public actual fun access(arg1: ConstPtr, arg2: CInt): CInt =
    wasmLibcSolidAccess(solidNapiAddon, arg1.rawAddress.toString(), arg2.toInt()).toCInt()

public actual fun rmdir(arg1: ConstPtr): CInt =
    wasmLibcSolidRmdir(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun chdir(arg1: ConstPtr): CInt =
    wasmLibcSolidChdir(solidNapiAddon, arg1.rawAddress.toString()).toCInt()

public actual fun getwd(arg1: MutPtr): MutPtr =
    MutPtr(wasmLibcSolidGetwd(solidNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun getcwd(arg1: MutPtr, arg2: SizeT): MutPtr =
    MutPtr(wasmLibcSolidGetcwd(solidNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString()).toLong())

public actual fun getopt(arg1: CInt, arg2: MutPtr, arg3: ConstPtr): CInt =
    wasmLibcSolidGetopt(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun getsubopt(arg1: MutPtr, arg2: ConstPtr, arg3: MutPtr): CInt =
    wasmLibcSolidGetsubopt(solidNapiAddon, arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()).toCInt()

public actual fun fcntl(arg1: CInt, arg2: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcSolidFcntl(solidNapiAddon, arg1.toInt(), arg2.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getpid(): PidT =
    wasmLibcSolidGetpid(solidNapiAddon)

public actual fun sleep(arg1: CUint): CUint =
    wasmLibcSolidSleep(solidNapiAddon, arg1.toInt()).toCUint()

public actual fun usleep(arg1: UsecondsT): CInt =
    wasmLibcSolidUsleep(solidNapiAddon, arg1.toInt()).toCInt()

public actual fun localeconv(): MutPtr =
    MutPtr(wasmLibcSolidLocaleconv(solidNapiAddon).toLong())

public actual fun setlocale(arg1: CInt, arg2: ConstPtr): MutPtr =
    MutPtr(wasmLibcSolidSetlocale(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString()).toLong())

public actual fun duplocale(arg1: LocaleT): LocaleT =
    wasmLibcSolidDuplocale(solidNapiAddon, arg1.toLong().toString()).toULong().toUsize()

public actual fun freelocale(arg1: LocaleT) {
    wasmLibcSolidFreelocale(solidNapiAddon, arg1.toLong().toString())
}

public actual fun localeconvL(arg1: LocaleT): MutPtr =
    MutPtr(wasmLibcSolidLocaleconvL(solidNapiAddon, arg1.toLong().toString()).toLong())

public actual fun newlocale(arg1: CInt, arg2: ConstPtr, arg3: LocaleT): LocaleT =
    wasmLibcSolidNewlocale(solidNapiAddon, arg1.toInt(), arg2.rawAddress.toString(), arg3.toLong().toString()).toULong().toUsize()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcSolidNlLanginfo(solidNapiAddon, item.toLong().toString()).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasmLibcSolidNlLanginfoL(solidNapiAddon, item.toLong().toString(), locale.toLong().toString()).toLong())

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcSolidMemalign(solidNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun lseek(arg1: CInt, arg2: OffT, arg3: CInt): OffT =
    wasmLibcSolidLseek(solidNapiAddon, arg1.toInt(), arg2.toString(), arg3.toInt()).toLong()
