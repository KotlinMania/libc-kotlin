@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.newlib.rtems

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.newlib.ClockidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNewlibRtemsNapiAddon(): JsAny?

private val unixNewlibRtemsNapiAddon: JsAny? = loadUnixNewlibRtemsNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibRtemsFutimens(p0, p1)")
private external fun wasmLibcUnixNewlibRtemsFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibRtemsWritev(p0, p1, p2)")
private external fun wasmLibcUnixNewlibRtemsWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibRtemsReadv(p0, p1, p2)")
private external fun wasmLibcUnixNewlibRtemsReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNewlibRtemsPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixNewlibRtemsPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibRtemsPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixNewlibRtemsPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibRtemsGetentropy(p0, p1)")
private external fun wasmLibcUnixNewlibRtemsGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibRtemsArc4randomBuf(p0, p1)")
private external fun wasmLibcUnixNewlibRtemsArc4randomBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibRtemsSetgroups(p0, p1)")
private external fun wasmLibcUnixNewlibRtemsSetgroups(addon: JsAny?, p0: Int, p1: String): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixNewlibRtemsFutimens(unixNewlibRtemsNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixNewlibRtemsWritev(unixNewlibRtemsNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixNewlibRtemsReadv(unixNewlibRtemsNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixNewlibRtemsPthreadCreate(unixNewlibRtemsNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixNewlibRtemsPthreadCondattrSetclock(unixNewlibRtemsNapiAddon, attr.rawAddress.toString(), clockId.toLong().toString()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixNewlibRtemsGetentropy(unixNewlibRtemsNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun arc4randomBuf(buf: MutPtr, nbytes: SizeT) {
    wasmLibcUnixNewlibRtemsArc4randomBuf(unixNewlibRtemsNapiAddon, buf.rawAddress.toString(), nbytes.toLong().toString())
}

public actual fun setgroups(ngroups: CInt, grouplist: ConstPtr): CInt =
    wasmLibcUnixNewlibRtemsSetgroups(unixNewlibRtemsNapiAddon, ngroups.toInt(), grouplist.rawAddress.toString()).toCInt()
