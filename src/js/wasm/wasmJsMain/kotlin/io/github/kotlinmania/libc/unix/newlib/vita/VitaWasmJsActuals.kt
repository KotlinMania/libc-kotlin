@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.newlib.vita

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.newlib.ClockidT
import io.github.kotlinmania.libc.unix.newlib.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNewlibVitaNapiAddon(): JsAny?

private val unixNewlibVitaNapiAddon: JsAny? = loadUnixNewlibVitaNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaFutimens(p0, p1)")
private external fun wasmLibcUnixNewlibVitaFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibVitaWritev(p0, p1, p2)")
private external fun wasmLibcUnixNewlibVitaWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibVitaReadv(p0, p1, p2)")
private external fun wasmLibcUnixNewlibVitaReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibVitaSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixNewlibVitaSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibVitaRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixNewlibVitaRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNewlibVitaPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixNewlibVitaPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaPthreadAttrGetschedparam(p0, p1)")
private external fun wasmLibcUnixNewlibVitaPthreadAttrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaPthreadAttrSetschedparam(p0, p1)")
private external fun wasmLibcUnixNewlibVitaPthreadAttrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaPthreadAttrGetprocessoridNp(p0, p1)")
private external fun wasmLibcUnixNewlibVitaPthreadAttrGetprocessoridNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaPthreadAttrSetprocessoridNp(p0, p1)")
private external fun wasmLibcUnixNewlibVitaPthreadAttrSetprocessoridNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibVitaPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixNewlibVitaPthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibVitaPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixNewlibVitaPthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixNewlibVitaPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixNewlibVitaPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixNewlibVitaPthreadGetprocessoridNp()")
private external fun wasmLibcUnixNewlibVitaPthreadGetprocessoridNp(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaGetentropy(p0, p1)")
private external fun wasmLibcUnixNewlibVitaGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibVitaPipe2(p0, p1)")
private external fun wasmLibcUnixNewlibVitaPipe2(addon: JsAny?, p0: String, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixNewlibVitaFutimens(unixNewlibVitaNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixNewlibVitaWritev(unixNewlibVitaNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixNewlibVitaReadv(unixNewlibVitaNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun sendmsg(s: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixNewlibVitaSendmsg(unixNewlibVitaNapiAddon, s.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(s: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixNewlibVitaRecvmsg(unixNewlibVitaNapiAddon, s.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixNewlibVitaPthreadCreate(unixNewlibVitaNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixNewlibVitaPthreadAttrGetschedparam(unixNewlibVitaNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixNewlibVitaPthreadAttrSetschedparam(unixNewlibVitaNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetprocessoridNp(attr: ConstPtr, processorId: MutPtr): CInt =
    wasmLibcUnixNewlibVitaPthreadAttrGetprocessoridNp(unixNewlibVitaNapiAddon, attr.rawAddress.toString(), processorId.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetprocessoridNp(attr: MutPtr, processorId: CInt): CInt =
    wasmLibcUnixNewlibVitaPthreadAttrSetprocessoridNp(unixNewlibVitaNapiAddon, attr.rawAddress.toString(), processorId.toInt()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixNewlibVitaPthreadGetschedparam(unixNewlibVitaNapiAddon, native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixNewlibVitaPthreadSetschedparam(unixNewlibVitaNapiAddon, native.toLong().toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixNewlibVitaPthreadCondattrGetclock(unixNewlibVitaNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixNewlibVitaPthreadCondattrSetclock(unixNewlibVitaNapiAddon, attr.rawAddress.toString(), clockId.toLong().toString()).toCInt()

public actual fun pthreadGetprocessoridNp(): CInt =
    wasmLibcUnixNewlibVitaPthreadGetprocessoridNp(unixNewlibVitaNapiAddon).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixNewlibVitaGetentropy(unixNewlibVitaNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixNewlibVitaPipe2(unixNewlibVitaNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()
