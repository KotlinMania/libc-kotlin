@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.semaphore

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtSemaphoreNapiAddon(): JsAny?

private val newQurtSemaphoreNapiAddon: JsAny? = loadNewQurtSemaphoreNapiAddon()

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtSemaphoreSemInit(p0, p1, p2)")
private external fun wasmLibcNewQurtSemaphoreSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtSemaphoreSemDestroy(p0)")
private external fun wasmLibcNewQurtSemaphoreSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSemaphoreSemWait(p0)")
private external fun wasmLibcNewQurtSemaphoreSemWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSemaphoreSemTrywait(p0)")
private external fun wasmLibcNewQurtSemaphoreSemTrywait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSemaphoreSemPost(p0)")
private external fun wasmLibcNewQurtSemaphoreSemPost(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtSemaphoreSemGetvalue(p0, p1)")
private external fun wasmLibcNewQurtSemaphoreSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcNewQurtSemaphoreSemInit(newQurtSemaphoreNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcNewQurtSemaphoreSemDestroy(newQurtSemaphoreNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semWait(sem: MutPtr): CInt =
    wasmLibcNewQurtSemaphoreSemWait(newQurtSemaphoreNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semTrywait(sem: MutPtr): CInt =
    wasmLibcNewQurtSemaphoreSemTrywait(newQurtSemaphoreNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semPost(sem: MutPtr): CInt =
    wasmLibcNewQurtSemaphoreSemPost(newQurtSemaphoreNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcNewQurtSemaphoreSemGetvalue(newQurtSemaphoreNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()
