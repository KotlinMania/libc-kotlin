@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.vxworks

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.vxworks.aarch64.WcharT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcVxworksIsalnum")
private external fun wasiLibcVxworksIsalnum(p0: Int): Int

public actual fun isalnum(c: CInt): CInt =
    wasiLibcVxworksIsalnum(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsalpha")
private external fun wasiLibcVxworksIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcVxworksIsalpha(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIscntrl")
private external fun wasiLibcVxworksIscntrl(p0: Int): Int

public actual fun iscntrl(c: CInt): CInt =
    wasiLibcVxworksIscntrl(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsdigit")
private external fun wasiLibcVxworksIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcVxworksIsdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsgraph")
private external fun wasiLibcVxworksIsgraph(p0: Int): Int

public actual fun isgraph(c: CInt): CInt =
    wasiLibcVxworksIsgraph(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIslower")
private external fun wasiLibcVxworksIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcVxworksIslower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsprint")
private external fun wasiLibcVxworksIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcVxworksIsprint(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIspunct")
private external fun wasiLibcVxworksIspunct(p0: Int): Int

public actual fun ispunct(c: CInt): CInt =
    wasiLibcVxworksIspunct(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsspace")
private external fun wasiLibcVxworksIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcVxworksIsspace(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsupper")
private external fun wasiLibcVxworksIsupper(p0: Int): Int

public actual fun isupper(c: CInt): CInt =
    wasiLibcVxworksIsupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsxdigit")
private external fun wasiLibcVxworksIsxdigit(p0: Int): Int

public actual fun isxdigit(c: CInt): CInt =
    wasiLibcVxworksIsxdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsblank")
private external fun wasiLibcVxworksIsblank(p0: Int): Int

public actual fun isblank(c: CInt): CInt =
    wasiLibcVxworksIsblank(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTolower")
private external fun wasiLibcVxworksTolower(p0: Int): Int

public actual fun tolower(c: CInt): CInt =
    wasiLibcVxworksTolower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksToupper")
private external fun wasiLibcVxworksToupper(p0: Int): Int

public actual fun toupper(c: CInt): CInt =
    wasiLibcVxworksToupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFopen")
private external fun wasiLibcVxworksFopen(p0: Int, p1: Int): Int

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksFopen(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksFreopen")
private external fun wasiLibcVxworksFreopen(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksFreopen(filename.rawAddress.toInt(), mode.rawAddress.toInt(), file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksFflush")
private external fun wasiLibcVxworksFflush(p0: Int): Int

public actual fun fflush(file: MutPtr): CInt =
    wasiLibcVxworksFflush(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFclose")
private external fun wasiLibcVxworksFclose(p0: Int): Int

public actual fun fclose(file: MutPtr): CInt =
    wasiLibcVxworksFclose(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRemove")
private external fun wasiLibcVxworksRemove(p0: Int): Int

public actual fun remove(filename: ConstPtr): CInt =
    wasiLibcVxworksRemove(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRename")
private external fun wasiLibcVxworksRename(p0: Int, p1: Int): Int

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasiLibcVxworksRename(oldname.rawAddress.toInt(), newname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTmpfile")
private external fun wasiLibcVxworksTmpfile(): Int

public actual fun tmpfile(): MutPtr =
    MutPtr(wasiLibcVxworksTmpfile().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksSetvbuf")
private external fun wasiLibcVxworksSetvbuf(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasiLibcVxworksSetvbuf(stream.rawAddress.toInt(), buffer.rawAddress.toInt(), mode.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetbuf")
private external fun wasiLibcVxworksSetbuf(p0: Int, p1: Int)

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasiLibcVxworksSetbuf(stream.rawAddress.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcVxworksGetchar")
private external fun wasiLibcVxworksGetchar(): Int

public actual fun getchar(): CInt =
    wasiLibcVxworksGetchar().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPutchar")
private external fun wasiLibcVxworksPutchar(p0: Int): Int

public actual fun putchar(c: CInt): CInt =
    wasiLibcVxworksPutchar(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFgetc")
private external fun wasiLibcVxworksFgetc(p0: Int): Int

public actual fun fgetc(stream: MutPtr): CInt =
    wasiLibcVxworksFgetc(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFgets")
private external fun wasiLibcVxworksFgets(p0: Int, p1: Int, p2: Int): Int

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksFgets(buf.rawAddress.toInt(), n.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksFputc")
private external fun wasiLibcVxworksFputc(p0: Int, p1: Int): Int

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasiLibcVxworksFputc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFputs")
private external fun wasiLibcVxworksFputs(p0: Int, p1: Int): Int

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasiLibcVxworksFputs(s.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPuts")
private external fun wasiLibcVxworksPuts(p0: Int): Int

public actual fun puts(s: ConstPtr): CInt =
    wasiLibcVxworksPuts(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUngetc")
private external fun wasiLibcVxworksUngetc(p0: Int, p1: Int): Int

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasiLibcVxworksUngetc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFread")
private external fun wasiLibcVxworksFread(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcVxworksFread(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksFwrite")
private external fun wasiLibcVxworksFwrite(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcVxworksFwrite(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksFseek")
private external fun wasiLibcVxworksFseek(p0: Int, p1: Long, p2: Int): Int

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasiLibcVxworksFseek(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFtell")
private external fun wasiLibcVxworksFtell(p0: Int): Long

public actual fun ftell(stream: MutPtr): CLong =
    wasiLibcVxworksFtell(stream.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcVxworksRewind")
private external fun wasiLibcVxworksRewind(p0: Int)

public actual fun rewind(stream: MutPtr) {
    wasiLibcVxworksRewind(stream.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcVxworksFgetpos")
private external fun wasiLibcVxworksFgetpos(p0: Int, p1: Int): Int

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasiLibcVxworksFgetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFsetpos")
private external fun wasiLibcVxworksFsetpos(p0: Int, p1: Int): Int

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasiLibcVxworksFsetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFeof")
private external fun wasiLibcVxworksFeof(p0: Int): Int

public actual fun feof(stream: MutPtr): CInt =
    wasiLibcVxworksFeof(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFerror")
private external fun wasiLibcVxworksFerror(p0: Int): Int

public actual fun ferror(stream: MutPtr): CInt =
    wasiLibcVxworksFerror(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPerror")
private external fun wasiLibcVxworksPerror(p0: Int)

public actual fun perror(s: ConstPtr) {
    wasiLibcVxworksPerror(s.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcVxworksAtof")
private external fun wasiLibcVxworksAtof(p0: Int): Double

public actual fun atof(s: ConstPtr): CDouble =
    wasiLibcVxworksAtof(s.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcVxworksAtoi")
private external fun wasiLibcVxworksAtoi(p0: Int): Int

public actual fun atoi(s: ConstPtr): CInt =
    wasiLibcVxworksAtoi(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksAtol")
private external fun wasiLibcVxworksAtol(p0: Int): Long

public actual fun atol(s: ConstPtr): CLong =
    wasiLibcVxworksAtol(s.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcVxworksAtoll")
private external fun wasiLibcVxworksAtoll(p0: Int): Long

public actual fun atoll(s: ConstPtr): CLonglong =
    wasiLibcVxworksAtoll(s.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrtod")
private external fun wasiLibcVxworksStrtod(p0: Int, p1: Int): Double

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasiLibcVxworksStrtod(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrtof")
private external fun wasiLibcVxworksStrtof(p0: Int, p1: Int): Float

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasiLibcVxworksStrtof(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrtol")
private external fun wasiLibcVxworksStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasiLibcVxworksStrtol(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrtoll")
private external fun wasiLibcVxworksStrtoll(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasiLibcVxworksStrtoll(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrtoul")
private external fun wasiLibcVxworksStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasiLibcVxworksStrtoul(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrtoull")
private external fun wasiLibcVxworksStrtoull(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasiLibcVxworksStrtoull(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksCalloc")
private external fun wasiLibcVxworksCalloc(p0: Long, p1: Long): Int

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksCalloc(nobj.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksMalloc")
private external fun wasiLibcVxworksMalloc(p0: Long): Int

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksMalloc(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksRealloc")
private external fun wasiLibcVxworksRealloc(p0: Int, p1: Long): Int

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksRealloc(p.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksFree")
private external fun wasiLibcVxworksFree(p0: Int)

public actual fun free(p: MutPtr) {
    wasiLibcVxworksFree(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcVxworksAbort")
private external fun wasiLibcVxworksAbort()

public actual fun abort(): Nothing {
    wasiLibcVxworksAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcVxworksExit")
private external fun wasiLibcVxworksExit(p0: Int)

public actual fun exit(status: CInt): Nothing {
    wasiLibcVxworksExit(status.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcVxworksAtexit")
private external fun wasiLibcVxworksAtexit(p0: Int): Int

public actual fun atexit(cb: CFnPtr): CInt =
    wasiLibcVxworksAtexit(cb.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSystem")
private external fun wasiLibcVxworksSystem(p0: Int): Int

public actual fun system(s: ConstPtr): CInt =
    wasiLibcVxworksSystem(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetenv")
private external fun wasiLibcVxworksGetenv(p0: Int): Int

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksGetenv(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksCfgetospeed")
private external fun wasiLibcVxworksCfgetospeed(p0: Int): Int

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    wasiLibcVxworksCfgetospeed(termios.rawAddress.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcVxworksCfmakeraw")
private external fun wasiLibcVxworksCfmakeraw(p0: Int): Int

public actual fun cfmakeraw(termios: MutPtr): CInt =
    wasiLibcVxworksCfmakeraw(termios.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksCfsetispeed")
private external fun wasiLibcVxworksCfsetispeed(p0: Int, p1: Int): Int

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcVxworksCfsetispeed(termios.rawAddress.toInt(), speed.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksCfsetospeed")
private external fun wasiLibcVxworksCfsetospeed(p0: Int, p1: Int): Int

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcVxworksCfsetospeed(termios.rawAddress.toInt(), speed.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrcpy")
private external fun wasiLibcVxworksStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksStrcpy(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrncpy")
private external fun wasiLibcVxworksStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksStrncpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrcat")
private external fun wasiLibcVxworksStrcat(p0: Int, p1: Int): Int

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksStrcat(s.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrncat")
private external fun wasiLibcVxworksStrncat(p0: Int, p1: Int, p2: Long): Int

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksStrncat(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrcmp")
private external fun wasiLibcVxworksStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcVxworksStrcmp(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrncmp")
private external fun wasiLibcVxworksStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcVxworksStrncmp(cs.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrcoll")
private external fun wasiLibcVxworksStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcVxworksStrcoll(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrchr")
private external fun wasiLibcVxworksStrchr(p0: Int, p1: Int): Int

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcVxworksStrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrrchr")
private external fun wasiLibcVxworksStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcVxworksStrrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrspn")
private external fun wasiLibcVxworksStrspn(p0: Int, p1: Int): Long

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcVxworksStrspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrcspn")
private external fun wasiLibcVxworksStrcspn(p0: Int, p1: Int): Long

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcVxworksStrcspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrdup")
private external fun wasiLibcVxworksStrdup(p0: Int): Int

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksStrdup(cs.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrpbrk")
private external fun wasiLibcVxworksStrpbrk(p0: Int, p1: Int): Int

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksStrpbrk(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrstr")
private external fun wasiLibcVxworksStrstr(p0: Int, p1: Int): Int

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksStrstr(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrcasecmp")
private external fun wasiLibcVxworksStrcasecmp(p0: Int, p1: Int): Int

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasiLibcVxworksStrcasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrncasecmp")
private external fun wasiLibcVxworksStrncasecmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasiLibcVxworksStrncasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrlen")
private external fun wasiLibcVxworksStrlen(p0: Int): Long

public actual fun strlen(cs: ConstPtr): SizeT =
    wasiLibcVxworksStrlen(cs.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrnlen")
private external fun wasiLibcVxworksStrnlen(p0: Int, p1: Long): Long

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    wasiLibcVxworksStrnlen(cs.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrerror")
private external fun wasiLibcVxworksStrerror(p0: Int): Int

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasiLibcVxworksStrerror(n.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrtok")
private external fun wasiLibcVxworksStrtok(p0: Int, p1: Int): Int

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksStrtok(s.rawAddress.toInt(), t.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksStrxfrm")
private external fun wasiLibcVxworksStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasiLibcVxworksStrxfrm(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksWcslen")
private external fun wasiLibcVxworksWcslen(p0: Int): Long

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasiLibcVxworksWcslen(buf.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksWcstombs")
private external fun wasiLibcVxworksWcstombs(p0: Int, p1: Int, p2: Long): Long

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasiLibcVxworksWcstombs(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksMemchr")
private external fun wasiLibcVxworksMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksMemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksWmemchr")
private external fun wasiLibcVxworksWmemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksWmemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksMemcmp")
private external fun wasiLibcVxworksMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcVxworksMemcmp(cx.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMemcpy")
private external fun wasiLibcVxworksMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksMemcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksMemccpy")
private external fun wasiLibcVxworksMemccpy(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksMemccpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksMemmove")
private external fun wasiLibcVxworksMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksMemmove(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksMemset")
private external fun wasiLibcVxworksMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksMemset(dest.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksAlignedAlloc")
private external fun wasiLibcVxworksAlignedAlloc(p0: Long, p1: Long): Int

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksAlignedAlloc(alignment.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksUname")
private external fun wasiLibcVxworksUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcVxworksUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTimes")
private external fun wasiLibcVxworksTimes(p0: Int): Long

public actual fun times(buf: MutPtr): ClockT =
    wasiLibcVxworksTimes(buf.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcVxworksTcflush")
private external fun wasiLibcVxworksTcflush(p0: Int, p1: Int): Int

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    wasiLibcVxworksTcflush(fd.toInt(), action.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPclose")
private external fun wasiLibcVxworksPclose(p0: Int): Int

public actual fun pclose(stream: MutPtr): CInt =
    wasiLibcVxworksPclose(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMkdtemp")
private external fun wasiLibcVxworksMkdtemp(p0: Int): Int

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksMkdtemp(template.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksLinkat")
private external fun wasiLibcVxworksLinkat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcVxworksLinkat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUnlinkat")
private external fun wasiLibcVxworksUnlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasiLibcVxworksUnlinkat(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetprotobyname")
private external fun wasiLibcVxworksGetprotobyname(p0: Int): Int

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksGetprotobyname(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksGetprotobynumber")
private external fun wasiLibcVxworksGetprotobynumber(p0: Int): Int

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(wasiLibcVxworksGetprotobynumber(proto.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksGetservbyname")
private external fun wasiLibcVxworksGetservbyname(p0: Int, p1: Int): Int

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksGetservbyname(name.rawAddress.toInt(), proto.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksFchownat")
private external fun wasiLibcVxworksFchownat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    wasiLibcVxworksFchownat(dirfd.toInt(), pathname.rawAddress.toInt(), owner.toInt(), group.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFprintf")
private external fun wasiLibcVxworksFprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksFprintf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPrintf")
private external fun wasiLibcVxworksPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksPrintf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSnprintf")
private external fun wasiLibcVxworksSnprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksSnprintf(s.rawAddress.toInt(), n.toLong(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSprintf")
private external fun wasiLibcVxworksSprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksSprintf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFscanf")
private external fun wasiLibcVxworksFscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksFscanf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksScanf")
private external fun wasiLibcVxworksScanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksScanf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSscanf")
private external fun wasiLibcVxworksSscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksSscanf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetcharUnlocked")
private external fun wasiLibcVxworksGetcharUnlocked(): Int

public actual fun getcharUnlocked(): CInt =
    wasiLibcVxworksGetcharUnlocked().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPutcharUnlocked")
private external fun wasiLibcVxworksPutcharUnlocked(p0: Int): Int

public actual fun putcharUnlocked(c: CInt): CInt =
    wasiLibcVxworksPutcharUnlocked(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStat")
private external fun wasiLibcVxworksStat(p0: Int, p1: Int): Int

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcVxworksStat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFdopen")
private external fun wasiLibcVxworksFdopen(p0: Int, p1: Int): Int

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksFdopen(fd.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksFileno")
private external fun wasiLibcVxworksFileno(p0: Int): Int

public actual fun fileno(stream: MutPtr): CInt =
    wasiLibcVxworksFileno(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksCreat")
private external fun wasiLibcVxworksCreat(p0: Int, p1: Int): Int

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcVxworksCreat(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRewinddir")
private external fun wasiLibcVxworksRewinddir(p0: Int)

public actual fun rewinddir(dirp: MutPtr) {
    wasiLibcVxworksRewinddir(dirp.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcVxworksFchown")
private external fun wasiLibcVxworksFchown(p0: Int, p1: Int, p2: Int): Int

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    wasiLibcVxworksFchown(fd.toInt(), owner.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksAccess")
private external fun wasiLibcVxworksAccess(p0: Int, p1: Int): Int

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasiLibcVxworksAccess(path.rawAddress.toInt(), amode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksAlarm")
private external fun wasiLibcVxworksAlarm(p0: Int): Int

public actual fun alarm(seconds: CUint): CUint =
    wasiLibcVxworksAlarm(seconds.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcVxworksFchdir")
private external fun wasiLibcVxworksFchdir(p0: Int): Int

public actual fun fchdir(dirfd: CInt): CInt =
    wasiLibcVxworksFchdir(dirfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksChown")
private external fun wasiLibcVxworksChown(p0: Int, p1: Int, p2: Int): Int

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasiLibcVxworksChown(path.rawAddress.toInt(), uid.toInt(), gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFpathconf")
private external fun wasiLibcVxworksFpathconf(p0: Int, p1: Int): Long

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasiLibcVxworksFpathconf(filedes.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetegid")
private external fun wasiLibcVxworksGetegid(): Int

public actual fun getegid(): GidT =
    wasiLibcVxworksGetegid().toCUshort()

@kotlin.wasm.WasmImport("libc", "libcVxworksGeteuid")
private external fun wasiLibcVxworksGeteuid(): Int

public actual fun geteuid(): UidT =
    wasiLibcVxworksGeteuid().toCUshort()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetgroups")
private external fun wasiLibcVxworksGetgroups(p0: Int, p1: Int): Int

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    wasiLibcVxworksGetgroups(ngroupsMax.toInt(), groups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetlogin")
private external fun wasiLibcVxworksGetlogin(): Int

public actual fun getlogin(): MutPtr =
    MutPtr(wasiLibcVxworksGetlogin().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksGetopt")
private external fun wasiLibcVxworksGetopt(p0: Int, p1: Int, p2: Int): Int

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasiLibcVxworksGetopt(argc.toInt(), argv.rawAddress.toInt(), optstr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPathconf")
private external fun wasiLibcVxworksPathconf(p0: Int, p1: Int): Long

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasiLibcVxworksPathconf(path.rawAddress.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcVxworksPause")
private external fun wasiLibcVxworksPause(): Int

public actual fun pause(): CInt =
    wasiLibcVxworksPause().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSeteuid")
private external fun wasiLibcVxworksSeteuid(p0: Int): Int

public actual fun seteuid(uid: UidT): CInt =
    wasiLibcVxworksSeteuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetegid")
private external fun wasiLibcVxworksSetegid(p0: Int): Int

public actual fun setegid(gid: GidT): CInt =
    wasiLibcVxworksSetegid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSleep")
private external fun wasiLibcVxworksSleep(p0: Int): Int

public actual fun sleep(secs: CUint): CUint =
    wasiLibcVxworksSleep(secs.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcVxworksTtyname")
private external fun wasiLibcVxworksTtyname(p0: Int): Int

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(wasiLibcVxworksTtyname(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksWait")
private external fun wasiLibcVxworksWait(p0: Int): Int

public actual fun wait(status: MutPtr): PidT =
    wasiLibcVxworksWait(status.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUmask")
private external fun wasiLibcVxworksUmask(p0: Int): Int

public actual fun umask(mask: ModeT): ModeT =
    wasiLibcVxworksUmask(mask.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMlock")
private external fun wasiLibcVxworksMlock(p0: Int, p1: Long): Int

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcVxworksMlock(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMlockall")
private external fun wasiLibcVxworksMlockall(p0: Int): Int

public actual fun mlockall(flags: CInt): CInt =
    wasiLibcVxworksMlockall(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMunlock")
private external fun wasiLibcVxworksMunlock(p0: Int, p1: Long): Int

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcVxworksMunlock(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMunlockall")
private external fun wasiLibcVxworksMunlockall(): Int

public actual fun munlockall(): CInt =
    wasiLibcVxworksMunlockall().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMmap")
private external fun wasiLibcVxworksMmap(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasiLibcVxworksMmap(addr.rawAddress.toInt(), len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksMunmap")
private external fun wasiLibcVxworksMunmap(p0: Int, p1: Long): Int

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasiLibcVxworksMunmap(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMprotect")
private external fun wasiLibcVxworksMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcVxworksMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMsync")
private external fun wasiLibcVxworksMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcVxworksMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTruncate")
private external fun wasiLibcVxworksTruncate(p0: Int, p1: Long): Int

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    wasiLibcVxworksTruncate(path.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksShmOpen")
private external fun wasiLibcVxworksShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcVxworksShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksShmUnlink")
private external fun wasiLibcVxworksShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcVxworksShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGettimeofday")
private external fun wasiLibcVxworksGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcVxworksGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadExit")
private external fun wasiLibcVxworksPthreadExit(p0: Int)

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasiLibcVxworksPthreadExit(value.rawAddress.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrSetdetachstate")
private external fun wasiLibcVxworksPthreadAttrSetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasiLibcVxworksPthreadAttrSetdetachstate(attr.rawAddress.toInt(), state.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadEqual")
private external fun wasiLibcVxworksPthreadEqual(p0: Long, p1: Long): Int

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasiLibcVxworksPthreadEqual(t1.toLong(), t2.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksStrerrorR")
private external fun wasiLibcVxworksStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcVxworksStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigaddset")
private external fun wasiLibcVxworksSigaddset(p0: Int, p1: Int): Int

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasiLibcVxworksSigaddset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigaction")
private external fun wasiLibcVxworksSigaction(p0: Int, p1: Int, p2: Int): Int

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    wasiLibcVxworksSigaction(signum.toInt(), act.rawAddress.toInt(), oldact.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUtimes")
private external fun wasiLibcVxworksUtimes(p0: Int, p1: Int): Int

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    wasiLibcVxworksUtimes(filename.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFutimens")
private external fun wasiLibcVxworksFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcVxworksFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUtimensat")
private external fun wasiLibcVxworksUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcVxworksUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksDlopen")
private external fun wasiLibcVxworksDlopen(p0: Int, p1: Int): Int

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasiLibcVxworksDlopen(filename.rawAddress.toInt(), flag.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksDlerror")
private external fun wasiLibcVxworksDlerror(): Int

public actual fun dlerror(): MutPtr =
    MutPtr(wasiLibcVxworksDlerror().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksDlsym")
private external fun wasiLibcVxworksDlsym(p0: Int, p1: Int): Int

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksDlsym(handle.rawAddress.toInt(), symbol.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksDlclose")
private external fun wasiLibcVxworksDlclose(p0: Int): Int

public actual fun dlclose(handle: MutPtr): CInt =
    wasiLibcVxworksDlclose(handle.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksDladdr")
private external fun wasiLibcVxworksDladdr(p0: Int, p1: Int): Int

public actual fun dladdr(addr: MutPtr, info: MutPtr): CInt =
    wasiLibcVxworksDladdr(addr.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGmtimeR")
private external fun wasiLibcVxworksGmtimeR(p0: Int, p1: Int): Int

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksGmtimeR(timeP.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksLocaltimeR")
private external fun wasiLibcVxworksLocaltimeR(p0: Int, p1: Int): Int

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksLocaltimeR(timeP.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksMktime")
private external fun wasiLibcVxworksMktime(p0: Int): Long

public actual fun mktime(tm: MutPtr): TimeT =
    wasiLibcVxworksMktime(tm.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksTime")
private external fun wasiLibcVxworksTime(p0: Int): Long

public actual fun time(time: MutPtr): TimeT =
    wasiLibcVxworksTime(time.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksGmtime")
private external fun wasiLibcVxworksGmtime(p0: Int): Int

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksGmtime(timeP.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksLocaltime")
private external fun wasiLibcVxworksLocaltime(p0: Int): Int

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksLocaltime(timeP.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksTimegm")
private external fun wasiLibcVxworksTimegm(p0: Int): Long

public actual fun timegm(tm: MutPtr): TimeT =
    wasiLibcVxworksTimegm(tm.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksDifftime")
private external fun wasiLibcVxworksDifftime(p0: Long, p1: Long): Double

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    wasiLibcVxworksDifftime(time1.toLong(), time0.toLong()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcVxworksGethostname")
private external fun wasiLibcVxworksGethostname(p0: Int, p1: Long): Int

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    wasiLibcVxworksGethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUsleep")
private external fun wasiLibcVxworksUsleep(p0: Long): Int

public actual fun usleep(secs: UsecondsT): CInt =
    wasiLibcVxworksUsleep(secs.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPutenv")
private external fun wasiLibcVxworksPutenv(p0: Int): Int

public actual fun putenv(string: MutPtr): CInt =
    wasiLibcVxworksPutenv(string.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetlocale")
private external fun wasiLibcVxworksSetlocale(p0: Int, p1: Int): Int

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksSetlocale(category.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksLocaleconv")
private external fun wasiLibcVxworksLocaleconv(): Int

public actual fun localeconv(): MutPtr =
    MutPtr(wasiLibcVxworksLocaleconv().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksSigprocmask")
private external fun wasiLibcVxworksSigprocmask(p0: Int, p1: Int, p2: Int): Int

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcVxworksSigprocmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigpending")
private external fun wasiLibcVxworksSigpending(p0: Int): Int

public actual fun sigpending(set: MutPtr): CInt =
    wasiLibcVxworksSigpending(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMkfifo")
private external fun wasiLibcVxworksMkfifo(p0: Int, p1: Int): Int

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcVxworksMkfifo(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFseeko")
private external fun wasiLibcVxworksFseeko(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasiLibcVxworksFseeko(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFtello")
private external fun wasiLibcVxworksFtello(p0: Int): Long

public actual fun ftello(stream: MutPtr): OffT =
    wasiLibcVxworksFtello(stream.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksMkstemp")
private external fun wasiLibcVxworksMkstemp(p0: Int): Int

public actual fun mkstemp(template: MutPtr): CInt =
    wasiLibcVxworksMkstemp(template.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTmpnam")
private external fun wasiLibcVxworksTmpnam(p0: Int): Int

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksTmpnam(ptr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksOpenlog")
private external fun wasiLibcVxworksOpenlog(p0: Int, p1: Int, p2: Int)

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    wasiLibcVxworksOpenlog(ident.rawAddress.toInt(), logopt.toInt(), facility.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcVxworksCloselog")
private external fun wasiLibcVxworksCloselog()

public actual fun closelog() {
    wasiLibcVxworksCloselog()
}

@kotlin.wasm.WasmImport("libc", "libcVxworksSetlogmask")
private external fun wasiLibcVxworksSetlogmask(p0: Int): Int

public actual fun setlogmask(maskpri: CInt): CInt =
    wasiLibcVxworksSetlogmask(maskpri.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSyslog")
private external fun wasiLibcVxworksSyslog(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long)

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcVxworksSyslog(priority.toInt(), message.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcVxworksGetline")
private external fun wasiLibcVxworksGetline(p0: Int, p1: Int, p2: Int): Long

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    wasiLibcVxworksGetline(lineptr.rawAddress.toInt(), n.rawAddress.toInt(), stream.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksTcsetattr")
private external fun wasiLibcVxworksTcsetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    wasiLibcVxworksTcsetattr(fd.toInt(), optionalActions.toInt(), termios.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTcgetattr")
private external fun wasiLibcVxworksTcgetattr(p0: Int, p1: Int): Int

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    wasiLibcVxworksTcgetattr(fd.toInt(), termios.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTcsendbreak")
private external fun wasiLibcVxworksTcsendbreak(p0: Int, p1: Int): Int

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    wasiLibcVxworksTcsendbreak(fd.toInt(), duration.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksConfstr")
private external fun wasiLibcVxworksConfstr(p0: Int, p1: Int, p2: Long): Long

public actual fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    wasiLibcVxworksConfstr(name.toInt(), buf.rawAddress.toInt(), len.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksFnmatch")
private external fun wasiLibcVxworksFnmatch(p0: Int, p1: Int, p2: Int): Int

public actual fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    wasiLibcVxworksFnmatch(pattern.rawAddress.toInt(), name.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSymlinkat")
private external fun wasiLibcVxworksSymlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasiLibcVxworksSymlinkat(target.rawAddress.toInt(), newdirfd.toInt(), linkpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFchmodat")
private external fun wasiLibcVxworksFchmodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    wasiLibcVxworksFchmodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUtime")
private external fun wasiLibcVxworksUtime(p0: Int, p1: Int): Int

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    wasiLibcVxworksUtime(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMemalign")
private external fun wasiLibcVxworksMemalign(p0: Long, p1: Long): Int

public actual fun memalign(blockSize: SizeT, sizeArg: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksMemalign(blockSize.toLong(), sizeArg.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksGetcwd")
private external fun wasiLibcVxworksGetcwd(p0: Int, p1: Long): Int

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcVxworksGetcwd(buf.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksChdir")
private external fun wasiLibcVxworksChdir(p0: Int): Int

public actual fun chdir(attr: ConstPtr): CInt =
    wasiLibcVxworksChdir(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexattrInit")
private external fun wasiLibcVxworksPthreadMutexattrInit(p0: Int): Int

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadMutexattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexattrDestroy")
private external fun wasiLibcVxworksPthreadMutexattrDestroy(p0: Int): Int

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadMutexattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexattrSettype")
private external fun wasiLibcVxworksPthreadMutexattrSettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSettype(pAttr: MutPtr, pType: CInt): CInt =
    wasiLibcVxworksPthreadMutexattrSettype(pAttr.rawAddress.toInt(), pType.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexInit")
private external fun wasiLibcVxworksPthreadMutexInit(p0: Int, p1: Int): Int

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    wasiLibcVxworksPthreadMutexInit(mutex.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexDestroy")
private external fun wasiLibcVxworksPthreadMutexDestroy(p0: Int): Int

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    wasiLibcVxworksPthreadMutexDestroy(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexLock")
private external fun wasiLibcVxworksPthreadMutexLock(p0: Int): Int

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    wasiLibcVxworksPthreadMutexLock(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexTrylock")
private external fun wasiLibcVxworksPthreadMutexTrylock(p0: Int): Int

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    wasiLibcVxworksPthreadMutexTrylock(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexTimedlock")
private external fun wasiLibcVxworksPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(attr: MutPtr, spec: ConstPtr): CInt =
    wasiLibcVxworksPthreadMutexTimedlock(attr.rawAddress.toInt(), spec.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadMutexUnlock")
private external fun wasiLibcVxworksPthreadMutexUnlock(p0: Int): Int

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    wasiLibcVxworksPthreadMutexUnlock(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrSetname")
private external fun wasiLibcVxworksPthreadAttrSetname(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetname(pAttr: MutPtr, name: MutPtr): CInt =
    wasiLibcVxworksPthreadAttrSetname(pAttr.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrSetstacksize")
private external fun wasiLibcVxworksPthreadAttrSetstacksize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    wasiLibcVxworksPthreadAttrSetstacksize(attr.rawAddress.toInt(), stacksize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrGetstacksize")
private external fun wasiLibcVxworksPthreadAttrGetstacksize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    wasiLibcVxworksPthreadAttrGetstacksize(attr.rawAddress.toInt(), size.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrInit")
private external fun wasiLibcVxworksPthreadAttrInit(p0: Int): Int

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadAttrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCreate")
private external fun wasiLibcVxworksPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(pThread: MutPtr, pAttr: ConstPtr, startRoutine: CFnPtr, value: MutPtr): CInt =
    wasiLibcVxworksPthreadCreate(pThread.rawAddress.toInt(), pAttr.rawAddress.toInt(), startRoutine.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadSetschedparam")
private external fun wasiLibcVxworksPthreadSetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcVxworksPthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadGetschedparam")
private external fun wasiLibcVxworksPthreadGetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcVxworksPthreadGetschedparam(native.toLong(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrSetinheritsched")
private external fun wasiLibcVxworksPthreadAttrSetinheritsched(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    wasiLibcVxworksPthreadAttrSetinheritsched(attr.rawAddress.toInt(), inheritsched.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrSetschedpolicy")
private external fun wasiLibcVxworksPthreadAttrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasiLibcVxworksPthreadAttrSetschedpolicy(attr.rawAddress.toInt(), policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrDestroy")
private external fun wasiLibcVxworksPthreadAttrDestroy(p0: Int): Int

public actual fun pthreadAttrDestroy(thread: MutPtr): CInt =
    wasiLibcVxworksPthreadAttrDestroy(thread.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadDetach")
private external fun wasiLibcVxworksPthreadDetach(p0: Long): Int

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasiLibcVxworksPthreadDetach(thread.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAtfork")
private external fun wasiLibcVxworksPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcVxworksPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFstat")
private external fun wasiLibcVxworksFstat(p0: Int, p1: Int): Int

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcVxworksFstat(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksLstat")
private external fun wasiLibcVxworksLstat(p0: Int, p1: Int): Int

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcVxworksLstat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFtruncate")
private external fun wasiLibcVxworksFtruncate(p0: Int, p1: Long): Int

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasiLibcVxworksFtruncate(fd.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksReaddirR")
private external fun wasiLibcVxworksReaddirR(p0: Int, p1: Int, p2: Int): Int

public actual fun readdirR(pDir: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasiLibcVxworksReaddirR(pDir.rawAddress.toInt(), entry.rawAddress.toInt(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksReaddir")
private external fun wasiLibcVxworksReaddir(p0: Int): Int

public actual fun readdir(pDir: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksReaddir(pDir.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksOpen")
private external fun wasiLibcVxworksOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksOpen(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPoll")
private external fun wasiLibcVxworksPoll(p0: Int, p1: Int, p2: Int): Int

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasiLibcVxworksPoll(fds.rawAddress.toInt(), nfds.toInt(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondattrInit")
private external fun wasiLibcVxworksPthreadCondattrInit(p0: Int): Int

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadCondattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondattrDestroy")
private external fun wasiLibcVxworksPthreadCondattrDestroy(p0: Int): Int

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadCondattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondattrGetclock")
private external fun wasiLibcVxworksPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(pAttr: ConstPtr, pClockId: MutPtr): CInt =
    wasiLibcVxworksPthreadCondattrGetclock(pAttr.rawAddress.toInt(), pClockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondattrSetclock")
private external fun wasiLibcVxworksPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(pAttr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcVxworksPthreadCondattrSetclock(pAttr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondInit")
private external fun wasiLibcVxworksPthreadCondInit(p0: Int, p1: Int): Int

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasiLibcVxworksPthreadCondInit(cond.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondDestroy")
private external fun wasiLibcVxworksPthreadCondDestroy(p0: Int): Int

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasiLibcVxworksPthreadCondDestroy(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondSignal")
private external fun wasiLibcVxworksPthreadCondSignal(p0: Int): Int

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasiLibcVxworksPthreadCondSignal(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondBroadcast")
private external fun wasiLibcVxworksPthreadCondBroadcast(p0: Int): Int

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasiLibcVxworksPthreadCondBroadcast(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondWait")
private external fun wasiLibcVxworksPthreadCondWait(p0: Int, p1: Int): Int

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    wasiLibcVxworksPthreadCondWait(cond.rawAddress.toInt(), mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockattrInit")
private external fun wasiLibcVxworksPthreadRwlockattrInit(p0: Int): Int

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockattrDestroy")
private external fun wasiLibcVxworksPthreadRwlockattrDestroy(p0: Int): Int

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockattrSetmaxreaders")
private external fun wasiLibcVxworksPthreadRwlockattrSetmaxreaders(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetmaxreaders(attr: MutPtr, attr2: CUint): CInt =
    wasiLibcVxworksPthreadRwlockattrSetmaxreaders(attr.rawAddress.toInt(), attr2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockInit")
private external fun wasiLibcVxworksPthreadRwlockInit(p0: Int, p1: Int): Int

public actual fun pthreadRwlockInit(attr: MutPtr, host: ConstPtr): CInt =
    wasiLibcVxworksPthreadRwlockInit(attr.rawAddress.toInt(), host.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockDestroy")
private external fun wasiLibcVxworksPthreadRwlockDestroy(p0: Int): Int

public actual fun pthreadRwlockDestroy(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockRdlock")
private external fun wasiLibcVxworksPthreadRwlockRdlock(p0: Int): Int

public actual fun pthreadRwlockRdlock(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockRdlock(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockTryrdlock")
private external fun wasiLibcVxworksPthreadRwlockTryrdlock(p0: Int): Int

public actual fun pthreadRwlockTryrdlock(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockTryrdlock(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockTimedrdlock")
private external fun wasiLibcVxworksPthreadRwlockTimedrdlock(p0: Int, p1: Int): Int

public actual fun pthreadRwlockTimedrdlock(attr: MutPtr, host: ConstPtr): CInt =
    wasiLibcVxworksPthreadRwlockTimedrdlock(attr.rawAddress.toInt(), host.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockWrlock")
private external fun wasiLibcVxworksPthreadRwlockWrlock(p0: Int): Int

public actual fun pthreadRwlockWrlock(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockWrlock(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockTrywrlock")
private external fun wasiLibcVxworksPthreadRwlockTrywrlock(p0: Int): Int

public actual fun pthreadRwlockTrywrlock(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockTrywrlock(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockTimedwrlock")
private external fun wasiLibcVxworksPthreadRwlockTimedwrlock(p0: Int, p1: Int): Int

public actual fun pthreadRwlockTimedwrlock(attr: MutPtr, host: ConstPtr): CInt =
    wasiLibcVxworksPthreadRwlockTimedwrlock(attr.rawAddress.toInt(), host.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadRwlockUnlock")
private external fun wasiLibcVxworksPthreadRwlockUnlock(p0: Int): Int

public actual fun pthreadRwlockUnlock(attr: MutPtr): CInt =
    wasiLibcVxworksPthreadRwlockUnlock(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadKeyCreate")
private external fun wasiLibcVxworksPthreadKeyCreate(p0: Int, p1: Int): Int

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasiLibcVxworksPthreadKeyCreate(key.rawAddress.toInt(), (dtor?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadKeyDelete")
private external fun wasiLibcVxworksPthreadKeyDelete(p0: Long): Int

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasiLibcVxworksPthreadKeyDelete(key.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadSetspecific")
private external fun wasiLibcVxworksPthreadSetspecific(p0: Long, p1: Int): Int

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasiLibcVxworksPthreadSetspecific(key.toLong(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadGetspecific")
private external fun wasiLibcVxworksPthreadGetspecific(p0: Long): Int

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasiLibcVxworksPthreadGetspecific(key.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadCondTimedwait")
private external fun wasiLibcVxworksPthreadCondTimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcVxworksPthreadCondTimedwait(cond.rawAddress.toInt(), mutex.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadAttrGetname")
private external fun wasiLibcVxworksPthreadAttrGetname(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetname(attr: MutPtr, name: MutPtr): CInt =
    wasiLibcVxworksPthreadAttrGetname(attr.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadJoin")
private external fun wasiLibcVxworksPthreadJoin(p0: Long, p1: Int): Int

public actual fun pthreadJoin(thread: PthreadT, status: MutPtr): CInt =
    wasiLibcVxworksPthreadJoin(thread.toLong(), status.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadSelf")
private external fun wasiLibcVxworksPthreadSelf(): Long

public actual fun pthreadSelf(): PthreadT =
    wasiLibcVxworksPthreadSelf().toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcVxworksClockGettime")
private external fun wasiLibcVxworksClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasiLibcVxworksClockGettime(clockId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksClockSettime")
private external fun wasiLibcVxworksClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcVxworksClockSettime(clockId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksClockGetres")
private external fun wasiLibcVxworksClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    wasiLibcVxworksClockGetres(clockId.toInt(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksClockNanosleep")
private external fun wasiLibcVxworksClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clockId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcVxworksClockNanosleep(clockId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksNanosleep")
private external fun wasiLibcVxworksNanosleep(p0: Int, p1: Int): Int

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcVxworksNanosleep(rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksAccept")
private external fun wasiLibcVxworksAccept(p0: Int, p1: Int, p2: Int): Int

public actual fun accept(s: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    wasiLibcVxworksAccept(s.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksBind")
private external fun wasiLibcVxworksBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    wasiLibcVxworksBind(fd.toInt(), addr.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksConnect")
private external fun wasiLibcVxworksConnect(p0: Int, p1: Int, p2: Int): Int

public actual fun connect(s: CInt, name: ConstPtr, namelen: SocklenT): CInt =
    wasiLibcVxworksConnect(s.toInt(), name.rawAddress.toInt(), namelen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetpeername")
private external fun wasiLibcVxworksGetpeername(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeername(s: CInt, name: MutPtr, namelen: MutPtr): CInt =
    wasiLibcVxworksGetpeername(s.toInt(), name.rawAddress.toInt(), namelen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetsockname")
private external fun wasiLibcVxworksGetsockname(p0: Int, p1: Int, p2: Int): Int

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasiLibcVxworksGetsockname(socket.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetsockopt")
private external fun wasiLibcVxworksGetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasiLibcVxworksGetsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toInt(), optlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksListen")
private external fun wasiLibcVxworksListen(p0: Int, p1: Int): Int

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    wasiLibcVxworksListen(socket.toInt(), backlog.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRecv")
private external fun wasiLibcVxworksRecv(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun recv(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt): SsizeT =
    wasiLibcVxworksRecv(s.toInt(), buf.rawAddress.toInt(), bufLen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksRecvfrom")
private external fun wasiLibcVxworksRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt, from: MutPtr, pFromLen: MutPtr): SsizeT =
    wasiLibcVxworksRecvfrom(s.toInt(), buf.rawAddress.toInt(), bufLen.toLong(), flags.toInt(), from.rawAddress.toInt(), pFromLen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksRecvmsg")
private external fun wasiLibcVxworksRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(socket: CInt, mp: MutPtr, flags: CInt): SsizeT =
    wasiLibcVxworksRecvmsg(socket.toInt(), mp.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksSend")
private external fun wasiLibcVxworksSend(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasiLibcVxworksSend(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksSendmsg")
private external fun wasiLibcVxworksSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(socket: CInt, mp: ConstPtr, flags: CInt): SsizeT =
    wasiLibcVxworksSendmsg(socket.toInt(), mp.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksSendto")
private external fun wasiLibcVxworksSendto(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    wasiLibcVxworksSendto(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetsockopt")
private external fun wasiLibcVxworksSetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    wasiLibcVxworksSetsockopt(socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toInt(), optionLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksShutdown")
private external fun wasiLibcVxworksShutdown(p0: Int, p1: Int): Int

public actual fun shutdown(s: CInt, how: CInt): CInt =
    wasiLibcVxworksShutdown(s.toInt(), how.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSocket")
private external fun wasiLibcVxworksSocket(p0: Int, p1: Int, p2: Int): Int

public actual fun socket(domain: CInt, type: CInt, protocol: CInt): CInt =
    wasiLibcVxworksSocket(domain.toInt(), type.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksIoctl")
private external fun wasiLibcVxworksIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFcntl")
private external fun wasiLibcVxworksFcntl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcVxworksFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGaiStrerror")
private external fun wasiLibcVxworksGaiStrerror(p0: Int): Int

public actual fun gaiStrerror(errcode: CInt): MutPtr =
    MutPtr(wasiLibcVxworksGaiStrerror(errcode.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksClose")
private external fun wasiLibcVxworksClose(p0: Int): Int

public actual fun close(fd: CInt): CInt =
    wasiLibcVxworksClose(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRead")
private external fun wasiLibcVxworksRead(p0: Int, p1: Int, p2: Long): Long

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasiLibcVxworksRead(fd.toInt(), buf.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksWrite")
private external fun wasiLibcVxworksWrite(p0: Int, p1: Int, p2: Long): Long

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasiLibcVxworksWrite(fd.toInt(), buf.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksIsatty")
private external fun wasiLibcVxworksIsatty(p0: Int): Int

public actual fun isatty(fd: CInt): CInt =
    wasiLibcVxworksIsatty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksDup")
private external fun wasiLibcVxworksDup(p0: Int): Int

public actual fun dup(src: CInt): CInt =
    wasiLibcVxworksDup(src.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksDup2")
private external fun wasiLibcVxworksDup2(p0: Int, p1: Int): Int

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasiLibcVxworksDup2(src.toInt(), dst.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPipe")
private external fun wasiLibcVxworksPipe(p0: Int): Int

public actual fun pipe(fds: MutPtr): CInt =
    wasiLibcVxworksPipe(fds.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUnlink")
private external fun wasiLibcVxworksUnlink(p0: Int): Int

public actual fun unlink(pathname: ConstPtr): CInt =
    wasiLibcVxworksUnlink(pathname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksLseek")
private external fun wasiLibcVxworksLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasiLibcVxworksLseek(fd.toInt(), offset.toLong(), whence.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetaddrinfo")
private external fun wasiLibcVxworksGetaddrinfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    wasiLibcVxworksGetaddrinfo(node.rawAddress.toInt(), service.rawAddress.toInt(), hints.rawAddress.toInt(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFreeaddrinfo")
private external fun wasiLibcVxworksFreeaddrinfo(p0: Int)

public actual fun freeaddrinfo(res: MutPtr) {
    wasiLibcVxworksFreeaddrinfo(res.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcVxworksSignal")
private external fun wasiLibcVxworksSignal(p0: Int, p1: Long): Long

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasiLibcVxworksSignal(signum.toInt(), handler.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetpid")
private external fun wasiLibcVxworksGetpid(): Int

public actual fun getpid(): PidT =
    wasiLibcVxworksGetpid().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetppid")
private external fun wasiLibcVxworksGetppid(): Int

public actual fun getppid(): PidT =
    wasiLibcVxworksGetppid().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetpgid")
private external fun wasiLibcVxworksSetpgid(p0: Int, p1: Int): Int

public actual fun setpgid(pid: PidT, pgid: PidT): PidT =
    wasiLibcVxworksSetpgid(pid.toInt(), pgid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksWaitpid")
private external fun wasiLibcVxworksWaitpid(p0: Int, p1: Int, p2: Int): Int

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    wasiLibcVxworksWaitpid(pid.toInt(), status.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSysconf")
private external fun wasiLibcVxworksSysconf(p0: Int): Long

public actual fun sysconf(attr: CInt): CLong =
    wasiLibcVxworksSysconf(attr.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetenv")
private external fun wasiLibcVxworksSetenv(p0: Int, p1: Int, p2: Int): Int

public actual fun setenv(envVarName: ConstPtr, envVarValue: ConstPtr, overwrite: CInt): CInt =
    wasiLibcVxworksSetenv(envVarName.rawAddress.toInt(), envVarValue.rawAddress.toInt(), overwrite.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksUnsetenv")
private external fun wasiLibcVxworksUnsetenv(p0: Int): Int

public actual fun unsetenv(envVarName: ConstPtr): CInt =
    wasiLibcVxworksUnsetenv(envVarName.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRealpath")
private external fun wasiLibcVxworksRealpath(p0: Int, p1: Int): Int

public actual fun realpath(fileName: ConstPtr, resolvedName: MutPtr): MutPtr =
    MutPtr(wasiLibcVxworksRealpath(fileName.rawAddress.toInt(), resolvedName.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksLink")
private external fun wasiLibcVxworksLink(p0: Int, p1: Int): Int

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasiLibcVxworksLink(src.rawAddress.toInt(), dst.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksReadlink")
private external fun wasiLibcVxworksReadlink(p0: Int, p1: Int, p2: Long): Long

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsize: SizeT): SsizeT =
    wasiLibcVxworksReadlink(path.rawAddress.toInt(), buf.rawAddress.toInt(), bufsize.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksSymlink")
private external fun wasiLibcVxworksSymlink(p0: Int, p1: Int): Int

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasiLibcVxworksSymlink(path1.rawAddress.toInt(), path2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksOpendir")
private external fun wasiLibcVxworksOpendir(p0: Int): Int

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcVxworksOpendir(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcVxworksRmdir")
private external fun wasiLibcVxworksRmdir(p0: Int): Int

public actual fun rmdir(path: ConstPtr): CInt =
    wasiLibcVxworksRmdir(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMkdir")
private external fun wasiLibcVxworksMkdir(p0: Int, p1: Int): Int

public actual fun mkdir(dirName: ConstPtr, mode: ModeT): CInt =
    wasiLibcVxworksMkdir(dirName.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksChmod")
private external fun wasiLibcVxworksChmod(p0: Int, p1: Int): Int

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcVxworksChmod(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFchmod")
private external fun wasiLibcVxworksFchmod(p0: Int, p1: Int): Int

public actual fun fchmod(attr1: CInt, attr2: ModeT): CInt =
    wasiLibcVxworksFchmod(attr1.toInt(), attr2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksFsync")
private external fun wasiLibcVxworksFsync(p0: Int): Int

public actual fun fsync(fd: CInt): CInt =
    wasiLibcVxworksFsync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksClosedir")
private external fun wasiLibcVxworksClosedir(p0: Int): Int

public actual fun closedir(ptr: MutPtr): CInt =
    wasiLibcVxworksClosedir(ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedGetPriorityMax")
private external fun wasiLibcVxworksSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcVxworksSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedGetPriorityMin")
private external fun wasiLibcVxworksSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcVxworksSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedSetparam")
private external fun wasiLibcVxworksSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcVxworksSchedSetparam(pid.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedGetparam")
private external fun wasiLibcVxworksSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcVxworksSchedGetparam(pid.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedSetscheduler")
private external fun wasiLibcVxworksSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcVxworksSchedSetscheduler(pid.toInt(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedGetscheduler")
private external fun wasiLibcVxworksSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcVxworksSchedGetscheduler(pid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedRrGetInterval")
private external fun wasiLibcVxworksSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasiLibcVxworksSchedRrGetInterval(pid.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSchedYield")
private external fun wasiLibcVxworksSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcVxworksSchedYield().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksErrnoSet")
private external fun wasiLibcVxworksErrnoSet(p0: Int): Int

public actual fun errnoSet(err: CInt): CInt =
    wasiLibcVxworksErrnoSet(err.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksErrnoGet")
private external fun wasiLibcVxworksErrnoGet(): Int

public actual fun errnoGet(): CInt =
    wasiLibcVxworksErrnoGet().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetgid")
private external fun wasiLibcVxworksSetgid(p0: Int): Int

public actual fun setgid(gid: GidT): CInt =
    wasiLibcVxworksSetgid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetgid")
private external fun wasiLibcVxworksGetgid(): Int

public actual fun getgid(): GidT =
    wasiLibcVxworksGetgid().toCUshort()

@kotlin.wasm.WasmImport("libc", "libcVxworksSetuid")
private external fun wasiLibcVxworksSetuid(p0: Int): Int

public actual fun setuid(uid: UidT): CInt =
    wasiLibcVxworksSetuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksGetuid")
private external fun wasiLibcVxworksGetuid(): Int

public actual fun getuid(): UidT =
    wasiLibcVxworksGetuid().toCUshort()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigemptyset")
private external fun wasiLibcVxworksSigemptyset(p0: Int): Int

public actual fun sigemptyset(set: MutPtr): CInt =
    wasiLibcVxworksSigemptyset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigfillset")
private external fun wasiLibcVxworksSigfillset(p0: Int): Int

public actual fun sigfillset(set: MutPtr): CInt =
    wasiLibcVxworksSigfillset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigdelset")
private external fun wasiLibcVxworksSigdelset(p0: Int, p1: Int): Int

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasiLibcVxworksSigdelset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigismember")
private external fun wasiLibcVxworksSigismember(p0: Int, p1: Int): Int

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasiLibcVxworksSigismember(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPthreadSigmask")
private external fun wasiLibcVxworksPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    wasiLibcVxworksPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksKill")
private external fun wasiLibcVxworksKill(p0: Int, p1: Int): Int

public actual fun kill(pid: PidT, signo: CInt): CInt =
    wasiLibcVxworksKill(pid.toInt(), signo.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksSigqueue")
private external fun wasiLibcVxworksSigqueue(p0: Int, p1: Int, p2: Int): Int

public actual fun sigqueue(pid: PidT, signo: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasiLibcVxworksSigqueue(pid.toInt(), signo.toInt(), valueAddr.toInt()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcVxworksTaskKill")
private external fun wasiLibcVxworksTaskKill(p0: Int, p1: Int): Int

public actual fun taskKill(taskId: TaskId, signo: CInt): CInt =
    wasiLibcVxworksTaskKill(taskId.toInt(), signo.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRaise")
private external fun wasiLibcVxworksRaise(p0: Int): Int

public actual fun raise(signo: CInt): CInt =
    wasiLibcVxworksRaise(signo.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTaskIdSelf")
private external fun wasiLibcVxworksTaskIdSelf(): Int

public actual fun taskIdSelf(): TaskId =
    wasiLibcVxworksTaskIdSelf().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTaskDelay")
private external fun wasiLibcVxworksTaskDelay(p0: Int): Int

public actual fun taskDelay(ticks: VxTicksT): CInt =
    wasiLibcVxworksTaskDelay(ticks.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTaskNameSet")
private external fun wasiLibcVxworksTaskNameSet(p0: Int, p1: Int): Int

public actual fun taskNameSet(taskId: TaskId, taskName: MutPtr): CInt =
    wasiLibcVxworksTaskNameSet(taskId.toInt(), taskName.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksTaskNameGet")
private external fun wasiLibcVxworksTaskNameGet(p0: Int, p1: Int, p2: Long): Int

public actual fun taskNameGet(taskId: TaskId, bufName: MutPtr, bufsize: SizeT): CInt =
    wasiLibcVxworksTaskNameGet(taskId.toInt(), bufName.rawAddress.toInt(), bufsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRtpInfoGet")
private external fun wasiLibcVxworksRtpInfoGet(p0: Int, p1: Int): Int

public actual fun rtpInfoGet(rtpId: RtpId, rtpStruct: MutPtr): CInt =
    wasiLibcVxworksRtpInfoGet(rtpId.toInt(), rtpStruct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRtpSpawn")
private external fun wasiLibcVxworksRtpSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int, p6: Int): Int

public actual fun rtpSpawn(pubrtpFileName: ConstPtr, argv: MutPtr, envp: MutPtr, priority: CInt, uStackSize: SizeT, options: CInt, taskOptions: CInt): RtpId =
    wasiLibcVxworksRtpSpawn(pubrtpFileName.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt(), priority.toInt(), uStackSize.toLong(), options.toInt(), taskOptions.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksPathIsAbsolute")
private external fun wasiLibcVxworksPathIsAbsolute(p0: Int, p1: Int): Int

public actual fun pathIsAbsolute(filepath: ConstPtr, pNameTail: MutPtr): Bool =
    wasiLibcVxworksPathIsAbsolute(filepath.rawAddress.toInt(), pNameTail.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksWritev")
private external fun wasiLibcVxworksWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcVxworksWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksReadv")
private external fun wasiLibcVxworksReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcVxworksReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksRandBytes")
private external fun wasiLibcVxworksRandBytes(p0: Int, p1: Int): Int

public actual fun randBytes(buf: MutPtr, length: CInt): CInt =
    wasiLibcVxworksRandBytes(buf.rawAddress.toInt(), length.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRandABytes")
private external fun wasiLibcVxworksRandABytes(p0: Int, p1: Int): Int

public actual fun randABytes(buf: MutPtr, length: CInt): CInt =
    wasiLibcVxworksRandABytes(buf.rawAddress.toInt(), length.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRandUBytes")
private external fun wasiLibcVxworksRandUBytes(p0: Int, p1: Int): Int

public actual fun randUBytes(buf: MutPtr, length: CInt): CInt =
    wasiLibcVxworksRandUBytes(buf.rawAddress.toInt(), length.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksRandSecure")
private external fun wasiLibcVxworksRandSecure(): Int

public actual fun randSecure(): CInt =
    wasiLibcVxworksRandSecure().toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqOpen")
private external fun wasiLibcVxworksMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasiLibcVxworksMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqClose")
private external fun wasiLibcVxworksMqClose(p0: Int): Int

public actual fun mqClose(mqd: MqdT): CInt =
    wasiLibcVxworksMqClose(mqd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqUnlink")
private external fun wasiLibcVxworksMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcVxworksMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqReceive")
private external fun wasiLibcVxworksMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcVxworksMqReceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqTimedreceive")
private external fun wasiLibcVxworksMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcVxworksMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqSend")
private external fun wasiLibcVxworksMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcVxworksMqSend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqTimedsend")
private external fun wasiLibcVxworksMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcVxworksMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqGetattr")
private external fun wasiLibcVxworksMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasiLibcVxworksMqGetattr(mqd.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksMqSetattr")
private external fun wasiLibcVxworksMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasiLibcVxworksMqSetattr(mqd.toInt(), newattr.rawAddress.toInt(), oldattr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksVxCpuEnabledGet")
private external fun wasiLibcVxworksVxCpuEnabledGet(): Int

public actual fun vxCpuEnabledGet(): CpusetT =
    wasiLibcVxworksVxCpuEnabledGet().toUInt()

@kotlin.wasm.WasmImport("libc", "libcVxworksVxCpuConfiguredGet")
private external fun wasiLibcVxworksVxCpuConfiguredGet(): Int

public actual fun vxCpuConfiguredGet(): CpusetT =
    wasiLibcVxworksVxCpuConfiguredGet().toUInt()
