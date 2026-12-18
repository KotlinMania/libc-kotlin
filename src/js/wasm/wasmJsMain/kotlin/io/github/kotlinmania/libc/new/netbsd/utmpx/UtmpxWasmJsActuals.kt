@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.netbsd.utmpx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.UidT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewNetbsdUtmpxNapiAddon(): JsAny?

private val newNetbsdUtmpxNapiAddon: JsAny? = loadNewNetbsdUtmpxNapiAddon()

@JsFun("(addon) => addon.libcNewNetbsdUtmpxSetutxent()")
private external fun wasmLibcNewNetbsdUtmpxSetutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcNewNetbsdUtmpxEndutxent()")
private external fun wasmLibcNewNetbsdUtmpxEndutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcNewNetbsdUtmpxGetutxent()")
private external fun wasmLibcNewNetbsdUtmpxGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcNewNetbsdUtmpxGetutxid(p0)")
private external fun wasmLibcNewNetbsdUtmpxGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewNetbsdUtmpxGetutxline(p0)")
private external fun wasmLibcNewNetbsdUtmpxGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewNetbsdUtmpxPututxline(p0)")
private external fun wasmLibcNewNetbsdUtmpxPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcNewNetbsdUtmpxUpdwtmpx(p0, p1)")
private external fun wasmLibcNewNetbsdUtmpxUpdwtmpx(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewNetbsdUtmpxGetlastlogx(p0, p1, p2)")
private external fun wasmLibcNewNetbsdUtmpxGetlastlogx(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewNetbsdUtmpxUpdlastlogx(p0, p1, p2)")
private external fun wasmLibcNewNetbsdUtmpxUpdlastlogx(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewNetbsdUtmpxGetutmp(p0, p1)")
private external fun wasmLibcNewNetbsdUtmpxGetutmp(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcNewNetbsdUtmpxGetutmpx(p0, p1)")
private external fun wasmLibcNewNetbsdUtmpxGetutmpx(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcNewNetbsdUtmpxUtmpxname(p0)")
private external fun wasmLibcNewNetbsdUtmpxUtmpxname(addon: JsAny?, p0: String): Int

public actual fun setutxent() {
    wasmLibcNewNetbsdUtmpxSetutxent(newNetbsdUtmpxNapiAddon)
}

public actual fun endutxent() {
    wasmLibcNewNetbsdUtmpxEndutxent(newNetbsdUtmpxNapiAddon)
}

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcNewNetbsdUtmpxGetutxent(newNetbsdUtmpxNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewNetbsdUtmpxGetutxid(newNetbsdUtmpxNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewNetbsdUtmpxGetutxline(newNetbsdUtmpxNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewNetbsdUtmpxPututxline(newNetbsdUtmpxNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt =
    wasmLibcNewNetbsdUtmpxUpdwtmpx(newNetbsdUtmpxNapiAddon, file.rawAddress.toString(), ut.rawAddress.toString()).toCInt()

public actual fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr =
    MutPtr(wasmLibcNewNetbsdUtmpxGetlastlogx(newNetbsdUtmpxNapiAddon, fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()).toLong())

public actual fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt =
    wasmLibcNewNetbsdUtmpxUpdlastlogx(newNetbsdUtmpxNapiAddon, fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()).toCInt()

public actual fun getutmp(ux: ConstPtr, u: MutPtr) {
    wasmLibcNewNetbsdUtmpxGetutmp(newNetbsdUtmpxNapiAddon, ux.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun getutmpx(u: ConstPtr, ux: MutPtr) {
    wasmLibcNewNetbsdUtmpxGetutmpx(newNetbsdUtmpxNapiAddon, u.rawAddress.toString(), ux.rawAddress.toString())
}

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcNewNetbsdUtmpxUtmpxname(newNetbsdUtmpxNapiAddon, file.rawAddress.toString()).toCInt()
