@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.qos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.sys.qos.QosClassT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewAppleLibpthreadPthreadQosNapiAddon(): JsAny?

private val newAppleLibpthreadPthreadQosNapiAddon: JsAny? = loadNewAppleLibpthreadPthreadQosNapiAddon()

@JsFun("(addon, p0, p1, p2) => addon.libcNewAppleLibpthreadPthreadQosPthreadAttrSetQosClassNp(p0, p1, p2)")
private external fun wasmLibcNewAppleLibpthreadPthreadQosPthreadAttrSetQosClassNp(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewAppleLibpthreadPthreadQosPthreadAttrGetQosClassNp(p0, p1, p2)")
private external fun wasmLibcNewAppleLibpthreadPthreadQosPthreadAttrGetQosClassNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewAppleLibpthreadPthreadQosPthreadSetQosClassSelfNp(p0, p1)")
private external fun wasmLibcNewAppleLibpthreadPthreadQosPthreadSetQosClassSelfNp(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewAppleLibpthreadPthreadQosPthreadGetQosClassNp(p0, p1, p2)")
private external fun wasmLibcNewAppleLibpthreadPthreadQosPthreadGetQosClassNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

public actual fun pthreadAttrSetQosClassNp(attr: MutPtr, cls: QosClassT, priority: CInt): CInt =
    wasmLibcNewAppleLibpthreadPthreadQosPthreadAttrSetQosClassNp(newAppleLibpthreadPthreadQosNapiAddon, attr.rawAddress.toString(), cls.value.toInt(), priority.toInt()).toCInt()

public actual fun pthreadAttrGetQosClassNp(attr: MutPtr, cls: MutPtr, priority: MutPtr): CInt =
    wasmLibcNewAppleLibpthreadPthreadQosPthreadAttrGetQosClassNp(newAppleLibpthreadPthreadQosNapiAddon, attr.rawAddress.toString(), cls.rawAddress.toString(), priority.rawAddress.toString()).toCInt()

public actual fun pthreadSetQosClassSelfNp(cls: QosClassT, priority: CInt): CInt =
    wasmLibcNewAppleLibpthreadPthreadQosPthreadSetQosClassSelfNp(newAppleLibpthreadPthreadQosNapiAddon, cls.value.toInt(), priority.toInt()).toCInt()

public actual fun pthreadGetQosClassNp(thread: PthreadT, cls: MutPtr, priority: MutPtr): CInt =
    wasmLibcNewAppleLibpthreadPthreadQosPthreadGetQosClassNp(newAppleLibpthreadPthreadQosNapiAddon, thread.toLong().toString(), cls.rawAddress.toString(), priority.rawAddress.toString()).toCInt()
