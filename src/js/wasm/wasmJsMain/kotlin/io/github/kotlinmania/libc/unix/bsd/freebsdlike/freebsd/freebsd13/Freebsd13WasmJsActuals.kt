@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd13

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.CpulevelT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.CpuwhichT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdFreebsdlikeFreebsdFreebsd13NapiAddon(): JsAny?

private val unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon: JsAny? = loadUnixBsdFreebsdlikeFreebsdFreebsd13NapiAddon()

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13Setgrent()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Setgrent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13Mprotect(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Mprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13Freelocale(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Freelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13Msgrcv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Msgrcv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13CpusetGetdomain(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13CpusetGetdomain(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13CpusetSetdomain(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13CpusetSetdomain(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13Dirname(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Dirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13Basename(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Basename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13QsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13QsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFreebsd13KvmKerndisp(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13KvmKerndisp(addon: JsAny?, p0: String): String

public actual fun setgrent() {
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Setgrent(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon)
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Mprotect(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Freelocale(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, loc.rawAddress.toString())
}

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Msgrcv(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()).toLong().toIsize()

public actual fun cpusetGetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr, policy: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13CpusetGetdomain(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, level.toInt(), which.toInt(), id.toString(), setsize.toLong().toString(), mask.rawAddress.toString(), policy.rawAddress.toString()).toCInt()

public actual fun cpusetSetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr, policy: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13CpusetSetdomain(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, level.toInt(), which.toInt(), id.toString(), setsize.toLong().toString(), mask.rawAddress.toString(), policy.toInt()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Dirname(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13Basename(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, path.rawAddress.toString()).toLong())

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13QsortR(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), arg.rawAddress.toString(), (compar?.rawAddress ?: 0L).toString())
}

public actual fun kvmKerndisp(kd: MutPtr): KssizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdFreebsd13KvmKerndisp(unixBsdFreebsdlikeFreebsdFreebsd13NapiAddon, kd.rawAddress.toString()).toLong()
