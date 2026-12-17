@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.stdlib

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.new.qurt.DivT
import io.github.kotlinmania.libc.new.qurt.LdivT
import io.github.kotlinmania.libc.new.qurt.LldivT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtStdlibNapiAddon(): JsAny?

private val newQurtStdlibNapiAddon: JsAny? = loadNewQurtStdlibNapiAddon()

@JsFun("(addon, p0) => addon.libcNewQurtStdlibMalloc(p0)")
private external fun wasmLibcNewQurtStdlibMalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdlibCalloc(p0, p1)")
private external fun wasmLibcNewQurtStdlibCalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdlibRealloc(p0, p1)")
private external fun wasmLibcNewQurtStdlibRealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdlibFree(p0)")
private external fun wasmLibcNewQurtStdlibFree(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcNewQurtStdlibAbort()")
private external fun wasmLibcNewQurtStdlibAbort(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcNewQurtStdlibExit(p0)")
private external fun wasmLibcNewQurtStdlibExit(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcNewQurtStdlibAtexit(p0)")
private external fun wasmLibcNewQurtStdlibAtexit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdlibGetenv(p0)")
private external fun wasmLibcNewQurtStdlibGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibSetenv(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibSetenv(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdlibUnsetenv(p0)")
private external fun wasmLibcNewQurtStdlibUnsetenv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdlibAtoi(p0)")
private external fun wasmLibcNewQurtStdlibAtoi(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdlibAtol(p0)")
private external fun wasmLibcNewQurtStdlibAtol(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdlibAtoll(p0)")
private external fun wasmLibcNewQurtStdlibAtoll(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibStrtol(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibStrtol(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibStrtoul(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibStrtoul(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibStrtoll(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibStrtoll(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibStrtoull(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibStrtoull(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdlibStrtod(p0, p1)")
private external fun wasmLibcNewQurtStdlibStrtod(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdlibStrtof(p0, p1)")
private external fun wasmLibcNewQurtStdlibStrtof(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon) => addon.libcNewQurtStdlibRand()")
private external fun wasmLibcNewQurtStdlibRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdlibSrand(p0)")
private external fun wasmLibcNewQurtStdlibSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewQurtStdlibQsort(p0, p1, p2, p3)")
private external fun wasmLibcNewQurtStdlibQsort(addon: JsAny?, p0: String, p1: String, p2: String, p3: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcNewQurtStdlibBsearch(p0, p1, p2, p3, p4)")
private external fun wasmLibcNewQurtStdlibBsearch(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdlibAbs(p0)")
private external fun wasmLibcNewQurtStdlibAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdlibLabs(p0)")
private external fun wasmLibcNewQurtStdlibLabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdlibLlabs(p0)")
private external fun wasmLibcNewQurtStdlibLlabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibDiv(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibDiv(addon: JsAny?, p0: Int, p1: Int, p2: String)

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibLdiv(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibLdiv(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdlibLldiv(p0, p1, p2)")
private external fun wasmLibcNewQurtStdlibLldiv(addon: JsAny?, p0: String, p1: String, p2: String)

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtStdlibMalloc(newQurtStdlibNapiAddon, size.toLong().toString()).toLong())

public actual fun calloc(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtStdlibCalloc(newQurtStdlibNapiAddon, nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun realloc(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtStdlibRealloc(newQurtStdlibNapiAddon, ptr.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun free(ptr: MutPtr) {
    wasmLibcNewQurtStdlibFree(newQurtStdlibNapiAddon, ptr.rawAddress.toString())
}

public actual fun abort(): Nothing {
    wasmLibcNewQurtStdlibAbort(newQurtStdlibNapiAddon)
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    wasmLibcNewQurtStdlibExit(newQurtStdlibNapiAddon, status.toInt())
    kmAbort()
}

public actual fun atexit(function: CFnPtr): CInt =
    wasmLibcNewQurtStdlibAtexit(newQurtStdlibNapiAddon, function.rawAddress.toString()).toCInt()

public actual fun getenv(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStdlibGetenv(newQurtStdlibNapiAddon, name.rawAddress.toString()).toLong())

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    wasmLibcNewQurtStdlibSetenv(newQurtStdlibNapiAddon, name.rawAddress.toString(), value.rawAddress.toString(), overwrite.toInt()).toCInt()

public actual fun unsetenv(name: ConstPtr): CInt =
    wasmLibcNewQurtStdlibUnsetenv(newQurtStdlibNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun atoi(nptr: ConstPtr): CInt =
    wasmLibcNewQurtStdlibAtoi(newQurtStdlibNapiAddon, nptr.rawAddress.toString()).toCInt()

public actual fun atol(nptr: ConstPtr): CLong =
    wasmLibcNewQurtStdlibAtol(newQurtStdlibNapiAddon, nptr.rawAddress.toString()).toLong().toCLong()

public actual fun atoll(nptr: ConstPtr): CLonglong =
    wasmLibcNewQurtStdlibAtoll(newQurtStdlibNapiAddon, nptr.rawAddress.toString()).toLong().toCLonglong()

public actual fun strtol(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLong =
    wasmLibcNewQurtStdlibStrtol(newQurtStdlibNapiAddon, nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()).toLong().toCLong()

public actual fun strtoul(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlong =
    wasmLibcNewQurtStdlibStrtoul(newQurtStdlibNapiAddon, nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()).toULong().toCUlong()

public actual fun strtoll(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLonglong =
    wasmLibcNewQurtStdlibStrtoll(newQurtStdlibNapiAddon, nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()).toLong().toCLonglong()

public actual fun strtoull(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlonglong =
    wasmLibcNewQurtStdlibStrtoull(newQurtStdlibNapiAddon, nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()).toULong().toCUlonglong()

public actual fun strtod(nptr: ConstPtr, endptr: MutPtr): CDouble =
    wasmLibcNewQurtStdlibStrtod(newQurtStdlibNapiAddon, nptr.rawAddress.toString(), endptr.rawAddress.toString()).toCDouble()

public actual fun strtof(nptr: ConstPtr, endptr: MutPtr): CFloat =
    wasmLibcNewQurtStdlibStrtof(newQurtStdlibNapiAddon, nptr.rawAddress.toString(), endptr.rawAddress.toString()).toFloat().toCFloat()

public actual fun rand(): CInt =
    wasmLibcNewQurtStdlibRand(newQurtStdlibNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcNewQurtStdlibSrand(newQurtStdlibNapiAddon, seed.toInt())
}

public actual fun qsort(base: MutPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr) {
    wasmLibcNewQurtStdlibQsort(newQurtStdlibNapiAddon, base.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString(), compar.rawAddress.toString())
}

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStdlibBsearch(newQurtStdlibNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString(), compar.rawAddress.toString()).toLong())

public actual fun abs(j: CInt): CInt =
    wasmLibcNewQurtStdlibAbs(newQurtStdlibNapiAddon, j.toInt()).toCInt()

public actual fun labs(j: CLong): CLong =
    wasmLibcNewQurtStdlibLabs(newQurtStdlibNapiAddon, j.toLong().toString()).toLong().toCLong()

public actual fun llabs(j: CLonglong): CLonglong =
    wasmLibcNewQurtStdlibLlabs(newQurtStdlibNapiAddon, j.toLong().toString()).toLong().toCLonglong()

public actual fun div(numer: CInt, denom: CInt): DivT {
    val kmRetLayout = DivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcNewQurtStdlibDiv(newQurtStdlibNapiAddon, numer.toInt(), denom.toInt(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun ldiv(numer: CLong, denom: CLong): LdivT {
    val kmRetLayout = LdivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcNewQurtStdlibLdiv(newQurtStdlibNapiAddon, numer.toLong().toString(), denom.toLong().toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun lldiv(numer: CLonglong, denom: CLonglong): LldivT {
    val kmRetLayout = LldivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcNewQurtStdlibLldiv(newQurtStdlibNapiAddon, numer.toLong().toString(), denom.toLong().toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}
