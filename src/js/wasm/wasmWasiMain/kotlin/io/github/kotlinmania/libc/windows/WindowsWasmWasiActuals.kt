@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.windows

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcWindowsPrintf")
private external fun wasiLibcWindowsPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWindowsPrintf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFprintf")
private external fun wasiLibcWindowsFprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcWindowsFprintf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsalnum")
private external fun wasiLibcWindowsIsalnum(p0: Int): Int

public actual fun isalnum(c: CInt): CInt =
    wasiLibcWindowsIsalnum(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsalpha")
private external fun wasiLibcWindowsIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcWindowsIsalpha(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIscntrl")
private external fun wasiLibcWindowsIscntrl(p0: Int): Int

public actual fun iscntrl(c: CInt): CInt =
    wasiLibcWindowsIscntrl(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsdigit")
private external fun wasiLibcWindowsIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcWindowsIsdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsgraph")
private external fun wasiLibcWindowsIsgraph(p0: Int): Int

public actual fun isgraph(c: CInt): CInt =
    wasiLibcWindowsIsgraph(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIslower")
private external fun wasiLibcWindowsIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcWindowsIslower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsprint")
private external fun wasiLibcWindowsIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcWindowsIsprint(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIspunct")
private external fun wasiLibcWindowsIspunct(p0: Int): Int

public actual fun ispunct(c: CInt): CInt =
    wasiLibcWindowsIspunct(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsspace")
private external fun wasiLibcWindowsIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcWindowsIsspace(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsupper")
private external fun wasiLibcWindowsIsupper(p0: Int): Int

public actual fun isupper(c: CInt): CInt =
    wasiLibcWindowsIsupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsxdigit")
private external fun wasiLibcWindowsIsxdigit(p0: Int): Int

public actual fun isxdigit(c: CInt): CInt =
    wasiLibcWindowsIsxdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsblank")
private external fun wasiLibcWindowsIsblank(p0: Int): Int

public actual fun isblank(c: CInt): CInt =
    wasiLibcWindowsIsblank(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsTolower")
private external fun wasiLibcWindowsTolower(p0: Int): Int

public actual fun tolower(c: CInt): CInt =
    wasiLibcWindowsTolower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsToupper")
private external fun wasiLibcWindowsToupper(p0: Int): Int

public actual fun toupper(c: CInt): CInt =
    wasiLibcWindowsToupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsQsort")
private external fun wasiLibcWindowsQsort(p0: Int, p1: Long, p2: Long, p3: Int)

public actual fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?) {
    wasiLibcWindowsQsort(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsQsortS")
private external fun wasiLibcWindowsQsortS(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortS(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasiLibcWindowsQsortS(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsFopen")
private external fun wasiLibcWindowsFopen(p0: Int, p1: Int): Int

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsFopen(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsFreopen")
private external fun wasiLibcWindowsFreopen(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasiLibcWindowsFreopen(filename.rawAddress.toInt(), mode.rawAddress.toInt(), file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsFflush")
private external fun wasiLibcWindowsFflush(p0: Int): Int

public actual fun fflush(file: MutPtr): CInt =
    wasiLibcWindowsFflush(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFclose")
private external fun wasiLibcWindowsFclose(p0: Int): Int

public actual fun fclose(file: MutPtr): CInt =
    wasiLibcWindowsFclose(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsRemove")
private external fun wasiLibcWindowsRemove(p0: Int): Int

public actual fun remove(filename: ConstPtr): CInt =
    wasiLibcWindowsRemove(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsRename")
private external fun wasiLibcWindowsRename(p0: Int, p1: Int): Int

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasiLibcWindowsRename(oldname.rawAddress.toInt(), newname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsTmpfile")
private external fun wasiLibcWindowsTmpfile(): Int

public actual fun tmpfile(): MutPtr =
    MutPtr(wasiLibcWindowsTmpfile().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsSetvbuf")
private external fun wasiLibcWindowsSetvbuf(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasiLibcWindowsSetvbuf(stream.rawAddress.toInt(), buffer.rawAddress.toInt(), mode.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsSetbuf")
private external fun wasiLibcWindowsSetbuf(p0: Int, p1: Int)

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasiLibcWindowsSetbuf(stream.rawAddress.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsGetchar")
private external fun wasiLibcWindowsGetchar(): Int

public actual fun getchar(): CInt =
    wasiLibcWindowsGetchar().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsPutchar")
private external fun wasiLibcWindowsPutchar(p0: Int): Int

public actual fun putchar(c: CInt): CInt =
    wasiLibcWindowsPutchar(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFgetc")
private external fun wasiLibcWindowsFgetc(p0: Int): Int

public actual fun fgetc(stream: MutPtr): CInt =
    wasiLibcWindowsFgetc(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFgets")
private external fun wasiLibcWindowsFgets(p0: Int, p1: Int, p2: Int): Int

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcWindowsFgets(buf.rawAddress.toInt(), n.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsFputc")
private external fun wasiLibcWindowsFputc(p0: Int, p1: Int): Int

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasiLibcWindowsFputc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFputs")
private external fun wasiLibcWindowsFputs(p0: Int, p1: Int): Int

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasiLibcWindowsFputs(s.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsPuts")
private external fun wasiLibcWindowsPuts(p0: Int): Int

public actual fun puts(s: ConstPtr): CInt =
    wasiLibcWindowsPuts(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsUngetc")
private external fun wasiLibcWindowsUngetc(p0: Int, p1: Int): Int

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasiLibcWindowsUngetc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFread")
private external fun wasiLibcWindowsFread(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcWindowsFread(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsFwrite")
private external fun wasiLibcWindowsFwrite(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcWindowsFwrite(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsFseek")
private external fun wasiLibcWindowsFseek(p0: Int, p1: Long, p2: Int): Int

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasiLibcWindowsFseek(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFtell")
private external fun wasiLibcWindowsFtell(p0: Int): Long

public actual fun ftell(stream: MutPtr): CLong =
    wasiLibcWindowsFtell(stream.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWindowsRewind")
private external fun wasiLibcWindowsRewind(p0: Int)

public actual fun rewind(stream: MutPtr) {
    wasiLibcWindowsRewind(stream.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsFgetpos")
private external fun wasiLibcWindowsFgetpos(p0: Int, p1: Int): Int

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasiLibcWindowsFgetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFsetpos")
private external fun wasiLibcWindowsFsetpos(p0: Int, p1: Int): Int

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasiLibcWindowsFsetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFeof")
private external fun wasiLibcWindowsFeof(p0: Int): Int

public actual fun feof(stream: MutPtr): CInt =
    wasiLibcWindowsFeof(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFerror")
private external fun wasiLibcWindowsFerror(p0: Int): Int

public actual fun ferror(stream: MutPtr): CInt =
    wasiLibcWindowsFerror(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsPerror")
private external fun wasiLibcWindowsPerror(p0: Int)

public actual fun perror(s: ConstPtr) {
    wasiLibcWindowsPerror(s.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsAtof")
private external fun wasiLibcWindowsAtof(p0: Int): Double

public actual fun atof(s: ConstPtr): CDouble =
    wasiLibcWindowsAtof(s.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcWindowsAtoi")
private external fun wasiLibcWindowsAtoi(p0: Int): Int

public actual fun atoi(s: ConstPtr): CInt =
    wasiLibcWindowsAtoi(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsAtol")
private external fun wasiLibcWindowsAtol(p0: Int): Long

public actual fun atol(s: ConstPtr): CLong =
    wasiLibcWindowsAtol(s.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWindowsAtoll")
private external fun wasiLibcWindowsAtoll(p0: Int): Long

public actual fun atoll(s: ConstPtr): CLonglong =
    wasiLibcWindowsAtoll(s.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrtod")
private external fun wasiLibcWindowsStrtod(p0: Int, p1: Int): Double

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasiLibcWindowsStrtod(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrtof")
private external fun wasiLibcWindowsStrtof(p0: Int, p1: Int): Float

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasiLibcWindowsStrtof(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrtol")
private external fun wasiLibcWindowsStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasiLibcWindowsStrtol(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrtoll")
private external fun wasiLibcWindowsStrtoll(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasiLibcWindowsStrtoll(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrtoul")
private external fun wasiLibcWindowsStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasiLibcWindowsStrtoul(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrtoull")
private external fun wasiLibcWindowsStrtoull(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasiLibcWindowsStrtoull(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcWindowsCalloc")
private external fun wasiLibcWindowsCalloc(p0: Long, p1: Long): Int

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsCalloc(nobj.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsMalloc")
private external fun wasiLibcWindowsMalloc(p0: Long): Int

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsMalloc(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsMsize")
private external fun wasiLibcWindowsMsize(p0: Int): Long

public actual fun msize(p: MutPtr): SizeT =
    wasiLibcWindowsMsize(p.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsRealloc")
private external fun wasiLibcWindowsRealloc(p0: Int, p1: Long): Int

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsRealloc(p.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsFree")
private external fun wasiLibcWindowsFree(p0: Int)

public actual fun free(p: MutPtr) {
    wasiLibcWindowsFree(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsAbort")
private external fun wasiLibcWindowsAbort()

public actual fun abort(): Nothing {
    wasiLibcWindowsAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcWindowsExit")
private external fun wasiLibcWindowsExit(p0: Int)

public actual fun exit(status: CInt): Nothing {
    wasiLibcWindowsExit(status.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcWindowsAtexit")
private external fun wasiLibcWindowsAtexit(p0: Int): Int

public actual fun atexit(cb: CFnPtr): CInt =
    wasiLibcWindowsAtexit(cb.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsSystem")
private external fun wasiLibcWindowsSystem(p0: Int): Int

public actual fun system(s: ConstPtr): CInt =
    wasiLibcWindowsSystem(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetenv")
private external fun wasiLibcWindowsGetenv(p0: Int): Int

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsGetenv(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrcpy")
private external fun wasiLibcWindowsStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsStrcpy(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrncpy")
private external fun wasiLibcWindowsStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsStrncpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrcat")
private external fun wasiLibcWindowsStrcat(p0: Int, p1: Int): Int

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsStrcat(s.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrncat")
private external fun wasiLibcWindowsStrncat(p0: Int, p1: Int, p2: Long): Int

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsStrncat(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrcmp")
private external fun wasiLibcWindowsStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcWindowsStrcmp(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrncmp")
private external fun wasiLibcWindowsStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcWindowsStrncmp(cs.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrcoll")
private external fun wasiLibcWindowsStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcWindowsStrcoll(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrchr")
private external fun wasiLibcWindowsStrchr(p0: Int, p1: Int): Int

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcWindowsStrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrrchr")
private external fun wasiLibcWindowsStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcWindowsStrrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrspn")
private external fun wasiLibcWindowsStrspn(p0: Int, p1: Int): Long

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcWindowsStrspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrcspn")
private external fun wasiLibcWindowsStrcspn(p0: Int, p1: Int): Long

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcWindowsStrcspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrdup")
private external fun wasiLibcWindowsStrdup(p0: Int): Int

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsStrdup(cs.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrpbrk")
private external fun wasiLibcWindowsStrpbrk(p0: Int, p1: Int): Int

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsStrpbrk(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrstr")
private external fun wasiLibcWindowsStrstr(p0: Int, p1: Int): Int

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsStrstr(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrlen")
private external fun wasiLibcWindowsStrlen(p0: Int): Long

public actual fun strlen(cs: ConstPtr): SizeT =
    wasiLibcWindowsStrlen(cs.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrnlen")
private external fun wasiLibcWindowsStrnlen(p0: Int, p1: Long): Long

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasiLibcWindowsStrnlen(cs.rawAddress.toInt(), maxlen.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsStrerror")
private external fun wasiLibcWindowsStrerror(p0: Int): Int

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasiLibcWindowsStrerror(n.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrtok")
private external fun wasiLibcWindowsStrtok(p0: Int, p1: Int): Int

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsStrtok(s.rawAddress.toInt(), t.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsStrxfrm")
private external fun wasiLibcWindowsStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasiLibcWindowsStrxfrm(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWcslen")
private external fun wasiLibcWindowsWcslen(p0: Int): Long

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasiLibcWindowsWcslen(buf.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWcsnlen")
private external fun wasiLibcWindowsWcsnlen(p0: Int, p1: Long): Long

public actual fun wcsnlen(str: ConstPtr, numberOfElements: SizeT): SizeT =
    wasiLibcWindowsWcsnlen(str.rawAddress.toInt(), numberOfElements.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWcstombs")
private external fun wasiLibcWindowsWcstombs(p0: Int, p1: Int, p2: Long): Long

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasiLibcWindowsWcstombs(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsMemchr")
private external fun wasiLibcWindowsMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsMemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsMemcmp")
private external fun wasiLibcWindowsMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcWindowsMemcmp(cx.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsMemcpy")
private external fun wasiLibcWindowsMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsMemcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsMemmove")
private external fun wasiLibcWindowsMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsMemmove(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsMemset")
private external fun wasiLibcWindowsMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsMemset(dest.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsAbs")
private external fun wasiLibcWindowsAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcWindowsAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsLabs")
private external fun wasiLibcWindowsLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcWindowsLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWindowsRand")
private external fun wasiLibcWindowsRand(): Int

public actual fun rand(): CInt =
    wasiLibcWindowsRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsSrand")
private external fun wasiLibcWindowsSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcWindowsSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsSignal")
private external fun wasiLibcWindowsSignal(p0: Int, p1: Long): Long

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasiLibcWindowsSignal(signum.toInt(), handler.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsRaise")
private external fun wasiLibcWindowsRaise(p0: Int): Int

public actual fun raise(signum: CInt): CInt =
    wasiLibcWindowsRaise(signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsClock")
private external fun wasiLibcWindowsClock(): Int

public actual fun clock(): ClockT =
    wasiLibcWindowsClock()

@kotlin.wasm.WasmImport("libc", "libcWindowsCtime")
private external fun wasiLibcWindowsCtime(p0: Int): Int

public actual fun ctime(sourceTime: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsCtime(sourceTime.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsDifftime")
private external fun wasiLibcWindowsDifftime(p0: Long, p1: Long): Double

public actual fun difftime(timeEnd: TimeT, timeStart: TimeT): CDouble =
    wasiLibcWindowsDifftime(timeEnd, timeStart).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcWindowsGmtimeS")
private external fun wasiLibcWindowsGmtimeS(p0: Int, p1: Int): Int

public actual fun gmtimeS(destTime: MutPtr, srcTime: ConstPtr): CInt =
    wasiLibcWindowsGmtimeS(destTime.rawAddress.toInt(), srcTime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetDaylight")
private external fun wasiLibcWindowsGetDaylight(p0: Int): Int

public actual fun getDaylight(hours: MutPtr): ErrnoT =
    wasiLibcWindowsGetDaylight(hours.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetDstbias")
private external fun wasiLibcWindowsGetDstbias(p0: Int): Int

public actual fun getDstbias(seconds: MutPtr): ErrnoT =
    wasiLibcWindowsGetDstbias(seconds.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetTimezone")
private external fun wasiLibcWindowsGetTimezone(p0: Int): Int

public actual fun getTimezone(seconds: MutPtr): ErrnoT =
    wasiLibcWindowsGetTimezone(seconds.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetTzname")
private external fun wasiLibcWindowsGetTzname(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getTzname(pReturnValue: MutPtr, timeZoneName: MutPtr, sizeInBytes: SizeT, index: CInt): ErrnoT =
    wasiLibcWindowsGetTzname(pReturnValue.rawAddress.toInt(), timeZoneName.rawAddress.toInt(), sizeInBytes.toLong(), index.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsLocaltimeS")
private external fun wasiLibcWindowsLocaltimeS(p0: Int, p1: Int): Int

public actual fun localtimeS(tmDest: MutPtr, sourceTime: ConstPtr): ErrnoT =
    wasiLibcWindowsLocaltimeS(tmDest.rawAddress.toInt(), sourceTime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsTime")
private external fun wasiLibcWindowsTime(p0: Int): Long

public actual fun time(destTime: MutPtr): TimeT =
    wasiLibcWindowsTime(destTime.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcWindowsTzset")
private external fun wasiLibcWindowsTzset()

public actual fun tzset() {
    wasiLibcWindowsTzset()
}

@kotlin.wasm.WasmImport("libc", "libcWindowsChmod")
private external fun wasiLibcWindowsChmod(p0: Int, p1: Int): Int

public actual fun chmod(path: ConstPtr, mode: CInt): CInt =
    wasiLibcWindowsChmod(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWchmod")
private external fun wasiLibcWindowsWchmod(p0: Int, p1: Int): Int

public actual fun wchmod(path: ConstPtr, mode: CInt): CInt =
    wasiLibcWindowsWchmod(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsMkdir")
private external fun wasiLibcWindowsMkdir(p0: Int): Int

public actual fun mkdir(path: ConstPtr): CInt =
    wasiLibcWindowsMkdir(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWrmdir")
private external fun wasiLibcWindowsWrmdir(p0: Int): Int

public actual fun wrmdir(path: ConstPtr): CInt =
    wasiLibcWindowsWrmdir(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFstat")
private external fun wasiLibcWindowsFstat(p0: Int, p1: Int): Int

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcWindowsFstat(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsStat")
private external fun wasiLibcWindowsStat(p0: Int, p1: Int): Int

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcWindowsStat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWstat")
private external fun wasiLibcWindowsWstat(p0: Int, p1: Int): Int

public actual fun wstat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcWindowsWstat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWutime")
private external fun wasiLibcWindowsWutime(p0: Int, p1: Int): Int

public actual fun wutime(file: ConstPtr, buf: MutPtr): CInt =
    wasiLibcWindowsWutime(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsPopen")
private external fun wasiLibcWindowsPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsPclose")
private external fun wasiLibcWindowsPclose(p0: Int): Int

public actual fun pclose(stream: MutPtr): CInt =
    wasiLibcWindowsPclose(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsFdopen")
private external fun wasiLibcWindowsFdopen(p0: Int, p1: Int): Int

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsFdopen(fd.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsFileno")
private external fun wasiLibcWindowsFileno(p0: Int): Int

public actual fun fileno(stream: MutPtr): CInt =
    wasiLibcWindowsFileno(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsOpen")
private external fun wasiLibcWindowsOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcWindowsOpen(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWopen")
private external fun wasiLibcWindowsWopen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun wopen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcWindowsWopen(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsCreat")
private external fun wasiLibcWindowsCreat(p0: Int, p1: Int): Int

public actual fun creat(path: ConstPtr, mode: CInt): CInt =
    wasiLibcWindowsCreat(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsAccess")
private external fun wasiLibcWindowsAccess(p0: Int, p1: Int): Int

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasiLibcWindowsAccess(path.rawAddress.toInt(), amode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsChdir")
private external fun wasiLibcWindowsChdir(p0: Int): Int

public actual fun chdir(dir: ConstPtr): CInt =
    wasiLibcWindowsChdir(dir.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsClose")
private external fun wasiLibcWindowsClose(p0: Int): Int

public actual fun close(fd: CInt): CInt =
    wasiLibcWindowsClose(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsDup")
private external fun wasiLibcWindowsDup(p0: Int): Int

public actual fun dup(fd: CInt): CInt =
    wasiLibcWindowsDup(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsDup2")
private external fun wasiLibcWindowsDup2(p0: Int, p1: Int): Int

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasiLibcWindowsDup2(src.toInt(), dst.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsExecl")
private external fun wasiLibcWindowsExecl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsExecl(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexecl")
private external fun wasiLibcWindowsWexecl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun wexecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsWexecl(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsExecle")
private external fun wasiLibcWindowsExecle(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsExecle(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexecle")
private external fun wasiLibcWindowsWexecle(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun wexecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsWexecle(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsExeclp")
private external fun wasiLibcWindowsExeclp(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun execlp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsExeclp(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexeclp")
private external fun wasiLibcWindowsWexeclp(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun wexeclp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsWexeclp(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsExeclpe")
private external fun wasiLibcWindowsExeclpe(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun execlpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsExeclpe(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexeclpe")
private external fun wasiLibcWindowsWexeclpe(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Long

public actual fun wexeclpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    wasiLibcWindowsWexeclpe(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsExecv")
private external fun wasiLibcWindowsExecv(p0: Int, p1: Int): Long

public actual fun execv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    wasiLibcWindowsExecv(prog.rawAddress.toInt(), argv.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsExecve")
private external fun wasiLibcWindowsExecve(p0: Int, p1: Int, p2: Int): Int

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcWindowsExecve(prog.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsExecvp")
private external fun wasiLibcWindowsExecvp(p0: Int, p1: Int): Int

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    wasiLibcWindowsExecvp(c.rawAddress.toInt(), argv.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsExecvpe")
private external fun wasiLibcWindowsExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcWindowsExecvpe(c.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexecv")
private external fun wasiLibcWindowsWexecv(p0: Int, p1: Int): Long

public actual fun wexecv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    wasiLibcWindowsWexecv(prog.rawAddress.toInt(), argv.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexecve")
private external fun wasiLibcWindowsWexecve(p0: Int, p1: Int, p2: Int): Long

public actual fun wexecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    wasiLibcWindowsWexecve(prog.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexecvp")
private external fun wasiLibcWindowsWexecvp(p0: Int, p1: Int): Long

public actual fun wexecvp(c: ConstPtr, argv: ConstPtr): IntptrT =
    wasiLibcWindowsWexecvp(c.rawAddress.toInt(), argv.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsWexecvpe")
private external fun wasiLibcWindowsWexecvpe(p0: Int, p1: Int, p2: Int): Long

public actual fun wexecvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    wasiLibcWindowsWexecvpe(c.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetcwd")
private external fun wasiLibcWindowsGetcwd(p0: Int, p1: Int): Int

public actual fun getcwd(buf: MutPtr, size: CInt): MutPtr =
    MutPtr(wasiLibcWindowsGetcwd(buf.rawAddress.toInt(), size.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsGetpid")
private external fun wasiLibcWindowsGetpid(): Int

public actual fun getpid(): CInt =
    wasiLibcWindowsGetpid().toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsIsatty")
private external fun wasiLibcWindowsIsatty(p0: Int): Int

public actual fun isatty(fd: CInt): CInt =
    wasiLibcWindowsIsatty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsLseek")
private external fun wasiLibcWindowsLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(fd: CInt, offset: CLong, origin: CInt): CLong =
    wasiLibcWindowsLseek(fd.toInt(), offset.toLong(), origin.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcWindowsLseek64")
private external fun wasiLibcWindowsLseek64(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek64(fd: CInt, offset: CLonglong, origin: CInt): CLonglong =
    wasiLibcWindowsLseek64(fd.toInt(), offset.toLong(), origin.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcWindowsPipe")
private external fun wasiLibcWindowsPipe(p0: Int, p1: Int, p2: Int): Int

public actual fun pipe(fds: MutPtr, psize: CUint, textmode: CInt): CInt =
    wasiLibcWindowsPipe(fds.rawAddress.toInt(), psize.toInt(), textmode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsRead")
private external fun wasiLibcWindowsRead(p0: Int, p1: Int, p2: Int): Int

public actual fun read(fd: CInt, buf: MutPtr, count: CUint): CInt =
    wasiLibcWindowsRead(fd.toInt(), buf.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsRmdir")
private external fun wasiLibcWindowsRmdir(p0: Int): Int

public actual fun rmdir(path: ConstPtr): CInt =
    wasiLibcWindowsRmdir(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsUnlink")
private external fun wasiLibcWindowsUnlink(p0: Int): Int

public actual fun unlink(c: ConstPtr): CInt =
    wasiLibcWindowsUnlink(c.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWrite")
private external fun wasiLibcWindowsWrite(p0: Int, p1: Int, p2: Int): Int

public actual fun write(fd: CInt, buf: ConstPtr, count: CUint): CInt =
    wasiLibcWindowsWrite(fd.toInt(), buf.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsCommit")
private external fun wasiLibcWindowsCommit(p0: Int): Int

public actual fun commit(fd: CInt): CInt =
    wasiLibcWindowsCommit(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetOsfhandle")
private external fun wasiLibcWindowsGetOsfhandle(p0: Int): Long

public actual fun getOsfhandle(fd: CInt): IntptrT =
    wasiLibcWindowsGetOsfhandle(fd.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsOpenOsfhandle")
private external fun wasiLibcWindowsOpenOsfhandle(p0: Long, p1: Int): Int

public actual fun openOsfhandle(osfhandle: IntptrT, flags: CInt): CInt =
    wasiLibcWindowsOpenOsfhandle(osfhandle.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsSetlocale")
private external fun wasiLibcWindowsSetlocale(p0: Int, p1: Int): Int

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsSetlocale(category.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsWsetlocale")
private external fun wasiLibcWindowsWsetlocale(p0: Int, p1: Int): Int

public actual fun wsetlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasiLibcWindowsWsetlocale(category.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsAlignedMalloc")
private external fun wasiLibcWindowsAlignedMalloc(p0: Long, p1: Long): Int

public actual fun alignedMalloc(size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsAlignedMalloc(size.toLong(), alignment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsAlignedFree")
private external fun wasiLibcWindowsAlignedFree(p0: Int)

public actual fun alignedFree(ptr: MutPtr) {
    wasiLibcWindowsAlignedFree(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWindowsAlignedRealloc")
private external fun wasiLibcWindowsAlignedRealloc(p0: Int, p1: Long, p2: Long): Int

public actual fun alignedRealloc(memblock: MutPtr, size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(wasiLibcWindowsAlignedRealloc(memblock.rawAddress.toInt(), size.toLong(), alignment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcWindowsPutenv")
private external fun wasiLibcWindowsPutenv(p0: Int): Int

public actual fun putenv(envstring: ConstPtr): CInt =
    wasiLibcWindowsPutenv(envstring.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWputenv")
private external fun wasiLibcWindowsWputenv(p0: Int): Int

public actual fun wputenv(envstring: ConstPtr): CInt =
    wasiLibcWindowsWputenv(envstring.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsPutenvS")
private external fun wasiLibcWindowsPutenvS(p0: Int, p1: Int): Int

public actual fun putenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    wasiLibcWindowsPutenvS(envstring.rawAddress.toInt(), valueString.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsWputenvS")
private external fun wasiLibcWindowsWputenvS(p0: Int, p1: Int): Int

public actual fun wputenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    wasiLibcWindowsWputenvS(envstring.rawAddress.toInt(), valueString.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsListen")
private external fun wasiLibcWindowsListen(p0: Long, p1: Int): Int

public actual fun listen(s: Socket, backlog: CInt): CInt =
    wasiLibcWindowsListen(s.toLong(), backlog.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsAccept")
private external fun wasiLibcWindowsAccept(p0: Long, p1: Int, p2: Int): Long

public actual fun accept(s: Socket, addr: MutPtr, addrlen: MutPtr): Socket =
    wasiLibcWindowsAccept(s.toLong(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcWindowsBind")
private external fun wasiLibcWindowsBind(p0: Long, p1: Int, p2: Int): Int

public actual fun bind(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    wasiLibcWindowsBind(s.toLong(), name.rawAddress.toInt(), namelen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsConnect")
private external fun wasiLibcWindowsConnect(p0: Long, p1: Int, p2: Int): Int

public actual fun connect(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    wasiLibcWindowsConnect(s.toLong(), name.rawAddress.toInt(), namelen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetpeername")
private external fun wasiLibcWindowsGetpeername(p0: Long, p1: Int, p2: Int): Int

public actual fun getpeername(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    wasiLibcWindowsGetpeername(s.toLong(), name.rawAddress.toInt(), nameln.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetsockname")
private external fun wasiLibcWindowsGetsockname(p0: Long, p1: Int, p2: Int): Int

public actual fun getsockname(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    wasiLibcWindowsGetsockname(s.toLong(), name.rawAddress.toInt(), nameln.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsGetsockopt")
private external fun wasiLibcWindowsGetsockopt(p0: Long, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getsockopt(s: Socket, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasiLibcWindowsGetsockopt(s.toLong(), level.toInt(), optname.toInt(), optval.rawAddress.toInt(), optlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsRecvfrom")
private external fun wasiLibcWindowsRecvfrom(p0: Long, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun recvfrom(s: Socket, buf: MutPtr, len: CInt, flags: CInt, from: MutPtr, fromlen: MutPtr): CInt =
    wasiLibcWindowsRecvfrom(s.toLong(), buf.rawAddress.toInt(), len.toInt(), flags.toInt(), from.rawAddress.toInt(), fromlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsSendto")
private external fun wasiLibcWindowsSendto(p0: Long, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sendto(s: Socket, buf: ConstPtr, len: CInt, flags: CInt, to: ConstPtr, tolen: CInt): CInt =
    wasiLibcWindowsSendto(s.toLong(), buf.rawAddress.toInt(), len.toInt(), flags.toInt(), to.rawAddress.toInt(), tolen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsSetsockopt")
private external fun wasiLibcWindowsSetsockopt(p0: Long, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun setsockopt(s: Socket, level: CInt, optname: CInt, optval: ConstPtr, optlen: CInt): CInt =
    wasiLibcWindowsSetsockopt(s.toLong(), level.toInt(), optname.toInt(), optval.rawAddress.toInt(), optlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWindowsSocket")
private external fun wasiLibcWindowsSocket(p0: Int, p1: Int, p2: Int): Long

public actual fun socket(af: CInt, socketType: CInt, protocol: CInt): Socket =
    wasiLibcWindowsSocket(af.toInt(), socketType.toInt(), protocol.toInt()).toULong().toUsize()
