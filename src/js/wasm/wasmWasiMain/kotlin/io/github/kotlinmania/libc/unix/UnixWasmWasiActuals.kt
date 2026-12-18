@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.ClockT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.WcharT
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
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixGetIN6ADDRLOOPBACK")
private external fun wasiLibcUnixGetIN6ADDRLOOPBACK(): Int

public actual val IN6ADDR_LOOPBACK: In6Addr
    get() = In6Addr.typeLayout().readNative(wasiLibcUnixGetIN6ADDRLOOPBACK().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetIN6ADDRANY")
private external fun wasiLibcUnixGetIN6ADDRANY(): Int

public actual val IN6ADDR_ANY: In6Addr
    get() = In6Addr.typeLayout().readNative(wasiLibcUnixGetIN6ADDRANY().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixIsalnum")
private external fun wasiLibcUnixIsalnum(p0: Int): Int

public actual fun isalnum(c: CInt): CInt =
    wasiLibcUnixIsalnum(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsalpha")
private external fun wasiLibcUnixIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcUnixIsalpha(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIscntrl")
private external fun wasiLibcUnixIscntrl(p0: Int): Int

public actual fun iscntrl(c: CInt): CInt =
    wasiLibcUnixIscntrl(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsdigit")
private external fun wasiLibcUnixIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcUnixIsdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsgraph")
private external fun wasiLibcUnixIsgraph(p0: Int): Int

public actual fun isgraph(c: CInt): CInt =
    wasiLibcUnixIsgraph(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIslower")
private external fun wasiLibcUnixIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcUnixIslower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsprint")
private external fun wasiLibcUnixIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcUnixIsprint(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIspunct")
private external fun wasiLibcUnixIspunct(p0: Int): Int

public actual fun ispunct(c: CInt): CInt =
    wasiLibcUnixIspunct(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsspace")
private external fun wasiLibcUnixIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcUnixIsspace(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsupper")
private external fun wasiLibcUnixIsupper(p0: Int): Int

public actual fun isupper(c: CInt): CInt =
    wasiLibcUnixIsupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsxdigit")
private external fun wasiLibcUnixIsxdigit(p0: Int): Int

public actual fun isxdigit(c: CInt): CInt =
    wasiLibcUnixIsxdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsblank")
private external fun wasiLibcUnixIsblank(p0: Int): Int

public actual fun isblank(c: CInt): CInt =
    wasiLibcUnixIsblank(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTolower")
private external fun wasiLibcUnixTolower(p0: Int): Int

public actual fun tolower(c: CInt): CInt =
    wasiLibcUnixTolower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixToupper")
private external fun wasiLibcUnixToupper(p0: Int): Int

public actual fun toupper(c: CInt): CInt =
    wasiLibcUnixToupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixQsort")
private external fun wasiLibcUnixQsort(p0: Int, p1: Long, p2: Long, p3: Int)

public actual fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?) {
    wasiLibcUnixQsort(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsearch")
private external fun wasiLibcUnixBsearch(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Int

public actual fun bsearch(key: ConstPtr, base: ConstPtr, num: SizeT, size: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasiLibcUnixBsearch(key.rawAddress.toInt(), base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixFopen")
private external fun wasiLibcUnixFopen(p0: Int, p1: Int): Int

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixFopen(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixFreopen")
private external fun wasiLibcUnixFreopen(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixFreopen(filename.rawAddress.toInt(), mode.rawAddress.toInt(), file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixFflush")
private external fun wasiLibcUnixFflush(p0: Int): Int

public actual fun fflush(file: MutPtr): CInt =
    wasiLibcUnixFflush(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFclose")
private external fun wasiLibcUnixFclose(p0: Int): Int

public actual fun fclose(file: MutPtr): CInt =
    wasiLibcUnixFclose(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRemove")
private external fun wasiLibcUnixRemove(p0: Int): Int

public actual fun remove(filename: ConstPtr): CInt =
    wasiLibcUnixRemove(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRename")
private external fun wasiLibcUnixRename(p0: Int, p1: Int): Int

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    wasiLibcUnixRename(oldname.rawAddress.toInt(), newname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTmpfile")
private external fun wasiLibcUnixTmpfile(): Int

public actual fun tmpfile(): MutPtr =
    MutPtr(wasiLibcUnixTmpfile().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSetvbuf")
private external fun wasiLibcUnixSetvbuf(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasiLibcUnixSetvbuf(stream.rawAddress.toInt(), buffer.rawAddress.toInt(), mode.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetbuf")
private external fun wasiLibcUnixSetbuf(p0: Int, p1: Int)

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasiLibcUnixSetbuf(stream.rawAddress.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixGetchar")
private external fun wasiLibcUnixGetchar(): Int

public actual fun getchar(): CInt =
    wasiLibcUnixGetchar().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPutchar")
private external fun wasiLibcUnixPutchar(p0: Int): Int

public actual fun putchar(c: CInt): CInt =
    wasiLibcUnixPutchar(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFgetc")
private external fun wasiLibcUnixFgetc(p0: Int): Int

public actual fun fgetc(stream: MutPtr): CInt =
    wasiLibcUnixFgetc(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFgets")
private external fun wasiLibcUnixFgets(p0: Int, p1: Int, p2: Int): Int

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixFgets(buf.rawAddress.toInt(), n.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixFputc")
private external fun wasiLibcUnixFputc(p0: Int, p1: Int): Int

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasiLibcUnixFputc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFputs")
private external fun wasiLibcUnixFputs(p0: Int, p1: Int): Int

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasiLibcUnixFputs(s.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPuts")
private external fun wasiLibcUnixPuts(p0: Int): Int

public actual fun puts(s: ConstPtr): CInt =
    wasiLibcUnixPuts(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixUngetc")
private external fun wasiLibcUnixUngetc(p0: Int, p1: Int): Int

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasiLibcUnixUngetc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFread")
private external fun wasiLibcUnixFread(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcUnixFread(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixFwrite")
private external fun wasiLibcUnixFwrite(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcUnixFwrite(ptr.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixFseek")
private external fun wasiLibcUnixFseek(p0: Int, p1: Long, p2: Int): Int

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasiLibcUnixFseek(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFtell")
private external fun wasiLibcUnixFtell(p0: Int): Long

public actual fun ftell(stream: MutPtr): CLong =
    wasiLibcUnixFtell(stream.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixRewind")
private external fun wasiLibcUnixRewind(p0: Int)

public actual fun rewind(stream: MutPtr) {
    wasiLibcUnixRewind(stream.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixFgetpos")
private external fun wasiLibcUnixFgetpos(p0: Int, p1: Int): Int

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    wasiLibcUnixFgetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFsetpos")
private external fun wasiLibcUnixFsetpos(p0: Int, p1: Int): Int

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    wasiLibcUnixFsetpos(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFeof")
private external fun wasiLibcUnixFeof(p0: Int): Int

public actual fun feof(stream: MutPtr): CInt =
    wasiLibcUnixFeof(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFerror")
private external fun wasiLibcUnixFerror(p0: Int): Int

public actual fun ferror(stream: MutPtr): CInt =
    wasiLibcUnixFerror(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixClearerr")
private external fun wasiLibcUnixClearerr(p0: Int)

public actual fun clearerr(stream: MutPtr) {
    wasiLibcUnixClearerr(stream.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixPerror")
private external fun wasiLibcUnixPerror(p0: Int)

public actual fun perror(s: ConstPtr) {
    wasiLibcUnixPerror(s.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAtof")
private external fun wasiLibcUnixAtof(p0: Int): Double

public actual fun atof(s: ConstPtr): CDouble =
    wasiLibcUnixAtof(s.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixAtoi")
private external fun wasiLibcUnixAtoi(p0: Int): Int

public actual fun atoi(s: ConstPtr): CInt =
    wasiLibcUnixAtoi(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAtol")
private external fun wasiLibcUnixAtol(p0: Int): Long

public actual fun atol(s: ConstPtr): CLong =
    wasiLibcUnixAtol(s.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixAtoll")
private external fun wasiLibcUnixAtoll(p0: Int): Long

public actual fun atoll(s: ConstPtr): CLonglong =
    wasiLibcUnixAtoll(s.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixStrtod")
private external fun wasiLibcUnixStrtod(p0: Int, p1: Int): Double

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    wasiLibcUnixStrtod(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixStrtof")
private external fun wasiLibcUnixStrtof(p0: Int, p1: Int): Float

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    wasiLibcUnixStrtof(s.rawAddress.toInt(), endp.rawAddress.toInt()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcUnixStrtol")
private external fun wasiLibcUnixStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    wasiLibcUnixStrtol(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixStrtoll")
private external fun wasiLibcUnixStrtoll(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    wasiLibcUnixStrtoll(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixStrtoul")
private external fun wasiLibcUnixStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    wasiLibcUnixStrtoul(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixStrtoull")
private external fun wasiLibcUnixStrtoull(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    wasiLibcUnixStrtoull(s.rawAddress.toInt(), endp.rawAddress.toInt(), base.toInt()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixCalloc")
private external fun wasiLibcUnixCalloc(p0: Long, p1: Long): Int

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixCalloc(nobj.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixMalloc")
private external fun wasiLibcUnixMalloc(p0: Long): Int

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixMalloc(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRealloc")
private external fun wasiLibcUnixRealloc(p0: Int, p1: Long): Int

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixRealloc(p.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixFree")
private external fun wasiLibcUnixFree(p0: Int)

public actual fun free(p: MutPtr) {
    wasiLibcUnixFree(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAbort")
private external fun wasiLibcUnixAbort()

public actual fun abort(): Nothing {
    wasiLibcUnixAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcUnixExit")
private external fun wasiLibcUnixExit(p0: Int)

public actual fun exit(status: CInt): Nothing {
    wasiLibcUnixExit(status.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSystem")
private external fun wasiLibcUnixSystem(p0: Int): Int

public actual fun system(s: ConstPtr): CInt =
    wasiLibcUnixSystem(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetenv")
private external fun wasiLibcUnixGetenv(p0: Int): Int

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixGetenv(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrcpy")
private external fun wasiLibcUnixStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStrcpy(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrncpy")
private external fun wasiLibcUnixStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixStrncpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStpcpy")
private external fun wasiLibcUnixStpcpy(p0: Int, p1: Int): Int

public actual fun stpcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStpcpy(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrcat")
private external fun wasiLibcUnixStrcat(p0: Int, p1: Int): Int

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStrcat(s.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrncat")
private external fun wasiLibcUnixStrncat(p0: Int, p1: Int, p2: Long): Int

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixStrncat(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrcmp")
private external fun wasiLibcUnixStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcUnixStrcmp(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStrncmp")
private external fun wasiLibcUnixStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcUnixStrncmp(cs.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStrcoll")
private external fun wasiLibcUnixStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    wasiLibcUnixStrcoll(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStrchr")
private external fun wasiLibcUnixStrchr(p0: Int, p1: Int): Int

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcUnixStrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrrchr")
private external fun wasiLibcUnixStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcUnixStrrchr(cs.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrspn")
private external fun wasiLibcUnixStrspn(p0: Int, p1: Int): Long

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcUnixStrspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixStrcspn")
private external fun wasiLibcUnixStrcspn(p0: Int, p1: Int): Long

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    wasiLibcUnixStrcspn(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixStrdup")
private external fun wasiLibcUnixStrdup(p0: Int): Int

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStrdup(cs.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrndup")
private external fun wasiLibcUnixStrndup(p0: Int, p1: Long): Int

public actual fun strndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixStrndup(cs.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrpbrk")
private external fun wasiLibcUnixStrpbrk(p0: Int, p1: Int): Int

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStrpbrk(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrstr")
private external fun wasiLibcUnixStrstr(p0: Int, p1: Int): Int

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStrstr(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrcasecmp")
private external fun wasiLibcUnixStrcasecmp(p0: Int, p1: Int): Int

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasiLibcUnixStrcasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStrncasecmp")
private external fun wasiLibcUnixStrncasecmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasiLibcUnixStrncasecmp(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStrlen")
private external fun wasiLibcUnixStrlen(p0: Int): Long

public actual fun strlen(cs: ConstPtr): SizeT =
    wasiLibcUnixStrlen(cs.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixStrnlen")
private external fun wasiLibcUnixStrnlen(p0: Int, p1: Long): Long

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    wasiLibcUnixStrnlen(cs.rawAddress.toInt(), maxlen.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixStrerror")
private external fun wasiLibcUnixStrerror(p0: Int): Int

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(wasiLibcUnixStrerror(n.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrtok")
private external fun wasiLibcUnixStrtok(p0: Int, p1: Int): Int

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStrtok(s.rawAddress.toInt(), t.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrtokR")
private external fun wasiLibcUnixStrtokR(p0: Int, p1: Int, p2: Int): Int

public actual fun strtokR(s: MutPtr, t: ConstPtr, p: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixStrtokR(s.rawAddress.toInt(), t.rawAddress.toInt(), p.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixStrxfrm")
private external fun wasiLibcUnixStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    wasiLibcUnixStrxfrm(s.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixStrsignal")
private external fun wasiLibcUnixStrsignal(p0: Int): Int

public actual fun strsignal(sig: CInt): MutPtr =
    MutPtr(wasiLibcUnixStrsignal(sig.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixWcslen")
private external fun wasiLibcUnixWcslen(p0: Int): Long

public actual fun wcslen(buf: ConstPtr): SizeT =
    wasiLibcUnixWcslen(buf.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixWcstombs")
private external fun wasiLibcUnixWcstombs(p0: Int, p1: Int, p2: Long): Long

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasiLibcUnixWcstombs(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixMemchr")
private external fun wasiLibcUnixMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixMemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixWmemchr")
private external fun wasiLibcUnixWmemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixWmemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixMemcmp")
private external fun wasiLibcUnixMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcUnixMemcmp(cx.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMemcpy")
private external fun wasiLibcUnixMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixMemcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixMemmove")
private external fun wasiLibcUnixMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixMemmove(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixMemset")
private external fun wasiLibcUnixMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixMemset(dest.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixMemccpy")
private external fun wasiLibcUnixMemccpy(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixMemccpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetpwnam")
private external fun wasiLibcUnixGetpwnam(p0: Int): Int

public actual fun getpwnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixGetpwnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetpwuid")
private external fun wasiLibcUnixGetpwuid(p0: Int): Int

public actual fun getpwuid(uid: UidT): MutPtr =
    MutPtr(wasiLibcUnixGetpwuid(uid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixFprintf")
private external fun wasiLibcUnixFprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixFprintf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPrintf")
private external fun wasiLibcUnixPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixPrintf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSnprintf")
private external fun wasiLibcUnixSnprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixSnprintf(s.rawAddress.toInt(), n.toLong(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSprintf")
private external fun wasiLibcUnixSprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixSprintf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFscanf")
private external fun wasiLibcUnixFscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixFscanf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixScanf")
private external fun wasiLibcUnixScanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixScanf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSscanf")
private external fun wasiLibcUnixSscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixSscanf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetcharUnlocked")
private external fun wasiLibcUnixGetcharUnlocked(): Int

public actual fun getcharUnlocked(): CInt =
    wasiLibcUnixGetcharUnlocked().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPutcharUnlocked")
private external fun wasiLibcUnixPutcharUnlocked(p0: Int): Int

public actual fun putcharUnlocked(c: CInt): CInt =
    wasiLibcUnixPutcharUnlocked(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSocket")
private external fun wasiLibcUnixSocket(p0: Int, p1: Int, p2: Int): Int

public actual fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    wasiLibcUnixSocket(domain.toInt(), ty.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixConnect")
private external fun wasiLibcUnixConnect(p0: Int, p1: Int, p2: Int): Int

public actual fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    wasiLibcUnixConnect(socket.toInt(), address.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixListen")
private external fun wasiLibcUnixListen(p0: Int, p1: Int): Int

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    wasiLibcUnixListen(socket.toInt(), backlog.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAccept")
private external fun wasiLibcUnixAccept(p0: Int, p1: Int, p2: Int): Int

public actual fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasiLibcUnixAccept(socket.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetpeername")
private external fun wasiLibcUnixGetpeername(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasiLibcUnixGetpeername(socket.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetsockname")
private external fun wasiLibcUnixGetsockname(p0: Int, p1: Int, p2: Int): Int

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    wasiLibcUnixGetsockname(socket.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetsockopt")
private external fun wasiLibcUnixSetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    wasiLibcUnixSetsockopt(socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toInt(), optionLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSocketpair")
private external fun wasiLibcUnixSocketpair(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    wasiLibcUnixSocketpair(domain.toInt(), type.toInt(), protocol.toInt(), socketVector.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSendto")
private external fun wasiLibcUnixSendto(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    wasiLibcUnixSendto(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixShutdown")
private external fun wasiLibcUnixShutdown(p0: Int, p1: Int): Int

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    wasiLibcUnixShutdown(socket.toInt(), how.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixChmod")
private external fun wasiLibcUnixChmod(p0: Int, p1: Int): Int

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixChmod(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFchmod")
private external fun wasiLibcUnixFchmod(p0: Int, p1: Int): Int

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    wasiLibcUnixFchmod(fd.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFstat")
private external fun wasiLibcUnixFstat(p0: Int, p1: Int): Int

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcUnixFstat(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMkdir")
private external fun wasiLibcUnixMkdir(p0: Int, p1: Int): Int

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixMkdir(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStat")
private external fun wasiLibcUnixStat(p0: Int, p1: Int): Int

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixStat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPclose")
private external fun wasiLibcUnixPclose(p0: Int): Int

public actual fun pclose(stream: MutPtr): CInt =
    wasiLibcUnixPclose(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFdopen")
private external fun wasiLibcUnixFdopen(p0: Int, p1: Int): Int

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixFdopen(fd.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixFileno")
private external fun wasiLibcUnixFileno(p0: Int): Int

public actual fun fileno(stream: MutPtr): CInt =
    wasiLibcUnixFileno(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixOpen")
private external fun wasiLibcUnixOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixOpen(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCreat")
private external fun wasiLibcUnixCreat(p0: Int, p1: Int): Int

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixCreat(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFcntl")
private external fun wasiLibcUnixFcntl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixOpendir")
private external fun wasiLibcUnixOpendir(p0: Int): Int

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixOpendir(dirname.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixReaddir")
private external fun wasiLibcUnixReaddir(p0: Int): Int

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixReaddir(dirp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixClosedir")
private external fun wasiLibcUnixClosedir(p0: Int): Int

public actual fun closedir(dirp: MutPtr): CInt =
    wasiLibcUnixClosedir(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRewinddir")
private external fun wasiLibcUnixRewinddir(p0: Int)

public actual fun rewinddir(dirp: MutPtr) {
    wasiLibcUnixRewinddir(dirp.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixFchmodat")
private external fun wasiLibcUnixFchmodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    wasiLibcUnixFchmodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFchown")
private external fun wasiLibcUnixFchown(p0: Int, p1: Int, p2: Int): Int

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    wasiLibcUnixFchown(fd.toInt(), owner.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFchownat")
private external fun wasiLibcUnixFchownat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    wasiLibcUnixFchownat(dirfd.toInt(), pathname.rawAddress.toInt(), owner.toInt(), group.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFstatat")
private external fun wasiLibcUnixFstatat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasiLibcUnixFstatat(dirfd.toInt(), pathname.rawAddress.toInt(), buf.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinkat")
private external fun wasiLibcUnixLinkat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixLinkat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRenameat")
private external fun wasiLibcUnixRenameat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    wasiLibcUnixRenameat(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSymlinkat")
private external fun wasiLibcUnixSymlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    wasiLibcUnixSymlinkat(target.rawAddress.toInt(), newdirfd.toInt(), linkpath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixUnlinkat")
private external fun wasiLibcUnixUnlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixUnlinkat(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAccess")
private external fun wasiLibcUnixAccess(p0: Int, p1: Int): Int

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    wasiLibcUnixAccess(path.rawAddress.toInt(), amode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAlarm")
private external fun wasiLibcUnixAlarm(p0: Int): Int

public actual fun alarm(seconds: CUint): CUint =
    wasiLibcUnixAlarm(seconds.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixChdir")
private external fun wasiLibcUnixChdir(p0: Int): Int

public actual fun chdir(dir: ConstPtr): CInt =
    wasiLibcUnixChdir(dir.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFchdir")
private external fun wasiLibcUnixFchdir(p0: Int): Int

public actual fun fchdir(dirfd: CInt): CInt =
    wasiLibcUnixFchdir(dirfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixChown")
private external fun wasiLibcUnixChown(p0: Int, p1: Int, p2: Int): Int

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasiLibcUnixChown(path.rawAddress.toInt(), uid.toInt(), gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLchown")
private external fun wasiLibcUnixLchown(p0: Int, p1: Int, p2: Int): Int

public actual fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    wasiLibcUnixLchown(path.rawAddress.toInt(), uid.toInt(), gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixClose")
private external fun wasiLibcUnixClose(p0: Int): Int

public actual fun close(fd: CInt): CInt =
    wasiLibcUnixClose(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixDup")
private external fun wasiLibcUnixDup(p0: Int): Int

public actual fun dup(fd: CInt): CInt =
    wasiLibcUnixDup(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixDup2")
private external fun wasiLibcUnixDup2(p0: Int, p1: Int): Int

public actual fun dup2(src: CInt, dst: CInt): CInt =
    wasiLibcUnixDup2(src.toInt(), dst.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixExecl")
private external fun wasiLibcUnixExecl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixExecl(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixExecle")
private external fun wasiLibcUnixExecle(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixExecle(path.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixExeclp")
private external fun wasiLibcUnixExeclp(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixExeclp(file.rawAddress.toInt(), arg0.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixExecv")
private external fun wasiLibcUnixExecv(p0: Int, p1: Int): Int

public actual fun execv(prog: ConstPtr, argv: ConstPtr): CInt =
    wasiLibcUnixExecv(prog.rawAddress.toInt(), argv.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixExecve")
private external fun wasiLibcUnixExecve(p0: Int, p1: Int, p2: Int): Int

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixExecve(prog.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixExecvp")
private external fun wasiLibcUnixExecvp(p0: Int, p1: Int): Int

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    wasiLibcUnixExecvp(c.rawAddress.toInt(), argv.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFork")
private external fun wasiLibcUnixFork(): Int

public actual fun fork(): PidT =
    wasiLibcUnixFork()

@kotlin.wasm.WasmImport("libc", "libcUnixFpathconf")
private external fun wasiLibcUnixFpathconf(p0: Int, p1: Int): Long

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    wasiLibcUnixFpathconf(filedes.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixGetcwd")
private external fun wasiLibcUnixGetcwd(p0: Int, p1: Long): Int

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixGetcwd(buf.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetegid")
private external fun wasiLibcUnixGetegid(): Int

public actual fun getegid(): GidT =
    wasiLibcUnixGetegid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGeteuid")
private external fun wasiLibcUnixGeteuid(): Int

public actual fun geteuid(): UidT =
    wasiLibcUnixGeteuid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetgid")
private external fun wasiLibcUnixGetgid(): Int

public actual fun getgid(): GidT =
    wasiLibcUnixGetgid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetgroups")
private external fun wasiLibcUnixGetgroups(p0: Int, p1: Int): Int

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    wasiLibcUnixGetgroups(ngroupsMax.toInt(), groups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetlogin")
private external fun wasiLibcUnixGetlogin(): Int

public actual fun getlogin(): MutPtr =
    MutPtr(wasiLibcUnixGetlogin().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetopt")
private external fun wasiLibcUnixGetopt(p0: Int, p1: Int, p2: Int): Int

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    wasiLibcUnixGetopt(argc.toInt(), argv.rawAddress.toInt(), optstr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetpgid")
private external fun wasiLibcUnixGetpgid(p0: Int): Int

public actual fun getpgid(pid: PidT): PidT =
    wasiLibcUnixGetpgid(pid)

@kotlin.wasm.WasmImport("libc", "libcUnixGetpgrp")
private external fun wasiLibcUnixGetpgrp(): Int

public actual fun getpgrp(): PidT =
    wasiLibcUnixGetpgrp()

@kotlin.wasm.WasmImport("libc", "libcUnixGetpid")
private external fun wasiLibcUnixGetpid(): Int

public actual fun getpid(): PidT =
    wasiLibcUnixGetpid()

@kotlin.wasm.WasmImport("libc", "libcUnixGetppid")
private external fun wasiLibcUnixGetppid(): Int

public actual fun getppid(): PidT =
    wasiLibcUnixGetppid()

@kotlin.wasm.WasmImport("libc", "libcUnixGetuid")
private external fun wasiLibcUnixGetuid(): Int

public actual fun getuid(): UidT =
    wasiLibcUnixGetuid().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIsatty")
private external fun wasiLibcUnixIsatty(p0: Int): Int

public actual fun isatty(fd: CInt): CInt =
    wasiLibcUnixIsatty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLink")
private external fun wasiLibcUnixLink(p0: Int, p1: Int): Int

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    wasiLibcUnixLink(src.rawAddress.toInt(), dst.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLseek")
private external fun wasiLibcUnixLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasiLibcUnixLseek(fd.toInt(), offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixPathconf")
private external fun wasiLibcUnixPathconf(p0: Int, p1: Int): Long

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    wasiLibcUnixPathconf(path.rawAddress.toInt(), name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixPipe")
private external fun wasiLibcUnixPipe(p0: Int): Int

public actual fun pipe(fds: MutPtr): CInt =
    wasiLibcUnixPipe(fds.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPosixMemalign")
private external fun wasiLibcUnixPosixMemalign(p0: Int, p1: Long, p2: Long): Int

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasiLibcUnixPosixMemalign(memptr.rawAddress.toInt(), align.toLong(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAlignedAlloc")
private external fun wasiLibcUnixAlignedAlloc(p0: Long, p1: Long): Int

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixAlignedAlloc(alignment.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRead")
private external fun wasiLibcUnixRead(p0: Int, p1: Int, p2: Long): Long

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasiLibcUnixRead(fd.toInt(), buf.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRmdir")
private external fun wasiLibcUnixRmdir(p0: Int): Int

public actual fun rmdir(path: ConstPtr): CInt =
    wasiLibcUnixRmdir(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSeteuid")
private external fun wasiLibcUnixSeteuid(p0: Int): Int

public actual fun seteuid(uid: UidT): CInt =
    wasiLibcUnixSeteuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetegid")
private external fun wasiLibcUnixSetegid(p0: Int): Int

public actual fun setegid(gid: GidT): CInt =
    wasiLibcUnixSetegid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetgid")
private external fun wasiLibcUnixSetgid(p0: Int): Int

public actual fun setgid(gid: GidT): CInt =
    wasiLibcUnixSetgid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetpgid")
private external fun wasiLibcUnixSetpgid(p0: Int, p1: Int): Int

public actual fun setpgid(pid: PidT, pgid: PidT): CInt =
    wasiLibcUnixSetpgid(pid, pgid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetsid")
private external fun wasiLibcUnixSetsid(): Int

public actual fun setsid(): PidT =
    wasiLibcUnixSetsid()

@kotlin.wasm.WasmImport("libc", "libcUnixSetuid")
private external fun wasiLibcUnixSetuid(p0: Int): Int

public actual fun setuid(uid: UidT): CInt =
    wasiLibcUnixSetuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetreuid")
private external fun wasiLibcUnixSetreuid(p0: Int, p1: Int): Int

public actual fun setreuid(ruid: UidT, euid: UidT): CInt =
    wasiLibcUnixSetreuid(ruid.toInt(), euid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetregid")
private external fun wasiLibcUnixSetregid(p0: Int, p1: Int): Int

public actual fun setregid(rgid: GidT, egid: GidT): CInt =
    wasiLibcUnixSetregid(rgid.toInt(), egid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSleep")
private external fun wasiLibcUnixSleep(p0: Int): Int

public actual fun sleep(secs: CUint): CUint =
    wasiLibcUnixSleep(secs.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixNanosleep")
private external fun wasiLibcUnixNanosleep(p0: Int, p1: Int): Int

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixNanosleep(rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTcgetpgrp")
private external fun wasiLibcUnixTcgetpgrp(p0: Int): Int

public actual fun tcgetpgrp(fd: CInt): PidT =
    wasiLibcUnixTcgetpgrp(fd.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixTcsetpgrp")
private external fun wasiLibcUnixTcsetpgrp(p0: Int, p1: Int): Int

public actual fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    wasiLibcUnixTcsetpgrp(fd.toInt(), pgrp).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTtyname")
private external fun wasiLibcUnixTtyname(p0: Int): Int

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(wasiLibcUnixTtyname(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixTtynameR")
private external fun wasiLibcUnixTtynameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ttynameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixTtynameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixUnlink")
private external fun wasiLibcUnixUnlink(p0: Int): Int

public actual fun unlink(c: ConstPtr): CInt =
    wasiLibcUnixUnlink(c.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixWait")
private external fun wasiLibcUnixWait(p0: Int): Int

public actual fun wait(status: MutPtr): PidT =
    wasiLibcUnixWait(status.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixWaitpid")
private external fun wasiLibcUnixWaitpid(p0: Int, p1: Int, p2: Int): Int

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    wasiLibcUnixWaitpid(pid, status.rawAddress.toInt(), options.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixWrite")
private external fun wasiLibcUnixWrite(p0: Int, p1: Int, p2: Long): Long

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasiLibcUnixWrite(fd.toInt(), buf.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixPread")
private external fun wasiLibcUnixPread(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    wasiLibcUnixPread(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixPwrite")
private external fun wasiLibcUnixPwrite(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    wasiLibcUnixPwrite(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixUmask")
private external fun wasiLibcUnixUmask(p0: Int): Int

public actual fun umask(mask: ModeT): ModeT =
    wasiLibcUnixUmask(mask.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixUtime")
private external fun wasiLibcUnixUtime(p0: Int, p1: Int): Int

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    wasiLibcUnixUtime(file.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixKill")
private external fun wasiLibcUnixKill(p0: Int, p1: Int): Int

public actual fun kill(pid: PidT, sig: CInt): CInt =
    wasiLibcUnixKill(pid, sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixKillpg")
private external fun wasiLibcUnixKillpg(p0: Int, p1: Int): Int

public actual fun killpg(pgrp: PidT, sig: CInt): CInt =
    wasiLibcUnixKillpg(pgrp, sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMlock")
private external fun wasiLibcUnixMlock(p0: Int, p1: Long): Int

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixMlock(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMunlock")
private external fun wasiLibcUnixMunlock(p0: Int, p1: Long): Int

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixMunlock(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMlockall")
private external fun wasiLibcUnixMlockall(p0: Int): Int

public actual fun mlockall(flags: CInt): CInt =
    wasiLibcUnixMlockall(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMunlockall")
private external fun wasiLibcUnixMunlockall(): Int

public actual fun munlockall(): CInt =
    wasiLibcUnixMunlockall().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMmap")
private external fun wasiLibcUnixMmap(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasiLibcUnixMmap(addr.rawAddress.toInt(), len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixMunmap")
private external fun wasiLibcUnixMunmap(p0: Int, p1: Long): Int

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasiLibcUnixMunmap(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixIfNametoindex")
private external fun wasiLibcUnixIfNametoindex(p0: Int): Int

public actual fun ifNametoindex(ifname: ConstPtr): CUint =
    wasiLibcUnixIfNametoindex(ifname.rawAddress.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixIfIndextoname")
private external fun wasiLibcUnixIfIndextoname(p0: Int, p1: Int): Int

public actual fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixIfIndextoname(ifindex.toInt(), ifname.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLstat")
private external fun wasiLibcUnixLstat(p0: Int, p1: Int): Int

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixLstat(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFsync")
private external fun wasiLibcUnixFsync(p0: Int): Int

public actual fun fsync(fd: CInt): CInt =
    wasiLibcUnixFsync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetenv")
private external fun wasiLibcUnixSetenv(p0: Int, p1: Int, p2: Int): Int

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    wasiLibcUnixSetenv(name.rawAddress.toInt(), value.rawAddress.toInt(), overwrite.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixUnsetenv")
private external fun wasiLibcUnixUnsetenv(p0: Int): Int

public actual fun unsetenv(name: ConstPtr): CInt =
    wasiLibcUnixUnsetenv(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSymlink")
private external fun wasiLibcUnixSymlink(p0: Int, p1: Int): Int

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    wasiLibcUnixSymlink(path1.rawAddress.toInt(), path2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTruncate")
private external fun wasiLibcUnixTruncate(p0: Int, p1: Long): Int

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    wasiLibcUnixTruncate(path.rawAddress.toInt(), length).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFtruncate")
private external fun wasiLibcUnixFtruncate(p0: Int, p1: Long): Int

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasiLibcUnixFtruncate(fd.toInt(), length).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSignal")
private external fun wasiLibcUnixSignal(p0: Int, p1: Long): Long

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    wasiLibcUnixSignal(signum.toInt(), handler.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixGetrusage")
private external fun wasiLibcUnixGetrusage(p0: Int, p1: Int): Int

public actual fun getrusage(resource: CInt, usage: MutPtr): CInt =
    wasiLibcUnixGetrusage(resource.toInt(), usage.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRealpath")
private external fun wasiLibcUnixRealpath(p0: Int, p1: Int): Int

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixRealpath(pathname.rawAddress.toInt(), resolved.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixTimes")
private external fun wasiLibcUnixTimes(p0: Int): Long

public actual fun times(buf: MutPtr): ClockT =
    wasiLibcUnixTimes(buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadSelf")
private external fun wasiLibcUnixPthreadSelf(): Long

public actual fun pthreadSelf(): PthreadT =
    wasiLibcUnixPthreadSelf().toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadEqual")
private external fun wasiLibcUnixPthreadEqual(p0: Long, p1: Long): Int

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasiLibcUnixPthreadEqual(t1.toLong(), t2.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadJoin")
private external fun wasiLibcUnixPthreadJoin(p0: Long, p1: Int): Int

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasiLibcUnixPthreadJoin(native.toLong(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadExit")
private external fun wasiLibcUnixPthreadExit(p0: Int)

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasiLibcUnixPthreadExit(value.rawAddress.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadAttrInit")
private external fun wasiLibcUnixPthreadAttrInit(p0: Int): Int

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasiLibcUnixPthreadAttrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadAttrDestroy")
private external fun wasiLibcUnixPthreadAttrDestroy(p0: Int): Int

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixPthreadAttrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadAttrGetstacksize")
private external fun wasiLibcUnixPthreadAttrGetstacksize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixPthreadAttrGetstacksize(attr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadAttrSetstacksize")
private external fun wasiLibcUnixPthreadAttrSetstacksize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasiLibcUnixPthreadAttrSetstacksize(attr.rawAddress.toInt(), stackSize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadAttrSetdetachstate")
private external fun wasiLibcUnixPthreadAttrSetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    wasiLibcUnixPthreadAttrSetdetachstate(attr.rawAddress.toInt(), state.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadDetach")
private external fun wasiLibcUnixPthreadDetach(p0: Long): Int

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasiLibcUnixPthreadDetach(thread.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSchedYield")
private external fun wasiLibcUnixSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcUnixSchedYield().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadKeyCreate")
private external fun wasiLibcUnixPthreadKeyCreate(p0: Int, p1: Int): Int

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasiLibcUnixPthreadKeyCreate(key.rawAddress.toInt(), (dtor?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadKeyDelete")
private external fun wasiLibcUnixPthreadKeyDelete(p0: Int): Int

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasiLibcUnixPthreadKeyDelete(key.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadGetspecific")
private external fun wasiLibcUnixPthreadGetspecific(p0: Int): Int

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasiLibcUnixPthreadGetspecific(key.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadSetspecific")
private external fun wasiLibcUnixPthreadSetspecific(p0: Int, p1: Int): Int

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasiLibcUnixPthreadSetspecific(key.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexInit")
private external fun wasiLibcUnixPthreadMutexInit(p0: Int, p1: Int): Int

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasiLibcUnixPthreadMutexInit(lock.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexDestroy")
private external fun wasiLibcUnixPthreadMutexDestroy(p0: Int): Int

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasiLibcUnixPthreadMutexDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexLock")
private external fun wasiLibcUnixPthreadMutexLock(p0: Int): Int

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadMutexLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexTrylock")
private external fun wasiLibcUnixPthreadMutexTrylock(p0: Int): Int

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadMutexTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexUnlock")
private external fun wasiLibcUnixPthreadMutexUnlock(p0: Int): Int

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadMutexUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexattrInit")
private external fun wasiLibcUnixPthreadMutexattrInit(p0: Int): Int

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasiLibcUnixPthreadMutexattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexattrDestroy")
private external fun wasiLibcUnixPthreadMutexattrDestroy(p0: Int): Int

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixPthreadMutexattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadMutexattrSettype")
private external fun wasiLibcUnixPthreadMutexattrSettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasiLibcUnixPthreadMutexattrSettype(attr.rawAddress.toInt(), type.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondInit")
private external fun wasiLibcUnixPthreadCondInit(p0: Int, p1: Int): Int

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasiLibcUnixPthreadCondInit(cond.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondWait")
private external fun wasiLibcUnixPthreadCondWait(p0: Int, p1: Int): Int

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasiLibcUnixPthreadCondWait(cond.rawAddress.toInt(), lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondTimedwait")
private external fun wasiLibcUnixPthreadCondTimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixPthreadCondTimedwait(cond.rawAddress.toInt(), lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondSignal")
private external fun wasiLibcUnixPthreadCondSignal(p0: Int): Int

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasiLibcUnixPthreadCondSignal(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondBroadcast")
private external fun wasiLibcUnixPthreadCondBroadcast(p0: Int): Int

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasiLibcUnixPthreadCondBroadcast(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondDestroy")
private external fun wasiLibcUnixPthreadCondDestroy(p0: Int): Int

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasiLibcUnixPthreadCondDestroy(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondattrInit")
private external fun wasiLibcUnixPthreadCondattrInit(p0: Int): Int

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasiLibcUnixPthreadCondattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadCondattrDestroy")
private external fun wasiLibcUnixPthreadCondattrDestroy(p0: Int): Int

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixPthreadCondattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockInit")
private external fun wasiLibcUnixPthreadRwlockInit(p0: Int, p1: Int): Int

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasiLibcUnixPthreadRwlockInit(lock.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockDestroy")
private external fun wasiLibcUnixPthreadRwlockDestroy(p0: Int): Int

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockRdlock")
private external fun wasiLibcUnixPthreadRwlockRdlock(p0: Int): Int

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockRdlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockTryrdlock")
private external fun wasiLibcUnixPthreadRwlockTryrdlock(p0: Int): Int

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockTryrdlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockWrlock")
private external fun wasiLibcUnixPthreadRwlockWrlock(p0: Int): Int

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockWrlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockTrywrlock")
private external fun wasiLibcUnixPthreadRwlockTrywrlock(p0: Int): Int

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockTrywrlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockUnlock")
private external fun wasiLibcUnixPthreadRwlockUnlock(p0: Int): Int

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockattrInit")
private external fun wasiLibcUnixPthreadRwlockattrInit(p0: Int): Int

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPthreadRwlockattrDestroy")
private external fun wasiLibcUnixPthreadRwlockattrDestroy(p0: Int): Int

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixPthreadRwlockattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetsockopt")
private external fun wasiLibcUnixGetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasiLibcUnixGetsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toInt(), optlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRaise")
private external fun wasiLibcUnixRaise(p0: Int): Int

public actual fun raise(signum: CInt): CInt =
    wasiLibcUnixRaise(signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixUtimes")
private external fun wasiLibcUnixUtimes(p0: Int, p1: Int): Int

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixUtimes(filename.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixDlopen")
private external fun wasiLibcUnixDlopen(p0: Int, p1: Int): Int

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasiLibcUnixDlopen(filename.rawAddress.toInt(), flag.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixDlerror")
private external fun wasiLibcUnixDlerror(): Int

public actual fun dlerror(): MutPtr =
    MutPtr(wasiLibcUnixDlerror().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixDlsym")
private external fun wasiLibcUnixDlsym(p0: Int, p1: Int): Int

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixDlsym(handle.rawAddress.toInt(), symbol.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixDlclose")
private external fun wasiLibcUnixDlclose(p0: Int): Int

public actual fun dlclose(handle: MutPtr): CInt =
    wasiLibcUnixDlclose(handle.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGetaddrinfo")
private external fun wasiLibcUnixGetaddrinfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    wasiLibcUnixGetaddrinfo(node.rawAddress.toInt(), service.rawAddress.toInt(), hints.rawAddress.toInt(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFreeaddrinfo")
private external fun wasiLibcUnixFreeaddrinfo(p0: Int)

public actual fun freeaddrinfo(res: MutPtr) {
    wasiLibcUnixFreeaddrinfo(res.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHstrerror")
private external fun wasiLibcUnixHstrerror(p0: Int): Int

public actual fun hstrerror(errcode: CInt): ConstPtr =
    ConstPtr(wasiLibcUnixHstrerror(errcode.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGaiStrerror")
private external fun wasiLibcUnixGaiStrerror(p0: Int): Int

public actual fun gaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr(wasiLibcUnixGaiStrerror(errcode.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixResInit")
private external fun wasiLibcUnixResInit(): Int

public actual fun resInit(): CInt =
    wasiLibcUnixResInit().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGmtimeR")
private external fun wasiLibcUnixGmtimeR(p0: Int, p1: Int): Int

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixGmtimeR(timeP.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLocaltimeR")
private external fun wasiLibcUnixLocaltimeR(p0: Int, p1: Int): Int

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLocaltimeR(timeP.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixMktime")
private external fun wasiLibcUnixMktime(p0: Int): Long

public actual fun mktime(tm: MutPtr): TimeT =
    wasiLibcUnixMktime(tm.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixTime")
private external fun wasiLibcUnixTime(p0: Int): Long

public actual fun time(time: MutPtr): TimeT =
    wasiLibcUnixTime(time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixGmtime")
private external fun wasiLibcUnixGmtime(p0: Int): Int

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixGmtime(timeP.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLocaltime")
private external fun wasiLibcUnixLocaltime(p0: Int): Int

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLocaltime(timeP.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixDifftime")
private external fun wasiLibcUnixDifftime(p0: Long, p1: Long): Double

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    wasiLibcUnixDifftime(time1, time0).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixTimegm")
private external fun wasiLibcUnixTimegm(p0: Int): Long

public actual fun timegm(tm: MutPtr): TimeT =
    wasiLibcUnixTimegm(tm.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixMknod")
private external fun wasiLibcUnixMknod(p0: Int, p1: Int, p2: Int): Int

public actual fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixMknod(pathname.rawAddress.toInt(), mode.toInt(), dev).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGethostname")
private external fun wasiLibcUnixGethostname(p0: Int, p1: Long): Int

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixGethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixEndservent")
private external fun wasiLibcUnixEndservent()

public actual fun endservent() {
    wasiLibcUnixEndservent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixGetservbyname")
private external fun wasiLibcUnixGetservbyname(p0: Int, p1: Int): Int

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixGetservbyname(name.rawAddress.toInt(), proto.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetservbyport")
private external fun wasiLibcUnixGetservbyport(p0: Int, p1: Int): Int

public actual fun getservbyport(port: CInt, proto: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixGetservbyport(port.toInt(), proto.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetservent")
private external fun wasiLibcUnixGetservent(): Int

public actual fun getservent(): MutPtr =
    MutPtr(wasiLibcUnixGetservent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSetservent")
private external fun wasiLibcUnixSetservent(p0: Int)

public actual fun setservent(stayopen: CInt) {
    wasiLibcUnixSetservent(stayopen.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixGetprotobyname")
private external fun wasiLibcUnixGetprotobyname(p0: Int): Int

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixGetprotobyname(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetprotobynumber")
private external fun wasiLibcUnixGetprotobynumber(p0: Int): Int

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(wasiLibcUnixGetprotobynumber(proto.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixChroot")
private external fun wasiLibcUnixChroot(p0: Int): Int

public actual fun chroot(name: ConstPtr): CInt =
    wasiLibcUnixChroot(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixUsleep")
private external fun wasiLibcUnixUsleep(p0: Int): Int

public actual fun usleep(secs: CUint): CInt =
    wasiLibcUnixUsleep(secs.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSend")
private external fun wasiLibcUnixSend(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    wasiLibcUnixSend(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRecv")
private external fun wasiLibcUnixRecv(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    wasiLibcUnixRecv(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixPutenv")
private external fun wasiLibcUnixPutenv(p0: Int): Int

public actual fun putenv(string: MutPtr): CInt =
    wasiLibcUnixPutenv(string.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPoll")
private external fun wasiLibcUnixPoll(p0: Int, p1: Long, p2: Int): Int

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    wasiLibcUnixPoll(fds.rawAddress.toInt(), nfds.toLong(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSelect")
private external fun wasiLibcUnixSelect(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    wasiLibcUnixSelect(nfds.toInt(), readfds.rawAddress.toInt(), writefds.rawAddress.toInt(), errorfds.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSetlocale")
private external fun wasiLibcUnixSetlocale(p0: Int, p1: Int): Int

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSetlocale(category.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLocaleconv")
private external fun wasiLibcUnixLocaleconv(): Int

public actual fun localeconv(): MutPtr =
    MutPtr(wasiLibcUnixLocaleconv().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSemWait")
private external fun wasiLibcUnixSemWait(p0: Int): Int

public actual fun semWait(sem: MutPtr): CInt =
    wasiLibcUnixSemWait(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSemTrywait")
private external fun wasiLibcUnixSemTrywait(p0: Int): Int

public actual fun semTrywait(sem: MutPtr): CInt =
    wasiLibcUnixSemTrywait(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSemPost")
private external fun wasiLibcUnixSemPost(p0: Int): Int

public actual fun semPost(sem: MutPtr): CInt =
    wasiLibcUnixSemPost(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStatvfs")
private external fun wasiLibcUnixStatvfs(p0: Int, p1: Int): Int

public actual fun statvfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixStatvfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFstatvfs")
private external fun wasiLibcUnixFstatvfs(p0: Int, p1: Int): Int

public actual fun fstatvfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixFstatvfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigemptyset")
private external fun wasiLibcUnixSigemptyset(p0: Int): Int

public actual fun sigemptyset(set: MutPtr): CInt =
    wasiLibcUnixSigemptyset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigaddset")
private external fun wasiLibcUnixSigaddset(p0: Int, p1: Int): Int

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasiLibcUnixSigaddset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigfillset")
private external fun wasiLibcUnixSigfillset(p0: Int): Int

public actual fun sigfillset(set: MutPtr): CInt =
    wasiLibcUnixSigfillset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigdelset")
private external fun wasiLibcUnixSigdelset(p0: Int, p1: Int): Int

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasiLibcUnixSigdelset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigismember")
private external fun wasiLibcUnixSigismember(p0: Int, p1: Int): Int

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasiLibcUnixSigismember(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigprocmask")
private external fun wasiLibcUnixSigprocmask(p0: Int, p1: Int, p2: Int): Int

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixSigprocmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigpending")
private external fun wasiLibcUnixSigpending(p0: Int): Int

public actual fun sigpending(set: MutPtr): CInt =
    wasiLibcUnixSigpending(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSysconf")
private external fun wasiLibcUnixSysconf(p0: Int): Long

public actual fun sysconf(name: CInt): CLong =
    wasiLibcUnixSysconf(name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixMkfifo")
private external fun wasiLibcUnixMkfifo(p0: Int, p1: Int): Int

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixMkfifo(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFseeko")
private external fun wasiLibcUnixFseeko(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasiLibcUnixFseeko(stream.rawAddress.toInt(), offset, whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFtello")
private external fun wasiLibcUnixFtello(p0: Int): Long

public actual fun ftello(stream: MutPtr): OffT =
    wasiLibcUnixFtello(stream.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixTcdrain")
private external fun wasiLibcUnixTcdrain(p0: Int): Int

public actual fun tcdrain(fd: CInt): CInt =
    wasiLibcUnixTcdrain(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCfgetispeed")
private external fun wasiLibcUnixCfgetispeed(p0: Int): Long

public actual fun cfgetispeed(termios: ConstPtr): SpeedT =
    wasiLibcUnixCfgetispeed(termios.rawAddress.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixCfgetospeed")
private external fun wasiLibcUnixCfgetospeed(p0: Int): Long

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    wasiLibcUnixCfgetospeed(termios.rawAddress.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixCfsetispeed")
private external fun wasiLibcUnixCfsetispeed(p0: Int, p1: Long): Int

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcUnixCfsetispeed(termios.rawAddress.toInt(), speed.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCfsetospeed")
private external fun wasiLibcUnixCfsetospeed(p0: Int, p1: Long): Int

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcUnixCfsetospeed(termios.rawAddress.toInt(), speed.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTcgetattr")
private external fun wasiLibcUnixTcgetattr(p0: Int, p1: Int): Int

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    wasiLibcUnixTcgetattr(fd.toInt(), termios.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTcsetattr")
private external fun wasiLibcUnixTcsetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    wasiLibcUnixTcsetattr(fd.toInt(), optionalActions.toInt(), termios.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTcflow")
private external fun wasiLibcUnixTcflow(p0: Int, p1: Int): Int

public actual fun tcflow(fd: CInt, action: CInt): CInt =
    wasiLibcUnixTcflow(fd.toInt(), action.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTcflush")
private external fun wasiLibcUnixTcflush(p0: Int, p1: Int): Int

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    wasiLibcUnixTcflush(fd.toInt(), action.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixTcgetsid")
private external fun wasiLibcUnixTcgetsid(p0: Int): Int

public actual fun tcgetsid(fd: CInt): PidT =
    wasiLibcUnixTcgetsid(fd.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixTcsendbreak")
private external fun wasiLibcUnixTcsendbreak(p0: Int, p1: Int): Int

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    wasiLibcUnixTcsendbreak(fd.toInt(), duration.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMkstemp")
private external fun wasiLibcUnixMkstemp(p0: Int): Int

public actual fun mkstemp(template: MutPtr): CInt =
    wasiLibcUnixMkstemp(template.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMkdtemp")
private external fun wasiLibcUnixMkdtemp(p0: Int): Int

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixMkdtemp(template.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixTmpnam")
private external fun wasiLibcUnixTmpnam(p0: Int): Int

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixTmpnam(ptr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixOpenlog")
private external fun wasiLibcUnixOpenlog(p0: Int, p1: Int, p2: Int)

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    wasiLibcUnixOpenlog(ident.rawAddress.toInt(), logopt.toInt(), facility.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCloselog")
private external fun wasiLibcUnixCloselog()

public actual fun closelog() {
    wasiLibcUnixCloselog()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSetlogmask")
private external fun wasiLibcUnixSetlogmask(p0: Int): Int

public actual fun setlogmask(maskpri: CInt): CInt =
    wasiLibcUnixSetlogmask(maskpri.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSyslog")
private external fun wasiLibcUnixSyslog(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long)

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcUnixSyslog(priority.toInt(), message.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixNice")
private external fun wasiLibcUnixNice(p0: Int): Int

public actual fun nice(incr: CInt): CInt =
    wasiLibcUnixNice(incr.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixGrantpt")
private external fun wasiLibcUnixGrantpt(p0: Int): Int

public actual fun grantpt(fd: CInt): CInt =
    wasiLibcUnixGrantpt(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPosixOpenpt")
private external fun wasiLibcUnixPosixOpenpt(p0: Int): Int

public actual fun posixOpenpt(flags: CInt): CInt =
    wasiLibcUnixPosixOpenpt(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixPtsname")
private external fun wasiLibcUnixPtsname(p0: Int): Int

public actual fun ptsname(fd: CInt): MutPtr =
    MutPtr(wasiLibcUnixPtsname(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixUnlockpt")
private external fun wasiLibcUnixUnlockpt(p0: Int): Int

public actual fun unlockpt(fd: CInt): CInt =
    wasiLibcUnixUnlockpt(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStrcasestr")
private external fun wasiLibcUnixStrcasestr(p0: Int, p1: Int): Int

public actual fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixStrcasestr(cs.rawAddress.toInt(), ct.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetline")
private external fun wasiLibcUnixGetline(p0: Int, p1: Int, p2: Int): Long

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    wasiLibcUnixGetline(lineptr.rawAddress.toInt(), n.rawAddress.toInt(), stream.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLockf")
private external fun wasiLibcUnixLockf(p0: Int, p1: Int, p2: Long): Int

public actual fun lockf(fd: CInt, cmd: CInt, len: OffT): CInt =
    wasiLibcUnixLockf(fd.toInt(), cmd.toInt(), len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAdjtime")
private external fun wasiLibcUnixAdjtime(p0: Int, p1: Int): Int

public actual fun adjtime(delta: ConstPtr, olddelta: MutPtr): CInt =
    wasiLibcUnixAdjtime(delta.rawAddress.toInt(), olddelta.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixStpncpy")
private external fun wasiLibcUnixStpncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun stpncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixStpncpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSigqueue")
private external fun wasiLibcUnixSigqueue(p0: Int, p1: Int, p2: Int): Int

public actual fun sigqueue(pid: PidT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.TYPE_LAYOUT
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasiLibcUnixSigqueue(pid, sig.toInt(), valueAddr.toInt()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixConfstr")
private external fun wasiLibcUnixConfstr(p0: Int, p1: Int, p2: Long): Long

public actual fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    wasiLibcUnixConfstr(name.toInt(), buf.rawAddress.toInt(), len.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixDladdr")
private external fun wasiLibcUnixDladdr(p0: Int, p1: Int): Int

public actual fun dladdr(addr: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixDladdr(addr.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFlock")
private external fun wasiLibcUnixFlock(p0: Int, p1: Int): Int

public actual fun flock(fd: CInt, operation: CInt): CInt =
    wasiLibcUnixFlock(fd.toInt(), operation.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixOpenWmemstream")
private external fun wasiLibcUnixOpenWmemstream(p0: Int, p1: Int): Int

public actual fun openWmemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixOpenWmemstream(ptr.rawAddress.toInt(), sizeloc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixGetsid")
private external fun wasiLibcUnixGetsid(p0: Int): Int

public actual fun getsid(pid: PidT): PidT =
    wasiLibcUnixGetsid(pid)

@kotlin.wasm.WasmImport("libc", "libcUnixPause")
private external fun wasiLibcUnixPause(): Int

public actual fun pause(): CInt =
    wasiLibcUnixPause().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixMkdirat")
private external fun wasiLibcUnixMkdirat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixMkdirat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixOpenat")
private external fun wasiLibcUnixOpenat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixOpenat(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFdopendir")
private external fun wasiLibcUnixFdopendir(p0: Int): Int

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(wasiLibcUnixFdopendir(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixReaddirR")
private external fun wasiLibcUnixReaddirR(p0: Int, p1: Int, p2: Int): Int

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasiLibcUnixReaddirR(dirp.rawAddress.toInt(), entry.rawAddress.toInt(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixReadlinkat")
private external fun wasiLibcUnixReadlinkat(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    wasiLibcUnixReadlinkat(dirfd.toInt(), pathname.rawAddress.toInt(), buf.rawAddress.toInt(), bufsiz.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixFmemopen")
private external fun wasiLibcUnixFmemopen(p0: Int, p1: Long, p2: Int): Int

public actual fun fmemopen(buf: MutPtr, size: SizeT, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixFmemopen(buf.rawAddress.toInt(), size.toLong(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixOpenMemstream")
private external fun wasiLibcUnixOpenMemstream(p0: Int, p1: Int): Int

public actual fun openMemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixOpenMemstream(ptr.rawAddress.toInt(), sizeloc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAtexit")
private external fun wasiLibcUnixAtexit(p0: Int): Int

public actual fun atexit(cb: CFnPtr): CInt =
    wasiLibcUnixAtexit(cb.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSigaction")
private external fun wasiLibcUnixSigaction(p0: Int, p1: Int, p2: Int): Int

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    wasiLibcUnixSigaction(signum.toInt(), act.rawAddress.toInt(), oldact.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixReadlink")
private external fun wasiLibcUnixReadlink(p0: Int, p1: Int, p2: Long): Long

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    wasiLibcUnixReadlink(path.rawAddress.toInt(), buf.rawAddress.toInt(), bufsz.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixPselect")
private external fun wasiLibcUnixPselect(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixPselect(nfds.toInt(), readfds.rawAddress.toInt(), writefds.rawAddress.toInt(), errorfds.rawAddress.toInt(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCfmakeraw")
private external fun wasiLibcUnixCfmakeraw(p0: Int)

public actual fun cfmakeraw(termios: MutPtr) {
    wasiLibcUnixCfmakeraw(termios.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCfsetspeed")
private external fun wasiLibcUnixCfsetspeed(p0: Int, p1: Long): Int

public actual fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    wasiLibcUnixCfsetspeed(termios.rawAddress.toInt(), speed.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixFnmatch")
private external fun wasiLibcUnixFnmatch(p0: Int, p1: Int, p2: Int): Int

public actual fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixFnmatch(pattern.rawAddress.toInt(), name.rawAddress.toInt(), flags.toInt()).toCInt()
