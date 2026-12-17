@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.wasi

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

private val wasiNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual var ENVIRON: MutPtr
    get() = MutPtr((wasiNapiAddon.libcWasiGetENVIRON() as String).toLong())
    set(value) {
        wasiNapiAddon.libcWasiSetENVIRON(value.rawAddress.toString())
    }

public actual val CLOCK_MONOTONIC1: UByte
    get() = (wasiNapiAddon.libcWasiGetCLOCKMONOTONIC1() as Int).toUByte()

public actual val CLOCK_REALTIME1: UByte
    get() = (wasiNapiAddon.libcWasiGetCLOCKREALTIME1() as Int).toUByte()

public actual fun exit(code: CInt): Nothing {
    wasiNapiAddon.libcWasiExit(code.toInt())
    kmAbort()
}

public actual fun abort(): Nothing {
    wasiNapiAddon.libcWasiAbort()
    kmAbort()
}

public actual fun alignedAlloc(a: SizeT, b: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiAlignedAlloc(a.toLong().toString(), b.toLong().toString()) as String).toLong())

public actual fun calloc(amt: SizeT, amt2: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiCalloc(amt.toLong().toString(), amt2.toLong().toString()) as String).toLong())

public actual fun free(ptr: MutPtr) {
    wasiNapiAddon.libcWasiFree(ptr.rawAddress.toString())
}

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiGetenv(s.rawAddress.toString()) as String).toLong())

public actual fun malloc(amt: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiMalloc(amt.toLong().toString()) as String).toLong())

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    (wasiNapiAddon.libcWasiMallocUsableSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiSbrk(increment.toLong().toString()) as String).toLong())

public actual fun rand(): CInt =
    (wasiNapiAddon.libcWasiRand() as Int).toCInt()

