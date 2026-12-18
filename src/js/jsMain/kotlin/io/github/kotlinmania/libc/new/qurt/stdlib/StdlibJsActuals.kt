@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.stdlib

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

private val newQurtStdlibNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr((newQurtStdlibNapiAddon.libcNewQurtStdlibMalloc(size.toLong().toString()) as String).toLong())

public actual fun calloc(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((newQurtStdlibNapiAddon.libcNewQurtStdlibCalloc(nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun realloc(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr((newQurtStdlibNapiAddon.libcNewQurtStdlibRealloc(ptr.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun free(ptr: MutPtr) {
    newQurtStdlibNapiAddon.libcNewQurtStdlibFree(ptr.rawAddress.toString())
}

public actual fun abort(): Nothing {
    newQurtStdlibNapiAddon.libcNewQurtStdlibAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    newQurtStdlibNapiAddon.libcNewQurtStdlibExit(status.toInt())
    kmAbort()
}

public actual fun atexit(function: CFnPtr): CInt =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibAtexit(function.rawAddress.toString()) as Int).toCInt()

public actual fun getenv(name: ConstPtr): MutPtr =
    MutPtr((newQurtStdlibNapiAddon.libcNewQurtStdlibGetenv(name.rawAddress.toString()) as String).toLong())

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibSetenv(name.rawAddress.toString(), value.rawAddress.toString(), overwrite.toInt()) as Int).toCInt()

public actual fun unsetenv(name: ConstPtr): CInt =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibUnsetenv(name.rawAddress.toString()) as Int).toCInt()

public actual fun atoi(nptr: ConstPtr): CInt =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibAtoi(nptr.rawAddress.toString()) as Int).toCInt()

public actual fun atol(nptr: ConstPtr): CLong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibAtol(nptr.rawAddress.toString()) as String).toLong().toCLong()

public actual fun atoll(nptr: ConstPtr): CLonglong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibAtoll(nptr.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun strtol(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibStrtol(nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()) as String).toLong().toCLong()

public actual fun strtoul(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibStrtoul(nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()) as String).toULong().toCUlong()

public actual fun strtoll(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLonglong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibStrtoll(nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()) as String).toLong().toCLonglong()

public actual fun strtoull(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlonglong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibStrtoull(nptr.rawAddress.toString(), endptr.rawAddress.toString(), base.toInt()) as String).toULong().toCUlonglong()

public actual fun strtod(nptr: ConstPtr, endptr: MutPtr): CDouble =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibStrtod(nptr.rawAddress.toString(), endptr.rawAddress.toString()) as Double).toCDouble()

public actual fun strtof(nptr: ConstPtr, endptr: MutPtr): CFloat =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibStrtof(nptr.rawAddress.toString(), endptr.rawAddress.toString()) as Double).toFloat().toCFloat()

public actual fun rand(): CInt =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    newQurtStdlibNapiAddon.libcNewQurtStdlibSrand(seed.toInt())
}

public actual fun qsort(base: MutPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr) {
    newQurtStdlibNapiAddon.libcNewQurtStdlibQsort(base.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString(), compar.rawAddress.toString())
}

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr): MutPtr =
    MutPtr((newQurtStdlibNapiAddon.libcNewQurtStdlibBsearch(key.rawAddress.toString(), base.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString(), compar.rawAddress.toString()) as String).toLong())

public actual fun abs(j: CInt): CInt =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibAbs(j.toInt()) as Int).toCInt()

public actual fun labs(j: CLong): CLong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibLabs(j.toLong().toString()) as String).toLong().toCLong()

public actual fun llabs(j: CLonglong): CLonglong =
    (newQurtStdlibNapiAddon.libcNewQurtStdlibLlabs(j.toLong().toString()) as String).toLong().toCLonglong()

public actual fun div(numer: CInt, denom: CInt): DivT {
    val kmRetLayout = DivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        newQurtStdlibNapiAddon.libcNewQurtStdlibDiv(numer.toInt(), denom.toInt(), kmRetAddr.toString())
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
        newQurtStdlibNapiAddon.libcNewQurtStdlibLdiv(numer.toLong().toString(), denom.toLong().toString(), kmRetAddr.toString())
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
        newQurtStdlibNapiAddon.libcNewQurtStdlibLldiv(numer.toLong().toString(), denom.toLong().toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}
