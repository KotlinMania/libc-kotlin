@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc.mips.mips32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeLinuxUclibcMipsMips32NapiAddon(): JsAny?

private val unixLinuxlikeLinuxUclibcMipsMips32NapiAddon: JsAny? = loadUnixLinuxlikeLinuxUclibcMipsMips32NapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxUclibcMipsMips32Sysctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32Sysctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxUclibcMipsMips32Glob64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32Glob64(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxUclibcMipsMips32Globfree64(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32Globfree64(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

public actual fun sysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32Sysctl(unixLinuxlikeLinuxUclibcMipsMips32NapiAddon, name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32Glob64(unixLinuxlikeLinuxUclibcMipsMips32NapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree64(pglob: MutPtr) {
    wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32Globfree64(unixLinuxlikeLinuxUclibcMipsMips32NapiAddon, pglob.rawAddress.toString())
}

public actual fun pthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrGetaffinityNp(unixLinuxlikeLinuxUclibcMipsMips32NapiAddon, attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrSetaffinityNp(unixLinuxlikeLinuxUclibcMipsMips32NapiAddon, attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()
