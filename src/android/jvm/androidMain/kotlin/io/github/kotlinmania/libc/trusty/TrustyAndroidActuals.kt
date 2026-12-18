@file:OptIn(ExperimentalUnsignedTypes::class)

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

private object TrustyJniBridge {
    init {
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcTrustyCalloc(nobj: Long, size: Long): Long

    @JvmStatic
    external fun libcTrustyMalloc(size: Long): Long

    @JvmStatic
    external fun libcTrustyRealloc(p: Long, size: Long): Long

    @JvmStatic
    external fun libcTrustyFree(p: Long)

    @JvmStatic
    external fun libcTrustyMemalign(align: Long, size: Long): Long

    @JvmStatic
    external fun libcTrustyPosixMemalign(memptr: Long, align: Long, size: Long): Int

    @JvmStatic
    external fun libcTrustyWrite(fd: Int, buf: Long, count: Long): Long

    @JvmStatic
    external fun libcTrustyWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcTrustyClose(fd: Int): Int

    @JvmStatic
    external fun libcTrustyStrlen(cs: Long): Long

    @JvmStatic
    external fun libcTrustyGetauxval(type: Long): Long

    @JvmStatic
    external fun libcTrustyMmap(addr: Long, len: Long, prot: Int, flags: Int, fd: Int, offset: Long): Long

    @JvmStatic
    external fun libcTrustyMunmap(addr: Long, len: Long): Int

    @JvmStatic
    external fun libcTrustyClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcTrustyNanosleep(rqtp: Long, rmtp: Long): Int
}

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(TrustyJniBridge.libcTrustyCalloc(nobj.toLong(), size.toLong()))

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(TrustyJniBridge.libcTrustyMalloc(size.toLong()))

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(TrustyJniBridge.libcTrustyRealloc(p.rawAddress, size.toLong()))

public actual fun free(p: MutPtr) {
    TrustyJniBridge.libcTrustyFree(p.rawAddress)
}

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(TrustyJniBridge.libcTrustyMemalign(align.toLong(), size.toLong()))

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    TrustyJniBridge.libcTrustyPosixMemalign(memptr.rawAddress, align.toLong(), size.toLong()).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    TrustyJniBridge.libcTrustyWrite(fd.toInt(), buf.rawAddress, count.toLong()).toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    TrustyJniBridge.libcTrustyWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun close(fd: CInt): CInt =
    TrustyJniBridge.libcTrustyClose(fd.toInt()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    TrustyJniBridge.libcTrustyStrlen(cs.rawAddress).toUsize()

public actual fun getauxval(type: CUlong): CUlong =
    TrustyJniBridge.libcTrustyGetauxval(type.toLong()).toCUlong()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(TrustyJniBridge.libcTrustyMmap(addr.rawAddress, len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset))

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    TrustyJniBridge.libcTrustyMunmap(addr.rawAddress, len.toLong()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    TrustyJniBridge.libcTrustyClockGettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    TrustyJniBridge.libcTrustyNanosleep(rqtp.rawAddress, rmtp.rawAddress).toCInt()
