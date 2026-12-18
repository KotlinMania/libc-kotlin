@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdFreebsdlikeFreebsdFreebsd11NapiAddon(): JsAny?

private val unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon: JsAny? = loadUnixBsdFreebsdlikeFreebsdFreebsd11NapiAddon()

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd11Basename(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Basename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

public actual fun setgrent(): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent(unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon).toCInt()

public actual fun mprotect(addr: ConstPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect(unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale(unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon, loc.rawAddress.toString()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv(unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()).toCInt()

public actual fun dirname(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname(unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11Basename(unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon, path.rawAddress.toString()).toLong())

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR(unixBsdFreebsdlikeFreebsdFreebsd11NapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), arg.rawAddress.toString(), (compar?.rawAddress ?: 0L).toString())
}
