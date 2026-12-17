@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.powerpc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeLinuxGnuB64Powerpc64NapiAddon(): JsAny?

private val unixLinuxlikeLinuxGnuB64Powerpc64NapiAddon: JsAny? = loadUnixLinuxlikeLinuxGnuB64Powerpc64NapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxGnuB64Powerpc64Sysctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Sysctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuB64Powerpc64Getcontext(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Getcontext(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxGnuB64Powerpc64Setcontext(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Setcontext(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxGnuB64Powerpc64Swapcontext(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Swapcontext(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixLinuxlikeLinuxGnuB64Powerpc64Makecontext(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Makecontext(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String)

public actual fun sysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Sysctl(unixLinuxlikeLinuxGnuB64Powerpc64NapiAddon, name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun getcontext(ucp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Getcontext(unixLinuxlikeLinuxGnuB64Powerpc64NapiAddon, ucp.rawAddress.toString()).toCInt()

public actual fun setcontext(ucp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Setcontext(unixLinuxlikeLinuxGnuB64Powerpc64NapiAddon, ucp.rawAddress.toString()).toCInt()

public actual fun swapcontext(oucp: MutPtr, ucp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Swapcontext(unixLinuxlikeLinuxGnuB64Powerpc64NapiAddon, oucp.rawAddress.toString(), ucp.rawAddress.toString()).toCInt()

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    wasmLibcUnixLinuxlikeLinuxGnuB64Powerpc64Makecontext(unixLinuxlikeLinuxGnuB64Powerpc64NapiAddon, ucp.rawAddress.toString(), func.rawAddress.toString(), argc.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}
