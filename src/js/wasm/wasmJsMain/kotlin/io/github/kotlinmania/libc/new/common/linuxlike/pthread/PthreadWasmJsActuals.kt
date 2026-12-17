@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.common.linuxlike.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewCommonLinuxlikePthreadNapiAddon(): JsAny?

private val newCommonLinuxlikePthreadNapiAddon: JsAny? = loadNewCommonLinuxlikePthreadNapiAddon()

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonLinuxlikePthreadPthreadGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcNewCommonLinuxlikePthreadPthreadGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonLinuxlikePthreadPthreadGetattrNp(p0, p1)")
private external fun wasmLibcNewCommonLinuxlikePthreadPthreadGetattrNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonLinuxlikePthreadPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcNewCommonLinuxlikePthreadPthreadGetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonLinuxlikePthreadPthreadSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcNewCommonLinuxlikePthreadPthreadSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonLinuxlikePthreadPthreadSetnameNp(p0, p1)")
private external fun wasmLibcNewCommonLinuxlikePthreadPthreadSetnameNp(addon: JsAny?, p0: String, p1: String): Int

public actual fun pthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcNewCommonLinuxlikePthreadPthreadGetaffinityNp(newCommonLinuxlikePthreadNapiAddon, thread.toLong().toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasmLibcNewCommonLinuxlikePthreadPthreadGetattrNp(newCommonLinuxlikePthreadNapiAddon, native.toLong().toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasmLibcNewCommonLinuxlikePthreadPthreadGetnameNp(newCommonLinuxlikePthreadNapiAddon, thread.toLong().toString(), name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcNewCommonLinuxlikePthreadPthreadSetaffinityNp(newCommonLinuxlikePthreadNapiAddon, thread.toLong().toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasmLibcNewCommonLinuxlikePthreadPthreadSetnameNp(newCommonLinuxlikePthreadNapiAddon, thread.toLong().toString(), name.rawAddress.toString()).toCInt()
