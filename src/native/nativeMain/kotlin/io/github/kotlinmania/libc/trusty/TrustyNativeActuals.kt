@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.trusty

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyCalloc
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyClockGettime
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyClose
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyFree
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyGetauxval
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyMalloc
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyMemalign
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyMmap
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyMunmap
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyNanosleep
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyPosixMemalign
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyRealloc
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyStrlen
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyWrite
import io.github.kotlinmania.libc.trusty.cinterop.libcTrustyWritev
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(libcTrustyCalloc(nobj.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(libcTrustyMalloc(size.toULong())?.toLong() ?: 0L)

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcTrustyRealloc(p.rawAddress.toCPointer<ByteVar>(), size.toULong())?.toLong() ?: 0L)

public actual fun free(p: MutPtr) {
    libcTrustyFree(p.rawAddress.toCPointer<ByteVar>())
}

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(libcTrustyMemalign(align.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    libcTrustyPosixMemalign(memptr.rawAddress.toCPointer<ByteVar>(), align.toULong(), size.toULong()).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    libcTrustyWrite(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>(), count.toULong()).toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcTrustyWritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun close(fd: CInt): CInt =
    libcTrustyClose(fd.toInt()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    libcTrustyStrlen(cs.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun getauxval(type: CUlong): CUlong =
    libcTrustyGetauxval(type.toULong()).toCUlong()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(libcTrustyMmap(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt(), flags.toInt(), fd.toInt(), offset)?.toLong() ?: 0L)

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    libcTrustyMunmap(addr.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcTrustyClockGettime(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcTrustyNanosleep(rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>()).toCInt()
