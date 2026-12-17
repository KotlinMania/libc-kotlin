@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd12

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdFreebsdlikeFreebsdFreebsd12NapiAddon(): JsAny?

private val unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon: JsAny? = loadUnixBsdFreebsdlikeFreebsdFreebsd12NapiAddon()

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd12Setgrent()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Setgrent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd12Mprotect(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Mprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd12Freelocale(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Freelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd12Msgrcv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Msgrcv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd12Dirname(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Dirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd12Basename(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Basename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd12QsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12QsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

public actual fun setgrent() {
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Setgrent(unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon)
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Mprotect(unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Freelocale(unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon, loc.rawAddress.toString())
}

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Msgrcv(unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()).toLong().toIsize()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Dirname(unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12Basename(unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon, path.rawAddress.toString()).toLong())

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd12QsortR(unixBsdFreebsdlikeFreebsdFreebsd12NapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), arg.rawAddress.toString(), (compar?.rawAddress ?: 0L).toString())
}
