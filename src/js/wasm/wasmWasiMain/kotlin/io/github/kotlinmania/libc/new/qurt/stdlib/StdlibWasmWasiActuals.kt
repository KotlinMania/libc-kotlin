@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibMalloc")
private external fun wasiLibcNewQurtStdlibMalloc(p0: Long): Int

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtStdlibMalloc(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibCalloc")
private external fun wasiLibcNewQurtStdlibCalloc(p0: Long, p1: Long): Int

public actual fun calloc(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtStdlibCalloc(nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibRealloc")
private external fun wasiLibcNewQurtStdlibRealloc(p0: Int, p1: Long): Int

public actual fun realloc(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtStdlibRealloc(ptr.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibFree")
private external fun wasiLibcNewQurtStdlibFree(p0: Int)

public actual fun free(ptr: MutPtr) {
    wasiLibcNewQurtStdlibFree(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibAbort")
private external fun wasiLibcNewQurtStdlibAbort()

public actual fun abort(): Nothing {
    wasiLibcNewQurtStdlibAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibExit")
private external fun wasiLibcNewQurtStdlibExit(p0: Int)

public actual fun exit(status: CInt): Nothing {
    wasiLibcNewQurtStdlibExit(status.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibAtexit")
private external fun wasiLibcNewQurtStdlibAtexit(p0: Int): Int

public actual fun atexit(function: CFnPtr): CInt =
    wasiLibcNewQurtStdlibAtexit(function.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibGetenv")
private external fun wasiLibcNewQurtStdlibGetenv(p0: Int): Int

public actual fun getenv(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStdlibGetenv(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibSetenv")
private external fun wasiLibcNewQurtStdlibSetenv(p0: Int, p1: Int, p2: Int): Int

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    wasiLibcNewQurtStdlibSetenv(name.rawAddress.toInt(), value.rawAddress.toInt(), overwrite.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibUnsetenv")
private external fun wasiLibcNewQurtStdlibUnsetenv(p0: Int): Int

public actual fun unsetenv(name: ConstPtr): CInt =
    wasiLibcNewQurtStdlibUnsetenv(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibAtoi")
private external fun wasiLibcNewQurtStdlibAtoi(p0: Int): Int

public actual fun atoi(nptr: ConstPtr): CInt =
    wasiLibcNewQurtStdlibAtoi(nptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibAtol")
private external fun wasiLibcNewQurtStdlibAtol(p0: Int): Long

public actual fun atol(nptr: ConstPtr): CLong =
    wasiLibcNewQurtStdlibAtol(nptr.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibAtoll")
private external fun wasiLibcNewQurtStdlibAtoll(p0: Int): Long

public actual fun atoll(nptr: ConstPtr): CLonglong =
    wasiLibcNewQurtStdlibAtoll(nptr.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibStrtol")
private external fun wasiLibcNewQurtStdlibStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLong =
    wasiLibcNewQurtStdlibStrtol(nptr.rawAddress.toInt(), endptr.rawAddress.toInt(), base.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibStrtoul")
private external fun wasiLibcNewQurtStdlibStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlong =
    wasiLibcNewQurtStdlibStrtoul(nptr.rawAddress.toInt(), endptr.rawAddress.toInt(), base.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibStrtoll")
private external fun wasiLibcNewQurtStdlibStrtoll(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoll(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLonglong =
    wasiLibcNewQurtStdlibStrtoll(nptr.rawAddress.toInt(), endptr.rawAddress.toInt(), base.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibStrtoull")
private external fun wasiLibcNewQurtStdlibStrtoull(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoull(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlonglong =
    wasiLibcNewQurtStdlibStrtoull(nptr.rawAddress.toInt(), endptr.rawAddress.toInt(), base.toInt()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibStrtod")
private external fun wasiLibcNewQurtStdlibStrtod(p0: Int, p1: Int): Double

public actual fun strtod(nptr: ConstPtr, endptr: MutPtr): CDouble =
    wasiLibcNewQurtStdlibStrtod(nptr.rawAddress.toInt(), endptr.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibStrtof")
private external fun wasiLibcNewQurtStdlibStrtof(p0: Int, p1: Int): Float

public actual fun strtof(nptr: ConstPtr, endptr: MutPtr): CFloat =
    wasiLibcNewQurtStdlibStrtof(nptr.rawAddress.toInt(), endptr.rawAddress.toInt()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibRand")
private external fun wasiLibcNewQurtStdlibRand(): Int

public actual fun rand(): CInt =
    wasiLibcNewQurtStdlibRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibSrand")
private external fun wasiLibcNewQurtStdlibSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcNewQurtStdlibSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibQsort")
private external fun wasiLibcNewQurtStdlibQsort(p0: Int, p1: Long, p2: Long, p3: Int)

public actual fun qsort(base: MutPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr) {
    wasiLibcNewQurtStdlibQsort(base.rawAddress.toInt(), nmemb.toLong(), size.toLong(), compar.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibBsearch")
private external fun wasiLibcNewQurtStdlibBsearch(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Int

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStdlibBsearch(key.rawAddress.toInt(), base.rawAddress.toInt(), nmemb.toLong(), size.toLong(), compar.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibAbs")
private external fun wasiLibcNewQurtStdlibAbs(p0: Int): Int

public actual fun abs(j: CInt): CInt =
    wasiLibcNewQurtStdlibAbs(j.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibLabs")
private external fun wasiLibcNewQurtStdlibLabs(p0: Long): Long

public actual fun labs(j: CLong): CLong =
    wasiLibcNewQurtStdlibLabs(j.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibLlabs")
private external fun wasiLibcNewQurtStdlibLlabs(p0: Long): Long

public actual fun llabs(j: CLonglong): CLonglong =
    wasiLibcNewQurtStdlibLlabs(j.toLong()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibDiv")
private external fun wasiLibcNewQurtStdlibDiv(p0: Int, p1: Int, p2: Int)

public actual fun div(numer: CInt, denom: CInt): DivT {
    val kmRetLayout = DivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcNewQurtStdlibDiv(numer.toInt(), denom.toInt(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibLdiv")
private external fun wasiLibcNewQurtStdlibLdiv(p0: Long, p1: Long, p2: Int)

public actual fun ldiv(numer: CLong, denom: CLong): LdivT {
    val kmRetLayout = LdivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcNewQurtStdlibLdiv(numer.toLong(), denom.toLong(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdlibLldiv")
private external fun wasiLibcNewQurtStdlibLldiv(p0: Long, p1: Long, p2: Int)

public actual fun lldiv(numer: CLonglong, denom: CLonglong): LldivT {
    val kmRetLayout = LldivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcNewQurtStdlibLldiv(numer.toLong(), denom.toLong(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}
