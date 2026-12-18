@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.newlib.horizon

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.newlib.ClockidT
import io.github.kotlinmania.libc.unix.newlib.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNewlibHorizonNapiAddon(): JsAny?

private val unixNewlibHorizonNapiAddon: JsAny? = loadUnixNewlibHorizonNapiAddon()

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNewlibHorizonPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixNewlibHorizonPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibHorizonPthreadAttrGetschedparam(p0, p1)")
private external fun wasmLibcUnixNewlibHorizonPthreadAttrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibHorizonPthreadAttrSetschedparam(p0, p1)")
private external fun wasmLibcUnixNewlibHorizonPthreadAttrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibHorizonPthreadAttrGetprocessoridNp(p0, p1)")
private external fun wasmLibcUnixNewlibHorizonPthreadAttrGetprocessoridNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibHorizonPthreadAttrSetprocessoridNp(p0, p1)")
private external fun wasmLibcUnixNewlibHorizonPthreadAttrSetprocessoridNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibHorizonPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixNewlibHorizonPthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibHorizonPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixNewlibHorizonPthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibHorizonPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixNewlibHorizonPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibHorizonPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixNewlibHorizonPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixNewlibHorizonPthreadGetprocessoridNp()")
private external fun wasmLibcUnixNewlibHorizonPthreadGetprocessoridNp(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibHorizonGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixNewlibHorizonGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon) => addon.libcUnixNewlibHorizonGethostid()")
private external fun wasmLibcUnixNewlibHorizonGethostid(addon: JsAny?): String

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixNewlibHorizonPthreadCreate(unixNewlibHorizonNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixNewlibHorizonPthreadAttrGetschedparam(unixNewlibHorizonNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixNewlibHorizonPthreadAttrSetschedparam(unixNewlibHorizonNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetprocessoridNp(attr: ConstPtr, processorId: MutPtr): CInt =
    wasmLibcUnixNewlibHorizonPthreadAttrGetprocessoridNp(unixNewlibHorizonNapiAddon, attr.rawAddress.toString(), processorId.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetprocessoridNp(attr: MutPtr, processorId: CInt): CInt =
    wasmLibcUnixNewlibHorizonPthreadAttrSetprocessoridNp(unixNewlibHorizonNapiAddon, attr.rawAddress.toString(), processorId.toInt()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixNewlibHorizonPthreadGetschedparam(unixNewlibHorizonNapiAddon, native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixNewlibHorizonPthreadSetschedparam(unixNewlibHorizonNapiAddon, native.toLong().toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixNewlibHorizonPthreadCondattrGetclock(unixNewlibHorizonNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixNewlibHorizonPthreadCondattrSetclock(unixNewlibHorizonNapiAddon, attr.rawAddress.toString(), clockId.toLong().toString()).toCInt()

public actual fun pthreadGetprocessoridNp(): CInt =
    wasmLibcUnixNewlibHorizonPthreadGetprocessoridNp(unixNewlibHorizonNapiAddon).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixNewlibHorizonGetrandom(unixNewlibHorizonNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun gethostid(): CLong =
    wasmLibcUnixNewlibHorizonGethostid(unixNewlibHorizonNapiAddon).toLong().toCLong()