public actual fun read(fd: CInt, ptr: MutPtr, size: SizeT): SsizeT =
    (wasiNapiAddon.libcWasiRead(fd.toInt(), ptr.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun realloc(ptr: MutPtr, amt: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiRealloc(ptr.rawAddress.toString(), amt.toLong().toString()) as String).toLong())

public actual fun setenv(k: ConstPtr, v: ConstPtr, a: CInt): CInt =
    (wasiNapiAddon.libcWasiSetenv(k.rawAddress.toString(), v.rawAddress.toString(), a.toInt()) as Int).toCInt()

public actual fun unsetenv(k: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiUnsetenv(k.rawAddress.toString()) as Int).toCInt()

public actual fun clearenv(): CInt =
    (wasiNapiAddon.libcWasiClearenv() as Int).toCInt()

public actual fun write(fd: CInt, ptr: ConstPtr, size: SizeT): SsizeT =
    (wasiNapiAddon.libcWasiWrite(fd.toInt(), ptr.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun fopen(a: ConstPtr, b: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiFopen(a.rawAddress.toString(), b.rawAddress.toString()) as String).toLong())

public actual fun freopen(a: ConstPtr, b: ConstPtr, f: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiFreopen(a.rawAddress.toString(), b.rawAddress.toString(), f.rawAddress.toString()) as String).toLong())

public actual fun fclose(f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFclose(f.rawAddress.toString()) as Int).toCInt()

public actual fun remove(a: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiRemove(a.rawAddress.toString()) as Int).toCInt()

public actual fun rename(a: ConstPtr, b: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiRename(a.rawAddress.toString(), b.rawAddress.toString()) as Int).toCInt()

public actual fun feof(f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFeof(f.rawAddress.toString()) as Int).toCInt()

public actual fun ferror(f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFerror(f.rawAddress.toString()) as Int).toCInt()

public actual fun fflush(f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFflush(f.rawAddress.toString()) as Int).toCInt()

public actual fun clearerr(f: MutPtr) {
    wasiNapiAddon.libcWasiClearerr(f.rawAddress.toString())
}

public actual fun fseek(f: MutPtr, b: CLong, c: CInt): CInt =
    (wasiNapiAddon.libcWasiFseek(f.rawAddress.toString(), b.toLong().toString(), c.toInt()) as Int).toCInt()

public actual fun ftell(f: MutPtr): CLong =
    (wasiNapiAddon.libcWasiFtell(f.rawAddress.toString()) as String).toLong().toCLong()

public actual fun rewind(f: MutPtr) {
    wasiNapiAddon.libcWasiRewind(f.rawAddress.toString())
}

public actual fun fgetpos(f: MutPtr, pos: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFgetpos(f.rawAddress.toString(), pos.rawAddress.toString()) as Int).toCInt()

public actual fun fsetpos(f: MutPtr, pos: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiFsetpos(f.rawAddress.toString(), pos.rawAddress.toString()) as Int).toCInt()

public actual fun fread(buf: MutPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    (wasiNapiAddon.libcWasiFread(buf.rawAddress.toString(), a.toLong().toString(), b.toLong().toString(), f.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fwrite(buf: ConstPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    (wasiNapiAddon.libcWasiFwrite(buf.rawAddress.toString(), a.toLong().toString(), b.toLong().toString(), f.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fgetc(f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFgetc(f.rawAddress.toString()) as Int).toCInt()

public actual fun getc(f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiGetc(f.rawAddress.toString()) as Int).toCInt()

public actual fun getchar(): CInt =
    (wasiNapiAddon.libcWasiGetchar() as Int).toCInt()

public actual fun ungetc(a: CInt, f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiUngetc(a.toInt(), f.rawAddress.toString()) as Int).toCInt()

public actual fun fputc(a: CInt, f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFputc(a.toInt(), f.rawAddress.toString()) as Int).toCInt()

public actual fun putc(a: CInt, f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPutc(a.toInt(), f.rawAddress.toString()) as Int).toCInt()

public actual fun putchar(a: CInt): CInt =
    (wasiNapiAddon.libcWasiPutchar(a.toInt()) as Int).toCInt()

public actual fun fputs(a: ConstPtr, f: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFputs(a.rawAddress.toString(), f.rawAddress.toString()) as Int).toCInt()

public actual fun puts(a: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiPuts(a.rawAddress.toString()) as Int).toCInt()

public actual fun perror(a: ConstPtr) {
    wasiNapiAddon.libcWasiPerror(a.rawAddress.toString())
}

public actual fun srand(a: CUint) {
    wasiNapiAddon.libcWasiSrand(a.toInt())
}

public actual fun atexit(a: CFnPtr): CInt =
    (wasiNapiAddon.libcWasiAtexit(a.rawAddress.toString()) as Int).toCInt()

public actual fun atQuickExit(a: CFnPtr): CInt =
    (wasiNapiAddon.libcWasiAtQuickExit(a.rawAddress.toString()) as Int).toCInt()

public actual fun quickExit(a: CInt): Nothing {
    wasiNapiAddon.libcWasiQuickExit(a.toInt())
    kmAbort()
}

public actual fun posixMemalign(a: MutPtr, b: SizeT, c: SizeT): CInt =
    (wasiNapiAddon.libcWasiPosixMemalign(a.rawAddress.toString(), b.toLong().toString(), c.toLong().toString()) as Int).toCInt()

public actual fun randR(a: MutPtr): CInt =
    (wasiNapiAddon.libcWasiRandR(a.rawAddress.toString()) as Int).toCInt()

public actual fun random(): CLong =
    (wasiNapiAddon.libcWasiRandom() as String).toLong().toCLong()

public actual fun srandom(a: CUint) {
    wasiNapiAddon.libcWasiSrandom(a.toInt())
}

public actual fun putenv(a: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPutenv(a.rawAddress.toString()) as Int).toCInt()

public actual fun clock(): ClockT =
    (wasiNapiAddon.libcWasiClock() as String).toLong().toCLonglong()

public actual fun time(a: MutPtr): TimeT =
    (wasiNapiAddon.libcWasiTime(a.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun difftime(a: TimeT, b: TimeT): CDouble =
    (wasiNapiAddon.libcWasiDifftime(a.toLong().toString(), b.toLong().toString()) as Double).toCDouble()

public actual fun mktime(a: MutPtr): TimeT =
    (wasiNapiAddon.libcWasiMktime(a.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun strftime(a: MutPtr, b: SizeT, c: ConstPtr, d: ConstPtr): SizeT =
    (wasiNapiAddon.libcWasiStrftime(a.rawAddress.toString(), b.toLong().toString(), c.rawAddress.toString(), d.rawAddress.toString()) as String).toULong().toUsize()

public actual fun gmtime(a: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiGmtime(a.rawAddress.toString()) as String).toLong())

public actual fun gmtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiGmtimeR(a.rawAddress.toString(), b.rawAddress.toString()) as String).toLong())

public actual fun localtime(a: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiLocaltime(a.rawAddress.toString()) as String).toLong())

public actual fun localtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiLocaltimeR(a.rawAddress.toString(), b.rawAddress.toString()) as String).toLong())

public actual fun asctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiAsctimeR(a.rawAddress.toString(), b.rawAddress.toString()) as String).toLong())

public actual fun ctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiCtimeR(a.rawAddress.toString(), b.rawAddress.toString()) as String).toLong())

public actual fun nanosleep(a: ConstPtr, b: MutPtr): CInt =
    (wasiNapiAddon.libcWasiNanosleep(a.rawAddress.toString(), b.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(a: ClockidT, b: MutPtr): CInt =
    (wasiNapiAddon.libcWasiClockGetres(a.value.rawAddress.toString(), b.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(a: ClockidT, b: MutPtr): CInt =
    (wasiNapiAddon.libcWasiClockGettime(a.value.rawAddress.toString(), b.rawAddress.toString()) as Int).toCInt()

public actual fun clockNanosleep(a: ClockidT, a2: CInt, b: ConstPtr, c: MutPtr): CInt =
    (wasiNapiAddon.libcWasiClockNanosleep(a.value.rawAddress.toString(), a2.toInt(), b.rawAddress.toString(), c.rawAddress.toString()) as Int).toCInt()

public actual fun isalnum(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsalnum(c.toInt()) as Int).toCInt()

public actual fun isalpha(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsalpha(c.toInt()) as Int).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIscntrl(c.toInt()) as Int).toCInt()

public actual fun isdigit(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsdigit(c.toInt()) as Int).toCInt()

public actual fun isgraph(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsgraph(c.toInt()) as Int).toCInt()

public actual fun islower(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIslower(c.toInt()) as Int).toCInt()

public actual fun isprint(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsprint(c.toInt()) as Int).toCInt()

public actual fun ispunct(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIspunct(c.toInt()) as Int).toCInt()

public actual fun isspace(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsspace(c.toInt()) as Int).toCInt()

public actual fun isupper(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsupper(c.toInt()) as Int).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsxdigit(c.toInt()) as Int).toCInt()

public actual fun isblank(c: CInt): CInt =
    (wasiNapiAddon.libcWasiIsblank(c.toInt()) as Int).toCInt()

public actual fun tolower(c: CInt): CInt =
    (wasiNapiAddon.libcWasiTolower(c.toInt()) as Int).toCInt()

public actual fun toupper(c: CInt): CInt =
    (wasiNapiAddon.libcWasiToupper(c.toInt()) as Int).toCInt()

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    (wasiNapiAddon.libcWasiSetvbuf(stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()) as Int).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    wasiNapiAddon.libcWasiSetbuf(stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiFgets(buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()) as String).toLong())

public actual fun atof(s: ConstPtr): CDouble =
    (wasiNapiAddon.libcWasiAtof(s.rawAddress.toString()) as Double).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiAtoi(s.rawAddress.toString()) as Int).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    (wasiNapiAddon.libcWasiAtol(s.rawAddress.toString()) as String).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    (wasiNapiAddon.libcWasiAtoll(s.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    (wasiNapiAddon.libcWasiStrtod(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    (wasiNapiAddon.libcWasiStrtof(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    (wasiNapiAddon.libcWasiStrtol(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    (wasiNapiAddon.libcWasiStrtoll(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    (wasiNapiAddon.libcWasiStrtoul(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    (wasiNapiAddon.libcWasiStrtoull(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlonglong()

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrcpy(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrncpy(dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrcat(s.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrncat(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiStrcmp(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (wasiNapiAddon.libcWasiStrncmp(cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiStrcoll(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (wasiNapiAddon.libcWasiStrspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (wasiNapiAddon.libcWasiStrcspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrdup(cs.rawAddress.toString()) as String).toLong())

public actual fun strndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrndup(cs.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrpbrk(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrstr(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiStrcasecmp(s1.rawAddress.toString(), s2.rawAddress.toString()) as Int).toCInt()

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    (wasiNapiAddon.libcWasiStrncasecmp(s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    (wasiNapiAddon.libcWasiStrlen(cs.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    (wasiNapiAddon.libcWasiStrnlen(cs.rawAddress.toString(), maxlen.toLong().toString()) as String).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrerror(n.toInt()) as String).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrtok(s.rawAddress.toString(), t.rawAddress.toString()) as String).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    (wasiNapiAddon.libcWasiStrxfrm(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiMemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (wasiNapiAddon.libcWasiMemcmp(cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiMemcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiMemmove(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiMemset(dest.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiFprintf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiPrintf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiSnprintf(s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiSprintf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiFscanf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiScanf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiSscanf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun getcharUnlocked(): CInt =
    (wasiNapiAddon.libcWasiGetcharUnlocked() as Int).toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    (wasiNapiAddon.libcWasiPutcharUnlocked(c.toInt()) as Int).toCInt()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    (wasiNapiAddon.libcWasiShutdown(socket.toInt(), how.toInt()) as Int).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFstat(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    (wasiNapiAddon.libcWasiMkdir(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    (wasiNapiAddon.libcWasiStat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiFdopen(fd.toInt(), mode.rawAddress.toString()) as String).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    (wasiNapiAddon.libcWasiFileno(stream.rawAddress.toString()) as Int).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiOpen(path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    (wasiNapiAddon.libcWasiCreat(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiOpendir(dirname.rawAddress.toString()) as String).toLong())

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiFdopendir(fd.toInt()) as String).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiReaddir(dirp.rawAddress.toString()) as String).toLong())

public actual fun closedir(dirp: MutPtr): CInt =
    (wasiNapiAddon.libcWasiClosedir(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    wasiNapiAddon.libcWasiRewinddir(dirp.rawAddress.toString())
}

public actual fun dirfd(dirp: MutPtr): CInt =
    (wasiNapiAddon.libcWasiDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiNapiAddon.libcWasiSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (wasiNapiAddon.libcWasiTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiOpenat(dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiFstatat(dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiLinkat(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (wasiNapiAddon.libcWasiMkdirat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    (wasiNapiAddon.libcWasiReadlinkat(dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), bufsiz.toLong().toString()) as String).toLong().toIsize()

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiRenameat(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()) as Int).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiSymlinkat(target.rawAddress.toString(), newdirfd.toInt(), linkpath.rawAddress.toString()) as Int).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiUnlinkat(dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    (wasiNapiAddon.libcWasiAccess(path.rawAddress.toString(), amode.toInt()) as Int).toCInt()

public actual fun close(fd: CInt): CInt =
    (wasiNapiAddon.libcWasiClose(fd.toInt()) as Int).toCInt()

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    (wasiNapiAddon.libcWasiFpathconf(filedes.toInt(), name.toInt()) as String).toLong().toCLong()

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiGetopt(argc.toInt(), argv.rawAddress.toString(), optstr.rawAddress.toString()) as Int).toCInt()

public actual fun isatty(fd: CInt): CInt =
    (wasiNapiAddon.libcWasiIsatty(fd.toInt()) as Int).toCInt()

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiLink(src.rawAddress.toString(), dst.rawAddress.toString()) as Int).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    (wasiNapiAddon.libcWasiLseek(fd.toInt(), offset.toString(), whence.toInt()) as String).toLong()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    (wasiNapiAddon.libcWasiPathconf(path.rawAddress.toString(), name.toInt()) as String).toLong().toCLong()

public actual fun rmdir(path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiRmdir(path.rawAddress.toString()) as Int).toCInt()

public actual fun sleep(secs: CUint): CUint =
    (wasiNapiAddon.libcWasiSleep(secs.toInt()) as Int).toCUint()

public actual fun unlink(c: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiUnlink(c.rawAddress.toString()) as Int).toCInt()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    (wasiNapiAddon.libcWasiPread(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong().toIsize()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    (wasiNapiAddon.libcWasiPwrite(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong().toIsize()

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    (wasiNapiAddon.libcWasiLstat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fsync(fd: CInt): CInt =
    (wasiNapiAddon.libcWasiFsync(fd.toInt()) as Int).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    (wasiNapiAddon.libcWasiFdatasync(fd.toInt()) as Int).toCInt()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiSymlink(path1.rawAddress.toString(), path2.rawAddress.toString()) as Int).toCInt()

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    (wasiNapiAddon.libcWasiTruncate(path.rawAddress.toString(), length.toString()) as Int).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    (wasiNapiAddon.libcWasiFtruncate(fd.toInt(), length.toString()) as Int).toCInt()

public actual fun getrusage(resource: CInt, usage: MutPtr): CInt =
    (wasiNapiAddon.libcWasiGetrusage(resource.toInt(), usage.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (wasiNapiAddon.libcWasiGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    (wasiNapiAddon.libcWasiTimes(buf.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (wasiNapiAddon.libcWasiStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun usleep(secs: CUint): CInt =
    (wasiNapiAddon.libcWasiUsleep(secs.toInt()) as Int).toCInt()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    (wasiNapiAddon.libcWasiSend(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    (wasiNapiAddon.libcWasiRecv(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    (wasiNapiAddon.libcWasiPoll(fds.rawAddress.toString(), nfds.toLong().toString(), timeout.toInt()) as Int).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiSetlocale(category.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiLocaleconv() as String).toLong())

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    (wasiNapiAddon.libcWasiReadlink(path.rawAddress.toString(), buf.rawAddress.toString(), bufsz.toLong().toString()) as String).toLong().toIsize()

public actual fun timegm(tm: MutPtr): TimeT =
    (wasiNapiAddon.libcWasiTimegm(tm.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun sysconf(name: CInt): CLong =
    (wasiNapiAddon.libcWasiSysconf(name.toInt()) as String).toLong().toCLong()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (wasiNapiAddon.libcWasiIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    (wasiNapiAddon.libcWasiFseeko(stream.rawAddress.toString(), offset.toString(), whence.toInt()) as Int).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    (wasiNapiAddon.libcWasiFtello(stream.rawAddress.toString()) as String).toLong()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (wasiNapiAddon.libcWasiPosixFallocate(fd.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiStrcasestr(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    (wasiNapiAddon.libcWasiGetline(lineptr.rawAddress.toString(), n.rawAddress.toString(), stream.rawAddress.toString()) as String).toLong().toIsize()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (wasiNapiAddon.libcWasiWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (wasiNapiAddon.libcWasiReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (wasiNapiAddon.libcWasiPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (wasiNapiAddon.libcWasiPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (wasiNapiAddon.libcWasiPosixFadvise(fd.toInt(), offset.toString(), len.toString(), advise.toInt()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (wasiNapiAddon.libcWasiUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (wasiNapiAddon.libcWasiGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiMemrchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun abs(i: CInt): CInt =
    (wasiNapiAddon.libcWasiAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (wasiNapiAddon.libcWasiLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((wasiNapiAddon.libcWasiDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasiNapiAddon.libcWasiFreelocale(loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((wasiNapiAddon.libcWasiNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((wasiNapiAddon.libcWasiUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun schedYield(): CInt =
    (wasiNapiAddon.libcWasiSchedYield() as Int).toCInt()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiGetcwd(buf.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun chdir(dir: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiChdir(dir.rawAddress.toString()) as Int).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiNlLanginfo(item.toInt()) as String).toLong())

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiNlLanginfoL(item.toInt(), loc.rawAddress.toString()) as String).toLong())

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiSelect(nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcRegisterPreopenedFd(fd: CInt, path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcRegisterPreopenedFd(fd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcFdRenumber(fd: CInt, newfd: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcFdRenumber(fd.toInt(), newfd.toInt()) as Int).toCInt()

public actual fun wasilibcUnlinkat(fd: CInt, path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcUnlinkat(fd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcRmdirat(fd: CInt, path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcRmdirat(fd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcFindRelpath(path: ConstPtr, absPrefix: MutPtr, relativePath: MutPtr, relativePathLen: Usize): CInt =
    (wasiNapiAddon.libcWasiWasilibcFindRelpath(path.rawAddress.toString(), absPrefix.rawAddress.toString(), relativePath.rawAddress.toString(), relativePathLen.toLong().toString()) as Int).toCInt()

public actual fun wasilibcTell(fd: CInt): OffT =
    (wasiNapiAddon.libcWasiWasilibcTell(fd.toInt()) as String).toLong()

public actual fun wasilibcNocwdWasilibcUnlinkat(dirfd: CInt, path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdWasilibcUnlinkat(dirfd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcNocwdWasilibcRmdirat(dirfd: CInt, path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdWasilibcRmdirat(dirfd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcNocwdLinkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdLinkat(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcNocwdSymlinkat(target: ConstPtr, dirfd: CInt, path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdSymlinkat(target.rawAddress.toString(), dirfd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcNocwdReadlinkat(dirfd: CInt, path: ConstPtr, buf: MutPtr, bufsize: Usize): Isize =
    (wasiNapiAddon.libcWasiWasilibcNocwdReadlinkat(dirfd.toInt(), path.rawAddress.toString(), buf.rawAddress.toString(), bufsize.toLong().toString()) as String).toLong().toIsize()

public actual fun wasilibcNocwdFaccessat(dirfd: CInt, path: ConstPtr, mode: CInt, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdFaccessat(dirfd.toInt(), path.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcNocwdRenameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdRenameat(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcNocwdOpenatNomode(dirfd: CInt, path: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdOpenatNomode(dirfd.toInt(), path.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcNocwdFstatat(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdFstatat(dirfd.toInt(), path.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcNocwdMkdiratNomode(dirfd: CInt, path: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdMkdiratNomode(dirfd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcNocwdUtimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcNocwdUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcNocwdOpendirat(dirfd: CInt, path: ConstPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiWasilibcNocwdOpendirat(dirfd.toInt(), path.rawAddress.toString()) as String).toLong())

public actual fun wasilibcAccess(pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcAccess(pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcStat(pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcStat(pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcUtimens(pathname: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcUtimens(pathname.rawAddress.toString(), times.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcLink(oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcLink(oldpath.rawAddress.toString(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcLinkOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcLinkOldat(olddirfd.toInt(), oldpath.rawAddress.toString(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcLinkNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    (wasiNapiAddon.libcWasiWasilibcLinkNewat(oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun wasilibcRenameOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcRenameOldat(olddirfd.toInt(), oldpath.rawAddress.toString(), newpath.rawAddress.toString()) as Int).toCInt()

public actual fun wasilibcRenameNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiWasilibcRenameNewat(oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()) as Int).toCInt()

public actual fun arc4random(): UInt =
    (wasiNapiAddon.libcWasiArc4random() as Int).toUInt()

public actual fun arc4randomBuf(a: MutPtr, b: SizeT) {
    wasiNapiAddon.libcWasiArc4randomBuf(a.rawAddress.toString(), b.toLong().toString())
}

public actual fun arc4randomUniform(a: UInt): UInt =
    (wasiNapiAddon.libcWasiArc4randomUniform(a.toInt()) as Int).toUInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiErrnoLocation() as String).toLong())

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    (wasiNapiAddon.libcWasiChmod(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    (wasiNapiAddon.libcWasiFchmod(fd.toInt(), mode.toInt()) as Int).toCInt()

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiRealpath(pathname.rawAddress.toString(), resolved.rawAddress.toString()) as String).toLong())

public actual fun pthreadSelf(): PthreadT =
    MutPtr((wasiNapiAddon.libcWasiPthreadSelf() as String).toLong())

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    (wasiNapiAddon.libcWasiPthreadEqual(t1.rawAddress.toString(), t2.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadJoin(native.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadAttrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadAttrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadAttrGetstacksize(attr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    (wasiNapiAddon.libcWasiPthreadAttrSetstacksize(attr.rawAddress.toString(), stackSize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    (wasiNapiAddon.libcWasiPthreadAttrSetdetachstate(attr.rawAddress.toString(), state.toInt()) as Int).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    (wasiNapiAddon.libcWasiPthreadDetach(thread.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    (wasiNapiAddon.libcWasiPthreadKeyCreate(key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    (wasiNapiAddon.libcWasiPthreadKeyDelete(key.toInt()) as Int).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr((wasiNapiAddon.libcWasiPthreadGetspecific(key.toInt()) as String).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadSetspecific(key.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexInit(lock.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    (wasiNapiAddon.libcWasiPthreadMutexattrSettype(attr.rawAddress.toString(), type.toInt()) as Int).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondInit(cond.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondWait(cond.rawAddress.toString(), lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondTimedwait(cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondSignal(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondBroadcast(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondDestroy(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadCondattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockInit(lock.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockRdlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockTryrdlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockWrlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockTrywrlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    (wasiNapiAddon.libcWasiPthreadRwlockattrDestroy(attr.rawAddress.toString()) as Int).toCInt()
