@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.sys.pthread.pthreadtypes.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewAppleLibpthreadPthreadIntrospectionNapiAddon(): JsAny?

private val newAppleLibpthreadPthreadIntrospectionNapiAddon: JsAny? = loadNewAppleLibpthreadPthreadIntrospectionNapiAddon()

@JsFun("(addon, p0) => addon.libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall(p0)")
private external fun wasmLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp(p0, p1, p2)")
private external fun wasmLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp(p0, p1)")
private external fun wasmLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp(addon: JsAny?, p0: String, p1: String): String

public actual fun pthreadIntrospectionHookInstall(hook: CFnPtr): CFnPtr =
    CFnPtr.fromRawAddress(wasmLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall(newAppleLibpthreadPthreadIntrospectionNapiAddon, hook.rawAddress.toString()).toLong())

public actual fun pthreadIntrospectionSetspecificNp(thread: PthreadT, key: PthreadKeyT, value: ConstPtr): CInt =
    wasmLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp(newAppleLibpthreadPthreadIntrospectionNapiAddon, thread.toLong().toString(), key.toLong().toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadIntrospectionGetspecificNp(thread: PthreadT, key: PthreadKeyT): MutPtr =
    MutPtr(wasmLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp(newAppleLibpthreadPthreadIntrospectionNapiAddon, thread.toLong().toString(), key.toLong().toString()).toLong())
