@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.fuchsia

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.fuchsia.aarch64.WcharT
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
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsalnum")
private external fun wasiLibcFuchsiaIsalnum(p0: Int): Int

public actual fun isalnum(c: CInt): CInt =
    wasiLibcFuchsiaIsalnum(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsalpha")
private external fun wasiLibcFuchsiaIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcFuchsiaIsalpha(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIscntrl")
private external fun wasiLibcFuchsiaIscntrl(p0: Int): Int

public actual fun iscntrl(c: CInt): CInt =
    wasiLibcFuchsiaIscntrl(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsdigit")
private external fun wasiLibcFuchsiaIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcFuchsiaIsdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsgraph")
private external fun wasiLibcFuchsiaIsgraph(p0: Int): Int

public actual fun isgraph(c: CInt): CInt =
    wasiLibcFuchsiaIsgraph(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIslower")
private external fun wasiLibcFuchsiaIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcFuchsiaIslower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsprint")
private external fun wasiLibcFuchsiaIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcFuchsiaIsprint(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIspunct")
private external fun wasiLibcFuchsiaIspunct(p0: Int): Int

public actual fun ispunct(c: CInt): CInt =
    wasiLibcFuchsiaIspunct(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsspace")
private external fun wasiLibcFuchsiaIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcFuchsiaIsspace(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsupper")
private external fun wasiLibcFuchsiaIsupper(p0: Int): Int

public actual fun isupper(c: CInt): CInt =
    wasiLibcFuchsiaIsupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsxdigit")
private external fun wasiLibcFuchsiaIsxdigit(p0: Int): Int

public actual fun isxdigit(c: CInt): CInt =
    wasiLibcFuchsiaIsxdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsblank")
private external fun wasiLibcFuchsiaIsblank(p0: Int): Int

public actual fun isblank(c: CInt): CInt =
    wasiLibcFuchsiaIsblank(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTolower")
private external fun wasiLibcFuchsiaTolower(p0: Int): Int

public actual fun tolower(c: CInt): CInt =
    wasiLibcFuchsiaTolower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaToupper")
private external fun wasiLibcFuchsiaToupper(p0: Int): Int

public actual fun toupper(c: CInt): CInt =
    wasiLibcFuchsiaToupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFopen")
private external fun wasiLibcFuchsiaFopen(p0: Int, p1: Int): Int

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaFopen(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFreopen")
private external fun wasiLibcFuchsiaFreopen(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaFreopen(filename.rawAddress.toInt(), mode.rawAddress.toInt(), file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFflush")
private external fun wasiLibcFuchsiaFflush(p0: Int): Int

public actual fun fflush(file: MutPtr): CInt =
    wasiLibcFuchsiaFflush(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFclose")
private external fun wasiLibcFuchsiaFclose(p0: Int): Int

public actual fun fclose(file: MutPtr): CInt =
    wasiLibcFuchsiaFclose(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRemove")
private external fun wasiLibcFuchsiaRemove(p0: Int): Int

public actual fun remove(filename: ConstPtr): CInt =
    wasiLibcFuchsiaRemove(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRename")
private external fun wasiLibcFuchsiaRename(p0: Int, p1: Int): Int

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasiLibcFuchsiaRename(oldname.rawAddress.toInt(), newname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTmpfile")
private external fun wasiLibcFuchsiaTmpfile(): Int

public actual fun tmpfile(): MutPtr =
    MutPtr(wasiLibcFuchsiaTmpfile().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetvbuf")
private external fun wasiLibcFuchsiaSetvbuf(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasiLibcFuchsiaSetvbuf(stream.rawAddress.toInt(), buffer.rawAddress.toInt(), mode.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetbuf")
private external fun wasiLibcFuchsiaSetbuf(p0: Int, p1: Int)

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasiLibcFuchsiaSetbuf(stream.rawAddress.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetchar")
private external fun wasiLibcFuchsiaGetchar(): Int

public actual fun getchar(): CInt =
    wasiLibcFuchsiaGetchar().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPutchar")
private external fun wasiLibcFuchsiaPutchar(p0: Int): Int

public actual fun putchar(c: CInt): CInt =
    wasiLibcFuchsiaPutchar(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFgetc")
private external fun wasiLibcFuchsiaFgetc(p0: Int): Int

public actual fun fgetc(stream: MutPtr): CInt =
    wasiLibcFuchsiaFgetc(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFgets")
private external fun wasiLibcFuchsiaFgets(p0: Int, p1: Int, p2: Int): Int

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaFgets(buf.rawAddress.toInt(), n.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFputc")
private external fun wasiLibcFuchsiaFputc(p0: Int, p1: Int): Int

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasiLibcFuchsiaFputc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFputs")
private external fun wasiLibcFuchsiaFputs(p0: Int, p1: Int): Int

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasiLibcFuchsiaFputs(s.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPuts")
private external fun wasiLibcFuchsiaPuts(p0: Int): Int

public actual fun puts(s: ConstPtr): CInt =
    wasiLibcFuchsiaPuts(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUngetc")
private external fun wasiLibcFuchsiaUngetc(p0: Int, p1: Int): Int

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasiLibcFuchsiaUngetc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFread")
private external fun wasiLibcFuchsiaFread(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcFuchsiaFread(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFwrite")
private external fun wasiLibcFuchsiaFwrite(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcFuchsiaFwrite(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFseek")
private external fun wasiLibcFuchsiaFseek(p0: Int, p1: Long, p2: Int): Int

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasiLibcFuchsiaFseek(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFtell")
private external fun wasiLibcFuchsiaFtell(p0: Int): Long

public actual fun ftell(stream: MutPtr): CLong =
    wasiLibcFuchsiaFtell(stream.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRewind")
private external fun wasiLibcFuchsiaRewind(p0: Int)

public actual fun rewind(stream: MutPtr) {
    wasiLibcFuchsiaRewind(stream.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFgetpos")
private external fun wasiLibcFuchsiaFgetpos(p0: Int, p1: Int): Int

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasiLibcFuchsiaFgetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFsetpos")
private external fun wasiLibcFuchsiaFsetpos(p0: Int, p1: Int): Int

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasiLibcFuchsiaFsetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFeof")
private external fun wasiLibcFuchsiaFeof(p0: Int): Int

public actual fun feof(stream: MutPtr): CInt =
    wasiLibcFuchsiaFeof(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFerror")
private external fun wasiLibcFuchsiaFerror(p0: Int): Int

public actual fun ferror(stream: MutPtr): CInt =
    wasiLibcFuchsiaFerror(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPerror")
private external fun wasiLibcFuchsiaPerror(p0: Int)

public actual fun perror(s: ConstPtr) {
    wasiLibcFuchsiaPerror(s.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAtof")
private external fun wasiLibcFuchsiaAtof(p0: Int): Double

public actual fun atof(s: ConstPtr): CDouble =
    wasiLibcFuchsiaAtof(s.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAtoi")
private external fun wasiLibcFuchsiaAtoi(p0: Int): Int

public actual fun atoi(s: ConstPtr): CInt =
    wasiLibcFuchsiaAtoi(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAtol")
private external fun wasiLibcFuchsiaAtol(p0: Int): Long

public actual fun atol(s: ConstPtr): CLong =
    wasiLibcFuchsiaAtol(s.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAtoll")
private external fun wasiLibcFuchsiaAtoll(p0: Int): Long

public actual fun atoll(s: ConstPtr): CLonglong =
    wasiLibcFuchsiaAtoll(s.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrtod")
private external fun wasiLibcFuchsiaStrtod(p0: Int, p1: Int): Double

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasiLibcFuchsiaStrtod(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrtof")
private external fun wasiLibcFuchsiaStrtof(p0: Int, p1: Int): Float

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasiLibcFuchsiaStrtof(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrtol")
private external fun wasiLibcFuchsiaStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasiLibcFuchsiaStrtol(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrtoll")
private external fun wasiLibcFuchsiaStrtoll(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasiLibcFuchsiaStrtoll(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrtoul")
private external fun wasiLibcFuchsiaStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasiLibcFuchsiaStrtoul(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrtoull")
private external fun wasiLibcFuchsiaStrtoull(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasiLibcFuchsiaStrtoull(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCalloc")
private external fun wasiLibcFuchsiaCalloc(p0: Long, p1: Long): Int

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaCalloc(nobj.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMalloc")
private external fun wasiLibcFuchsiaMalloc(p0: Long): Int

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaMalloc(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRealloc")
private external fun wasiLibcFuchsiaRealloc(p0: Int, p1: Long): Int

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaRealloc(p.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFree")
private external fun wasiLibcFuchsiaFree(p0: Int)

public actual fun free(p: MutPtr) {
    wasiLibcFuchsiaFree(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAbort")
private external fun wasiLibcFuchsiaAbort()

public actual fun abort(): Nothing {
    wasiLibcFuchsiaAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExit")
private external fun wasiLibcFuchsiaExit(p0: Int)

public actual fun exit(status: CInt): Nothing {
    wasiLibcFuchsiaExit(status.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAtexit")
private external fun wasiLibcFuchsiaAtexit(p0: Int): Int

public actual fun atexit(cb: CFnPtr): CInt =
    wasiLibcFuchsiaAtexit(cb.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSystem")
private external fun wasiLibcFuchsiaSystem(p0: Int): Int

public actual fun system(s: ConstPtr): CInt =
    wasiLibcFuchsiaSystem(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetenv")
private external fun wasiLibcFuchsiaGetenv(p0: Int): Int

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaGetenv(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrcpy")
private external fun wasiLibcFuchsiaStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaStrcpy(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrncpy")
private external fun wasiLibcFuchsiaStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaStrncpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrcat")
private external fun wasiLibcFuchsiaStrcat(p0: Int, p1: Int): Int

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaStrcat(s.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrncat")
private external fun wasiLibcFuchsiaStrncat(p0: Int, p1: Int, p2: Long): Int

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaStrncat(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrcmp")
private external fun wasiLibcFuchsiaStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcFuchsiaStrcmp(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrncmp")
private external fun wasiLibcFuchsiaStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcFuchsiaStrncmp(cs.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrcoll")
private external fun wasiLibcFuchsiaStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcFuchsiaStrcoll(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrchr")
private external fun wasiLibcFuchsiaStrchr(p0: Int, p1: Int): Int

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaStrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrrchr")
private external fun wasiLibcFuchsiaStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaStrrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrspn")
private external fun wasiLibcFuchsiaStrspn(p0: Int, p1: Int): Long

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcFuchsiaStrspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrcspn")
private external fun wasiLibcFuchsiaStrcspn(p0: Int, p1: Int): Long

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcFuchsiaStrcspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrdup")
private external fun wasiLibcFuchsiaStrdup(p0: Int): Int

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaStrdup(cs.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrpbrk")
private external fun wasiLibcFuchsiaStrpbrk(p0: Int, p1: Int): Int

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaStrpbrk(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrstr")
private external fun wasiLibcFuchsiaStrstr(p0: Int, p1: Int): Int

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaStrstr(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrlen")
private external fun wasiLibcFuchsiaStrlen(p0: Int): Long

public actual fun strlen(cs: ConstPtr): SizeT =
    wasiLibcFuchsiaStrlen(cs.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrnlen")
private external fun wasiLibcFuchsiaStrnlen(p0: Int, p1: Long): Long

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasiLibcFuchsiaStrnlen(cs.rawAddress.toInt(), maxlen.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrerror")
private external fun wasiLibcFuchsiaStrerror(p0: Int): Int

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaStrerror(n.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrtok")
private external fun wasiLibcFuchsiaStrtok(p0: Int, p1: Int): Int

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaStrtok(s.rawAddress.toInt(), t.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrxfrm")
private external fun wasiLibcFuchsiaStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasiLibcFuchsiaStrxfrm(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWcslen")
private external fun wasiLibcFuchsiaWcslen(p0: Int): Long

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasiLibcFuchsiaWcslen(buf.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWcstombs")
private external fun wasiLibcFuchsiaWcstombs(p0: Int, p1: Int, p2: Long): Long

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasiLibcFuchsiaWcstombs(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMemchr")
private external fun wasiLibcFuchsiaMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaMemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWmemchr")
private external fun wasiLibcFuchsiaWmemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaWmemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMemcmp")
private external fun wasiLibcFuchsiaMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcFuchsiaMemcmp(cx.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMemcpy")
private external fun wasiLibcFuchsiaMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaMemcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMemmove")
private external fun wasiLibcFuchsiaMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaMemmove(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMemset")
private external fun wasiLibcFuchsiaMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaMemset(dest.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAbs")
private external fun wasiLibcFuchsiaAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcFuchsiaAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLabs")
private external fun wasiLibcFuchsiaLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcFuchsiaLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRand")
private external fun wasiLibcFuchsiaRand(): Int

public actual fun rand(): CInt =
    wasiLibcFuchsiaRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSrand")
private external fun wasiLibcFuchsiaSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcFuchsiaSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpwnam")
private external fun wasiLibcFuchsiaGetpwnam(p0: Int): Int

public actual fun getpwnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaGetpwnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpwuid")
private external fun wasiLibcFuchsiaGetpwuid(p0: Int): Int

public actual fun getpwuid(uid: UidT): MutPtr =
    MutPtr(wasiLibcFuchsiaGetpwuid(uid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFprintf")
private external fun wasiLibcFuchsiaFprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaFprintf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPrintf")
private external fun wasiLibcFuchsiaPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaPrintf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSnprintf")
private external fun wasiLibcFuchsiaSnprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaSnprintf(s.rawAddress.toInt(), n.toLong(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSprintf")
private external fun wasiLibcFuchsiaSprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaSprintf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFscanf")
private external fun wasiLibcFuchsiaFscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaFscanf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaScanf")
private external fun wasiLibcFuchsiaScanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaScanf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSscanf")
private external fun wasiLibcFuchsiaSscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaSscanf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetcharUnlocked")
private external fun wasiLibcFuchsiaGetcharUnlocked(): Int

public actual fun getcharUnlocked(): CInt =
    wasiLibcFuchsiaGetcharUnlocked().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPutcharUnlocked")
private external fun wasiLibcFuchsiaPutcharUnlocked(p0: Int): Int

public actual fun putcharUnlocked(c: CInt): CInt =
    wasiLibcFuchsiaPutcharUnlocked(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSocket")
private external fun wasiLibcFuchsiaSocket(p0: Int, p1: Int, p2: Int): Int

public actual fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    wasiLibcFuchsiaSocket(domain.toInt(), ty.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaConnect")
private external fun wasiLibcFuchsiaConnect(p0: Int, p1: Int, p2: Int): Int

public actual fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    wasiLibcFuchsiaConnect(socket.toInt(), address.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaListen")
private external fun wasiLibcFuchsiaListen(p0: Int, p1: Int): Int

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    wasiLibcFuchsiaListen(socket.toInt(), backlog.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAccept")
private external fun wasiLibcFuchsiaAccept(p0: Int, p1: Int, p2: Int): Int

public actual fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasiLibcFuchsiaAccept(socket.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpeername")
private external fun wasiLibcFuchsiaGetpeername(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasiLibcFuchsiaGetpeername(socket.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetsockname")
private external fun wasiLibcFuchsiaGetsockname(p0: Int, p1: Int, p2: Int): Int

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasiLibcFuchsiaGetsockname(socket.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetsockopt")
private external fun wasiLibcFuchsiaSetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    wasiLibcFuchsiaSetsockopt(socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toInt(), optionLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSocketpair")
private external fun wasiLibcFuchsiaSocketpair(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    wasiLibcFuchsiaSocketpair(domain.toInt(), type.toInt(), protocol.toInt(), socketVector.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSendto")
private external fun wasiLibcFuchsiaSendto(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    wasiLibcFuchsiaSendto(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaShutdown")
private external fun wasiLibcFuchsiaShutdown(p0: Int, p1: Int): Int

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    wasiLibcFuchsiaShutdown(socket.toInt(), how.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaChmod")
private external fun wasiLibcFuchsiaChmod(p0: Int, p1: Int): Int

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcFuchsiaChmod(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFchmod")
private external fun wasiLibcFuchsiaFchmod(p0: Int, p1: Int): Int

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    wasiLibcFuchsiaFchmod(fd.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFstat")
private external fun wasiLibcFuchsiaFstat(p0: Int, p1: Int): Int

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcFuchsiaFstat(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkdir")
private external fun wasiLibcFuchsiaMkdir(p0: Int, p1: Int): Int

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcFuchsiaMkdir(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStat")
private external fun wasiLibcFuchsiaStat(p0: Int, p1: Int): Int

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcFuchsiaStat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPclose")
private external fun wasiLibcFuchsiaPclose(p0: Int): Int

public actual fun pclose(stream: MutPtr): CInt =
    wasiLibcFuchsiaPclose(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFdopen")
private external fun wasiLibcFuchsiaFdopen(p0: Int, p1: Int): Int

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaFdopen(fd.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFileno")
private external fun wasiLibcFuchsiaFileno(p0: Int): Int

public actual fun fileno(stream: MutPtr): CInt =
    wasiLibcFuchsiaFileno(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaOpen")
private external fun wasiLibcFuchsiaOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaOpen(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCreat")
private external fun wasiLibcFuchsiaCreat(p0: Int, p1: Int): Int

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcFuchsiaCreat(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFcntl")
private external fun wasiLibcFuchsiaFcntl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaOpendir")
private external fun wasiLibcFuchsiaOpendir(p0: Int): Int

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaOpendir(dirname.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaReaddir")
private external fun wasiLibcFuchsiaReaddir(p0: Int): Int

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaReaddir(dirp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaReaddirR")
private external fun wasiLibcFuchsiaReaddirR(p0: Int, p1: Int, p2: Int): Int

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasiLibcFuchsiaReaddirR(dirp.rawAddress.toInt(), entry.rawAddress.toInt(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClosedir")
private external fun wasiLibcFuchsiaClosedir(p0: Int): Int

public actual fun closedir(dirp: MutPtr): CInt =
    wasiLibcFuchsiaClosedir(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRewinddir")
private external fun wasiLibcFuchsiaRewinddir(p0: Int)

public actual fun rewinddir(dirp: MutPtr) {
    wasiLibcFuchsiaRewinddir(dirp.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaOpenat")
private external fun wasiLibcFuchsiaOpenat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaOpenat(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFchmodat")
private external fun wasiLibcFuchsiaFchmodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    wasiLibcFuchsiaFchmodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFchown")
private external fun wasiLibcFuchsiaFchown(p0: Int, p1: Int, p2: Int): Int

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    wasiLibcFuchsiaFchown(fd.toInt(), owner.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFchownat")
private external fun wasiLibcFuchsiaFchownat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    wasiLibcFuchsiaFchownat(dirfd.toInt(), pathname.rawAddress.toInt(), owner.toInt(), group.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFstatat")
private external fun wasiLibcFuchsiaFstatat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasiLibcFuchsiaFstatat(dirfd.toInt(), pathname.rawAddress.toInt(), buf.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLinkat")
private external fun wasiLibcFuchsiaLinkat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcFuchsiaLinkat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkdirat")
private external fun wasiLibcFuchsiaMkdirat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcFuchsiaMkdirat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaReadlinkat")
private external fun wasiLibcFuchsiaReadlinkat(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    wasiLibcFuchsiaReadlinkat(dirfd.toInt(), pathname.rawAddress.toInt(), buf.rawAddress.toInt(), bufsiz.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRenameat")
private external fun wasiLibcFuchsiaRenameat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasiLibcFuchsiaRenameat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSymlinkat")
private external fun wasiLibcFuchsiaSymlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasiLibcFuchsiaSymlinkat(target.rawAddress.toInt(), newdirfd.toInt(), linkpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUnlinkat")
private external fun wasiLibcFuchsiaUnlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasiLibcFuchsiaUnlinkat(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAccess")
private external fun wasiLibcFuchsiaAccess(p0: Int, p1: Int): Int

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasiLibcFuchsiaAccess(path.rawAddress.toInt(), amode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAlarm")
private external fun wasiLibcFuchsiaAlarm(p0: Int): Int

public actual fun alarm(seconds: CUint): CUint =
    wasiLibcFuchsiaAlarm(seconds.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaChdir")
private external fun wasiLibcFuchsiaChdir(p0: Int): Int

public actual fun chdir(dir: ConstPtr): CInt =
    wasiLibcFuchsiaChdir(dir.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaChown")
private external fun wasiLibcFuchsiaChown(p0: Int, p1: Int, p2: Int): Int

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasiLibcFuchsiaChown(path.rawAddress.toInt(), uid.toInt(), gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLchown")
private external fun wasiLibcFuchsiaLchown(p0: Int, p1: Int, p2: Int): Int

public actual fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasiLibcFuchsiaLchown(path.rawAddress.toInt(), uid.toInt(), gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClose")
private external fun wasiLibcFuchsiaClose(p0: Int): Int

public actual fun close(fd: CInt): CInt =
    wasiLibcFuchsiaClose(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDup")
private external fun wasiLibcFuchsiaDup(p0: Int): Int

public actual fun dup(fd: CInt): CInt =
    wasiLibcFuchsiaDup(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDup2")
private external fun wasiLibcFuchsiaDup2(p0: Int, p1: Int): Int

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasiLibcFuchsiaDup2(src.toInt(), dst.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExecl")
private external fun wasiLibcFuchsiaExecl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaExecl(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExecle")
private external fun wasiLibcFuchsiaExecle(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaExecle(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExeclp")
private external fun wasiLibcFuchsiaExeclp(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaExeclp(file.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExecv")
private external fun wasiLibcFuchsiaExecv(p0: Int, p1: Int): Int

public actual fun execv(prog: ConstPtr, argv: ConstPtr): CInt =
    wasiLibcFuchsiaExecv(prog.rawAddress.toInt(), argv.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExecve")
private external fun wasiLibcFuchsiaExecve(p0: Int, p1: Int, p2: Int): Int

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcFuchsiaExecve(prog.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExecvp")
private external fun wasiLibcFuchsiaExecvp(p0: Int, p1: Int): Int

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    wasiLibcFuchsiaExecvp(c.rawAddress.toInt(), argv.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFork")
private external fun wasiLibcFuchsiaFork(): Int

public actual fun fork(): PidT =
    wasiLibcFuchsiaFork()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFpathconf")
private external fun wasiLibcFuchsiaFpathconf(p0: Int, p1: Int): Long

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasiLibcFuchsiaFpathconf(filedes.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetcwd")
private external fun wasiLibcFuchsiaGetcwd(p0: Int, p1: Long): Int

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaGetcwd(buf.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetegid")
private external fun wasiLibcFuchsiaGetegid(): Int

public actual fun getegid(): GidT =
    wasiLibcFuchsiaGetegid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGeteuid")
private external fun wasiLibcFuchsiaGeteuid(): Int

public actual fun geteuid(): UidT =
    wasiLibcFuchsiaGeteuid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgid")
private external fun wasiLibcFuchsiaGetgid(): Int

public actual fun getgid(): GidT =
    wasiLibcFuchsiaGetgid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgroups")
private external fun wasiLibcFuchsiaGetgroups(p0: Int, p1: Int): Int

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    wasiLibcFuchsiaGetgroups(ngroupsMax.toInt(), groups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetlogin")
private external fun wasiLibcFuchsiaGetlogin(): Int

public actual fun getlogin(): MutPtr =
    MutPtr(wasiLibcFuchsiaGetlogin().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetopt")
private external fun wasiLibcFuchsiaGetopt(p0: Int, p1: Int, p2: Int): Int

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasiLibcFuchsiaGetopt(argc.toInt(), argv.rawAddress.toInt(), optstr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpgid")
private external fun wasiLibcFuchsiaGetpgid(p0: Int): Int

public actual fun getpgid(pid: PidT): PidT =
    wasiLibcFuchsiaGetpgid(pid)

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpgrp")
private external fun wasiLibcFuchsiaGetpgrp(): Int

public actual fun getpgrp(): PidT =
    wasiLibcFuchsiaGetpgrp()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpid")
private external fun wasiLibcFuchsiaGetpid(): Int

public actual fun getpid(): PidT =
    wasiLibcFuchsiaGetpid()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetppid")
private external fun wasiLibcFuchsiaGetppid(): Int

public actual fun getppid(): PidT =
    wasiLibcFuchsiaGetppid()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetuid")
private external fun wasiLibcFuchsiaGetuid(): Int

public actual fun getuid(): UidT =
    wasiLibcFuchsiaGetuid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIsatty")
private external fun wasiLibcFuchsiaIsatty(p0: Int): Int

public actual fun isatty(fd: CInt): CInt =
    wasiLibcFuchsiaIsatty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLink")
private external fun wasiLibcFuchsiaLink(p0: Int, p1: Int): Int

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasiLibcFuchsiaLink(src.rawAddress.toInt(), dst.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLseek")
private external fun wasiLibcFuchsiaLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasiLibcFuchsiaLseek(fd.toInt(), offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPathconf")
private external fun wasiLibcFuchsiaPathconf(p0: Int, p1: Int): Long

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasiLibcFuchsiaPathconf(path.rawAddress.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPause")
private external fun wasiLibcFuchsiaPause(): Int

public actual fun pause(): CInt =
    wasiLibcFuchsiaPause().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPipe")
private external fun wasiLibcFuchsiaPipe(p0: Int): Int

public actual fun pipe(fds: MutPtr): CInt =
    wasiLibcFuchsiaPipe(fds.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPosixMemalign")
private external fun wasiLibcFuchsiaPosixMemalign(p0: Int, p1: Long, p2: Long): Int

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasiLibcFuchsiaPosixMemalign(memptr.rawAddress.toInt(), align.toLong(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRead")
private external fun wasiLibcFuchsiaRead(p0: Int, p1: Int, p2: Long): Long

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasiLibcFuchsiaRead(fd.toInt(), buf.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRmdir")
private external fun wasiLibcFuchsiaRmdir(p0: Int): Int

public actual fun rmdir(path: ConstPtr): CInt =
    wasiLibcFuchsiaRmdir(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSeteuid")
private external fun wasiLibcFuchsiaSeteuid(p0: Int): Int

public actual fun seteuid(uid: UidT): CInt =
    wasiLibcFuchsiaSeteuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetegid")
private external fun wasiLibcFuchsiaSetegid(p0: Int): Int

public actual fun setegid(gid: GidT): CInt =
    wasiLibcFuchsiaSetegid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetgid")
private external fun wasiLibcFuchsiaSetgid(p0: Int): Int

public actual fun setgid(gid: GidT): CInt =
    wasiLibcFuchsiaSetgid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetpgid")
private external fun wasiLibcFuchsiaSetpgid(p0: Int, p1: Int): Int

public actual fun setpgid(pid: PidT, pgid: PidT): CInt =
    wasiLibcFuchsiaSetpgid(pid, pgid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetsid")
private external fun wasiLibcFuchsiaSetsid(): Int

public actual fun setsid(): PidT =
    wasiLibcFuchsiaSetsid()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetuid")
private external fun wasiLibcFuchsiaSetuid(p0: Int): Int

public actual fun setuid(uid: UidT): CInt =
    wasiLibcFuchsiaSetuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSleep")
private external fun wasiLibcFuchsiaSleep(p0: Int): Int

public actual fun sleep(secs: CUint): CUint =
    wasiLibcFuchsiaSleep(secs.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaNanosleep")
private external fun wasiLibcFuchsiaNanosleep(p0: Int, p1: Int): Int

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcFuchsiaNanosleep(rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcgetpgrp")
private external fun wasiLibcFuchsiaTcgetpgrp(p0: Int): Int

public actual fun tcgetpgrp(fd: CInt): PidT =
    wasiLibcFuchsiaTcgetpgrp(fd.toInt())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcsetpgrp")
private external fun wasiLibcFuchsiaTcsetpgrp(p0: Int, p1: Int): Int

public actual fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    wasiLibcFuchsiaTcsetpgrp(fd.toInt(), pgrp).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTtyname")
private external fun wasiLibcFuchsiaTtyname(p0: Int): Int

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaTtyname(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUnlink")
private external fun wasiLibcFuchsiaUnlink(p0: Int): Int

public actual fun unlink(c: ConstPtr): CInt =
    wasiLibcFuchsiaUnlink(c.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWait")
private external fun wasiLibcFuchsiaWait(p0: Int): Int

public actual fun wait(status: MutPtr): PidT =
    wasiLibcFuchsiaWait(status.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWaitpid")
private external fun wasiLibcFuchsiaWaitpid(p0: Int, p1: Int, p2: Int): Int

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    wasiLibcFuchsiaWaitpid(pid, status.rawAddress.toInt(), options.toInt())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWrite")
private external fun wasiLibcFuchsiaWrite(p0: Int, p1: Int, p2: Long): Long

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasiLibcFuchsiaWrite(fd.toInt(), buf.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPread")
private external fun wasiLibcFuchsiaPread(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    wasiLibcFuchsiaPread(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPwrite")
private external fun wasiLibcFuchsiaPwrite(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    wasiLibcFuchsiaPwrite(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUmask")
private external fun wasiLibcFuchsiaUmask(p0: Int): Int

public actual fun umask(mask: ModeT): ModeT =
    wasiLibcFuchsiaUmask(mask.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUtime")
private external fun wasiLibcFuchsiaUtime(p0: Int, p1: Int): Int

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    wasiLibcFuchsiaUtime(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaKill")
private external fun wasiLibcFuchsiaKill(p0: Int, p1: Int): Int

public actual fun kill(pid: PidT, sig: CInt): CInt =
    wasiLibcFuchsiaKill(pid, sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMlock")
private external fun wasiLibcFuchsiaMlock(p0: Int, p1: Long): Int

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcFuchsiaMlock(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMunlock")
private external fun wasiLibcFuchsiaMunlock(p0: Int, p1: Long): Int

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcFuchsiaMunlock(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMlockall")
private external fun wasiLibcFuchsiaMlockall(p0: Int): Int

public actual fun mlockall(flags: CInt): CInt =
    wasiLibcFuchsiaMlockall(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMunlockall")
private external fun wasiLibcFuchsiaMunlockall(): Int

public actual fun munlockall(): CInt =
    wasiLibcFuchsiaMunlockall().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMmap")
private external fun wasiLibcFuchsiaMmap(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasiLibcFuchsiaMmap(addr.rawAddress.toInt(), len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMunmap")
private external fun wasiLibcFuchsiaMunmap(p0: Int, p1: Long): Int

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasiLibcFuchsiaMunmap(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIfNametoindex")
private external fun wasiLibcFuchsiaIfNametoindex(p0: Int): Int

public actual fun ifNametoindex(ifname: ConstPtr): CUint =
    wasiLibcFuchsiaIfNametoindex(ifname.rawAddress.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIfIndextoname")
private external fun wasiLibcFuchsiaIfIndextoname(p0: Int, p1: Int): Int

public actual fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaIfIndextoname(ifindex.toInt(), ifname.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLstat")
private external fun wasiLibcFuchsiaLstat(p0: Int, p1: Int): Int

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcFuchsiaLstat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFsync")
private external fun wasiLibcFuchsiaFsync(p0: Int): Int

public actual fun fsync(fd: CInt): CInt =
    wasiLibcFuchsiaFsync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetenv")
private external fun wasiLibcFuchsiaSetenv(p0: Int, p1: Int, p2: Int): Int

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    wasiLibcFuchsiaSetenv(name.rawAddress.toInt(), value.rawAddress.toInt(), overwrite.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUnsetenv")
private external fun wasiLibcFuchsiaUnsetenv(p0: Int): Int

public actual fun unsetenv(name: ConstPtr): CInt =
    wasiLibcFuchsiaUnsetenv(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSymlink")
private external fun wasiLibcFuchsiaSymlink(p0: Int, p1: Int): Int

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasiLibcFuchsiaSymlink(path1.rawAddress.toInt(), path2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFtruncate")
private external fun wasiLibcFuchsiaFtruncate(p0: Int, p1: Long): Int

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasiLibcFuchsiaFtruncate(fd.toInt(), length).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSignal")
private external fun wasiLibcFuchsiaSignal(p0: Int, p1: Long): Long

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasiLibcFuchsiaSignal(signum.toInt(), handler.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRealpath")
private external fun wasiLibcFuchsiaRealpath(p0: Int, p1: Int): Int

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaRealpath(pathname.rawAddress.toInt(), resolved.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFlock")
private external fun wasiLibcFuchsiaFlock(p0: Int, p1: Int): Int

public actual fun flock(fd: CInt, operation: CInt): CInt =
    wasiLibcFuchsiaFlock(fd.toInt(), operation.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGettimeofday")
private external fun wasiLibcFuchsiaGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcFuchsiaGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTimes")
private external fun wasiLibcFuchsiaTimes(p0: Int): Long

public actual fun times(buf: MutPtr): ClockT =
    wasiLibcFuchsiaTimes(buf.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadSelf")
private external fun wasiLibcFuchsiaPthreadSelf(): Long

public actual fun pthreadSelf(): PthreadT =
    wasiLibcFuchsiaPthreadSelf().toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadJoin")
private external fun wasiLibcFuchsiaPthreadJoin(p0: Long, p1: Int): Int

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasiLibcFuchsiaPthreadJoin(native.toLong(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadExit")
private external fun wasiLibcFuchsiaPthreadExit(p0: Int)

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasiLibcFuchsiaPthreadExit(value.rawAddress.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrInit")
private external fun wasiLibcFuchsiaPthreadAttrInit(p0: Int): Int

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadAttrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrDestroy")
private external fun wasiLibcFuchsiaPthreadAttrDestroy(p0: Int): Int

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadAttrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrGetstacksize")
private external fun wasiLibcFuchsiaPthreadAttrGetstacksize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasiLibcFuchsiaPthreadAttrGetstacksize(attr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrSetstacksize")
private external fun wasiLibcFuchsiaPthreadAttrSetstacksize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasiLibcFuchsiaPthreadAttrSetstacksize(attr.rawAddress.toInt(), stackSize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrSetdetachstate")
private external fun wasiLibcFuchsiaPthreadAttrSetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasiLibcFuchsiaPthreadAttrSetdetachstate(attr.rawAddress.toInt(), state.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadDetach")
private external fun wasiLibcFuchsiaPthreadDetach(p0: Long): Int

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasiLibcFuchsiaPthreadDetach(thread.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedYield")
private external fun wasiLibcFuchsiaSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcFuchsiaSchedYield().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadKeyCreate")
private external fun wasiLibcFuchsiaPthreadKeyCreate(p0: Int, p1: Int): Int

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasiLibcFuchsiaPthreadKeyCreate(key.rawAddress.toInt(), (dtor?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadKeyDelete")
private external fun wasiLibcFuchsiaPthreadKeyDelete(p0: Int): Int

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasiLibcFuchsiaPthreadKeyDelete(key.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadGetspecific")
private external fun wasiLibcFuchsiaPthreadGetspecific(p0: Int): Int

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasiLibcFuchsiaPthreadGetspecific(key.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadSetspecific")
private external fun wasiLibcFuchsiaPthreadSetspecific(p0: Int, p1: Int): Int

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasiLibcFuchsiaPthreadSetspecific(key.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexInit")
private external fun wasiLibcFuchsiaPthreadMutexInit(p0: Int, p1: Int): Int

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasiLibcFuchsiaPthreadMutexInit(lock.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexDestroy")
private external fun wasiLibcFuchsiaPthreadMutexDestroy(p0: Int): Int

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadMutexDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexLock")
private external fun wasiLibcFuchsiaPthreadMutexLock(p0: Int): Int

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadMutexLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexTrylock")
private external fun wasiLibcFuchsiaPthreadMutexTrylock(p0: Int): Int

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadMutexTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexUnlock")
private external fun wasiLibcFuchsiaPthreadMutexUnlock(p0: Int): Int

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadMutexUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexattrInit")
private external fun wasiLibcFuchsiaPthreadMutexattrInit(p0: Int): Int

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadMutexattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexattrDestroy")
private external fun wasiLibcFuchsiaPthreadMutexattrDestroy(p0: Int): Int

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadMutexattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexattrSettype")
private external fun wasiLibcFuchsiaPthreadMutexattrSettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasiLibcFuchsiaPthreadMutexattrSettype(attr.rawAddress.toInt(), type.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondInit")
private external fun wasiLibcFuchsiaPthreadCondInit(p0: Int, p1: Int): Int

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasiLibcFuchsiaPthreadCondInit(cond.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondWait")
private external fun wasiLibcFuchsiaPthreadCondWait(p0: Int, p1: Int): Int

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCondWait(cond.rawAddress.toInt(), lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondTimedwait")
private external fun wasiLibcFuchsiaPthreadCondTimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcFuchsiaPthreadCondTimedwait(cond.rawAddress.toInt(), lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondSignal")
private external fun wasiLibcFuchsiaPthreadCondSignal(p0: Int): Int

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCondSignal(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondBroadcast")
private external fun wasiLibcFuchsiaPthreadCondBroadcast(p0: Int): Int

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCondBroadcast(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondDestroy")
private external fun wasiLibcFuchsiaPthreadCondDestroy(p0: Int): Int

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCondDestroy(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondattrInit")
private external fun wasiLibcFuchsiaPthreadCondattrInit(p0: Int): Int

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCondattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondattrDestroy")
private external fun wasiLibcFuchsiaPthreadCondattrDestroy(p0: Int): Int

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCondattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockInit")
private external fun wasiLibcFuchsiaPthreadRwlockInit(p0: Int, p1: Int): Int

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockInit(lock.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockDestroy")
private external fun wasiLibcFuchsiaPthreadRwlockDestroy(p0: Int): Int

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockRdlock")
private external fun wasiLibcFuchsiaPthreadRwlockRdlock(p0: Int): Int

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockRdlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockTryrdlock")
private external fun wasiLibcFuchsiaPthreadRwlockTryrdlock(p0: Int): Int

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockTryrdlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockWrlock")
private external fun wasiLibcFuchsiaPthreadRwlockWrlock(p0: Int): Int

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockWrlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockTrywrlock")
private external fun wasiLibcFuchsiaPthreadRwlockTrywrlock(p0: Int): Int

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockTrywrlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockUnlock")
private external fun wasiLibcFuchsiaPthreadRwlockUnlock(p0: Int): Int

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockattrInit")
private external fun wasiLibcFuchsiaPthreadRwlockattrInit(p0: Int): Int

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadRwlockattrDestroy")
private external fun wasiLibcFuchsiaPthreadRwlockattrDestroy(p0: Int): Int

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadRwlockattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadGetnameNp")
private external fun wasiLibcFuchsiaPthreadGetnameNp(p0: Long, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasiLibcFuchsiaPthreadGetnameNp(thread.toLong(), name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadSetnameNp")
private external fun wasiLibcFuchsiaPthreadSetnameNp(p0: Long, p1: Int): Int

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasiLibcFuchsiaPthreadSetnameNp(thread.toLong(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStrerrorR")
private external fun wasiLibcFuchsiaStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcFuchsiaStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetsockopt")
private external fun wasiLibcFuchsiaGetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasiLibcFuchsiaGetsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toInt(), optlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRaise")
private external fun wasiLibcFuchsiaRaise(p0: Int): Int

public actual fun raise(signum: CInt): CInt =
    wasiLibcFuchsiaRaise(signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigaction")
private external fun wasiLibcFuchsiaSigaction(p0: Int, p1: Int, p2: Int): Int

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    wasiLibcFuchsiaSigaction(signum.toInt(), act.rawAddress.toInt(), oldact.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUtimes")
private external fun wasiLibcFuchsiaUtimes(p0: Int, p1: Int): Int

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    wasiLibcFuchsiaUtimes(filename.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDlopen")
private external fun wasiLibcFuchsiaDlopen(p0: Int, p1: Int): Int

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaDlopen(filename.rawAddress.toInt(), flag.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDlerror")
private external fun wasiLibcFuchsiaDlerror(): Int

public actual fun dlerror(): MutPtr =
    MutPtr(wasiLibcFuchsiaDlerror().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDlsym")
private external fun wasiLibcFuchsiaDlsym(p0: Int, p1: Int): Int

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaDlsym(handle.rawAddress.toInt(), symbol.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDlclose")
private external fun wasiLibcFuchsiaDlclose(p0: Int): Int

public actual fun dlclose(handle: MutPtr): CInt =
    wasiLibcFuchsiaDlclose(handle.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDladdr")
private external fun wasiLibcFuchsiaDladdr(p0: Int, p1: Int): Int

public actual fun dladdr(addr: ConstPtr, info: MutPtr): CInt =
    wasiLibcFuchsiaDladdr(addr.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetaddrinfo")
private external fun wasiLibcFuchsiaGetaddrinfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    wasiLibcFuchsiaGetaddrinfo(node.rawAddress.toInt(), service.rawAddress.toInt(), hints.rawAddress.toInt(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFreeaddrinfo")
private external fun wasiLibcFuchsiaFreeaddrinfo(p0: Int)

public actual fun freeaddrinfo(res: MutPtr) {
    wasiLibcFuchsiaFreeaddrinfo(res.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGaiStrerror")
private external fun wasiLibcFuchsiaGaiStrerror(p0: Int): Int

public actual fun gaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr(wasiLibcFuchsiaGaiStrerror(errcode.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaResInit")
private external fun wasiLibcFuchsiaResInit(): Int

public actual fun resInit(): CInt =
    wasiLibcFuchsiaResInit().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGmtimeR")
private external fun wasiLibcFuchsiaGmtimeR(p0: Int, p1: Int): Int

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaGmtimeR(timeP.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLocaltimeR")
private external fun wasiLibcFuchsiaLocaltimeR(p0: Int, p1: Int): Int

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaLocaltimeR(timeP.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMktime")
private external fun wasiLibcFuchsiaMktime(p0: Int): Long

public actual fun mktime(tm: MutPtr): TimeT =
    wasiLibcFuchsiaMktime(tm.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTime")
private external fun wasiLibcFuchsiaTime(p0: Int): Long

public actual fun time(time: MutPtr): TimeT =
    wasiLibcFuchsiaTime(time.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGmtime")
private external fun wasiLibcFuchsiaGmtime(p0: Int): Int

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaGmtime(timeP.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLocaltime")
private external fun wasiLibcFuchsiaLocaltime(p0: Int): Int

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaLocaltime(timeP.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMknod")
private external fun wasiLibcFuchsiaMknod(p0: Int, p1: Int, p2: Long): Int

public actual fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcFuchsiaMknod(pathname.rawAddress.toInt(), mode.toInt(), dev.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUname")
private external fun wasiLibcFuchsiaUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcFuchsiaUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGethostname")
private external fun wasiLibcFuchsiaGethostname(p0: Int, p1: Long): Int

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    wasiLibcFuchsiaGethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetservbyname")
private external fun wasiLibcFuchsiaGetservbyname(p0: Int, p1: Int): Int

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaGetservbyname(name.rawAddress.toInt(), proto.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetprotobyname")
private external fun wasiLibcFuchsiaGetprotobyname(p0: Int): Int

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaGetprotobyname(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetprotobynumber")
private external fun wasiLibcFuchsiaGetprotobynumber(p0: Int): Int

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaGetprotobynumber(proto.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUsleep")
private external fun wasiLibcFuchsiaUsleep(p0: Int): Int

public actual fun usleep(secs: CUint): CInt =
    wasiLibcFuchsiaUsleep(secs.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSend")
private external fun wasiLibcFuchsiaSend(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasiLibcFuchsiaSend(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRecv")
private external fun wasiLibcFuchsiaRecv(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    wasiLibcFuchsiaRecv(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPutenv")
private external fun wasiLibcFuchsiaPutenv(p0: Int): Int

public actual fun putenv(string: MutPtr): CInt =
    wasiLibcFuchsiaPutenv(string.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPoll")
private external fun wasiLibcFuchsiaPoll(p0: Int, p1: Long, p2: Int): Int

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasiLibcFuchsiaPoll(fds.rawAddress.toInt(), nfds.toLong(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSelect")
private external fun wasiLibcFuchsiaSelect(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    wasiLibcFuchsiaSelect(nfds.toInt(), readfds.rawAddress.toInt(), writefds.rawAddress.toInt(), errorfds.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetlocale")
private external fun wasiLibcFuchsiaSetlocale(p0: Int, p1: Int): Int

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaSetlocale(category.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLocaleconv")
private external fun wasiLibcFuchsiaLocaleconv(): Int

public actual fun localeconv(): MutPtr =
    MutPtr(wasiLibcFuchsiaLocaleconv().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemDestroy")
private external fun wasiLibcFuchsiaSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcFuchsiaSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemWait")
private external fun wasiLibcFuchsiaSemWait(p0: Int): Int

public actual fun semWait(sem: MutPtr): CInt =
    wasiLibcFuchsiaSemWait(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemTrywait")
private external fun wasiLibcFuchsiaSemTrywait(p0: Int): Int

public actual fun semTrywait(sem: MutPtr): CInt =
    wasiLibcFuchsiaSemTrywait(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemPost")
private external fun wasiLibcFuchsiaSemPost(p0: Int): Int

public actual fun semPost(sem: MutPtr): CInt =
    wasiLibcFuchsiaSemPost(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemInit")
private external fun wasiLibcFuchsiaSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcFuchsiaSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStatvfs")
private external fun wasiLibcFuchsiaStatvfs(p0: Int, p1: Int): Int

public actual fun statvfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcFuchsiaStatvfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFstatvfs")
private external fun wasiLibcFuchsiaFstatvfs(p0: Int, p1: Int): Int

public actual fun fstatvfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcFuchsiaFstatvfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaReadlink")
private external fun wasiLibcFuchsiaReadlink(p0: Int, p1: Int, p2: Long): Long

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    wasiLibcFuchsiaReadlink(path.rawAddress.toInt(), buf.rawAddress.toInt(), bufsz.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigemptyset")
private external fun wasiLibcFuchsiaSigemptyset(p0: Int): Int

public actual fun sigemptyset(set: MutPtr): CInt =
    wasiLibcFuchsiaSigemptyset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigaddset")
private external fun wasiLibcFuchsiaSigaddset(p0: Int, p1: Int): Int

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasiLibcFuchsiaSigaddset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigfillset")
private external fun wasiLibcFuchsiaSigfillset(p0: Int): Int

public actual fun sigfillset(set: MutPtr): CInt =
    wasiLibcFuchsiaSigfillset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigdelset")
private external fun wasiLibcFuchsiaSigdelset(p0: Int, p1: Int): Int

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasiLibcFuchsiaSigdelset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigismember")
private external fun wasiLibcFuchsiaSigismember(p0: Int, p1: Int): Int

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasiLibcFuchsiaSigismember(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigprocmask")
private external fun wasiLibcFuchsiaSigprocmask(p0: Int, p1: Int, p2: Int): Int

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcFuchsiaSigprocmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigpending")
private external fun wasiLibcFuchsiaSigpending(p0: Int): Int

public actual fun sigpending(set: MutPtr): CInt =
    wasiLibcFuchsiaSigpending(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTimegm")
private external fun wasiLibcFuchsiaTimegm(p0: Int): Long

public actual fun timegm(tm: MutPtr): TimeT =
    wasiLibcFuchsiaTimegm(tm.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetsid")
private external fun wasiLibcFuchsiaGetsid(p0: Int): Int

public actual fun getsid(pid: PidT): PidT =
    wasiLibcFuchsiaGetsid(pid)

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSysconf")
private external fun wasiLibcFuchsiaSysconf(p0: Int): Long

public actual fun sysconf(name: CInt): CLong =
    wasiLibcFuchsiaSysconf(name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkfifo")
private external fun wasiLibcFuchsiaMkfifo(p0: Int, p1: Int): Int

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcFuchsiaMkfifo(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPselect")
private external fun wasiLibcFuchsiaPselect(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcFuchsiaPselect(nfds.toInt(), readfds.rawAddress.toInt(), writefds.rawAddress.toInt(), errorfds.rawAddress.toInt(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFseeko")
private external fun wasiLibcFuchsiaFseeko(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasiLibcFuchsiaFseeko(stream.rawAddress.toInt(), offset, whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFtello")
private external fun wasiLibcFuchsiaFtello(p0: Int): Long

public actual fun ftello(stream: MutPtr): OffT =
    wasiLibcFuchsiaFtello(stream.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcdrain")
private external fun wasiLibcFuchsiaTcdrain(p0: Int): Int

public actual fun tcdrain(fd: CInt): CInt =
    wasiLibcFuchsiaTcdrain(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCfgetispeed")
private external fun wasiLibcFuchsiaCfgetispeed(p0: Int): Int

public actual fun cfgetispeed(termios: ConstPtr): SpeedT =
    wasiLibcFuchsiaCfgetispeed(termios.rawAddress.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCfgetospeed")
private external fun wasiLibcFuchsiaCfgetospeed(p0: Int): Int

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    wasiLibcFuchsiaCfgetospeed(termios.rawAddress.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCfmakeraw")
private external fun wasiLibcFuchsiaCfmakeraw(p0: Int)

public actual fun cfmakeraw(termios: MutPtr) {
    wasiLibcFuchsiaCfmakeraw(termios.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCfsetispeed")
private external fun wasiLibcFuchsiaCfsetispeed(p0: Int, p1: Int): Int

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcFuchsiaCfsetispeed(termios.rawAddress.toInt(), speed.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCfsetospeed")
private external fun wasiLibcFuchsiaCfsetospeed(p0: Int, p1: Int): Int

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcFuchsiaCfsetospeed(termios.rawAddress.toInt(), speed.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCfsetspeed")
private external fun wasiLibcFuchsiaCfsetspeed(p0: Int, p1: Int): Int

public actual fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcFuchsiaCfsetspeed(termios.rawAddress.toInt(), speed.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcgetattr")
private external fun wasiLibcFuchsiaTcgetattr(p0: Int, p1: Int): Int

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    wasiLibcFuchsiaTcgetattr(fd.toInt(), termios.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcsetattr")
private external fun wasiLibcFuchsiaTcsetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    wasiLibcFuchsiaTcsetattr(fd.toInt(), optionalActions.toInt(), termios.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcflow")
private external fun wasiLibcFuchsiaTcflow(p0: Int, p1: Int): Int

public actual fun tcflow(fd: CInt, action: CInt): CInt =
    wasiLibcFuchsiaTcflow(fd.toInt(), action.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcflush")
private external fun wasiLibcFuchsiaTcflush(p0: Int, p1: Int): Int

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    wasiLibcFuchsiaTcflush(fd.toInt(), action.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcgetsid")
private external fun wasiLibcFuchsiaTcgetsid(p0: Int): Int

public actual fun tcgetsid(fd: CInt): PidT =
    wasiLibcFuchsiaTcgetsid(fd.toInt())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTcsendbreak")
private external fun wasiLibcFuchsiaTcsendbreak(p0: Int, p1: Int): Int

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    wasiLibcFuchsiaTcsendbreak(fd.toInt(), duration.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkstemp")
private external fun wasiLibcFuchsiaMkstemp(p0: Int): Int

public actual fun mkstemp(template: MutPtr): CInt =
    wasiLibcFuchsiaMkstemp(template.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkdtemp")
private external fun wasiLibcFuchsiaMkdtemp(p0: Int): Int

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaMkdtemp(template.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTmpnam")
private external fun wasiLibcFuchsiaTmpnam(p0: Int): Int

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaTmpnam(ptr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaOpenlog")
private external fun wasiLibcFuchsiaOpenlog(p0: Int, p1: Int, p2: Int)

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    wasiLibcFuchsiaOpenlog(ident.rawAddress.toInt(), logopt.toInt(), facility.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaCloselog")
private external fun wasiLibcFuchsiaCloselog()

public actual fun closelog() {
    wasiLibcFuchsiaCloselog()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetlogmask")
private external fun wasiLibcFuchsiaSetlogmask(p0: Int): Int

public actual fun setlogmask(maskpri: CInt): CInt =
    wasiLibcFuchsiaSetlogmask(maskpri.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSyslog")
private external fun wasiLibcFuchsiaSyslog(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long)

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcFuchsiaSyslog(priority.toInt(), message.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGrantpt")
private external fun wasiLibcFuchsiaGrantpt(p0: Int): Int

public actual fun grantpt(fd: CInt): CInt =
    wasiLibcFuchsiaGrantpt(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPosixOpenpt")
private external fun wasiLibcFuchsiaPosixOpenpt(p0: Int): Int

public actual fun posixOpenpt(flags: CInt): CInt =
    wasiLibcFuchsiaPosixOpenpt(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPtsname")
private external fun wasiLibcFuchsiaPtsname(p0: Int): Int

public actual fun ptsname(fd: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaPtsname(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUnlockpt")
private external fun wasiLibcFuchsiaUnlockpt(p0: Int): Int

public actual fun unlockpt(fd: CInt): CInt =
    wasiLibcFuchsiaUnlockpt(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFdatasync")
private external fun wasiLibcFuchsiaFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcFuchsiaFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClockGetres")
private external fun wasiLibcFuchsiaClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcFuchsiaClockGetres(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClockGettime")
private external fun wasiLibcFuchsiaClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcFuchsiaClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClockSettime")
private external fun wasiLibcFuchsiaClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcFuchsiaClockSettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDirfd")
private external fun wasiLibcFuchsiaDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcFuchsiaDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadGetattrNp")
private external fun wasiLibcFuchsiaPthreadGetattrNp(p0: Long, p1: Int): Int

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasiLibcFuchsiaPthreadGetattrNp(native.toLong(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrGetstack")
private external fun wasiLibcFuchsiaPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcFuchsiaPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMemalign")
private external fun wasiLibcFuchsiaMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetgroups")
private external fun wasiLibcFuchsiaSetgroups(p0: Long, p1: Int): Int

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    wasiLibcFuchsiaSetgroups(ngroups.toLong(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPipe2")
private external fun wasiLibcFuchsiaPipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcFuchsiaPipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaStatfs")
private external fun wasiLibcFuchsiaStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcFuchsiaStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFstatfs")
private external fun wasiLibcFuchsiaFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcFuchsiaFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMemrchr")
private external fun wasiLibcFuchsiaMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcFuchsiaMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPosixFadvise")
private external fun wasiLibcFuchsiaPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcFuchsiaPosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFutimens")
private external fun wasiLibcFuchsiaFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcFuchsiaFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUtimensat")
private external fun wasiLibcFuchsiaUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcFuchsiaUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDuplocale")
private external fun wasiLibcFuchsiaDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcFuchsiaDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFreelocale")
private external fun wasiLibcFuchsiaFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcFuchsiaFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaNewlocale")
private external fun wasiLibcFuchsiaNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcFuchsiaNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUselocale")
private external fun wasiLibcFuchsiaUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcFuchsiaUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFdopendir")
private external fun wasiLibcFuchsiaFdopendir(p0: Int): Int

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaFdopendir(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMknodat")
private external fun wasiLibcFuchsiaMknodat(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcFuchsiaMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondattrGetclock")
private external fun wasiLibcFuchsiaPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCondattrSetclock")
private external fun wasiLibcFuchsiaPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcFuchsiaPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAccept4")
private external fun wasiLibcFuchsiaAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasiLibcFuchsiaAccept4(fd.toInt(), addr.rawAddress.toInt(), len.rawAddress.toInt(), flg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPtsnameR")
private external fun wasiLibcFuchsiaPtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcFuchsiaPtsnameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClearenv")
private external fun wasiLibcFuchsiaClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcFuchsiaClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWaitid")
private external fun wasiLibcFuchsiaWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcFuchsiaWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetreuid")
private external fun wasiLibcFuchsiaSetreuid(p0: Int, p1: Int): Int

public actual fun setreuid(ruid: UidT, euid: UidT): CInt =
    wasiLibcFuchsiaSetreuid(ruid.toInt(), euid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetregid")
private external fun wasiLibcFuchsiaSetregid(p0: Int, p1: Int): Int

public actual fun setregid(rgid: GidT, egid: GidT): CInt =
    wasiLibcFuchsiaSetregid(rgid.toInt(), egid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetresuid")
private external fun wasiLibcFuchsiaGetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasiLibcFuchsiaGetresuid(ruid.rawAddress.toInt(), euid.rawAddress.toInt(), suid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetresgid")
private external fun wasiLibcFuchsiaGetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasiLibcFuchsiaGetresgid(rgid.rawAddress.toInt(), egid.rawAddress.toInt(), sgid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaAcct")
private external fun wasiLibcFuchsiaAcct(p0: Int): Int

public actual fun acct(filename: ConstPtr): CInt =
    wasiLibcFuchsiaAcct(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaBrk")
private external fun wasiLibcFuchsiaBrk(p0: Int): Int

public actual fun brk(addr: MutPtr): CInt =
    wasiLibcFuchsiaBrk(addr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetresgid")
private external fun wasiLibcFuchsiaSetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasiLibcFuchsiaSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetresuid")
private external fun wasiLibcFuchsiaSetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasiLibcFuchsiaSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaOpenpty")
private external fun wasiLibcFuchsiaOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasiLibcFuchsiaOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaExecvpe")
private external fun wasiLibcFuchsiaExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcFuchsiaExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFexecve")
private external fun wasiLibcFuchsiaFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcFuchsiaFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIoctl")
private external fun wasiLibcFuchsiaIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaLutimes")
private external fun wasiLibcFuchsiaLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcFuchsiaLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetpwent")
private external fun wasiLibcFuchsiaSetpwent()

public actual fun setpwent() {
    wasiLibcFuchsiaSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaEndpwent")
private external fun wasiLibcFuchsiaEndpwent()

public actual fun endpwent() {
    wasiLibcFuchsiaEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpwent")
private external fun wasiLibcFuchsiaGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcFuchsiaGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaShmOpen")
private external fun wasiLibcFuchsiaShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcFuchsiaShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaShmget")
private external fun wasiLibcFuchsiaShmget(p0: Int, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcFuchsiaShmget(key.toInt(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaShmat")
private external fun wasiLibcFuchsiaShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcFuchsiaShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaShmdt")
private external fun wasiLibcFuchsiaShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcFuchsiaShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaShmctl")
private external fun wasiLibcFuchsiaShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcFuchsiaShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFtok")
private external fun wasiLibcFuchsiaFtok(p0: Int, p1: Int): Int

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasiLibcFuchsiaFtok(pathname.rawAddress.toInt(), projId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemget")
private external fun wasiLibcFuchsiaSemget(p0: Int, p1: Int, p2: Int): Int

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    wasiLibcFuchsiaSemget(key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemop")
private external fun wasiLibcFuchsiaSemop(p0: Int, p1: Int, p2: Long): Int

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasiLibcFuchsiaSemop(semid.toInt(), sops.rawAddress.toInt(), nsops.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemctl")
private external fun wasiLibcFuchsiaSemctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMsgctl")
private external fun wasiLibcFuchsiaMsgctl(p0: Int, p1: Int, p2: Int): Int

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcFuchsiaMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMsgget")
private external fun wasiLibcFuchsiaMsgget(p0: Int, p1: Int): Int

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasiLibcFuchsiaMsgget(key.toInt(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMsgrcv")
private external fun wasiLibcFuchsiaMsgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasiLibcFuchsiaMsgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMsgsnd")
private external fun wasiLibcFuchsiaMsgsnd(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasiLibcFuchsiaMsgsnd(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMprotect")
private external fun wasiLibcFuchsiaMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcFuchsiaMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaErrnoLocation")
private external fun wasiLibcFuchsiaErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcFuchsiaErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFallocate")
private external fun wasiLibcFuchsiaFallocate(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcFuchsiaFallocate(fd.toInt(), mode.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPosixFallocate")
private external fun wasiLibcFuchsiaPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcFuchsiaPosixFallocate(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaReadahead")
private external fun wasiLibcFuchsiaReadahead(p0: Int, p1: Long, p2: Long): Long

public actual fun readahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT =
    wasiLibcFuchsiaReadahead(fd.toInt(), offset, count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSignalfd")
private external fun wasiLibcFuchsiaSignalfd(p0: Int, p1: Int, p2: Int): Int

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    wasiLibcFuchsiaSignalfd(fd.toInt(), mask.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTimerfdCreate")
private external fun wasiLibcFuchsiaTimerfdCreate(p0: Int, p1: Int): Int

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    wasiLibcFuchsiaTimerfdCreate(clockid.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTimerfdGettime")
private external fun wasiLibcFuchsiaTimerfdGettime(p0: Int, p1: Int): Int

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasiLibcFuchsiaTimerfdGettime(fd.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTimerfdSettime")
private external fun wasiLibcFuchsiaTimerfdSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcFuchsiaTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPwritev")
private external fun wasiLibcFuchsiaPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcFuchsiaPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPreadv")
private external fun wasiLibcFuchsiaPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcFuchsiaPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaQuotactl")
private external fun wasiLibcFuchsiaQuotactl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun quotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt =
    wasiLibcFuchsiaQuotactl(cmd.toInt(), special.rawAddress.toInt(), id.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDup3")
private external fun wasiLibcFuchsiaDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasiLibcFuchsiaDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkostemp")
private external fun wasiLibcFuchsiaMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcFuchsiaMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkostemps")
private external fun wasiLibcFuchsiaMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcFuchsiaMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigtimedwait")
private external fun wasiLibcFuchsiaSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcFuchsiaSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigwaitinfo")
private external fun wasiLibcFuchsiaSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcFuchsiaSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaNlLanginfoL")
private external fun wasiLibcFuchsiaNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasiLibcFuchsiaNlLanginfoL(item.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetnameinfo")
private external fun wasiLibcFuchsiaGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcFuchsiaGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaReboot")
private external fun wasiLibcFuchsiaReboot(p0: Int): Int

public actual fun reboot(howTo: CInt): CInt =
    wasiLibcFuchsiaReboot(howTo.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetfsgid")
private external fun wasiLibcFuchsiaSetfsgid(p0: Int): Int

public actual fun setfsgid(gid: GidT): CInt =
    wasiLibcFuchsiaSetfsgid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetfsuid")
private external fun wasiLibcFuchsiaSetfsuid(p0: Int): Int

public actual fun setfsuid(uid: UidT): CInt =
    wasiLibcFuchsiaSetfsuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkfifoat")
private external fun wasiLibcFuchsiaMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcFuchsiaMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIfNameindex")
private external fun wasiLibcFuchsiaIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcFuchsiaIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaIfFreenameindex")
private external fun wasiLibcFuchsiaIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcFuchsiaIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSyncFileRange")
private external fun wasiLibcFuchsiaSyncFileRange(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun syncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt =
    wasiLibcFuchsiaSyncFileRange(fd.toInt(), offset, nbytes, flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetifaddrs")
private external fun wasiLibcFuchsiaGetifaddrs(p0: Int): Int

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasiLibcFuchsiaGetifaddrs(ifap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFreeifaddrs")
private external fun wasiLibcFuchsiaFreeifaddrs(p0: Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    wasiLibcFuchsiaFreeifaddrs(ifa.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGlob")
private external fun wasiLibcFuchsiaGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcFuchsiaGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGlobfree")
private external fun wasiLibcFuchsiaGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcFuchsiaGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPosixMadvise")
private external fun wasiLibcFuchsiaPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcFuchsiaPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaShmUnlink")
private external fun wasiLibcFuchsiaShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcFuchsiaShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSeekdir")
private external fun wasiLibcFuchsiaSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcFuchsiaSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTelldir")
private external fun wasiLibcFuchsiaTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcFuchsiaTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMadvise")
private external fun wasiLibcFuchsiaMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcFuchsiaMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMsync")
private external fun wasiLibcFuchsiaMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcFuchsiaMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRecvfrom")
private external fun wasiLibcFuchsiaRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcFuchsiaRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMkstemps")
private external fun wasiLibcFuchsiaMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcFuchsiaMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFutimes")
private external fun wasiLibcFuchsiaFutimes(p0: Int, p1: Int): Int

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasiLibcFuchsiaFutimes(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaNlLanginfo")
private external fun wasiLibcFuchsiaNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcFuchsiaNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaBind")
private external fun wasiLibcFuchsiaBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcFuchsiaBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaWritev")
private external fun wasiLibcFuchsiaWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcFuchsiaWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaReadv")
private external fun wasiLibcFuchsiaReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcFuchsiaReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSendmsg")
private external fun wasiLibcFuchsiaSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcFuchsiaSendmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRecvmsg")
private external fun wasiLibcFuchsiaRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcFuchsiaRecvmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetdomainname")
private external fun wasiLibcFuchsiaGetdomainname(p0: Int, p1: Long): Int

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasiLibcFuchsiaGetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetdomainname")
private external fun wasiLibcFuchsiaSetdomainname(p0: Int, p1: Long): Int

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcFuchsiaSetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaVhangup")
private external fun wasiLibcFuchsiaVhangup(): Int

public actual fun vhangup(): CInt =
    wasiLibcFuchsiaVhangup().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSendmmsg")
private external fun wasiLibcFuchsiaSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasiLibcFuchsiaSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaRecvmmsg")
private external fun wasiLibcFuchsiaRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasiLibcFuchsiaRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSync")
private external fun wasiLibcFuchsiaSync()

public actual fun sync() {
    wasiLibcFuchsiaSync()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSyscall")
private external fun wasiLibcFuchsiaSyscall(p0: Long, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Long

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    wasiLibcFuchsiaSyscall(num.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedGetaffinity")
private external fun wasiLibcFuchsiaSchedGetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcFuchsiaSchedGetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedSetaffinity")
private external fun wasiLibcFuchsiaSchedSetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcFuchsiaSchedSetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUmount")
private external fun wasiLibcFuchsiaUmount(p0: Int): Int

public actual fun umount(target: ConstPtr): CInt =
    wasiLibcFuchsiaUmount(target.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedGetPriorityMax")
private external fun wasiLibcFuchsiaSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcFuchsiaSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaTee")
private external fun wasiLibcFuchsiaTee(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    wasiLibcFuchsiaTee(fdIn.toInt(), fdOut.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSettimeofday")
private external fun wasiLibcFuchsiaSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcFuchsiaSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSplice")
private external fun wasiLibcFuchsiaSplice(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int): Long

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasiLibcFuchsiaSplice(fdIn.toInt(), offIn.rawAddress.toInt(), fdOut.toInt(), offOut.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaEventfd")
private external fun wasiLibcFuchsiaEventfd(p0: Int, p1: Int): Int

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasiLibcFuchsiaEventfd(initval.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedRrGetInterval")
private external fun wasiLibcFuchsiaSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasiLibcFuchsiaSchedRrGetInterval(pid, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemTimedwait")
private external fun wasiLibcFuchsiaSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcFuchsiaSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemGetvalue")
private external fun wasiLibcFuchsiaSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcFuchsiaSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedSetparam")
private external fun wasiLibcFuchsiaSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcFuchsiaSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSwapoff")
private external fun wasiLibcFuchsiaSwapoff(p0: Int): Int

public actual fun swapoff(puath: ConstPtr): CInt =
    wasiLibcFuchsiaSwapoff(puath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaVmsplice")
private external fun wasiLibcFuchsiaVmsplice(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    wasiLibcFuchsiaVmsplice(fd.toInt(), iov.rawAddress.toInt(), nrSegs.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaMount")
private external fun wasiLibcFuchsiaMount(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    wasiLibcFuchsiaMount(src.rawAddress.toInt(), target.rawAddress.toInt(), fstype.rawAddress.toInt(), flags.toLong(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPersonality")
private external fun wasiLibcFuchsiaPersonality(p0: Long): Int

public actual fun personality(persona: CUlong): CInt =
    wasiLibcFuchsiaPersonality(persona.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedGetparam")
private external fun wasiLibcFuchsiaSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcFuchsiaSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPpoll")
private external fun wasiLibcFuchsiaPpoll(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcFuchsiaPpoll(fds.rawAddress.toInt(), nfds.toLong(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadMutexTimedlock")
private external fun wasiLibcFuchsiaPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcFuchsiaPthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClone")
private external fun wasiLibcFuchsiaClone(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long, p6: Long, p7: Long, p8: Long): Int

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    wasiLibcFuchsiaClone(cb.rawAddress.toInt(), childStack.rawAddress.toInt(), flags.toInt(), arg.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedGetscheduler")
private external fun wasiLibcFuchsiaSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcFuchsiaSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaClockNanosleep")
private external fun wasiLibcFuchsiaClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcFuchsiaClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrGetguardsize")
private external fun wasiLibcFuchsiaPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcFuchsiaPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAttrSetguardsize")
private external fun wasiLibcFuchsiaPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcFuchsiaPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSethostname")
private external fun wasiLibcFuchsiaSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcFuchsiaSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedGetPriorityMin")
private external fun wasiLibcFuchsiaSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcFuchsiaSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaUmount2")
private external fun wasiLibcFuchsiaUmount2(p0: Int, p1: Int): Int

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    wasiLibcFuchsiaUmount2(target.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSwapon")
private external fun wasiLibcFuchsiaSwapon(p0: Int, p1: Int): Int

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    wasiLibcFuchsiaSwapon(path.rawAddress.toInt(), swapflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSchedSetscheduler")
private external fun wasiLibcFuchsiaSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcFuchsiaSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigsuspend")
private external fun wasiLibcFuchsiaSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcFuchsiaSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgrgidR")
private external fun wasiLibcFuchsiaGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcFuchsiaGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigaltstack")
private external fun wasiLibcFuchsiaSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcFuchsiaSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemClose")
private external fun wasiLibcFuchsiaSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcFuchsiaSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetdtablesize")
private external fun wasiLibcFuchsiaGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcFuchsiaGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgrnamR")
private external fun wasiLibcFuchsiaGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcFuchsiaGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaInitgroups")
private external fun wasiLibcFuchsiaInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasiLibcFuchsiaInitgroups(user.rawAddress.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadSigmask")
private external fun wasiLibcFuchsiaPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcFuchsiaPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemOpen")
private external fun wasiLibcFuchsiaSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcFuchsiaSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgrnam")
private external fun wasiLibcFuchsiaGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCancel")
private external fun wasiLibcFuchsiaPthreadCancel(p0: Long): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcFuchsiaPthreadCancel(thread.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadKill")
private external fun wasiLibcFuchsiaPthreadKill(p0: Long, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcFuchsiaPthreadKill(thread.toLong(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSemUnlink")
private external fun wasiLibcFuchsiaSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcFuchsiaSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDaemon")
private external fun wasiLibcFuchsiaDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcFuchsiaDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpwnamR")
private external fun wasiLibcFuchsiaGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcFuchsiaGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetpwuidR")
private external fun wasiLibcFuchsiaGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcFuchsiaGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSigwait")
private external fun wasiLibcFuchsiaSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcFuchsiaSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadAtfork")
private external fun wasiLibcFuchsiaPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcFuchsiaPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgrgid")
private external fun wasiLibcFuchsiaGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcFuchsiaGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaSetgrent")
private external fun wasiLibcFuchsiaSetgrent()

public actual fun setgrent() {
    wasiLibcFuchsiaSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaEndgrent")
private external fun wasiLibcFuchsiaEndgrent()

public actual fun endgrent() {
    wasiLibcFuchsiaEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgrent")
private external fun wasiLibcFuchsiaGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcFuchsiaGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaGetgrouplist")
private external fun wasiLibcFuchsiaGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcFuchsiaGetgrouplist(user.rawAddress.toInt(), group.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPopen")
private external fun wasiLibcFuchsiaPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcFuchsiaPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcFuchsiaFaccessat")
private external fun wasiLibcFuchsiaFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcFuchsiaFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaPthreadCreate")
private external fun wasiLibcFuchsiaPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcFuchsiaPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcFuchsiaDlIteratePhdr")
private external fun wasiLibcFuchsiaDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcFuchsiaDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()
