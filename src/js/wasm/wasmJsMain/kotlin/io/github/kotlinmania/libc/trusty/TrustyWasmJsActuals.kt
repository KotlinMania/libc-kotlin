@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.trusty

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadTrustyNapiAddon(): JsAny?

private val trustyNapiAddon: JsAny? = loadTrustyNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcTrustyCalloc(p0, p1)")
private external fun wasmLibcTrustyCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcTrustyMalloc(p0)")
private external fun wasmLibcTrustyMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcTrustyRealloc(p0, p1)")
private external fun wasmLibcTrustyRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcTrustyFree(p0)")
private external fun wasmLibcTrustyFree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcTrustyMemalign(p0, p1)")
private external fun wasmLibcTrustyMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTrustyPosixMemalign(p0, p1, p2)")
private external fun wasmLibcTrustyPosixMemalign(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcTrustyWrite(p0, p1, p2)")
private external fun wasmLibcTrustyWrite(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcTrustyWritev(p0, p1, p2)")
private external fun wasmLibcTrustyWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcTrustyClose(p0)")
private external fun wasmLibcTrustyClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcTrustyStrlen(p0)")
private external fun wasmLibcTrustyStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcTrustyGetauxval(p0)")
private external fun wasmLibcTrustyGetauxval(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcTrustyMmap(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcTrustyMmap(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcTrustyMunmap(p0, p1)")
private external fun wasmLibcTrustyMunmap(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcTrustyClockGettime(p0, p1)")
private external fun wasmLibcTrustyClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcTrustyNanosleep(p0, p1)")
private external fun wasmLibcTrustyNanosleep(addon: JsAny?, p0: String, p1: String): Int

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcTrustyCalloc(trustyNapiAddon, nobj.toLong().toString(), size.toLong().toString()).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasmLibcTrustyMalloc(trustyNapiAddon, size.toLong().toString()).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcTrustyRealloc(trustyNapiAddon, p.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun free(p: MutPtr) {
    wasmLibcTrustyFree(trustyNapiAddon, p.rawAddress.toString())
}

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcTrustyMemalign(trustyNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasmLibcTrustyPosixMemalign(trustyNapiAddon, memptr.rawAddress.toString(), align.toLong().toString(), size.toLong().toString()).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasmLibcTrustyWrite(trustyNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcTrustyWritev(trustyNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun close(fd: CInt): CInt =
    wasmLibcTrustyClose(trustyNapiAddon, fd.toInt()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    wasmLibcTrustyStrlen(trustyNapiAddon, cs.rawAddress.toString()).toULong().toUsize()

public actual fun getauxval(type: CUlong): CUlong =
    wasmLibcTrustyGetauxval(trustyNapiAddon, type.toLong().toString()).toULong().toCUlong()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasmLibcTrustyMmap(trustyNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasmLibcTrustyMunmap(trustyNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcTrustyClockGettime(trustyNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcTrustyNanosleep(trustyNapiAddon, rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()
