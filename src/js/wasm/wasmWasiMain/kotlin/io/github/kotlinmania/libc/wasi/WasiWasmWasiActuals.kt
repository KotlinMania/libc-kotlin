@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.wasi

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcWasiGetENVIRON")
private external fun wasiLibcWasiGetENVIRON(): Int

@kotlin.wasm.WasmImport("libc", "libcWasiSetENVIRON")
private external fun wasiLibcWasiSetENVIRON(p0: Int)

public actual var ENVIRON: MutPtr
    get() = MutPtr(wasiLibcWasiGetENVIRON().toUInt().toLong())
    set(value) {
        wasiLibcWasiSetENVIRON(value.rawAddress.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcWasiGetCLOCKMONOTONIC1")
private external fun wasiLibcWasiGetCLOCKMONOTONIC1(): Int

public actual val CLOCK_MONOTONIC1: UByte
    get() = wasiLibcWasiGetCLOCKMONOTONIC1().toUByte()

@kotlin.wasm.WasmImport("libc", "libcWasiGetCLOCKREALTIME1")
private external fun wasiLibcWasiGetCLOCKREALTIME1(): Int

public actual val CLOCK_REALTIME1: UByte
    get() = wasiLibcWasiGetCLOCKREALTIME1().toUByte()

@kotlin.wasm.WasmImport("libc", "libcWasiExit")
private external fun wasiLibcWasiExit(p0: Int)

public actual fun exit(code: CInt): Nothing {
    wasiLibcWasiExit(code.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcWasiAbort")
private external fun wasiLibcWasiAbort()

public actual fun abort(): Nothing {
    wasiLibcWasiAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcWasiAlignedAlloc")
private external fun wasiLibcWasiAlignedAlloc(p0: Long, p1: Long): Int

public actual fun alignedAlloc(a: SizeT, b: SizeT): MutPtr =
    MutPtr(wasiLibcWasiAlignedAlloc(a.toLong(), b.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiCalloc")
private external fun wasiLibcWasiCalloc(p0: Long, p1: Long): Int

public actual fun calloc(amt: SizeT, amt2: SizeT): MutPtr =
    MutPtr(wasiLibcWasiCalloc(amt.toLong(), amt2.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiFree")
private external fun wasiLibcWasiFree(p0: Int)

public actual fun free(ptr: MutPtr) {
    wasiLibcWasiFree(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiGetenv")
private external fun wasiLibcWasiGetenv(p0: Int): Int

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiGetenv(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiMalloc")
private external fun wasiLibcWasiMalloc(p0: Long): Int

public actual fun malloc(amt: SizeT): MutPtr =
    MutPtr(wasiLibcWasiMalloc(amt.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiMallocUsableSize")
private external fun wasiLibcWasiMallocUsableSize(p0: Int): Long

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasiLibcWasiMallocUsableSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiSbrk")
private external fun wasiLibcWasiSbrk(p0: Long): Int

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasiLibcWasiSbrk(increment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiRand")
private external fun wasiLibcWasiRand(): Int

public actual fun rand(): CInt =
    wasiLibcWasiRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiRead")
private external fun wasiLibcWasiRead(p0: Int, p1: Int, p2: Long): Long

public actual fun read(fd: CInt, ptr: MutPtr, size: SizeT): SsizeT =
    wasiLibcWasiRead(fd.toInt(), ptr.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiRealloc")
private external fun wasiLibcWasiRealloc(p0: Int, p1: Long): Int

public actual fun realloc(ptr: MutPtr, amt: SizeT): MutPtr =
    MutPtr(wasiLibcWasiRealloc(ptr.rawAddress.toInt(), amt.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiSetenv")
private external fun wasiLibcWasiSetenv(p0: Int, p1: Int, p2: Int): Int

public actual fun setenv(k: ConstPtr, v: ConstPtr, a: CInt): CInt =
    wasiLibcWasiSetenv(k.rawAddress.toInt(), v.rawAddress.toInt(), a.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiUnsetenv")
private external fun wasiLibcWasiUnsetenv(p0: Int): Int

public actual fun unsetenv(k: ConstPtr): CInt =
    wasiLibcWasiUnsetenv(k.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiClearenv")
private external fun wasiLibcWasiClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcWasiClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWrite")
private external fun wasiLibcWasiWrite(p0: Int, p1: Int, p2: Long): Long

public actual fun write(fd: CInt, ptr: ConstPtr, size: SizeT): SsizeT =
    wasiLibcWasiWrite(fd.toInt(), ptr.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiFopen")
private external fun wasiLibcWasiFopen(p0: Int, p1: Int): Int

public actual fun fopen(a: ConstPtr, b: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiFopen(a.rawAddress.toInt(), b.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiFreopen")
private external fun wasiLibcWasiFreopen(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen(a: ConstPtr, b: ConstPtr, f: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiFreopen(a.rawAddress.toInt(), b.rawAddress.toInt(), f.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiFclose")
private external fun wasiLibcWasiFclose(p0: Int): Int

public actual fun fclose(f: MutPtr): CInt =
    wasiLibcWasiFclose(f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiRemove")
private external fun wasiLibcWasiRemove(p0: Int): Int

public actual fun remove(a: ConstPtr): CInt =
    wasiLibcWasiRemove(a.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiRename")
private external fun wasiLibcWasiRename(p0: Int, p1: Int): Int

public actual fun rename(a: ConstPtr, b: ConstPtr): CInt =
    wasiLibcWasiRename(a.rawAddress.toInt(), b.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFeof")
private external fun wasiLibcWasiFeof(p0: Int): Int

public actual fun feof(f: MutPtr): CInt =
    wasiLibcWasiFeof(f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFerror")
private external fun wasiLibcWasiFerror(p0: Int): Int

public actual fun ferror(f: MutPtr): CInt =
    wasiLibcWasiFerror(f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFflush")
private external fun wasiLibcWasiFflush(p0: Int): Int

public actual fun fflush(f: MutPtr): CInt =
    wasiLibcWasiFflush(f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiClearerr")
private external fun wasiLibcWasiClearerr(p0: Int)

public actual fun clearerr(f: MutPtr) {
    wasiLibcWasiClearerr(f.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiFseek")
private external fun wasiLibcWasiFseek(p0: Int, p1: Long, p2: Int): Int

public actual fun fseek(f: MutPtr, b: CLong, c: CInt): CInt =
    wasiLibcWasiFseek(f.rawAddress.toInt(), b.toLong(), c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFtell")
private external fun wasiLibcWasiFtell(p0: Int): Long

public actual fun ftell(f: MutPtr): CLong =
    wasiLibcWasiFtell(f.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiRewind")
private external fun wasiLibcWasiRewind(p0: Int)

public actual fun rewind(f: MutPtr) {
    wasiLibcWasiRewind(f.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiFgetpos")
private external fun wasiLibcWasiFgetpos(p0: Int, p1: Int): Int

public actual fun fgetpos(f: MutPtr, pos: MutPtr): CInt =
    wasiLibcWasiFgetpos(f.rawAddress.toInt(), pos.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFsetpos")
private external fun wasiLibcWasiFsetpos(p0: Int, p1: Int): Int

public actual fun fsetpos(f: MutPtr, pos: ConstPtr): CInt =
    wasiLibcWasiFsetpos(f.rawAddress.toInt(), pos.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFread")
private external fun wasiLibcWasiFread(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fread(buf: MutPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    wasiLibcWasiFread(buf.rawAddress.toInt(), a.toLong(), b.toLong(), f.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiFwrite")
private external fun wasiLibcWasiFwrite(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwrite(buf: ConstPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    wasiLibcWasiFwrite(buf.rawAddress.toInt(), a.toLong(), b.toLong(), f.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiFgetc")
private external fun wasiLibcWasiFgetc(p0: Int): Int

public actual fun fgetc(f: MutPtr): CInt =
    wasiLibcWasiFgetc(f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiGetc")
private external fun wasiLibcWasiGetc(p0: Int): Int

public actual fun getc(f: MutPtr): CInt =
    wasiLibcWasiGetc(f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiGetchar")
private external fun wasiLibcWasiGetchar(): Int

public actual fun getchar(): CInt =
    wasiLibcWasiGetchar().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiUngetc")
private external fun wasiLibcWasiUngetc(p0: Int, p1: Int): Int

public actual fun ungetc(a: CInt, f: MutPtr): CInt =
    wasiLibcWasiUngetc(a.toInt(), f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFputc")
private external fun wasiLibcWasiFputc(p0: Int, p1: Int): Int

public actual fun fputc(a: CInt, f: MutPtr): CInt =
    wasiLibcWasiFputc(a.toInt(), f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPutc")
private external fun wasiLibcWasiPutc(p0: Int, p1: Int): Int

public actual fun putc(a: CInt, f: MutPtr): CInt =
    wasiLibcWasiPutc(a.toInt(), f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPutchar")
private external fun wasiLibcWasiPutchar(p0: Int): Int

public actual fun putchar(a: CInt): CInt =
    wasiLibcWasiPutchar(a.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFputs")
private external fun wasiLibcWasiFputs(p0: Int, p1: Int): Int

public actual fun fputs(a: ConstPtr, f: MutPtr): CInt =
    wasiLibcWasiFputs(a.rawAddress.toInt(), f.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPuts")
private external fun wasiLibcWasiPuts(p0: Int): Int

public actual fun puts(a: ConstPtr): CInt =
    wasiLibcWasiPuts(a.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPerror")
private external fun wasiLibcWasiPerror(p0: Int)

public actual fun perror(a: ConstPtr) {
    wasiLibcWasiPerror(a.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiSrand")
private external fun wasiLibcWasiSrand(p0: Int)

public actual fun srand(a: CUint) {
    wasiLibcWasiSrand(a.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiAtexit")
private external fun wasiLibcWasiAtexit(p0: Int): Int

public actual fun atexit(a: CFnPtr): CInt =
    wasiLibcWasiAtexit(a.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiAtQuickExit")
private external fun wasiLibcWasiAtQuickExit(p0: Int): Int

public actual fun atQuickExit(a: CFnPtr): CInt =
    wasiLibcWasiAtQuickExit(a.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiQuickExit")
private external fun wasiLibcWasiQuickExit(p0: Int)

public actual fun quickExit(a: CInt): Nothing {
    wasiLibcWasiQuickExit(a.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcWasiPosixMemalign")
private external fun wasiLibcWasiPosixMemalign(p0: Int, p1: Long, p2: Long): Int

public actual fun posixMemalign(a: MutPtr, b: SizeT, c: SizeT): CInt =
    wasiLibcWasiPosixMemalign(a.rawAddress.toInt(), b.toLong(), c.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiRandR")
private external fun wasiLibcWasiRandR(p0: Int): Int

public actual fun randR(a: MutPtr): CInt =
    wasiLibcWasiRandR(a.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiRandom")
private external fun wasiLibcWasiRandom(): Long

public actual fun random(): CLong =
    wasiLibcWasiRandom().toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiSrandom")
private external fun wasiLibcWasiSrandom(p0: Int)

public actual fun srandom(a: CUint) {
    wasiLibcWasiSrandom(a.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiPutenv")
private external fun wasiLibcWasiPutenv(p0: Int): Int

public actual fun putenv(a: MutPtr): CInt =
    wasiLibcWasiPutenv(a.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiClock")
private external fun wasiLibcWasiClock(): Long

public actual fun clock(): ClockT =
    wasiLibcWasiClock().toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiTime")
private external fun wasiLibcWasiTime(p0: Int): Long

public actual fun time(a: MutPtr): TimeT =
    wasiLibcWasiTime(a.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiDifftime")
private external fun wasiLibcWasiDifftime(p0: Long, p1: Long): Double

public actual fun difftime(a: TimeT, b: TimeT): CDouble =
    wasiLibcWasiDifftime(a.toLong(), b.toLong()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcWasiMktime")
private external fun wasiLibcWasiMktime(p0: Int): Long

public actual fun mktime(a: MutPtr): TimeT =
    wasiLibcWasiMktime(a.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiStrftime")
private external fun wasiLibcWasiStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(a: MutPtr, b: SizeT, c: ConstPtr, d: ConstPtr): SizeT =
    wasiLibcWasiStrftime(a.rawAddress.toInt(), b.toLong(), c.rawAddress.toInt(), d.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiGmtime")
private external fun wasiLibcWasiGmtime(p0: Int): Int

public actual fun gmtime(a: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiGmtime(a.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiGmtimeR")
private external fun wasiLibcWasiGmtimeR(p0: Int, p1: Int): Int

public actual fun gmtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiGmtimeR(a.rawAddress.toInt(), b.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiLocaltime")
private external fun wasiLibcWasiLocaltime(p0: Int): Int

public actual fun localtime(a: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiLocaltime(a.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiLocaltimeR")
private external fun wasiLibcWasiLocaltimeR(p0: Int, p1: Int): Int

public actual fun localtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiLocaltimeR(a.rawAddress.toInt(), b.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiAsctimeR")
private external fun wasiLibcWasiAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiAsctimeR(a.rawAddress.toInt(), b.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiCtimeR")
private external fun wasiLibcWasiCtimeR(p0: Int, p1: Int): Int

public actual fun ctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiCtimeR(a.rawAddress.toInt(), b.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiNanosleep")
private external fun wasiLibcWasiNanosleep(p0: Int, p1: Int): Int

public actual fun nanosleep(a: ConstPtr, b: MutPtr): CInt =
    wasiLibcWasiNanosleep(a.rawAddress.toInt(), b.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiClockGetres")
private external fun wasiLibcWasiClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(a: ClockidT, b: MutPtr): CInt =
    wasiLibcWasiClockGetres(a.value.rawAddress.toInt(), b.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiClockGettime")
private external fun wasiLibcWasiClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(a: ClockidT, b: MutPtr): CInt =
    wasiLibcWasiClockGettime(a.value.rawAddress.toInt(), b.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiClockNanosleep")
private external fun wasiLibcWasiClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(a: ClockidT, a2: CInt, b: ConstPtr, c: MutPtr): CInt =
    wasiLibcWasiClockNanosleep(a.value.rawAddress.toInt(), a2.toInt(), b.rawAddress.toInt(), c.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsalnum")
private external fun wasiLibcWasiIsalnum(p0: Int): Int

public actual fun isalnum(c: CInt): CInt =
    wasiLibcWasiIsalnum(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsalpha")
private external fun wasiLibcWasiIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcWasiIsalpha(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIscntrl")
private external fun wasiLibcWasiIscntrl(p0: Int): Int

public actual fun iscntrl(c: CInt): CInt =
    wasiLibcWasiIscntrl(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsdigit")
private external fun wasiLibcWasiIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcWasiIsdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsgraph")
private external fun wasiLibcWasiIsgraph(p0: Int): Int

public actual fun isgraph(c: CInt): CInt =
    wasiLibcWasiIsgraph(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIslower")
private external fun wasiLibcWasiIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcWasiIslower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsprint")
private external fun wasiLibcWasiIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcWasiIsprint(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIspunct")
private external fun wasiLibcWasiIspunct(p0: Int): Int

public actual fun ispunct(c: CInt): CInt =
    wasiLibcWasiIspunct(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsspace")
private external fun wasiLibcWasiIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcWasiIsspace(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsupper")
private external fun wasiLibcWasiIsupper(p0: Int): Int

public actual fun isupper(c: CInt): CInt =
    wasiLibcWasiIsupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsxdigit")
private external fun wasiLibcWasiIsxdigit(p0: Int): Int

public actual fun isxdigit(c: CInt): CInt =
    wasiLibcWasiIsxdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsblank")
private external fun wasiLibcWasiIsblank(p0: Int): Int

public actual fun isblank(c: CInt): CInt =
    wasiLibcWasiIsblank(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiTolower")
private external fun wasiLibcWasiTolower(p0: Int): Int

public actual fun tolower(c: CInt): CInt =
    wasiLibcWasiTolower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiToupper")
private external fun wasiLibcWasiToupper(p0: Int): Int

public actual fun toupper(c: CInt): CInt =
    wasiLibcWasiToupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSetvbuf")
private external fun wasiLibcWasiSetvbuf(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasiLibcWasiSetvbuf(stream.rawAddress.toInt(), buffer.rawAddress.toInt(), mode.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSetbuf")
private external fun wasiLibcWasiSetbuf(p0: Int, p1: Int)

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasiLibcWasiSetbuf(stream.rawAddress.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiFgets")
private external fun wasiLibcWasiFgets(p0: Int, p1: Int, p2: Int): Int

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiFgets(buf.rawAddress.toInt(), n.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiAtof")
private external fun wasiLibcWasiAtof(p0: Int): Double

public actual fun atof(s: ConstPtr): CDouble =
    wasiLibcWasiAtof(s.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcWasiAtoi")
private external fun wasiLibcWasiAtoi(p0: Int): Int

public actual fun atoi(s: ConstPtr): CInt =
    wasiLibcWasiAtoi(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiAtol")
private external fun wasiLibcWasiAtol(p0: Int): Long

public actual fun atol(s: ConstPtr): CLong =
    wasiLibcWasiAtol(s.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiAtoll")
private external fun wasiLibcWasiAtoll(p0: Int): Long

public actual fun atoll(s: ConstPtr): CLonglong =
    wasiLibcWasiAtoll(s.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiStrtod")
private external fun wasiLibcWasiStrtod(p0: Int, p1: Int): Double

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasiLibcWasiStrtod(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcWasiStrtof")
private external fun wasiLibcWasiStrtof(p0: Int, p1: Int): Float

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasiLibcWasiStrtof(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcWasiStrtol")
private external fun wasiLibcWasiStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasiLibcWasiStrtol(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiStrtoll")
private external fun wasiLibcWasiStrtoll(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasiLibcWasiStrtoll(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiStrtoul")
private external fun wasiLibcWasiStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasiLibcWasiStrtoul(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcWasiStrtoull")
private external fun wasiLibcWasiStrtoull(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasiLibcWasiStrtoull(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiStrcpy")
private external fun wasiLibcWasiStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiStrcpy(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrncpy")
private external fun wasiLibcWasiStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiStrncpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrcat")
private external fun wasiLibcWasiStrcat(p0: Int, p1: Int): Int

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiStrcat(s.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrncat")
private external fun wasiLibcWasiStrncat(p0: Int, p1: Int, p2: Long): Int

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiStrncat(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrcmp")
private external fun wasiLibcWasiStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcWasiStrcmp(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiStrncmp")
private external fun wasiLibcWasiStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcWasiStrncmp(cs.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiStrcoll")
private external fun wasiLibcWasiStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcWasiStrcoll(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiStrchr")
private external fun wasiLibcWasiStrchr(p0: Int, p1: Int): Int

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcWasiStrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrrchr")
private external fun wasiLibcWasiStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcWasiStrrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrspn")
private external fun wasiLibcWasiStrspn(p0: Int, p1: Int): Long

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcWasiStrspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiStrcspn")
private external fun wasiLibcWasiStrcspn(p0: Int, p1: Int): Long

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcWasiStrcspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiStrdup")
private external fun wasiLibcWasiStrdup(p0: Int): Int

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiStrdup(cs.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrndup")
private external fun wasiLibcWasiStrndup(p0: Int, p1: Long): Int

public actual fun strndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiStrndup(cs.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrpbrk")
private external fun wasiLibcWasiStrpbrk(p0: Int, p1: Int): Int

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiStrpbrk(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrstr")
private external fun wasiLibcWasiStrstr(p0: Int, p1: Int): Int

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiStrstr(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrcasecmp")
private external fun wasiLibcWasiStrcasecmp(p0: Int, p1: Int): Int

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasiLibcWasiStrcasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiStrncasecmp")
private external fun wasiLibcWasiStrncasecmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasiLibcWasiStrncasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiStrlen")
private external fun wasiLibcWasiStrlen(p0: Int): Long

public actual fun strlen(cs: ConstPtr): SizeT =
    wasiLibcWasiStrlen(cs.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiStrnlen")
private external fun wasiLibcWasiStrnlen(p0: Int, p1: Long): Long

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasiLibcWasiStrnlen(cs.rawAddress.toInt(), maxlen.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiStrerror")
private external fun wasiLibcWasiStrerror(p0: Int): Int

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasiLibcWasiStrerror(n.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrtok")
private external fun wasiLibcWasiStrtok(p0: Int, p1: Int): Int

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiStrtok(s.rawAddress.toInt(), t.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiStrxfrm")
private external fun wasiLibcWasiStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasiLibcWasiStrxfrm(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWasiMemchr")
private external fun wasiLibcWasiMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiMemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiMemcmp")
private external fun wasiLibcWasiMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcWasiMemcmp(cx.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiMemcpy")
private external fun wasiLibcWasiMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiMemcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiMemmove")
private external fun wasiLibcWasiMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiMemmove(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiMemset")
private external fun wasiLibcWasiMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiMemset(dest.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiFprintf")
private external fun wasiLibcWasiFprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWasiFprintf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPrintf")
private external fun wasiLibcWasiPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWasiPrintf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSnprintf")
private external fun wasiLibcWasiSnprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWasiSnprintf(s.rawAddress.toInt(), n.toLong(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSprintf")
private external fun wasiLibcWasiSprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWasiSprintf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFscanf")
private external fun wasiLibcWasiFscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWasiFscanf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiScanf")
private external fun wasiLibcWasiScanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWasiScanf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSscanf")
private external fun wasiLibcWasiSscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWasiSscanf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiGetcharUnlocked")
private external fun wasiLibcWasiGetcharUnlocked(): Int

public actual fun getcharUnlocked(): CInt =
    wasiLibcWasiGetcharUnlocked().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPutcharUnlocked")
private external fun wasiLibcWasiPutcharUnlocked(p0: Int): Int

public actual fun putcharUnlocked(c: CInt): CInt =
    wasiLibcWasiPutcharUnlocked(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiShutdown")
private external fun wasiLibcWasiShutdown(p0: Int, p1: Int): Int

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    wasiLibcWasiShutdown(socket.toInt(), how.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFstat")
private external fun wasiLibcWasiFstat(p0: Int, p1: Int): Int

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcWasiFstat(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiMkdir")
private external fun wasiLibcWasiMkdir(p0: Int, p1: Int): Int

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcWasiMkdir(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiStat")
private external fun wasiLibcWasiStat(p0: Int, p1: Int): Int

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcWasiStat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFdopen")
private external fun wasiLibcWasiFdopen(p0: Int, p1: Int): Int

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiFdopen(fd.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiFileno")
private external fun wasiLibcWasiFileno(p0: Int): Int

public actual fun fileno(stream: MutPtr): CInt =
    wasiLibcWasiFileno(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiOpen")
private external fun wasiLibcWasiOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcWasiOpen(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiCreat")
private external fun wasiLibcWasiCreat(p0: Int, p1: Int): Int

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcWasiCreat(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFcntl")
private external fun wasiLibcWasiFcntl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcWasiFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiOpendir")
private external fun wasiLibcWasiOpendir(p0: Int): Int

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiOpendir(dirname.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiFdopendir")
private external fun wasiLibcWasiFdopendir(p0: Int): Int

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(wasiLibcWasiFdopendir(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiReaddir")
private external fun wasiLibcWasiReaddir(p0: Int): Int

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiReaddir(dirp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiClosedir")
private external fun wasiLibcWasiClosedir(p0: Int): Int

public actual fun closedir(dirp: MutPtr): CInt =
    wasiLibcWasiClosedir(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiRewinddir")
private external fun wasiLibcWasiRewinddir(p0: Int)

public actual fun rewinddir(dirp: MutPtr) {
    wasiLibcWasiRewinddir(dirp.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiDirfd")
private external fun wasiLibcWasiDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcWasiDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSeekdir")
private external fun wasiLibcWasiSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcWasiSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcWasiTelldir")
private external fun wasiLibcWasiTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcWasiTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiOpenat")
private external fun wasiLibcWasiOpenat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcWasiOpenat(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFstatat")
private external fun wasiLibcWasiFstatat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasiLibcWasiFstatat(dirfd.toInt(), pathname.rawAddress.toInt(), buf.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiLinkat")
private external fun wasiLibcWasiLinkat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiLinkat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiMkdirat")
private external fun wasiLibcWasiMkdirat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcWasiMkdirat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiReadlinkat")
private external fun wasiLibcWasiReadlinkat(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    wasiLibcWasiReadlinkat(dirfd.toInt(), pathname.rawAddress.toInt(), buf.rawAddress.toInt(), bufsiz.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiRenameat")
private external fun wasiLibcWasiRenameat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasiLibcWasiRenameat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSymlinkat")
private external fun wasiLibcWasiSymlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasiLibcWasiSymlinkat(target.rawAddress.toInt(), newdirfd.toInt(), linkpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiUnlinkat")
private external fun wasiLibcWasiUnlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiUnlinkat(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiAccess")
private external fun wasiLibcWasiAccess(p0: Int, p1: Int): Int

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasiLibcWasiAccess(path.rawAddress.toInt(), amode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiClose")
private external fun wasiLibcWasiClose(p0: Int): Int

public actual fun close(fd: CInt): CInt =
    wasiLibcWasiClose(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFpathconf")
private external fun wasiLibcWasiFpathconf(p0: Int, p1: Int): Long

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasiLibcWasiFpathconf(filedes.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiGetopt")
private external fun wasiLibcWasiGetopt(p0: Int, p1: Int, p2: Int): Int

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasiLibcWasiGetopt(argc.toInt(), argv.rawAddress.toInt(), optstr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiIsatty")
private external fun wasiLibcWasiIsatty(p0: Int): Int

public actual fun isatty(fd: CInt): CInt =
    wasiLibcWasiIsatty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiLink")
private external fun wasiLibcWasiLink(p0: Int, p1: Int): Int

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasiLibcWasiLink(src.rawAddress.toInt(), dst.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiLseek")
private external fun wasiLibcWasiLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasiLibcWasiLseek(fd.toInt(), offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcWasiPathconf")
private external fun wasiLibcWasiPathconf(p0: Int, p1: Int): Long

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasiLibcWasiPathconf(path.rawAddress.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiRmdir")
private external fun wasiLibcWasiRmdir(p0: Int): Int

public actual fun rmdir(path: ConstPtr): CInt =
    wasiLibcWasiRmdir(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSleep")
private external fun wasiLibcWasiSleep(p0: Int): Int

public actual fun sleep(secs: CUint): CUint =
    wasiLibcWasiSleep(secs.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcWasiUnlink")
private external fun wasiLibcWasiUnlink(p0: Int): Int

public actual fun unlink(c: ConstPtr): CInt =
    wasiLibcWasiUnlink(c.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPread")
private external fun wasiLibcWasiPread(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    wasiLibcWasiPread(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiPwrite")
private external fun wasiLibcWasiPwrite(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    wasiLibcWasiPwrite(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiLstat")
private external fun wasiLibcWasiLstat(p0: Int, p1: Int): Int

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcWasiLstat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFsync")
private external fun wasiLibcWasiFsync(p0: Int): Int

public actual fun fsync(fd: CInt): CInt =
    wasiLibcWasiFsync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFdatasync")
private external fun wasiLibcWasiFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcWasiFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSymlink")
private external fun wasiLibcWasiSymlink(p0: Int, p1: Int): Int

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasiLibcWasiSymlink(path1.rawAddress.toInt(), path2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiTruncate")
private external fun wasiLibcWasiTruncate(p0: Int, p1: Long): Int

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    wasiLibcWasiTruncate(path.rawAddress.toInt(), length).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFtruncate")
private external fun wasiLibcWasiFtruncate(p0: Int, p1: Long): Int

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasiLibcWasiFtruncate(fd.toInt(), length).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiGetrusage")
private external fun wasiLibcWasiGetrusage(p0: Int, p1: Int): Int

public actual fun getrusage(resource: CInt, usage: MutPtr): CInt =
    wasiLibcWasiGetrusage(resource.toInt(), usage.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiGettimeofday")
private external fun wasiLibcWasiGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcWasiGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiTimes")
private external fun wasiLibcWasiTimes(p0: Int): Long

public actual fun times(buf: MutPtr): ClockT =
    wasiLibcWasiTimes(buf.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiStrerrorR")
private external fun wasiLibcWasiStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcWasiStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiUsleep")
private external fun wasiLibcWasiUsleep(p0: Int): Int

public actual fun usleep(secs: CUint): CInt =
    wasiLibcWasiUsleep(secs.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSend")
private external fun wasiLibcWasiSend(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasiLibcWasiSend(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiRecv")
private external fun wasiLibcWasiRecv(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    wasiLibcWasiRecv(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiPoll")
private external fun wasiLibcWasiPoll(p0: Int, p1: Long, p2: Int): Int

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasiLibcWasiPoll(fds.rawAddress.toInt(), nfds.toLong(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiSetlocale")
private external fun wasiLibcWasiSetlocale(p0: Int, p1: Int): Int

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiSetlocale(category.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiLocaleconv")
private external fun wasiLibcWasiLocaleconv(): Int

public actual fun localeconv(): MutPtr =
    MutPtr(wasiLibcWasiLocaleconv().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiReadlink")
private external fun wasiLibcWasiReadlink(p0: Int, p1: Int, p2: Long): Long

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    wasiLibcWasiReadlink(path.rawAddress.toInt(), buf.rawAddress.toInt(), bufsz.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiTimegm")
private external fun wasiLibcWasiTimegm(p0: Int): Long

public actual fun timegm(tm: MutPtr): TimeT =
    wasiLibcWasiTimegm(tm.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWasiSysconf")
private external fun wasiLibcWasiSysconf(p0: Int): Long

public actual fun sysconf(name: CInt): CLong =
    wasiLibcWasiSysconf(name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiIoctl")
private external fun wasiLibcWasiIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcWasiIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFseeko")
private external fun wasiLibcWasiFseeko(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasiLibcWasiFseeko(stream.rawAddress.toInt(), offset, whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFtello")
private external fun wasiLibcWasiFtello(p0: Int): Long

public actual fun ftello(stream: MutPtr): OffT =
    wasiLibcWasiFtello(stream.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcWasiPosixFallocate")
private external fun wasiLibcWasiPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcWasiPosixFallocate(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiStrcasestr")
private external fun wasiLibcWasiStrcasestr(p0: Int, p1: Int): Int

public actual fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiStrcasestr(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiGetline")
private external fun wasiLibcWasiGetline(p0: Int, p1: Int, p2: Int): Long

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    wasiLibcWasiGetline(lineptr.rawAddress.toInt(), n.rawAddress.toInt(), stream.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiFaccessat")
private external fun wasiLibcWasiFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcWasiFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWritev")
private external fun wasiLibcWasiWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcWasiWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiReadv")
private external fun wasiLibcWasiReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcWasiReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiPwritev")
private external fun wasiLibcWasiPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcWasiPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiPreadv")
private external fun wasiLibcWasiPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcWasiPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiPosixFadvise")
private external fun wasiLibcWasiPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcWasiPosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFutimens")
private external fun wasiLibcWasiFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcWasiFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiUtimensat")
private external fun wasiLibcWasiUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcWasiUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiGetentropy")
private external fun wasiLibcWasiGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcWasiGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiMemrchr")
private external fun wasiLibcWasiMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcWasiMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiAbs")
private external fun wasiLibcWasiAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcWasiAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiLabs")
private external fun wasiLibcWasiLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcWasiLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWasiDuplocale")
private external fun wasiLibcWasiDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcWasiDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiFreelocale")
private external fun wasiLibcWasiFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcWasiFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiNewlocale")
private external fun wasiLibcWasiNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcWasiNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiUselocale")
private external fun wasiLibcWasiUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcWasiUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiSchedYield")
private external fun wasiLibcWasiSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcWasiSchedYield().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiGetcwd")
private external fun wasiLibcWasiGetcwd(p0: Int, p1: Long): Int

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcWasiGetcwd(buf.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiChdir")
private external fun wasiLibcWasiChdir(p0: Int): Int

public actual fun chdir(dir: ConstPtr): CInt =
    wasiLibcWasiChdir(dir.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiNlLanginfo")
private external fun wasiLibcWasiNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcWasiNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiNlLanginfoL")
private external fun wasiLibcWasiNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr(wasiLibcWasiNlLanginfoL(item.toInt(), loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiSelect")
private external fun wasiLibcWasiSelect(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcWasiSelect(nfds.toInt(), readfds.rawAddress.toInt(), writefds.rawAddress.toInt(), errorfds.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcRegisterPreopenedFd")
private external fun wasiLibcWasiWasilibcRegisterPreopenedFd(p0: Int, p1: Int): Int

public actual fun wasilibcRegisterPreopenedFd(fd: CInt, path: ConstPtr): CInt =
    wasiLibcWasiWasilibcRegisterPreopenedFd(fd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcFdRenumber")
private external fun wasiLibcWasiWasilibcFdRenumber(p0: Int, p1: Int): Int

public actual fun wasilibcFdRenumber(fd: CInt, newfd: CInt): CInt =
    wasiLibcWasiWasilibcFdRenumber(fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcUnlinkat")
private external fun wasiLibcWasiWasilibcUnlinkat(p0: Int, p1: Int): Int

public actual fun wasilibcUnlinkat(fd: CInt, path: ConstPtr): CInt =
    wasiLibcWasiWasilibcUnlinkat(fd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcRmdirat")
private external fun wasiLibcWasiWasilibcRmdirat(p0: Int, p1: Int): Int

public actual fun wasilibcRmdirat(fd: CInt, path: ConstPtr): CInt =
    wasiLibcWasiWasilibcRmdirat(fd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcFindRelpath")
private external fun wasiLibcWasiWasilibcFindRelpath(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun wasilibcFindRelpath(path: ConstPtr, absPrefix: MutPtr, relativePath: MutPtr, relativePathLen: Usize): CInt =
    wasiLibcWasiWasilibcFindRelpath(path.rawAddress.toInt(), absPrefix.rawAddress.toInt(), relativePath.rawAddress.toInt(), relativePathLen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcTell")
private external fun wasiLibcWasiWasilibcTell(p0: Int): Long

public actual fun wasilibcTell(fd: CInt): OffT =
    wasiLibcWasiWasilibcTell(fd.toInt())

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdWasilibcUnlinkat")
private external fun wasiLibcWasiWasilibcNocwdWasilibcUnlinkat(p0: Int, p1: Int): Int

public actual fun wasilibcNocwdWasilibcUnlinkat(dirfd: CInt, path: ConstPtr): CInt =
    wasiLibcWasiWasilibcNocwdWasilibcUnlinkat(dirfd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdWasilibcRmdirat")
private external fun wasiLibcWasiWasilibcNocwdWasilibcRmdirat(p0: Int, p1: Int): Int

public actual fun wasilibcNocwdWasilibcRmdirat(dirfd: CInt, path: ConstPtr): CInt =
    wasiLibcWasiWasilibcNocwdWasilibcRmdirat(dirfd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdLinkat")
private external fun wasiLibcWasiWasilibcNocwdLinkat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun wasilibcNocwdLinkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcNocwdLinkat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdSymlinkat")
private external fun wasiLibcWasiWasilibcNocwdSymlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcNocwdSymlinkat(target: ConstPtr, dirfd: CInt, path: ConstPtr): CInt =
    wasiLibcWasiWasilibcNocwdSymlinkat(target.rawAddress.toInt(), dirfd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdReadlinkat")
private external fun wasiLibcWasiWasilibcNocwdReadlinkat(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun wasilibcNocwdReadlinkat(dirfd: CInt, path: ConstPtr, buf: MutPtr, bufsize: Usize): Isize =
    wasiLibcWasiWasilibcNocwdReadlinkat(dirfd.toInt(), path.rawAddress.toInt(), buf.rawAddress.toInt(), bufsize.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdFaccessat")
private external fun wasiLibcWasiWasilibcNocwdFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wasilibcNocwdFaccessat(dirfd: CInt, path: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcWasiWasilibcNocwdFaccessat(dirfd.toInt(), path.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdRenameat")
private external fun wasiLibcWasiWasilibcNocwdRenameat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wasilibcNocwdRenameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasiLibcWasiWasilibcNocwdRenameat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdOpenatNomode")
private external fun wasiLibcWasiWasilibcNocwdOpenatNomode(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcNocwdOpenatNomode(dirfd: CInt, path: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcNocwdOpenatNomode(dirfd.toInt(), path.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdFstatat")
private external fun wasiLibcWasiWasilibcNocwdFstatat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wasilibcNocwdFstatat(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcNocwdFstatat(dirfd.toInt(), path.rawAddress.toInt(), buf.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdMkdiratNomode")
private external fun wasiLibcWasiWasilibcNocwdMkdiratNomode(p0: Int, p1: Int): Int

public actual fun wasilibcNocwdMkdiratNomode(dirfd: CInt, path: ConstPtr): CInt =
    wasiLibcWasiWasilibcNocwdMkdiratNomode(dirfd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdUtimensat")
private external fun wasiLibcWasiWasilibcNocwdUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wasilibcNocwdUtimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcNocwdUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcNocwdOpendirat")
private external fun wasiLibcWasiWasilibcNocwdOpendirat(p0: Int, p1: Int): Int

public actual fun wasilibcNocwdOpendirat(dirfd: CInt, path: ConstPtr): MutPtr =
    MutPtr(wasiLibcWasiWasilibcNocwdOpendirat(dirfd.toInt(), path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcAccess")
private external fun wasiLibcWasiWasilibcAccess(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcAccess(pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcWasiWasilibcAccess(pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcStat")
private external fun wasiLibcWasiWasilibcStat(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcStat(pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcStat(pathname.rawAddress.toInt(), buf.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcUtimens")
private external fun wasiLibcWasiWasilibcUtimens(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcUtimens(pathname: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcUtimens(pathname.rawAddress.toInt(), times.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcLink")
private external fun wasiLibcWasiWasilibcLink(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcLink(oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcLink(oldpath.rawAddress.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcLinkOldat")
private external fun wasiLibcWasiWasilibcLinkOldat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wasilibcLinkOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcLinkOldat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcLinkNewat")
private external fun wasiLibcWasiWasilibcLinkNewat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wasilibcLinkNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcWasiWasilibcLinkNewat(oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcRenameOldat")
private external fun wasiLibcWasiWasilibcRenameOldat(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcRenameOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr): CInt =
    wasiLibcWasiWasilibcRenameOldat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiWasilibcRenameNewat")
private external fun wasiLibcWasiWasilibcRenameNewat(p0: Int, p1: Int, p2: Int): Int

public actual fun wasilibcRenameNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasiLibcWasiWasilibcRenameNewat(oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiArc4random")
private external fun wasiLibcWasiArc4random(): Int

public actual fun arc4random(): UInt =
    wasiLibcWasiArc4random().toUInt()

@kotlin.wasm.WasmImport("libc", "libcWasiArc4randomBuf")
private external fun wasiLibcWasiArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(a: MutPtr, b: SizeT) {
    wasiLibcWasiArc4randomBuf(a.rawAddress.toInt(), b.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcWasiArc4randomUniform")
private external fun wasiLibcWasiArc4randomUniform(p0: Int): Int

public actual fun arc4randomUniform(a: UInt): UInt =
    wasiLibcWasiArc4randomUniform(a.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcWasiErrnoLocation")
private external fun wasiLibcWasiErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcWasiErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiChmod")
private external fun wasiLibcWasiChmod(p0: Int, p1: Int): Int

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcWasiChmod(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiFchmod")
private external fun wasiLibcWasiFchmod(p0: Int, p1: Int): Int

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    wasiLibcWasiFchmod(fd.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiRealpath")
private external fun wasiLibcWasiRealpath(p0: Int, p1: Int): Int

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(wasiLibcWasiRealpath(pathname.rawAddress.toInt(), resolved.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadSelf")
private external fun wasiLibcWasiPthreadSelf(): Int

public actual fun pthreadSelf(): PthreadT =
    MutPtr(wasiLibcWasiPthreadSelf().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCreate")
private external fun wasiLibcWasiPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcWasiPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadEqual")
private external fun wasiLibcWasiPthreadEqual(p0: Int, p1: Int): Int

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasiLibcWasiPthreadEqual(t1.rawAddress.toInt(), t2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadJoin")
private external fun wasiLibcWasiPthreadJoin(p0: Int, p1: Int): Int

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasiLibcWasiPthreadJoin(native.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadAttrInit")
private external fun wasiLibcWasiPthreadAttrInit(p0: Int): Int

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasiLibcWasiPthreadAttrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadAttrDestroy")
private external fun wasiLibcWasiPthreadAttrDestroy(p0: Int): Int

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasiLibcWasiPthreadAttrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadAttrGetstacksize")
private external fun wasiLibcWasiPthreadAttrGetstacksize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasiLibcWasiPthreadAttrGetstacksize(attr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadAttrSetstacksize")
private external fun wasiLibcWasiPthreadAttrSetstacksize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasiLibcWasiPthreadAttrSetstacksize(attr.rawAddress.toInt(), stackSize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadAttrSetdetachstate")
private external fun wasiLibcWasiPthreadAttrSetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasiLibcWasiPthreadAttrSetdetachstate(attr.rawAddress.toInt(), state.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadDetach")
private external fun wasiLibcWasiPthreadDetach(p0: Int): Int

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasiLibcWasiPthreadDetach(thread.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadKeyCreate")
private external fun wasiLibcWasiPthreadKeyCreate(p0: Int, p1: Int): Int

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasiLibcWasiPthreadKeyCreate(key.rawAddress.toInt(), (dtor?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadKeyDelete")
private external fun wasiLibcWasiPthreadKeyDelete(p0: Int): Int

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasiLibcWasiPthreadKeyDelete(key.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadGetspecific")
private external fun wasiLibcWasiPthreadGetspecific(p0: Int): Int

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasiLibcWasiPthreadGetspecific(key.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadSetspecific")
private external fun wasiLibcWasiPthreadSetspecific(p0: Int, p1: Int): Int

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasiLibcWasiPthreadSetspecific(key.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexInit")
private external fun wasiLibcWasiPthreadMutexInit(p0: Int, p1: Int): Int

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasiLibcWasiPthreadMutexInit(lock.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexDestroy")
private external fun wasiLibcWasiPthreadMutexDestroy(p0: Int): Int

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasiLibcWasiPthreadMutexDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexLock")
private external fun wasiLibcWasiPthreadMutexLock(p0: Int): Int

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadMutexLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexTrylock")
private external fun wasiLibcWasiPthreadMutexTrylock(p0: Int): Int

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadMutexTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexUnlock")
private external fun wasiLibcWasiPthreadMutexUnlock(p0: Int): Int

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadMutexUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexattrInit")
private external fun wasiLibcWasiPthreadMutexattrInit(p0: Int): Int

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasiLibcWasiPthreadMutexattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexattrDestroy")
private external fun wasiLibcWasiPthreadMutexattrDestroy(p0: Int): Int

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasiLibcWasiPthreadMutexattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadMutexattrSettype")
private external fun wasiLibcWasiPthreadMutexattrSettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasiLibcWasiPthreadMutexattrSettype(attr.rawAddress.toInt(), type.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondInit")
private external fun wasiLibcWasiPthreadCondInit(p0: Int, p1: Int): Int

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasiLibcWasiPthreadCondInit(cond.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondWait")
private external fun wasiLibcWasiPthreadCondWait(p0: Int, p1: Int): Int

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasiLibcWasiPthreadCondWait(cond.rawAddress.toInt(), lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondTimedwait")
private external fun wasiLibcWasiPthreadCondTimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcWasiPthreadCondTimedwait(cond.rawAddress.toInt(), lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondSignal")
private external fun wasiLibcWasiPthreadCondSignal(p0: Int): Int

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasiLibcWasiPthreadCondSignal(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondBroadcast")
private external fun wasiLibcWasiPthreadCondBroadcast(p0: Int): Int

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasiLibcWasiPthreadCondBroadcast(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondDestroy")
private external fun wasiLibcWasiPthreadCondDestroy(p0: Int): Int

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasiLibcWasiPthreadCondDestroy(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondattrInit")
private external fun wasiLibcWasiPthreadCondattrInit(p0: Int): Int

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasiLibcWasiPthreadCondattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadCondattrDestroy")
private external fun wasiLibcWasiPthreadCondattrDestroy(p0: Int): Int

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasiLibcWasiPthreadCondattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockInit")
private external fun wasiLibcWasiPthreadRwlockInit(p0: Int, p1: Int): Int

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasiLibcWasiPthreadRwlockInit(lock.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockDestroy")
private external fun wasiLibcWasiPthreadRwlockDestroy(p0: Int): Int

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockRdlock")
private external fun wasiLibcWasiPthreadRwlockRdlock(p0: Int): Int

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockRdlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockTryrdlock")
private external fun wasiLibcWasiPthreadRwlockTryrdlock(p0: Int): Int

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockTryrdlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockWrlock")
private external fun wasiLibcWasiPthreadRwlockWrlock(p0: Int): Int

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockWrlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockTrywrlock")
private external fun wasiLibcWasiPthreadRwlockTrywrlock(p0: Int): Int

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockTrywrlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockUnlock")
private external fun wasiLibcWasiPthreadRwlockUnlock(p0: Int): Int

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockattrInit")
private external fun wasiLibcWasiPthreadRwlockattrInit(p0: Int): Int

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiPthreadRwlockattrDestroy")
private external fun wasiLibcWasiPthreadRwlockattrDestroy(p0: Int): Int

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasiLibcWasiPthreadRwlockattrDestroy(attr.rawAddress.toInt()).toCInt()
