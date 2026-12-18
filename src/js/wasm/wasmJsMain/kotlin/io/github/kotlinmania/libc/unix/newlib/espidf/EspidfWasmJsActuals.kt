@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.newlib.espidf

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNewlibEspidfNapiAddon(): JsAny?

private val unixNewlibEspidfNapiAddon: JsAny? = loadUnixNewlibEspidfNapiAddon()

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNewlibEspidfPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixNewlibEspidfPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibEspidfGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixNewlibEspidfGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibEspidfGethostname(p0, p1)")
private external fun wasmLibcUnixNewlibEspidfGethostname(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibEspidfSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixNewlibEspidfSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibEspidfRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixNewlibEspidfRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibEspidfEventfd(p0, p1)")
private external fun wasmLibcUnixNewlibEspidfEventfd(addon: JsAny?, p0: Int, p1: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixNewlibEspidfPthreadCreate(unixNewlibEspidfNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixNewlibEspidfGetrandom(unixNewlibEspidfNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun gethostname(name: MutPtr, namelen: SsizeT) {
    wasmLibcUnixNewlibEspidfGethostname(unixNewlibEspidfNapiAddon, name.rawAddress.toString(), namelen.toLong().toString())
}

public actual fun sendmsg(s: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixNewlibEspidfSendmsg(unixNewlibEspidfNapiAddon, s.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(s: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixNewlibEspidfRecvmsg(unixNewlibEspidfNapiAddon, s.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasmLibcUnixNewlibEspidfEventfd(unixNewlibEspidfNapiAddon, initval.toInt(), flags.toInt()).toCInt()
