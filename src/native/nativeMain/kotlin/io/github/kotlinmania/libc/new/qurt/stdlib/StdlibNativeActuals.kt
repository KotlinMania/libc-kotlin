@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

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
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibAbort
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibAbs
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibAtexit
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibAtoi
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibAtol
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibAtoll
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibBsearch
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibCalloc
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibDiv
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibExit
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibFree
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibGetenv
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibLabs
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibLdiv
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibLlabs
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibLldiv
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibMalloc
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibQsort
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibRand
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibRealloc
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibSetenv
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibSrand
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibStrtod
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibStrtof
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibStrtol
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibStrtoll
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibStrtoul
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibStrtoull
import io.github.kotlinmania.libc.new.qurt.stdlib.cinterop.libcNewQurtStdlibUnsetenv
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
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(libcNewQurtStdlibMalloc(size.toULong())?.toLong() ?: 0L)

public actual fun calloc(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(libcNewQurtStdlibCalloc(nmemb.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun realloc(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcNewQurtStdlibRealloc(ptr.rawAddress.toCPointer<ByteVar>(), size.toULong())?.toLong() ?: 0L)

public actual fun free(ptr: MutPtr) {
    libcNewQurtStdlibFree(ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun abort(): Nothing {
    libcNewQurtStdlibAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    libcNewQurtStdlibExit(status.toInt())
    kmAbort()
}

public actual fun atexit(function: CFnPtr): CInt =
    libcNewQurtStdlibAtexit(function.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getenv(name: ConstPtr): MutPtr =
    MutPtr(libcNewQurtStdlibGetenv(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    libcNewQurtStdlibSetenv(name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), overwrite.toInt()).toCInt()

public actual fun unsetenv(name: ConstPtr): CInt =
    libcNewQurtStdlibUnsetenv(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun atoi(nptr: ConstPtr): CInt =
    libcNewQurtStdlibAtoi(nptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun atol(nptr: ConstPtr): CLong =
    libcNewQurtStdlibAtol(nptr.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun atoll(nptr: ConstPtr): CLonglong =
    libcNewQurtStdlibAtoll(nptr.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun strtol(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLong =
    libcNewQurtStdlibStrtol(nptr.rawAddress.toCPointer<ByteVar>(), endptr.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCLong()

public actual fun strtoul(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlong =
    libcNewQurtStdlibStrtoul(nptr.rawAddress.toCPointer<ByteVar>(), endptr.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCUlong()

public actual fun strtoll(nptr: ConstPtr, endptr: MutPtr, base: CInt): CLonglong =
    libcNewQurtStdlibStrtoll(nptr.rawAddress.toCPointer<ByteVar>(), endptr.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCLonglong()

public actual fun strtoull(nptr: ConstPtr, endptr: MutPtr, base: CInt): CUlonglong =
    libcNewQurtStdlibStrtoull(nptr.rawAddress.toCPointer<ByteVar>(), endptr.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCUlonglong()

public actual fun strtod(nptr: ConstPtr, endptr: MutPtr): CDouble =
    libcNewQurtStdlibStrtod(nptr.rawAddress.toCPointer<ByteVar>(), endptr.rawAddress.toCPointer<ByteVar>()).toCDouble()

public actual fun strtof(nptr: ConstPtr, endptr: MutPtr): CFloat =
    libcNewQurtStdlibStrtof(nptr.rawAddress.toCPointer<ByteVar>(), endptr.rawAddress.toCPointer<ByteVar>()).toCFloat()

public actual fun rand(): CInt =
    libcNewQurtStdlibRand().toCInt()

public actual fun srand(seed: CUint) {
    libcNewQurtStdlibSrand(seed.toUInt())
}

public actual fun qsort(base: MutPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr) {
    libcNewQurtStdlibQsort(base.rawAddress.toCPointer<ByteVar>(), nmemb.toULong(), size.toULong(), compar.rawAddress.toCPointer<ByteVar>())
}

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nmemb: SizeT, size: SizeT, compar: CFnPtr): MutPtr =
    MutPtr(libcNewQurtStdlibBsearch(key.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>(), nmemb.toULong(), size.toULong(), compar.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun abs(j: CInt): CInt =
    libcNewQurtStdlibAbs(j.toInt()).toCInt()

public actual fun labs(j: CLong): CLong =
    libcNewQurtStdlibLabs(j.toLong()).toCLong()

public actual fun llabs(j: CLonglong): CLonglong =
    libcNewQurtStdlibLlabs(j.toLong()).toCLonglong()

public actual fun div(numer: CInt, denom: CInt): DivT {
    val kmRetLayout = DivT.typeLayout()
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        libcNewQurtStdlibDiv(numer.toInt(), denom.toInt(), kmRetAddr.toCPointer<ByteVar>())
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
        libcNewQurtStdlibLdiv(numer.toLong(), denom.toLong(), kmRetAddr.toCPointer<ByteVar>())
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
        libcNewQurtStdlibLldiv(numer.toLong(), denom.toLong(), kmRetAddr.toCPointer<ByteVar>())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}
