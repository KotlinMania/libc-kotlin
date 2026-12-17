@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.sys.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtSysSchedNapiAddon(): JsAny?

private val newQurtSysSchedNapiAddon: JsAny? = loadNewQurtSysSchedNapiAddon()

@JsFun("(addon) => addon.libcNewQurtSysSchedSchedYield()")
private external fun wasmLibcNewQurtSysSchedSchedYield(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcNewQurtSysSchedSchedGetPriorityMax(p0)")
private external fun wasmLibcNewQurtSysSchedSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtSysSchedSchedGetPriorityMin(p0)")
private external fun wasmLibcNewQurtSysSchedSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

public actual fun schedYield(): CInt =
    wasmLibcNewQurtSysSchedSchedYield(newQurtSysSchedNapiAddon).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcNewQurtSysSchedSchedGetPriorityMax(newQurtSysSchedNapiAddon, policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcNewQurtSysSchedSchedGetPriorityMin(newQurtSysSchedNapiAddon, policy.toInt()).toCInt()
