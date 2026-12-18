@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcTrustyCalloc")
private external fun wasiLibcTrustyCalloc(p0: Long, p1: Long): Int

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcTrustyCalloc(nobj.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTrustyMalloc")
private external fun wasiLibcTrustyMalloc(p0: Long): Int

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasiLibcTrustyMalloc(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTrustyRealloc")
private external fun wasiLibcTrustyRealloc(p0: Int, p1: Long): Int

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcTrustyRealloc(p.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTrustyFree")
private external fun wasiLibcTrustyFree(p0: Int)

public actual fun free(p: MutPtr) {
    wasiLibcTrustyFree(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcTrustyMemalign")
private external fun wasiLibcTrustyMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcTrustyMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTrustyPosixMemalign")
private external fun wasiLibcTrustyPosixMemalign(p0: Int, p1: Long, p2: Long): Int

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasiLibcTrustyPosixMemalign(memptr.rawAddress.toInt(), align.toLong(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTrustyWrite")
private external fun wasiLibcTrustyWrite(p0: Int, p1: Int, p2: Long): Long

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasiLibcTrustyWrite(fd.toInt(), buf.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcTrustyWritev")
private external fun wasiLibcTrustyWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcTrustyWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcTrustyClose")
private external fun wasiLibcTrustyClose(p0: Int): Int

public actual fun close(fd: CInt): CInt =
    wasiLibcTrustyClose(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTrustyStrlen")
private external fun wasiLibcTrustyStrlen(p0: Int): Long

public actual fun strlen(cs: ConstPtr): SizeT =
    wasiLibcTrustyStrlen(cs.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTrustyGetauxval")
private external fun wasiLibcTrustyGetauxval(p0: Long): Long

public actual fun getauxval(type: CUlong): CUlong =
    wasiLibcTrustyGetauxval(type.toLong()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcTrustyMmap")
private external fun wasiLibcTrustyMmap(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasiLibcTrustyMmap(addr.rawAddress.toInt(), len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTrustyMunmap")
private external fun wasiLibcTrustyMunmap(p0: Int, p1: Long): Int

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasiLibcTrustyMunmap(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTrustyClockGettime")
private external fun wasiLibcTrustyClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcTrustyClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTrustyNanosleep")
private external fun wasiLibcTrustyNanosleep(p0: Int, p1: Int): Int

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcTrustyNanosleep(rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()
